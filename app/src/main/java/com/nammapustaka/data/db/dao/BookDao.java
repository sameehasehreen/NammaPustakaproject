package com.nammapustaka.data.db.dao;

import androidx.lifecycle.LiveData;
import androidx.room.*;
import com.nammapustaka.data.db.entities.Book;
import java.util.List;

@Dao
public interface BookDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(Book book);

    @Update
    void update(Book book);

    @Delete
    void delete(Book book);

    @Query("SELECT * FROM books ORDER BY title ASC")
    LiveData<List<Book>> getAllBooks();

    @Query("SELECT * FROM books WHERE id = :id")
    LiveData<Book> getBookById(int id);

    @Query("SELECT * FROM books WHERE id = :id")
    Book getBookByIdSync(int id);

    @Query("SELECT * FROM books WHERE qr_data = :qrData LIMIT 1")
    Book getBookByQr(String qrData);

    @Query("SELECT * FROM books WHERE title LIKE '%' || :query || '%' OR author LIKE '%' || :query || '%' ORDER BY title ASC")
    LiveData<List<Book>> searchBooks(String query);

    @Query("SELECT * FROM books WHERE category = :category ORDER BY title ASC")
    LiveData<List<Book>> getBooksByCategory(String category);

    @Query("SELECT COUNT(*) FROM books")
    int getTotalBookCount();

    @Query("SELECT SUM(issued_copies) FROM books")
    int getTotalIssuedCount();

    @Query("UPDATE books SET issued_copies = issued_copies + 1 WHERE id = :bookId")
    void incrementIssued(int bookId);

    @Query("UPDATE books SET issued_copies = MAX(0, issued_copies - 1) WHERE id = :bookId")
    void decrementIssued(int bookId);

    @Query("UPDATE books SET kannada_summary = :summary WHERE id = :bookId")
    void updateKannadaSummary(int bookId, String summary);
}
