package com.lge.factory.atcommand;

/* JADX INFO: loaded from: classes.dex */
public abstract class AtCmdHandler {
    public AtCmdResult handleCommand(String cmd, String arg) {
        return new AtCmdResult(cmd, -2);
    }
}
