package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.qh, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class C1750qh implements InterfaceC0172Gq {
    @Override // WV.InterfaceC0172Gq
    public final Object e(Object obj, Object obj2) {
        InterfaceC1877sh interfaceC1877sh = (InterfaceC1877sh) obj2;
        InterfaceC2005uh h = ((InterfaceC2005uh) obj).h(interfaceC1877sh.getKey());
        C2265yl c2265yl = C2265yl.a;
        if (h == c2265yl) {
            return interfaceC1877sh;
        }
        C0850ch c0850ch = C0850ch.a;
        InterfaceC0915dh interfaceC0915dh = (InterfaceC0915dh) h.i(c0850ch);
        if (interfaceC0915dh == null) {
            return new C0057Cf(h, interfaceC1877sh);
        }
        InterfaceC2005uh h2 = h.h(c0850ch);
        if (h2 == c2265yl) {
            return new C0057Cf(interfaceC1877sh, interfaceC0915dh);
        }
        return new C0057Cf(new C0057Cf(h2, interfaceC1877sh), interfaceC0915dh);
    }
}
