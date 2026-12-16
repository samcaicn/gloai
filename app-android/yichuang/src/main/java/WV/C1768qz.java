package WV;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.qz, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1768qz extends FutureTask implements InterfaceFutureC1704pz {
    public final C0452Rl a;

    /* JADX WARN: Type inference failed for: r1v1, types: [WV.Rl, java.lang.Object] */
    public C1768qz(Callable callable) {
        super(callable);
        this.a = new Object();
    }

    @Override // WV.InterfaceFutureC1704pz
    public final void a(Runnable runnable, Executor executor) {
        C0452Rl c0452Rl = this.a;
        synchronized (c0452Rl) {
            try {
                if (!c0452Rl.b) {
                    c0452Rl.a = new C0426Ql(runnable, executor, c0452Rl.a);
                    return;
                }
                try {
                    executor.execute(runnable);
                } catch (Exception unused) {
                    C0452Rl.c.getClass();
                    String.valueOf(runnable);
                    String.valueOf(executor);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.FutureTask
    public final void done() {
        C0452Rl c0452Rl = this.a;
        synchronized (c0452Rl) {
            try {
                if (c0452Rl.b) {
                    return;
                }
                c0452Rl.b = true;
                C0426Ql c0426Ql = c0452Rl.a;
                C0426Ql c0426Ql2 = null;
                c0452Rl.a = null;
                while (c0426Ql != null) {
                    C0426Ql c0426Ql3 = c0426Ql.c;
                    c0426Ql.c = c0426Ql2;
                    c0426Ql2 = c0426Ql;
                    c0426Ql = c0426Ql3;
                }
                while (c0426Ql2 != null) {
                    Runnable runnable = c0426Ql2.a;
                    Executor executor = c0426Ql2.b;
                    try {
                        executor.execute(runnable);
                    } catch (Exception unused) {
                        C0452Rl.c.getClass();
                        String.valueOf(runnable);
                        String.valueOf(executor);
                    }
                    c0426Ql2 = c0426Ql2.c;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.FutureTask, java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        long nanos = timeUnit.toNanos(j);
        if (nanos <= 2147483647999999999L) {
            return super.get(j, timeUnit);
        }
        return super.get(Math.min(nanos, 2147483647999999999L), TimeUnit.NANOSECONDS);
    }
}
