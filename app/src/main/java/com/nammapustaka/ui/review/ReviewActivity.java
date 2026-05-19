package com.nammapustaka.ui.review;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.nammapustaka.R;
import com.nammapustaka.data.db.AppDatabase;
import com.nammapustaka.data.db.entities.Review;
import com.nammapustaka.data.db.entities.Student;
import com.nammapustaka.utils.SessionManager;
import com.nammapustaka.viewmodel.ReviewViewModel;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executors;

public class ReviewActivity extends AppCompatActivity {

    private ReviewViewModel viewModel;
    private SessionManager session;
    private ReviewAdapter adapter;
    private RatingBar ratingBar;
    private EditText etReview;
    private Button btnSubmit;
    private int bookId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_review);

        bookId   = getIntent().getIntExtra("book_id", -1);
        if (bookId == -1) { finish(); return; }

        session   = new SessionManager(this);
        viewModel = new ViewModelProvider(this).get(ReviewViewModel.class);

        ratingBar = findViewById(R.id.ratingBar);
        etReview  = findViewById(R.id.etReviewText);
        btnSubmit = findViewById(R.id.btnSubmitReview);

        RecyclerView rv = findViewById(R.id.rvReviews);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ReviewAdapter();
        rv.setAdapter(adapter);

        // Show submit form only for students
        if (session.isTeacher()) {
            findViewById(R.id.reviewFormCard).setVisibility(View.GONE);
        }

        viewModel.getReviewsForBook(bookId).observe(this, adapter::submitList);

        btnSubmit.setOnClickListener(v -> submitReview());
    }

    private void submitReview() {
        int rating    = (int) ratingBar.getRating();
        String text   = etReview.getText().toString().trim();
        if (rating == 0) { Toast.makeText(this, "Please select a star rating", Toast.LENGTH_SHORT).show(); return; }
        if (text.isEmpty()) { Toast.makeText(this, "Please write a short review", Toast.LENGTH_SHORT).show(); return; }

        viewModel.submitReview(bookId, session.getUserId(), rating, text);
        Toast.makeText(this, "Review submitted!", Toast.LENGTH_SHORT).show();
        etReview.setText("");
        ratingBar.setRating(0);
    }

    // ─── Adapter ─────────────────────────────────────────────────────────────
    static class ReviewAdapter extends ListAdapter<Review, ReviewAdapter.VH> {
        ReviewAdapter() {
            super(new DiffUtil.ItemCallback<Review>() {
                @Override public boolean areItemsTheSame(@NonNull Review a, @NonNull Review b) { return a.id == b.id; }
                @Override public boolean areContentsTheSame(@NonNull Review a, @NonNull Review b) { return a.reviewText.equals(b.reviewText); }
            });
        }

        @NonNull @Override
        public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_review, parent, false);
            return new VH(v);
        }

        @Override
        public void onBindViewHolder(@NonNull VH holder, int position) {
            Review r = getItem(position);
            holder.tvReview.setText(r.reviewText);
            holder.ratingBar.setRating(r.rating);
            SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());
            holder.tvDate.setText(sdf.format(new Date(r.reviewDate)));

            // Load student name async
            Executors.newSingleThreadExecutor().execute(() -> {
                AppDatabase db = AppDatabase.getInstance(holder.itemView.getContext());
                Student s = db.studentDao().getStudentByIdSync(r.studentId);
                holder.itemView.post(() ->
                        holder.tvStudent.setText(s != null ? s.name : "Student"));
            });
        }

        static class VH extends RecyclerView.ViewHolder {
            TextView tvStudent, tvReview, tvDate;
            RatingBar ratingBar;
            VH(@NonNull View v) {
                super(v);
                tvStudent = v.findViewById(R.id.tvReviewStudent);
                tvReview  = v.findViewById(R.id.tvReviewText);
                tvDate    = v.findViewById(R.id.tvReviewDate);
                ratingBar = v.findViewById(R.id.reviewRatingBar);
            }
        }
    }
}
