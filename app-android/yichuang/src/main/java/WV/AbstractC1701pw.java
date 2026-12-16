package WV;

import org.chromium.mojo.system.impl.CoreImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.pw, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1701pw {
    /* JADX WARN: Type inference failed for: r0v2, types: [WV.RL, WV.tR] */
    /* JADX WARN: Type inference failed for: r1v2, types: [WV.tR, WV.NL] */
    /* JADX WARN: Type inference failed for: r1v6, types: [WV.OJ, WV.tR] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, WV.QL, WV.LW] */
    public static boolean a(CoreImpl coreImpl, AbstractC1509mw abstractC1509mw, CO co, InterfaceC0820cD interfaceC0820cD) {
        NC b = co.b();
        C0008Ai[] c0008AiArr = NL.c;
        C0294Li b2 = AbstractC2283z1.b(b);
        try {
            b2.c(NL.c);
            ?? abstractC1925tR = new AbstractC1925tR(24);
            abstractC1925tR.b = ML.b(b2);
            b2.a();
            ?? abstractC1925tR2 = new AbstractC1925tR(24);
            ?? obj = new Object();
            abstractC1925tR2.b = obj;
            if (abstractC1925tR.b.a == 0) {
                ?? abstractC1925tR3 = new AbstractC1925tR(16);
                obj.a = 0;
                obj.b = abstractC1925tR3;
                OJ oj = abstractC1925tR2.b.b;
                abstractC1509mw.getClass();
                oj.b = 0;
            } else {
                abstractC1925tR2.b = null;
            }
            return interfaceC0820cD.R(abstractC1925tR2.c(coreImpl, new PC(-1, 2, co.d.d)));
        } catch (Throwable th) {
            b2.a();
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [WV.PL, WV.tR] */
    public static boolean b(AbstractC1509mw abstractC1509mw, CO co) {
        NC b = co.b();
        C0008Ai[] c0008AiArr = PL.c;
        C0294Li b2 = AbstractC2283z1.b(b);
        try {
            b2.c(PL.c);
            ?? abstractC1925tR = new AbstractC1925tR(24);
            abstractC1925tR.b = OL.b(b2);
            b2.a();
            OL ol = abstractC1925tR.b;
            if (ol.a == 0) {
                int i = ol.b.b;
                abstractC1509mw.getClass();
                if (i <= 0) {
                    return true;
                }
                return false;
            }
            return false;
        } catch (Throwable th) {
            b2.a();
            throw th;
        }
    }
}
