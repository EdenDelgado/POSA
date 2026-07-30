package pe.pcs.cursopv.data.local.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import pe.pcs.cursopv.data.local.entity.ProductoEntity;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class ProductoDao_Impl implements ProductoDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<ProductoEntity> __insertionAdapterOfProductoEntity;

  private final EntityDeletionOrUpdateAdapter<ProductoEntity> __deletionAdapterOfProductoEntity;

  private final EntityDeletionOrUpdateAdapter<ProductoEntity> __updateAdapterOfProductoEntity;

  public ProductoDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfProductoEntity = new EntityInsertionAdapter<ProductoEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `producto` (`id`,`nombre`,`descripcion`,`codigobarra`,`listaprecio`,`precio`) VALUES (nullif(?, 0),?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ProductoEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getNombre());
        statement.bindString(3, entity.getDescricion());
        statement.bindString(4, entity.getCodigobarra());
        statement.bindString(5, entity.getListaprecio());
        statement.bindDouble(6, entity.getPrecio());
      }
    };
    this.__deletionAdapterOfProductoEntity = new EntityDeletionOrUpdateAdapter<ProductoEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `producto` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ProductoEntity entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfProductoEntity = new EntityDeletionOrUpdateAdapter<ProductoEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `producto` SET `id` = ?,`nombre` = ?,`descripcion` = ?,`codigobarra` = ?,`listaprecio` = ?,`precio` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ProductoEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getNombre());
        statement.bindString(3, entity.getDescricion());
        statement.bindString(4, entity.getCodigobarra());
        statement.bindString(5, entity.getListaprecio());
        statement.bindDouble(6, entity.getPrecio());
        statement.bindLong(7, entity.getId());
      }
    };
  }

  @Override
  public Object insertar(final ProductoEntity producto,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfProductoEntity.insertAndReturnId(producto);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object eliminar(final ProductoEntity producto,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        int _total = 0;
        __db.beginTransaction();
        try {
          _total += __deletionAdapterOfProductoEntity.handle(producto);
          __db.setTransactionSuccessful();
          return _total;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object actualizar(final ProductoEntity producto,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        int _total = 0;
        __db.beginTransaction();
        try {
          _total += __updateAdapterOfProductoEntity.handle(producto);
          __db.setTransactionSuccessful();
          return _total;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object existeCodigoBarra(final String codigobarra,
      final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT count(id) FROM producto Where codigobarra = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, codigobarra);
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

  @Override
  public Object obtenerProductoPorId(final int id,
      final Continuation<? super ProductoEntity> $completion) {
    final String _sql = "SELECT id, descripcion, codigobarra, precio, nombre, listaprecio FROM producto Where id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<ProductoEntity>() {
      @Override
      @Nullable
      public ProductoEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = 0;
          final int _cursorIndexOfDescricion = 1;
          final int _cursorIndexOfCodigobarra = 2;
          final int _cursorIndexOfPrecio = 3;
          final int _cursorIndexOfNombre = 4;
          final int _cursorIndexOfListaprecio = 5;
          final ProductoEntity _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpDescricion;
            _tmpDescricion = _cursor.getString(_cursorIndexOfDescricion);
            final String _tmpCodigobarra;
            _tmpCodigobarra = _cursor.getString(_cursorIndexOfCodigobarra);
            final double _tmpPrecio;
            _tmpPrecio = _cursor.getDouble(_cursorIndexOfPrecio);
            final String _tmpNombre;
            _tmpNombre = _cursor.getString(_cursorIndexOfNombre);
            final String _tmpListaprecio;
            _tmpListaprecio = _cursor.getString(_cursorIndexOfListaprecio);
            _result = new ProductoEntity(_tmpId,_tmpNombre,_tmpDescricion,_tmpCodigobarra,_tmpListaprecio,_tmpPrecio);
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
  public Object obtenerProductoPorCodigoBarra(final String codigobarra,
      final Continuation<? super ProductoEntity> $completion) {
    final String _sql = "SELECT id, descripcion, codigobarra, precio, nombre, listaprecio FROM producto Where codigobarra = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, codigobarra);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<ProductoEntity>() {
      @Override
      @Nullable
      public ProductoEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = 0;
          final int _cursorIndexOfDescricion = 1;
          final int _cursorIndexOfCodigobarra = 2;
          final int _cursorIndexOfPrecio = 3;
          final int _cursorIndexOfNombre = 4;
          final int _cursorIndexOfListaprecio = 5;
          final ProductoEntity _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpDescricion;
            _tmpDescricion = _cursor.getString(_cursorIndexOfDescricion);
            final String _tmpCodigobarra;
            _tmpCodigobarra = _cursor.getString(_cursorIndexOfCodigobarra);
            final double _tmpPrecio;
            _tmpPrecio = _cursor.getDouble(_cursorIndexOfPrecio);
            final String _tmpNombre;
            _tmpNombre = _cursor.getString(_cursorIndexOfNombre);
            final String _tmpListaprecio;
            _tmpListaprecio = _cursor.getString(_cursorIndexOfListaprecio);
            _result = new ProductoEntity(_tmpId,_tmpNombre,_tmpDescricion,_tmpCodigobarra,_tmpListaprecio,_tmpPrecio);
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
  public Flow<List<ProductoEntity>> listar(final String dato) {
    final String _sql = "SELECT id, descripcion, codigobarra, precio, nombre, listaprecio FROM producto Where descripcion LIKE '%' || ? || '%'";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, dato);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"producto"}, new Callable<List<ProductoEntity>>() {
      @Override
      @NonNull
      public List<ProductoEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = 0;
          final int _cursorIndexOfDescricion = 1;
          final int _cursorIndexOfCodigobarra = 2;
          final int _cursorIndexOfPrecio = 3;
          final int _cursorIndexOfNombre = 4;
          final int _cursorIndexOfListaprecio = 5;
          final List<ProductoEntity> _result = new ArrayList<ProductoEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ProductoEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpDescricion;
            _tmpDescricion = _cursor.getString(_cursorIndexOfDescricion);
            final String _tmpCodigobarra;
            _tmpCodigobarra = _cursor.getString(_cursorIndexOfCodigobarra);
            final double _tmpPrecio;
            _tmpPrecio = _cursor.getDouble(_cursorIndexOfPrecio);
            final String _tmpNombre;
            _tmpNombre = _cursor.getString(_cursorIndexOfNombre);
            final String _tmpListaprecio;
            _tmpListaprecio = _cursor.getString(_cursorIndexOfListaprecio);
            _item = new ProductoEntity(_tmpId,_tmpNombre,_tmpDescricion,_tmpCodigobarra,_tmpListaprecio,_tmpPrecio);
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
