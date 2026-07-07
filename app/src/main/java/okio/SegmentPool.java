package okio;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class SegmentPool {
    static final long a = 65536;

    @Nullable
    static Segment b;
    static long c;

    private SegmentPool() {
    }

    static Segment a() {
        synchronized (SegmentPool.class) {
            if (b != null) {
                Segment segment = b;
                b = segment.h;
                segment.h = null;
                c -= 8192;
                return segment;
            }
            return new Segment();
        }
    }

    static void a(Segment segment) {
        if (segment.h != null || segment.i != null) {
            throw new IllegalArgumentException();
        }
        if (!segment.f) {
            synchronized (SegmentPool.class) {
                if (c + 8192 <= a) {
                    c += 8192;
                    segment.h = b;
                    segment.e = 0;
                    segment.d = 0;
                    b = segment;
                }
            }
        }
    }
}
