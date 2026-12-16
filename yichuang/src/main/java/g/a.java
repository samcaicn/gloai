package g;

import com.ss.ttm.player.C;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* compiled from: AsyncTimeout.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a extends t {
    private static final long a;

    @Nullable
    static a b;

    /* renamed from: d, reason: collision with root package name */
    private static final long f1617d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f1618e;

    /* renamed from: f, reason: collision with root package name */
    @Nullable
    private a f1619f;

    /* renamed from: g, reason: collision with root package name */
    private long f1620g;

    public void a() {
    }

    static {
        long millis = TimeUnit.SECONDS.toMillis(60L);
        a = millis;
        f1617d = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    public final void c() {
        if (this.f1618e) {
            throw new IllegalStateException("Unbalanced enter/exit");
        }
        long Z_ = Z_();
        boolean aa_ = aa_();
        if (Z_ != 0 || aa_) {
            this.f1618e = true;
            a(this, Z_, aa_);
        }
    }

    private static synchronized void a(a aVar, long j, boolean z) {
        synchronized (a.class) {
            if (b == null) {
                b = new a();
                new C0073a().start();
            }
            long nanoTime = System.nanoTime();
            if (j != 0 && z) {
                aVar.f1620g = Math.min(j, aVar.d() - nanoTime) + nanoTime;
            } else if (j != 0) {
                aVar.f1620g = j + nanoTime;
            } else if (z) {
                aVar.f1620g = aVar.d();
            } else {
                throw new AssertionError();
            }
            long b2 = aVar.b(nanoTime);
            a aVar2 = b;
            while (true) {
                a aVar3 = aVar2.f1619f;
                if (aVar3 == null || b2 < aVar3.b(nanoTime)) {
                    break;
                } else {
                    aVar2 = aVar2.f1619f;
                }
            }
            aVar.f1619f = aVar2.f1619f;
            aVar2.f1619f = aVar;
            if (aVar2 == b) {
                a.class.notify();
            }
        }
    }

    public final boolean Y_() {
        if (!this.f1618e) {
            return false;
        }
        this.f1618e = false;
        return a(this);
    }

    private static synchronized boolean a(a aVar) {
        synchronized (a.class) {
            a aVar2 = b;
            while (aVar2 != null) {
                a aVar3 = aVar2.f1619f;
                if (aVar3 == aVar) {
                    aVar2.f1619f = aVar.f1619f;
                    aVar.f1619f = null;
                    return false;
                }
                aVar2 = aVar3;
            }
            return true;
        }
    }

    private long b(long j) {
        return this.f1620g - j;
    }

    public final r a(r rVar) {
        return new r(this, (r) ZeusTransformUtils.wrapperContextForParams(rVar, r.class, "com.byted.broadcast.lite")) { // from class: g.a.1
            final /* synthetic */ r a;
            final /* synthetic */ a b;

            {
                r rVar2 = (r) ZeusTransformUtils.wrapperContextForParams(r4, r.class, "com.byted.broadcast.lite");
                this.b = this;
                this.a = rVar2;
            }

            @Override // g.r
            public void a_(c cVar, long j) throws IOException {
                u.a(cVar.b, 0L, j);
                while (true) {
                    long j2 = 0;
                    if (j <= 0) {
                        return;
                    }
                    o oVar = cVar.a;
                    while (true) {
                        if (j2 >= 65536) {
                            break;
                        }
                        j2 += oVar.c - oVar.b;
                        if (j2 >= j) {
                            j2 = j;
                            break;
                        }
                        oVar = oVar.f1632f;
                    }
                    this.b.c();
                    try {
                        try {
                            this.a.a_(cVar, j2);
                            j -= j2;
                            this.b.a(true);
                        } catch (IOException e2) {
                            throw this.b.b(e2);
                        }
                    } catch (Throwable th) {
                        this.b.a(false);
                        throw th;
                    }
                }
            }

            @Override // g.r, java.io.Flushable
            public void flush() throws IOException {
                this.b.c();
                try {
                    try {
                        this.a.flush();
                        this.b.a(true);
                    } catch (IOException e2) {
                        throw this.b.b(e2);
                    }
                } catch (Throwable th) {
                    this.b.a(false);
                    throw th;
                }
            }

            @Override // g.r, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                this.b.c();
                try {
                    try {
                        this.a.close();
                        this.b.a(true);
                    } catch (IOException e2) {
                        throw this.b.b(e2);
                    }
                } catch (Throwable th) {
                    this.b.a(false);
                    throw th;
                }
            }

            @Override // g.r
            public t a() {
                return this.b;
            }

            public String toString() {
                return "AsyncTimeout.sink(" + this.a + ")";
            }
        };
    }

    public final s a(s sVar) {
        return new s(this, (s) ZeusTransformUtils.wrapperContextForParams(sVar, s.class, "com.byted.broadcast.lite")) { // from class: g.a.2
            final /* synthetic */ s a;
            final /* synthetic */ a b;

            {
                s sVar2 = (s) ZeusTransformUtils.wrapperContextForParams(r4, s.class, "com.byted.broadcast.lite");
                this.b = this;
                this.a = sVar2;
            }

            @Override // g.s
            public long a(c cVar, long j) throws IOException {
                this.b.c();
                try {
                    try {
                        long a2 = this.a.a(cVar, j);
                        this.b.a(true);
                        return a2;
                    } catch (IOException e2) {
                        throw this.b.b(e2);
                    }
                } catch (Throwable th) {
                    this.b.a(false);
                    throw th;
                }
            }

            @Override // g.s, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                try {
                    try {
                        this.a.close();
                        this.b.a(true);
                    } catch (IOException e2) {
                        throw this.b.b(e2);
                    }
                } catch (Throwable th) {
                    this.b.a(false);
                    throw th;
                }
            }

            @Override // g.s
            public t a() {
                return this.b;
            }

            public String toString() {
                return "AsyncTimeout.source(" + this.a + ")";
            }
        };
    }

    final void a(boolean z) throws IOException {
        if (Y_() && z) {
            throw a((IOException) null);
        }
    }

    final IOException b(IOException iOException) throws IOException {
        return !Y_() ? iOException : a(iOException);
    }

    public IOException a(@Nullable IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AsyncTimeout.java */
    /* renamed from: g.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class C0073a extends Thread {
        C0073a() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0015, code lost:
        
            r1.a();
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
                java.lang.Class<g.a> r0 = g.a.class
                monitor-enter(r0)     // Catch: java.lang.InterruptedException -> L0
                g.a r1 = g.a.e()     // Catch: java.lang.Throwable -> L19
                if (r1 != 0) goto Lb
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                goto L0
            Lb:
                g.a r2 = g.a.b     // Catch: java.lang.Throwable -> L19
                if (r1 != r2) goto L14
                r1 = 0
                g.a.b = r1     // Catch: java.lang.Throwable -> L19
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                return
            L14:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                r1.a()     // Catch: java.lang.InterruptedException -> L0
                goto L0
            L19:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                throw r1     // Catch: java.lang.InterruptedException -> L0
            */
            throw new UnsupportedOperationException("Method not decompiled: g.a.C0073a.run():void");
        }
    }

    @Nullable
    static a e() throws InterruptedException {
        a aVar = b.f1619f;
        if (aVar == null) {
            long nanoTime = System.nanoTime();
            a.class.wait(a);
            if (b.f1619f != null || System.nanoTime() - nanoTime < f1617d) {
                return null;
            }
            return b;
        }
        long b2 = aVar.b(System.nanoTime());
        if (b2 > 0) {
            long j = b2 / C.MICROS_PER_SECOND;
            a.class.wait(j, (int) (b2 - (C.MICROS_PER_SECOND * j)));
            return null;
        }
        b.f1619f = aVar.f1619f;
        aVar.f1619f = null;
        return aVar;
    }
}
