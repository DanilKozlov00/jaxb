package com.lge.extendedradio;

/* JADX INFO: loaded from: classes.dex */
public class ExtendedDrmProgram {

    public static class VendorInfo {
        String mName;
        long mShortId;
        long mSid;

        public VendorInfo(String name, long sid, long shortId) {
            this.mName = name;
            this.mSid = sid;
            this.mShortId = shortId;
        }

        public String getServiceName() {
            return this.mName;
        }

        public long getServiceId() {
            return this.mSid;
        }

        public long getServiceShortId() {
            return this.mShortId;
        }
    }
}
