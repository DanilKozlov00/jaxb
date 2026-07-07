package ecarx.airconditioner;

import android.os.Process;
import ecarx.airconditioner.IAirConditionerObserver;

/* JADX INFO: loaded from: classes.dex */
public abstract class AirConditionerObserver extends IAirConditionerObserver.Stub {
    @Override // ecarx.airconditioner.IAirConditionerObserver
    public String a() {
        return "UID: " + Process.myUid() + ". PID: " + Process.myPid();
    }
}
