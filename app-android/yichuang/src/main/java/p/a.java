package p;

import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* compiled from: AsyncTimeout.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class a extends s {

    /* renamed from: h, reason: collision with root package name */
    public static final long f456h;

    /* renamed from: i, reason: collision with root package name */
    public static final long f457i;

    /* renamed from: j, reason: collision with root package name */
    @Nullable
    public static a f458j;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    @Nullable
    public a f459f;

    /* renamed from: g, reason: collision with root package name */
    public long f460g;

    /* compiled from: AsyncTimeout.java */
    /* renamed from: p.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class C0042a implements q {
        public final /* synthetic */ q a;

        public C0042a(q qVar) {
            this.a = qVar;
        }

        @Override // p.q, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            a.this.k();
            try {
                try {
                    this.a.close();
                    a.this.m(true);
                } catch (IOException e) {
                    throw a.this.l(e);
                }
            } catch (Throwable th) {
                a.this.m(false);
                throw th;
            }
        }

        @Override // p.q
        public s e() {
            return a.this;
        }

        @Override // p.q, java.io.Flushable
        public void flush() {
            a.this.k();
            try {
                try {
                    this.a.flush();
                    a.this.m(true);
                } catch (IOException e) {
                    throw a.this.l(e);
                }
            } catch (Throwable th) {
                a.this.m(false);
                throw th;
            }
        }

        @Override // p.q
        public void t(p.c cVar, long j2) {
            t.b(cVar.b, 0L, j2);
            while (true) {
                long j3 = 0;
                if (j2 <= 0) {
                    return;
                }
                o oVar = cVar.a;
                while (true) {
                    if (j3 >= 65536) {
                        break;
                    }
                    j3 += oVar.c - oVar.b;
                    if (j3 >= j2) {
                        j3 = j2;
                        break;
                    }
                    oVar = oVar.f462f;
                }
                a.this.k();
                try {
                    try {
                        this.a.t(cVar, j3);
                        j2 -= j3;
                        a.this.m(true);
                    } catch (IOException e) {
                        throw a.this.l(e);
                    }
                } catch (Throwable th) {
                    a.this.m(false);
                    throw th;
                }
            }
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.a + ")";
        }
    }

    /* compiled from: AsyncTimeout.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class b implements r {
        public final /* synthetic */ r a;

        public b(r rVar) {
            this.a = rVar;
        }

        @Override // p.r
        public long b(p.c cVar, long j2) {
            a.this.k();
            try {
                try {
                    long b = this.a.b(cVar, j2);
                    a.this.m(true);
                    return b;
                } catch (IOException e) {
                    throw a.this.l(e);
                }
            } catch (Throwable th) {
                a.this.m(false);
                throw th;
            }
        }

        @Override // p.r, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            a.this.k();
            try {
                try {
                    this.a.close();
                    a.this.m(true);
                } catch (IOException e) {
                    throw a.this.l(e);
                }
            } catch (Throwable th) {
                a.this.m(false);
                throw th;
            }
        }

        @Override // p.r
        public s e() {
            return a.this;
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.a + ")";
        }
    }

    /* compiled from: AsyncTimeout.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public static final class c extends Thread {
        public c() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0015, code lost:
        
            r1.t();
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                r3 = this;
            L0:
                java.lang.Class<p.a> r0 = p.a.class
                monitor-enter(r0)     // Catch: java.lang.InterruptedException -> L0
                p.a r1 = p.a.i()     // Catch: java.lang.Throwable -> L19
                if (r1 != 0) goto Lb
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                goto L0
            Lb:
                p.a r2 = p.a.f458j     // Catch: java.lang.Throwable -> L19
                if (r1 != r2) goto L14
                r1 = 0
                p.a.f458j = r1     // Catch: java.lang.Throwable -> L19
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                return
            L14:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                r1.t()     // Catch: java.lang.InterruptedException -> L0
                goto L0
            L19:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                throw r1     // Catch: java.lang.InterruptedException -> L0
            */
            throw new UnsupportedOperationException("Method not decompiled: p.a.c.run():void");
        }
    }

    static {
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f456h = millis;
        f457i = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    @Nullable
    public static a i() {
        a aVar = f458j.f459f;
        if (aVar == null) {
            long nanoTime = System.nanoTime();
            a.class.wait(f456h);
            if (f458j.f459f != null || System.nanoTime() - nanoTime < f457i) {
                return null;
            }
            return f458j;
        }
        long p2 = aVar.p(System.nanoTime());
        if (p2 > 0) {
            long j2 = p2 / 1000000;
            a.class.wait(j2, (int) (p2 - (1000000 * j2)));
            return null;
        }
        f458j.f459f = aVar.f459f;
        aVar.f459f = null;
        return aVar;
    }

    public static synchronized boolean j(a aVar) {
        synchronized (a.class) {
            a aVar2 = f458j;
            while (aVar2 != null) {
                a aVar3 = aVar2.f459f;
                if (aVar3 == aVar) {
                    aVar2.f459f = aVar.f459f;
                    aVar.f459f = null;
                    return false;
                }
                aVar2 = aVar3;
            }
            return true;
        }
    }

    public static synchronized void q(a aVar, long j2, boolean z) {
        synchronized (a.class) {
            if (f458j == null) {
                f458j = new a();
                new c().start();
            }
            long nanoTime = System.nanoTime();
            if (j2 != 0 && z) {
                aVar.f460g = Math.min(j2, aVar.c() - nanoTime) + nanoTime;
            } else if (j2 != 0) {
                aVar.f460g = j2 + nanoTime;
            } else if (z) {
                aVar.f460g = aVar.c();
            } else {
                throw new AssertionError();
            }
            long p2 = aVar.p(nanoTime);
            a aVar2 = f458j;
            while (true) {
                a aVar3 = aVar2.f459f;
                if (aVar3 == null || p2 < aVar3.p(nanoTime)) {
                    break;
                } else {
                    aVar2 = aVar2.f459f;
                }
            }
            aVar.f459f = aVar2.f459f;
            aVar2.f459f = aVar;
            if (aVar2 == f458j) {
                a.class.notify();
            }
        }
    }

    public final void k() {
        if (!this.e) {
            long h2 = h();
            boolean e = e();
            if (h2 != 0 || e) {
                this.e = true;
                q(this, h2, e);
                return;
            }
            return;
        }
        throw new IllegalStateException("Unbalanced enter/exit");
    }

    public final IOException l(IOException iOException) {
        return !n() ? iOException : o(iOException);
    }

    public final void m(boolean z) {
        if (n() && z) {
            throw o(null);
        }
    }

    public final boolean n() {
        if (!this.e) {
            return false;
        }
        this.e = false;
        return j(this);
    }

    public IOException o(@Nullable IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException(RtspHeaders.Values.TIMEOUT);
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public final long p(long j2) {
        return this.f460g - j2;
    }

    public final q r(q qVar) {
        return new C0042a(qVar);
    }

    public final r s(r rVar) {
        return new b(rVar);
    }

    public void t() {
    }
}
