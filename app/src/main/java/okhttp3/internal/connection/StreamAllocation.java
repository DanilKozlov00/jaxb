package okhttp3.internal.connection;

import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.List;
import okhttp3.Address;
import okhttp3.Call;
import okhttp3.ConnectionPool;
import okhttp3.EventListener;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Route;
import okhttp3.internal.Internal;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RouteSelector;
import okhttp3.internal.http.HttpCodec;

/* JADX INFO: loaded from: classes.dex */
public final class StreamAllocation {
    static final /* synthetic */ boolean $assertionsDisabled;
    public final Address address;
    public final Call call;
    private final Object callStackTrace;
    private boolean canceled;
    private HttpCodec codec;
    private RealConnection connection;
    private final ConnectionPool connectionPool;
    public final EventListener eventListener;
    private int refusedStreamCount;
    private boolean released;
    private boolean reportedAcquired;
    private Route route;
    private RouteSelector.Selection routeSelection;
    private final RouteSelector routeSelector;

    static {
        $assertionsDisabled = !StreamAllocation.class.desiredAssertionStatus();
    }

    public StreamAllocation(ConnectionPool connectionPool, Address address, Call call, EventListener eventListener, Object obj) {
        this.connectionPool = connectionPool;
        this.address = address;
        this.call = call;
        this.eventListener = eventListener;
        this.routeSelector = new RouteSelector(address, routeDatabase(), call, eventListener);
        this.callStackTrace = obj;
    }

    public HttpCodec newStream(OkHttpClient okHttpClient, Interceptor.Chain chain, boolean z) {
        try {
            HttpCodec httpCodecNewCodec = findHealthyConnection(chain.connectTimeoutMillis(), chain.readTimeoutMillis(), chain.writeTimeoutMillis(), okHttpClient.pingIntervalMillis(), okHttpClient.retryOnConnectionFailure(), z).newCodec(okHttpClient, chain, this);
            synchronized (this.connectionPool) {
                this.codec = httpCodecNewCodec;
            }
            return httpCodecNewCodec;
        } catch (IOException e) {
            throw new RouteException(e);
        }
    }

    private RealConnection findHealthyConnection(int i, int i2, int i3, int i4, boolean z, boolean z2) throws Throwable {
        RealConnection realConnectionFindConnection;
        while (true) {
            realConnectionFindConnection = findConnection(i, i2, i3, i4, z);
            synchronized (this.connectionPool) {
                if (realConnectionFindConnection.successCount != 0) {
                    if (realConnectionFindConnection.isHealthy(z2)) {
                        break;
                    }
                    noNewStreams();
                } else {
                    break;
                }
            }
        }
        return realConnectionFindConnection;
    }

    private RealConnection findConnection(int i, int i2, int i3, int i4, boolean z) throws Throwable {
        RealConnection realConnection;
        Socket socketReleaseIfNoNewStreams;
        RealConnection realConnection2;
        boolean z2 = false;
        RealConnection realConnection3 = null;
        Route route = null;
        synchronized (this.connectionPool) {
            if (this.released) {
                throw new IllegalStateException("released");
            }
            if (this.codec != null) {
                throw new IllegalStateException("codec != null");
            }
            if (this.canceled) {
                throw new IOException("Canceled");
            }
            realConnection = this.connection;
            socketReleaseIfNoNewStreams = releaseIfNoNewStreams();
            if (this.connection != null) {
                realConnection3 = this.connection;
                realConnection = null;
            }
            if (!this.reportedAcquired) {
                realConnection = null;
            }
            if (realConnection3 == null) {
                Internal.instance.get(this.connectionPool, this.address, this, null);
                if (this.connection != null) {
                    z2 = true;
                    realConnection3 = this.connection;
                } else {
                    route = this.route;
                }
            }
        }
        Util.closeQuietly(socketReleaseIfNoNewStreams);
        if (realConnection != null) {
            this.eventListener.connectionReleased(this.call, realConnection);
        }
        if (z2) {
            this.eventListener.connectionAcquired(this.call, realConnection3);
        }
        if (realConnection3 != null) {
            return realConnection3;
        }
        boolean z3 = false;
        if (route == null && (this.routeSelection == null || !this.routeSelection.hasNext())) {
            z3 = true;
            this.routeSelection = this.routeSelector.next();
        }
        synchronized (this.connectionPool) {
            if (this.canceled) {
                throw new IOException("Canceled");
            }
            if (z3) {
                List<Route> all = this.routeSelection.getAll();
                int size = all.size();
                for (int i5 = 0; i5 < size; i5++) {
                    Route route2 = all.get(i5);
                    Internal.instance.get(this.connectionPool, this.address, this, route2);
                    if (this.connection != null) {
                        z2 = true;
                        RealConnection realConnection4 = this.connection;
                        this.route = route2;
                        realConnection2 = realConnection4;
                        break;
                    }
                }
                realConnection2 = realConnection3;
            } else {
                realConnection2 = realConnection3;
            }
            if (!z2) {
                Route next = route == null ? this.routeSelection.next() : route;
                this.route = next;
                this.refusedStreamCount = 0;
                realConnection2 = new RealConnection(this.connectionPool, next);
                acquire(realConnection2, false);
            }
        }
        if (z2) {
            this.eventListener.connectionAcquired(this.call, realConnection2);
            return realConnection2;
        }
        realConnection2.connect(i, i2, i3, i4, z, this.call, this.eventListener);
        routeDatabase().connected(realConnection2.route());
        Socket socketDeduplicate = null;
        synchronized (this.connectionPool) {
            this.reportedAcquired = true;
            Internal.instance.put(this.connectionPool, realConnection2);
            if (realConnection2.isMultiplexed()) {
                socketDeduplicate = Internal.instance.deduplicate(this.connectionPool, this.address, this);
                realConnection2 = this.connection;
            }
        }
        Util.closeQuietly(socketDeduplicate);
        this.eventListener.connectionAcquired(this.call, realConnection2);
        return realConnection2;
    }

    private Socket releaseIfNoNewStreams() {
        if (!$assertionsDisabled && !Thread.holdsLock(this.connectionPool)) {
            throw new AssertionError();
        }
        RealConnection realConnection = this.connection;
        if (realConnection == null || !realConnection.noNewStreams) {
            return null;
        }
        return deallocate(false, false, true);
    }

    public void streamFinished(boolean z, HttpCodec httpCodec, long j, IOException iOException) {
        RealConnection realConnection;
        Socket socketDeallocate;
        boolean z2;
        this.eventListener.responseBodyEnd(this.call, j);
        synchronized (this.connectionPool) {
            if (httpCodec != null) {
                if (httpCodec == this.codec) {
                    if (!z) {
                        this.connection.successCount++;
                    }
                    realConnection = this.connection;
                    socketDeallocate = deallocate(z, false, true);
                    if (this.connection != null) {
                        realConnection = null;
                    }
                    z2 = this.released;
                }
            }
            throw new IllegalStateException("expected " + this.codec + " but was " + httpCodec);
        }
        Util.closeQuietly(socketDeallocate);
        if (realConnection != null) {
            this.eventListener.connectionReleased(this.call, realConnection);
        }
        if (iOException != null) {
            this.eventListener.callFailed(this.call, Internal.instance.timeoutExit(this.call, iOException));
        } else if (z2) {
            Internal.instance.timeoutExit(this.call, null);
            this.eventListener.callEnd(this.call);
        }
    }

    public HttpCodec codec() {
        HttpCodec httpCodec;
        synchronized (this.connectionPool) {
            httpCodec = this.codec;
        }
        return httpCodec;
    }

    private RouteDatabase routeDatabase() {
        return Internal.instance.routeDatabase(this.connectionPool);
    }

    public Route route() {
        return this.route;
    }

    public synchronized RealConnection connection() {
        return this.connection;
    }

    public void release() {
        RealConnection realConnection;
        Socket socketDeallocate;
        synchronized (this.connectionPool) {
            realConnection = this.connection;
            socketDeallocate = deallocate(false, true, false);
            if (this.connection != null) {
                realConnection = null;
            }
        }
        Util.closeQuietly(socketDeallocate);
        if (realConnection != null) {
            Internal.instance.timeoutExit(this.call, null);
            this.eventListener.connectionReleased(this.call, realConnection);
            this.eventListener.callEnd(this.call);
        }
    }

    public void noNewStreams() {
        RealConnection realConnection;
        Socket socketDeallocate;
        synchronized (this.connectionPool) {
            realConnection = this.connection;
            socketDeallocate = deallocate(true, false, false);
            if (this.connection != null) {
                realConnection = null;
            }
        }
        Util.closeQuietly(socketDeallocate);
        if (realConnection != null) {
            this.eventListener.connectionReleased(this.call, realConnection);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.net.Socket deallocate(boolean r5, boolean r6, boolean r7) {
        /*
            r4 = this;
            r2 = 1
            r1 = 0
            boolean r0 = okhttp3.internal.connection.StreamAllocation.$assertionsDisabled
            if (r0 != 0) goto L14
            okhttp3.ConnectionPool r0 = r4.connectionPool
            boolean r0 = java.lang.Thread.holdsLock(r0)
            if (r0 != 0) goto L14
            java.lang.AssertionError r0 = new java.lang.AssertionError
            r0.<init>()
            throw r0
        L14:
            if (r7 == 0) goto L18
            r4.codec = r1
        L18:
            if (r6 == 0) goto L1c
            r4.released = r2
        L1c:
            okhttp3.internal.connection.RealConnection r0 = r4.connection
            if (r0 == 0) goto L60
            if (r5 == 0) goto L26
            okhttp3.internal.connection.RealConnection r0 = r4.connection
            r0.noNewStreams = r2
        L26:
            okhttp3.internal.http.HttpCodec r0 = r4.codec
            if (r0 != 0) goto L60
            boolean r0 = r4.released
            if (r0 != 0) goto L34
            okhttp3.internal.connection.RealConnection r0 = r4.connection
            boolean r0 = r0.noNewStreams
            if (r0 == 0) goto L60
        L34:
            okhttp3.internal.connection.RealConnection r0 = r4.connection
            r4.release(r0)
            okhttp3.internal.connection.RealConnection r0 = r4.connection
            java.util.List<java.lang.ref.Reference<okhttp3.internal.connection.StreamAllocation>> r0 = r0.allocations
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L61
            okhttp3.internal.connection.RealConnection r0 = r4.connection
            long r2 = java.lang.System.nanoTime()
            r0.idleAtNanos = r2
            okhttp3.internal.Internal r0 = okhttp3.internal.Internal.instance
            okhttp3.ConnectionPool r2 = r4.connectionPool
            okhttp3.internal.connection.RealConnection r3 = r4.connection
            boolean r0 = r0.connectionBecameIdle(r2, r3)
            if (r0 == 0) goto L61
            okhttp3.internal.connection.RealConnection r0 = r4.connection
            java.net.Socket r0 = r0.socket()
        L5d:
            r4.connection = r1
            r1 = r0
        L60:
            return r1
        L61:
            r0 = r1
            goto L5d
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.StreamAllocation.deallocate(boolean, boolean, boolean):java.net.Socket");
    }

    public void cancel() {
        HttpCodec httpCodec;
        RealConnection realConnection;
        synchronized (this.connectionPool) {
            this.canceled = true;
            httpCodec = this.codec;
            realConnection = this.connection;
        }
        if (httpCodec != null) {
            httpCodec.cancel();
        } else if (realConnection != null) {
            realConnection.cancel();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void streamFailed(java.io.IOException r7) {
        /*
            r6 = this;
            r1 = 0
            r2 = 0
            r0 = 1
            okhttp3.ConnectionPool r3 = r6.connectionPool
            monitor-enter(r3)
            boolean r4 = r7 instanceof okhttp3.internal.http2.StreamResetException     // Catch: java.lang.Throwable -> L47
            if (r4 == 0) goto L4a
            okhttp3.internal.http2.StreamResetException r7 = (okhttp3.internal.http2.StreamResetException) r7     // Catch: java.lang.Throwable -> L47
            okhttp3.internal.http2.ErrorCode r4 = r7.errorCode     // Catch: java.lang.Throwable -> L47
            okhttp3.internal.http2.ErrorCode r5 = okhttp3.internal.http2.ErrorCode.REFUSED_STREAM     // Catch: java.lang.Throwable -> L47
            if (r4 != r5) goto L3f
            int r4 = r6.refusedStreamCount     // Catch: java.lang.Throwable -> L47
            int r4 = r4 + 1
            r6.refusedStreamCount = r4     // Catch: java.lang.Throwable -> L47
            int r4 = r6.refusedStreamCount     // Catch: java.lang.Throwable -> L47
            if (r4 <= r0) goto L72
            r1 = 0
            r6.route = r1     // Catch: java.lang.Throwable -> L47
        L1f:
            r1 = r0
        L20:
            okhttp3.internal.connection.RealConnection r0 = r6.connection     // Catch: java.lang.Throwable -> L47
            r4 = 0
            r5 = 1
            java.net.Socket r1 = r6.deallocate(r1, r4, r5)     // Catch: java.lang.Throwable -> L47
            okhttp3.internal.connection.RealConnection r4 = r6.connection     // Catch: java.lang.Throwable -> L47
            if (r4 != 0) goto L30
            boolean r4 = r6.reportedAcquired     // Catch: java.lang.Throwable -> L47
            if (r4 != 0) goto L31
        L30:
            r0 = r2
        L31:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L47
            okhttp3.internal.Util.closeQuietly(r1)
            if (r0 == 0) goto L3e
            okhttp3.EventListener r1 = r6.eventListener
            okhttp3.Call r2 = r6.call
            r1.connectionReleased(r2, r0)
        L3e:
            return
        L3f:
            okhttp3.internal.http2.ErrorCode r5 = okhttp3.internal.http2.ErrorCode.CANCEL     // Catch: java.lang.Throwable -> L47
            if (r4 == r5) goto L72
            r1 = 0
            r6.route = r1     // Catch: java.lang.Throwable -> L47
            goto L1f
        L47:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L47
            throw r0
        L4a:
            okhttp3.internal.connection.RealConnection r4 = r6.connection     // Catch: java.lang.Throwable -> L47
            if (r4 == 0) goto L20
            okhttp3.internal.connection.RealConnection r4 = r6.connection     // Catch: java.lang.Throwable -> L47
            boolean r4 = r4.isMultiplexed()     // Catch: java.lang.Throwable -> L47
            if (r4 == 0) goto L5a
            boolean r4 = r7 instanceof okhttp3.internal.http2.ConnectionShutdownException     // Catch: java.lang.Throwable -> L47
            if (r4 == 0) goto L20
        L5a:
            okhttp3.internal.connection.RealConnection r1 = r6.connection     // Catch: java.lang.Throwable -> L47
            int r1 = r1.successCount     // Catch: java.lang.Throwable -> L47
            if (r1 != 0) goto L70
            okhttp3.Route r1 = r6.route     // Catch: java.lang.Throwable -> L47
            if (r1 == 0) goto L6d
            if (r7 == 0) goto L6d
            okhttp3.internal.connection.RouteSelector r1 = r6.routeSelector     // Catch: java.lang.Throwable -> L47
            okhttp3.Route r4 = r6.route     // Catch: java.lang.Throwable -> L47
            r1.connectFailed(r4, r7)     // Catch: java.lang.Throwable -> L47
        L6d:
            r1 = 0
            r6.route = r1     // Catch: java.lang.Throwable -> L47
        L70:
            r1 = r0
            goto L20
        L72:
            r0 = r1
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.StreamAllocation.streamFailed(java.io.IOException):void");
    }

    public void acquire(RealConnection realConnection, boolean z) {
        if (!$assertionsDisabled && !Thread.holdsLock(this.connectionPool)) {
            throw new AssertionError();
        }
        if (this.connection != null) {
            throw new IllegalStateException();
        }
        this.connection = realConnection;
        this.reportedAcquired = z;
        realConnection.allocations.add(new StreamAllocationReference(this, this.callStackTrace));
    }

    private void release(RealConnection realConnection) {
        int size = realConnection.allocations.size();
        for (int i = 0; i < size; i++) {
            if (realConnection.allocations.get(i).get() == this) {
                realConnection.allocations.remove(i);
                return;
            }
        }
        throw new IllegalStateException();
    }

    public Socket releaseAndAcquire(RealConnection realConnection) {
        if (!$assertionsDisabled && !Thread.holdsLock(this.connectionPool)) {
            throw new AssertionError();
        }
        if (this.codec != null || this.connection.allocations.size() != 1) {
            throw new IllegalStateException();
        }
        Reference<StreamAllocation> reference = this.connection.allocations.get(0);
        Socket socketDeallocate = deallocate(true, false, false);
        this.connection = realConnection;
        realConnection.allocations.add(reference);
        return socketDeallocate;
    }

    public boolean hasMoreRoutes() {
        return this.route != null || (this.routeSelection != null && this.routeSelection.hasNext()) || this.routeSelector.hasNext();
    }

    public String toString() {
        RealConnection realConnectionConnection = connection();
        return realConnectionConnection != null ? realConnectionConnection.toString() : this.address.toString();
    }

    public static final class StreamAllocationReference extends WeakReference<StreamAllocation> {
        public final Object callStackTrace;

        StreamAllocationReference(StreamAllocation streamAllocation, Object obj) {
            super(streamAllocation);
            this.callStackTrace = obj;
        }
    }
}
