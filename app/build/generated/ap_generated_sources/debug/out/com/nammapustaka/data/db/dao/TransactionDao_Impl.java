package com.nammapustaka.data.db.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.nammapustaka.data.db.entities.BorrowTransaction;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class TransactionDao_Impl implements TransactionDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<BorrowTransaction> __insertionAdapterOfBorrowTransaction;

  private final EntityDeletionOrUpdateAdapter<BorrowTransaction> __updateAdapterOfBorrowTransaction;

  private final SharedSQLiteStatement __preparedStmtOfMarkReturned;

  public TransactionDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfBorrowTransaction = new EntityInsertionAdapter<BorrowTransaction>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `transactions` (`id`,`book_id`,`student_id`,`issue_date`,`due_date`,`return_date`,`status`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final BorrowTransaction entity) {
        statement.bindLong(1, entity.id);
        statement.bindLong(2, entity.bookId);
        statement.bindLong(3, entity.studentId);
        statement.bindLong(4, entity.issueDate);
        statement.bindLong(5, entity.dueDate);
        statement.bindLong(6, entity.returnDate);
        if (entity.status == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.status);
        }
      }
    };
    this.__updateAdapterOfBorrowTransaction = new EntityDeletionOrUpdateAdapter<BorrowTransaction>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `transactions` SET `id` = ?,`book_id` = ?,`student_id` = ?,`issue_date` = ?,`due_date` = ?,`return_date` = ?,`status` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final BorrowTransaction entity) {
        statement.bindLong(1, entity.id);
        statement.bindLong(2, entity.bookId);
        statement.bindLong(3, entity.studentId);
        statement.bindLong(4, entity.issueDate);
        statement.bindLong(5, entity.dueDate);
        statement.bindLong(6, entity.returnDate);
        if (entity.status == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.status);
        }
        statement.bindLong(8, entity.id);
      }
    };
    this.__preparedStmtOfMarkReturned = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE transactions SET return_date = ?, status = 'RETURNED' WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public long insert(final BorrowTransaction transaction) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long _result = __insertionAdapterOfBorrowTransaction.insertAndReturnId(transaction);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void update(final BorrowTransaction transaction) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfBorrowTransaction.handle(transaction);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void markReturned(final int txId, final long returnDate) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfMarkReturned.acquire();
    int _argIndex = 1;
    _stmt.bindLong(_argIndex, returnDate);
    _argIndex = 2;
    _stmt.bindLong(_argIndex, txId);
    try {
      __db.beginTransaction();
      try {
        _stmt.executeUpdateDelete();
        __db.setTransactionSuccessful();
      } finally {
        __db.endTransaction();
      }
    } finally {
      __preparedStmtOfMarkReturned.release(_stmt);
    }
  }

  @Override
  public LiveData<List<BorrowTransaction>> getAllTransactions() {
    final String _sql = "SELECT * FROM transactions ORDER BY issue_date DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"transactions"}, false, new Callable<List<BorrowTransaction>>() {
      @Override
      @Nullable
      public List<BorrowTransaction> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfBookId = CursorUtil.getColumnIndexOrThrow(_cursor, "book_id");
          final int _cursorIndexOfStudentId = CursorUtil.getColumnIndexOrThrow(_cursor, "student_id");
          final int _cursorIndexOfIssueDate = CursorUtil.getColumnIndexOrThrow(_cursor, "issue_date");
          final int _cursorIndexOfDueDate = CursorUtil.getColumnIndexOrThrow(_cursor, "due_date");
          final int _cursorIndexOfReturnDate = CursorUtil.getColumnIndexOrThrow(_cursor, "return_date");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final List<BorrowTransaction> _result = new ArrayList<BorrowTransaction>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final BorrowTransaction _item;
            _item = new BorrowTransaction();
            _item.id = _cursor.getInt(_cursorIndexOfId);
            _item.bookId = _cursor.getInt(_cursorIndexOfBookId);
            _item.studentId = _cursor.getInt(_cursorIndexOfStudentId);
            _item.issueDate = _cursor.getLong(_cursorIndexOfIssueDate);
            _item.dueDate = _cursor.getLong(_cursorIndexOfDueDate);
            _item.returnDate = _cursor.getLong(_cursorIndexOfReturnDate);
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _item.status = null;
            } else {
              _item.status = _cursor.getString(_cursorIndexOfStatus);
            }
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public LiveData<List<BorrowTransaction>> getTransactionsByStudent(final int studentId) {
    final String _sql = "SELECT * FROM transactions WHERE student_id = ? ORDER BY issue_date DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, studentId);
    return __db.getInvalidationTracker().createLiveData(new String[] {"transactions"}, false, new Callable<List<BorrowTransaction>>() {
      @Override
      @Nullable
      public List<BorrowTransaction> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfBookId = CursorUtil.getColumnIndexOrThrow(_cursor, "book_id");
          final int _cursorIndexOfStudentId = CursorUtil.getColumnIndexOrThrow(_cursor, "student_id");
          final int _cursorIndexOfIssueDate = CursorUtil.getColumnIndexOrThrow(_cursor, "issue_date");
          final int _cursorIndexOfDueDate = CursorUtil.getColumnIndexOrThrow(_cursor, "due_date");
          final int _cursorIndexOfReturnDate = CursorUtil.getColumnIndexOrThrow(_cursor, "return_date");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final List<BorrowTransaction> _result = new ArrayList<BorrowTransaction>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final BorrowTransaction _item;
            _item = new BorrowTransaction();
            _item.id = _cursor.getInt(_cursorIndexOfId);
            _item.bookId = _cursor.getInt(_cursorIndexOfBookId);
            _item.studentId = _cursor.getInt(_cursorIndexOfStudentId);
            _item.issueDate = _cursor.getLong(_cursorIndexOfIssueDate);
            _item.dueDate = _cursor.getLong(_cursorIndexOfDueDate);
            _item.returnDate = _cursor.getLong(_cursorIndexOfReturnDate);
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _item.status = null;
            } else {
              _item.status = _cursor.getString(_cursorIndexOfStatus);
            }
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public BorrowTransaction getActiveTransactionForBook(final int bookId) {
    final String _sql = "SELECT * FROM transactions WHERE book_id = ? AND status = 'ISSUED' LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, bookId);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfBookId = CursorUtil.getColumnIndexOrThrow(_cursor, "book_id");
      final int _cursorIndexOfStudentId = CursorUtil.getColumnIndexOrThrow(_cursor, "student_id");
      final int _cursorIndexOfIssueDate = CursorUtil.getColumnIndexOrThrow(_cursor, "issue_date");
      final int _cursorIndexOfDueDate = CursorUtil.getColumnIndexOrThrow(_cursor, "due_date");
      final int _cursorIndexOfReturnDate = CursorUtil.getColumnIndexOrThrow(_cursor, "return_date");
      final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
      final BorrowTransaction _result;
      if (_cursor.moveToFirst()) {
        _result = new BorrowTransaction();
        _result.id = _cursor.getInt(_cursorIndexOfId);
        _result.bookId = _cursor.getInt(_cursorIndexOfBookId);
        _result.studentId = _cursor.getInt(_cursorIndexOfStudentId);
        _result.issueDate = _cursor.getLong(_cursorIndexOfIssueDate);
        _result.dueDate = _cursor.getLong(_cursorIndexOfDueDate);
        _result.returnDate = _cursor.getLong(_cursorIndexOfReturnDate);
        if (_cursor.isNull(_cursorIndexOfStatus)) {
          _result.status = null;
        } else {
          _result.status = _cursor.getString(_cursorIndexOfStatus);
        }
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public LiveData<List<BorrowTransaction>> getOverdueTransactions(final long now) {
    final String _sql = "SELECT * FROM transactions WHERE return_date = 0 AND due_date < ? AND status = 'ISSUED'";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, now);
    return __db.getInvalidationTracker().createLiveData(new String[] {"transactions"}, false, new Callable<List<BorrowTransaction>>() {
      @Override
      @Nullable
      public List<BorrowTransaction> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfBookId = CursorUtil.getColumnIndexOrThrow(_cursor, "book_id");
          final int _cursorIndexOfStudentId = CursorUtil.getColumnIndexOrThrow(_cursor, "student_id");
          final int _cursorIndexOfIssueDate = CursorUtil.getColumnIndexOrThrow(_cursor, "issue_date");
          final int _cursorIndexOfDueDate = CursorUtil.getColumnIndexOrThrow(_cursor, "due_date");
          final int _cursorIndexOfReturnDate = CursorUtil.getColumnIndexOrThrow(_cursor, "return_date");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final List<BorrowTransaction> _result = new ArrayList<BorrowTransaction>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final BorrowTransaction _item;
            _item = new BorrowTransaction();
            _item.id = _cursor.getInt(_cursorIndexOfId);
            _item.bookId = _cursor.getInt(_cursorIndexOfBookId);
            _item.studentId = _cursor.getInt(_cursorIndexOfStudentId);
            _item.issueDate = _cursor.getLong(_cursorIndexOfIssueDate);
            _item.dueDate = _cursor.getLong(_cursorIndexOfDueDate);
            _item.returnDate = _cursor.getLong(_cursorIndexOfReturnDate);
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _item.status = null;
            } else {
              _item.status = _cursor.getString(_cursorIndexOfStatus);
            }
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public List<BorrowTransaction> getOverdueTransactionsSync(final long now) {
    final String _sql = "SELECT * FROM transactions WHERE return_date = 0 AND due_date < ? AND status = 'ISSUED'";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, now);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfBookId = CursorUtil.getColumnIndexOrThrow(_cursor, "book_id");
      final int _cursorIndexOfStudentId = CursorUtil.getColumnIndexOrThrow(_cursor, "student_id");
      final int _cursorIndexOfIssueDate = CursorUtil.getColumnIndexOrThrow(_cursor, "issue_date");
      final int _cursorIndexOfDueDate = CursorUtil.getColumnIndexOrThrow(_cursor, "due_date");
      final int _cursorIndexOfReturnDate = CursorUtil.getColumnIndexOrThrow(_cursor, "return_date");
      final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
      final List<BorrowTransaction> _result = new ArrayList<BorrowTransaction>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final BorrowTransaction _item;
        _item = new BorrowTransaction();
        _item.id = _cursor.getInt(_cursorIndexOfId);
        _item.bookId = _cursor.getInt(_cursorIndexOfBookId);
        _item.studentId = _cursor.getInt(_cursorIndexOfStudentId);
        _item.issueDate = _cursor.getLong(_cursorIndexOfIssueDate);
        _item.dueDate = _cursor.getLong(_cursorIndexOfDueDate);
        _item.returnDate = _cursor.getLong(_cursorIndexOfReturnDate);
        if (_cursor.isNull(_cursorIndexOfStatus)) {
          _item.status = null;
        } else {
          _item.status = _cursor.getString(_cursorIndexOfStatus);
        }
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public LiveData<List<BorrowTransaction>> getActiveTransactions() {
    final String _sql = "SELECT * FROM transactions WHERE return_date = 0 AND status = 'ISSUED'";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"transactions"}, false, new Callable<List<BorrowTransaction>>() {
      @Override
      @Nullable
      public List<BorrowTransaction> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfBookId = CursorUtil.getColumnIndexOrThrow(_cursor, "book_id");
          final int _cursorIndexOfStudentId = CursorUtil.getColumnIndexOrThrow(_cursor, "student_id");
          final int _cursorIndexOfIssueDate = CursorUtil.getColumnIndexOrThrow(_cursor, "issue_date");
          final int _cursorIndexOfDueDate = CursorUtil.getColumnIndexOrThrow(_cursor, "due_date");
          final int _cursorIndexOfReturnDate = CursorUtil.getColumnIndexOrThrow(_cursor, "return_date");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final List<BorrowTransaction> _result = new ArrayList<BorrowTransaction>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final BorrowTransaction _item;
            _item = new BorrowTransaction();
            _item.id = _cursor.getInt(_cursorIndexOfId);
            _item.bookId = _cursor.getInt(_cursorIndexOfBookId);
            _item.studentId = _cursor.getInt(_cursorIndexOfStudentId);
            _item.issueDate = _cursor.getLong(_cursorIndexOfIssueDate);
            _item.dueDate = _cursor.getLong(_cursorIndexOfDueDate);
            _item.returnDate = _cursor.getLong(_cursorIndexOfReturnDate);
            if (_cursor.isNull(_cursorIndexOfStatus)) {
              _item.status = null;
            } else {
              _item.status = _cursor.getString(_cursorIndexOfStatus);
            }
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public List<BorrowTransaction> getReservationsForBook(final int bookId) {
    final String _sql = "SELECT * FROM transactions WHERE book_id = ? AND status = 'RESERVED'";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, bookId);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfBookId = CursorUtil.getColumnIndexOrThrow(_cursor, "book_id");
      final int _cursorIndexOfStudentId = CursorUtil.getColumnIndexOrThrow(_cursor, "student_id");
      final int _cursorIndexOfIssueDate = CursorUtil.getColumnIndexOrThrow(_cursor, "issue_date");
      final int _cursorIndexOfDueDate = CursorUtil.getColumnIndexOrThrow(_cursor, "due_date");
      final int _cursorIndexOfReturnDate = CursorUtil.getColumnIndexOrThrow(_cursor, "return_date");
      final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
      final List<BorrowTransaction> _result = new ArrayList<BorrowTransaction>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final BorrowTransaction _item;
        _item = new BorrowTransaction();
        _item.id = _cursor.getInt(_cursorIndexOfId);
        _item.bookId = _cursor.getInt(_cursorIndexOfBookId);
        _item.studentId = _cursor.getInt(_cursorIndexOfStudentId);
        _item.issueDate = _cursor.getLong(_cursorIndexOfIssueDate);
        _item.dueDate = _cursor.getLong(_cursorIndexOfDueDate);
        _item.returnDate = _cursor.getLong(_cursorIndexOfReturnDate);
        if (_cursor.isNull(_cursorIndexOfStatus)) {
          _item.status = null;
        } else {
          _item.status = _cursor.getString(_cursorIndexOfStatus);
        }
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public int getOverdueCount(final long now) {
    final String _sql = "SELECT COUNT(*) FROM transactions WHERE return_date = 0 AND due_date < ? AND status = 'ISSUED'";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, now);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _result;
      if (_cursor.moveToFirst()) {
        _result = _cursor.getInt(0);
      } else {
        _result = 0;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
