package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.ix, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1253ix {
    public static InterfaceC0786bh a(InterfaceC0786bh interfaceC0786bh) {
        US us;
        InterfaceC0786bh interfaceC0786bh2;
        if (interfaceC0786bh instanceof US) {
            us = (US) interfaceC0786bh;
        } else {
            us = null;
        }
        if (us != null && (interfaceC0786bh = us.c) == null) {
            InterfaceC0915dh interfaceC0915dh = (InterfaceC0915dh) us.b.i(C0850ch.a);
            if (interfaceC0915dh != null) {
                interfaceC0786bh2 = new C0658Zj((AbstractC2197xh) interfaceC0915dh, us);
            } else {
                interfaceC0786bh2 = us;
            }
            us.c = interfaceC0786bh2;
            return interfaceC0786bh2;
        }
        return interfaceC0786bh;
    }
}
