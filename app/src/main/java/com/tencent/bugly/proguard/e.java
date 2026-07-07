package com.tencent.bugly.proguard;

import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class e extends d {
    static HashMap<String, byte[]> h = null;
    static HashMap<String, HashMap<String, byte[]>> i = null;
    protected g g = new g();
    private int j = 0;

    public e() {
        this.g.a = (short) 2;
    }

    @Override // com.tencent.bugly.proguard.d, com.tencent.bugly.proguard.c
    public <T> void a(String str, T t) {
        if (str.startsWith(".")) {
            throw new IllegalArgumentException("put name can not startwith . , now is " + str);
        }
        super.a(str, t);
    }

    @Override // com.tencent.bugly.proguard.d
    public void b() {
        super.b();
        this.g.a = (short) 3;
    }

    @Override // com.tencent.bugly.proguard.d, com.tencent.bugly.proguard.c
    public byte[] a() {
        if (this.g.a == 2) {
            if (this.g.e.equals("")) {
                throw new IllegalArgumentException("servantName can not is null");
            }
            if (this.g.f.equals("")) {
                throw new IllegalArgumentException("funcName can not is null");
            }
        } else {
            if (this.g.e == null) {
                this.g.e = "";
            }
            if (this.g.f == null) {
                this.g.f = "";
            }
        }
        l lVar = new l(0);
        lVar.a(this.c);
        if (this.g.a == 2) {
            lVar.a((Map) this.a, 0);
        } else {
            lVar.a((Map) this.e, 0);
        }
        this.g.g = n.a(lVar.a());
        l lVar2 = new l(0);
        lVar2.a(this.c);
        a(lVar2);
        byte[] bArrA = n.a(lVar2.a());
        int length = bArrA.length;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length + 4);
        byteBufferAllocate.putInt(length + 4).put(bArrA).flip();
        return byteBufferAllocate.array();
    }

    @Override // com.tencent.bugly.proguard.d, com.tencent.bugly.proguard.c
    public void a(byte[] bArr) {
        if (bArr.length < 4) {
            throw new IllegalArgumentException("decode package must include size head");
        }
        try {
            k kVar = new k(bArr, 4);
            kVar.a(this.c);
            a(kVar);
            if (this.g.a == 3) {
                k kVar2 = new k(this.g.g);
                kVar2.a(this.c);
                if (h == null) {
                    h = new HashMap<>();
                    h.put("", new byte[0]);
                }
                this.e = kVar2.a((Map) h, 0, false);
                return;
            }
            k kVar3 = new k(this.g.g);
            kVar3.a(this.c);
            if (i == null) {
                i = new HashMap<>();
                HashMap<String, byte[]> map = new HashMap<>();
                map.put("", new byte[0]);
                i.put("", map);
            }
            this.a = kVar3.a((Map) i, 0, false);
            this.b = new HashMap<>();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void b(String str) {
        this.g.e = str;
    }

    public void c(String str) {
        this.g.f = str;
    }

    public void a(int i2) {
        this.g.d = i2;
    }

    public void a(l lVar) {
        this.g.a(lVar);
    }

    public void a(k kVar) {
        this.g.a(kVar);
    }
}
