package com.geely.car.factory;

import android.util.Log;
import android.util.Pair;
import com.lge.factory.atcommand.AtCmdHandler;
import com.lge.factory.atcommand.AtCmdResult;
import com.lge.factory.atcommand.AtCmdServer;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class GeelyAtCmdServer extends AtCmdServer {
    public static final int ERROR = 0;
    public static final int OK = 1;
    private static final String TAG = "MPAT.GeelyAtCmdServer";
    public static final int WAITING = -1;
    private HashMap<String, AtCmdHandler> mAtCmdHandlerMap = new HashMap<>();

    private String clean(String input) {
        boolean bFoundDelimiter = false;
        StringBuilder out = new StringBuilder(input.length());
        int i = 0;
        while (true) {
            if (i >= input.length()) {
                break;
            }
            char c = input.charAt(i);
            if (c == '\"') {
                int j = input.indexOf(34, i + 1);
                if (j == -1) {
                    out.append(input.substring(i, input.length()));
                    out.append('\"');
                    break;
                }
                out.append(input.substring(i, j + 1));
                i = j;
            } else if (c == ':') {
                bFoundDelimiter = true;
                out.append(c);
            } else {
                out.append(bFoundDelimiter ? c : Character.toUpperCase(c));
            }
            i++;
        }
        return out.toString();
    }

    private Pair<String, String> parse(String input, int from) {
        String[] mesg = {"", ""};
        int offset = from;
        int offset2 = 0;
        int index = from;
        while (true) {
            if (index >= input.length()) {
                break;
            }
            char c = input.charAt(index);
            if (c == ':' || c == '\r') {
                if (offset2 < 2) {
                    mesg[offset2] = input.substring(offset, index);
                    index++;
                    offset = index;
                    offset2++;
                    mesg[offset2] = input.substring(offset, input.length());
                } else {
                    mesg[0] = "";
                    mesg[1] = "";
                    break;
                }
            }
            index++;
        }
        if (mesg[0] == "") {
            mesg[0] = input.substring(from, input.length());
        }
        Log.i(TAG, "mesg[0]=" + mesg[0] + ",mesg[1]=" + mesg[1] + ",input=" + input);
        return new Pair<>(mesg[0], mesg[1]);
    }

    private AtCmdHandler getAtCmdHandler(String cmd) {
        GeelyAtCmdHandlerList element;
        AtCmdHandler handler = this.mAtCmdHandlerMap.get(cmd);
        if (handler == null && (element = GeelyAtCmdHandlerList.getAtCmdHandlerList(cmd)) != null) {
            try {
                handler = (AtCmdHandler) element.mClass.newInstance();
                this.mAtCmdHandlerMap.put(cmd, handler);
                return handler;
            } catch (IllegalAccessException e) {
                return handler;
            } catch (InstantiationException e2) {
                return handler;
            }
        }
        return handler;
    }

    @Override // com.lge.factory.atcommand.AtCmdServer
    public AtCmdResult process(String raw_input) {
        String input = clean(raw_input);
        if (input.equals("")) {
            return new AtCmdResult(0);
        }
        if (!input.regionMatches(0, "AT+", 0, 3)) {
            return new AtCmdResult(0);
        }
        Pair<String, String> res = parse(input, 3);
        String cmd = (String) res.first;
        String arg = (String) res.second;
        if (cmd == "") {
            Log.e(TAG, "no command");
            return new AtCmdResult(0);
        }
        AtCmdHandler handler = null;
        if (!cmd.regionMatches(0, "CK_", 0, 3)) {
            handler = getAtCmdHandler(cmd);
        }
        if (handler != null) {
            return handler.handleCommand(cmd, arg);
        }
        return new AtCmdResult(0);
    }
}
