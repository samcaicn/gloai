package WV;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class H extends com.google.common.util.concurrent.p implements Runnable {
    public static final /* synthetic */ int g = 0;
    public InterfaceFutureC1704pz e;
    public Object f;

    public H(InterfaceFutureC1704pz interfaceFutureC1704pz, Object obj) {
        this.e = interfaceFutureC1704pz;
        this.f = obj;
    }

    @Override // com.google.common.util.concurrent.m
    public final void k() {
        r(this.e);
        this.e = null;
        this.f = null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        InterfaceFutureC1704pz interfaceFutureC1704pz = this.e;
        Object obj = this.f;
        boolean isCancelled = isCancelled();
        boolean z2 = true;
        if (interfaceFutureC1704pz == null) {
            z = true;
        } else {
            z = false;
        }
        boolean z3 = isCancelled | z;
        if (obj != null) {
            z2 = false;
        }
        if (z3 | z2) {
            return;
        }
        this.e = null;
        if (interfaceFutureC1704pz.isCancelled()) {
            w(interfaceFutureC1704pz);
            return;
        }
        try {
            interfaceFutureC1704pz.isDone();
            try {
                Object y = y(obj, KW.a(interfaceFutureC1704pz));
                this.f = null;
                z(y);
            } catch (Throwable th) {
                try {
                    if (th instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    }
                    v(th);
                } finally {
                    this.f = null;
                }
            }
        } catch (Error e) {
            v(e);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e2) {
            v(e2.getCause());
        } catch (Exception e3) {
            v(e3);
        }
    }

    @Override // com.google.common.util.concurrent.m
    public final String s() {
        String str;
        InterfaceFutureC1704pz interfaceFutureC1704pz = this.e;
        Object obj = this.f;
        String s = super.s();
        if (interfaceFutureC1704pz != null) {
            str = AbstractC1915tH.a("inputFuture=[", String.valueOf(interfaceFutureC1704pz), "], ");
        } else {
            str = "";
        }
        if (obj != null) {
            return str + "function=[" + String.valueOf(obj) + "]";
        }
        if (s != null) {
            return AbstractC1960u.a(str, s);
        }
        return null;
    }

    public abstract Object y(Object obj, Object obj2);

    public abstract void z(Object obj);
}
