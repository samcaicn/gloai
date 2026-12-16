package WV;

import android.os.Handler;
import android.os.Looper;
import java.io.Closeable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.jQ, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC1285jQ implements Runnable, Closeable {
    public LV a;
    public LV b;
    public final boolean c;
    public boolean d;
    public boolean e;
    public final boolean f;

    public RunnableC1285jQ(LV lv, boolean z) {
        this.f = false;
        this.a = lv;
        this.b = lv;
        Thread currentThread = Thread.currentThread();
        if (KU.b == null) {
            KU.b = Looper.getMainLooper().getThread();
        }
        this.c = currentThread == KU.b;
        this.f = z;
    }

    public final void a(com.google.common.util.concurrent.m mVar) {
        if (!this.d) {
            if (!this.e) {
                this.e = true;
                this.a.getClass();
                mVar.a(this, EnumC0295Lj.a);
                return;
            }
            throw new IllegalStateException("Signal is already attached to future");
        }
        throw new IllegalStateException("Span was already closed. Did you attach it to a future after calling Tracer.endSpan()?");
    }

    public final void b() {
        this.d = true;
        LV lv = this.a;
        if (this.c && !this.e) {
            Thread.currentThread();
            if (KU.b == null) {
                KU.b = Looper.getMainLooper().getThread();
            }
            Thread thread = KU.b;
        }
        lv.getClass();
        this.a = null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        LV lv = this.b;
        try {
            this.b = null;
            if (!this.e) {
                if (!this.d) {
                    b();
                } else {
                    throw new IllegalStateException("Span was already closed!");
                }
            }
            if (lv != null) {
                ((E) lv).close();
            }
            if (this.f) {
                JP jp = JP.f;
                GU a = AbstractC1375kq.a();
                a.getClass();
                AbstractC1375kq.b(a, jp);
            }
        } catch (Throwable th) {
            if (lv != null) {
                try {
                    ((E) lv).close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.lang.Runnable] */
    @Override // java.lang.Runnable
    public final void run() {
        if (!this.d && this.e) {
            b();
            return;
        }
        ?? obj = new Object();
        if (KU.c == null) {
            synchronized (KU.a) {
                try {
                    if (KU.c == null) {
                        KU.c = new Handler(Looper.getMainLooper());
                    }
                } finally {
                }
            }
        }
        KU.c.post(obj);
    }
}
