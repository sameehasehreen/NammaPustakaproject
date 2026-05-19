package com.nammapustaka.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.*;
import com.nammapustaka.data.db.entities.*;
import com.nammapustaka.data.repository.LibraryRepository;
import java.util.List;

public class BorrowViewModel extends AndroidViewModel {

    private final LibraryRepository repository;

    public final LiveData<List<BorrowTransaction>> activeTransactions;
    public final LiveData<List<BorrowTransaction>> overdueTransactions;

    public BorrowViewModel(@NonNull Application application) {
        super(application);
        repository = new LibraryRepository(application);
        activeTransactions = repository.getActiveTransactions();
        overdueTransactions = repository.getOverdueTransactions();
    }

    /** Issue book — 14-day default loan period */
    public void issueBook(int bookId, int studentId, Runnable onDone) {
        long dueDate = System.currentTimeMillis() + (14L * 24 * 60 * 60 * 1000);
        repository.issueBook(bookId, studentId, dueDate, onDone);
    }

    public void returnBook(int bookId, int txId, int studentId, Runnable onDone) {
        repository.returnBook(bookId, txId, studentId, onDone);
    }

    public void reserveBook(int bookId, int studentId) {
        repository.reserveBook(bookId, studentId);
    }

    public LiveData<List<BorrowTransaction>> getStudentTransactions(int studentId) {
        return repository.getStudentTransactions(studentId);
    }
}
