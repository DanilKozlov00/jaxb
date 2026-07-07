package com.ecarx.config_plugin;

import android.content.Context;
import android.content.SharedPreferences;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class SPHelper {
    private static final String b = "SPHelper";
    private static final String c = "ecarx_config_sp";
    private static SPHelper d;
    private static SoftReference<Map<String, Object>> e;
    SharedPreferences a;

    public SPHelper(Context context) {
        this.a = context.getSharedPreferences(c, 0);
    }

    public static synchronized SPHelper a(Context context) {
        if (d == null) {
            d = new SPHelper(context);
        }
        return d;
    }

    private static Object c(String str) {
        Map<String, Object> map;
        if (e == null || (map = e.get()) == null) {
            return null;
        }
        return map.get(str);
    }

    private static void b(String str, Object obj) {
        Map<String, Object> map;
        if (e == null) {
            map = new HashMap<>();
            e = new SoftReference<>(map);
        } else {
            map = e.get();
            if (map == null) {
                map = new HashMap<>();
                e = new SoftReference<>(map);
            }
        }
        map.put(str, obj);
    }

    private static void c() {
        Map<String, Object> map;
        if (e != null && (map = e.get()) != null) {
            map.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized <T> void a(String str, T t) {
        if (this.a != null && !t.equals(c(str))) {
            SharedPreferences.Editor editorEdit = this.a.edit();
            if (t instanceof Boolean) {
                editorEdit.putBoolean(str, ((Boolean) t).booleanValue());
            }
            if (t instanceof String) {
                editorEdit.putString(str, (String) t);
            }
            if (t instanceof Integer) {
                editorEdit.putInt(str, ((Integer) t).intValue());
            }
            if (t instanceof Long) {
                editorEdit.putLong(str, ((Long) t).longValue());
            }
            if (t instanceof Float) {
                editorEdit.putFloat(str, ((Float) t).floatValue());
            }
            editorEdit.commit();
            b(str, t);
        }
    }

    public String a(String str, String str2) {
        return this.a == null ? str2 : this.a.getString(str, str2);
    }

    public int a(String str, int i) {
        return this.a == null ? i : this.a.getInt(str, i);
    }

    public float a(String str, float f) {
        return this.a == null ? f : this.a.getFloat(str, f);
    }

    public boolean a(String str, boolean z) {
        return this.a == null ? z : this.a.getBoolean(str, z);
    }

    public long a(String str, long j) {
        return this.a == null ? j : this.a.getLong(str, j);
    }

    public boolean a(String str) {
        if (this.a == null) {
            return false;
        }
        return this.a.contains(str);
    }

    public void b(String str) {
        if (this.a != null) {
            SharedPreferences.Editor editorEdit = this.a.edit();
            editorEdit.remove(str);
            editorEdit.commit();
        }
    }

    public void a() {
        SharedPreferences.Editor editorEdit = this.a.edit();
        editorEdit.clear();
        editorEdit.commit();
        c();
    }

    public Map<String, ?> b() {
        return this.a.getAll();
    }
}
