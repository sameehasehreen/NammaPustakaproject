package com.nammapustaka.data.db.dao;

import androidx.lifecycle.LiveData;
import androidx.room.*;
import com.nammapustaka.data.db.entities.Student;
import java.util.List;

@Dao
public interface StudentDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(Student student);

    @Update
    void update(Student student);

    @Delete
    void delete(Student student);

    @Query("SELECT * FROM students ORDER BY name ASC")
    LiveData<List<Student>> getAllStudents();

    @Query("SELECT * FROM students WHERE id = :id")
    Student getStudentByIdSync(int id);

    @Query("SELECT * FROM students WHERE roll_number = :rollNumber AND school_code = :schoolCode LIMIT 1")
    Student getStudentByRollAndSchool(String rollNumber, String schoolCode);

    @Query("SELECT * FROM students ORDER BY books_read DESC LIMIT 10")
    LiveData<List<Student>> getLeaderboard();

    @Query("SELECT * FROM students WHERE school_code = :schoolCode ORDER BY books_read DESC")
    LiveData<List<Student>> getLeaderboardBySchool(String schoolCode);

    @Query("UPDATE students SET books_read = books_read + 1 WHERE id = :studentId")
    void incrementBooksRead(int studentId);

    @Query("SELECT COUNT(*) FROM students")
    int getTotalStudentCount();
}
