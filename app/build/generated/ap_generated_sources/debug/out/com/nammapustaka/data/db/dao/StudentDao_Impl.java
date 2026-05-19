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
import com.nammapustaka.data.db.entities.Student;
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
public final class StudentDao_Impl implements StudentDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<Student> __insertionAdapterOfStudent;

  private final EntityDeletionOrUpdateAdapter<Student> __deletionAdapterOfStudent;

  private final EntityDeletionOrUpdateAdapter<Student> __updateAdapterOfStudent;

  private final SharedSQLiteStatement __preparedStmtOfIncrementBooksRead;

  public StudentDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfStudent = new EntityInsertionAdapter<Student>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `students` (`id`,`name`,`roll_number`,`class_section`,`books_read`,`badges`,`school_code`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Student entity) {
        statement.bindLong(1, entity.id);
        if (entity.name == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.name);
        }
        if (entity.rollNumber == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.rollNumber);
        }
        if (entity.classSection == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.classSection);
        }
        statement.bindLong(5, entity.booksRead);
        if (entity.badges == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.badges);
        }
        if (entity.schoolCode == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.schoolCode);
        }
      }
    };
    this.__deletionAdapterOfStudent = new EntityDeletionOrUpdateAdapter<Student>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `students` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Student entity) {
        statement.bindLong(1, entity.id);
      }
    };
    this.__updateAdapterOfStudent = new EntityDeletionOrUpdateAdapter<Student>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `students` SET `id` = ?,`name` = ?,`roll_number` = ?,`class_section` = ?,`books_read` = ?,`badges` = ?,`school_code` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Student entity) {
        statement.bindLong(1, entity.id);
        if (entity.name == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.name);
        }
        if (entity.rollNumber == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.rollNumber);
        }
        if (entity.classSection == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.classSection);
        }
        statement.bindLong(5, entity.booksRead);
        if (entity.badges == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.badges);
        }
        if (entity.schoolCode == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.schoolCode);
        }
        statement.bindLong(8, entity.id);
      }
    };
    this.__preparedStmtOfIncrementBooksRead = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE students SET books_read = books_read + 1 WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public long insert(final Student student) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      final long _result = __insertionAdapterOfStudent.insertAndReturnId(student);
      __db.setTransactionSuccessful();
      return _result;
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void delete(final Student student) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __deletionAdapterOfStudent.handle(student);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void update(final Student student) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfStudent.handle(student);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void incrementBooksRead(final int studentId) {
    __db.assertNotSuspendingTransaction();
    final SupportSQLiteStatement _stmt = __preparedStmtOfIncrementBooksRead.acquire();
    int _argIndex = 1;
    _stmt.bindLong(_argIndex, studentId);
    try {
      __db.beginTransaction();
      try {
        _stmt.executeUpdateDelete();
        __db.setTransactionSuccessful();
      } finally {
        __db.endTransaction();
      }
    } finally {
      __preparedStmtOfIncrementBooksRead.release(_stmt);
    }
  }

  @Override
  public LiveData<List<Student>> getAllStudents() {
    final String _sql = "SELECT * FROM students ORDER BY name ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"students"}, false, new Callable<List<Student>>() {
      @Override
      @Nullable
      public List<Student> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfRollNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "roll_number");
          final int _cursorIndexOfClassSection = CursorUtil.getColumnIndexOrThrow(_cursor, "class_section");
          final int _cursorIndexOfBooksRead = CursorUtil.getColumnIndexOrThrow(_cursor, "books_read");
          final int _cursorIndexOfBadges = CursorUtil.getColumnIndexOrThrow(_cursor, "badges");
          final int _cursorIndexOfSchoolCode = CursorUtil.getColumnIndexOrThrow(_cursor, "school_code");
          final List<Student> _result = new ArrayList<Student>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Student _item;
            _item = new Student();
            _item.id = _cursor.getInt(_cursorIndexOfId);
            if (_cursor.isNull(_cursorIndexOfName)) {
              _item.name = null;
            } else {
              _item.name = _cursor.getString(_cursorIndexOfName);
            }
            if (_cursor.isNull(_cursorIndexOfRollNumber)) {
              _item.rollNumber = null;
            } else {
              _item.rollNumber = _cursor.getString(_cursorIndexOfRollNumber);
            }
            if (_cursor.isNull(_cursorIndexOfClassSection)) {
              _item.classSection = null;
            } else {
              _item.classSection = _cursor.getString(_cursorIndexOfClassSection);
            }
            _item.booksRead = _cursor.getInt(_cursorIndexOfBooksRead);
            if (_cursor.isNull(_cursorIndexOfBadges)) {
              _item.badges = null;
            } else {
              _item.badges = _cursor.getString(_cursorIndexOfBadges);
            }
            if (_cursor.isNull(_cursorIndexOfSchoolCode)) {
              _item.schoolCode = null;
            } else {
              _item.schoolCode = _cursor.getString(_cursorIndexOfSchoolCode);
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
  public Student getStudentByIdSync(final int id) {
    final String _sql = "SELECT * FROM students WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
      final int _cursorIndexOfRollNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "roll_number");
      final int _cursorIndexOfClassSection = CursorUtil.getColumnIndexOrThrow(_cursor, "class_section");
      final int _cursorIndexOfBooksRead = CursorUtil.getColumnIndexOrThrow(_cursor, "books_read");
      final int _cursorIndexOfBadges = CursorUtil.getColumnIndexOrThrow(_cursor, "badges");
      final int _cursorIndexOfSchoolCode = CursorUtil.getColumnIndexOrThrow(_cursor, "school_code");
      final Student _result;
      if (_cursor.moveToFirst()) {
        _result = new Student();
        _result.id = _cursor.getInt(_cursorIndexOfId);
        if (_cursor.isNull(_cursorIndexOfName)) {
          _result.name = null;
        } else {
          _result.name = _cursor.getString(_cursorIndexOfName);
        }
        if (_cursor.isNull(_cursorIndexOfRollNumber)) {
          _result.rollNumber = null;
        } else {
          _result.rollNumber = _cursor.getString(_cursorIndexOfRollNumber);
        }
        if (_cursor.isNull(_cursorIndexOfClassSection)) {
          _result.classSection = null;
        } else {
          _result.classSection = _cursor.getString(_cursorIndexOfClassSection);
        }
        _result.booksRead = _cursor.getInt(_cursorIndexOfBooksRead);
        if (_cursor.isNull(_cursorIndexOfBadges)) {
          _result.badges = null;
        } else {
          _result.badges = _cursor.getString(_cursorIndexOfBadges);
        }
        if (_cursor.isNull(_cursorIndexOfSchoolCode)) {
          _result.schoolCode = null;
        } else {
          _result.schoolCode = _cursor.getString(_cursorIndexOfSchoolCode);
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
  public Student getStudentByRollAndSchool(final String rollNumber, final String schoolCode) {
    final String _sql = "SELECT * FROM students WHERE roll_number = ? AND school_code = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (rollNumber == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, rollNumber);
    }
    _argIndex = 2;
    if (schoolCode == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, schoolCode);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
      final int _cursorIndexOfRollNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "roll_number");
      final int _cursorIndexOfClassSection = CursorUtil.getColumnIndexOrThrow(_cursor, "class_section");
      final int _cursorIndexOfBooksRead = CursorUtil.getColumnIndexOrThrow(_cursor, "books_read");
      final int _cursorIndexOfBadges = CursorUtil.getColumnIndexOrThrow(_cursor, "badges");
      final int _cursorIndexOfSchoolCode = CursorUtil.getColumnIndexOrThrow(_cursor, "school_code");
      final Student _result;
      if (_cursor.moveToFirst()) {
        _result = new Student();
        _result.id = _cursor.getInt(_cursorIndexOfId);
        if (_cursor.isNull(_cursorIndexOfName)) {
          _result.name = null;
        } else {
          _result.name = _cursor.getString(_cursorIndexOfName);
        }
        if (_cursor.isNull(_cursorIndexOfRollNumber)) {
          _result.rollNumber = null;
        } else {
          _result.rollNumber = _cursor.getString(_cursorIndexOfRollNumber);
        }
        if (_cursor.isNull(_cursorIndexOfClassSection)) {
          _result.classSection = null;
        } else {
          _result.classSection = _cursor.getString(_cursorIndexOfClassSection);
        }
        _result.booksRead = _cursor.getInt(_cursorIndexOfBooksRead);
        if (_cursor.isNull(_cursorIndexOfBadges)) {
          _result.badges = null;
        } else {
          _result.badges = _cursor.getString(_cursorIndexOfBadges);
        }
        if (_cursor.isNull(_cursorIndexOfSchoolCode)) {
          _result.schoolCode = null;
        } else {
          _result.schoolCode = _cursor.getString(_cursorIndexOfSchoolCode);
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
  public LiveData<List<Student>> getLeaderboard() {
    final String _sql = "SELECT * FROM students ORDER BY books_read DESC LIMIT 10";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"students"}, false, new Callable<List<Student>>() {
      @Override
      @Nullable
      public List<Student> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfRollNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "roll_number");
          final int _cursorIndexOfClassSection = CursorUtil.getColumnIndexOrThrow(_cursor, "class_section");
          final int _cursorIndexOfBooksRead = CursorUtil.getColumnIndexOrThrow(_cursor, "books_read");
          final int _cursorIndexOfBadges = CursorUtil.getColumnIndexOrThrow(_cursor, "badges");
          final int _cursorIndexOfSchoolCode = CursorUtil.getColumnIndexOrThrow(_cursor, "school_code");
          final List<Student> _result = new ArrayList<Student>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Student _item;
            _item = new Student();
            _item.id = _cursor.getInt(_cursorIndexOfId);
            if (_cursor.isNull(_cursorIndexOfName)) {
              _item.name = null;
            } else {
              _item.name = _cursor.getString(_cursorIndexOfName);
            }
            if (_cursor.isNull(_cursorIndexOfRollNumber)) {
              _item.rollNumber = null;
            } else {
              _item.rollNumber = _cursor.getString(_cursorIndexOfRollNumber);
            }
            if (_cursor.isNull(_cursorIndexOfClassSection)) {
              _item.classSection = null;
            } else {
              _item.classSection = _cursor.getString(_cursorIndexOfClassSection);
            }
            _item.booksRead = _cursor.getInt(_cursorIndexOfBooksRead);
            if (_cursor.isNull(_cursorIndexOfBadges)) {
              _item.badges = null;
            } else {
              _item.badges = _cursor.getString(_cursorIndexOfBadges);
            }
            if (_cursor.isNull(_cursorIndexOfSchoolCode)) {
              _item.schoolCode = null;
            } else {
              _item.schoolCode = _cursor.getString(_cursorIndexOfSchoolCode);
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
  public LiveData<List<Student>> getLeaderboardBySchool(final String schoolCode) {
    final String _sql = "SELECT * FROM students WHERE school_code = ? ORDER BY books_read DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (schoolCode == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, schoolCode);
    }
    return __db.getInvalidationTracker().createLiveData(new String[] {"students"}, false, new Callable<List<Student>>() {
      @Override
      @Nullable
      public List<Student> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfRollNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "roll_number");
          final int _cursorIndexOfClassSection = CursorUtil.getColumnIndexOrThrow(_cursor, "class_section");
          final int _cursorIndexOfBooksRead = CursorUtil.getColumnIndexOrThrow(_cursor, "books_read");
          final int _cursorIndexOfBadges = CursorUtil.getColumnIndexOrThrow(_cursor, "badges");
          final int _cursorIndexOfSchoolCode = CursorUtil.getColumnIndexOrThrow(_cursor, "school_code");
          final List<Student> _result = new ArrayList<Student>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final Student _item;
            _item = new Student();
            _item.id = _cursor.getInt(_cursorIndexOfId);
            if (_cursor.isNull(_cursorIndexOfName)) {
              _item.name = null;
            } else {
              _item.name = _cursor.getString(_cursorIndexOfName);
            }
            if (_cursor.isNull(_cursorIndexOfRollNumber)) {
              _item.rollNumber = null;
            } else {
              _item.rollNumber = _cursor.getString(_cursorIndexOfRollNumber);
            }
            if (_cursor.isNull(_cursorIndexOfClassSection)) {
              _item.classSection = null;
            } else {
              _item.classSection = _cursor.getString(_cursorIndexOfClassSection);
            }
            _item.booksRead = _cursor.getInt(_cursorIndexOfBooksRead);
            if (_cursor.isNull(_cursorIndexOfBadges)) {
              _item.badges = null;
            } else {
              _item.badges = _cursor.getString(_cursorIndexOfBadges);
            }
            if (_cursor.isNull(_cursorIndexOfSchoolCode)) {
              _item.schoolCode = null;
            } else {
              _item.schoolCode = _cursor.getString(_cursorIndexOfSchoolCode);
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
  public int getTotalStudentCount() {
    final String _sql = "SELECT COUNT(*) FROM students";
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
