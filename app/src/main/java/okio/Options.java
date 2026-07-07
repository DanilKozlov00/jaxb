package okio;

import java.util.AbstractList;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class Options extends AbstractList<ByteString> implements RandomAccess {
    final ByteString[] a;
    final int[] b;

    private Options(ByteString[] byteStringArr, int[] iArr) {
        this.a = byteStringArr;
        this.b = iArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0083, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0083, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static okio.Options a(okio.ByteString... r9) {
        /*
            Method dump skipped, instruction units count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Options.a(okio.ByteString[]):okio.Options");
    }

    private static void a(long j, Buffer buffer, int i, List<ByteString> list, int i2, int i3, List<Integer> list2) {
        ByteString byteString;
        int i4;
        if (i2 >= i3) {
            throw new AssertionError();
        }
        for (int i5 = i2; i5 < i3; i5++) {
            if (list.get(i5).size() < i) {
                throw new AssertionError();
            }
        }
        ByteString byteString2 = list.get(i2);
        ByteString byteString3 = list.get(i3 - 1);
        int iIntValue = -1;
        if (i == byteString2.size()) {
            iIntValue = list2.get(i2).intValue();
            i4 = i2 + 1;
            byteString = list.get(i4);
        } else {
            byteString = byteString2;
            i4 = i2;
        }
        if (byteString.getByte(i) != byteString3.getByte(i)) {
            int i6 = 1;
            int i7 = i4 + 1;
            while (i7 < i3) {
                int i8 = list.get(i7 + (-1)).getByte(i) != list.get(i7).getByte(i) ? i6 + 1 : i6;
                i7++;
                i6 = i8;
            }
            long jA = ((long) a(buffer)) + j + 2 + ((long) (i6 * 2));
            buffer.j(i6);
            buffer.j(iIntValue);
            for (int i9 = i4; i9 < i3; i9++) {
                byte b = list.get(i9).getByte(i);
                if (i9 == i4 || b != list.get(i9 - 1).getByte(i)) {
                    buffer.j(b & 255);
                }
            }
            Buffer buffer2 = new Buffer();
            while (i4 < i3) {
                byte b2 = list.get(i4).getByte(i);
                int i10 = i4 + 1;
                while (true) {
                    if (i10 >= i3) {
                        i10 = i3;
                        break;
                    } else if (b2 != list.get(i10).getByte(i)) {
                        break;
                    } else {
                        i10++;
                    }
                }
                if (i4 + 1 == i10 && i + 1 == list.get(i4).size()) {
                    buffer.j(list2.get(i4).intValue());
                } else {
                    buffer.j((int) ((-1) * (((long) a(buffer2)) + jA)));
                    a(jA, buffer2, i + 1, list, i4, i10, list2);
                }
                i4 = i10;
            }
            buffer.write(buffer2, buffer2.a());
            return;
        }
        int i11 = 0;
        int iMin = Math.min(byteString.size(), byteString3.size());
        for (int i12 = i; i12 < iMin && byteString.getByte(i12) == byteString3.getByte(i12); i12++) {
            i11++;
        }
        long jA2 = ((long) a(buffer)) + j + 2 + ((long) i11) + 1;
        buffer.j(-i11);
        buffer.j(iIntValue);
        for (int i13 = i; i13 < i + i11; i13++) {
            buffer.j(byteString.getByte(i13) & 255);
        }
        if (i4 + 1 == i3) {
            if (i + i11 != list.get(i4).size()) {
                throw new AssertionError();
            }
            buffer.j(list2.get(i4).intValue());
        } else {
            Buffer buffer3 = new Buffer();
            buffer.j((int) ((-1) * (((long) a(buffer3)) + jA2)));
            a(jA2, buffer3, i + i11, list, i4, i3, list2);
            buffer.write(buffer3, buffer3.a());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ByteString get(int i) {
        return this.a[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.length;
    }

    private static int a(Buffer buffer) {
        return (int) (buffer.a() / 4);
    }
}
