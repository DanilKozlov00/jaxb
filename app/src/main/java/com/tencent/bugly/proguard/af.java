package com.tencent.bugly.proguard;

import android.annotation.TargetApi;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.io.File;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class af extends SQLiteOpenHelper {
    public static String a = "bugly_db";
    public static int b = 15;
    protected Context c;
    private List<com.tencent.bugly.a> d;

    /* JADX WARN: Illegal instructions before constructor call */
    public af(Context context, List<com.tencent.bugly.a> list) {
        StringBuilder sbAppend = new StringBuilder().append(a).append("_");
        com.tencent.bugly.crashreport.common.info.a.a(context).getClass();
        super(context, sbAppend.append("").toString(), (SQLiteDatabase.CursorFactory) null, b);
        this.c = context;
        this.d = list;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public synchronized void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.setLength(0);
            sb.append(" CREATE TABLE IF NOT EXISTS ").append("t_ui").append(" ( ").append("_id").append(" ").append("INTEGER PRIMARY KEY").append(" , ").append("_tm").append(" ").append("int").append(" , ").append("_ut").append(" ").append("int").append(" , ").append("_tp").append(" ").append("int").append(" , ").append("_dt").append(" ").append("blob").append(" , ").append("_pc").append(" ").append("text").append(" ) ");
            an.c(sb.toString(), new Object[0]);
            sQLiteDatabase.execSQL(sb.toString(), new String[0]);
            sb.setLength(0);
            sb.append(" CREATE TABLE IF NOT EXISTS ").append("t_lr").append(" ( ").append("_id").append(" ").append("INTEGER PRIMARY KEY").append(" , ").append("_tp").append(" ").append("int").append(" , ").append("_tm").append(" ").append("int").append(" , ").append("_pc").append(" ").append("text").append(" , ").append("_th").append(" ").append("text").append(" , ").append("_dt").append(" ").append("blob").append(" ) ");
            an.c(sb.toString(), new Object[0]);
            sQLiteDatabase.execSQL(sb.toString(), new String[0]);
            sb.setLength(0);
            sb.append(" CREATE TABLE IF NOT EXISTS ").append("t_pf").append(" ( ").append("_id").append(" ").append("integer").append(" , ").append("_tp").append(" ").append("text").append(" , ").append("_tm").append(" ").append("int").append(" , ").append("_dt").append(" ").append("blob").append(",primary key(").append("_id").append(",").append("_tp").append(" )) ");
            an.c(sb.toString(), new Object[0]);
            sQLiteDatabase.execSQL(sb.toString(), new String[0]);
            sb.setLength(0);
            sb.append(" CREATE TABLE IF NOT EXISTS ").append("t_cr").append(" ( ").append("_id").append(" ").append("INTEGER PRIMARY KEY").append(" , ").append("_tm").append(" ").append("int").append(" , ").append("_s1").append(" ").append("text").append(" , ").append("_up").append(" ").append("int").append(" , ").append("_me").append(" ").append("int").append(" , ").append("_uc").append(" ").append("int").append(" , ").append("_dt").append(" ").append("blob").append(" ) ");
            an.c(sb.toString(), new Object[0]);
            sQLiteDatabase.execSQL(sb.toString(), new String[0]);
            sb.setLength(0);
            sb.append(" CREATE TABLE IF NOT EXISTS ").append("dl_1002").append(" (").append("_id").append(" integer primary key autoincrement, ").append("_dUrl").append(" varchar(100), ").append("_sFile").append(" varchar(100), ").append("_sLen").append(" INTEGER, ").append("_tLen").append(" INTEGER, ").append("_MD5").append(" varchar(100), ").append("_DLTIME").append(" INTEGER)");
            an.c(sb.toString(), new Object[0]);
            sQLiteDatabase.execSQL(sb.toString(), new String[0]);
            sb.setLength(0);
            sb.append("CREATE TABLE IF NOT EXISTS ").append("ge_1002").append(" (").append("_id").append(" integer primary key autoincrement, ").append("_time").append(" INTEGER, ").append("_datas").append(" blob)");
            an.c(sb.toString(), new Object[0]);
            sQLiteDatabase.execSQL(sb.toString(), new String[0]);
            sb.setLength(0);
            sb.append(" CREATE TABLE IF NOT EXISTS ").append("st_1002").append(" ( ").append("_id").append(" ").append("integer").append(" , ").append("_tp").append(" ").append("text").append(" , ").append("_tm").append(" ").append("int").append(" , ").append("_dt").append(" ").append("blob").append(",primary key(").append("_id").append(",").append("_tp").append(" )) ");
            an.c(sb.toString(), new Object[0]);
            sQLiteDatabase.execSQL(sb.toString(), new String[0]);
        } catch (Throwable th) {
            if (!an.b(th)) {
                th.printStackTrace();
            }
        }
        if (this.d != null) {
            Iterator<com.tencent.bugly.a> it = this.d.iterator();
            while (it.hasNext()) {
                try {
                    it.next().onDbCreate(sQLiteDatabase);
                } catch (Throwable th2) {
                    if (!an.b(th2)) {
                        th2.printStackTrace();
                    }
                }
            }
        }
    }

    protected synchronized boolean a(SQLiteDatabase sQLiteDatabase) {
        boolean z = true;
        synchronized (this) {
            try {
                for (String str : new String[]{"t_lr", "t_ui", "t_pf"}) {
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str, new String[0]);
                }
            } catch (Throwable th) {
                if (!an.b(th)) {
                    th.printStackTrace();
                }
                z = false;
            }
        }
        return z;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public synchronized void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        an.d("[Database] Upgrade %d to %d , drop tables!", Integer.valueOf(i), Integer.valueOf(i2));
        if (this.d != null) {
            Iterator<com.tencent.bugly.a> it = this.d.iterator();
            while (it.hasNext()) {
                try {
                    it.next().onDbUpgrade(sQLiteDatabase, i, i2);
                } catch (Throwable th) {
                    if (!an.b(th)) {
                        th.printStackTrace();
                    }
                }
            }
        }
        if (a(sQLiteDatabase)) {
            onCreate(sQLiteDatabase);
        } else {
            an.d("[Database] Failed to drop, delete db.", new Object[0]);
            File databasePath = this.c.getDatabasePath(a);
            if (databasePath != null && databasePath.canWrite()) {
                databasePath.delete();
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    @TargetApi(11)
    public synchronized void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (com.tencent.bugly.crashreport.common.info.b.c() >= 11) {
            an.d("[Database] Downgrade %d to %d drop tables.", Integer.valueOf(i), Integer.valueOf(i2));
            if (this.d != null) {
                Iterator<com.tencent.bugly.a> it = this.d.iterator();
                while (it.hasNext()) {
                    try {
                        it.next().onDbDowngrade(sQLiteDatabase, i, i2);
                    } catch (Throwable th) {
                        if (!an.b(th)) {
                            th.printStackTrace();
                        }
                    }
                }
            }
            if (a(sQLiteDatabase)) {
                onCreate(sQLiteDatabase);
            } else {
                an.d("[Database] Failed to drop, delete db.", new Object[0]);
                File databasePath = this.c.getDatabasePath(a);
                if (databasePath != null && databasePath.canWrite()) {
                    databasePath.delete();
                }
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public synchronized SQLiteDatabase getReadableDatabase() {
        SQLiteDatabase readableDatabase;
        int i = 0;
        synchronized (this) {
            readableDatabase = null;
            while (readableDatabase == null && i < 5) {
                i++;
                try {
                    readableDatabase = super.getReadableDatabase();
                } catch (Throwable th) {
                    an.d("[Database] Try to get db(count: %d).", Integer.valueOf(i));
                    if (i == 5) {
                        an.e("[Database] Failed to get db.", new Object[0]);
                    }
                    try {
                        Thread.sleep(200L);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
        return readableDatabase;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public synchronized SQLiteDatabase getWritableDatabase() {
        SQLiteDatabase writableDatabase;
        int i = 0;
        synchronized (this) {
            writableDatabase = null;
            while (writableDatabase == null && i < 5) {
                i++;
                try {
                    writableDatabase = super.getWritableDatabase();
                } catch (Throwable th) {
                    an.d("[Database] Try to get db(count: %d).", Integer.valueOf(i));
                    if (i == 5) {
                        an.e("[Database] Failed to get db.", new Object[0]);
                    }
                    try {
                        Thread.sleep(200L);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
            if (writableDatabase == null) {
                an.d("[Database] db error delay error record 1min.", new Object[0]);
            }
        }
        return writableDatabase;
    }
}
