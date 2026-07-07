package com.ecarx.config_plugin.repo.local;

import android.content.Context;
import android.content.SharedPreferences;
import android.support.annotation.NonNull;
import android.support.v4.util.SimpleArrayMap;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class SPUtils {
    private static SimpleArrayMap<String, SPUtils> a = new SimpleArrayMap<>();
    private SharedPreferences b;

    public static SPUtils a(Context context) {
        return a(context, "");
    }

    public static SPUtils a(Context context, String str) {
        if (i(str)) {
            str = "spUtils";
        }
        SPUtils sPUtils = a.get(str);
        if (sPUtils == null) {
            SPUtils sPUtils2 = new SPUtils(context, str);
            a.put(str, sPUtils2);
            return sPUtils2;
        }
        return sPUtils;
    }

    private SPUtils(Context context, String str) {
        this.b = context.getSharedPreferences(str, 0);
    }

    public void a(@NonNull String str, @NonNull String str2) {
        this.b.edit().putString(str, str2).apply();
    }

    public String a(@NonNull String str) {
        return b(str, "");
    }

    public String b(@NonNull String str, @NonNull String str2) {
        return this.b.getString(str, str2);
    }

    public void a(@NonNull String str, int i) {
        this.b.edit().putInt(str, i).apply();
    }

    public int b(@NonNull String str) {
        return b(str, -1);
    }

    public int b(@NonNull String str, int i) {
        return this.b.getInt(str, i);
    }

    public void a(@NonNull String str, long j) {
        this.b.edit().putLong(str, j).apply();
    }

    public long c(@NonNull String str) {
        return b(str, -1L);
    }

    public long b(@NonNull String str, long j) {
        return this.b.getLong(str, j);
    }

    public void a(@NonNull String str, float f) {
        this.b.edit().putFloat(str, f).apply();
    }

    public float d(@NonNull String str) {
        return b(str, -1.0f);
    }

    public float b(@NonNull String str, float f) {
        return this.b.getFloat(str, f);
    }

    public void a(@NonNull String str, boolean z) {
        this.b.edit().putBoolean(str, z).apply();
    }

    public boolean e(@NonNull String str) {
        return b(str, false);
    }

    public boolean b(@NonNull String str, boolean z) {
        return this.b.getBoolean(str, z);
    }

    public void a(@NonNull String str, @NonNull Set<String> set) {
        this.b.edit().putStringSet(str, set).apply();
    }

    public Set<String> f(@NonNull String str) {
        return b(str, Collections.emptySet());
    }

    public Set<String> b(@NonNull String str, @NonNull Set<String> set) {
        return this.b.getStringSet(str, set);
    }

    public Map<String, ?> a() {
        return this.b.getAll();
    }

    public boolean g(@NonNull String str) {
        return this.b.contains(str);
    }

    public void h(@NonNull String str) {
        this.b.edit().remove(str).apply();
    }

    public void b() {
        this.b.edit().clear().apply();
    }

    private static boolean i(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}
