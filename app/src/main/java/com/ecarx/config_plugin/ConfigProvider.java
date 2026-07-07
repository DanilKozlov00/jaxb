package com.ecarx.config_plugin;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.util.Log;
import com.ecarx.config_plugin.repo.entity.ECarxIdRes;
import com.ecarx.config_plugin.utils.impl.EcarxIdUtil;

/* JADX INFO: loaded from: classes.dex */
public class ConfigProvider extends ContentProvider {
    public static final String a = "ConfigProvider";
    public static final String b = "cursor_value";
    public static final String c = "cursor_code";
    public static final String d = "com.ecarx.config.ConfigProvider";
    public static final String e = "ecarxId";
    public static final int f = 500;
    public static final int g = 0;
    private static final UriMatcher h = new UriMatcher(-1);

    static {
        h.addURI(d, e, 0);
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{b, c});
        Object[] objArr = new Object[2];
        switch (h.match(uri)) {
            case 0:
                ECarxIdRes eCarxIdResA = EcarxIdUtil.a();
                objArr[0] = eCarxIdResA.getEcarxId();
                objArr[1] = Integer.valueOf(eCarxIdResA.getCode());
                Log.i(a, "eCarxIdRes: " + eCarxIdResA.toString());
                break;
        }
        matrixCursor.addRow(objArr);
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
