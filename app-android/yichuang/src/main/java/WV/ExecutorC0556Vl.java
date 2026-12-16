package WV;

import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Vl, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ExecutorC0556Vl extends AtomicReference implements Executor, Runnable {
    public static final /* synthetic */ int e = 0;
    public C0608Xl a;
    public Executor b;
    public Runnable c;
    public Thread d;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        if (get() == EnumC0530Ul.b) {
            this.b = null;
            this.a = null;
            return;
        }
        this.d = Thread.currentThread();
        try {
            C0608Xl c0608Xl = this.a;
            Objects.requireNonNull(c0608Xl);
            C0582Wl c0582Wl = c0608Xl.b;
            if (c0582Wl.a == this.d) {
                this.a = null;
                c0582Wl.b = runnable;
                Executor executor = this.b;
                Objects.requireNonNull(executor);
                c0582Wl.c = executor;
                this.b = null;
            } else {
                Executor executor2 = this.b;
                Objects.requireNonNull(executor2);
                this.b = null;
                this.c = runnable;
                executor2.execute(this);
            }
            this.d = null;
        } catch (Throwable th) {
            this.d = null;
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [WV.Wl, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        Executor executor;
        Thread currentThread = Thread.currentThread();
        if (currentThread != this.d) {
            Runnable runnable = this.c;
            Objects.requireNonNull(runnable);
            this.c = null;
            runnable.run();
            return;
        }
        ?? obj = new Object();
        obj.a = currentThread;
        C0608Xl c0608Xl = this.a;
        Objects.requireNonNull(c0608Xl);
        c0608Xl.b = obj;
        this.a = null;
        try {
            Runnable runnable2 = this.c;
            Objects.requireNonNull(runnable2);
            this.c = null;
            runnable2.run();
            while (true) {
                Runnable runnable3 = obj.b;
                if (runnable3 == null || (executor = obj.c) == null) {
                    break;
                }
                obj.b = null;
                obj.c = null;
                executor.execute(runnable3);
            }
        } finally {
            obj.a = null;
        }
    }
}
