package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.vW, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC2058vW {
    public static void a(InterfaceC0172Gq interfaceC0172Gq) {
        if (b(2, interfaceC0172Gq)) {
            return;
        }
        c(interfaceC0172Gq, "kotlin.jvm.functions.Function2");
        throw null;
    }

    public static boolean b(int i, Object obj) {
        int i2;
        if (obj instanceof InterfaceC0068Cq) {
            if (obj instanceof InterfaceC0405Pq) {
                i2 = ((InterfaceC0405Pq) obj).b();
            } else if (obj instanceof InterfaceC1759qq) {
                i2 = 0;
            } else if (obj instanceof InterfaceC1886sq) {
                i2 = 1;
            } else if (obj instanceof InterfaceC0172Gq) {
                i2 = 2;
            } else {
                i2 = -1;
            }
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static void c(Object obj, String str) {
        String name;
        if (obj == null) {
            name = "null";
        } else {
            name = obj.getClass().getName();
        }
        ClassCastException classCastException = new ClassCastException(AbstractC1960u.b(name, " cannot be cast to ", str));
        AbstractC1190hx.b(classCastException, AbstractC2058vW.class.getName());
        throw classCastException;
    }
}
