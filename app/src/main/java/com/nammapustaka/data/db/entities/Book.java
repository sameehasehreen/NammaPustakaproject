package com.nammapustaka.data.db.entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.ColumnInfo;

@Entity(tableName = "books")
public class Book {

    @PrimaryKey(autoGenerate = true)
    public int id;

    @ColumnInfo(name = "title")
    public String title;

    @ColumnInfo(name = "author")
    public String author;

    @ColumnInfo(name = "category")
    public String category;  // Story, Science, History, Poetry, etc.

    @ColumnInfo(name = "total_copies")
    public int totalCopies;

    @ColumnInfo(name = "issued_copies")
    public int issuedCopies;

    @ColumnInfo(name = "cover_image_path")
    public String coverImagePath;  // local file path

    @ColumnInfo(name = "qr_data")
    public String qrData;          // unique QR payload e.g. "BOOK_42"

    @ColumnInfo(name = "kannada_summary")
    public String kannadaSummary;  // GenAI generated

    @ColumnInfo(name = "description")
    public String description;

    @ColumnInfo(name = "added_date")
    public long addedDate;         // epoch millis

    // Helper
    public int availableCopies() {
        return totalCopies - issuedCopies;
    }
}
