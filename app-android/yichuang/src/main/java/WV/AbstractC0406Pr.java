package WV;

import android.content.AttributionSource;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import java.util.Collections;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Pr, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0406Pr {
    public final Context a;
    public final String b;
    public final C1902t4 c;
    public final D2 d;
    public final InterfaceC2284z2 e;
    public final R2 f;
    public final Looper g;
    public final int h;
    public final C1120gs i;
    public final L2 j;
    public final C1055fs k;

    public AbstractC0406Pr(Context context, D2 d2, InterfaceC2284z2 interfaceC2284z2, C0380Or c0380Or) {
        String str;
        AttributionSource attributionSource;
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        int i = Build.VERSION.SDK_INT;
        C1902t4 c1902t4 = null;
        if (i >= 30 && i >= 30) {
            str = AbstractC0551Vg.a(context);
        } else {
            str = null;
        }
        this.b = str;
        if (i >= 31) {
            attributionSource = context.getAttributionSource();
            c1902t4 = new C1902t4(attributionSource);
        }
        this.c = c1902t4;
        this.d = d2;
        this.e = interfaceC2284z2;
        this.g = c0380Or.b;
        this.f = new R2(d2, interfaceC2284z2, str);
        this.i = new C1120gs(this);
        C1055fs a = C1055fs.a(applicationContext);
        this.k = a;
        this.h = a.h.getAndIncrement();
        this.j = c0380Or.a;
        HandlerC0710aW handlerC0710aW = a.m;
        handlerC0710aW.sendMessage(handlerC0710aW.obtainMessage(7, this));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, WV.Je] */
    public final C0238Je a() {
        ?? obj = new Object();
        if (obj.a == null) {
            obj.a = new C0682a4(0);
        }
        obj.a.addAll(Collections.EMPTY_SET);
        Context context = this.a;
        obj.c = context.getClass().getName();
        obj.b = context.getPackageName();
        return obj;
    }

    public final ET b(int i, C1927tT c1927tT) {
        C2183xT c2183xT = new C2183xT();
        C1055fs c1055fs = this.k;
        c1055fs.getClass();
        c1055fs.c(c2183xT, c1927tT.c, this);
        H2 h2 = new H2(i, c1927tT, c2183xT, this.j);
        HandlerC0710aW handlerC0710aW = c1055fs.m;
        handlerC0710aW.sendMessage(handlerC0710aW.obtainMessage(4, new PJ(h2, c1055fs.i.get(), this)));
        return c2183xT.a;
    }

    public final ET c(C1895sz c1895sz, int i) {
        C1055fs c1055fs = this.k;
        c1055fs.getClass();
        C2183xT c2183xT = new C2183xT();
        c1055fs.c(c2183xT, i, this);
        G2 g2 = new G2(c1895sz, c2183xT);
        HandlerC0710aW handlerC0710aW = c1055fs.m;
        handlerC0710aW.sendMessage(handlerC0710aW.obtainMessage(13, new PJ(g2, c1055fs.i.get(), this)));
        return c2183xT.a;
    }
}
