package com.ecarx.mqtt;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.ecarx.framework.AppPlugins;
import com.ecarx.framework.ChangeEnv;
import com.ecarx.framework.NotifyModel;
import com.ecarx.sdk.push.PushBroadcastReceiver;
import com.ecarx.uploadlog.UploadService;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes.dex */
public class PushReceiver extends PushBroadcastReceiver {
    public static final String a = PushReceiver.class.getName();
    Gson b = new Gson();
    Context c;

    public void onReceive(Context context, Intent intent) {
        this.c = context;
        super.onReceive(context, intent);
    }

    protected void onReceiveMessageData(String str) {
        Log.e(a, "onReceiveMessageData:" + str);
        if (!TextUtils.isEmpty(str)) {
            try {
                Response response = (Response) this.b.fromJson(str, Response.class);
                if (response != null && response.b != null && response.b.a != null) {
                    JsonObject jsonObject = response.b.a;
                    if (jsonObject.has("belong_env")) {
                        try {
                            EventBus.a().d((ChangeEnv) this.b.fromJson((JsonElement) jsonObject, ChangeEnv.class));
                        } catch (Exception e) {
                            AppPlugins.a(PushReceiver.class.getName(), e);
                        }
                    }
                }
            } catch (Exception e2) {
                AppPlugins.a(PushReceiver.class.getName(), e2);
            }
            if (str.contains("filename")) {
                try {
                    NotifyModel notifyModel = (NotifyModel) this.b.fromJson(str, NotifyModel.class);
                    Intent intent = new Intent(this.c, (Class<?>) UploadService.class);
                    intent.putExtra("NotifyModel", notifyModel);
                    if (Build.VERSION.SDK_INT >= 26) {
                        this.c.startForegroundService(intent);
                    } else {
                        this.c.startService(intent);
                    }
                } catch (Exception e3) {
                    AppPlugins.a(PushReceiver.class.getName(), e3);
                }
            }
        }
    }

    private static class Response {

        @SerializedName("header")
        Header a;

        @SerializedName("body")
        Body b;

        private Response() {
        }
    }

    private static class Header {

        @SerializedName("requestId")
        String a;

        @SerializedName("timestamp")
        String b;

        private Header() {
        }
    }

    private static class Body {

        @SerializedName("message")
        JsonObject a;

        private Body() {
        }
    }
}
