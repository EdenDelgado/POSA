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
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import pe.pcs.cursopv.data.local.entity.DetalleTicketEntity;
import pe.pcs.cursopv.data.local.entity.TicketEntity;
import pe.pcs.cursopv.data.local.entity.report.ExportaTicketEntity;
import pe.pcs.cursopv.data.local.entity.report.ImprimeTicketEntity;
import pe.pcs.cursopv.data.local.entity.report.ReporteCajaEntity;
import pe.pcs.cursopv.data.local.entity.report.ReporteDetalleTicketEntity;
import pe.pcs.cursopv.data.local.entity.report.ReporteTicketEntity;
import pe.pcs.cursopv.data.local.entity.report.ReporteTicketMensualEntity;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class TicketDao_Impl implements TicketDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<TicketEntity> __insertionAdapterOfTicketEntity;

  private final EntityInsertionAdapter<DetalleTicketEntity> __insertionAdapterOfDetalleTicketEntity;

  private final SharedSQLiteStatement __preparedStmtOfAnularTicket;

  private final SharedSQLiteStatement __preparedStmtOfTicketVenta;

  private final SharedSQLiteStatement __preparedStmtOfModificarDetalleTicket;

  private final SharedSQLiteStatement __preparedStmtOfActualizarTotalTicket;

  public TicketDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfTicketEntity = new EntityInsertionAdapter<TicketEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `ticket` (`id`,`fecha`,`total`,`estado`,`idusuario`,`idcliente`,`nombre`,`daterecord`,`uuid`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final TicketEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getFecha());
        statement.bindDouble(3, entity.getTotal());
        statement.bindString(4, entity.getEstado());
        statement.bindLong(5, entity.getIdusuario());
        statement.bindLong(6, entity.getIdcliente());
        statement.bindString(7, entity.getNombre());
        statement.bindString(8, entity.getDaterecord());
        statement.bindString(9, entity.getUuid());
      }
    };
    this.__insertionAdapterOfDetalleTicketEntity = new EntityInsertionAdapter<DetalleTicketEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `detalleticket` (`id`,`idticket`,`codproducto`,`descripcion`,`cantidad`,`precio`,`importe`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final DetalleTicketEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getIdticket());
        statement.bindString(3, entity.getCodproducto());
        statement.bindString(4, entity.getDescripcion());
        statement.bindLong(5, entity.getCantidad());
        statement.bindDouble(6, entity.getPrecio());
        statement.bindDouble(7, entity.getImporte());
      }
    };
    this.__preparedStmtOfAnularTicket = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE ticket SET estado = 'Anulado' WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfTicketVenta = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE ticket SET estado = 'Venta' WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfModificarDetalleTicket = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "\n"
                + "        UPDATE detalleticket \n"
                + "        SET cantidad = ?, \n"
                + "            precio = ?, \n"
                + "            importe = ? * ? \n"
                + "        WHERE idticket = ? AND codproducto = ?\n"
                + "    ";
        return _query;
      }
    };
    this.__preparedStmtOfActualizarTotalTicket = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "\n"
                + "        UPDATE ticket \n"
                + "        SET total = (SELECT COALESCE(SUM(importe), 0.0) FROM detalleticket WHERE idticket = ?) \n"
                + "        WHERE id = ?\n"
                + "    ";
        return _query;
      }
    };
  }

  @Override
  public Object insertar(final TicketEntity entidad, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfTicketEntity.insertAndReturnId(entidad);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertarDetalle(final DetalleTicketEntity entidad,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfDetalleTicketEntity.insertAndReturnId(entidad);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object agregarNuevoDetalle(final DetalleTicketEntity entidad,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfDetalleTicketEntity.insertAndReturnId(entidad);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertarTicket(final TicketEntity entidad, final List<DetalleTicketEntity> detalles,
      final Continuation<? super Integer> $completion) {
    return RoomDatabaseKt.withTransaction(__db, (__cont) -> TicketDao.DefaultImpls.insertarTicket(TicketDao_Impl.this, entidad, detalles, __cont), $completion);
  }

  @Override
  public Object agregarProductoYActualizarTotal(final DetalleTicketEntity entidad,
      final Continuation<? super Unit> $completion) {
    return RoomDatabaseKt.withTransaction(__db, (__cont) -> TicketDao.DefaultImpls.agregarProductoYActualizarTotal(TicketDao_Impl.this, entidad, __cont), $completion);
  }

  @Override
  public Object actualizarProductoYTotal(final int idTicket, final String codproducto,
      final int cantidad, final double precio, final Continuation<? super Unit> $completion) {
    return RoomDatabaseKt.withTransaction(__db, (__cont) -> TicketDao.DefaultImpls.actualizarProductoYTotal(TicketDao_Impl.this, idTicket, codproducto, cantidad, precio, __cont), $completion);
  }

  @Override
  public Object anularTicket(final int id, final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfAnularTicket.acquire();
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
          __preparedStmtOfAnularTicket.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object ticketVenta(final int id, final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfTicketVenta.acquire();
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
          __preparedStmtOfTicketVenta.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object modificarDetalleTicket(final int idTicket, final String codProducto,
      final int cantidad, final double precio, final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfModificarDetalleTicket.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, cantidad);
        _argIndex = 2;
        _stmt.bindDouble(_argIndex, precio);
        _argIndex = 3;
        _stmt.bindLong(_argIndex, cantidad);
        _argIndex = 4;
        _stmt.bindDouble(_argIndex, precio);
        _argIndex = 5;
        _stmt.bindLong(_argIndex, idTicket);
        _argIndex = 6;
        _stmt.bindString(_argIndex, codProducto);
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
          __preparedStmtOfModificarDetalleTicket.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object actualizarTotalTicket(final int idTicket,
      final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfActualizarTotalTicket.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, idTicket);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, idTicket);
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
          __preparedStmtOfActualizarTotalTicket.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object obtenerEstadoTicket(final int idTicket,
      final Continuation<? super String> $completion) {
    final String _sql = "SELECT estado FROM ticket WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, idTicket);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<String>() {
      @Override
      @Nullable
      public String call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final String _result;
          if (_cursor.moveToFirst()) {
            if (_cursor.isNull(0)) {
              _result = null;
            } else {
              _result = _cursor.getString(0);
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
    }, $completion);
  }

  @Override
  public Flow<List<ReporteCajaEntity>> reporteCajaPorFecha(final String desde, final String hasta) {
    final String _sql = "SELECT usuario.nombre as usuario, date(fecha) as fecha, sum(total) as total FROM usuario inner join ticket on usuario.id = ticket.idusuario WHERE date(fecha) BETWEEN ? AND ? AND lower(ticket.estado) = lower('vigente') GROUP BY date(fecha), usuario.nombre ORDER BY date(fecha) DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindString(_argIndex, desde);
    _argIndex = 2;
    _statement.bindString(_argIndex, hasta);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"usuario",
        "ticket"}, new Callable<List<ReporteCajaEntity>>() {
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
  public Flow<List<ReporteTicketEntity>> reporteTicketPorFecha(final String desde,
      final String hasta) {
    final String _sql = "SELECT ticket.id, fecha, total, ticket.estado, cliente.nombre as cliente FROM cliente inner join ticket on cliente.id = ticket.idcliente WHERE date(fecha) >= ? AND date(fecha) <= ? ORDER BY ticket.id DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindString(_argIndex, desde);
    _argIndex = 2;
    _statement.bindString(_argIndex, hasta);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"cliente",
        "ticket"}, new Callable<List<ReporteTicketEntity>>() {
      @Override
      @NonNull
      public List<ReporteTicketEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = 0;
          final int _cursorIndexOfFecha = 1;
          final int _cursorIndexOfTotal = 2;
          final int _cursorIndexOfEstado = 3;
          final int _cursorIndexOfCliente = 4;
          final List<ReporteTicketEntity> _result = new ArrayList<ReporteTicketEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReporteTicketEntity _item;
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
            _item = new ReporteTicketEntity(_tmpId,_tmpFecha,_tmpTotal,_tmpEstado,_tmpCliente);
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
  public Object obtenerTicketPorId(final int idticket,
      final Continuation<? super ReporteTicketEntity> $completion) {
    final String _sql = "SELECT ticket.id, fecha, total, ticket.estado, cliente.nombre as cliente FROM cliente inner join ticket on cliente.id = ticket.idcliente WHERE ticket.id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, idticket);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<ReporteTicketEntity>() {
      @Override
      @Nullable
      public ReporteTicketEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = 0;
          final int _cursorIndexOfFecha = 1;
          final int _cursorIndexOfTotal = 2;
          final int _cursorIndexOfEstado = 3;
          final int _cursorIndexOfCliente = 4;
          final ReporteTicketEntity _result;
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
            _result = new ReporteTicketEntity(_tmpId,_tmpFecha,_tmpTotal,_tmpEstado,_tmpCliente);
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
  public Object reporteTicketPorId(final int idticket,
      final Continuation<? super List<ReporteTicketEntity>> $completion) {
    final String _sql = "SELECT ticket.id, fecha, total, ticket.estado, cliente.nombre as cliente FROM cliente inner join ticket on cliente.id = ticket.idcliente WHERE ticket.id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, idticket);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ReporteTicketEntity>>() {
      @Override
      @NonNull
      public List<ReporteTicketEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = 0;
          final int _cursorIndexOfFecha = 1;
          final int _cursorIndexOfTotal = 2;
          final int _cursorIndexOfEstado = 3;
          final int _cursorIndexOfCliente = 4;
          final List<ReporteTicketEntity> _result = new ArrayList<ReporteTicketEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReporteTicketEntity _item;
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
            _item = new ReporteTicketEntity(_tmpId,_tmpFecha,_tmpTotal,_tmpEstado,_tmpCliente);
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
  public Object reporteDetalleTicket(final int idticket,
      final Continuation<? super List<ReporteDetalleTicketEntity>> $completion) {
    final String _sql = "SELECT producto.codigobarra as codproducto, producto.descripcion, detalleticket.precio, cantidad, importe FROM producto inner join detalleticket on producto.codigobarra = detalleticket.codproducto WHERE idticket=?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, idticket);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ReporteDetalleTicketEntity>>() {
      @Override
      @NonNull
      public List<ReporteDetalleTicketEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfCodproducto = 0;
          final int _cursorIndexOfDescripcion = 1;
          final int _cursorIndexOfPrecio = 2;
          final int _cursorIndexOfCantidad = 3;
          final int _cursorIndexOfImporte = 4;
          final List<ReporteDetalleTicketEntity> _result = new ArrayList<ReporteDetalleTicketEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReporteDetalleTicketEntity _item;
            final String _tmpCodproducto;
            _tmpCodproducto = _cursor.getString(_cursorIndexOfCodproducto);
            final String _tmpDescripcion;
            _tmpDescripcion = _cursor.getString(_cursorIndexOfDescripcion);
            final double _tmpPrecio;
            _tmpPrecio = _cursor.getDouble(_cursorIndexOfPrecio);
            final int _tmpCantidad;
            _tmpCantidad = _cursor.getInt(_cursorIndexOfCantidad);
            final double _tmpImporte;
            _tmpImporte = _cursor.getDouble(_cursorIndexOfImporte);
            _item = new ReporteDetalleTicketEntity(_tmpCodproducto,_tmpDescripcion,_tmpPrecio,_tmpCantidad,_tmpImporte);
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
  public Flow<List<ExportaTicketEntity>> exportaTicketPorFecha(final String desde,
      final String hasta) {
    final String _sql = "SELECT distinct detalleticket.idticket, ticket.fecha, cliente.nrocli, detalleticket.id, detalleticket.cantidad, detalleticket.codproducto, detalleticket.precio FROM ((ticket inner join detalleticket on ticket.id = detalleticket.idticket) inner join cliente on ticket.idcliente = cliente.id)  WHERE date(fecha) >= ? AND date(fecha) <= ? ORDER BY ticket.id DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindString(_argIndex, desde);
    _argIndex = 2;
    _statement.bindString(_argIndex, hasta);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"ticket", "detalleticket",
        "cliente"}, new Callable<List<ExportaTicketEntity>>() {
      @Override
      @NonNull
      public List<ExportaTicketEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfIdticket = 0;
          final int _cursorIndexOfFecha = 1;
          final int _cursorIndexOfNrocli = 2;
          final int _cursorIndexOfId = 3;
          final int _cursorIndexOfCantidad = 4;
          final int _cursorIndexOfCodproducto = 5;
          final int _cursorIndexOfPrecio = 6;
          final List<ExportaTicketEntity> _result = new ArrayList<ExportaTicketEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ExportaTicketEntity _item;
            final int _tmpIdticket;
            _tmpIdticket = _cursor.getInt(_cursorIndexOfIdticket);
            final String _tmpFecha;
            _tmpFecha = _cursor.getString(_cursorIndexOfFecha);
            final String _tmpNrocli;
            _tmpNrocli = _cursor.getString(_cursorIndexOfNrocli);
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpCantidad;
            _tmpCantidad = _cursor.getInt(_cursorIndexOfCantidad);
            final String _tmpCodproducto;
            _tmpCodproducto = _cursor.getString(_cursorIndexOfCodproducto);
            final double _tmpPrecio;
            _tmpPrecio = _cursor.getDouble(_cursorIndexOfPrecio);
            _item = new ExportaTicketEntity(_tmpIdticket,_tmpFecha,_tmpNrocli,_tmpId,_tmpCodproducto,_tmpCantidad,_tmpPrecio);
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
  public Flow<List<ImprimeTicketEntity>> imprimeTicketPorId(final String desde,
      final String hasta) {
    final String _sql = "SELECT detalleticket.idticket, ticket.fecha, ticket.idcliente, cliente.nombre, detalleticket.id, detalleticket.cantidad, detalleticket.codproducto, detalleticket.precio, producto.descripcion, producto.codigobarra FROM ticket inner join detalleticket on ticket.id = detalleticket.idticket inner join cliente on ticket.idcliente=cliente.id inner join producto on detalleticket.codproducto=producto.codigobarra WHERE (date(fecha) >= ? AND date(fecha) <= ?)  ORDER BY ticket.id DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindString(_argIndex, desde);
    _argIndex = 2;
    _statement.bindString(_argIndex, hasta);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"ticket", "detalleticket",
        "cliente", "producto"}, new Callable<List<ImprimeTicketEntity>>() {
      @Override
      @NonNull
      public List<ImprimeTicketEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfIdticket = 0;
          final int _cursorIndexOfFecha = 1;
          final int _cursorIndexOfIdcliente = 2;
          final int _cursorIndexOfNombre = 3;
          final int _cursorIndexOfId = 4;
          final int _cursorIndexOfCantidad = 5;
          final int _cursorIndexOfCodproducto = 6;
          final int _cursorIndexOfPrecio = 7;
          final int _cursorIndexOfDescripcion = 8;
          final List<ImprimeTicketEntity> _result = new ArrayList<ImprimeTicketEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ImprimeTicketEntity _item;
            final int _tmpIdticket;
            _tmpIdticket = _cursor.getInt(_cursorIndexOfIdticket);
            final String _tmpFecha;
            _tmpFecha = _cursor.getString(_cursorIndexOfFecha);
            final int _tmpIdcliente;
            _tmpIdcliente = _cursor.getInt(_cursorIndexOfIdcliente);
            final String _tmpNombre;
            _tmpNombre = _cursor.getString(_cursorIndexOfNombre);
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpCantidad;
            _tmpCantidad = _cursor.getInt(_cursorIndexOfCantidad);
            final String _tmpCodproducto;
            _tmpCodproducto = _cursor.getString(_cursorIndexOfCodproducto);
            final double _tmpPrecio;
            _tmpPrecio = _cursor.getDouble(_cursorIndexOfPrecio);
            final String _tmpDescripcion;
            _tmpDescripcion = _cursor.getString(_cursorIndexOfDescripcion);
            _item = new ImprimeTicketEntity(_tmpIdticket,_tmpFecha,_tmpIdcliente,_tmpNombre,_tmpId,_tmpCodproducto,_tmpDescripcion,_tmpCantidad,_tmpPrecio);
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
  public Flow<List<ReporteTicketMensualEntity>> reporteTicketMensual(final String anio) {
    final String _sql = "SELECT case strftime('%m', fecha) when '01' then 'Ene' when '02' then 'Feb' when '03' then 'Mar' when '04' then 'Abr' when '05' then 'May' when '06' then 'Jun' when '07' then 'Jul' when '08' then 'Ago' when '09' then 'Set' when '10' then 'Oct' when '11' then 'Nov' when '12' then 'Dic' end as mes, sum(total) as total FROM ticket WHERE strftime('%Y', fecha) = ? AND lower(estado) = lower('vigente') GROUP BY strftime('%m', mes) ORDER BY strftime('%m', mes) ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, anio);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"ticket"}, new Callable<List<ReporteTicketMensualEntity>>() {
      @Override
      @NonNull
      public List<ReporteTicketMensualEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfMes = 0;
          final int _cursorIndexOfTotal = 1;
          final List<ReporteTicketMensualEntity> _result = new ArrayList<ReporteTicketMensualEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ReporteTicketMensualEntity _item;
            final String _tmpMes;
            _tmpMes = _cursor.getString(_cursorIndexOfMes);
            final double _tmpTotal;
            _tmpTotal = _cursor.getDouble(_cursorIndexOfTotal);
            _item = new ReporteTicketMensualEntity(_tmpMes,_tmpTotal);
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
