package ecarx.provider;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.SQLException;
import android.net.Uri;
import android.util.AndroidException;
import android.util.Log;
import com.google.android.collect.Maps;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class Settings {
    public static final String a = "ecarx_settings";
    private static final String b = "ECarXSettings";

    public static class SettingNotFoundException extends AndroidException {
        public SettingNotFoundException(String str) {
            super(str);
        }
    }

    public static class NameValueTable implements android.provider.BaseColumns {
        public static final String a = "name";
        public static final String b = "value";

        protected static boolean a(ContentResolver contentResolver, Uri uri, String str, String str2) {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("name", str);
                contentValues.put("value", str2);
                contentResolver.insert(uri, contentValues);
                return true;
            } catch (SQLException e) {
                Log.e("ECarXSettings", "Can't set key " + str + " in " + uri, e);
                return false;
            }
        }

        public static Uri a(Uri uri, String str) {
            return Uri.withAppendedPath(uri, str);
        }
    }

    private static class NameValueCache {
        private final String a;
        private final HashMap<String, String> b = Maps.newHashMap();
        private long c = 0;
        private final Uri d;

        NameValueCache(String str, Uri uri) {
            this.a = str;
            this.d = uri;
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x0099  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        java.lang.String a(android.content.ContentResolver r8, java.lang.String r9) throws java.lang.Throwable {
            /*
                r7 = this;
                r6 = 0
                java.lang.String r0 = r7.a
                r2 = 0
                long r0 = android.os.SystemProperties.getLong(r0, r2)
                long r2 = r7.c
                int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r2 == 0) goto L16
                java.util.HashMap<java.lang.String, java.lang.String> r2 = r7.b
                r2.clear()
                r7.c = r0
            L16:
                java.util.HashMap<java.lang.String, java.lang.String> r0 = r7.b
                boolean r0 = r0.containsKey(r9)
                if (r0 != 0) goto L89
                android.net.Uri r1 = r7.d     // Catch: android.database.SQLException -> L51 java.lang.Throwable -> L81
                r0 = 1
                java.lang.String[] r2 = new java.lang.String[r0]     // Catch: android.database.SQLException -> L51 java.lang.Throwable -> L81
                r0 = 0
                java.lang.String r3 = "value"
                r2[r0] = r3     // Catch: android.database.SQLException -> L51 java.lang.Throwable -> L81
                java.lang.String r3 = "name=?"
                r0 = 1
                java.lang.String[] r4 = new java.lang.String[r0]     // Catch: android.database.SQLException -> L51 java.lang.Throwable -> L81
                r0 = 0
                r4[r0] = r9     // Catch: android.database.SQLException -> L51 java.lang.Throwable -> L81
                r5 = 0
                r0 = r8
                android.database.Cursor r2 = r0.query(r1, r2, r3, r4, r5)     // Catch: android.database.SQLException -> L51 java.lang.Throwable -> L81
                if (r2 == 0) goto L99
                boolean r0 = r2.moveToNext()     // Catch: java.lang.Throwable -> L92 android.database.SQLException -> L94
                if (r0 == 0) goto L99
                r0 = 0
                java.lang.String r6 = r2.getString(r0)     // Catch: java.lang.Throwable -> L92 android.database.SQLException -> L94
                r0 = r6
            L46:
                java.util.HashMap<java.lang.String, java.lang.String> r1 = r7.b     // Catch: java.lang.Throwable -> L92 android.database.SQLException -> L97
                r1.put(r9, r0)     // Catch: java.lang.Throwable -> L92 android.database.SQLException -> L97
                if (r2 == 0) goto L50
                r2.close()
            L50:
                return r0
            L51:
                r1 = move-exception
                r2 = r6
                r0 = r6
            L54:
                java.lang.String r3 = "ECarXSettings"
                java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L92
                r4.<init>()     // Catch: java.lang.Throwable -> L92
                java.lang.String r5 = "Can't get key "
                java.lang.StringBuilder r4 = r4.append(r5)     // Catch: java.lang.Throwable -> L92
                java.lang.StringBuilder r4 = r4.append(r9)     // Catch: java.lang.Throwable -> L92
                java.lang.String r5 = " from "
                java.lang.StringBuilder r4 = r4.append(r5)     // Catch: java.lang.Throwable -> L92
                android.net.Uri r5 = r7.d     // Catch: java.lang.Throwable -> L92
                java.lang.StringBuilder r4 = r4.append(r5)     // Catch: java.lang.Throwable -> L92
                java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L92
                android.util.Log.e(r3, r4, r1)     // Catch: java.lang.Throwable -> L92
                if (r2 == 0) goto L50
                r2.close()
                goto L50
            L81:
                r0 = move-exception
                r2 = r6
            L83:
                if (r2 == 0) goto L88
                r2.close()
            L88:
                throw r0
            L89:
                java.util.HashMap<java.lang.String, java.lang.String> r0 = r7.b
                java.lang.Object r0 = r0.get(r9)
                java.lang.String r0 = (java.lang.String) r0
                goto L50
            L92:
                r0 = move-exception
                goto L83
            L94:
                r1 = move-exception
                r0 = r6
                goto L54
            L97:
                r1 = move-exception
                goto L54
            L99:
                r0 = r6
                goto L46
            */
            throw new UnsupportedOperationException("Method not decompiled: ecarx.provider.Settings.NameValueCache.a(android.content.ContentResolver, java.lang.String):java.lang.String");
        }
    }

    public static final class Secure extends NameValueTable {
        public static final String c = "sys.settings_secure_version";
        public static final String e = "logcat_enabled";
        public static final String f = "network_enabled";
        public static final String g = "network_always_connected";
        private static volatile NameValueCache h = null;
        public static final Uri d = Uri.parse("content://ecarx_settings/secure");

        public static synchronized String a(ContentResolver contentResolver, String str) {
            if (h == null) {
                h = new NameValueCache(c, d);
            }
            return h.a(contentResolver, str);
        }

        public static boolean a(ContentResolver contentResolver, String str, String str2) {
            return a(contentResolver, d, str, str2);
        }

        public static Uri a(String str) {
            return a(d, str);
        }

        public static int a(ContentResolver contentResolver, String str, int i) {
            String strA = a(contentResolver, str);
            if (strA != null) {
                try {
                    return Integer.parseInt(strA);
                } catch (NumberFormatException e2) {
                    return i;
                }
            }
            return i;
        }

        public static int b(ContentResolver contentResolver, String str) throws SettingNotFoundException {
            try {
                return Integer.parseInt(a(contentResolver, str));
            } catch (NumberFormatException e2) {
                throw new SettingNotFoundException(str);
            }
        }

        public static boolean b(ContentResolver contentResolver, String str, int i) {
            return a(contentResolver, str, Integer.toString(i));
        }

        public static long a(ContentResolver contentResolver, String str, long j) {
            String strA = a(contentResolver, str);
            if (strA != null) {
                try {
                    return Long.parseLong(strA);
                } catch (NumberFormatException e2) {
                    return j;
                }
            }
            return j;
        }

        public static long c(ContentResolver contentResolver, String str) throws SettingNotFoundException {
            try {
                return Long.parseLong(a(contentResolver, str));
            } catch (NumberFormatException e2) {
                throw new SettingNotFoundException(str);
            }
        }

        public static boolean b(ContentResolver contentResolver, String str, long j) {
            return a(contentResolver, str, Long.toString(j));
        }

        public static float a(ContentResolver contentResolver, String str, float f2) {
            String strA = a(contentResolver, str);
            if (strA != null) {
                try {
                    return Float.parseFloat(strA);
                } catch (NumberFormatException e2) {
                    return f2;
                }
            }
            return f2;
        }

        public static float d(ContentResolver contentResolver, String str) throws SettingNotFoundException {
            try {
                return Float.parseFloat(a(contentResolver, str));
            } catch (NumberFormatException e2) {
                throw new SettingNotFoundException(str);
            }
        }

        public static boolean b(ContentResolver contentResolver, String str, float f2) {
            return a(contentResolver, str, Float.toString(f2));
        }
    }
}
