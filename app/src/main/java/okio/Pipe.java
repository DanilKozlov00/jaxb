package okio;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class Pipe {
    final long a;
    boolean c;
    boolean d;
    final Buffer b = new Buffer();
    private final Sink e = new PipeSink();
    private final Source f = new PipeSource();

    public Pipe(long j) {
        if (j < 1) {
            throw new IllegalArgumentException("maxBufferSize < 1: " + j);
        }
        this.a = j;
    }

    public final Source a() {
        return this.f;
    }

    public final Sink b() {
        return this.e;
    }

    final class PipeSink implements Sink {
        final Timeout a = new Timeout();

        PipeSink() {
        }

        @Override // okio.Sink
        public void write(Buffer buffer, long j) throws IOException {
            synchronized (Pipe.this.b) {
                if (Pipe.this.c) {
                    throw new IllegalStateException("closed");
                }
                while (j > 0) {
                    if (Pipe.this.d) {
                        throw new IOException("source is closed");
                    }
                    long jA = Pipe.this.a - Pipe.this.b.a();
                    if (jA == 0) {
                        this.a.waitUntilNotified(Pipe.this.b);
                    } else {
                        long jMin = Math.min(jA, j);
                        Pipe.this.b.write(buffer, jMin);
                        j -= jMin;
                        Pipe.this.b.notifyAll();
                    }
                }
            }
        }

        @Override // okio.Sink, java.io.Flushable
        public void flush() throws IOException {
            synchronized (Pipe.this.b) {
                if (Pipe.this.c) {
                    throw new IllegalStateException("closed");
                }
                if (Pipe.this.d && Pipe.this.b.a() > 0) {
                    throw new IOException("source is closed");
                }
            }
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            synchronized (Pipe.this.b) {
                if (!Pipe.this.c) {
                    if (Pipe.this.d && Pipe.this.b.a() > 0) {
                        throw new IOException("source is closed");
                    }
                    Pipe.this.c = true;
                    Pipe.this.b.notifyAll();
                }
            }
        }

        @Override // okio.Sink
        public Timeout timeout() {
            return this.a;
        }
    }

    final class PipeSource implements Source {
        final Timeout a = new Timeout();

        PipeSource() {
        }

        @Override // okio.Source
        public long read(Buffer buffer, long j) throws IOException {
            long j2;
            synchronized (Pipe.this.b) {
                if (Pipe.this.d) {
                    throw new IllegalStateException("closed");
                }
                while (true) {
                    if (Pipe.this.b.a() == 0) {
                        if (Pipe.this.c) {
                            j2 = -1;
                            break;
                        }
                        this.a.waitUntilNotified(Pipe.this.b);
                    } else {
                        j2 = Pipe.this.b.read(buffer, j);
                        Pipe.this.b.notifyAll();
                        break;
                    }
                }
                return j2;
            }
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            synchronized (Pipe.this.b) {
                Pipe.this.d = true;
                Pipe.this.b.notifyAll();
            }
        }

        @Override // okio.Source
        public Timeout timeout() {
            return this.a;
        }
    }
}
