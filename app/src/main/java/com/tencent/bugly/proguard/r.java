package com.tencent.bugly.proguard;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.bugly.beta.tinker.TinkerManager;
import com.tencent.bugly.beta.upgrade.BetaGrayStrategy;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.io.File;
import java.util.Iterator;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class r {
    public static synchronized void a(Context context) {
        String str;
        boolean z;
        String strA;
        final com.tencent.bugly.beta.global.e eVar = com.tencent.bugly.beta.global.e.E;
        String absolutePath = context.getDir("dex", 0).getAbsolutePath();
        String absolutePath2 = context.getDir("tmpPatch", 32768).getAbsolutePath();
        eVar.G = new File(absolutePath, TinkerManager.PATCH_NAME);
        if (TextUtils.isEmpty(com.tencent.bugly.beta.global.a.b("PatchFile", ""))) {
            com.tencent.bugly.beta.global.a.a("PatchFile", eVar.G.getAbsolutePath());
        }
        eVar.H = new File(absolutePath2, "tmpPatch.apk");
        if (eVar.G != null && TextUtils.isEmpty(com.tencent.bugly.beta.global.a.b("PatchFile", ""))) {
            com.tencent.bugly.beta.global.a.a("PatchFile", eVar.G.getAbsolutePath());
        }
        eVar.I = context.getDir("tmpPatch", 0);
        if (eVar.I != null && TextUtils.isEmpty(com.tencent.bugly.beta.global.a.b("PatchTmpDir", ""))) {
            com.tencent.bugly.beta.global.a.a("PatchTmpDir", eVar.G.getAbsolutePath());
        }
        BetaGrayStrategy betaGrayStrategy = (BetaGrayStrategy) com.tencent.bugly.beta.global.a.a("st.bch", BetaGrayStrategy.CREATOR);
        if (betaGrayStrategy != null && betaGrayStrategy.a != null && betaGrayStrategy.a.p == 3) {
            if (betaGrayStrategy.a.l != null) {
                eVar.M = betaGrayStrategy.a.l.get("H2");
            }
            eVar.N = com.tencent.bugly.beta.global.a.b("PatchResult", false);
            eVar.O = Integer.valueOf(com.tencent.bugly.beta.global.a.b("PATCH_MAX_TIMES", "0")).intValue();
            if (!eVar.N) {
                an.a("[patch] inject failure", new Object[0]);
                if (!com.tencent.bugly.beta.global.a.b("UPLOAD_PATCH_RESULT", false)) {
                    com.tencent.bugly.beta.global.a.a("UPLOAD_PATCH_RESULT", true);
                    if (p.a.a(new w("active", System.currentTimeMillis(), (byte) 1, 0L, null, betaGrayStrategy.a.m, betaGrayStrategy.a.p, null))) {
                        an.a("save patch failed event success!", new Object[0]);
                    } else {
                        an.e("save patch failed event failed!", new Object[0]);
                    }
                    if (com.tencent.bugly.beta.global.e.E.G != null && com.tencent.bugly.beta.global.e.E.G.exists() && com.tencent.bugly.beta.global.e.E.G.delete()) {
                        an.a("[patch] delete patch.apk success", new Object[0]);
                    }
                }
            } else {
                an.a("[patch] inject success", new Object[0]);
                if (!com.tencent.bugly.beta.global.a.b("UPLOAD_PATCH_RESULT", false)) {
                    com.tencent.bugly.beta.global.a.a("UPLOAD_PATCH_RESULT", true);
                    if (p.a.a(new w("active", System.currentTimeMillis(), (byte) 0, 0L, null, betaGrayStrategy.a.m, betaGrayStrategy.a.p, null))) {
                        an.a("save patch success event success!", new Object[0]);
                    } else {
                        an.e("save patch success event failed!", new Object[0]);
                    }
                }
            }
        } else {
            if (TinkerManager.getInstance().getPatchDirectory(eVar.s) != null && !TinkerManager.getInstance().getPatchDirectory(eVar.s).exists()) {
                com.tencent.bugly.beta.global.a.a("IS_PATCH_ROLL_BACK", false);
            }
            if (com.tencent.bugly.beta.global.a.b("IS_PATCH_ROLL_BACK", false)) {
                TinkerManager.getInstance().onPatchRollback(false);
            }
        }
        if (TextUtils.isEmpty(TinkerManager.getNewTinkerId())) {
            an.d("[patch] tinker new id is null ,so patch version is invalid", new Object[0]);
            eVar.M = "";
        }
        aq.b("G15", eVar.M);
        File file = com.tencent.bugly.beta.global.e.E.H;
        if (file != null && file.exists() && file.delete()) {
            an.a("[patch] delete tmpPatch.apk success", new Object[0]);
        }
        File file2 = com.tencent.bugly.beta.global.e.E.G;
        if (file2 != null && file2.exists() && (strA = aq.a(file2, "SHA")) != null) {
            com.tencent.bugly.beta.global.e.E.L = strA;
        }
        if (TinkerManager.isTinkerManagerInstalled()) {
            if (TextUtils.isEmpty(eVar.J)) {
                eVar.J = TinkerManager.getTinkerId();
            }
            an.a("TINKER_ID:" + eVar.J, new Object[0]);
            eVar.K = TinkerManager.getNewTinkerId();
            an.a("NEW_TINKER_ID:" + eVar.K, new Object[0]);
            TinkerManager.getInstance().setTinkerListener(new TinkerManager.TinkerListener() { // from class: com.tencent.bugly.proguard.r.1
                @Override // com.tencent.bugly.beta.tinker.TinkerManager.TinkerListener
                public void onDownloadSuccess(String str2) {
                    if (eVar.W != null) {
                        eVar.W.onDownloadSuccess(str2);
                    }
                }

                @Override // com.tencent.bugly.beta.tinker.TinkerManager.TinkerListener
                public void onDownloadFailure(String str2) {
                    if (eVar.W != null) {
                        eVar.W.onDownloadFailure(str2);
                    }
                }

                @Override // com.tencent.bugly.beta.tinker.TinkerManager.TinkerListener
                public void onPatchStart() {
                    eVar.ac = true;
                    com.tencent.bugly.beta.global.a.a("IS_PATCHING", true);
                }

                @Override // com.tencent.bugly.beta.tinker.TinkerManager.TinkerListener
                public void onApplySuccess(String str2) {
                    eVar.ac = false;
                    eVar.N = true;
                    com.tencent.bugly.beta.global.a.a("IS_PATCHING", false);
                    com.tencent.bugly.beta.global.a.a("PatchResult", true);
                    an.a("Tinker patch success, result: " + str2, new Object[0]);
                    if (eVar.X) {
                        com.tencent.bugly.beta.ui.g.a(new com.tencent.bugly.beta.ui.e(), true);
                    }
                    if (eVar.W != null) {
                        eVar.W.onApplySuccess(str2);
                    }
                }

                @Override // com.tencent.bugly.beta.tinker.TinkerManager.TinkerListener
                public void onApplyFailure(String str2) {
                    eVar.N = false;
                    com.tencent.bugly.beta.global.a.a("PatchResult", false);
                    com.tencent.bugly.beta.global.a.a("IS_PATCHING", false);
                    an.a("Tinker patch failure, result: " + str2, new Object[0]);
                    if (eVar.W != null) {
                        eVar.W.onApplyFailure(str2);
                    }
                }

                @Override // com.tencent.bugly.beta.tinker.TinkerManager.TinkerListener
                public void onPatchRollback() {
                    an.a("patch rollback callback.", new Object[0]);
                    if (eVar.W != null) {
                        eVar.W.onPatchRollback();
                    }
                    if (TinkerManager.getInstance().getPatchDirectory(eVar.s) != null && !TinkerManager.getInstance().getPatchDirectory(eVar.s).exists()) {
                        com.tencent.bugly.beta.global.a.a("IS_PATCH_ROLL_BACK", false);
                    }
                }
            });
        }
        if (TextUtils.isEmpty(com.tencent.bugly.beta.global.a.b("BaseArchName", "")) && (str = eVar.s.getApplicationInfo().nativeLibraryDir) != null) {
            File[] fileArrListFiles = new File(str).listFiles();
            boolean z2 = false;
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                int length = fileArrListFiles.length;
                int i = 0;
                while (i < length) {
                    File file3 = fileArrListFiles[i];
                    if (file3.getName().endsWith(".so")) {
                        String strReplace = file3.getName().replace(".so", "");
                        String strSubstring = strReplace.startsWith(ShareConstants.SO_PATH) ? strReplace.substring(strReplace.indexOf(ShareConstants.SO_PATH) + 3) : strReplace;
                        an.a("libName:" + strSubstring, new Object[0]);
                        String absolutePath3 = file3.getAbsolutePath();
                        an.a("soFilePath:" + absolutePath3, new Object[0]);
                        Iterator<String> it = eVar.aa.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z = z2;
                                break;
                            } else if (strSubstring.equals(it.next())) {
                                z = true;
                                break;
                            }
                        }
                        if (!z) {
                            z = false;
                            String strB = com.tencent.bugly.beta.global.a.b(absolutePath3);
                            an.a("archName:" + strB, new Object[0]);
                            if (strB != null && strB.equals("armeabi-v5te")) {
                                strB = "armeabi";
                            }
                            com.tencent.bugly.beta.global.a.a(strSubstring, strB);
                            if (TextUtils.isEmpty(com.tencent.bugly.beta.global.a.b("BaseArchName", ""))) {
                                com.tencent.bugly.beta.global.a.a("BaseArchName", strB);
                            }
                        }
                    } else {
                        z = z2;
                    }
                    i++;
                    z2 = z;
                }
            }
        }
    }
}
