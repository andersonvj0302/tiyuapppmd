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
import com.tiyu.app.data.local.entity.DailyMetricEntity;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class DailyMetricDao_Impl implements DailyMetricDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<DailyMetricEntity> __insertionAdapterOfDailyMetricEntity;

  private final Converters __converters = new Converters();

  public DailyMetricDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfDailyMetricEntity = new EntityInsertionAdapter<DailyMetricEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `daily_metrics` (`id`,`userId`,`metricDate`,`distanceKm`,`pushUps`,`minutesActive`) VALUES (nullif(?, 0),?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final DailyMetricEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getUserId());
        final String _tmp = __converters.fromLocalDate(entity.getMetricDate());
        if (_tmp == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, _tmp);
        }
        statement.bindDouble(4, entity.getDistanceKm());
        statement.bindLong(5, entity.getPushUps());
        statement.bindLong(6, entity.getMinutesActive());
      }
    };
  }

  @Override
  public Object insert(final DailyMetricEntity item, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfDailyMetricEntity.insert(item);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public LiveData<DailyMetricEntity> observeLatestByUser(final long userId) {
    final String _sql = "SELECT * FROM daily_metrics WHERE userId = ? ORDER BY metricDate DESC LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, userId);
    return __db.getInvalidationTracker().createLiveData(new String[] {"daily_metrics"}, false, new Callable<DailyMetricEntity>() {
      @Override
      @Nullable
      public DailyMetricEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfMetricDate = CursorUtil.getColumnIndexOrThrow(_cursor, "metricDate");
          final int _cursorIndexOfDistanceKm = CursorUtil.getColumnIndexOrThrow(_cursor, "distanceKm");
          final int _cursorIndexOfPushUps = CursorUtil.getColumnIndexOrThrow(_cursor, "pushUps");
          final int _cursorIndexOfMinutesActive = CursorUtil.getColumnIndexOrThrow(_cursor, "minutesActive");
          final DailyMetricEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpUserId;
            _tmpUserId = _cursor.getLong(_cursorIndexOfUserId);
            final LocalDate _tmpMetricDate;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfMetricDate)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfMetricDate);
            }
            _tmpMetricDate = __converters.toLocalDate(_tmp);
            final double _tmpDistanceKm;
            _tmpDistanceKm = _cursor.getDouble(_cursorIndexOfDistanceKm);
            final int _tmpPushUps;
            _tmpPushUps = _cursor.getInt(_cursorIndexOfPushUps);
            final int _tmpMinutesActive;
            _tmpMinutesActive = _cursor.getInt(_cursorIndexOfMinutesActive);
            _result = new DailyMetricEntity(_tmpId,_tmpUserId,_tmpMetricDate,_tmpDistanceKm,_tmpPushUps,_tmpMinutesActive);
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
  public Object countByUser(final long userId, final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM daily_metrics WHERE userId = ?";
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
      final Continuation<? super DailyMetricEntity> $completion) {
    final String _sql = "SELECT * FROM daily_metrics WHERE userId = ? AND metricDate = ? LIMIT 1";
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
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<DailyMetricEntity>() {
      @Override
      @Nullable
      public DailyMetricEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfMetricDate = CursorUtil.getColumnIndexOrThrow(_cursor, "metricDate");
          final int _cursorIndexOfDistanceKm = CursorUtil.getColumnIndexOrThrow(_cursor, "distanceKm");
          final int _cursorIndexOfPushUps = CursorUtil.getColumnIndexOrThrow(_cursor, "pushUps");
          final int _cursorIndexOfMinutesActive = CursorUtil.getColumnIndexOrThrow(_cursor, "minutesActive");
          final DailyMetricEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpUserId;
            _tmpUserId = _cursor.getLong(_cursorIndexOfUserId);
            final LocalDate _tmpMetricDate;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfMetricDate)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfMetricDate);
            }
            _tmpMetricDate = __converters.toLocalDate(_tmp_1);
            final double _tmpDistanceKm;
            _tmpDistanceKm = _cursor.getDouble(_cursorIndexOfDistanceKm);
            final int _tmpPushUps;
            _tmpPushUps = _cursor.getInt(_cursorIndexOfPushUps);
            final int _tmpMinutesActive;
            _tmpMinutesActive = _cursor.getInt(_cursorIndexOfMinutesActive);
            _result = new DailyMetricEntity(_tmpId,_tmpUserId,_tmpMetricDate,_tmpDistanceKm,_tmpPushUps,_tmpMinutesActive);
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
