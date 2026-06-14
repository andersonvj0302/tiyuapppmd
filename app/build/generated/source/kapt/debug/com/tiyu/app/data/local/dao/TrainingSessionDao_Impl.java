package com.tiyu.app.data.local.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.tiyu.app.data.local.Converters;
import com.tiyu.app.data.local.entity.TrainingSessionEntity;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class TrainingSessionDao_Impl implements TrainingSessionDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<TrainingSessionEntity> __insertionAdapterOfTrainingSessionEntity;

  private final Converters __converters = new Converters();

  public TrainingSessionDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfTrainingSessionEntity = new EntityInsertionAdapter<TrainingSessionEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `training_sessions` (`id`,`userId`,`title`,`durationMinutes`,`distanceKm`,`repetitions`,`activityDate`,`icon`,`startTimeEpochMs`,`motionAverage`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final TrainingSessionEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getUserId());
        if (entity.getTitle() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getTitle());
        }
        statement.bindLong(4, entity.getDurationMinutes());
        statement.bindDouble(5, entity.getDistanceKm());
        statement.bindLong(6, entity.getRepetitions());
        final String _tmp = __converters.fromLocalDate(entity.getActivityDate());
        if (_tmp == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, _tmp);
        }
        if (entity.getIcon() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getIcon());
        }
        statement.bindLong(9, entity.getStartTimeEpochMs());
        statement.bindDouble(10, entity.getMotionAverage());
      }
    };
  }

  @Override
  public Object insertAll(final List<TrainingSessionEntity> items,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfTrainingSessionEntity.insert(items);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insert(final TrainingSessionEntity item,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfTrainingSessionEntity.insertAndReturnId(item);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public LiveData<List<TrainingSessionEntity>> observeRecentByUser(final long userId) {
    final String _sql = "SELECT * FROM training_sessions WHERE userId = ? ORDER BY activityDate DESC, id DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, userId);
    return __db.getInvalidationTracker().createLiveData(new String[] {"training_sessions"}, false, new Callable<List<TrainingSessionEntity>>() {
      @Override
      @Nullable
      public List<TrainingSessionEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDurationMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "durationMinutes");
          final int _cursorIndexOfDistanceKm = CursorUtil.getColumnIndexOrThrow(_cursor, "distanceKm");
          final int _cursorIndexOfRepetitions = CursorUtil.getColumnIndexOrThrow(_cursor, "repetitions");
          final int _cursorIndexOfActivityDate = CursorUtil.getColumnIndexOrThrow(_cursor, "activityDate");
          final int _cursorIndexOfIcon = CursorUtil.getColumnIndexOrThrow(_cursor, "icon");
          final int _cursorIndexOfStartTimeEpochMs = CursorUtil.getColumnIndexOrThrow(_cursor, "startTimeEpochMs");
          final int _cursorIndexOfMotionAverage = CursorUtil.getColumnIndexOrThrow(_cursor, "motionAverage");
          final List<TrainingSessionEntity> _result = new ArrayList<TrainingSessionEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final TrainingSessionEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpUserId;
            _tmpUserId = _cursor.getLong(_cursorIndexOfUserId);
            final String _tmpTitle;
            if (_cursor.isNull(_cursorIndexOfTitle)) {
              _tmpTitle = null;
            } else {
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            }
            final int _tmpDurationMinutes;
            _tmpDurationMinutes = _cursor.getInt(_cursorIndexOfDurationMinutes);
            final double _tmpDistanceKm;
            _tmpDistanceKm = _cursor.getDouble(_cursorIndexOfDistanceKm);
            final int _tmpRepetitions;
            _tmpRepetitions = _cursor.getInt(_cursorIndexOfRepetitions);
            final LocalDate _tmpActivityDate;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfActivityDate)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfActivityDate);
            }
            _tmpActivityDate = __converters.toLocalDate(_tmp);
            final String _tmpIcon;
            if (_cursor.isNull(_cursorIndexOfIcon)) {
              _tmpIcon = null;
            } else {
              _tmpIcon = _cursor.getString(_cursorIndexOfIcon);
            }
            final long _tmpStartTimeEpochMs;
            _tmpStartTimeEpochMs = _cursor.getLong(_cursorIndexOfStartTimeEpochMs);
            final float _tmpMotionAverage;
            _tmpMotionAverage = _cursor.getFloat(_cursorIndexOfMotionAverage);
            _item = new TrainingSessionEntity(_tmpId,_tmpUserId,_tmpTitle,_tmpDurationMinutes,_tmpDistanceKm,_tmpRepetitions,_tmpActivityDate,_tmpIcon,_tmpStartTimeEpochMs,_tmpMotionAverage);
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
  public Object countByUser(final long userId, final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM training_sessions WHERE userId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, userId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final Integer _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getInt(0);
            }
            _result = _tmp;
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Object getByUserAndDate(final long userId, final LocalDate date,
      final Continuation<? super List<TrainingSessionEntity>> $completion) {
    final String _sql = "SELECT * FROM training_sessions WHERE userId = ? AND activityDate = ? ORDER BY startTimeEpochMs ASC, id ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, userId);
    _argIndex = 2;
    final String _tmp = __converters.fromLocalDate(date);
    if (_tmp == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, _tmp);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<TrainingSessionEntity>>() {
      @Override
      @NonNull
      public List<TrainingSessionEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDurationMinutes = CursorUtil.getColumnIndexOrThrow(_cursor, "durationMinutes");
          final int _cursorIndexOfDistanceKm = CursorUtil.getColumnIndexOrThrow(_cursor, "distanceKm");
          final int _cursorIndexOfRepetitions = CursorUtil.getColumnIndexOrThrow(_cursor, "repetitions");
          final int _cursorIndexOfActivityDate = CursorUtil.getColumnIndexOrThrow(_cursor, "activityDate");
          final int _cursorIndexOfIcon = CursorUtil.getColumnIndexOrThrow(_cursor, "icon");
          final int _cursorIndexOfStartTimeEpochMs = CursorUtil.getColumnIndexOrThrow(_cursor, "startTimeEpochMs");
          final int _cursorIndexOfMotionAverage = CursorUtil.getColumnIndexOrThrow(_cursor, "motionAverage");
          final List<TrainingSessionEntity> _result = new ArrayList<TrainingSessionEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final TrainingSessionEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpUserId;
            _tmpUserId = _cursor.getLong(_cursorIndexOfUserId);
            final String _tmpTitle;
            if (_cursor.isNull(_cursorIndexOfTitle)) {
              _tmpTitle = null;
            } else {
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            }
            final int _tmpDurationMinutes;
            _tmpDurationMinutes = _cursor.getInt(_cursorIndexOfDurationMinutes);
            final double _tmpDistanceKm;
            _tmpDistanceKm = _cursor.getDouble(_cursorIndexOfDistanceKm);
            final int _tmpRepetitions;
            _tmpRepetitions = _cursor.getInt(_cursorIndexOfRepetitions);
            final LocalDate _tmpActivityDate;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfActivityDate)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfActivityDate);
            }
            _tmpActivityDate = __converters.toLocalDate(_tmp_1);
            final String _tmpIcon;
            if (_cursor.isNull(_cursorIndexOfIcon)) {
              _tmpIcon = null;
            } else {
              _tmpIcon = _cursor.getString(_cursorIndexOfIcon);
            }
            final long _tmpStartTimeEpochMs;
            _tmpStartTimeEpochMs = _cursor.getLong(_cursorIndexOfStartTimeEpochMs);
            final float _tmpMotionAverage;
            _tmpMotionAverage = _cursor.getFloat(_cursorIndexOfMotionAverage);
            _item = new TrainingSessionEntity(_tmpId,_tmpUserId,_tmpTitle,_tmpDurationMinutes,_tmpDistanceKm,_tmpRepetitions,_tmpActivityDate,_tmpIcon,_tmpStartTimeEpochMs,_tmpMotionAverage);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
