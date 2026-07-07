package ecarx.database;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.DefaultDatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.FileUtils;
import android.text.TextUtils;
import android.util.Log;
import ecarx.os.Environment;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public abstract class SQLiteOpenHelper {
    private static final String a = SQLiteOpenHelper.class.getSimpleName();
    private static final String j = Environment.getExtPrivateDirectory() + "/data/data/";
    private static final String k = "/databases/";
    private static final int l = 505;
    private static final int m = 489;
    private final Context b;
    private final String c;
    private final SQLiteDatabase.CursorFactory d;
    private final int e;
    private SQLiteDatabase f;
    private boolean g;
    private final DatabaseErrorHandler h;
    private final String i;

    public abstract void a(SQLiteDatabase sQLiteDatabase);

    public abstract void a(SQLiteDatabase sQLiteDatabase, int i, int i2);

    public SQLiteOpenHelper(Context context, String str, String str2, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        this(context, str, str2, cursorFactory, i, new DefaultDatabaseErrorHandler());
    }

    public SQLiteOpenHelper(Context context, String str, String str2, SQLiteDatabase.CursorFactory cursorFactory, int i, DatabaseErrorHandler databaseErrorHandler) {
        this.f = null;
        this.g = false;
        if (i < 1) {
            throw new IllegalArgumentException("Version must be >= 1, was " + i);
        }
        if (databaseErrorHandler == null) {
            throw new IllegalArgumentException("DatabaseErrorHandler param value can't be null.");
        }
        this.b = context;
        this.c = str2;
        this.d = cursorFactory;
        this.e = i;
        this.h = databaseErrorHandler;
        Log.w(a, "SQLiteOpenHelper init packageName :" + str + " |dbName:" + str2);
        if (!TextUtils.isEmpty(str)) {
            c(str);
            d(str);
            String str3 = j + str + k;
            this.i = new File((str3.charAt(str3.length() + (-1)) != '/' ? str3 + File.separator : str3) + this.c).getPath();
            Log.w(a, "SQLiteOpenHelper create db path = " + this.i);
            return;
        }
        this.i = null;
    }

    public String a() {
        return this.c;
    }

    public synchronized SQLiteDatabase b() {
        return a(this.i);
    }

    public SQLiteDatabase a(String str) throws Throwable {
        Throwable th;
        SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase;
        SQLiteDatabase sQLiteDatabase = null;
        if (this.f != null) {
            if (!this.f.isOpen()) {
                this.f = null;
            } else if (!this.f.isReadOnly()) {
                return this.f;
            }
        }
        if (this.g) {
            throw new IllegalStateException("getWritableDatabase called recursively");
        }
        try {
            this.g = true;
            if (this.c == null) {
                sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.create(null);
            } else if (TextUtils.isEmpty(str)) {
                sQLiteDatabaseOpenOrCreateDatabase = this.b.openOrCreateDatabase(this.c, 0, this.d, this.h);
            } else {
                SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase2 = SQLiteDatabase.openOrCreateDatabase(str, this.d);
                a(str, 0, 0);
                sQLiteDatabaseOpenOrCreateDatabase = sQLiteDatabaseOpenOrCreateDatabase2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            int version = sQLiteDatabaseOpenOrCreateDatabase.getVersion();
            if (version != this.e) {
                sQLiteDatabaseOpenOrCreateDatabase.beginTransaction();
                try {
                    if (version == 0) {
                        a(sQLiteDatabaseOpenOrCreateDatabase);
                    } else if (version > this.e) {
                        a(sQLiteDatabaseOpenOrCreateDatabase, version, this.e);
                    } else {
                        a(sQLiteDatabaseOpenOrCreateDatabase, version, this.e);
                    }
                    sQLiteDatabaseOpenOrCreateDatabase.setVersion(this.e);
                    sQLiteDatabaseOpenOrCreateDatabase.setTransactionSuccessful();
                } finally {
                    sQLiteDatabaseOpenOrCreateDatabase.endTransaction();
                }
            }
            b(sQLiteDatabaseOpenOrCreateDatabase);
            this.g = false;
            if (this.f != null) {
                try {
                    this.f.close();
                } catch (Exception e) {
                }
            }
            this.f = sQLiteDatabaseOpenOrCreateDatabase;
            return sQLiteDatabaseOpenOrCreateDatabase;
        } catch (Throwable th3) {
            th = th3;
            sQLiteDatabase = sQLiteDatabaseOpenOrCreateDatabase;
            this.g = false;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.close();
            }
            throw th;
        }
    }

    public synchronized SQLiteDatabase c() {
        return b(this.i);
    }

    private SQLiteDatabase b(String str) {
        SQLiteDatabase sQLiteDatabase = null;
        if (this.f != null) {
            if (!this.f.isOpen()) {
                this.f = null;
            } else {
                return this.f;
            }
        }
        if (this.g) {
            throw new IllegalStateException("getReadableDatabase called recursively");
        }
        try {
            return a(str);
        } catch (SQLiteException e) {
            if (this.c == null) {
                throw e;
            }
            Log.e(a, "Couldn't open " + this.c + " for writing (will try read-only):", e);
            try {
                this.g = true;
                if (TextUtils.isEmpty(str)) {
                    str = this.b.getDatabasePath(this.c).getPath();
                }
                SQLiteDatabase sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(str, this.d, 1, this.h);
                if (sQLiteDatabaseOpenDatabase.getVersion() != this.e) {
                    throw new SQLiteException("Can't upgrade read-only database from version " + sQLiteDatabaseOpenDatabase.getVersion() + " to " + this.e + ": " + str);
                }
                b(sQLiteDatabaseOpenDatabase);
                Log.w(a, "Opened " + this.c + " in read-only mode");
                this.f = sQLiteDatabaseOpenDatabase;
                SQLiteDatabase sQLiteDatabase2 = this.f;
                this.g = false;
                if (sQLiteDatabaseOpenDatabase == null || sQLiteDatabaseOpenDatabase == this.f) {
                    return sQLiteDatabase2;
                }
                sQLiteDatabaseOpenDatabase.close();
                return sQLiteDatabase2;
            } catch (Throwable th) {
                this.g = false;
                if (0 != 0 && null != this.f) {
                    sQLiteDatabase.close();
                }
                throw th;
            }
        }
    }

    public synchronized void d() {
        if (this.g) {
            throw new IllegalStateException("Closed during initialization");
        }
        if (this.f != null && this.f.isOpen()) {
            this.f.close();
            this.f = null;
        }
    }

    public void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        throw new SQLiteException("Can't downgrade database from version " + i + " to " + i2);
    }

    public void b(SQLiteDatabase sQLiteDatabase) {
    }

    private void a(String str, int i, int i2) {
        int i3 = i2 | 384;
        if ((i & 1) != 0) {
            i3 |= 4;
        }
        if ((i & 2) != 0) {
            i3 |= 2;
        }
        FileUtils.setPermissions(str, i3, -1, -1);
    }

    private void c(String str) {
        File file = new File(j + str);
        if (!file.exists()) {
            file.mkdirs();
            a(file.getPath(), 0, l);
        } else if (!file.isDirectory()) {
            file.delete();
            file.mkdirs();
            a(file.getPath(), 0, l);
        }
    }

    private void d(String str) {
        File file = new File(j + str + k);
        if (!file.exists()) {
            file.mkdirs();
            a(file.getPath(), 0, m);
        } else if (!file.isDirectory()) {
            file.delete();
            file.mkdirs();
            a(file.getPath(), 0, m);
        }
    }
}
