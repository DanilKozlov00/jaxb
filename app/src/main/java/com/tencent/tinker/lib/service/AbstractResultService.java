package com.tencent.tinker.lib.service;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.support.annotation.NonNull;
import com.tencent.tinker.lib.util.TinkerJobIntentService;
import com.tencent.tinker.lib.util.TinkerLog;
import com.tencent.tinker.loader.TinkerRuntimeException;
import com.tencent.tinker.loader.shareutil.ShareIntentUtil;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractResultService extends TinkerJobIntentService {
    private static final String RESULT_EXTRA = "result_extra";
    private static final String TAG = "Tinker.AbstractResultService";

    public abstract void onPatchResult(PatchResult patchResult);

    public static void runResultService(Context context, PatchResult patchResult, String str) {
        if (str == null) {
            throw new TinkerRuntimeException("resultServiceClass is null.");
        }
        try {
            if (!TinkerJobIntentService.class.isAssignableFrom(Class.forName(str))) {
                throw new TinkerRuntimeException("on tinker version 1.9.13 result service class must inherit from TinkerJobIntentService.");
            }
            try {
                Intent intent = new Intent();
                intent.setClassName(context, str);
                intent.putExtra(RESULT_EXTRA, patchResult);
                int iHashCode = (-1549490778) ^ ("tinker_" + context.getPackageName()).hashCode();
                TinkerLog.i(TAG, "jobId of result service is: %s", Integer.valueOf(iHashCode));
                enqueueWork(context, new ComponentName(context, str), iHashCode, intent);
            } catch (Throwable th) {
                TinkerLog.e(TAG, "run result service fail, exception:" + th, new Object[0]);
            }
        } catch (ClassNotFoundException e) {
            throw new TinkerRuntimeException("cannot find result service class: " + str, e);
        }
    }

    @Override // com.tencent.tinker.lib.util.TinkerJobIntentService
    public boolean onStopCurrentWork() {
        return false;
    }

    @Override // com.tencent.tinker.lib.util.TinkerJobIntentService
    protected void onHandleWork(@NonNull Intent intent) {
        onHandleIntent(intent);
    }

    protected void onHandleIntent(Intent intent) {
        if (intent == null) {
            TinkerLog.e(TAG, "AbstractResultService received a null intent, ignoring.", new Object[0]);
        } else {
            onPatchResult((PatchResult) ShareIntentUtil.getSerializableExtra(intent, RESULT_EXTRA));
        }
    }
}
