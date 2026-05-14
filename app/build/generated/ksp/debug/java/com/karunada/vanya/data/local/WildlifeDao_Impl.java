package com.karunada.vanya.data.local;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.karunada.vanya.data.local.entity.WildlifeEntity;
import com.karunada.vanya.domain.model.WildlifeCategory;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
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
public final class WildlifeDao_Impl implements WildlifeDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<WildlifeEntity> __insertionAdapterOfWildlifeEntity;

  private final AppConverters __appConverters = new AppConverters();

  public WildlifeDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfWildlifeEntity = new EntityInsertionAdapter<WildlifeEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `wildlife_species` (`id`,`category`,`kannadaName`,`englishName`,`scientificName`,`habitat`,`ecologicalImportance`,`funFactsJson`,`conservationStatus`,`imageUrl`) VALUES (?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final WildlifeEntity entity) {
        statement.bindString(1, entity.getId());
        final String _tmp = __appConverters.categoryToString(entity.getCategory());
        statement.bindString(2, _tmp);
        statement.bindString(3, entity.getKannadaName());
        statement.bindString(4, entity.getEnglishName());
        statement.bindString(5, entity.getScientificName());
        statement.bindString(6, entity.getHabitat());
        statement.bindString(7, entity.getEcologicalImportance());
        statement.bindString(8, entity.getFunFactsJson());
        statement.bindString(9, entity.getConservationStatus());
        statement.bindString(10, entity.getImageUrl());
      }
    };
  }

  @Override
  public Object upsertAll(final List<WildlifeEntity> items,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfWildlifeEntity.insert(items);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<WildlifeEntity>> observeAll() {
    final String _sql = "SELECT * FROM wildlife_species ORDER BY englishName ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"wildlife_species"}, new Callable<List<WildlifeEntity>>() {
      @Override
      @NonNull
      public List<WildlifeEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfKannadaName = CursorUtil.getColumnIndexOrThrow(_cursor, "kannadaName");
          final int _cursorIndexOfEnglishName = CursorUtil.getColumnIndexOrThrow(_cursor, "englishName");
          final int _cursorIndexOfScientificName = CursorUtil.getColumnIndexOrThrow(_cursor, "scientificName");
          final int _cursorIndexOfHabitat = CursorUtil.getColumnIndexOrThrow(_cursor, "habitat");
          final int _cursorIndexOfEcologicalImportance = CursorUtil.getColumnIndexOrThrow(_cursor, "ecologicalImportance");
          final int _cursorIndexOfFunFactsJson = CursorUtil.getColumnIndexOrThrow(_cursor, "funFactsJson");
          final int _cursorIndexOfConservationStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "conservationStatus");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final List<WildlifeEntity> _result = new ArrayList<WildlifeEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final WildlifeEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final WildlifeCategory _tmpCategory;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfCategory);
            _tmpCategory = __appConverters.stringToCategory(_tmp);
            final String _tmpKannadaName;
            _tmpKannadaName = _cursor.getString(_cursorIndexOfKannadaName);
            final String _tmpEnglishName;
            _tmpEnglishName = _cursor.getString(_cursorIndexOfEnglishName);
            final String _tmpScientificName;
            _tmpScientificName = _cursor.getString(_cursorIndexOfScientificName);
            final String _tmpHabitat;
            _tmpHabitat = _cursor.getString(_cursorIndexOfHabitat);
            final String _tmpEcologicalImportance;
            _tmpEcologicalImportance = _cursor.getString(_cursorIndexOfEcologicalImportance);
            final String _tmpFunFactsJson;
            _tmpFunFactsJson = _cursor.getString(_cursorIndexOfFunFactsJson);
            final String _tmpConservationStatus;
            _tmpConservationStatus = _cursor.getString(_cursorIndexOfConservationStatus);
            final String _tmpImageUrl;
            _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            _item = new WildlifeEntity(_tmpId,_tmpCategory,_tmpKannadaName,_tmpEnglishName,_tmpScientificName,_tmpHabitat,_tmpEcologicalImportance,_tmpFunFactsJson,_tmpConservationStatus,_tmpImageUrl);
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
  public Flow<List<WildlifeEntity>> search(final String query) {
    final String _sql = "\n"
            + "        SELECT * FROM wildlife_species \n"
            + "        WHERE englishName LIKE '%' || ? || '%' \n"
            + "           OR kannadaName LIKE '%' || ? || '%'\n"
            + "           OR scientificName LIKE '%' || ? || '%'\n"
            + "        ORDER BY englishName ASC\n"
            + "        ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 3);
    int _argIndex = 1;
    _statement.bindString(_argIndex, query);
    _argIndex = 2;
    _statement.bindString(_argIndex, query);
    _argIndex = 3;
    _statement.bindString(_argIndex, query);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"wildlife_species"}, new Callable<List<WildlifeEntity>>() {
      @Override
      @NonNull
      public List<WildlifeEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfKannadaName = CursorUtil.getColumnIndexOrThrow(_cursor, "kannadaName");
          final int _cursorIndexOfEnglishName = CursorUtil.getColumnIndexOrThrow(_cursor, "englishName");
          final int _cursorIndexOfScientificName = CursorUtil.getColumnIndexOrThrow(_cursor, "scientificName");
          final int _cursorIndexOfHabitat = CursorUtil.getColumnIndexOrThrow(_cursor, "habitat");
          final int _cursorIndexOfEcologicalImportance = CursorUtil.getColumnIndexOrThrow(_cursor, "ecologicalImportance");
          final int _cursorIndexOfFunFactsJson = CursorUtil.getColumnIndexOrThrow(_cursor, "funFactsJson");
          final int _cursorIndexOfConservationStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "conservationStatus");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final List<WildlifeEntity> _result = new ArrayList<WildlifeEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final WildlifeEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final WildlifeCategory _tmpCategory;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfCategory);
            _tmpCategory = __appConverters.stringToCategory(_tmp);
            final String _tmpKannadaName;
            _tmpKannadaName = _cursor.getString(_cursorIndexOfKannadaName);
            final String _tmpEnglishName;
            _tmpEnglishName = _cursor.getString(_cursorIndexOfEnglishName);
            final String _tmpScientificName;
            _tmpScientificName = _cursor.getString(_cursorIndexOfScientificName);
            final String _tmpHabitat;
            _tmpHabitat = _cursor.getString(_cursorIndexOfHabitat);
            final String _tmpEcologicalImportance;
            _tmpEcologicalImportance = _cursor.getString(_cursorIndexOfEcologicalImportance);
            final String _tmpFunFactsJson;
            _tmpFunFactsJson = _cursor.getString(_cursorIndexOfFunFactsJson);
            final String _tmpConservationStatus;
            _tmpConservationStatus = _cursor.getString(_cursorIndexOfConservationStatus);
            final String _tmpImageUrl;
            _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            _item = new WildlifeEntity(_tmpId,_tmpCategory,_tmpKannadaName,_tmpEnglishName,_tmpScientificName,_tmpHabitat,_tmpEcologicalImportance,_tmpFunFactsJson,_tmpConservationStatus,_tmpImageUrl);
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
  public Flow<List<WildlifeEntity>> filterByCategory(final WildlifeCategory category) {
    final String _sql = "SELECT * FROM wildlife_species WHERE category = ? ORDER BY englishName ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    final String _tmp = __appConverters.categoryToString(category);
    _statement.bindString(_argIndex, _tmp);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"wildlife_species"}, new Callable<List<WildlifeEntity>>() {
      @Override
      @NonNull
      public List<WildlifeEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfKannadaName = CursorUtil.getColumnIndexOrThrow(_cursor, "kannadaName");
          final int _cursorIndexOfEnglishName = CursorUtil.getColumnIndexOrThrow(_cursor, "englishName");
          final int _cursorIndexOfScientificName = CursorUtil.getColumnIndexOrThrow(_cursor, "scientificName");
          final int _cursorIndexOfHabitat = CursorUtil.getColumnIndexOrThrow(_cursor, "habitat");
          final int _cursorIndexOfEcologicalImportance = CursorUtil.getColumnIndexOrThrow(_cursor, "ecologicalImportance");
          final int _cursorIndexOfFunFactsJson = CursorUtil.getColumnIndexOrThrow(_cursor, "funFactsJson");
          final int _cursorIndexOfConservationStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "conservationStatus");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final List<WildlifeEntity> _result = new ArrayList<WildlifeEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final WildlifeEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final WildlifeCategory _tmpCategory;
            final String _tmp_1;
            _tmp_1 = _cursor.getString(_cursorIndexOfCategory);
            _tmpCategory = __appConverters.stringToCategory(_tmp_1);
            final String _tmpKannadaName;
            _tmpKannadaName = _cursor.getString(_cursorIndexOfKannadaName);
            final String _tmpEnglishName;
            _tmpEnglishName = _cursor.getString(_cursorIndexOfEnglishName);
            final String _tmpScientificName;
            _tmpScientificName = _cursor.getString(_cursorIndexOfScientificName);
            final String _tmpHabitat;
            _tmpHabitat = _cursor.getString(_cursorIndexOfHabitat);
            final String _tmpEcologicalImportance;
            _tmpEcologicalImportance = _cursor.getString(_cursorIndexOfEcologicalImportance);
            final String _tmpFunFactsJson;
            _tmpFunFactsJson = _cursor.getString(_cursorIndexOfFunFactsJson);
            final String _tmpConservationStatus;
            _tmpConservationStatus = _cursor.getString(_cursorIndexOfConservationStatus);
            final String _tmpImageUrl;
            _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            _item = new WildlifeEntity(_tmpId,_tmpCategory,_tmpKannadaName,_tmpEnglishName,_tmpScientificName,_tmpHabitat,_tmpEcologicalImportance,_tmpFunFactsJson,_tmpConservationStatus,_tmpImageUrl);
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
  public Object count(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM wildlife_species";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final int _tmp;
            _tmp = _cursor.getInt(0);
            _result = _tmp;
          } else {
            _result = 0;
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
