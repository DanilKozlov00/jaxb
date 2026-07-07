package com.tencent.bugly.proguard;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class d extends c {
    protected HashMap<String, byte[]> e = null;
    private HashMap<String, Object> g = new HashMap<>();
    k f = new k();

    @Override // com.tencent.bugly.proguard.c
    public /* bridge */ /* synthetic */ void a(String str) {
        super.a(str);
    }

    public void b() {
        this.e = new HashMap<>();
    }

    @Override // com.tencent.bugly.proguard.c
    public <T> void a(String str, T t) {
        if (this.e != null) {
            if (str == null) {
                throw new IllegalArgumentException("put key can not is null");
            }
            if (t == null) {
                throw new IllegalArgumentException("put value can not is null");
            }
            if (t instanceof Set) {
                throw new IllegalArgumentException("can not support Set");
            }
            l lVar = new l();
            lVar.a(this.c);
            lVar.a(t, 0);
            this.e.put(str, n.a(lVar.a()));
            return;
        }
        super.a(str, t);
    }

    public <T> T b(String str, T t) throws b {
        byte[] value;
        if (this.e != null) {
            if (!this.e.containsKey(str)) {
                return null;
            }
            if (this.g.containsKey(str)) {
                return (T) this.g.get(str);
            }
            try {
                T t2 = (T) a(this.e.get(str), t);
                if (t2 != null) {
                    c(str, t2);
                    return t2;
                }
                return t2;
            } catch (Exception e) {
                throw new b(e);
            }
        }
        if (!this.a.containsKey(str)) {
            return null;
        }
        if (this.g.containsKey(str)) {
            return (T) this.g.get(str);
        }
        byte[] bArr = new byte[0];
        Iterator<Map.Entry<String, byte[]>> it = this.a.get(str).entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry<String, byte[]> next = it.next();
            next.getKey();
            value = next.getValue();
        } else {
            value = bArr;
        }
        try {
            this.f.a(value);
            this.f.a(this.c);
            T t3 = (T) this.f.a((Object) t, 0, true);
            c(str, t3);
            return t3;
        } catch (Exception e2) {
            throw new b(e2);
        }
    }

    private Object a(byte[] bArr, Object obj) {
        this.f.a(bArr);
        this.f.a(this.c);
        return this.f.a(obj, 0, true);
    }

    private void c(String str, Object obj) {
        this.g.put(str, obj);
    }

    @Override // com.tencent.bugly.proguard.c
    public byte[] a() {
        if (this.e == null) {
            return super.a();
        }
        l lVar = new l(0);
        lVar.a(this.c);
        lVar.a((Map) this.e, 0);
        return n.a(lVar.a());
    }

    @Override // com.tencent.bugly.proguard.c
    public void a(byte[] bArr) {
        try {
            super.a(bArr);
        } catch (Exception e) {
            this.f.a(bArr);
            this.f.a(this.c);
            HashMap map = new HashMap(1);
            map.put("", new byte[0]);
            this.e = this.f.a((Map) map, 0, false);
        }
    }
}
