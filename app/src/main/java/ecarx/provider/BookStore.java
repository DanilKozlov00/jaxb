package ecarx.provider;

import android.net.Uri;
import android.os.Environment;
import ecarx.mediastore.MediaStoreHelper;

/* JADX INFO: loaded from: classes.dex */
public final class BookStore {
    public static final String a = "book";
    public static final String b = "volume";
    private static final String c = "BookStore";
    private static final String d = "content://book/";

    public static final class Book {

        public interface BookClassColumns extends android.provider.BaseColumns {
            public static final String e = "class_id";
            public static final String f = "bclassname";
            public static final String g = "bclass_key";
            public static final String h = "play_of_times";
            public static final String i = "last_of_time";
            public static final String j = "bclass_pinyin";
        }

        public interface BookColumns {
            public static final String a = "book_id";
            public static final String b = "book";
            public static final String c = "book_pinyin";
            public static final String d = "book_key";
            public static final String e = "length";
            public static final String f = "author";
            public static final String g = "author_pinyin";
            public static final String h = "reader";
            public static final String i = "reader_pinyin";
            public static final String j = "class_id";
            public static final String k = "book_art";
            public static final String l = "play_of_times";
            public static final String m = "last_of_time";
            public static final String n = "readtimes";
            public static final String o = "percent";
        }

        public interface ChapterColumns extends android.provider.BaseColumns {
            public static final String d = "_data";
            public static final String e = "_display_name";
            public static final String f = "chapter_lrc";
            public static final String g = "title";
            public static final String h = "title_key";
            public static final String i = "duration";
            public static final String j = "play_times";
            public static final String k = "last_time";
            public static final String l = "readtime";
            public static final String m = "isreadend";
            public static final String n = "book_id";
        }

        public static final class Chapter implements ChapterColumns {
            public static final Uri a = a(MediaStoreHelper.d);
            public static final Uri b = a(MediaStoreHelper.e);
            public static final String c = "vnd.android.cursor.dir/chapter";

            public static Uri a(String str) {
                return Uri.parse(BookStore.d + str + "/chapter");
            }

            public static Uri b(String str) {
                return str.startsWith(Environment.getExternalStorageDirectory().getPath()) ? b : a;
            }
        }

        public static final class Books implements android.provider.BaseColumns, BookColumns {
            public static final Uri p = a(MediaStoreHelper.d);
            public static final Uri q = a(MediaStoreHelper.e);
            public static final String r = "vnd.android.cursor.dir/books";
            public static final String s = "vnd.android.cursor.item/books";

            public static Uri a(String str) {
                return Uri.parse(BookStore.d + str + "/books");
            }
        }

        public static final class BookClass implements BookClassColumns {
            public static final Uri a = a(MediaStoreHelper.d);
            public static final Uri b = a(MediaStoreHelper.e);
            public static final String c = "vnd.android.cursor.dir/bclass";
            public static final String d = "vnd.android.cursor.item/bclass";

            public static Uri a(String str) {
                return Uri.parse(BookStore.d + str + "/bclass");
            }

            public static Uri b(String str) {
                return str.startsWith(Environment.getExternalStorageDirectory().getPath()) ? b : a;
            }
        }
    }

    public static Uri a() {
        return Uri.parse("content://book/none/media_scanner");
    }
}
