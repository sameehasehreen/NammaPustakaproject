package com.nammapustaka.data.db.dao;

import androidx.lifecycle.LiveData;
import androidx.room.*;
import com.nammapustaka.data.db.entities.Review;
import java.util.List;

@Dao
public interface ReviewDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(Review review);

    @Query("SELECT * FROM reviews WHERE book_id = :bookId ORDER BY review_date DESC")
    LiveData<List<Review>> getReviewsForBook(int bookId);

    @Query("SELECT * FROM reviews WHERE student_id = :studentId ORDER BY review_date DESC")
    LiveData<List<Review>> getReviewsByStudent(int studentId);

    @Query("SELECT AVG(rating) FROM reviews WHERE book_id = :bookId")
    float getAverageRatingForBook(int bookId);

    @Query("SELECT * FROM reviews WHERE book_id = :bookId AND student_id = :studentId LIMIT 1")
    Review getReviewByBookAndStudent(int bookId, int studentId);
}
