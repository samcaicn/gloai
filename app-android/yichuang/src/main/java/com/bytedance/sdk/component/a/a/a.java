package com.bytedance.sdk.component.a.a;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* compiled from: AsyncTimeout.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a extends t {
    static a a;
    private static final long b;
    private static final long d;
    private boolean e;
    private a f;
    private long g;

    public void R_() {
    }

    static {
        long millis = TimeUnit.SECONDS.toMillis(60L);
        b = millis;
        d = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    public final void a() {
        if (this.e) {
            throw new IllegalStateException("Unbalanced enter/exit");
        }
        long S_ = S_();
        boolean c = c();
        if (S_ != 0 || c) {
            this.e = true;
            a(this, S_, c);
        }
    }

    private static synchronized void a(a aVar, long j, boolean z) {
        synchronized (a.class) {
            if (a == null) {
                a = new a();
                C0085a c0085a = new C0085a();
                c0085a.setName("tt_pangle_thread_watch_dog");
                try {
                    c0085a.start();
                } catch (Throwable unused) {
                }
            }
            long nanoTime = System.nanoTime();
            if (j != 0 && z) {
                aVar.g = Math.min(j, aVar.T_() - nanoTime) + nanoTime;
            } else if (j != 0) {
                aVar.g = j + nanoTime;
            } else if (z) {
                aVar.g = aVar.T_();
            } else {
                throw new AssertionError();
            }
            long b2 = aVar.b(nanoTime);
            a aVar2 = a;
            while (true) {
                a aVar3 = aVar2.f;
                if (aVar3 == null || b2 < aVar3.b(nanoTime)) {
                    break;
                } else {
                    aVar2 = aVar2.f;
                }
            }
            aVar.f = aVar2.f;
            aVar2.f = aVar;
            if (aVar2 == a) {
                a.class.notify();
            }
        }
    }

    public final boolean b() {
        if (!this.e) {
            return false;
        }
        this.e = false;
        return a(this);
    }

    private static synchronized boolean a(a aVar) {
        synchronized (a.class) {
            a aVar2 = a;
            while (aVar2 != null) {
                a aVar3 = aVar2.f;
                if (aVar3 == aVar) {
                    aVar2.f = aVar.f;
                    aVar.f = null;
                    return false;
                }
                aVar2 = aVar3;
            }
            return true;
        }
    }

    private long b(long j) {
        return this.g - j;
    }

    public final r a(r rVar) {
        return new r(this, (r) ZeusTransformUtils.wrapperContextForParams(rVar, r.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) { // from class: com.bytedance.sdk.component.a.a.a.1
            final /* synthetic */ r a;
            final /* synthetic */ a b;

            {
                r rVar2 = (r) ZeusTransformUtils.wrapperContextForParams(r4, r.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.b = this;
                this.a = rVar2;
            }

            @Override // com.bytedance.sdk.component.a.a.r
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
                        oVar = oVar.f;
                    }
                    this.b.a();
                    try {
                        try {
                            this.a.a_(cVar, j2);
                            j -= j2;
                            this.b.a(true);
                        } catch (IOException e) {
                            throw this.b.a(e);
                        }
                    } catch (Throwable th) {
                        this.b.a(false);
                        throw th;
                    }
                }
            }

            @Override // com.bytedance.sdk.component.a.a.r, java.io.Flushable
            public void flush() throws IOException {
                this.b.a();
                try {
                    try {
                        this.a.flush();
                        this.b.a(true);
                    } catch (IOException e) {
                        throw this.b.a(e);
                    }
                } catch (Throwable th) {
                    this.b.a(false);
                    throw th;
                }
            }

            @Override // com.bytedance.sdk.component.a.a.r, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                this.b.a();
                try {
                    try {
                        this.a.close();
                        this.b.a(true);
                    } catch (IOException e) {
                        throw this.b.a(e);
                    }
                } catch (Throwable th) {
                    this.b.a(false);
                    throw th;
                }
            }

            @Override // com.bytedance.sdk.component.a.a.r
            public t a() {
                return this.b;
            }

            public String toString() {
                return "AsyncTimeout.sink(" + this.a + ")";
            }
        };
    }

    public final s a(s sVar) {
        return new s(this, (s) ZeusTransformUtils.wrapperContextForParams(sVar, s.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) { // from class: com.bytedance.sdk.component.a.a.a.2
            final /* synthetic */ s a;
            final /* synthetic */ a b;

            {
                s sVar2 = (s) ZeusTransformUtils.wrapperContextForParams(r4, s.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.b = this;
                this.a = sVar2;
            }

            @Override // com.bytedance.sdk.component.a.a.s
            public long a(c cVar, long j) throws IOException {
                this.b.a();
                try {
                    try {
                        long a2 = this.a.a(cVar, j);
                        this.b.a(true);
                        return a2;
                    } catch (IOException e) {
                        throw this.b.a(e);
                    }
                } catch (Throwable th) {
                    this.b.a(false);
                    throw th;
                }
            }

            @Override // com.bytedance.sdk.component.a.a.s, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                this.b.a();
                try {
                    try {
                        this.a.close();
                        this.b.a(true);
                    } catch (IOException e) {
                        throw this.b.a(e);
                    }
                } catch (Throwable th) {
                    this.b.a(false);
                    throw th;
                }
            }

            @Override // com.bytedance.sdk.component.a.a.s
            public t a() {
                return this.b;
            }

            public String toString() {
                return "AsyncTimeout.source(" + this.a + ")";
            }
        };
    }

    final void a(boolean z) throws IOException {
        if (b() && z) {
            throw b((IOException) null);
        }
    }

    final IOException a(IOException iOException) throws IOException {
        return !b() ? iOException : b(iOException);
    }

    public IOException b(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AsyncTimeout.java */
    /* renamed from: com.bytedance.sdk.component.a.a.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class C0085a extends Thread {
        C0085a() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0015, code lost:
        
            r1.R_();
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
                java.lang.Class<com.bytedance.sdk.component.a.a.a> r0 = com.bytedance.sdk.component.a.a.a.class
                monitor-enter(r0)     // Catch: java.lang.InterruptedException -> L0
                com.bytedance.sdk.component.a.a.a r1 = com.bytedance.sdk.component.a.a.a.d()     // Catch: java.lang.Throwable -> L19
                if (r1 != 0) goto Lb
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                goto L0
            Lb:
                com.bytedance.sdk.component.a.a.a r2 = com.bytedance.sdk.component.a.a.a.a     // Catch: java.lang.Throwable -> L19
                if (r1 != r2) goto L14
                r1 = 0
                com.bytedance.sdk.component.a.a.a.a = r1     // Catch: java.lang.Throwable -> L19
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                return
            L14:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                r1.R_()     // Catch: java.lang.InterruptedException -> L0
                goto L0
            L19:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                throw r1     // Catch: java.lang.InterruptedException -> L0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.a.a.a.C0085a.run():void");
        }
    }

    static a d() throws InterruptedException {
        a aVar = a.f;
        if (aVar == null) {
            long nanoTime = System.nanoTime();
            a.class.wait(b);
            if (a.f != null || System.nanoTime() - nanoTime < d) {
                return null;
            }
            return a;
        }
        long b2 = aVar.b(System.nanoTime());
        if (b2 > 0) {
            long j = b2 / 1000000;
            a.class.wait(j, (int) (b2 - (1000000 * j)));
            return null;
        }
        a.f = aVar.f;
        aVar.f = null;
        return aVar;
    }
}
