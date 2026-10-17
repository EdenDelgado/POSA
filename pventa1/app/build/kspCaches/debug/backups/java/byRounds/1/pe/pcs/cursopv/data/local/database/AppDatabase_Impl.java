package pe.pcs.cursopv.data.local.database;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;
import pe.pcs.cursopv.data.local.dao.ClienteDao;
import pe.pcs.cursopv.data.local.dao.ClienteDao_Impl;
import pe.pcs.cursopv.data.local.dao.ProductoDao;
import pe.pcs.cursopv.data.local.dao.ProductoDao_Impl;
import pe.pcs.cursopv.data.local.dao.TicketDao;
import pe.pcs.cursopv.data.local.dao.TicketDao_Impl;
import pe.pcs.cursopv.data.local.dao.UsuarioDao;
import pe.pcs.cursopv.data.local.dao.UsuarioDao_Impl;
import pe.pcs.cursopv.data.local.dao.VentaDao;
import pe.pcs.cursopv.data.local.dao.VentaDao_Impl;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile UsuarioDao _usuarioDao;

  private volatile ClienteDao _clienteDao;

  private volatile ProductoDao _productoDao;

  private volatile TicketDao _ticketDao;

  private volatile VentaDao _ventaDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(2) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `usuario` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `nombre` TEXT NOT NULL, `nick` TEXT NOT NULL, `email` TEXT NOT NULL, `clave` TEXT NOT NULL, `vigente` INTEGER NOT NULL)");
        db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_usuario_email` ON `usuario` (`email`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `cliente` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `nombre` TEXT NOT NULL, `nrocli` TEXT NOT NULL, `calle` TEXT NOT NULL, `numero` TEXT NOT NULL, `numint` TEXT NOT NULL, `colonia` TEXT NOT NULL, `estado` TEXT NOT NULL, `mail` TEXT NOT NULL, `vigente` INTEGER NOT NULL)");
        db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_cliente_nrocli` ON `cliente` (`nrocli`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `producto` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `nombre` TEXT NOT NULL, `descripcion` TEXT NOT NULL, `codigobarra` TEXT NOT NULL, `listaprecio` TEXT NOT NULL, `precio` REAL NOT NULL)");
        db.execSQL("CREATE UNIQUE INDEX IF NOT EXISTS `index_producto_codigobarra` ON `producto` (`codigobarra`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `ticket` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `fecha` TEXT NOT NULL, `total` REAL NOT NULL, `estado` TEXT NOT NULL, `idusuario` INTEGER NOT NULL, `idcliente` INTEGER NOT NULL, `nombre` TEXT NOT NULL, `daterecord` TEXT NOT NULL, `uuid` TEXT NOT NULL, FOREIGN KEY(`idusuario`) REFERENCES `usuario`(`id`) ON UPDATE NO ACTION ON DELETE NO ACTION , FOREIGN KEY(`idcliente`) REFERENCES `cliente`(`id`) ON UPDATE NO ACTION ON DELETE NO ACTION )");
        db.execSQL("CREATE TABLE IF NOT EXISTS `detalleticket` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `idticket` INTEGER NOT NULL, `codproducto` TEXT NOT NULL, `descripcion` TEXT NOT NULL, `cantidad` INTEGER NOT NULL, `precio` REAL NOT NULL, `importe` REAL NOT NULL, FOREIGN KEY(`idticket`) REFERENCES `ticket`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`codproducto`) REFERENCES `producto`(`codigobarra`) ON UPDATE NO ACTION ON DELETE NO ACTION )");
        db.execSQL("CREATE TABLE IF NOT EXISTS `venta` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `fecha` TEXT NOT NULL, `total` REAL NOT NULL, `estado` TEXT NOT NULL, `idusuario` INTEGER NOT NULL, `idcliente` INTEGER NOT NULL, `daterecord` TEXT NOT NULL, `uuid` TEXT NOT NULL, FOREIGN KEY(`idusuario`) REFERENCES `usuario`(`id`) ON UPDATE NO ACTION ON DELETE NO ACTION , FOREIGN KEY(`idcliente`) REFERENCES `cliente`(`id`) ON UPDATE NO ACTION ON DELETE NO ACTION )");
        db.execSQL("CREATE TABLE IF NOT EXISTS `detalleventa` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `descripcion` TEXT NOT NULL, `precio` REAL NOT NULL, `importe` REAL NOT NULL, `cantidad` INTEGER NOT NULL, `idventa` INTEGER NOT NULL, `codproducto` TEXT NOT NULL, FOREIGN KEY(`idventa`) REFERENCES `venta`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`codproducto`) REFERENCES `producto`(`id`) ON UPDATE NO ACTION ON DELETE NO ACTION )");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'ffbeb1886d5e57e2553008b2ad774f1e')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `usuario`");
        db.execSQL("DROP TABLE IF EXISTS `cliente`");
        db.execSQL("DROP TABLE IF EXISTS `producto`");
        db.execSQL("DROP TABLE IF EXISTS `ticket`");
        db.execSQL("DROP TABLE IF EXISTS `detalleticket`");
        db.execSQL("DROP TABLE IF EXISTS `venta`");
        db.execSQL("DROP TABLE IF EXISTS `detalleventa`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        db.execSQL("PRAGMA foreign_keys = ON");
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsUsuario = new HashMap<String, TableInfo.Column>(6);
        _columnsUsuario.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsuario.put("nombre", new TableInfo.Column("nombre", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsuario.put("nick", new TableInfo.Column("nick", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsuario.put("email", new TableInfo.Column("email", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsuario.put("clave", new TableInfo.Column("clave", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsuario.put("vigente", new TableInfo.Column("vigente", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysUsuario = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesUsuario = new HashSet<TableInfo.Index>(1);
        _indicesUsuario.add(new TableInfo.Index("index_usuario_email", true, Arrays.asList("email"), Arrays.asList("ASC")));
        final TableInfo _infoUsuario = new TableInfo("usuario", _columnsUsuario, _foreignKeysUsuario, _indicesUsuario);
        final TableInfo _existingUsuario = TableInfo.read(db, "usuario");
        if (!_infoUsuario.equals(_existingUsuario)) {
          return new RoomOpenHelper.ValidationResult(false, "usuario(pe.pcs.cursopv.data.local.entity.UsuarioEntity).\n"
                  + " Expected:\n" + _infoUsuario + "\n"
                  + " Found:\n" + _existingUsuario);
        }
        final HashMap<String, TableInfo.Column> _columnsCliente = new HashMap<String, TableInfo.Column>(10);
        _columnsCliente.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCliente.put("nombre", new TableInfo.Column("nombre", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCliente.put("nrocli", new TableInfo.Column("nrocli", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCliente.put("calle", new TableInfo.Column("calle", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCliente.put("numero", new TableInfo.Column("numero", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCliente.put("numint", new TableInfo.Column("numint", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCliente.put("colonia", new TableInfo.Column("colonia", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCliente.put("estado", new TableInfo.Column("estado", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCliente.put("mail", new TableInfo.Column("mail", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCliente.put("vigente", new TableInfo.Column("vigente", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysCliente = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesCliente = new HashSet<TableInfo.Index>(1);
        _indicesCliente.add(new TableInfo.Index("index_cliente_nrocli", true, Arrays.asList("nrocli"), Arrays.asList("ASC")));
        final TableInfo _infoCliente = new TableInfo("cliente", _columnsCliente, _foreignKeysCliente, _indicesCliente);
        final TableInfo _existingCliente = TableInfo.read(db, "cliente");
        if (!_infoCliente.equals(_existingCliente)) {
          return new RoomOpenHelper.ValidationResult(false, "cliente(pe.pcs.cursopv.data.local.entity.ClienteEntity).\n"
                  + " Expected:\n" + _infoCliente + "\n"
                  + " Found:\n" + _existingCliente);
        }
        final HashMap<String, TableInfo.Column> _columnsProducto = new HashMap<String, TableInfo.Column>(6);
        _columnsProducto.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProducto.put("nombre", new TableInfo.Column("nombre", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProducto.put("descripcion", new TableInfo.Column("descripcion", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProducto.put("codigobarra", new TableInfo.Column("codigobarra", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProducto.put("listaprecio", new TableInfo.Column("listaprecio", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsProducto.put("precio", new TableInfo.Column("precio", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysProducto = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesProducto = new HashSet<TableInfo.Index>(1);
        _indicesProducto.add(new TableInfo.Index("index_producto_codigobarra", true, Arrays.asList("codigobarra"), Arrays.asList("ASC")));
        final TableInfo _infoProducto = new TableInfo("producto", _columnsProducto, _foreignKeysProducto, _indicesProducto);
        final TableInfo _existingProducto = TableInfo.read(db, "producto");
        if (!_infoProducto.equals(_existingProducto)) {
          return new RoomOpenHelper.ValidationResult(false, "producto(pe.pcs.cursopv.data.local.entity.ProductoEntity).\n"
                  + " Expected:\n" + _infoProducto + "\n"
                  + " Found:\n" + _existingProducto);
        }
        final HashMap<String, TableInfo.Column> _columnsTicket = new HashMap<String, TableInfo.Column>(9);
        _columnsTicket.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTicket.put("fecha", new TableInfo.Column("fecha", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTicket.put("total", new TableInfo.Column("total", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTicket.put("estado", new TableInfo.Column("estado", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTicket.put("idusuario", new TableInfo.Column("idusuario", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTicket.put("idcliente", new TableInfo.Column("idcliente", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTicket.put("nombre", new TableInfo.Column("nombre", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTicket.put("daterecord", new TableInfo.Column("daterecord", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTicket.put("uuid", new TableInfo.Column("uuid", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysTicket = new HashSet<TableInfo.ForeignKey>(2);
        _foreignKeysTicket.add(new TableInfo.ForeignKey("usuario", "NO ACTION", "NO ACTION", Arrays.asList("idusuario"), Arrays.asList("id")));
        _foreignKeysTicket.add(new TableInfo.ForeignKey("cliente", "NO ACTION", "NO ACTION", Arrays.asList("idcliente"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesTicket = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoTicket = new TableInfo("ticket", _columnsTicket, _foreignKeysTicket, _indicesTicket);
        final TableInfo _existingTicket = TableInfo.read(db, "ticket");
        if (!_infoTicket.equals(_existingTicket)) {
          return new RoomOpenHelper.ValidationResult(false, "ticket(pe.pcs.cursopv.data.local.entity.TicketEntity).\n"
                  + " Expected:\n" + _infoTicket + "\n"
                  + " Found:\n" + _existingTicket);
        }
        final HashMap<String, TableInfo.Column> _columnsDetalleticket = new HashMap<String, TableInfo.Column>(7);
        _columnsDetalleticket.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDetalleticket.put("idticket", new TableInfo.Column("idticket", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDetalleticket.put("codproducto", new TableInfo.Column("codproducto", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDetalleticket.put("descripcion", new TableInfo.Column("descripcion", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDetalleticket.put("cantidad", new TableInfo.Column("cantidad", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDetalleticket.put("precio", new TableInfo.Column("precio", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDetalleticket.put("importe", new TableInfo.Column("importe", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysDetalleticket = new HashSet<TableInfo.ForeignKey>(2);
        _foreignKeysDetalleticket.add(new TableInfo.ForeignKey("ticket", "CASCADE", "NO ACTION", Arrays.asList("idticket"), Arrays.asList("id")));
        _foreignKeysDetalleticket.add(new TableInfo.ForeignKey("producto", "NO ACTION", "NO ACTION", Arrays.asList("codproducto"), Arrays.asList("codigobarra")));
        final HashSet<TableInfo.Index> _indicesDetalleticket = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoDetalleticket = new TableInfo("detalleticket", _columnsDetalleticket, _foreignKeysDetalleticket, _indicesDetalleticket);
        final TableInfo _existingDetalleticket = TableInfo.read(db, "detalleticket");
        if (!_infoDetalleticket.equals(_existingDetalleticket)) {
          return new RoomOpenHelper.ValidationResult(false, "detalleticket(pe.pcs.cursopv.data.local.entity.DetalleTicketEntity).\n"
                  + " Expected:\n" + _infoDetalleticket + "\n"
                  + " Found:\n" + _existingDetalleticket);
        }
        final HashMap<String, TableInfo.Column> _columnsVenta = new HashMap<String, TableInfo.Column>(8);
        _columnsVenta.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVenta.put("fecha", new TableInfo.Column("fecha", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVenta.put("total", new TableInfo.Column("total", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVenta.put("estado", new TableInfo.Column("estado", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVenta.put("idusuario", new TableInfo.Column("idusuario", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVenta.put("idcliente", new TableInfo.Column("idcliente", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVenta.put("daterecord", new TableInfo.Column("daterecord", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsVenta.put("uuid", new TableInfo.Column("uuid", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysVenta = new HashSet<TableInfo.ForeignKey>(2);
        _foreignKeysVenta.add(new TableInfo.ForeignKey("usuario", "NO ACTION", "NO ACTION", Arrays.asList("idusuario"), Arrays.asList("id")));
        _foreignKeysVenta.add(new TableInfo.ForeignKey("cliente", "NO ACTION", "NO ACTION", Arrays.asList("idcliente"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesVenta = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoVenta = new TableInfo("venta", _columnsVenta, _foreignKeysVenta, _indicesVenta);
        final TableInfo _existingVenta = TableInfo.read(db, "venta");
        if (!_infoVenta.equals(_existingVenta)) {
          return new RoomOpenHelper.ValidationResult(false, "venta(pe.pcs.cursopv.data.local.entity.VentaEntity).\n"
                  + " Expected:\n" + _infoVenta + "\n"
                  + " Found:\n" + _existingVenta);
        }
        final HashMap<String, TableInfo.Column> _columnsDetalleventa = new HashMap<String, TableInfo.Column>(7);
        _columnsDetalleventa.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDetalleventa.put("descripcion", new TableInfo.Column("descripcion", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDetalleventa.put("precio", new TableInfo.Column("precio", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDetalleventa.put("importe", new TableInfo.Column("importe", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDetalleventa.put("cantidad", new TableInfo.Column("cantidad", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDetalleventa.put("idventa", new TableInfo.Column("idventa", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDetalleventa.put("codproducto", new TableInfo.Column("codproducto", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysDetalleventa = new HashSet<TableInfo.ForeignKey>(2);
        _foreignKeysDetalleventa.add(new TableInfo.ForeignKey("venta", "CASCADE", "NO ACTION", Arrays.asList("idventa"), Arrays.asList("id")));
        _foreignKeysDetalleventa.add(new TableInfo.ForeignKey("producto", "NO ACTION", "NO ACTION", Arrays.asList("codproducto"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesDetalleventa = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoDetalleventa = new TableInfo("detalleventa", _columnsDetalleventa, _foreignKeysDetalleventa, _indicesDetalleventa);
        final TableInfo _existingDetalleventa = TableInfo.read(db, "detalleventa");
        if (!_infoDetalleventa.equals(_existingDetalleventa)) {
          return new RoomOpenHelper.ValidationResult(false, "detalleventa(pe.pcs.cursopv.data.local.entity.DetalleVentaEntity).\n"
                  + " Expected:\n" + _infoDetalleventa + "\n"
                  + " Found:\n" + _existingDetalleventa);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "ffbeb1886d5e57e2553008b2ad774f1e", "1f4200ba65404077a7b99db28b72bd53");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "usuario","cliente","producto","ticket","detalleticket","venta","detalleventa");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    final boolean _supportsDeferForeignKeys = android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP;
    try {
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = FALSE");
      }
      super.beginTransaction();
      if (_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA defer_foreign_keys = TRUE");
      }
      _db.execSQL("DELETE FROM `usuario`");
      _db.execSQL("DELETE FROM `cliente`");
      _db.execSQL("DELETE FROM `producto`");
      _db.execSQL("DELETE FROM `ticket`");
      _db.execSQL("DELETE FROM `detalleticket`");
      _db.execSQL("DELETE FROM `venta`");
      _db.execSQL("DELETE FROM `detalleventa`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = TRUE");
      }
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(UsuarioDao.class, UsuarioDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(ClienteDao.class, ClienteDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(ProductoDao.class, ProductoDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(TicketDao.class, TicketDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(VentaDao.class, VentaDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public UsuarioDao usuarioDao() {
    if (_usuarioDao != null) {
      return _usuarioDao;
    } else {
      synchronized(this) {
        if(_usuarioDao == null) {
          _usuarioDao = new UsuarioDao_Impl(this);
        }
        return _usuarioDao;
      }
    }
  }

  @Override
  public ClienteDao clienteDao() {
    if (_clienteDao != null) {
      return _clienteDao;
    } else {
      synchronized(this) {
        if(_clienteDao == null) {
          _clienteDao = new ClienteDao_Impl(this);
        }
        return _clienteDao;
      }
    }
  }

  @Override
  public ProductoDao productoDao() {
    if (_productoDao != null) {
      return _productoDao;
    } else {
      synchronized(this) {
        if(_productoDao == null) {
          _productoDao = new ProductoDao_Impl(this);
        }
        return _productoDao;
      }
    }
  }

  @Override
  public TicketDao ticketDao() {
    if (_ticketDao != null) {
      return _ticketDao;
    } else {
      synchronized(this) {
        if(_ticketDao == null) {
          _ticketDao = new TicketDao_Impl(this);
        }
        return _ticketDao;
      }
    }
  }

  @Override
  public VentaDao ventaDao() {
    if (_ventaDao != null) {
      return _ventaDao;
    } else {
      synchronized(this) {
        if(_ventaDao == null) {
          _ventaDao = new VentaDao_Impl(this);
        }
        return _ventaDao;
      }
    }
  }
}
