package com.nammapustaka.data.db.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.nammapustaka.data.db.entities.Review;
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
public final class ReviewDao_Impl implements ReviewDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Review> __insertionAdapterOfReview;

  public ReviewDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfReview = new EntityInsertionAdapter<Review>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `reviews` (`id`,`book_id`,`student_id`,`rating`,`review_text`,`review_date`) VALUES (nullif(?, 0),?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Review entity) {
        statement.bindLong(1, entity.id);
        statement.bindLong(2, entity.bookId);
        statement.bindLong(3, entity.studentId);
        statement.bindLong(4, entity.rating);
        if (entity.reviewText == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.reviewText);
        }
        statement.bindLong(6, entity.reviewDate);
      }
    };
  }

  @Override
  public long insert(final Review review) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long _result = __insertionAdapterOfReview.insertAndReturnId(review);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public LiveData<List<Review>> getReviewsForBook(final int bookId) {
    final String _sql = "SELECT * FROM reviews WHERE book_id = ? ORDER BY review_date DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, bookId);
    return __db.getInvalidationTracker().createLiveData(new String[] {"reviews"}, false, new Callable<List<Review>>() {
      @Override
      @Nullable
      public List<Review> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfBookId = CursorUtil.getColumnIndexOrThrow(_cursor, "book_id");
          final int _cursorIndexOfStudentId = CursorUtil.getColumnIndexOrThrow(_cursor, "student_id");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfReviewText = CursorUtil.getColumnIndexOrThrow(_cursor, "review_text");
          final int _cursorIndexOfReviewDate = CursorUtil.getColumnIndexOrThrow(_cursor, "review_date");
          final List<Review> _result = new ArrayList<Review>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Review _item;
            _item = new Review();
            _item.id = _cursor.getInt(_cursorIndexOfId);
            _item.bookId = _cursor.getInt(_cursorIndexOfBookId);
            _item.studentId = _cursor.getInt(_cursorIndexOfStudentId);
            _item.rating = _cursor.getInt(_cursorIndexOfRating);
            if (_cursor.isNull(_cursorIndexOfReviewText)) {
              _item.reviewText = null;
            } else {
              _item.reviewText = _cursor.getString(_cursorIndexOfReviewText);
            }
            _item.reviewDate = _cursor.getLong(_cursorIndexOfReviewDate);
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
  public LiveData<List<Review>> getReviewsByStudent(final int studentId) {
    final String _sql = "SELECT * FROM reviews WHERE student_id = ? ORDER BY review_date DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, studentId);
    return __db.getInvalidationTracker().createLiveData(new String[] {"reviews"}, false, new Callable<List<Review>>() {
      @Override
      @Nullable
      public List<Review> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfBookId = CursorUtil.getColumnIndexOrThrow(_cursor, "book_id");
          final int _cursorIndexOfStudentId = CursorUtil.getColumnIndexOrThrow(_cursor, "student_id");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfReviewText = CursorUtil.getColumnIndexOrThrow(_cursor, "review_text");
          final int _cursorIndexOfReviewDate = CursorUtil.getColumnIndexOrThrow(_cursor, "review_date");
          final List<Review> _result = new ArrayList<Review>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Review _item;
            _item = new Review();
            _item.id = _cursor.getInt(_cursorIndexOfId);
            _item.bookId = _cursor.getInt(_cursorIndexOfBookId);
            _item.studentId = _cursor.getInt(_cursorIndexOfStudentId);
            _item.rating = _cursor.getInt(_cursorIndexOfRating);
            if (_cursor.isNull(_cursorIndexOfReviewText)) {
              _item.reviewText = null;
            } else {
              _item.reviewText = _cursor.getString(_cursorIndexOfReviewText);
            }
            _item.reviewDate = _cursor.getLong(_cursorIndexOfReviewDate);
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
  public float getAverageRatingForBook(final int bookId) {
    final String _sql = "SELECT AVG(rating) FROM reviews WHERE book_id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, bookId);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final float _result;
      if (_cursor.moveToFirst()) {
        _result = _cursor.getFloat(0);
      } else {
        _result = 0f;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public Review getReviewByBookAndStudent(final int bookId, final int studentId) {
    final String _sql = "SELECT * FROM reviews WHERE book_id = ? AND student_id = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, bookId);
    _argIndex = 2;
    _statement.bindLong(_argIndex, studentId);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfBookId = CursorUtil.getColumnIndexOrThrow(_cursor, "book_id");
      final int _cursorIndexOfStudentId = CursorUtil.getColumnIndexOrThrow(_cursor, "student_id");
      final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
      final int _cursorIndexOfReviewText = CursorUtil.getColumnIndexOrThrow(_cursor, "review_text");
      final int _cursorIndexOfReviewDate = CursorUtil.getColumnIndexOrThrow(_cursor, "review_date");
      final Review _result;
      if (_cursor.moveToFirst()) {
        _result = new Review();
        _result.id = _cursor.getInt(_cursorIndexOfId);
        _result.bookId = _cursor.getInt(_cursorIndexOfBookId);
        _result.studentId = _cursor.getInt(_cursorIndexOfStudentId);
        _result.rating = _cursor.getInt(_cursorIndexOfRating);
        if (_cursor.isNull(_cursorIndexOfReviewText)) {
          _result.reviewText = null;
        } else {
          _result.reviewText = _cursor.getString(_cursorIndexOfReviewText);
        }
        _result.reviewDate = _cursor.getLong(_cursorIndexOfReviewDate);
      } else {
        _result = null;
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
