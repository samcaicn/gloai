package WV;

import android.os.Looper;
import com.google.android.gms.location.LocationRequest;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Nw, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0359Nw extends AbstractC0406Pr {
    public static final D2 l = new D2("LocationServices.API", new Object(), new Object());

    /* JADX WARN: Type inference failed for: r0v2, types: [WV.FK, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [WV.IK, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object, WV.Jw] */
    public final ET d(LocationRequest locationRequest, C0570Vz c0570Vz, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
        }
        C2023uz c2023uz = new C2023uz(looper, c0570Vz, C0570Vz.class.getSimpleName());
        C0333Mw c0333Mw = new C0333Mw(this, c2023uz, new Object());
        C0282Kw c0282Kw = new C0282Kw(c0333Mw, locationRequest);
        ?? obj = new Object();
        ?? obj2 = new Object();
        obj.a = c0282Kw;
        obj.b = c0333Mw;
        obj.c = c2023uz;
        obj.d = 2436;
        C1895sz c1895sz = c2023uz.c;
        C2023uz c2023uz2 = obj.c;
        int i = obj.d;
        GK gk = new GK(obj, c2023uz2, i);
        HK hk = new HK(obj, c1895sz);
        C1895sz c1895sz2 = c2023uz2.c;
        C1055fs c1055fs = this.k;
        c1055fs.getClass();
        C2183xT c2183xT = new C2183xT();
        c1055fs.c(c2183xT, i, this);
        G2 g2 = new G2(new EK(gk, hk, obj2), c2183xT);
        HandlerC0710aW handlerC0710aW = c1055fs.m;
        handlerC0710aW.sendMessage(handlerC0710aW.obtainMessage(8, new PJ(g2, c1055fs.i.get(), this)));
        return c2183xT.a;
    }
}
