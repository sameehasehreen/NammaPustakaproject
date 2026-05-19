package com.nammapustaka.data.repository;

import android.app.Application;
import androidx.lifecycle.LiveData;
import com.nammapustaka.data.db.AppDatabase;
import com.nammapustaka.data.db.dao.*;
import com.nammapustaka.data.db.entities.*;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Single source of truth for all library data.
 * ViewModels interact only with this Repository.
 */
public class LibraryRepository {

    private final BookDao bookDao;
    private final StudentDao studentDao;
    private final TransactionDao transactionDao;
    private final ReviewDao reviewDao;
    private final ExecutorService executor;

    public LibraryRepository(Application application) {
        AppDatabase db = AppDatabase.getInstance(application);
        bookDao = db.bookDao();
        studentDao = db.studentDao();
        transactionDao = db.transactionDao();
        reviewDao = db.reviewDao();
        executor = Executors.newFixedThreadPool(4);
    }

    // ─── Books ─────────────────────────────────────────────
    public LiveData<List<Book>> getAllBooks() { return bookDao.getAllBooks(); }
    public LiveData<Book> getBookById(int id) { return bookDao.getBookById(id); }
    public LiveData<List<Book>> searchBooks(String query) { return bookDao.searchBooks(query); }
    public LiveData<List<Book>> getBooksByCategory(String cat) { return bookDao.getBooksByCategory(cat); }

    public void insertBook(Book book, Runnable onComplete) {
        executor.execute(() -> {
            bookDao.insert(book);
            if (onComplete != null) onComplete.run();
        });
    }

    public void updateBook(Book book) {
        executor.execute(() -> bookDao.update(book));
    }

    public void deleteBook(Book book) {
        executor.execute(() -> bookDao.delete(book));
    }

    public void updateKannadaSummary(int bookId, String summary) {
        executor.execute(() -> bookDao.updateKannadaSummary(bookId, summary));
    }

    // ─── Students ─────────────────────────────────────────
    public LiveData<List<Student>> getAllStudents() { return studentDao.getAllStudents(); }
    public LiveData<List<Student>> getLeaderboard() { return studentDao.getLeaderboard(); }

    public void insertStudent(Student student) {
        executor.execute(() -> studentDao.insert(student));
    }

    // ─── Transactions ─────────────────────────────────────
    public LiveData<List<BorrowTransaction>> getAllTransactions() { return transactionDao.getAllTransactions(); }
    public LiveData<List<BorrowTransaction>> getActiveTransactions() { return transactionDao.getActiveTransactions(); }
    public LiveData<List<BorrowTransaction>> getOverdueTransactions() {
        return transactionDao.getOverdueTransactions(System.currentTimeMillis());
    }
    public LiveData<List<BorrowTransaction>> getStudentTransactions(int studentId) {
        return transactionDao.getTransactionsByStudent(studentId);
    }

    /**
     * Issue a book: creates a transaction and increments issued_copies.
     */
    public void issueBook(int bookId, int studentId, long dueDate, Runnable onComplete) {
        executor.execute(() -> {
            BorrowTransaction tx = new BorrowTransaction();
            tx.bookId = bookId;
            tx.studentId = studentId;
            tx.issueDate = System.currentTimeMillis();
            tx.dueDate = dueDate;
            tx.returnDate = 0;
            tx.status = "ISSUED";
            transactionDao.insert(tx);
            bookDao.incrementIssued(bookId);
            if (onComplete != null) onComplete.run();
        });
    }

    /**
     * Return a book: marks transaction returned, decrements issued_copies,
     * and increments student's books_read count.
     */
    public void returnBook(int bookId, int txId, int studentId, Runnable onComplete) {
        executor.execute(() -> {
            transactionDao.markReturned(txId, System.currentTimeMillis());
            bookDao.decrementIssued(bookId);
            studentDao.incrementBooksRead(studentId);
            if (onComplete != null) onComplete.run();
        });
    }

    /**
     * Reserve a book (status = RESERVED, no due date yet).
     */
    public void reserveBook(int bookId, int studentId) {
        executor.execute(() -> {
            BorrowTransaction tx = new BorrowTransaction();
            tx.bookId = bookId;
            tx.studentId = studentId;
            tx.issueDate = System.currentTimeMillis();
            tx.dueDate = 0;
            tx.returnDate = 0;
            tx.status = "RESERVED";
            transactionDao.insert(tx);
        });
    }

    // ─── Reviews ──────────────────────────────────────────
    public LiveData<List<Review>> getReviewsForBook(int bookId) { return reviewDao.getReviewsForBook(bookId); }

    public void insertReview(Review review) {
        executor.execute(() -> reviewDao.insert(review));
    }

    // ─── Stats (sync, for dashboard) ──────────────────────
    public void getDashboardStats(StatCallback callback) {
        executor.execute(() -> {
            int totalBooks = bookDao.getTotalBookCount();
            int issuedBooks = bookDao.getTotalIssuedCount();
            int overdueCount = transactionDao.getOverdueCount(System.currentTimeMillis());
            int totalStudents = studentDao.getTotalStudentCount();
            callback.onResult(totalBooks, issuedBooks, overdueCount, totalStudents);
        });
    }

    public interface StatCallback {
        void onResult(int totalBooks, int issued, int overdue, int students);
    }
}
