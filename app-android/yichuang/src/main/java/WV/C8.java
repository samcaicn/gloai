package WV;

import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C8 implements EW {
    public final B8 a;
    public final Object b;
    public InterfaceC1250iu c;
    public final ArrayList d;
    public final A8 e;
    public boolean f;

    /* JADX WARN: Type inference failed for: r0v0, types: [WV.B8, java.lang.Object] */
    public C8() {
        ?? obj = new Object();
        this.b = new Object();
        this.d = new ArrayList();
        this.e = new A8(this);
        this.a = obj;
    }

    @Override // WV.EW
    public final void a(int i, int i2, int i3, int i4, String str) {
        C1376kr c1376kr = new C1376kr(C1975uD.n);
        if (!c1376kr.b.k()) {
            c1376kr.f();
        }
        C1975uD c1975uD = (C1975uD) c1376kr.b;
        c1975uD.getClass();
        c1975uD.f = AbstractC1911tD.a(3);
        if (!c1376kr.b.k()) {
            c1376kr.f();
        }
        C1975uD c1975uD2 = (C1975uD) c1376kr.b;
        c1975uD2.getClass();
        str.getClass();
        c1975uD2.g = str;
        if (!c1376kr.b.k()) {
            c1376kr.f();
        }
        AbstractC1823rr abstractC1823rr = c1376kr.b;
        ((C1975uD) abstractC1823rr).h = i;
        if (!abstractC1823rr.k()) {
            c1376kr.f();
        }
        AbstractC1823rr abstractC1823rr2 = c1376kr.b;
        ((C1975uD) abstractC1823rr2).i = i2;
        if (!abstractC1823rr2.k()) {
            c1376kr.f();
        }
        AbstractC1823rr abstractC1823rr3 = c1376kr.b;
        ((C1975uD) abstractC1823rr3).j = i3;
        if (!abstractC1823rr3.k()) {
            c1376kr.f();
        }
        ((C1975uD) c1376kr.b).k = i4;
        g((C1975uD) c1376kr.c());
    }

    @Override // WV.EW
    public final void b(String str, boolean z) {
        C1376kr c1376kr = new C1376kr(C1975uD.n);
        if (!c1376kr.b.k()) {
            c1376kr.f();
        }
        C1975uD c1975uD = (C1975uD) c1376kr.b;
        c1975uD.getClass();
        c1975uD.f = AbstractC1911tD.a(1);
        if (!c1376kr.b.k()) {
            c1376kr.f();
        }
        C1975uD c1975uD2 = (C1975uD) c1376kr.b;
        c1975uD2.getClass();
        str.getClass();
        c1975uD2.g = str;
        if (!c1376kr.b.k()) {
            c1376kr.f();
        }
        ((C1975uD) c1376kr.b).h = z ? 1 : 0;
        g((C1975uD) c1376kr.c());
    }

    @Override // WV.EW
    public final void c(int i, int i2, int i3, int i4, String str) {
        C1376kr c1376kr = new C1376kr(C1975uD.n);
        if (!c1376kr.b.k()) {
            c1376kr.f();
        }
        C1975uD c1975uD = (C1975uD) c1376kr.b;
        c1975uD.getClass();
        c1975uD.f = AbstractC1911tD.a(2);
        if (!c1376kr.b.k()) {
            c1376kr.f();
        }
        C1975uD c1975uD2 = (C1975uD) c1376kr.b;
        c1975uD2.getClass();
        str.getClass();
        c1975uD2.g = str;
        if (!c1376kr.b.k()) {
            c1376kr.f();
        }
        AbstractC1823rr abstractC1823rr = c1376kr.b;
        ((C1975uD) abstractC1823rr).h = i;
        if (!abstractC1823rr.k()) {
            c1376kr.f();
        }
        AbstractC1823rr abstractC1823rr2 = c1376kr.b;
        ((C1975uD) abstractC1823rr2).i = i2;
        if (!abstractC1823rr2.k()) {
            c1376kr.f();
        }
        AbstractC1823rr abstractC1823rr3 = c1376kr.b;
        ((C1975uD) abstractC1823rr3).j = i3;
        if (!abstractC1823rr3.k()) {
            c1376kr.f();
        }
        ((C1975uD) c1376kr.b).k = i4;
        g((C1975uD) c1376kr.c());
    }

    @Override // WV.EW
    public final void d(long j, String str) {
        C1376kr c1376kr = new C1376kr(C1975uD.n);
        if (!c1376kr.b.k()) {
            c1376kr.f();
        }
        C1975uD c1975uD = (C1975uD) c1376kr.b;
        c1975uD.getClass();
        c1975uD.f = AbstractC1911tD.a(5);
        if (!c1376kr.b.k()) {
            c1376kr.f();
        }
        C1975uD c1975uD2 = (C1975uD) c1376kr.b;
        c1975uD2.getClass();
        str.getClass();
        c1975uD2.g = str;
        if (!c1376kr.b.k()) {
            c1376kr.f();
        }
        ((C1975uD) c1376kr.b).m = j;
        g((C1975uD) c1376kr.c());
    }

    @Override // WV.EW
    public final void e(int i, String str) {
        C1376kr c1376kr = new C1376kr(C1975uD.n);
        if (!c1376kr.b.k()) {
            c1376kr.f();
        }
        C1975uD c1975uD = (C1975uD) c1376kr.b;
        c1975uD.getClass();
        c1975uD.f = AbstractC1911tD.a(4);
        if (!c1376kr.b.k()) {
            c1376kr.f();
        }
        C1975uD c1975uD2 = (C1975uD) c1376kr.b;
        c1975uD2.getClass();
        str.getClass();
        c1975uD2.g = str;
        if (!c1376kr.b.k()) {
            c1376kr.f();
        }
        ((C1975uD) c1376kr.b).h = i;
        g((C1975uD) c1376kr.c());
    }

    public final void f() {
        if (!this.f) {
            Context context = AbstractC0721ah.a;
            Intent intent = new Intent();
            this.a.getClass();
            intent.setClassName(context, "org.chromium.android_webview.services.MetricsBridgeService");
            boolean a = BO.a(context, intent, this.e);
            this.f = a;
            if (!a) {
                Log.w("cr_AwNonembedUmaRecord", "Could not bind to MetricsBridgeService ".concat(String.valueOf(intent)));
            }
        }
    }

    public final void g(C1975uD c1975uD) {
        this.a.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        C1376kr c1376kr = new C1376kr(C1847sD.f);
        if (!c1376kr.b.k()) {
            c1376kr.f();
        }
        ((C1847sD) c1376kr.b).e = currentTimeMillis;
        C1847sD c1847sD = (C1847sD) c1376kr.c();
        C1376kr c1376kr2 = new C1376kr(C1975uD.n);
        c1376kr2.g(c1975uD);
        if (!c1376kr2.b.k()) {
            c1376kr2.f();
        }
        C1975uD c1975uD2 = (C1975uD) c1376kr2.b;
        c1975uD2.getClass();
        c1975uD2.l = c1847sD;
        c1975uD2.e |= 1;
        C1975uD c1975uD3 = (C1975uD) c1376kr2.c();
        synchronized (this.b) {
            try {
                if (this.c != null) {
                    h(c1975uD3);
                    return;
                }
                f();
                if (this.d.size() < 512) {
                    this.d.add(c1975uD3);
                } else {
                    Log.w("cr_AwNonembedUmaRecord", "Number of pending records has reached max capacity, dropping record");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void h(C1975uD c1975uD) {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            this.c.k(c1975uD.b());
        } catch (RemoteException e) {
            Log.e("cr_AwNonembedUmaRecord", "Remote Exception calling IMetricsBridgeService#recordMetrics", e);
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }
}
