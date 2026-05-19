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
import com.nammapustaka.data.db.entities.Book;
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
public final class BookDao_Impl implements BookDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Book> __insertionAdapterOfBook;

  private final EntityDeletionOrUpdateAdapter<Book> __deletionAdapterOfBook;

  private final EntityDeletionOrUpdateAdapter<Book> __updateAdapterOfBook;

  private final SharedSQLiteStatement __preparedStmtOfIncrementIssued;

  private final SharedSQLiteStatement __preparedStmtOfDecrementIssued;

  private final SharedSQLiteStatement __preparedStmtOfUpdateKannadaSummary;

  public BookDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfBook = new EntityInsertionAdapter<Book>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `books` (`id`,`title`,`author`,`category`,`total_copies`,`issued_copies`,`cover_image_path`,`qr_data`,`kannada_summary`,`description`,`added_date`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Book entity) {
        statement.bindLong(1, entity.id);
        if (entity.title == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.title);
        }
        if (entity.author == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.author);
        }
        if (entity.category == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.category);
        }
        statement.bindLong(5, entity.totalCopies);
        statement.bindLong(6, entity.issuedCopies);
        if (entity.coverImagePath == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.coverImagePath);
        }
        if (entity.qrData == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.qrData);
        }
        if (entity.kannadaSummary == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.kannadaSummary);
        }
        if (entity.description == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.description);
        }
        statement.bindLong(11, entity.addedDate);
      }
    };
    this.__deletionAdapterOfBook = new EntityDeletionOrUpdateAdapter<Book>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `books` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Book entity) {
        statement.bindLong(1, entity.id);
      }
    };
    this.__updateAdapterOfBook = new EntityDeletionOrUpdateAdapter<Book>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `books` SET `id` = ?,`title` = ?,`author` = ?,`category` = ?,`total_copies` = ?,`issued_copies` = ?,`cover_image_path` = ?,`qr_data` = ?,`kannada_summary` = ?,`description` = ?,`added_date` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Book entity) {
        statement.bindLong(1, entity.id);
        if (entity.title == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.title);
        }
        if (entity.author == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.author);
        }
        if (entity.category == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.category);
        }
        statement.bindLong(5, entity.totalCopies);
        statement.bindLong(6, entity.issuedCopies);
        if (entity.coverImagePath == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.coverImagePath);
        }
        if (entity.qrData == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.qrData);
        }
        if (entity.kannadaSummary == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.kannadaSummary);
        }
        if (entity.description == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.description);
        }
        statement.bindLong(11, entity.addedDate);
        statement.bindLong(12, entity.id);
      }
    };
    this.__preparedStmtOfIncrementIssued = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE books SET issued_copies = issued_copies + 1 WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDecrementIssued = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE books SET issued_copies = MAX(0, issued_copies - 1) WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateKannadaSummary = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE books SET kannada_summary = ? WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public long insert(final Book book) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long _result = __insertionAdapterOfBook.insertAndReturnId(book);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void delete(final Book book) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __deletionAdapterOfBook.handle(book);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void update(final Book book) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfBook.handle(book);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void incrementIssued(final int bookId) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfIncrementIssued.acquire();
    int _argIndex = 1;
    _stmt.bindLong(_argIndex, bookId);
    try {
      __db.beginTransaction();
      try {
        _stmt.executeUpdateDelete();
        __db.setTransactionSuccessful();
      } finally {
        __db.endTransaction();
      }
    } finally {
      __preparedStmtOfIncrementIssued.release(_stmt);
    }
  }

  @Override
  public void decrementIssued(final int bookId) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfDecrementIssued.acquire();
    int _argIndex = 1;
    _stmt.bindLong(_argIndex, bookId);
    try {
      __db.beginTransaction();
      try {
        _stmt.executeUpdateDelete();
        __db.setTransactionSuccessful();
      } finally {
        __db.endTransaction();
      }
    } finally {
      __preparedStmtOfDecrementIssued.release(_stmt);
    }
  }

  @Override
  public void updateKannadaSummary(final int bookId, final String summary) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateKannadaSummary.acquire();
    int _argIndex = 1;
    if (summary == null) {
      _stmt.bindNull(_argIndex);
    } else {
      _stmt.bindString(_argIndex, summary);
    }
    _argIndex = 2;
    _stmt.bindLong(_argIndex, bookId);
    try {
      __db.beginTransaction();
      try {
        _stmt.executeUpdateDelete();
        __db.setTransactionSuccessful();
      } finally {
        __db.endTransaction();
      }
    } finally {
      __preparedStmtOfUpdateKannadaSummary.release(_stmt);
    }
  }

  @Override
  public LiveData<List<Book>> getAllBooks() {
    final String _sql = "SELECT * FROM books ORDER BY title ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"books"}, false, new Callable<List<Book>>() {
      @Override
      @Nullable
      public List<Book> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfAuthor = CursorUtil.getColumnIndexOrThrow(_cursor, "author");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfTotalCopies = CursorUtil.getColumnIndexOrThrow(_cursor, "total_copies");
          final int _cursorIndexOfIssuedCopies = CursorUtil.getColumnIndexOrThrow(_cursor, "issued_copies");
          final int _cursorIndexOfCoverImagePath = CursorUtil.getColumnIndexOrThrow(_cursor, "cover_image_path");
          final int _cursorIndexOfQrData = CursorUtil.getColumnIndexOrThrow(_cursor, "qr_data");
          final int _cursorIndexOfKannadaSummary = CursorUtil.getColumnIndexOrThrow(_cursor, "kannada_summary");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfAddedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "added_date");
          final List<Book> _result = new ArrayList<Book>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Book _item;
            _item = new Book();
            _item.id = _cursor.getInt(_cursorIndexOfId);
            if (_cursor.isNull(_cursorIndexOfTitle)) {
              _item.title = null;
            } else {
              _item.title = _cursor.getString(_cursorIndexOfTitle);
            }
            if (_cursor.isNull(_cursorIndexOfAuthor)) {
              _item.author = null;
            } else {
              _item.author = _cursor.getString(_cursorIndexOfAuthor);
            }
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _item.category = null;
            } else {
              _item.category = _cursor.getString(_cursorIndexOfCategory);
            }
            _item.totalCopies = _cursor.getInt(_cursorIndexOfTotalCopies);
            _item.issuedCopies = _cursor.getInt(_cursorIndexOfIssuedCopies);
            if (_cursor.isNull(_cursorIndexOfCoverImagePath)) {
              _item.coverImagePath = null;
            } else {
              _item.coverImagePath = _cursor.getString(_cursorIndexOfCoverImagePath);
            }
            if (_cursor.isNull(_cursorIndexOfQrData)) {
              _item.qrData = null;
            } else {
              _item.qrData = _cursor.getString(_cursorIndexOfQrData);
            }
            if (_cursor.isNull(_cursorIndexOfKannadaSummary)) {
              _item.kannadaSummary = null;
            } else {
              _item.kannadaSummary = _cursor.getString(_cursorIndexOfKannadaSummary);
            }
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _item.description = null;
            } else {
              _item.description = _cursor.getString(_cursorIndexOfDescription);
            }
            _item.addedDate = _cursor.getLong(_cursorIndexOfAddedDate);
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
  public LiveData<Book> getBookById(final int id) {
    final String _sql = "SELECT * FROM books WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    return __db.getInvalidationTracker().createLiveData(new String[] {"books"}, false, new Callable<Book>() {
      @Override
      @Nullable
      public Book call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfAuthor = CursorUtil.getColumnIndexOrThrow(_cursor, "author");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfTotalCopies = CursorUtil.getColumnIndexOrThrow(_cursor, "total_copies");
          final int _cursorIndexOfIssuedCopies = CursorUtil.getColumnIndexOrThrow(_cursor, "issued_copies");
          final int _cursorIndexOfCoverImagePath = CursorUtil.getColumnIndexOrThrow(_cursor, "cover_image_path");
          final int _cursorIndexOfQrData = CursorUtil.getColumnIndexOrThrow(_cursor, "qr_data");
          final int _cursorIndexOfKannadaSummary = CursorUtil.getColumnIndexOrThrow(_cursor, "kannada_summary");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfAddedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "added_date");
          final Book _result;
          if (_cursor.moveToFirst()) {
            _result = new Book();
            _result.id = _cursor.getInt(_cursorIndexOfId);
            if (_cursor.isNull(_cursorIndexOfTitle)) {
              _result.title = null;
            } else {
              _result.title = _cursor.getString(_cursorIndexOfTitle);
            }
            if (_cursor.isNull(_cursorIndexOfAuthor)) {
              _result.author = null;
            } else {
              _result.author = _cursor.getString(_cursorIndexOfAuthor);
            }
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _result.category = null;
            } else {
              _result.category = _cursor.getString(_cursorIndexOfCategory);
            }
            _result.totalCopies = _cursor.getInt(_cursorIndexOfTotalCopies);
            _result.issuedCopies = _cursor.getInt(_cursorIndexOfIssuedCopies);
            if (_cursor.isNull(_cursorIndexOfCoverImagePath)) {
              _result.coverImagePath = null;
            } else {
              _result.coverImagePath = _cursor.getString(_cursorIndexOfCoverImagePath);
            }
            if (_cursor.isNull(_cursorIndexOfQrData)) {
              _result.qrData = null;
            } else {
              _result.qrData = _cursor.getString(_cursorIndexOfQrData);
            }
            if (_cursor.isNull(_cursorIndexOfKannadaSummary)) {
              _result.kannadaSummary = null;
            } else {
              _result.kannadaSummary = _cursor.getString(_cursorIndexOfKannadaSummary);
            }
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _result.description = null;
            } else {
              _result.description = _cursor.getString(_cursorIndexOfDescription);
            }
            _result.addedDate = _cursor.getLong(_cursorIndexOfAddedDate);
          } else {
            _result = null;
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
  public Book getBookByIdSync(final int id) {
    final String _sql = "SELECT * FROM books WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
      final int _cursorIndexOfAuthor = CursorUtil.getColumnIndexOrThrow(_cursor, "author");
      final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
      final int _cursorIndexOfTotalCopies = CursorUtil.getColumnIndexOrThrow(_cursor, "total_copies");
      final int _cursorIndexOfIssuedCopies = CursorUtil.getColumnIndexOrThrow(_cursor, "issued_copies");
      final int _cursorIndexOfCoverImagePath = CursorUtil.getColumnIndexOrThrow(_cursor, "cover_image_path");
      final int _cursorIndexOfQrData = CursorUtil.getColumnIndexOrThrow(_cursor, "qr_data");
      final int _cursorIndexOfKannadaSummary = CursorUtil.getColumnIndexOrThrow(_cursor, "kannada_summary");
      final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
      final int _cursorIndexOfAddedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "added_date");
      final Book _result;
      if (_cursor.moveToFirst()) {
        _result = new Book();
        _result.id = _cursor.getInt(_cursorIndexOfId);
        if (_cursor.isNull(_cursorIndexOfTitle)) {
          _result.title = null;
        } else {
          _result.title = _cursor.getString(_cursorIndexOfTitle);
        }
        if (_cursor.isNull(_cursorIndexOfAuthor)) {
          _result.author = null;
        } else {
          _result.author = _cursor.getString(_cursorIndexOfAuthor);
        }
        if (_cursor.isNull(_cursorIndexOfCategory)) {
          _result.category = null;
        } else {
          _result.category = _cursor.getString(_cursorIndexOfCategory);
        }
        _result.totalCopies = _cursor.getInt(_cursorIndexOfTotalCopies);
        _result.issuedCopies = _cursor.getInt(_cursorIndexOfIssuedCopies);
        if (_cursor.isNull(_cursorIndexOfCoverImagePath)) {
          _result.coverImagePath = null;
        } else {
          _result.coverImagePath = _cursor.getString(_cursorIndexOfCoverImagePath);
        }
        if (_cursor.isNull(_cursorIndexOfQrData)) {
          _result.qrData = null;
        } else {
          _result.qrData = _cursor.getString(_cursorIndexOfQrData);
        }
        if (_cursor.isNull(_cursorIndexOfKannadaSummary)) {
          _result.kannadaSummary = null;
        } else {
          _result.kannadaSummary = _cursor.getString(_cursorIndexOfKannadaSummary);
        }
        if (_cursor.isNull(_cursorIndexOfDescription)) {
          _result.description = null;
        } else {
          _result.description = _cursor.getString(_cursorIndexOfDescription);
        }
        _result.addedDate = _cursor.getLong(_cursorIndexOfAddedDate);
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
  public Book getBookByQr(final String qrData) {
    final String _sql = "SELECT * FROM books WHERE qr_data = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (qrData == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, qrData);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
      final int _cursorIndexOfAuthor = CursorUtil.getColumnIndexOrThrow(_cursor, "author");
      final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
      final int _cursorIndexOfTotalCopies = CursorUtil.getColumnIndexOrThrow(_cursor, "total_copies");
      final int _cursorIndexOfIssuedCopies = CursorUtil.getColumnIndexOrThrow(_cursor, "issued_copies");
      final int _cursorIndexOfCoverImagePath = CursorUtil.getColumnIndexOrThrow(_cursor, "cover_image_path");
      final int _cursorIndexOfQrData = CursorUtil.getColumnIndexOrThrow(_cursor, "qr_data");
      final int _cursorIndexOfKannadaSummary = CursorUtil.getColumnIndexOrThrow(_cursor, "kannada_summary");
      final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
      final int _cursorIndexOfAddedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "added_date");
      final Book _result;
      if (_cursor.moveToFirst()) {
        _result = new Book();
        _result.id = _cursor.getInt(_cursorIndexOfId);
        if (_cursor.isNull(_cursorIndexOfTitle)) {
          _result.title = null;
        } else {
          _result.title = _cursor.getString(_cursorIndexOfTitle);
        }
        if (_cursor.isNull(_cursorIndexOfAuthor)) {
          _result.author = null;
        } else {
          _result.author = _cursor.getString(_cursorIndexOfAuthor);
        }
        if (_cursor.isNull(_cursorIndexOfCategory)) {
          _result.category = null;
        } else {
          _result.category = _cursor.getString(_cursorIndexOfCategory);
        }
        _result.totalCopies = _cursor.getInt(_cursorIndexOfTotalCopies);
        _result.issuedCopies = _cursor.getInt(_cursorIndexOfIssuedCopies);
        if (_cursor.isNull(_cursorIndexOfCoverImagePath)) {
          _result.coverImagePath = null;
        } else {
          _result.coverImagePath = _cursor.getString(_cursorIndexOfCoverImagePath);
        }
        if (_cursor.isNull(_cursorIndexOfQrData)) {
          _result.qrData = null;
        } else {
          _result.qrData = _cursor.getString(_cursorIndexOfQrData);
        }
        if (_cursor.isNull(_cursorIndexOfKannadaSummary)) {
          _result.kannadaSummary = null;
        } else {
          _result.kannadaSummary = _cursor.getString(_cursorIndexOfKannadaSummary);
        }
        if (_cursor.isNull(_cursorIndexOfDescription)) {
          _result.description = null;
        } else {
          _result.description = _cursor.getString(_cursorIndexOfDescription);
        }
        _result.addedDate = _cursor.getLong(_cursorIndexOfAddedDate);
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
  public LiveData<List<Book>> searchBooks(final String query) {
    final String _sql = "SELECT * FROM books WHERE title LIKE '%' || ? || '%' OR author LIKE '%' || ? || '%' ORDER BY title ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (query == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, query);
    }
    _argIndex = 2;
    if (query == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, query);
    }
    return __db.getInvalidationTracker().createLiveData(new String[] {"books"}, false, new Callable<List<Book>>() {
      @Override
      @Nullable
      public List<Book> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfAuthor = CursorUtil.getColumnIndexOrThrow(_cursor, "author");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfTotalCopies = CursorUtil.getColumnIndexOrThrow(_cursor, "total_copies");
          final int _cursorIndexOfIssuedCopies = CursorUtil.getColumnIndexOrThrow(_cursor, "issued_copies");
          final int _cursorIndexOfCoverImagePath = CursorUtil.getColumnIndexOrThrow(_cursor, "cover_image_path");
          final int _cursorIndexOfQrData = CursorUtil.getColumnIndexOrThrow(_cursor, "qr_data");
          final int _cursorIndexOfKannadaSummary = CursorUtil.getColumnIndexOrThrow(_cursor, "kannada_summary");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfAddedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "added_date");
          final List<Book> _result = new ArrayList<Book>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Book _item;
            _item = new Book();
            _item.id = _cursor.getInt(_cursorIndexOfId);
            if (_cursor.isNull(_cursorIndexOfTitle)) {
              _item.title = null;
            } else {
              _item.title = _cursor.getString(_cursorIndexOfTitle);
            }
            if (_cursor.isNull(_cursorIndexOfAuthor)) {
              _item.author = null;
            } else {
              _item.author = _cursor.getString(_cursorIndexOfAuthor);
            }
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _item.category = null;
            } else {
              _item.category = _cursor.getString(_cursorIndexOfCategory);
            }
            _item.totalCopies = _cursor.getInt(_cursorIndexOfTotalCopies);
            _item.issuedCopies = _cursor.getInt(_cursorIndexOfIssuedCopies);
            if (_cursor.isNull(_cursorIndexOfCoverImagePath)) {
              _item.coverImagePath = null;
            } else {
              _item.coverImagePath = _cursor.getString(_cursorIndexOfCoverImagePath);
            }
            if (_cursor.isNull(_cursorIndexOfQrData)) {
              _item.qrData = null;
            } else {
              _item.qrData = _cursor.getString(_cursorIndexOfQrData);
            }
            if (_cursor.isNull(_cursorIndexOfKannadaSummary)) {
              _item.kannadaSummary = null;
            } else {
              _item.kannadaSummary = _cursor.getString(_cursorIndexOfKannadaSummary);
            }
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _item.description = null;
            } else {
              _item.description = _cursor.getString(_cursorIndexOfDescription);
            }
            _item.addedDate = _cursor.getLong(_cursorIndexOfAddedDate);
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
  public LiveData<List<Book>> getBooksByCategory(final String category) {
    final String _sql = "SELECT * FROM books WHERE category = ? ORDER BY title ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (category == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, category);
    }
    return __db.getInvalidationTracker().createLiveData(new String[] {"books"}, false, new Callable<List<Book>>() {
      @Override
      @Nullable
      public List<Book> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfAuthor = CursorUtil.getColumnIndexOrThrow(_cursor, "author");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfTotalCopies = CursorUtil.getColumnIndexOrThrow(_cursor, "total_copies");
          final int _cursorIndexOfIssuedCopies = CursorUtil.getColumnIndexOrThrow(_cursor, "issued_copies");
          final int _cursorIndexOfCoverImagePath = CursorUtil.getColumnIndexOrThrow(_cursor, "cover_image_path");
          final int _cursorIndexOfQrData = CursorUtil.getColumnIndexOrThrow(_cursor, "qr_data");
          final int _cursorIndexOfKannadaSummary = CursorUtil.getColumnIndexOrThrow(_cursor, "kannada_summary");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfAddedDate = CursorUtil.getColumnIndexOrThrow(_cursor, "added_date");
          final List<Book> _result = new ArrayList<Book>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Book _item;
            _item = new Book();
            _item.id = _cursor.getInt(_cursorIndexOfId);
            if (_cursor.isNull(_cursorIndexOfTitle)) {
              _item.title = null;
            } else {
              _item.title = _cursor.getString(_cursorIndexOfTitle);
            }
            if (_cursor.isNull(_cursorIndexOfAuthor)) {
              _item.author = null;
            } else {
              _item.author = _cursor.getString(_cursorIndexOfAuthor);
            }
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _item.category = null;
            } else {
              _item.category = _cursor.getString(_cursorIndexOfCategory);
            }
            _item.totalCopies = _cursor.getInt(_cursorIndexOfTotalCopies);
            _item.issuedCopies = _cursor.getInt(_cursorIndexOfIssuedCopies);
            if (_cursor.isNull(_cursorIndexOfCoverImagePath)) {
              _item.coverImagePath = null;
            } else {
              _item.coverImagePath = _cursor.getString(_cursorIndexOfCoverImagePath);
            }
            if (_cursor.isNull(_cursorIndexOfQrData)) {
              _item.qrData = null;
            } else {
              _item.qrData = _cursor.getString(_cursorIndexOfQrData);
            }
            if (_cursor.isNull(_cursorIndexOfKannadaSummary)) {
              _item.kannadaSummary = null;
            } else {
              _item.kannadaSummary = _cursor.getString(_cursorIndexOfKannadaSummary);
            }
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _item.description = null;
            } else {
              _item.description = _cursor.getString(_cursorIndexOfDescription);
            }
            _item.addedDate = _cursor.getLong(_cursorIndexOfAddedDate);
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
  public int getTotalBookCount() {
    final String _sql = "SELECT COUNT(*) FROM books";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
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

  @Override
  public int getTotalIssuedCount() {
    final String _sql = "SELECT SUM(issued_copies) FROM books";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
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
