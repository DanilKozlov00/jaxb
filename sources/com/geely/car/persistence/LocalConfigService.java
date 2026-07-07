package com.geely.car.persistence;

import android.content.Context;
import android.util.Log;
import com.lge.car.Manifest;
import com.lge.car.base.LgeCarPropertyAgent;
import com.lge.car.base.LgeCarServiceBase;
import com.lge.car.base.LgeCarServiceHelper;
import geely.car.persistence.CarLocalConfig;
import geely.car.persistence.ILocalConfig;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.List;
import lge.car.property.LgeCarPropertyConfig;

/* JADX INFO: loaded from: classes.dex */
public class LocalConfigService extends ILocalConfig.Stub implements LgeCarServiceBase {
    private static final String TAG = "PSRV.LocalConfigService";
    private static HashMap<String, Integer> mConfigValue = new HashMap<>();
    private final Context mContext;
    private LgeCarPropertyAgent mPropertyAgent;
    private List<LgeCarPropertyConfig> mPropertyList;

    public LocalConfigService(Context context) {
        Log.d(TAG, "Called constructor");
        this.mContext = context;
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void init() {
        Log.d(TAG, "Called init");
        Log.d(TAG, this.mContext.getString(R.string.geely_car_persistence_test));
        Log.d(TAG, "Called LocalConfigService.init()");
        LocalConfigReader.init(this.mContext);
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void release() {
        Log.d(TAG, "Called release");
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void setHelper(LgeCarServiceHelper helper) {
        Log.d(TAG, "Called setHelper");
        this.mPropertyAgent = helper.getLgeCarPropertyAgent();
        this.mPropertyList = this.mPropertyAgent.getPropertyList();
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getServiceName() {
        return "persistence";
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public String getServicePermission() {
        return Manifest.permission.PERSISTENCE;
    }

    @Override // com.lge.car.base.LgeCarServiceBase
    public void dump(PrintWriter writer) {
    }

    public List<CarLocalConfig> getCarLocalConfigs(List<String> cfs) {
        return LocalConfigReader.getCarLocalConfigs(cfs);
    }
}
