package com.tencent.bugly.proguard;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: BUGLY */
/* JADX INFO: loaded from: classes.dex */
public class l {
    protected String a;
    private ByteBuffer b;

    public l(int i) {
        this.a = "GBK";
        this.b = ByteBuffer.allocate(i);
    }

    public l() {
        this(128);
    }

    public ByteBuffer a() {
        return this.b;
    }

    public byte[] b() {
        byte[] bArr = new byte[this.b.position()];
        System.arraycopy(this.b.array(), 0, bArr, 0, this.b.position());
        return bArr;
    }

    public void a(int i) {
        if (this.b.remaining() < i) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate((this.b.capacity() + i) * 2);
            byteBufferAllocate.put(this.b.array(), 0, this.b.position());
            this.b = byteBufferAllocate;
        }
    }

    public void a(byte b, int i) {
        if (i < 15) {
            this.b.put((byte) ((i << 4) | b));
        } else {
            if (i < 256) {
                this.b.put((byte) (b | 240));
                this.b.put((byte) i);
                return;
            }
            throw new j("tag is too large: " + i);
        }
    }

    public void a(boolean z, int i) {
        b((byte) (z ? 1 : 0), i);
    }

    public void b(byte b, int i) {
        a(3);
        if (b == 0) {
            a((byte) 12, i);
        } else {
            a((byte) 0, i);
            this.b.put(b);
        }
    }

    public void a(short s, int i) {
        a(4);
        if (s >= -128 && s <= 127) {
            b((byte) s, i);
        } else {
            a((byte) 1, i);
            this.b.putShort(s);
        }
    }

    public void a(int i, int i2) {
        a(6);
        if (i >= -32768 && i <= 32767) {
            a((short) i, i2);
        } else {
            a((byte) 2, i2);
            this.b.putInt(i);
        }
    }

    public void a(long j, int i) {
        a(10);
        if (j >= -2147483648L && j <= 2147483647L) {
            a((int) j, i);
        } else {
            a((byte) 3, i);
            this.b.putLong(j);
        }
    }

    public void a(float f, int i) {
        a(6);
        a((byte) 4, i);
        this.b.putFloat(f);
    }

    public void a(double d, int i) {
        a(10);
        a((byte) 5, i);
        this.b.putDouble(d);
    }

    public void a(String str, int i) {
        byte[] bytes;
        try {
            bytes = str.getBytes(this.a);
        } catch (UnsupportedEncodingException e) {
            bytes = str.getBytes();
        }
        a(bytes.length + 10);
        if (bytes.length > 255) {
            a((byte) 7, i);
            this.b.putInt(bytes.length);
            this.b.put(bytes);
        } else {
            a((byte) 6, i);
            this.b.put((byte) bytes.length);
            this.b.put(bytes);
        }
    }

    public <K, V> void a(Map<K, V> map, int i) {
        a(8);
        a((byte) 8, i);
        a(map == null ? 0 : map.size(), 0);
        if (map != null) {
            for (Map.Entry<K, V> entry : map.entrySet()) {
                a(entry.getKey(), 0);
                a(entry.getValue(), 1);
            }
        }
    }

    public void a(boolean[] zArr, int i) {
        a(8);
        a((byte) 9, i);
        a(zArr.length, 0);
        for (boolean z : zArr) {
            a(z, 0);
        }
    }

    public void a(byte[] bArr, int i) {
        a(bArr.length + 8);
        a((byte) 13, i);
        a((byte) 0, 0);
        a(bArr.length, 0);
        this.b.put(bArr);
    }

    public void a(short[] sArr, int i) {
        a(8);
        a((byte) 9, i);
        a(sArr.length, 0);
        for (short s : sArr) {
            a(s, 0);
        }
    }

    public void a(int[] iArr, int i) {
        a(8);
        a((byte) 9, i);
        a(iArr.length, 0);
        for (int i2 : iArr) {
            a(i2, 0);
        }
    }

    public void a(long[] jArr, int i) {
        a(8);
        a((byte) 9, i);
        a(jArr.length, 0);
        for (long j : jArr) {
            a(j, 0);
        }
    }

    public void a(float[] fArr, int i) {
        a(8);
        a((byte) 9, i);
        a(fArr.length, 0);
        for (float f : fArr) {
            a(f, 0);
        }
    }

    public void a(double[] dArr, int i) {
        a(8);
        a((byte) 9, i);
        a(dArr.length, 0);
        for (double d : dArr) {
            a(d, 0);
        }
    }

    private void a(Object[] objArr, int i) {
        a(8);
        a((byte) 9, i);
        a(objArr.length, 0);
        for (Object obj : objArr) {
            a(obj, 0);
        }
    }

    public <T> void a(Collection<T> collection, int i) {
        a(8);
        a((byte) 9, i);
        a(collection == null ? 0 : collection.size(), 0);
        if (collection != null) {
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                a(it.next(), 0);
            }
        }
    }

    public void a(m mVar, int i) {
        a(2);
        a((byte) 10, i);
        mVar.a(this);
        a(2);
        a((byte) 11, 0);
    }

    public void a(Object obj, int i) {
        if (obj instanceof Byte) {
            b(((Byte) obj).byteValue(), i);
            return;
        }
        if (obj instanceof Boolean) {
            a(((Boolean) obj).booleanValue(), i);
            return;
        }
        if (obj instanceof Short) {
            a(((Short) obj).shortValue(), i);
            return;
        }
        if (obj instanceof Integer) {
            a(((Integer) obj).intValue(), i);
            return;
        }
        if (obj instanceof Long) {
            a(((Long) obj).longValue(), i);
            return;
        }
        if (obj instanceof Float) {
            a(((Float) obj).floatValue(), i);
            return;
        }
        if (obj instanceof Double) {
            a(((Double) obj).doubleValue(), i);
            return;
        }
        if (obj instanceof String) {
            a((String) obj, i);
            return;
        }
        if (obj instanceof Map) {
            a((Map) obj, i);
            return;
        }
        if (obj instanceof List) {
            a((Collection) obj, i);
            return;
        }
        if (obj instanceof m) {
            a((m) obj, i);
            return;
        }
        if (obj instanceof byte[]) {
            a((byte[]) obj, i);
            return;
        }
        if (obj instanceof boolean[]) {
            a((boolean[]) obj, i);
            return;
        }
        if (obj instanceof short[]) {
            a((short[]) obj, i);
            return;
        }
        if (obj instanceof int[]) {
            a((int[]) obj, i);
            return;
        }
        if (obj instanceof long[]) {
            a((long[]) obj, i);
            return;
        }
        if (obj instanceof float[]) {
            a((float[]) obj, i);
            return;
        }
        if (obj instanceof double[]) {
            a((double[]) obj, i);
        } else if (obj.getClass().isArray()) {
            a((Object[]) obj, i);
        } else {
            if (obj instanceof Collection) {
                a((Collection) obj, i);
                return;
            }
            throw new j("write object error: unsupport type. " + obj.getClass());
        }
    }

    public int a(String str) {
        this.a = str;
        return 0;
    }
}
