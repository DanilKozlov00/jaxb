package com.lge.factory.atcommand;

import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes.dex */
public class AtCmdResult {
    public static final int ERROR = -2;
    public static final int OK = -1;
    public static final int WAITING = -3;
    private String mAtCmd;
    private String mResultCode;

    public AtCmdResult(String cmd) {
        this.mAtCmd = cmd;
    }

    public AtCmdResult(int resultCode) {
        this.mResultCode = Integer.toString(resultCode);
    }

    public AtCmdResult(String cmd, int resultCode) {
        this.mResultCode = Integer.toString(resultCode);
        this.mAtCmd = cmd;
    }

    public AtCmdResult(String cmd, String resultCode) {
        this.mResultCode = resultCode;
        this.mAtCmd = cmd;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("AT+");
        if (this.mAtCmd != null && this.mAtCmd.length() > 4) {
            sb.append(this.mAtCmd.substring(0, this.mAtCmd.length() - 4));
            sb.append("_RES");
        } else {
            sb.append("ERROR");
        }
        if (this.mResultCode != null) {
            sb.append(":");
            sb.append(this.mResultCode);
        }
        sb.append("\r\n");
        return sb.toString();
    }

    public byte[] toBytes() {
        try {
            return toString().getBytes("US-ASCII");
        } catch (UnsupportedEncodingException e) {
            byte[] byteArray = {0};
            e.printStackTrace();
            return byteArray;
        }
    }
}
