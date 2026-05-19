package com.nammapustaka.data.db.entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.ColumnInfo;
import androidx.room.ForeignKey;

@Entity(
    tableName = "transactions",
    foreignKeys = {
        @ForeignKey(
            entity = Book.class,
            parentColumns = "id",
            childColumns = "book_id",
            onDelete = ForeignKey.CASCADE
        ),
        @ForeignKey(
            entity = Student.class,
            parentColumns = "id",
            childColumns = "student_id",
            onDelete = ForeignKey.CASCADE
        )
    }
)
public class BorrowTransaction {

    @PrimaryKey(autoGenerate = true)
    public int id;

    @ColumnInfo(name = "book_id", index = true)
    public int bookId;

    @ColumnInfo(name = "student_id", index = true)
    public int studentId;

    @ColumnInfo(name = "issue_date")
    public long issueDate;      // epoch millis

    @ColumnInfo(name = "due_date")
    public long dueDate;        // epoch millis

    @ColumnInfo(name = "return_date")
    public long returnDate;     // 0 if not returned

    @ColumnInfo(name = "status")
    public String status;       // ISSUED, RETURNED, OVERDUE, RESERVED

    // Computed helper
    public boolean isOverdue() {
        return returnDate == 0 && System.currentTimeMillis() > dueDate;
    }

    public boolean isReturned() {
        return returnDate > 0;
    }
}
