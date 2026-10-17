package pe.pcs.cursopv.data.local.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomDatabaseKt;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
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
import pe.pcs.cursopv.data.local.entity.DetalleVentaEntity;
import pe.pcs.cursopv.data.local.entity.VentaEntity;
import pe.pcs.cursopv.data.local.entity.report.ReporteCajaEntity;
import pe.pcs.cursopv.data.local.entity.report.ReporteDetalleVentaEntity;
import pe.pcs.cursopv.data.local.entity.report.ReporteVentaEntity;
import pe.pcs.cursopv.data.local.entity.report.ReporteVentaMensualEntity;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class VentaDao_Impl implements VentaDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<VentaEntity> __insertionAdapterOfVentaEntity;

  private final EntityInsertionAdapter<DetalleVentaEntity> __insertionAdapterOfDetalleVentaEntity;

  private final SharedSQLiteStatement __preparedStmtOfAnularVenta;

  public VentaDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfVentaEntity = new EntityInsertionAdapter<VentaEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `venta` (`id`,`fecha`,`total`,`estado`,`idusuario`,`idcliente`,`daterecord`,`uuid`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final VentaEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getFecha());
        statement.bindDouble(3, entity.getTotal());
        statement.bindString(4, entity.getEstado());
        statement.bindLong(5, entity.getIdusuario());
        statement.bindLong(6, entity.getIdcliente());
        statement.bindString(7, entity.getDaterecord());
        statement.bindString(8, entity.getUuid());
      }
    };
    this.__insertionAdapterOfDetalleVentaEntity = new EntityInsertionAdapter<DetalleVentaEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `detalleventa` (`id`,`descripcion`,`precio`,`importe`,`cantidad`,`idventa`,`codproducto`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final DetalleVentaEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getDescripcion());
        statement.bindDouble(3, entity.getPrecio());
        statement.bindDouble(4, entity.getImporte());
        statement.bindLong(5, entity.getCantidad());
        statement.bindLong(6, entity.getIdventa());
        statement.bindString(7, entity.getCodproducto());
      }
    };
    this.__preparedStmtOfAnularVenta = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE venta SET estado = 'Anulado' WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertar(final VentaEntity entidad, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfVentaEntity.insertAndReturnId(entidad);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertarDetalle(final DetalleVentaEntity entidad,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfDetalleVentaEntity.insertAndReturnId(entidad);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertarVenta(final VentaEntity entidad, final List<DetalleVentaEntity> detalles,
      final Continuation<? super Integer> $completion) {
    return RoomDatabaseKt.withTransaction(__db, (__cont) -> VentaDao.DefaultImpls.insertarVenta(VentaDao_Impl.this, entidad, detalles, __cont), $completion);
  }

  @Override
  public Object anularVenta(final int id, final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfAnularVenta.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, id);
        try {
          __db.beginTransaction();
          try {
            final Integer _result = _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return _result;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfAnularVenta.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<ReporteCajaEntity>> reporteCajaPorFecha(final String desde, final String hasta) {
    final String _sql = "SELECT usuario.nombre as usuario, date(fecha) as fecha, sum(total) as total FROM usuario inner join venta on usuario.id = venta.idusuario WHERE date(fecha) BETWEEN ? AND ? AND lower(venta.estado) = lower('vigente') GROUP BY date(fecha), usuario.nombre ORDER BY date(fecha) DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindString(_argIndex, desde);
    _argIndex = 2;
    _statement.bindString(_argIndex, hasta);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"usuario",
        "venta"}, new Callable<List<ReporteCajaEntity>>() {
      @Override
      @NonNull
      public List<ReporteCajaEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfUsuario = 0;
          final int _cursorIndexOfFecha = 1;
          final int _cursorIndexOfTotal = 2;
          final List<ReporteCajaEntity> _result = new ArrayList<ReporteCajaEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReporteCajaEntity _item;
            final String _tmpUsuario;
            _tmpUsuario = _cursor.getString(_cursorIndexOfUsuario);
            final String _tmpFecha;
            _tmpFecha = _cursor.getString(_cursorIndexOfFecha);
            final double _tmpTotal;
            _tmpTotal = _cursor.getDouble(_cursorIndexOfTotal);
            _item = new ReporteCajaEntity(_tmpUsuario,_tmpFecha,_tmpTotal);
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
  public Flow<List<ReporteVentaEntity>> reporteVentaPorFecha(final String desde,
      final String hasta) {
    final String _sql = "SELECT venta.id, fecha, total, venta.estado, cliente.nombre as cliente FROM cliente inner join venta on cliente.id = venta.idcliente WHERE date(fecha) >= ? AND date(fecha) <= ? ORDER BY venta.id DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindString(_argIndex, desde);
    _argIndex = 2;
    _statement.bindString(_argIndex, hasta);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"cliente",
        "venta"}, new Callable<List<ReporteVentaEntity>>() {
      @Override
      @NonNull
      public List<ReporteVentaEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = 0;
          final int _cursorIndexOfFecha = 1;
          final int _cursorIndexOfTotal = 2;
          final int _cursorIndexOfEstado = 3;
          final int _cursorIndexOfCliente = 4;
          final List<ReporteVentaEntity> _result = new ArrayList<ReporteVentaEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReporteVentaEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpFecha;
            _tmpFecha = _cursor.getString(_cursorIndexOfFecha);
            final double _tmpTotal;
            _tmpTotal = _cursor.getDouble(_cursorIndexOfTotal);
            final String _tmpEstado;
            _tmpEstado = _cursor.getString(_cursorIndexOfEstado);
            final String _tmpCliente;
            _tmpCliente = _cursor.getString(_cursorIndexOfCliente);
            _item = new ReporteVentaEntity(_tmpId,_tmpFecha,_tmpTotal,_tmpEstado,_tmpCliente);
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
  public Object obtenerVentaPorId(final int idventa,
      final Continuation<? super ReporteVentaEntity> $completion) {
    final String _sql = "SELECT venta.id, fecha, total, venta.estado, cliente.nombre as cliente FROM cliente inner join venta on cliente.id = venta.idcliente WHERE venta.id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, idventa);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<ReporteVentaEntity>() {
      @Override
      @Nullable
      public ReporteVentaEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = 0;
          final int _cursorIndexOfFecha = 1;
          final int _cursorIndexOfTotal = 2;
          final int _cursorIndexOfEstado = 3;
          final int _cursorIndexOfCliente = 4;
          final ReporteVentaEntity _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpFecha;
            _tmpFecha = _cursor.getString(_cursorIndexOfFecha);
            final double _tmpTotal;
            _tmpTotal = _cursor.getDouble(_cursorIndexOfTotal);
            final String _tmpEstado;
            _tmpEstado = _cursor.getString(_cursorIndexOfEstado);
            final String _tmpCliente;
            _tmpCliente = _cursor.getString(_cursorIndexOfCliente);
            _result = new ReporteVentaEntity(_tmpId,_tmpFecha,_tmpTotal,_tmpEstado,_tmpCliente);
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
  public Object reporteDetalleVenta(final int idventa,
      final Continuation<? super List<ReporteDetalleVentaEntity>> $completion) {
    final String _sql = "SELECT producto.descripcion, detalleventa.precio, cantidad, importe FROM producto inner join detalleventa on producto.id = detalleventa.codproducto WHERE idventa=?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, idventa);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ReporteDetalleVentaEntity>>() {
      @Override
      @NonNull
      public List<ReporteDetalleVentaEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfDescripcion = 0;
          final int _cursorIndexOfPrecio = 1;
          final int _cursorIndexOfCantidad = 2;
          final int _cursorIndexOfImporte = 3;
          final List<ReporteDetalleVentaEntity> _result = new ArrayList<ReporteDetalleVentaEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReporteDetalleVentaEntity _item;
            final String _tmpDescripcion;
            _tmpDescripcion = _cursor.getString(_cursorIndexOfDescripcion);
            final double _tmpPrecio;
            _tmpPrecio = _cursor.getDouble(_cursorIndexOfPrecio);
            final int _tmpCantidad;
            _tmpCantidad = _cursor.getInt(_cursorIndexOfCantidad);
            final double _tmpImporte;
            _tmpImporte = _cursor.getDouble(_cursorIndexOfImporte);
            _item = new ReporteDetalleVentaEntity(_tmpDescripcion,_tmpPrecio,_tmpCantidad,_tmpImporte);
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

  @Override
  public Flow<List<ReporteVentaMensualEntity>> reporteVentaMensual(final String anio) {
    final String _sql = "SELECT case strftime('%m', fecha) when '01' then 'Ene' when '02' then 'Feb' when '03' then 'Mar' when '04' then 'Abr' when '05' then 'May' when '06' then 'Jun' when '07' then 'Jul' when '08' then 'Ago' when '09' then 'Set' when '10' then 'Oct' when '11' then 'Nov' when '12' then 'Dic' end as mes, sum(total) as total FROM venta WHERE strftime('%Y', fecha) = ? AND lower(estado) = lower('vigente') GROUP BY strftime('%m', mes) ORDER BY strftime('%m', mes) ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, anio);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"venta"}, new Callable<List<ReporteVentaMensualEntity>>() {
      @Override
      @NonNull
      public List<ReporteVentaMensualEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfMes = 0;
          final int _cursorIndexOfTotal = 1;
          final List<ReporteVentaMensualEntity> _result = new ArrayList<ReporteVentaMensualEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReporteVentaMensualEntity _item;
            final String _tmpMes;
            _tmpMes = _cursor.getString(_cursorIndexOfMes);
            final double _tmpTotal;
            _tmpTotal = _cursor.getDouble(_cursorIndexOfTotal);
            _item = new ReporteVentaMensualEntity(_tmpMes,_tmpTotal);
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
