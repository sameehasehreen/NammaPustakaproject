package com.nammapustaka.ui.catalog;

import android.app.Dialog;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.bumptech.glide.Glide;
import com.google.zxing.WriterException;
import com.nammapustaka.R;
import com.nammapustaka.data.db.entities.Book;
import com.nammapustaka.utils.GenAiHelper;
import com.nammapustaka.utils.QrUtils;
import com.nammapustaka.utils.SessionManager;
import com.nammapustaka.viewmodel.BookViewModel;
import com.nammapustaka.viewmodel.BorrowViewModel;
import java.io.File;

public class BookDetailActivity extends AppCompatActivity {

    private BookViewModel bookVM;
    private BorrowViewModel borrowVM;
    private SessionManager session;
    private Book currentBook;

    private ImageView ivCover;
    private TextView tvTitle, tvAuthor, tvCategory, tvAvailable, tvKannadaSummary;
    private Button btnSummary, btnReserve, btnGenerateQr;
    private ProgressBar pbSummary;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_detail);

        session = new SessionManager(this);
        bookVM = new ViewModelProvider(this).get(BookViewModel.class);
        borrowVM = new ViewModelProvider(this).get(BorrowViewModel.class);

        ivCover         = findViewById(R.id.ivCover);
        tvTitle         = findViewById(R.id.tvTitle);
        tvAuthor        = findViewById(R.id.tvAuthor);
        tvCategory      = findViewById(R.id.tvCategory);
        tvAvailable     = findViewById(R.id.tvAvailable);
        tvKannadaSummary = findViewById(R.id.tvKannadaSummary);
        btnSummary      = findViewById(R.id.btnGetSummary);
        btnReserve      = findViewById(R.id.btnReserve);
        btnGenerateQr   = findViewById(R.id.btnGenerateQr);
        pbSummary       = findViewById(R.id.pbSummary);

        int bookId = getIntent().getIntExtra("book_id", -1);
        if (bookId == -1) { finish(); return; }

        bookVM.getBookById(bookId).observe(this, book -> {
            if (book == null) return;
            currentBook = book;
            populateUI(book);
        });

        btnSummary.setOnClickListener(v -> generateSummary());
        btnReserve.setOnClickListener(v -> {});
        btnGenerateQr.setOnClickListener(v -> showQrDialog());
        btnGenerateQr.setVisibility(session.isTeacher() ? View.VISIBLE : View.GONE);
        btnReserve.setVisibility(session.isTeacher() ? View.GONE : View.VISIBLE);
    }

    private void populateUI(Book book) {
        tvTitle.setText(book.title);
        tvAuthor.setText("by " + book.author);
        tvCategory.setText(book.category);
        int avail = book.availableCopies();
        tvAvailable.setText(avail + " of " + book.totalCopies + " available");
        tvAvailable.setTextColor(avail > 0
                ? getColor(R.color.available_green)
                : getColor(R.color.overdue_red));

        if (book.kannadaSummary != null && !book.kannadaSummary.isEmpty()) {
            tvKannadaSummary.setText(book.kannadaSummary);
            tvKannadaSummary.setVisibility(View.VISIBLE);
        }

        if (book.coverImagePath != null && !book.coverImagePath.isEmpty()) {
            Glide.with(this).load(new File(book.coverImagePath))
                    .placeholder(R.drawable.ic_book_placeholder).into(ivCover);
        }
    }

    private void generateSummary() {
        if (currentBook == null) return;
        pbSummary.setVisibility(View.VISIBLE);
        btnSummary.setEnabled(false);

        GenAiHelper.generateKannadaSummary(currentBook.title, currentBook.author, new GenAiHelper.GenAiCallback() {
            @Override public void onSuccess(String result) {
                runOnUiThread(() -> {
                    tvKannadaSummary.setText(result);
                    tvKannadaSummary.setVisibility(View.VISIBLE);
                    pbSummary.setVisibility(View.GONE);
                    btnSummary.setEnabled(true);
                    bookVM.saveKannadaSummary(currentBook.id, result);
                });
            }
            @Override public void onError(String error) {
                runOnUiThread(() -> {
                    Toast.makeText(BookDetailActivity.this, "Summary generation failed: " + error, Toast.LENGTH_LONG).show();
                    pbSummary.setVisibility(View.GONE);
                    btnSummary.setEnabled(true);
                });
            }
        });
    }

    private void showQrDialog() {
        if (currentBook == null) return;
        try {
            Bitmap qrBitmap = QrUtils.generateQrBitmap(currentBook.id);

            Dialog dialog = new Dialog(this);
            dialog.setContentView(R.layout.activity_qr_scan); // reuse a simple layout
            // Use a simple ImageView dialog instead
            LinearLayout layout = new LinearLayout(this);
            layout.setOrientation(LinearLayout.VERTICAL);
            layout.setPadding(48, 48, 48, 48);

            TextView title = new TextView(this);
            title.setText("QR Label: " + currentBook.title);
            title.setTextSize(16);
            title.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
            title.setPadding(0, 0, 0, 24);

            ImageView ivQr = new ImageView(this);
            ivQr.setImageBitmap(qrBitmap);
            int size = (int) (280 * getResources().getDisplayMetrics().density);
            ivQr.setLayoutParams(new LinearLayout.LayoutParams(size, size));

            Button btnClose = new Button(this);
            btnClose.setText("Close");
            btnClose.setOnClickListener(v -> dialog.dismiss());

            layout.addView(title);
            layout.addView(ivQr);
            layout.addView(btnClose);

            dialog.setContentView(layout);
            dialog.show();
        } catch (WriterException e) {
            Toast.makeText(this, "Failed to generate QR: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }


        if (currentBook == null) return;
        int studentId = session.getUserId();
        borrowVM.reserveBook(currentBook.id, studentId);
        Toast.makeText(this, "Book reserved! Teacher will confirm.", Toast.LENGTH_LONG).show();
    }
}
