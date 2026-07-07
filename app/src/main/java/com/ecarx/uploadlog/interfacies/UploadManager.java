package com.ecarx.uploadlog.interfacies;

import com.ecarx.framework.ApiClient;
import com.ecarx.uploadlog.api.UploadApi;
import com.ecarx.uploadlog.interfacies.impl.AspectUpload;
import com.ecarx.uploadlog.interfacies.impl.UploadImpl;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class UploadManager implements Upload {
    private UploadImpl b;

    private UploadManager() {
    }

    public static UploadManager a() {
        return Holder.a;
    }

    private static class Holder {
        private static UploadManager a = new UploadManager();

        private Holder() {
        }
    }

    public void b() {
        this.b = new UploadImpl((UploadApi) ApiClient.a().a(UploadApi.class));
    }

    public void a(AspectUpload aspectUpload) {
        this.b.a(aspectUpload);
    }

    public boolean b(AspectUpload aspectUpload) {
        return this.b.b(aspectUpload);
    }

    @Override // com.ecarx.uploadlog.interfacies.Upload
    public void a(String str, String str2, String str3) {
        File file = new File(str);
        if (file.exists()) {
            if (file.isFile()) {
                this.b.a(str, str2, str3);
                return;
            }
            if (file.isDirectory()) {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    for (File file2 : fileArrListFiles) {
                        this.b.a(file2.getPath(), str2, str3);
                    }
                    return;
                }
                return;
            }
            this.b.a(str2, "else");
            return;
        }
        this.b.a(str2, "fill");
    }

    @Override // com.ecarx.uploadlog.interfacies.Upload
    public void a(String str, String str2) {
        this.b.a(str, str2);
    }
}
