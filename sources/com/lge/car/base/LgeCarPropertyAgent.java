package com.lge.car.base;

import java.util.List;
import lge.car.property.ILgeCarPropertyEventListener;
import lge.car.property.LgeCarPropertyConfig;
import lge.car.property.LgeCarPropertyValue;

/* JADX INFO: loaded from: classes.dex */
public interface LgeCarPropertyAgent {
    LgeCarPropertyValue getProperty(int i, int i2);

    List<LgeCarPropertyConfig> getPropertyList();

    void registerListener(int i, float f, ILgeCarPropertyEventListener iLgeCarPropertyEventListener);

    void setProperty(LgeCarPropertyValue lgeCarPropertyValue);

    void unregisterListener(int i, ILgeCarPropertyEventListener iLgeCarPropertyEventListener);
}
