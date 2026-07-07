package com.tencent.bugly.proguard;

import java.io.UnsupportedEncodingException;
import java.lang.reflect.Array;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public final class k {
    protected String a = "GBK";
    private ByteBuffer b;

    /* JADX INFO: compiled from: BUGLY */
    public static class a {
        public byte a;
        public int b;
    }

    public k() {
    }

    public k(byte[] bArr) {
        this.b = ByteBuffer.wrap(bArr);
    }

    public k(byte[] bArr, int i) {
        this.b = ByteBuffer.wrap(bArr);
        this.b.position(i);
    }

    public void a(byte[] bArr) {
        if (this.b != null) {
            this.b.clear();
        }
        this.b = ByteBuffer.wrap(bArr);
    }

    public static int a(a aVar, ByteBuffer byteBuffer) {
        byte b = byteBuffer.get();
        aVar.a = (byte) (b & 15);
        aVar.b = (b & 240) >> 4;
        if (aVar.b != 15) {
            return 1;
        }
        aVar.b = byteBuffer.get();
        return 2;
    }

    public void a(a aVar) {
        a(aVar, this.b);
    }

    private int b(a aVar) {
        return a(aVar, this.b.duplicate());
    }

    private void b(int i) {
        this.b.position(this.b.position() + i);
    }

    public boolean a(int i) {
        try {
            a aVar = new a();
            while (true) {
                int iB = b(aVar);
                if (i <= aVar.b || aVar.a == 11) {
                    break;
                }
                b(iB);
                a(aVar.a);
            }
            return i == aVar.b;
        } catch (h e) {
            return false;
        } catch (BufferUnderflowException e2) {
            return false;
        }
    }

    public void a() {
        a aVar = new a();
        do {
            a(aVar);
            a(aVar.a);
        } while (aVar.a != 11);
    }

    private void b() {
        a aVar = new a();
        a(aVar);
        a(aVar.a);
    }

    private void a(byte b) {
        int i = 0;
        switch (b) {
            case 0:
                b(1);
                return;
            case 1:
                b(2);
                return;
            case 2:
                b(4);
                return;
            case 3:
                b(8);
                return;
            case 4:
                b(4);
                return;
            case 5:
                b(8);
                return;
            case 6:
                int i2 = this.b.get();
                if (i2 < 0) {
                    i2 += 256;
                }
                b(i2);
                return;
            case 7:
                b(this.b.getInt());
                return;
            case 8:
                int iA = a(0, 0, true);
                while (i < iA * 2) {
                    b();
                    i++;
                }
                return;
            case 9:
                int iA2 = a(0, 0, true);
                while (i < iA2) {
                    b();
                    i++;
                }
                return;
            case 10:
                a();
                return;
            case 11:
            case 12:
                return;
            case 13:
                a aVar = new a();
                a(aVar);
                if (aVar.a != 0) {
                    throw new h("skipField with invalid type, type value: " + ((int) b) + ", " + ((int) aVar.a));
                }
                b(a(0, 0, true));
                return;
            default:
                throw new h("invalid type.");
        }
    }

    public boolean a(boolean z, int i, boolean z2) {
        return a((byte) 0, i, z2) != 0;
    }

    public byte a(byte b, int i, boolean z) {
        if (a(i)) {
            a aVar = new a();
            a(aVar);
            switch (aVar.a) {
                case 0:
                    return this.b.get();
                case 12:
                    return (byte) 0;
                default:
                    throw new h("type mismatch.");
            }
        }
        if (z) {
            throw new h("require field not exist.");
        }
        return b;
    }

    public short a(short s, int i, boolean z) {
        if (a(i)) {
            a aVar = new a();
            a(aVar);
            switch (aVar.a) {
                case 0:
                    return this.b.get();
                case 1:
                    return this.b.getShort();
                case 12:
                    return (short) 0;
                default:
                    throw new h("type mismatch.");
            }
        }
        if (z) {
            throw new h("require field not exist.");
        }
        return s;
    }

    public int a(int i, int i2, boolean z) {
        if (a(i2)) {
            a aVar = new a();
            a(aVar);
            switch (aVar.a) {
                case 0:
                    return this.b.get();
                case 1:
                    return this.b.getShort();
                case 2:
                    return this.b.getInt();
                case 12:
                    return 0;
                default:
                    throw new h("type mismatch.");
            }
        }
        if (z) {
            throw new h("require field not exist.");
        }
        return i;
    }

    public long a(long j, int i, boolean z) {
        if (a(i)) {
            a aVar = new a();
            a(aVar);
            switch (aVar.a) {
                case 0:
                    return this.b.get();
                case 1:
                    return this.b.getShort();
                case 2:
                    return this.b.getInt();
                case 3:
                    return this.b.getLong();
                case 12:
                    return 0L;
                default:
                    throw new h("type mismatch.");
            }
        }
        if (z) {
            throw new h("require field not exist.");
        }
        return j;
    }

    public float a(float f, int i, boolean z) {
        if (a(i)) {
            a aVar = new a();
            a(aVar);
            switch (aVar.a) {
                case 4:
                    return this.b.getFloat();
                case 12:
                    return 0.0f;
                default:
                    throw new h("type mismatch.");
            }
        }
        if (z) {
            throw new h("require field not exist.");
        }
        return f;
    }

    public double a(double d, int i, boolean z) {
        if (a(i)) {
            a aVar = new a();
            a(aVar);
            switch (aVar.a) {
                case 4:
                    return this.b.getFloat();
                case 5:
                    return this.b.getDouble();
                case 12:
                    return 0.0d;
                default:
                    throw new h("type mismatch.");
            }
        }
        if (z) {
            throw new h("require field not exist.");
        }
        return d;
    }

    public String a(int i, boolean z) {
        if (a(i)) {
            a aVar = new a();
            a(aVar);
            switch (aVar.a) {
                case 6:
                    int i2 = this.b.get();
                    if (i2 < 0) {
                        i2 += 256;
                    }
                    byte[] bArr = new byte[i2];
                    this.b.get(bArr);
                    try {
                        return new String(bArr, this.a);
                    } catch (UnsupportedEncodingException e) {
                        return new String(bArr);
                    }
                case 7:
                    int i3 = this.b.getInt();
                    if (i3 > 104857600 || i3 < 0) {
                        throw new h("String too long: " + i3);
                    }
                    byte[] bArr2 = new byte[i3];
                    this.b.get(bArr2);
                    try {
                        return new String(bArr2, this.a);
                    } catch (UnsupportedEncodingException e2) {
                        return new String(bArr2);
                    }
                default:
                    throw new h("type mismatch.");
            }
        }
        if (!z) {
            return null;
        }
        throw new h("require field not exist.");
    }

    public <K, V> HashMap<K, V> a(Map<K, V> map, int i, boolean z) {
        return (HashMap) a(new HashMap(), map, i, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <K, V> Map<K, V> a(Map<K, V> map, Map<K, V> map2, int i, boolean z) {
        if (map2 == null || map2.isEmpty()) {
            return new HashMap();
        }
        Map.Entry<K, V> next = map2.entrySet().iterator().next();
        K key = next.getKey();
        V value = next.getValue();
        if (a(i)) {
            a aVar = new a();
            a(aVar);
            switch (aVar.a) {
                case 8:
                    int iA = a(0, 0, true);
                    if (iA < 0) {
                        throw new h("size invalid: " + iA);
                    }
                    for (int i2 = 0; i2 < iA; i2++) {
                        map.put(a(key, 0, true), a(value, 1, true));
                    }
                    return map;
                default:
                    throw new h("type mismatch.");
            }
        }
        if (z) {
            throw new h("require field not exist.");
        }
        return map;
    }

    public boolean[] a(boolean[] zArr, int i, boolean z) {
        boolean[] zArr2 = null;
        if (a(i)) {
            a aVar = new a();
            a(aVar);
            switch (aVar.a) {
                case 9:
                    int iA = a(0, 0, true);
                    if (iA < 0) {
                        throw new h("size invalid: " + iA);
                    }
                    zArr2 = new boolean[iA];
                    for (int i2 = 0; i2 < iA; i2++) {
                        zArr2[i2] = a(zArr2[0], 0, true);
                    }
                    break;
                    break;
                default:
                    throw new h("type mismatch.");
            }
        } else if (z) {
            throw new h("require field not exist.");
        }
        return zArr2;
    }

    public byte[] a(byte[] bArr, int i, boolean z) {
        if (a(i)) {
            a aVar = new a();
            a(aVar);
            switch (aVar.a) {
                case 9:
                    int iA = a(0, 0, true);
                    if (iA < 0) {
                        throw new h("size invalid: " + iA);
                    }
                    byte[] bArr2 = new byte[iA];
                    for (int i2 = 0; i2 < iA; i2++) {
                        bArr2[i2] = a(bArr2[0], 0, true);
                    }
                    return bArr2;
                case 13:
                    a aVar2 = new a();
                    a(aVar2);
                    if (aVar2.a != 0) {
                        throw new h("type mismatch, tag: " + i + ", type: " + ((int) aVar.a) + ", " + ((int) aVar2.a));
                    }
                    int iA2 = a(0, 0, true);
                    if (iA2 < 0) {
                        throw new h("invalid size, tag: " + i + ", type: " + ((int) aVar.a) + ", " + ((int) aVar2.a) + ", size: " + iA2);
                    }
                    byte[] bArr3 = new byte[iA2];
                    this.b.get(bArr3);
                    return bArr3;
                default:
                    throw new h("type mismatch.");
            }
        }
        if (!z) {
            return null;
        }
        throw new h("require field not exist.");
    }

    public short[] a(short[] sArr, int i, boolean z) {
        short[] sArr2 = null;
        if (a(i)) {
            a aVar = new a();
            a(aVar);
            switch (aVar.a) {
                case 9:
                    int iA = a(0, 0, true);
                    if (iA < 0) {
                        throw new h("size invalid: " + iA);
                    }
                    sArr2 = new short[iA];
                    for (int i2 = 0; i2 < iA; i2++) {
                        sArr2[i2] = a(sArr2[0], 0, true);
                    }
                    break;
                    break;
                default:
                    throw new h("type mismatch.");
            }
        } else if (z) {
            throw new h("require field not exist.");
        }
        return sArr2;
    }

    public int[] a(int[] iArr, int i, boolean z) {
        int[] iArr2 = null;
        if (a(i)) {
            a aVar = new a();
            a(aVar);
            switch (aVar.a) {
                case 9:
                    int iA = a(0, 0, true);
                    if (iA < 0) {
                        throw new h("size invalid: " + iA);
                    }
                    iArr2 = new int[iA];
                    for (int i2 = 0; i2 < iA; i2++) {
                        iArr2[i2] = a(iArr2[0], 0, true);
                    }
                    break;
                    break;
                default:
                    throw new h("type mismatch.");
            }
        } else if (z) {
            throw new h("require field not exist.");
        }
        return iArr2;
    }

    public long[] a(long[] jArr, int i, boolean z) {
        long[] jArr2 = null;
        if (a(i)) {
            a aVar = new a();
            a(aVar);
            switch (aVar.a) {
                case 9:
                    int iA = a(0, 0, true);
                    if (iA < 0) {
                        throw new h("size invalid: " + iA);
                    }
                    jArr2 = new long[iA];
                    for (int i2 = 0; i2 < iA; i2++) {
                        jArr2[i2] = a(jArr2[0], 0, true);
                    }
                    break;
                    break;
                default:
                    throw new h("type mismatch.");
            }
        } else if (z) {
            throw new h("require field not exist.");
        }
        return jArr2;
    }

    public float[] a(float[] fArr, int i, boolean z) {
        float[] fArr2 = null;
        if (a(i)) {
            a aVar = new a();
            a(aVar);
            switch (aVar.a) {
                case 9:
                    int iA = a(0, 0, true);
                    if (iA < 0) {
                        throw new h("size invalid: " + iA);
                    }
                    fArr2 = new float[iA];
                    for (int i2 = 0; i2 < iA; i2++) {
                        fArr2[i2] = a(fArr2[0], 0, true);
                    }
                    break;
                    break;
                default:
                    throw new h("type mismatch.");
            }
        } else if (z) {
            throw new h("require field not exist.");
        }
        return fArr2;
    }

    public double[] a(double[] dArr, int i, boolean z) {
        double[] dArr2 = null;
        if (a(i)) {
            a aVar = new a();
            a(aVar);
            switch (aVar.a) {
                case 9:
                    int iA = a(0, 0, true);
                    if (iA < 0) {
                        throw new h("size invalid: " + iA);
                    }
                    dArr2 = new double[iA];
                    for (int i2 = 0; i2 < iA; i2++) {
                        dArr2[i2] = a(dArr2[0], 0, true);
                    }
                    break;
                    break;
                default:
                    throw new h("type mismatch.");
            }
        } else if (z) {
            throw new h("require field not exist.");
        }
        return dArr2;
    }

    public <T> T[] a(T[] tArr, int i, boolean z) {
        if (tArr == null || tArr.length == 0) {
            throw new h("unable to get type of key and value.");
        }
        return (T[]) b(tArr[0], i, z);
    }

    public <T> List<T> a(List<T> list, int i, boolean z) {
        if (list == null || list.isEmpty()) {
            return new ArrayList();
        }
        Object[] objArrB = b(list.get(0), i, z);
        if (objArrB == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : objArrB) {
            arrayList.add(obj);
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T> T[] b(T t, int i, boolean z) {
        if (a(i)) {
            a aVar = new a();
            a(aVar);
            switch (aVar.a) {
                case 9:
                    int iA = a(0, 0, true);
                    if (iA < 0) {
                        throw new h("size invalid: " + iA);
                    }
                    T[] tArr = (T[]) ((Object[]) Array.newInstance(t.getClass(), iA));
                    for (int i2 = 0; i2 < iA; i2++) {
                        tArr[i2] = a((Object) t, 0, true);
                    }
                    return tArr;
                default:
                    throw new h("type mismatch.");
            }
        }
        if (z) {
            throw new h("require field not exist.");
        }
        return null;
    }

    public m a(m mVar, int i, boolean z) {
        m mVar2 = null;
        if (a(i)) {
            try {
                mVar2 = (m) mVar.getClass().newInstance();
                a aVar = new a();
                a(aVar);
                if (aVar.a != 10) {
                    throw new h("type mismatch.");
                }
                mVar2.a(this);
                a();
            } catch (Exception e) {
                throw new h(e.getMessage());
            }
        } else if (z) {
            throw new h("require field not exist.");
        }
        return mVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> Object a(T t, int i, boolean z) {
        if (t instanceof Byte) {
            return Byte.valueOf(a((byte) 0, i, z));
        }
        if (t instanceof Boolean) {
            return Boolean.valueOf(a(false, i, z));
        }
        if (t instanceof Short) {
            return Short.valueOf(a((short) 0, i, z));
        }
        if (t instanceof Integer) {
            return Integer.valueOf(a(0, i, z));
        }
        if (t instanceof Long) {
            return Long.valueOf(a(0L, i, z));
        }
        if (t instanceof Float) {
            return Float.valueOf(a(0.0f, i, z));
        }
        if (t instanceof Double) {
            return Double.valueOf(a(0.0d, i, z));
        }
        if (t instanceof String) {
            return String.valueOf(a(i, z));
        }
        if (t instanceof Map) {
            return a((Map) t, i, z);
        }
        if (t instanceof List) {
            return a((List) t, i, z);
        }
        if (t instanceof m) {
            return a((m) t, i, z);
        }
        if (t.getClass().isArray()) {
            if ((t instanceof byte[]) || (t instanceof Byte[])) {
                return a((byte[]) null, i, z);
            }
            if (t instanceof boolean[]) {
                return a((boolean[]) null, i, z);
            }
            if (t instanceof short[]) {
                return a((short[]) null, i, z);
            }
            if (t instanceof int[]) {
                return a((int[]) null, i, z);
            }
            if (t instanceof long[]) {
                return a((long[]) null, i, z);
            }
            if (t instanceof float[]) {
                return a((float[]) null, i, z);
            }
            if (t instanceof double[]) {
                return a((double[]) null, i, z);
            }
            return a((Object[]) t, i, z);
        }
        throw new h("read object error: unsupport type.");
    }

    public int a(String str) {
        this.a = str;
        return 0;
    }
}
