package o;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RealCall.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class f0 implements j {
    public final e0 a;
    public o.l0.h.j b;
    public final g0 c;
    public final boolean d;
    public boolean e;

    /* compiled from: RealCall.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public final class a extends o.l0.d {
        public final k b;
        public volatile AtomicInteger c;

        public a(k kVar) {
            super("OkHttp %s", f0.this.f());
            this.c = new AtomicInteger(0);
            this.b = kVar;
        }

        @Override // o.l0.d
        public void k() {
            Throwable th;
            boolean z;
            IOException e;
            f0.this.b.p();
            try {
                try {
                    z = true;
                    try {
                        this.b.a(f0.this, f0.this.d());
                    } catch (IOException e2) {
                        e = e2;
                        if (z) {
                            o.l0.m.f.l().t(4, "Callback failure for " + f0.this.g(), e);
                        } else {
                            this.b.b(f0.this, e);
                        }
                        f0.this.a.j().f(this);
                    } catch (Throwable th2) {
                        th = th2;
                        f0.this.cancel();
                        if (!z) {
                            IOException iOException = new IOException("canceled due to " + th);
                            iOException.addSuppressed(th);
                            this.b.b(f0.this, iOException);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    f0.this.a.j().f(this);
                    throw th3;
                }
            } catch (IOException e3) {
                e = e3;
                z = false;
            } catch (Throwable th4) {
                th = th4;
                z = false;
            }
            f0.this.a.j().f(this);
        }

        public AtomicInteger l() {
            return this.c;
        }

        public void m(ExecutorService executorService) {
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e);
                    f0.this.b.l(interruptedIOException);
                    this.b.b(f0.this, interruptedIOException);
                    f0.this.a.j().f(this);
                }
            } catch (Throwable th) {
                f0.this.a.j().f(this);
                throw th;
            }
        }

        public f0 n() {
            return f0.this;
        }

        public String o() {
            return f0.this.c.j().m();
        }

        public void p(a aVar) {
            this.c = aVar.c;
        }
    }

    public f0(e0 e0Var, g0 g0Var, boolean z) {
        this.a = e0Var;
        this.c = g0Var;
        this.d = z;
    }

    public static f0 e(e0 e0Var, g0 g0Var, boolean z) {
        f0 f0Var = new f0(e0Var, g0Var, z);
        f0Var.b = new o.l0.h.j(e0Var, f0Var);
        return f0Var;
    }

    @Override // o.j
    public g0 S() {
        return this.c;
    }

    @Override // o.j
    public boolean T() {
        return this.b.i();
    }

    @Override // o.j
    public void U(k kVar) {
        synchronized (this) {
            if (!this.e) {
                this.e = true;
            } else {
                throw new IllegalStateException("Already Executed");
            }
        }
        this.b.b();
        this.a.j().a(new a(kVar));
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public f0 clone() {
        return e(this.a, this.c, this.d);
    }

    @Override // o.j
    public void cancel() {
        this.b.d();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public o.i0 d() {
        /*
            r11 = this;
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            o.e0 r0 = r11.a
            java.util.List r0 = r0.p()
            r1.addAll(r0)
            o.l0.i.j r0 = new o.l0.i.j
            o.e0 r2 = r11.a
            r0.<init>(r2)
            r1.add(r0)
            o.l0.i.a r0 = new o.l0.i.a
            o.e0 r2 = r11.a
            o.r r2 = r2.i()
            r0.<init>(r2)
            r1.add(r0)
            o.l0.g.a r0 = new o.l0.g.a
            o.e0 r2 = r11.a
            o.l0.g.f r2 = r2.q()
            r0.<init>(r2)
            r1.add(r0)
            o.l0.h.b r0 = new o.l0.h.b
            o.e0 r2 = r11.a
            r0.<init>(r2)
            r1.add(r0)
            boolean r0 = r11.d
            if (r0 != 0) goto L4b
            o.e0 r0 = r11.a
            java.util.List r0 = r0.r()
            r1.addAll(r0)
        L4b:
            o.l0.i.b r0 = new o.l0.i.b
            boolean r2 = r11.d
            r0.<init>(r2)
            r1.add(r0)
            o.l0.i.g r10 = new o.l0.i.g
            o.l0.h.j r2 = r11.b
            r3 = 0
            r4 = 0
            o.g0 r5 = r11.c
            o.e0 r0 = r11.a
            int r7 = r0.f()
            o.e0 r0 = r11.a
            int r8 = r0.y()
            o.e0 r0 = r11.a
            int r9 = r0.C()
            r0 = r10
            r6 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r0 = 0
            r1 = 0
            o.g0 r2 = r11.c     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            o.i0 r2 = r10.c(r2)     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            o.l0.h.j r3 = r11.b     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            boolean r3 = r3.i()     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            if (r3 != 0) goto L8a
            o.l0.h.j r0 = r11.b
            r0.l(r1)
            return r2
        L8a:
            o.l0.e.f(r2)     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            java.io.IOException r2 = new java.io.IOException     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            java.lang.String r3 = "Canceled"
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
            throw r2     // Catch: java.lang.Throwable -> L95 java.io.IOException -> L97
        L95:
            r2 = move-exception
            goto La3
        L97:
            r0 = move-exception
            r2 = 1
            o.l0.h.j r3 = r11.b     // Catch: java.lang.Throwable -> La0
            java.io.IOException r0 = r3.l(r0)     // Catch: java.lang.Throwable -> La0
            throw r0     // Catch: java.lang.Throwable -> La0
        La0:
            r0 = move-exception
            r2 = r0
            r0 = 1
        La3:
            if (r0 != 0) goto Laa
            o.l0.h.j r0 = r11.b
            r0.l(r1)
        Laa:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: o.f0.d():o.i0");
    }

    @Override // o.j
    public i0 execute() {
        synchronized (this) {
            if (!this.e) {
                this.e = true;
            } else {
                throw new IllegalStateException("Already Executed");
            }
        }
        this.b.p();
        this.b.b();
        try {
            this.a.j().b(this);
            return d();
        } finally {
            this.a.j().g(this);
        }
    }

    public String f() {
        return this.c.j().B();
    }

    public String g() {
        StringBuilder sb = new StringBuilder();
        sb.append(T() ? "canceled " : "");
        sb.append(this.d ? "web socket" : "call");
        sb.append(" to ");
        sb.append(f());
        return sb.toString();
    }
}
