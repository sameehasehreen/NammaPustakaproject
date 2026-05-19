package com.nammapustaka.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.nammapustaka.data.db.entities.Review;
import com.nammapustaka.data.repository.LibraryRepository;
import java.util.List;

public class ReviewViewModel extends AndroidViewModel {

    private final LibraryRepository repository;

    public ReviewViewModel(@NonNull Application application) {
        super(application);
        repository = new LibraryRepository(application);
    }

    public LiveData<List<Review>> getReviewsForBook(int bookId) {
        return repository.getReviewsForBook(bookId);
    }

    public void submitReview(int bookId, int studentId, int rating, String text) {
        Review review = new Review();
        review.bookId = bookId;
        review.studentId = studentId;
        review.rating = rating;
        review.reviewText = text;
        review.reviewDate = System.currentTimeMillis();
        repository.insertReview(review);
    }
}
