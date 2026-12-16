package WV;

import java.util.ArrayList;
import java.util.concurrent.Executor;
import org.chromium.mojo.system.MojoException;
import org.chromium.mojo.system.impl.CoreImpl;
import org.chromium.mojo.system.impl.WatcherImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Zl, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ExecutorC0660Zl implements Executor, XY {
    public final ZC a;
    public final ZC b;
    public final ArrayList c;
    public final Object d;
    public final WatcherImpl e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [org.chromium.mojo.system.impl.WatcherImpl, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, WV.VC] */
    public ExecutorC0660Zl(CoreImpl coreImpl) {
        coreImpl.getClass();
        ?? obj = new Object();
        obj.a = J.N.JO(8, obj);
        this.e = obj;
        this.d = new Object();
        ?? obj2 = new Object();
        obj2.a = UC.c;
        C1596oH a = coreImpl.a(obj2);
        ZC zc = (ZC) a.a;
        this.b = zc;
        this.a = (ZC) a.b;
        this.c = new ArrayList();
        obj.a(zc, C1366kh.c, this);
    }

    @Override // WV.XY
    public final void a(int i) {
        Runnable runnable;
        if (i == 0) {
            try {
                ZC zc = this.b;
                WC wc = WC.c;
                if (zc.G().a == 0) {
                    synchronized (this.d) {
                        runnable = (Runnable) this.c.remove(0);
                    }
                    runnable.run();
                    return;
                }
            } catch (MojoException unused) {
            }
        }
        synchronized (this.d) {
            this.a.close();
            this.c.clear();
        }
        WatcherImpl watcherImpl = this.e;
        long j = watcherImpl.a;
        if (j != 0) {
            watcherImpl.b = null;
            J.N.VJO(132, j, watcherImpl);
        }
        WatcherImpl watcherImpl2 = this.e;
        long j2 = watcherImpl2.a;
        if (j2 != 0) {
            J.N.VJO(133, j2, watcherImpl2);
            watcherImpl2.a = 0L;
        }
        this.b.close();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        synchronized (this.d) {
            try {
                if (this.a.d()) {
                    this.c.add(runnable);
                    ZC zc = this.a;
                    ThreadLocal threadLocal = AbstractC0726am.a;
                    YC yc = YC.c;
                    zc.D(null, null);
                } else {
                    throw new IllegalStateException("Trying to execute an action on a closed executor.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
