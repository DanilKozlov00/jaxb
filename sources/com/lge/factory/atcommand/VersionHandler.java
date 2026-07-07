package com.lge.factory.atcommand;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class VersionHandler extends AtCmdHandler {
    private static final String TAG = "VersionHandler";

    @Override // com.lge.factory.atcommand.AtCmdHandler
    public AtCmdResult handleCommand(String cmd, String arg) {
        Log.e(TAG, "cmd id = " + cmd + " arg:" + arg);
        return new AtCmdResult(cmd, -1);
    }
}
