package ecarx.provider;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.IContentProvider;
import android.database.Cursor;
import android.database.SQLException;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.AndroidException;
import android.util.Log;
import ecarx.content.IntentHelper;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ECarXSettings {
    public static final String a = "GET_system";
    public static final String b = "GET_secure";
    public static final String c = "GET_global";
    public static final String d = "_user";
    public static final String e = "PUT_system";
    public static final String f = "PUT_secure";
    public static final String g = "PUT_global";
    public static final String h = "authorities";
    public static final String i = "account_types";
    public static final String j = "input_method_id";
    public static final String k = "ECarXSettings";
    private static final String l = "android";
    private static final String m = "ECarXSettings";
    private static final boolean n = true;
    private static String o = null;

    public static class SettingNotFoundException extends AndroidException {
        public SettingNotFoundException(String str) {
            super(str);
        }
    }

    public static class NameValueTable implements BaseColumns {
        public static final String c = "name";
        public static final String d = "value";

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
        private static final String[] c = {"value"};
        private static final String d = "name=?";
        private final String a;
        private final Uri b;
        private final HashMap<String, String> e = new HashMap<>();
        private long f = 0;
        private IContentProvider g = null;
        private final String h;
        private final String i;

        public NameValueCache(String str, Uri uri, String str2, String str3) {
            this.a = str;
            this.b = uri;
            this.h = str2;
            this.i = str3;
        }

        private IContentProvider a(ContentResolver contentResolver) {
            IContentProvider iContentProviderAcquireProvider;
            synchronized (this) {
                iContentProviderAcquireProvider = this.g;
                if (iContentProviderAcquireProvider == null) {
                    iContentProviderAcquireProvider = contentResolver.acquireProvider(this.b.getAuthority());
                    this.g = iContentProviderAcquireProvider;
                }
            }
            return iContentProviderAcquireProvider;
        }

        public boolean a(ContentResolver contentResolver, String str, String str2, int i) {
            try {
                Bundle bundle = new Bundle();
                bundle.putString("value", str2);
                bundle.putInt(ECarXSettings.d, i);
                a(contentResolver).call(contentResolver.getPackageName(), this.i, str, bundle);
                return true;
            } catch (RemoteException e) {
                Log.w("ECarXSettings", "Can't set key " + str + " in " + this.b, e);
                return false;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:71:0x01e0  */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v12, types: [android.database.Cursor] */
        /* JADX WARN: Type inference failed for: r1v17, types: [android.os.RemoteException] */
        /* JADX WARN: Type inference failed for: r1v19, types: [android.os.Bundle] */
        /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v9 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.String a(android.content.ContentResolver r10, java.lang.String r11, int r12) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 492
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: ecarx.provider.ECarXSettings.NameValueCache.a(android.content.ContentResolver, java.lang.String, int):java.lang.String");
        }
    }

    public static final class System extends NameValueTable {
        public static final String g = "volume_output";
        public static final String h = "volume_fade";
        public static final String i = "volume_balance";
        public static final String j = "ecarx_hardkey_effect";
        public static final Uri f = Uri.parse("content://ECarXSettings/system");
        public static final String e = "sys.settings_system_version";
        private static final NameValueCache k = new NameValueCache(e, f, ECarXSettings.a, ECarXSettings.e);

        public static String a(ContentResolver contentResolver, String str) {
            return a(contentResolver, str, UserHandle.myUserId());
        }

        public static String a(ContentResolver contentResolver, String str, int i2) {
            return k.a(contentResolver, str, i2);
        }

        public static boolean a(ContentResolver contentResolver, String str, String str2) {
            return a(contentResolver, str, str2, UserHandle.myUserId());
        }

        public static boolean a(ContentResolver contentResolver, String str, String str2, int i2) {
            return k.a(contentResolver, str, str2, i2);
        }

        public static int b(ContentResolver contentResolver, String str, int i2) {
            return a(contentResolver, str, i2, UserHandle.myUserId());
        }

        public static int a(ContentResolver contentResolver, String str, int i2, int i3) {
            String strA = a(contentResolver, str, i3);
            if (strA != null) {
                try {
                    return Integer.parseInt(strA);
                } catch (NumberFormatException e2) {
                    return i2;
                }
            }
            return i2;
        }

        public static int b(ContentResolver contentResolver, String str) throws SettingNotFoundException {
            return c(contentResolver, str, UserHandle.myUserId());
        }

        public static int c(ContentResolver contentResolver, String str, int i2) throws SettingNotFoundException {
            try {
                return Integer.parseInt(a(contentResolver, str, i2));
            } catch (NumberFormatException e2) {
                throw new SettingNotFoundException(str);
            }
        }

        public static boolean d(ContentResolver contentResolver, String str, int i2) {
            return b(contentResolver, str, i2, UserHandle.myUserId());
        }

        public static boolean b(ContentResolver contentResolver, String str, int i2, int i3) {
            return a(contentResolver, str, Integer.toString(i2), i3);
        }

        public static long a(ContentResolver contentResolver, String str, long j2) {
            return a(contentResolver, str, j2, UserHandle.myUserId());
        }

        public static long a(ContentResolver contentResolver, String str, long j2, int i2) {
            String strA = a(contentResolver, str, i2);
            if (strA != null) {
                try {
                    return Long.parseLong(strA);
                } catch (NumberFormatException e2) {
                    return j2;
                }
            }
            return j2;
        }

        public static long c(ContentResolver contentResolver, String str) throws SettingNotFoundException {
            return e(contentResolver, str, UserHandle.myUserId());
        }

        public static long e(ContentResolver contentResolver, String str, int i2) throws SettingNotFoundException {
            try {
                return Long.parseLong(a(contentResolver, str, i2));
            } catch (NumberFormatException e2) {
                throw new SettingNotFoundException(str);
            }
        }

        public static boolean b(ContentResolver contentResolver, String str, long j2) {
            return b(contentResolver, str, j2, UserHandle.myUserId());
        }

        public static boolean b(ContentResolver contentResolver, String str, long j2, int i2) {
            return a(contentResolver, str, Long.toString(j2), i2);
        }

        public static float a(ContentResolver contentResolver, String str, float f2) {
            return a(contentResolver, str, f2, UserHandle.myUserId());
        }

        public static float a(ContentResolver contentResolver, String str, float f2, int i2) {
            String strA = a(contentResolver, str, i2);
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
            return f(contentResolver, str, UserHandle.myUserId());
        }

        public static float f(ContentResolver contentResolver, String str, int i2) throws SettingNotFoundException {
            String strA = a(contentResolver, str, i2);
            if (strA == null) {
                throw new SettingNotFoundException(str);
            }
            try {
                return Float.parseFloat(strA);
            } catch (NumberFormatException e2) {
                throw new SettingNotFoundException(str);
            }
        }

        public static boolean b(ContentResolver contentResolver, String str, float f2) {
            return b(contentResolver, str, f2, UserHandle.myUserId());
        }

        public static boolean b(ContentResolver contentResolver, String str, float f2, int i2) {
            return a(contentResolver, str, Float.toString(f2), i2);
        }
    }

    public static final class MultiAudioPolicy implements BaseColumns {
        public static final Uri c = Uri.parse("content://ECarXSettings/multi_audio_policy");
        public static final String d = "_id";
        public static final String e = "prev_type";
        public static final String f = "next_type";
        public static final String g = "action";
        public static final String h = "autoresume";
        private static final String i = "MultiAudioPolicy";

        public static String a(ContentResolver contentResolver, int i2, int i3) {
            String string;
            Cursor cursorQuery = contentResolver.query(c, new String[]{g}, "prev_type=" + i2 + " AND next_type=" + i3, null, null);
            try {
                string = !cursorQuery.moveToNext() ? IntentHelper.bB : cursorQuery.getString(0);
            } catch (SQLException e2) {
                Log.e(i, "getAction() error", e2);
                string = IntentHelper.bB;
            } finally {
                cursorQuery.close();
            }
            return string;
        }

        public static boolean b(ContentResolver contentResolver, int i2, int i3) {
            Cursor cursorQuery = contentResolver.query(c, new String[]{h}, "prev_type=" + i2 + " AND next_type=" + i3, null, null);
            try {
                if (!cursorQuery.moveToNext()) {
                    return false;
                }
                boolean z = cursorQuery.getInt(0) != 0;
                cursorQuery.close();
                return z;
            } catch (SQLException e2) {
                Log.e(i, "canAutoresume() error", e2);
                return false;
            } finally {
                cursorQuery.close();
            }
            cursorQuery.close();
        }
    }

    public static final class AudioRoute implements BaseColumns {
        public static final Uri c = Uri.parse("content://ECarXSettings/audio_route");
        public static final String d = "_id";
        public static final String e = "type";
        public static final String f = "mode";
        public static final String g = "output";
        private static final String h = "AudioRoute";

        public static int a(ContentResolver contentResolver, int i) {
            Cursor cursorQuery = contentResolver.query(c, new String[]{f}, "type=" + i, null, null);
            try {
                if (cursorQuery.moveToNext()) {
                    return cursorQuery.getInt(0);
                }
                return -1;
            } catch (SQLException e2) {
                Log.e(h, "getMode() error:", e2);
                return -1;
            } finally {
                cursorQuery.close();
            }
            cursorQuery.close();
        }
    }

    public static final class MultiAudioMutex implements BaseColumns {
        public static final Uri c = Uri.parse("content://ECarXSettings/multi_audio_mutex");
        public static final String d = "_id";
        public static final String e = "prev_type";
        public static final String f = "next_type";
        public static final String g = "mutex";
        private static final String h = "MultiAudioMutex";

        public static boolean a(ContentResolver contentResolver, int i, int i2) {
            Cursor cursorQuery = contentResolver.query(c, new String[]{g}, "prev_type=" + i + " AND next_type=" + i2, null, null);
            try {
                if (!cursorQuery.moveToNext()) {
                    return false;
                }
                boolean z = cursorQuery.getInt(0) != 0;
                cursorQuery.close();
                return z;
            } catch (SQLException e2) {
                Log.e(h, "isMutex() error:", e2);
                return false;
            } finally {
                cursorQuery.close();
            }
            cursorQuery.close();
        }
    }

    public static final class MultiAudioVolume implements BaseColumns {
        public static final Uri c = Uri.parse("content://ECarXSettings/multi_audio_volume");
        public static final String d = "_id";
        public static final String e = "num";
        public static final String f = "type1";
        public static final String g = "type2";
        public static final String h = "type3";
        public static final String i = "type4";
        public static final String j = "type5";
        public static final String k = "volume1";
        public static final String l = "volume2";
        public static final String m = "volume3";
        public static final String n = "volume4";
        public static final String o = "volume5";
        private static final String p = "MultiAudioVolume";

        public static boolean a(ContentResolver contentResolver, LinkedHashMap<Integer, Integer> linkedHashMap) {
            int size = linkedHashMap.size();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            LinkedHashMap linkedHashMap3 = (LinkedHashMap) linkedHashMap.clone();
            for (int i2 = 0; i2 < size; i2++) {
                Iterator it = linkedHashMap3.keySet().iterator();
                int i3 = -1;
                while (it.hasNext()) {
                    int iIntValue = ((Integer) it.next()).intValue();
                    if (i3 >= 0 && i3 <= iIntValue) {
                        iIntValue = i3;
                    }
                    i3 = iIntValue;
                }
                linkedHashMap2.put(Integer.valueOf(i3), -1);
                linkedHashMap3.remove(Integer.valueOf(i3));
            }
            String[] strArr = new String[size];
            for (int i4 = 0; i4 < size; i4++) {
                strArr[i4] = BookStore.b + (i4 + 1);
            }
            String str = "num=" + size;
            Iterator it2 = linkedHashMap2.keySet().iterator();
            int i5 = 1;
            while (it2.hasNext()) {
                str = str + " AND type" + i5 + "=" + it2.next();
                i5++;
            }
            Cursor cursorQuery = contentResolver.query(c, strArr, str, null, null);
            try {
                if (!cursorQuery.moveToNext()) {
                    return false;
                }
                Iterator it3 = linkedHashMap2.keySet().iterator();
                int i6 = 0;
                while (it3.hasNext()) {
                    int iIntValue2 = ((Integer) it3.next()).intValue();
                    Iterator<Integer> it4 = linkedHashMap.keySet().iterator();
                    while (it4.hasNext()) {
                        int iIntValue3 = it4.next().intValue();
                        if (iIntValue2 == iIntValue3) {
                            linkedHashMap.put(Integer.valueOf(iIntValue3), Integer.valueOf(cursorQuery.getInt(i6)));
                        }
                    }
                    i6++;
                }
                return true;
            } catch (SQLException e2) {
                Log.e(p, "getVolumes() error:", e2);
                return false;
            } finally {
                cursorQuery.close();
            }
            cursorQuery.close();
        }

        public static void b(ContentResolver contentResolver, LinkedHashMap<Integer, Integer> linkedHashMap) {
            int i2;
            int size = linkedHashMap.size();
            int[] iArr = {-1, -1, -1, -1, -1};
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            LinkedHashMap linkedHashMap3 = (LinkedHashMap) linkedHashMap.clone();
            for (int i3 = 0; i3 < size; i3++) {
                int iIntValue = -1;
                Iterator it = linkedHashMap3.keySet().iterator();
                while (true) {
                    i2 = iIntValue;
                    if (it.hasNext()) {
                        iIntValue = ((Integer) it.next()).intValue();
                        if (i2 >= 0 && i2 <= iIntValue) {
                            iIntValue = i2;
                        }
                    }
                }
                linkedHashMap2.put(Integer.valueOf(i2), linkedHashMap3.get(Integer.valueOf(i2)));
                linkedHashMap3.remove(Integer.valueOf(i2));
                iArr[i3] = ((Integer) linkedHashMap2.get(Integer.valueOf(i2))).intValue();
            }
            String str = "num=" + size;
            Iterator it2 = linkedHashMap2.keySet().iterator();
            int i4 = 1;
            while (it2.hasNext()) {
                str = str + " AND type" + i4 + "=" + it2.next();
                i4++;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put(k, Integer.valueOf(iArr[0]));
            contentValues.put(l, Integer.valueOf(iArr[1]));
            contentValues.put(m, Integer.valueOf(iArr[2]));
            contentValues.put(n, Integer.valueOf(iArr[3]));
            contentValues.put(o, Integer.valueOf(iArr[4]));
            contentResolver.update(c, contentValues, str, null);
        }
    }

    public static final class VolumeFadePolicy implements BaseColumns {
        public static final Uri c = Uri.parse("content://ECarXSettings/volume_fade_policy");
        public static final String d = "_id";
        public static final String e = "type";
        public static final String f = "fadein";
        public static final String g = "fadeout";
        private static final String h = "VolumeFadePolicy";

        public static int a(ContentResolver contentResolver, int i) {
            Cursor cursorQuery = contentResolver.query(c, new String[]{f}, "type=" + i, null, null);
            if (cursorQuery == null) {
                Log.w(h, " getFadeInTime error!");
                return -1;
            }
            try {
                if (cursorQuery.moveToNext()) {
                    return cursorQuery.getInt(0);
                }
                return -1;
            } catch (SQLException e2) {
                Log.e(h, "getFadeInTime() error:", e2);
                return -1;
            } finally {
                cursorQuery.close();
            }
            cursorQuery.close();
        }

        public static int b(ContentResolver contentResolver, int i) {
            Cursor cursorQuery = contentResolver.query(c, new String[]{g}, "type=" + i, null, null);
            if (cursorQuery == null) {
                Log.w(h, " getFadeOutTime error!");
                return -1;
            }
            try {
                if (cursorQuery.moveToNext()) {
                    return cursorQuery.getInt(0);
                }
                return -1;
            } catch (SQLException e2) {
                Log.e(h, "getFadeOutTime() error:", e2);
                return -1;
            } finally {
                cursorQuery.close();
            }
            cursorQuery.close();
        }
    }
}
