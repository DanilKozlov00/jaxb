package com.ecarx.file_cut;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class FileCuter {
    public static int a(File file) {
        long length = file.length();
        return (int) (length % FileUtil.b == 0 ? length / FileUtil.b : (length / FileUtil.b) + 1);
    }

    public static String a(File file, String str, String str2) {
        return FileUtil.d + str + "/" + file.getName() + FileUtil.f + str2;
    }

    public static String a(String str) {
        return FileUtil.d + str;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008f A[EDGE_INSN: B:49:0x008f->B:29:0x008f BREAK  A[LOOP:1: B:40:0x0089->B:50:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.io.File[] a(java.io.File r12, java.lang.String r13) throws java.io.FileNotFoundException {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ecarx.file_cut.FileCuter.a(java.io.File, java.lang.String):java.io.File[]");
    }
}
