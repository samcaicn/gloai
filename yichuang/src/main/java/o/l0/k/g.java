package o.l0.k;

import io.netty.handler.codec.http.multipart.DefaultHttpDataFactory;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;
import javax.annotation.Nullable;
import o.y;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
import p.q;
import p.r;
import p.s;

/* compiled from: Http2Stream.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class g {
    public long a = 0;
    public long b;
    public final int c;
    public final d d;
    public final Deque<y> e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f400f;

    /* renamed from: g, reason: collision with root package name */
    public final b f401g;

    /* renamed from: h, reason: collision with root package name */
    public final a f402h;

    /* renamed from: i, reason: collision with root package name */
    public final c f403i;

    /* renamed from: j, reason: collision with root package name */
    public final c f404j;

    /* renamed from: k, reason: collision with root package name */
    @Nullable
    public ErrorCode f405k;

    /* renamed from: l, reason: collision with root package name */
    @Nullable
    public IOException f406l;

    /* compiled from: Http2Stream.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public final class a implements q {
        public final p.c a = new p.c();
        public y b;
        public boolean c;
        public boolean d;

        public a() {
        }

        public final void a(boolean z) {
            g gVar;
            long min;
            g gVar2;
            boolean z2;
            synchronized (g.this) {
                g.this.f404j.k();
                while (true) {
                    try {
                        gVar = g.this;
                        if (gVar.b > 0 || this.d || this.c || gVar.f405k != null) {
                            break;
                        } else {
                            gVar.q();
                        }
                    } finally {
                        g.this.f404j.u();
                    }
                }
                gVar.f404j.u();
                g.this.c();
                min = Math.min(g.this.b, this.a.e0());
                gVar2 = g.this;
                gVar2.b -= min;
            }
            gVar2.f404j.k();
            if (z) {
                try {
                    if (min == this.a.e0()) {
                        z2 = true;
                        g gVar3 = g.this;
                        gVar3.d.l0(gVar3.c, z2, this.a, min);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            z2 = false;
            g gVar32 = g.this;
            gVar32.d.l0(gVar32.c, z2, this.a, min);
        }

        @Override // p.q, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            synchronized (g.this) {
                if (this.c) {
                    return;
                }
                if (!g.this.f402h.d) {
                    boolean z = this.a.e0() > 0;
                    if (this.b != null) {
                        while (this.a.e0() > 0) {
                            a(false);
                        }
                        g gVar = g.this;
                        gVar.d.m0(gVar.c, true, o.l0.e.I(this.b));
                    } else if (z) {
                        while (this.a.e0() > 0) {
                            a(true);
                        }
                    } else {
                        g gVar2 = g.this;
                        gVar2.d.l0(gVar2.c, true, null, 0L);
                    }
                }
                synchronized (g.this) {
                    this.c = true;
                }
                g.this.d.flush();
                g.this.b();
            }
        }

        @Override // p.q
        public s e() {
            return g.this.f404j;
        }

        @Override // p.q, java.io.Flushable
        public void flush() {
            synchronized (g.this) {
                g.this.c();
            }
            while (this.a.e0() > 0) {
                a(false);
                g.this.d.flush();
            }
        }

        @Override // p.q
        public void t(p.c cVar, long j2) {
            this.a.t(cVar, j2);
            while (this.a.e0() >= DefaultHttpDataFactory.MINSIZE) {
                a(false);
            }
        }
    }

    /* compiled from: Http2Stream.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public final class b implements r {
        public final p.c a = new p.c();
        public final p.c b = new p.c();
        public final long c;
        public y d;
        public boolean e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f407f;

        public b(long j2) {
            this.c = j2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x007f, code lost:
        
            r11 = -1;
         */
        /* JADX WARN: Removed duplicated region for block: B:31:0x008c  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x0090  */
        @Override // p.r
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public long b(p.c r11, long r12) {
            /*
                r10 = this;
                r0 = 0
                int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
                if (r2 < 0) goto La8
            L6:
                r2 = 0
                o.l0.k.g r3 = o.l0.k.g.this
                monitor-enter(r3)
                o.l0.k.g r4 = o.l0.k.g.this     // Catch: java.lang.Throwable -> La5
                o.l0.k.g$c r4 = r4.f403i     // Catch: java.lang.Throwable -> La5
                r4.k()     // Catch: java.lang.Throwable -> La5
                o.l0.k.g r4 = o.l0.k.g.this     // Catch: java.lang.Throwable -> L9c
                okhttp3.internal.http2.ErrorCode r5 = r4.f405k     // Catch: java.lang.Throwable -> L9c
                if (r5 == 0) goto L25
                java.io.IOException r2 = r4.f406l     // Catch: java.lang.Throwable -> L9c
                if (r2 == 0) goto L1c
                goto L25
            L1c:
                okhttp3.internal.http2.StreamResetException r2 = new okhttp3.internal.http2.StreamResetException     // Catch: java.lang.Throwable -> L9c
                o.l0.k.g r4 = o.l0.k.g.this     // Catch: java.lang.Throwable -> L9c
                okhttp3.internal.http2.ErrorCode r4 = r4.f405k     // Catch: java.lang.Throwable -> L9c
                r2.<init>(r4)     // Catch: java.lang.Throwable -> L9c
            L25:
                boolean r4 = r10.e     // Catch: java.lang.Throwable -> L9c
                if (r4 != 0) goto L94
                p.c r4 = r10.b     // Catch: java.lang.Throwable -> L9c
                long r4 = r4.e0()     // Catch: java.lang.Throwable -> L9c
                r6 = -1
                int r8 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r8 <= 0) goto L6b
                p.c r4 = r10.b     // Catch: java.lang.Throwable -> L9c
                long r8 = r4.e0()     // Catch: java.lang.Throwable -> L9c
                long r12 = java.lang.Math.min(r12, r8)     // Catch: java.lang.Throwable -> L9c
                long r11 = r4.b(r11, r12)     // Catch: java.lang.Throwable -> L9c
                o.l0.k.g r13 = o.l0.k.g.this     // Catch: java.lang.Throwable -> L9c
                long r4 = r13.a     // Catch: java.lang.Throwable -> L9c
                long r4 = r4 + r11
                r13.a = r4     // Catch: java.lang.Throwable -> L9c
                if (r2 != 0) goto L80
                o.l0.k.d r13 = r13.d     // Catch: java.lang.Throwable -> L9c
                o.l0.k.k r13 = r13.f390s     // Catch: java.lang.Throwable -> L9c
                int r13 = r13.d()     // Catch: java.lang.Throwable -> L9c
                int r13 = r13 / 2
                long r8 = (long) r13     // Catch: java.lang.Throwable -> L9c
                int r13 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
                if (r13 < 0) goto L80
                o.l0.k.g r13 = o.l0.k.g.this     // Catch: java.lang.Throwable -> L9c
                o.l0.k.d r4 = r13.d     // Catch: java.lang.Throwable -> L9c
                int r5 = r13.c     // Catch: java.lang.Throwable -> L9c
                long r8 = r13.a     // Catch: java.lang.Throwable -> L9c
                r4.q0(r5, r8)     // Catch: java.lang.Throwable -> L9c
                o.l0.k.g r13 = o.l0.k.g.this     // Catch: java.lang.Throwable -> L9c
                r13.a = r0     // Catch: java.lang.Throwable -> L9c
                goto L80
            L6b:
                boolean r4 = r10.f407f     // Catch: java.lang.Throwable -> L9c
                if (r4 != 0) goto L7f
                if (r2 != 0) goto L7f
                o.l0.k.g r2 = o.l0.k.g.this     // Catch: java.lang.Throwable -> L9c
                r2.q()     // Catch: java.lang.Throwable -> L9c
                o.l0.k.g r2 = o.l0.k.g.this     // Catch: java.lang.Throwable -> La5
                o.l0.k.g$c r2 = r2.f403i     // Catch: java.lang.Throwable -> La5
                r2.u()     // Catch: java.lang.Throwable -> La5
                monitor-exit(r3)     // Catch: java.lang.Throwable -> La5
                goto L6
            L7f:
                r11 = r6
            L80:
                o.l0.k.g r13 = o.l0.k.g.this     // Catch: java.lang.Throwable -> La5
                o.l0.k.g$c r13 = r13.f403i     // Catch: java.lang.Throwable -> La5
                r13.u()     // Catch: java.lang.Throwable -> La5
                monitor-exit(r3)     // Catch: java.lang.Throwable -> La5
                int r13 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
                if (r13 == 0) goto L90
                r10.d(r11)
                return r11
            L90:
                if (r2 != 0) goto L93
                return r6
            L93:
                throw r2
            L94:
                java.io.IOException r11 = new java.io.IOException     // Catch: java.lang.Throwable -> L9c
                java.lang.String r12 = "stream closed"
                r11.<init>(r12)     // Catch: java.lang.Throwable -> L9c
                throw r11     // Catch: java.lang.Throwable -> L9c
            L9c:
                r11 = move-exception
                o.l0.k.g r12 = o.l0.k.g.this     // Catch: java.lang.Throwable -> La5
                o.l0.k.g$c r12 = r12.f403i     // Catch: java.lang.Throwable -> La5
                r12.u()     // Catch: java.lang.Throwable -> La5
                throw r11     // Catch: java.lang.Throwable -> La5
            La5:
                r11 = move-exception
                monitor-exit(r3)     // Catch: java.lang.Throwable -> La5
                throw r11
            La8:
                java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "byteCount < 0: "
                r0.append(r1)
                r0.append(r12)
                java.lang.String r12 = r0.toString()
                r11.<init>(r12)
                throw r11
            */
            throw new UnsupportedOperationException("Method not decompiled: o.l0.k.g.b.b(p.c, long):long");
        }

        public void c(p.e eVar, long j2) {
            boolean z;
            boolean z2;
            boolean z3;
            long j3;
            while (j2 > 0) {
                synchronized (g.this) {
                    z = this.f407f;
                    z2 = true;
                    z3 = this.b.e0() + j2 > this.c;
                }
                if (z3) {
                    eVar.skip(j2);
                    g.this.f(ErrorCode.FLOW_CONTROL_ERROR);
                    return;
                }
                if (z) {
                    eVar.skip(j2);
                    return;
                }
                long b = eVar.b(this.a, j2);
                if (b != -1) {
                    j2 -= b;
                    synchronized (g.this) {
                        if (this.e) {
                            j3 = this.a.e0();
                            this.a.c();
                        } else {
                            if (this.b.e0() != 0) {
                                z2 = false;
                            }
                            this.b.v(this.a);
                            if (z2) {
                                g.this.notifyAll();
                            }
                            j3 = 0;
                        }
                    }
                    if (j3 > 0) {
                        d(j3);
                    }
                } else {
                    throw new EOFException();
                }
            }
        }

        @Override // p.r, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            long e0;
            synchronized (g.this) {
                this.e = true;
                e0 = this.b.e0();
                this.b.c();
                g.this.notifyAll();
            }
            if (e0 > 0) {
                d(e0);
            }
            g.this.b();
        }

        public final void d(long j2) {
            g.this.d.k0(j2);
        }

        @Override // p.r
        public s e() {
            return g.this.f403i;
        }
    }

    /* compiled from: Http2Stream.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class c extends p.a {
        public c() {
        }

        @Override // p.a
        public IOException o(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException(RtspHeaders.Values.TIMEOUT);
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // p.a
        public void t() {
            g.this.f(ErrorCode.CANCEL);
            g.this.d.g0();
        }

        public void u() {
            if (n()) {
                throw o(null);
            }
        }
    }

    public g(int i2, d dVar, boolean z, boolean z2, @Nullable y yVar) {
        ArrayDeque arrayDeque = new ArrayDeque();
        this.e = arrayDeque;
        this.f403i = new c();
        this.f404j = new c();
        Objects.requireNonNull(dVar, "connection == null");
        this.c = i2;
        this.d = dVar;
        this.b = dVar.f391t.d();
        b bVar = new b(dVar.f390s.d());
        this.f401g = bVar;
        a aVar = new a();
        this.f402h = aVar;
        bVar.f407f = z2;
        aVar.d = z;
        if (yVar != null) {
            arrayDeque.add(yVar);
        }
        if (j() && yVar != null) {
            throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
        }
        if (!j() && yVar == null) {
            throw new IllegalStateException("remotely-initiated streams should have headers");
        }
    }

    public void a(long j2) {
        this.b += j2;
        if (j2 > 0) {
            notifyAll();
        }
    }

    public void b() {
        boolean z;
        boolean k2;
        synchronized (this) {
            b bVar = this.f401g;
            if (!bVar.f407f && bVar.e) {
                a aVar = this.f402h;
                if (aVar.d || aVar.c) {
                    z = true;
                    k2 = k();
                }
            }
            z = false;
            k2 = k();
        }
        if (z) {
            d(ErrorCode.CANCEL, null);
        } else {
            if (k2) {
                return;
            }
            this.d.f0(this.c);
        }
    }

    public void c() {
        a aVar = this.f402h;
        if (!aVar.c) {
            if (!aVar.d) {
                if (this.f405k != null) {
                    IOException iOException = this.f406l;
                    if (iOException == null) {
                        throw new StreamResetException(this.f405k);
                    }
                    throw iOException;
                }
                return;
            }
            throw new IOException("stream finished");
        }
        throw new IOException("stream closed");
    }

    public void d(ErrorCode errorCode, @Nullable IOException iOException) {
        if (e(errorCode, iOException)) {
            this.d.o0(this.c, errorCode);
        }
    }

    public final boolean e(ErrorCode errorCode, @Nullable IOException iOException) {
        synchronized (this) {
            if (this.f405k != null) {
                return false;
            }
            if (this.f401g.f407f && this.f402h.d) {
                return false;
            }
            this.f405k = errorCode;
            this.f406l = iOException;
            notifyAll();
            this.d.f0(this.c);
            return true;
        }
    }

    public void f(ErrorCode errorCode) {
        if (e(errorCode, null)) {
            this.d.p0(this.c, errorCode);
        }
    }

    public int g() {
        return this.c;
    }

    public q h() {
        synchronized (this) {
            if (!this.f400f && !j()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.f402h;
    }

    public r i() {
        return this.f401g;
    }

    public boolean j() {
        return this.d.a == ((this.c & 1) == 1);
    }

    public synchronized boolean k() {
        if (this.f405k != null) {
            return false;
        }
        b bVar = this.f401g;
        if (bVar.f407f || bVar.e) {
            a aVar = this.f402h;
            if (aVar.d || aVar.c) {
                if (this.f400f) {
                    return false;
                }
            }
        }
        return true;
    }

    public s l() {
        return this.f403i;
    }

    public void m(p.e eVar, int i2) {
        this.f401g.c(eVar, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0018 A[Catch: all -> 0x002e, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0009, B:9:0x0018, B:10:0x001c, B:11:0x0023, B:18:0x000f), top: B:2:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void n(o.y r3, boolean r4) {
        /*
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.f400f     // Catch: java.lang.Throwable -> L2e
            r1 = 1
            if (r0 == 0) goto Lf
            if (r4 != 0) goto L9
            goto Lf
        L9:
            o.l0.k.g$b r0 = r2.f401g     // Catch: java.lang.Throwable -> L2e
            o.l0.k.g.b.a(r0, r3)     // Catch: java.lang.Throwable -> L2e
            goto L16
        Lf:
            r2.f400f = r1     // Catch: java.lang.Throwable -> L2e
            java.util.Deque<o.y> r0 = r2.e     // Catch: java.lang.Throwable -> L2e
            r0.add(r3)     // Catch: java.lang.Throwable -> L2e
        L16:
            if (r4 == 0) goto L1c
            o.l0.k.g$b r3 = r2.f401g     // Catch: java.lang.Throwable -> L2e
            r3.f407f = r1     // Catch: java.lang.Throwable -> L2e
        L1c:
            boolean r3 = r2.k()     // Catch: java.lang.Throwable -> L2e
            r2.notifyAll()     // Catch: java.lang.Throwable -> L2e
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2e
            if (r3 != 0) goto L2d
            o.l0.k.d r3 = r2.d
            int r4 = r2.c
            r3.f0(r4)
        L2d:
            return
        L2e:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2e
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: o.l0.k.g.n(o.y, boolean):void");
    }

    public synchronized void o(ErrorCode errorCode) {
        if (this.f405k == null) {
            this.f405k = errorCode;
            notifyAll();
        }
    }

    public synchronized y p() {
        this.f403i.k();
        while (this.e.isEmpty() && this.f405k == null) {
            try {
                q();
            } catch (Throwable th) {
                this.f403i.u();
                throw th;
            }
        }
        this.f403i.u();
        if (!this.e.isEmpty()) {
        } else {
            IOException iOException = this.f406l;
            if (iOException != null) {
                throw iOException;
            }
            throw new StreamResetException(this.f405k);
        }
        return this.e.removeFirst();
    }

    public void q() {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    public s r() {
        return this.f404j;
    }
}
