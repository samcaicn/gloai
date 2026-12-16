package WV;

import android.os.Looper;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class MT {
    public static Object a(ET et) {
        boolean z;
        TimeUnit timeUnit = TimeUnit.MINUTES;
        synchronized (et.a) {
            z = et.c;
        }
        if (z) {
            return b(et);
        }
        LT lt = new LT();
        AT at = CT.b;
        et.e(at, lt);
        et.c(at, lt);
        et.b.a(new C2106wG(at, lt));
        et.g();
        if (lt.a.await(1L, timeUnit)) {
            return b(et);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    public static Object b(ET et) {
        if (et.j()) {
            return et.i();
        }
        if (et.d) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(et.h());
    }

    public static ET c(ET et, long j, TimeUnit timeUnit) {
        final C0028Bc c0028Bc = new C0028Bc();
        final C2183xT c2183xT = new C2183xT(c0028Bc);
        final HandlerC0710aW handlerC0710aW = new HandlerC0710aW(Looper.getMainLooper());
        handlerC0710aW.postDelayed(new Runnable() { // from class: WV.JT
            @Override // java.lang.Runnable
            public final void run() {
                C2183xT.this.c(new TimeoutException());
            }
        }, timeUnit.toMillis(j));
        AG ag = new AG() { // from class: WV.KT
            @Override // WV.AG
            public final void a(ET et2) {
                HandlerC0710aW handlerC0710aW2 = HandlerC0710aW.this;
                C2183xT c2183xT2 = c2183xT;
                C0028Bc c0028Bc2 = c0028Bc;
                handlerC0710aW2.removeCallbacksAndMessages(null);
                if (et2.j()) {
                    c2183xT2.a.n(et2.i());
                } else {
                    if (et2.d) {
                        c0028Bc2.a.n(null);
                        return;
                    }
                    Exception h = et2.h();
                    Objects.requireNonNull(h);
                    c2183xT2.c(h);
                }
            }
        };
        et.getClass();
        et.a(CT.a, ag);
        return c2183xT.a;
    }
}
