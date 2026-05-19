package com.nammapustaka.data.db.entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.ColumnInfo;

@Entity(tableName = "reviews")
public class Review {

    @PrimaryKey(autoGenerate = true)
    public int id;

    @ColumnInfo(name = "book_id")
    public int bookId;

    @ColumnInfo(name = "student_id")
    public int studentId;

    @ColumnInfo(name = "rating")
    public int rating;          // 1-5 stars

    @ColumnInfo(name = "review_text")
    public String reviewText;   // one sentence

    @ColumnInfo(name = "review_date")
    public long reviewDate;     // epoch millis
}
