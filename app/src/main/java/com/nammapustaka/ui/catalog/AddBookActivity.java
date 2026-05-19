package com.nammapustaka.ui.catalog;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.*;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.nammapustaka.R;
import com.nammapustaka.data.db.entities.Book;
import com.nammapustaka.utils.GenAiHelper;
import com.nammapustaka.viewmodel.BookViewModel;
import org.json.JSONObject;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AddBookActivity extends AppCompatActivity {

    private EditText etTitle, etAuthor, etCategory, etCopies;
    private ImageView ivCoverPreview;
    private Button btnPickImage, btnGenAiFill, btnSaveBook;
    private ProgressBar pbLoading;
    private BookViewModel viewModel;
    private String selectedImagePath = "";
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    private final ActivityResultLauncher<Intent> imagePicker =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    Uri imageUri = result.getData().getData();
                    if (imageUri != null) {
                        selectedImagePath = imageUri.toString();
                        ivCoverPreview.setImageURI(imageUri);
                    }
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_book);

        viewModel = new ViewModelProvider(this).get(BookViewModel.class);

        etTitle      = findViewById(R.id.etTitle);
        etAuthor     = findViewById(R.id.etAuthor);
        etCategory   = findViewById(R.id.etCategory);
        etCopies     = findViewById(R.id.etCopies);
        ivCoverPreview = findViewById(R.id.ivCoverPreview);
        btnPickImage = findViewById(R.id.btnPickImage);
        btnGenAiFill = findViewById(R.id.btnGenAiFill);
        btnSaveBook  = findViewById(R.id.btnSaveBook);
        pbLoading    = findViewById(R.id.pbLoading);

        btnPickImage.setOnClickListener(v -> pickImage());
        btnGenAiFill.setOnClickListener(v -> fillWithAI());
        btnSaveBook.setOnClickListener(v -> saveBook());
    }

    private void pickImage() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        imagePicker.launch(intent);
    }

    private void fillWithAI() {
        // If user typed a title, use that as seed; otherwise prompt
        String titleHint = etTitle.getText().toString();
        String authorHint = etAuthor.getText().toString();
        if (titleHint.isEmpty()) {
            Toast.makeText(this, "Enter at least a book title to get AI suggestions", Toast.LENGTH_SHORT).show();
            return;
        }

        pbLoading.setVisibility(View.VISIBLE);
        btnGenAiFill.setEnabled(false);

        String prompt = "Title: " + titleHint + (authorHint.isEmpty() ? "" : ", Author: " + authorHint);
        GenAiHelper.extractBookMetadata(prompt, new GenAiHelper.GenAiCallback() {
            @Override
            public void onSuccess(String result) {
                runOnUiThread(() -> {
                    try {
                        JSONObject json = new JSONObject(result);
                        if (json.has("title") && etTitle.getText().toString().isEmpty())
                            etTitle.setText(json.getString("title"));
                        if (json.has("author") && etAuthor.getText().toString().isEmpty())
                            etAuthor.setText(json.getString("author"));
                        if (json.has("category"))
                            etCategory.setText(json.getString("category"));
                    } catch (Exception e) {
                        // If not JSON, try to show raw
                        Toast.makeText(AddBookActivity.this, "AI: " + result, Toast.LENGTH_LONG).show();
                    }
                    pbLoading.setVisibility(View.GONE);
                    btnGenAiFill.setEnabled(true);
                });
            }
            @Override
            public void onError(String error) {
                runOnUiThread(() -> {
                    Toast.makeText(AddBookActivity.this, "AI fill failed: " + error, Toast.LENGTH_SHORT).show();
                    pbLoading.setVisibility(View.GONE);
                    btnGenAiFill.setEnabled(true);
                });
            }
        });
    }

    private void saveBook() {
        String title = etTitle.getText().toString().trim();
        String author = etAuthor.getText().toString().trim();
        String category = etCategory.getText().toString().trim();
        String copiesStr = etCopies.getText().toString().trim();

        if (title.isEmpty() || author.isEmpty()) {
            Toast.makeText(this, "Title and Author are required", Toast.LENGTH_SHORT).show();
            return;
        }

        int copies = 1;
        try { copies = Integer.parseInt(copiesStr); } catch (Exception ignored) {}

        Book book = new Book();
        book.title = title;
        book.author = author;
        book.category = category.isEmpty() ? "General" : category;
        book.totalCopies = copies;
        book.issuedCopies = 0;
        book.coverImagePath = selectedImagePath;
        book.addedDate = System.currentTimeMillis();

        pbLoading.setVisibility(View.VISIBLE);
        btnSaveBook.setEnabled(false);

        viewModel.addBook(book, () -> {
            runOnUiThread(() -> {
                Toast.makeText(this, "Book added successfully!", Toast.LENGTH_SHORT).show();
                finish();
            });
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}
