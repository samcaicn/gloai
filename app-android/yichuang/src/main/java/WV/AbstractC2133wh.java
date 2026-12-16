package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.wh, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC2133wh {
    public static final InterfaceC2005uh a(InterfaceC0111Eh interfaceC0111Eh, InterfaceC2005uh interfaceC2005uh) {
        InterfaceC2005uh k;
        InterfaceC2005uh e = interfaceC0111Eh.e();
        Boolean bool = Boolean.FALSE;
        C2069vh c2069vh = C2069vh.d;
        boolean booleanValue = ((Boolean) e.b(bool, c2069vh)).booleanValue();
        boolean booleanValue2 = ((Boolean) interfaceC2005uh.b(bool, c2069vh)).booleanValue();
        if (!booleanValue && !booleanValue2) {
            k = e.k(interfaceC2005uh);
        } else {
            C2265yl c2265yl = C2265yl.a;
            InterfaceC2005uh interfaceC2005uh2 = (InterfaceC2005uh) e.b(c2265yl, new C2069vh(2, 2));
            Object obj = interfaceC2005uh;
            if (booleanValue2) {
                obj = interfaceC2005uh.b(c2265yl, C2069vh.c);
            }
            k = interfaceC2005uh2.k((InterfaceC2005uh) obj);
        }
        C0449Ri c0449Ri = AbstractC0918dk.a;
        if (k != c0449Ri && k.i(C0850ch.a) == null) {
            return k.k(c0449Ri);
        }
        return k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [WV.US] */
    /* JADX WARN: Type inference failed for: r1v1, types: [WV.Hh] */
    /* JADX WARN: Type inference failed for: r1v2, types: [WV.Hh] */
    public static final void b(US us, InterfaceC2005uh interfaceC2005uh) {
        if (us == 0 || interfaceC2005uh.i(HW.a) == null) {
            return;
        }
        do {
            us = us.c();
        } while (us != 0);
    }
}
