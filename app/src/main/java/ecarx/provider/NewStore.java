package ecarx.provider;

import android.net.Uri;
import android.os.Environment;
import ecarx.mediastore.MediaStoreHelper;

/* JADX INFO: loaded from: classes.dex */
public class NewStore {
    public static final String a = "new";
    private static final String b = "NewStore";
    private static final String c = "content://new/";

    public static final class New {

        public interface NewClassColumns {
            public static final String e = "c_id";
            public static final String f = "classname";
        }

        public interface NewColumns extends android.provider.BaseColumns {
            public static final String a = "title";
            public static final String b = "description";
            public static final String c = "date";
            public static final String d = "class_id";
            public static final String e = "is_read";
        }

        public static final class News implements NewColumns {
            public static final Uri f = a(MediaStoreHelper.d);
            public static final Uri g = a(MediaStoreHelper.e);
            public static final String h = "vnd.android.cursor.dir/news";

            public static Uri a(String str) {
                return Uri.parse(NewStore.c + str + "/news");
            }

            public static Uri b(String str) {
                return str.startsWith(Environment.getExternalStorageDirectory().getPath()) ? g : f;
            }
        }

        public static final class NewClass implements NewClassColumns {
            public static final Uri a = a(MediaStoreHelper.d);
            public static final Uri b = a(MediaStoreHelper.e);
            public static final String c = "vnd.android.cursor.dir/newclasss";
            public static final String d = "vnd.android.cursor.item/newclass";

            public static Uri a(String str) {
                return Uri.parse(NewStore.c + str + "/newclass");
            }
        }
    }
}
