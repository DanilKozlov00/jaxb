package com.tencent.bugly.proguard;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public final class be extends m implements Cloneable {
    static byte[] d;
    public byte a;
    public String b;
    public byte[] c;

    public be() {
        this.a = (byte) 0;
        this.b = "";
        this.c = null;
    }

    public be(byte b, String str, byte[] bArr) {
        this.a = (byte) 0;
        this.b = "";
        this.c = null;
        this.a = b;
        this.b = str;
        this.c = bArr;
    }

    @Override // com.tencent.bugly.proguard.m
    public void a(l lVar) {
        lVar.b(this.a, 0);
        lVar.a(this.b, 1);
        if (this.c != null) {
            lVar.a(this.c, 2);
        }
    }

    @Override // com.tencent.bugly.proguard.m
    public void a(k kVar) {
        this.a = kVar.a(this.a, 0, true);
        this.b = kVar.a(1, true);
        if (d == null) {
            d = new byte[1];
            d[0] = 0;
        }
        this.c = kVar.a(d, 2, false);
    }

    @Override // com.tencent.bugly.proguard.m
    public void a(StringBuilder sb, int i) {
    }
}
