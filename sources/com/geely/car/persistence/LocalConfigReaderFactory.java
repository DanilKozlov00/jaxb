package com.geely.car.persistence;

/* JADX INFO: loaded from: classes.dex */
class LocalConfigReaderFactory {
    private static LocalConfigReaderFactory sInstance;
    private LocalConfigReader mReader;

    private LocalConfigReaderFactory() {
    }

    public static LocalConfigReaderFactory getInstance() {
        if (sInstance != null) {
            return sInstance;
        }
        sInstance = new LocalConfigReaderFactory();
        return sInstance;
    }

    public void set(LocalConfigReader reader) {
        this.mReader = reader;
    }

    public LocalConfigReader get() {
        return this.mReader;
    }
}
