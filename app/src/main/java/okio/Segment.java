package okio;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class Segment {
    static final int a = 8192;
    static final int b = 1024;
    final byte[] c;
    int d;
    int e;
    boolean f;
    boolean g;
    Segment h;
    Segment i;

    Segment() {
        this.c = new byte[8192];
        this.g = true;
        this.f = false;
    }

    Segment(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        this.c = bArr;
        this.d = i;
        this.e = i2;
        this.f = z;
        this.g = z2;
    }

    final Segment a() {
        this.f = true;
        return new Segment(this.c, this.d, this.e, true, false);
    }

    final Segment b() {
        return new Segment((byte[]) this.c.clone(), this.d, this.e, false, true);
    }

    @Nullable
    public final Segment c() {
        Segment segment = this.h != this ? this.h : null;
        this.i.h = this.h;
        this.h.i = this.i;
        this.h = null;
        this.i = null;
        return segment;
    }

    public final Segment a(Segment segment) {
        segment.i = this;
        segment.h = this.h;
        this.h.i = segment;
        this.h = segment;
        return segment;
    }

    public final Segment a(int i) {
        Segment segmentA;
        if (i <= 0 || i > this.e - this.d) {
            throw new IllegalArgumentException();
        }
        if (i >= 1024) {
            segmentA = a();
        } else {
            segmentA = SegmentPool.a();
            System.arraycopy(this.c, this.d, segmentA.c, 0, i);
        }
        segmentA.e = segmentA.d + i;
        this.d += i;
        this.i.a(segmentA);
        return segmentA;
    }

    public final void d() {
        if (this.i == this) {
            throw new IllegalStateException();
        }
        if (this.i.g) {
            int i = this.e - this.d;
            if (i <= (this.i.f ? 0 : this.i.d) + (8192 - this.i.e)) {
                a(this.i, i);
                c();
                SegmentPool.a(this);
            }
        }
    }

    public final void a(Segment segment, int i) {
        if (!segment.g) {
            throw new IllegalArgumentException();
        }
        if (segment.e + i > 8192) {
            if (segment.f) {
                throw new IllegalArgumentException();
            }
            if ((segment.e + i) - segment.d > 8192) {
                throw new IllegalArgumentException();
            }
            System.arraycopy(segment.c, segment.d, segment.c, 0, segment.e - segment.d);
            segment.e -= segment.d;
            segment.d = 0;
        }
        System.arraycopy(this.c, this.d, segment.c, segment.e, i);
        segment.e += i;
        this.d += i;
    }
}
