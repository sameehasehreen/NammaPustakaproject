package com.nammapustaka.data.db.entities;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.ColumnInfo;

@Entity(tableName = "students")
public class Student {

    @PrimaryKey(autoGenerate = true)
    public int id;

    @ColumnInfo(name = "name")
    public String name;

    @ColumnInfo(name = "roll_number")
    public String rollNumber;   // used as login credential

    @ColumnInfo(name = "class_section")
    public String classSection; // e.g. "8A"

    @ColumnInfo(name = "books_read")
    public int booksRead;       // total books returned (for leaderboard)

    @ColumnInfo(name = "badges")
    public String badges;       // comma-separated badge names

    @ColumnInfo(name = "school_code")
    public String schoolCode;
}
