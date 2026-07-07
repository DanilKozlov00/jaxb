package com.lge.car.base;

import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.ShellCallback;
import com.android.internal.util.FastPrintWriter;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public interface LgeCarServiceBase {
    void dump(PrintWriter printWriter);

    String getServiceName();

    String getServicePermission();

    void init();

    void release();

    void setHelper(LgeCarServiceHelper lgeCarServiceHelper);

    default void onBootCompleted() {
    }

    default String getManagerName() {
        return null;
    }

    default void lgeShellCommand(FileDescriptor in, FileDescriptor out, FileDescriptor err, String[] args, ShellCallback callback, ResultReceiver resultReceiver) throws RemoteException {
        FileOutputStream fout = new FileOutputStream(err != null ? err : out);
        FastPrintWriter fastPrintWriter = new FastPrintWriter(fout);
        fastPrintWriter.println("No shell command implementation.");
        fastPrintWriter.flush();
        resultReceiver.send(0, null);
    }
}
