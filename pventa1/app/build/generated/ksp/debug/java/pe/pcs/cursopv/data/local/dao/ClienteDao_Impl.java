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
import pe.pcs.cursopv.data.local.entity.ClienteEntity;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class ClienteDao_Impl implements ClienteDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<ClienteEntity> __insertionAdapterOfClienteEntity;

  private final EntityDeletionOrUpdateAdapter<ClienteEntity> __deletionAdapterOfClienteEntity;

  private final EntityDeletionOrUpdateAdapter<ClienteEntity> __updateAdapterOfClienteEntity;

  public ClienteDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfClienteEntity = new EntityInsertionAdapter<ClienteEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `cliente` (`id`,`nombre`,`nrocli`,`calle`,`numero`,`numint`,`colonia`,`estado`,`mail`,`vigente`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ClienteEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getNombre());
        statement.bindString(3, entity.getNrocli());
        statement.bindString(4, entity.getCalle());
        statement.bindString(5, entity.getNumero());
        statement.bindString(6, entity.getNumint());
        statement.bindString(7, entity.getColonia());
        statement.bindString(8, entity.getEstado());
        statement.bindString(9, entity.getMail());
        statement.bindLong(10, entity.getVigente());
      }
    };
    this.__deletionAdapterOfClienteEntity = new EntityDeletionOrUpdateAdapter<ClienteEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `cliente` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ClienteEntity entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfClienteEntity = new EntityDeletionOrUpdateAdapter<ClienteEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `cliente` SET `id` = ?,`nombre` = ?,`nrocli` = ?,`calle` = ?,`numero` = ?,`numint` = ?,`colonia` = ?,`estado` = ?,`mail` = ?,`vigente` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ClienteEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getNombre());
        statement.bindString(3, entity.getNrocli());
        statement.bindString(4, entity.getCalle());
        statement.bindString(5, entity.getNumero());
        statement.bindString(6, entity.getNumint());
        statement.bindString(7, entity.getColonia());
        statement.bindString(8, entity.getEstado());
        statement.bindString(9, entity.getMail());
        statement.bindLong(10, entity.getVigente());
        statement.bindLong(11, entity.getId());
      }
    };
  }

  @Override
  public Object insertar(final ClienteEntity entidad,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfClienteEntity.insertAndReturnId(entidad);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object eliminar(final ClienteEntity entidad,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        int _total = 0;
        __db.beginTransaction();
        try {
          _total += __deletionAdapterOfClienteEntity.handle(entidad);
          __db.setTransactionSuccessful();
          return _total;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object actualizar(final ClienteEntity entidad,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        int _total = 0;
        __db.beginTransaction();
        try {
          _total += __updateAdapterOfClienteEntity.handle(entidad);
          __db.setTransactionSuccessful();
          return _total;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object obtenerClientePorId(final int id,
      final Continuation<? super ClienteEntity> $completion) {
    final String _sql = "SELECT id, nombre, nrocli, calle, numero, numint, colonia, estado, mail, vigente FROM cliente WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<ClienteEntity>() {
      @Override
      @Nullable
      public ClienteEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = 0;
          final int _cursorIndexOfNombre = 1;
          final int _cursorIndexOfNrocli = 2;
          final int _cursorIndexOfCalle = 3;
          final int _cursorIndexOfNumero = 4;
          final int _cursorIndexOfNumint = 5;
          final int _cursorIndexOfColonia = 6;
          final int _cursorIndexOfEstado = 7;
          final int _cursorIndexOfMail = 8;
          final int _cursorIndexOfVigente = 9;
          final ClienteEntity _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpNombre;
            _tmpNombre = _cursor.getString(_cursorIndexOfNombre);
            final String _tmpNrocli;
            _tmpNrocli = _cursor.getString(_cursorIndexOfNrocli);
            final String _tmpCalle;
            _tmpCalle = _cursor.getString(_cursorIndexOfCalle);
            final String _tmpNumero;
            _tmpNumero = _cursor.getString(_cursorIndexOfNumero);
            final String _tmpNumint;
            _tmpNumint = _cursor.getString(_cursorIndexOfNumint);
            final String _tmpColonia;
            _tmpColonia = _cursor.getString(_cursorIndexOfColonia);
            final String _tmpEstado;
            _tmpEstado = _cursor.getString(_cursorIndexOfEstado);
            final String _tmpMail;
            _tmpMail = _cursor.getString(_cursorIndexOfMail);
            final int _tmpVigente;
            _tmpVigente = _cursor.getInt(_cursorIndexOfVigente);
            _result = new ClienteEntity(_tmpId,_tmpNombre,_tmpNrocli,_tmpCalle,_tmpNumero,_tmpNumint,_tmpColonia,_tmpEstado,_tmpMail,_tmpVigente);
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
  public Flow<List<ClienteEntity>> listarPorNombre(final String dato) {
    final String _sql = "SELECT id, nombre, nrocli,  calle, numero, numint, colonia, estado, mail, vigente FROM cliente WHERE nombre Like '%'||?||'%'";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, dato);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"cliente"}, new Callable<List<ClienteEntity>>() {
      @Override
      @NonNull
      public List<ClienteEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = 0;
          final int _cursorIndexOfNombre = 1;
          final int _cursorIndexOfNrocli = 2;
          final int _cursorIndexOfCalle = 3;
          final int _cursorIndexOfNumero = 4;
          final int _cursorIndexOfNumint = 5;
          final int _cursorIndexOfColonia = 6;
          final int _cursorIndexOfEstado = 7;
          final int _cursorIndexOfMail = 8;
          final int _cursorIndexOfVigente = 9;
          final List<ClienteEntity> _result = new ArrayList<ClienteEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ClienteEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpNombre;
            _tmpNombre = _cursor.getString(_cursorIndexOfNombre);
            final String _tmpNrocli;
            _tmpNrocli = _cursor.getString(_cursorIndexOfNrocli);
            final String _tmpCalle;
            _tmpCalle = _cursor.getString(_cursorIndexOfCalle);
            final String _tmpNumero;
            _tmpNumero = _cursor.getString(_cursorIndexOfNumero);
            final String _tmpNumint;
            _tmpNumint = _cursor.getString(_cursorIndexOfNumint);
            final String _tmpColonia;
            _tmpColonia = _cursor.getString(_cursorIndexOfColonia);
            final String _tmpEstado;
            _tmpEstado = _cursor.getString(_cursorIndexOfEstado);
            final String _tmpMail;
            _tmpMail = _cursor.getString(_cursorIndexOfMail);
            final int _tmpVigente;
            _tmpVigente = _cursor.getInt(_cursorIndexOfVigente);
            _item = new ClienteEntity(_tmpId,_tmpNombre,_tmpNrocli,_tmpCalle,_tmpNumero,_tmpNumint,_tmpColonia,_tmpEstado,_tmpMail,_tmpVigente);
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
