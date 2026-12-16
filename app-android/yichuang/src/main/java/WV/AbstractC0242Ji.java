package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ji, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0242Ji {
    public static final String a(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final String b(InterfaceC0786bh interfaceC0786bh) {
        Object c2303zL;
        if (interfaceC0786bh instanceof C0658Zj) {
            return interfaceC0786bh.toString();
        }
        try {
            c2303zL = interfaceC0786bh + '@' + a(interfaceC0786bh);
        } catch (Throwable th) {
            c2303zL = new C2303zL(th);
        }
        if (AL.a(c2303zL) != null) {
            c2303zL = interfaceC0786bh.getClass().getName() + '@' + a(interfaceC0786bh);
        }
        return (String) c2303zL;
    }
}
