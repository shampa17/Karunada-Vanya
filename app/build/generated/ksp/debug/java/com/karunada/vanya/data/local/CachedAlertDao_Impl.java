package com.karunada.vanya.data.local;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.karunada.vanya.data.local.entity.CachedAlertEntity;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class CachedAlertDao_Impl implements CachedAlertDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<CachedAlertEntity> __insertionAdapterOfCachedAlertEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteOlderThan;

  private final SharedSQLiteStatement __preparedStmtOfClear;

  public CachedAlertDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfCachedAlertEntity = new EntityInsertionAdapter<CachedAlertEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `cached_alerts` (`id`,`animalTypeKey`,`village`,`latitude`,`longitude`,`timestampMillis`,`severityKey`,`imageUrl`,`description`,`reporterName`,`cachedAtMillis`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final CachedAlertEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getAnimalTypeKey());
        statement.bindString(3, entity.getVillage());
        statement.bindDouble(4, entity.getLatitude());
        statement.bindDouble(5, entity.getLongitude());
        statement.bindLong(6, entity.getTimestampMillis());
        statement.bindString(7, entity.getSeverityKey());
        if (entity.getImageUrl() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getImageUrl());
        }
        statement.bindString(9, entity.getDescription());
        statement.bindString(10, entity.getReporterName());
        statement.bindLong(11, entity.getCachedAtMillis());
      }
    };
    this.__preparedStmtOfDeleteOlderThan = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM cached_alerts WHERE timestampMillis < ?";
        return _query;
      }
    };
    this.__preparedStmtOfClear = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM cached_alerts";
        return _query;
      }
    };
  }

  @Override
  public Object upsertAll(final List<CachedAlertEntity> items,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfCachedAlertEntity.insert(items);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteOlderThan(final long cutoffMillis,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteOlderThan.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, cutoffMillis);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfDeleteOlderThan.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object clear(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfClear.acquire();
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfClear.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<CachedAlertEntity>> observeRecent() {
    final String _sql = "SELECT * FROM cached_alerts ORDER BY timestampMillis DESC LIMIT 200";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"cached_alerts"}, new Callable<List<CachedAlertEntity>>() {
      @Override
      @NonNull
      public List<CachedAlertEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfAnimalTypeKey = CursorUtil.getColumnIndexOrThrow(_cursor, "animalTypeKey");
          final int _cursorIndexOfVillage = CursorUtil.getColumnIndexOrThrow(_cursor, "village");
          final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(_cursor, "latitude");
          final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(_cursor, "longitude");
          final int _cursorIndexOfTimestampMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "timestampMillis");
          final int _cursorIndexOfSeverityKey = CursorUtil.getColumnIndexOrThrow(_cursor, "severityKey");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfReporterName = CursorUtil.getColumnIndexOrThrow(_cursor, "reporterName");
          final int _cursorIndexOfCachedAtMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "cachedAtMillis");
          final List<CachedAlertEntity> _result = new ArrayList<CachedAlertEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CachedAlertEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpAnimalTypeKey;
            _tmpAnimalTypeKey = _cursor.getString(_cursorIndexOfAnimalTypeKey);
            final String _tmpVillage;
            _tmpVillage = _cursor.getString(_cursorIndexOfVillage);
            final double _tmpLatitude;
            _tmpLatitude = _cursor.getDouble(_cursorIndexOfLatitude);
            final double _tmpLongitude;
            _tmpLongitude = _cursor.getDouble(_cursorIndexOfLongitude);
            final long _tmpTimestampMillis;
            _tmpTimestampMillis = _cursor.getLong(_cursorIndexOfTimestampMillis);
            final String _tmpSeverityKey;
            _tmpSeverityKey = _cursor.getString(_cursorIndexOfSeverityKey);
            final String _tmpImageUrl;
            if (_cursor.isNull(_cursorIndexOfImageUrl)) {
              _tmpImageUrl = null;
            } else {
              _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            }
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final String _tmpReporterName;
            _tmpReporterName = _cursor.getString(_cursorIndexOfReporterName);
            final long _tmpCachedAtMillis;
            _tmpCachedAtMillis = _cursor.getLong(_cursorIndexOfCachedAtMillis);
            _item = new CachedAlertEntity(_tmpId,_tmpAnimalTypeKey,_tmpVillage,_tmpLatitude,_tmpLongitude,_tmpTimestampMillis,_tmpSeverityKey,_tmpImageUrl,_tmpDescription,_tmpReporterName,_tmpCachedAtMillis);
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
  public Object getAll(final Continuation<? super List<CachedAlertEntity>> $completion) {
    final String _sql = "SELECT * FROM cached_alerts ORDER BY timestampMillis DESC LIMIT 200";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<CachedAlertEntity>>() {
      @Override
      @NonNull
      public List<CachedAlertEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfAnimalTypeKey = CursorUtil.getColumnIndexOrThrow(_cursor, "animalTypeKey");
          final int _cursorIndexOfVillage = CursorUtil.getColumnIndexOrThrow(_cursor, "village");
          final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(_cursor, "latitude");
          final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(_cursor, "longitude");
          final int _cursorIndexOfTimestampMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "timestampMillis");
          final int _cursorIndexOfSeverityKey = CursorUtil.getColumnIndexOrThrow(_cursor, "severityKey");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfReporterName = CursorUtil.getColumnIndexOrThrow(_cursor, "reporterName");
          final int _cursorIndexOfCachedAtMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "cachedAtMillis");
          final List<CachedAlertEntity> _result = new ArrayList<CachedAlertEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final CachedAlertEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpAnimalTypeKey;
            _tmpAnimalTypeKey = _cursor.getString(_cursorIndexOfAnimalTypeKey);
            final String _tmpVillage;
            _tmpVillage = _cursor.getString(_cursorIndexOfVillage);
            final double _tmpLatitude;
            _tmpLatitude = _cursor.getDouble(_cursorIndexOfLatitude);
            final double _tmpLongitude;
            _tmpLongitude = _cursor.getDouble(_cursorIndexOfLongitude);
            final long _tmpTimestampMillis;
            _tmpTimestampMillis = _cursor.getLong(_cursorIndexOfTimestampMillis);
            final String _tmpSeverityKey;
            _tmpSeverityKey = _cursor.getString(_cursorIndexOfSeverityKey);
            final String _tmpImageUrl;
            if (_cursor.isNull(_cursorIndexOfImageUrl)) {
              _tmpImageUrl = null;
            } else {
              _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            }
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final String _tmpReporterName;
            _tmpReporterName = _cursor.getString(_cursorIndexOfReporterName);
            final long _tmpCachedAtMillis;
            _tmpCachedAtMillis = _cursor.getLong(_cursorIndexOfCachedAtMillis);
            _item = new CachedAlertEntity(_tmpId,_tmpAnimalTypeKey,_tmpVillage,_tmpLatitude,_tmpLongitude,_tmpTimestampMillis,_tmpSeverityKey,_tmpImageUrl,_tmpDescription,_tmpReporterName,_tmpCachedAtMillis);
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
