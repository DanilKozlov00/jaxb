package com.ecarx.uploadlog.interfacies.impl;

import android.util.Log;
import com.ecarx.config_plugin.utils.config.Http;
import com.ecarx.file_cut.FileCuter;
import com.ecarx.file_cut.FileUtil;
import com.ecarx.framework.AppPlugins;
import com.ecarx.uploadlog.api.CheckCodeMsg;
import com.ecarx.uploadlog.api.CodeMsg;
import com.ecarx.uploadlog.api.UploadApi;
import com.ecarx.uploadlog.api.UploadApiHelper;
import com.ecarx.uploadlog.interfacies.Upload;
import io.reactivex.functions.Consumer;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ArrayBlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public class UploadImpl implements Upload {
    private static final String b = "UploadImpl";
    private UploadApi d;
    private Queue<EntryFailedFile> e = new ArrayBlockingQueue(80);
    private List<AspectUpload> c = new ArrayList();

    public UploadImpl(UploadApi uploadApi) {
        this.d = uploadApi;
    }

    public void a(AspectUpload aspectUpload) {
        this.c.add(aspectUpload);
    }

    public boolean b(AspectUpload aspectUpload) {
        return this.c.contains(aspectUpload);
    }

    @Override // com.ecarx.uploadlog.interfacies.Upload
    public void a(String str, String str2) {
        if (this.c != null) {
            Iterator<AspectUpload> it = this.c.iterator();
            while (it.hasNext()) {
                it.next().d(str, str2);
            }
        }
    }

    private static class EntryFailedFile {
        File a;
        int b;

        EntryFailedFile(File file, int i) {
            this.a = file;
            this.b = i;
        }
    }

    @Override // com.ecarx.uploadlog.interfacies.Upload
    public void a(String str, final String str2, String str3) {
        final File file = new File(str);
        if (!file.exists() || file.isDirectory()) {
            Log.e(b, "file not exist");
            return;
        }
        final String strMd5 = UploadApiHelper.md5(file);
        final HashSet hashSet = new HashSet();
        Log.e(b, "checkPartUpload");
        UploadApiHelper.checkPartUpload(this.d, strMd5, str3).blockingSubscribe(new Consumer<CheckCodeMsg>() { // from class: com.ecarx.uploadlog.interfacies.impl.UploadImpl.1
            @Override // io.reactivex.functions.Consumer
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(CheckCodeMsg checkCodeMsg) throws Exception {
                if (FileUtil.g.equals(checkCodeMsg.getCode())) {
                    Log.e(UploadImpl.b, "checkPartUpload result suc");
                    for (Map.Entry<String, String> entry : checkCodeMsg.getData().entrySet()) {
                        hashSet.add(entry.getKey());
                        try {
                            FileUtil.a(new File(FileCuter.a(file, strMd5, entry.getKey()) + FileUtil.a));
                        } catch (Exception e) {
                            AppPlugins.a(UploadImpl.class.getName(), e);
                        }
                    }
                    Iterator it = UploadImpl.this.c.iterator();
                    while (it.hasNext()) {
                        ((AspectUpload) it.next()).a(str2, UploadImpl.this.a((Set<String>) hashSet));
                    }
                    return;
                }
                Log.e(UploadImpl.b, checkCodeMsg.getMessage());
            }
        }, new Consumer<Throwable>() { // from class: com.ecarx.uploadlog.interfacies.impl.UploadImpl.2
            @Override // io.reactivex.functions.Consumer
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(Throwable th) throws Exception {
                Log.e(UploadImpl.b, "checkPartUpload result error");
                AppPlugins.a(UploadImpl.class.getName(), th);
            }
        });
        try {
            File[] fileArrA = FileCuter.a(file, strMd5);
            Iterator<AspectUpload> it = this.c.iterator();
            while (it.hasNext()) {
                it.next().a(str2);
            }
            if (fileArrA == null || fileArrA.length == 0) {
                UploadApiHelper.upload(this.d, file, strMd5, String.valueOf(file.length()), str3, 1, 1).blockingSubscribe(new Consumer<CodeMsg>() { // from class: com.ecarx.uploadlog.interfacies.impl.UploadImpl.3
                    @Override // io.reactivex.functions.Consumer
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void accept(CodeMsg codeMsg) throws Exception {
                        if (codeMsg.getCode().equals(FileUtil.g)) {
                            Iterator it2 = UploadImpl.this.c.iterator();
                            while (it2.hasNext()) {
                                ((AspectUpload) it2.next()).c(str2, codeMsg.getData());
                            }
                        }
                    }
                }, new Consumer<Throwable>() { // from class: com.ecarx.uploadlog.interfacies.impl.UploadImpl.4
                    @Override // io.reactivex.functions.Consumer
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void accept(Throwable th) throws Exception {
                        Iterator it2 = UploadImpl.this.c.iterator();
                        while (it2.hasNext()) {
                            ((AspectUpload) it2.next()).d(str2, "upload");
                        }
                    }
                });
                return;
            }
            for (int i = 0; i < fileArrA.length; i++) {
                File file2 = fileArrA[i];
                if (new File(file2.getPath() + FileUtil.a).exists()) {
                    hashSet.add(String.valueOf(i + 1));
                } else {
                    a(file2, str3, strMd5, String.valueOf(file.length()), fileArrA.length, i + 1, str2, a(hashSet), new Consumer<String>() { // from class: com.ecarx.uploadlog.interfacies.impl.UploadImpl.5
                        @Override // io.reactivex.functions.Consumer
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public void accept(String str4) throws Exception {
                            hashSet.add(str4);
                        }
                    });
                }
            }
            while (!this.e.isEmpty()) {
                EntryFailedFile entryFailedFilePoll = this.e.poll();
                a(entryFailedFilePoll.a, str3, strMd5, String.valueOf(file.length()), fileArrA.length, entryFailedFilePoll.b, str2, a(hashSet), new Consumer<String>() { // from class: com.ecarx.uploadlog.interfacies.impl.UploadImpl.6
                    @Override // io.reactivex.functions.Consumer
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void accept(String str4) throws Exception {
                        hashSet.add(str4);
                    }
                });
            }
            a(fileArrA, str2);
            a(strMd5);
        } catch (FileNotFoundException e) {
            AppPlugins.a(UploadImpl.class.getName(), e);
        }
    }

    private void a(File[] fileArr, String str) {
        for (File file : fileArr) {
            try {
                if (!new File(file.getPath() + FileUtil.a).exists()) {
                    Iterator<AspectUpload> it = this.c.iterator();
                    while (it.hasNext()) {
                        it.next().d(str, "checkUploadSucOrFail");
                    }
                    return;
                }
                continue;
            } catch (Exception e) {
                AppPlugins.a(UploadImpl.class.getName(), e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(Set<String> set) {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            sb.append(it.next()).append(",");
        }
        if (sb.length() > 1) {
            sb.deleteCharAt(sb.length() - 1);
        }
        Log.w(b, sb.toString());
        return sb.toString();
    }

    private void a(final File file, String str, String str2, String str3, int i, final int i2, final String str4, final String str5, final Consumer<String> consumer) {
        Iterator<AspectUpload> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().a(str4, str5);
        }
        UploadApiHelper.upload(this.d, file, str2, str3, str, i, i2).blockingSubscribe(new Consumer<CodeMsg>() { // from class: com.ecarx.uploadlog.interfacies.impl.UploadImpl.7
            @Override // io.reactivex.functions.Consumer
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(CodeMsg codeMsg) throws Exception {
                if (!codeMsg.getCode().equals(FileUtil.g)) {
                    Iterator it2 = UploadImpl.this.c.iterator();
                    while (it2.hasNext()) {
                        ((AspectUpload) it2.next()).a();
                    }
                    return;
                }
                consumer.accept(String.valueOf(i2));
                try {
                    new File(file.getPath() + FileUtil.a).createNewFile();
                } catch (Exception e) {
                    AppPlugins.a(UploadImpl.class.getName(), e);
                }
                Iterator it3 = UploadImpl.this.c.iterator();
                while (it3.hasNext()) {
                    ((AspectUpload) it3.next()).b(str4, str5);
                }
                if (codeMsg.getData().startsWith(Http.Protocol.a)) {
                    Iterator it4 = UploadImpl.this.c.iterator();
                    while (it4.hasNext()) {
                        ((AspectUpload) it4.next()).c(str4, codeMsg.getData());
                    }
                }
            }
        }, new Consumer<Throwable>() { // from class: com.ecarx.uploadlog.interfacies.impl.UploadImpl.8
            @Override // io.reactivex.functions.Consumer
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(Throwable th) throws Exception {
                UploadImpl.this.e.offer(new EntryFailedFile(file, i2));
            }
        });
    }

    private void a(String str) {
        try {
            File file = new File(FileCuter.a(str));
            if (file.exists() && file.isDirectory() && file.listFiles() != null) {
                for (File file2 : file.listFiles()) {
                    if (file2.isFile()) {
                        file2.delete();
                    }
                }
            }
            file.delete();
            Log.e(b, "clear ===> " + file.getPath());
        } catch (Exception e) {
            AppPlugins.a(UploadImpl.class.getName(), e);
        }
    }
}
