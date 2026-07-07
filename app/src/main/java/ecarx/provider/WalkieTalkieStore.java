package ecarx.provider;

import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class WalkieTalkieStore {
    public static final String a = "walkietalkie";

    public interface PERSONITEMColumns extends android.provider.BaseColumns {
        public static final String a = "name";
        public static final String b = "nickname";
        public static final String c = "level";
        public static final String d = "photo";
        public static final String e = "gid";
        public static final String f = "uid";
    }

    public interface REGIONSColumns extends android.provider.BaseColumns {
        public static final String a = "gid";
        public static final String b = "region";
        public static final String c = "onlinenum";
    }

    public interface TOPICGRPINFOColumns extends android.provider.BaseColumns {
        public static final String a = "gid";
        public static final String b = "gname";
        public static final String c = "createuid";
        public static final String d = "status";
        public static final String e = "opensubject";
        public static final String f = "closesubject";
        public static final String g = "widgetpicurl";
    }

    public interface WTGRPColumns extends android.provider.BaseColumns {
        public static final String a = "g_id";
        public static final String b = "gname";
        public static final String c = "subject";
        public static final String d = "createtime";
        public static final String e = "membernum";
        public static final String f = "groupid";
        public static final String g = "onlinenum";
        public static final String h = "ulevel";
        public static final String i = "applynum";
        public static final String j = "pubgrpflag";
    }

    public static final class WTGRP implements WTGRPColumns {
        public static Uri a() {
            return Uri.parse("content://walkietalkie/wtgrp");
        }
    }

    public static final class PERSONITEM implements PERSONITEMColumns {
        public static Uri a() {
            return Uri.parse("content://walkietalkie/personitem");
        }
    }

    public static final class TOPICGRPINFO implements TOPICGRPINFOColumns {
        public static Uri a() {
            return Uri.parse("content://walkietalkie/topicgrp");
        }
    }

    public static final class REGIONS implements REGIONSColumns {
        public static Uri a() {
            return Uri.parse("content://walkietalkie/personitem");
        }
    }
}
