package WV;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.pc, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1681pc implements InterfaceFutureC1704pz {
    public final WeakReference a;
    public final C1617oc b = new C1617oc(this);

    public C1681pc(C1553nc c1553nc) {
        this.a = new WeakReference(c1553nc);
    }

    @Override // WV.InterfaceFutureC1704pz
    public final void a(Runnable runnable, Executor executor) {
        this.b.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        C1553nc c1553nc = (C1553nc) this.a.get();
        boolean cancel = this.b.cancel(z);
        if (cancel && c1553nc != null) {
            c1553nc.a = null;
            c1553nc.b = null;
            c1553nc.c.i(null);
        }
        return cancel;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.b.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.b.a instanceof C2088w;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.b.isDone();
    }

    public final String toString() {
        return this.b.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.b.get(j, timeUnit);
    }
}
