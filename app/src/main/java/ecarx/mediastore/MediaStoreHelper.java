package ecarx.mediastore;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.provider.MediaStore;

/* JADX INFO: loaded from: classes.dex */
public class MediaStoreHelper {
    public static final int a = 1;
    public static final int b = 2;
    public static final String c = "udisk";
    public static final String d = "internal";
    public static final String e = "external";
    public static final String f = "external_sd";
    public static final String g = "private";
    public static final String h = "udisk1";
    public static final String i = "udisk2";
    public static final String j = "internal_sd";

    public static final class Video {
        public static Bitmap a(ContentResolver contentResolver, long j, long j2, int i, BitmapFactory.Options options, int i2) {
            switch (i2) {
                case 1:
                    return MediaStore.Video.Thumbnails.getThumbnail_udisk(contentResolver, j, j2, i, options, MediaStoreHelper.c);
                case 2:
                    return MediaStore.Video.Thumbnails.getThumbnail_udisk(contentResolver, j, j2, i, options, MediaStoreHelper.h);
                default:
                    return null;
            }
        }
    }
}
