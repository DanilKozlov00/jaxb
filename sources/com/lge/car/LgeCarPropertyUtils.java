package com.lge.car;

import android.car.hardware.CarPropertyConfig;
import android.car.hardware.CarPropertyValue;
import java.util.ArrayList;
import lge.car.property.LgeCarPropertyConfig;
import lge.car.property.LgeCarPropertyValue;

/* JADX INFO: loaded from: classes.dex */
final class LgeCarPropertyUtils {
    private LgeCarPropertyUtils() {
    }

    static LgeCarPropertyConfig<?> toLgeCarPropertyConfig(CarPropertyConfig p) {
        return LgeCarPropertyConfig.newBuilder(p.getPropertyType(), p.getPropertyId(), p.getAreaType()).addAreas(p.getAreaIds()).setAccess(p.getAccess()).setChangeMode(p.getChangeMode()).setConfigArray(new ArrayList(p.getConfigArray())).setConfigString(p.getConfigString()).setMaxSampleRate(p.getMaxSampleRate()).setMinSampleRate(p.getMinSampleRate()).build();
    }

    static LgeCarPropertyValue<?> toLgeCarPropertyValue(CarPropertyValue p) {
        return new LgeCarPropertyValue<>(p.getPropertyId(), p.getAreaId(), p.getStatus(), p.getTimestamp(), p.getValue());
    }
}
