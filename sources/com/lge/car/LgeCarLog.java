package com.lge.car;

/* JADX INFO: loaded from: classes.dex */
public class LgeCarLog {
    private static final int MAX_TAG_LEN = 23;
    public static final String TAG_PLUGIN = "LGE.CAR.PLUGIN";
    public static final String TAG_PROPERTY = "LGE.CAR.PROPERTY";
    public static final String TAG_SERVICE = "LGE.CAR.SERVICE";
    public static final String TAG_TIME = "LGE.CAR.TIME";

    public static String concatTag(String tagPrefix, Class clazz) {
        String tag = tagPrefix + "." + clazz.getSimpleName();
        if (tag.length() > 23) {
            return tag.substring(0, 23);
        }
        return tag;
    }
}
