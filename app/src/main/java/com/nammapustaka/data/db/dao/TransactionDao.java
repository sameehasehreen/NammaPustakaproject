package com.nammapustaka.data.db.dao;

import androidx.lifecycle.LiveData;
import androidx.room.*;
import com.nammapustaka.data.db.entities.BorrowTransaction;
import java.util.List;

@Dao
public interface TransactionDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(BorrowTransaction transaction);

    @Update
    void update(BorrowTransaction transaction);

    @Query("SELECT * FROM transactions ORDER BY issue_date DESC")
    LiveData<List<BorrowTransaction>> getAllTransactions();

    @Query("SELECT * FROM transactions WHERE student_id = :studentId ORDER BY issue_date DESC")
    LiveData<List<BorrowTransaction>> getTransactionsByStudent(int studentId);

    @Query("SELECT * FROM transactions WHERE book_id = :bookId AND status = 'ISSUED' LIMIT 1")
    BorrowTransaction getActiveTransactionForBook(int bookId);

    // Overdue: issued, not returned, past due date
    @Query("SELECT * FROM transactions WHERE return_date = 0 AND due_date < :now AND status = 'ISSUED'")
    LiveData<List<BorrowTransaction>> getOverdueTransactions(long now);

    @Query("SELECT * FROM transactions WHERE return_date = 0 AND due_date < :now AND status = 'ISSUED'")
    List<BorrowTransaction> getOverdueTransactionsSync(long now);

    // Active (issued, not returned)
    @Query("SELECT * FROM transactions WHERE return_date = 0 AND status = 'ISSUED'")
    LiveData<List<BorrowTransaction>> getActiveTransactions();

    @Query("SELECT * FROM transactions WHERE book_id = :bookId AND status = 'RESERVED'")
    List<BorrowTransaction> getReservationsForBook(int bookId);

    @Query("UPDATE transactions SET return_date = :returnDate, status = 'RETURNED' WHERE id = :txId")
    void markReturned(int txId, long returnDate);

    @Query("SELECT COUNT(*) FROM transactions WHERE return_date = 0 AND due_date < :now AND status = 'ISSUED'")
    int getOverdueCount(long now);
}
