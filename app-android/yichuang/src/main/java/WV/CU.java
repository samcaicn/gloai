package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class CU {
    public static final VS a = new VS("NO_THREAD_ELEMENTS");

    public static final void a(InterfaceC2005uh interfaceC2005uh, Object obj) {
        if (obj != a) {
            if (obj instanceof FU) {
                FU fu = (FU) obj;
                InterfaceC2312zU[] interfaceC2312zUArr = fu.b;
                int length = interfaceC2312zUArr.length - 1;
                if (length < 0) {
                    return;
                }
                InterfaceC2312zU interfaceC2312zU = interfaceC2312zUArr[length];
                Object obj2 = fu.a[length];
                throw null;
            }
            AU.a(interfaceC2005uh.b(null, BU.d));
            throw null;
        }
    }

    public static final Object b(InterfaceC2005uh interfaceC2005uh, Object obj) {
        if (obj == null) {
            obj = interfaceC2005uh.b(0, BU.c);
        }
        if (obj == 0) {
            return a;
        }
        if (obj instanceof Integer) {
            return interfaceC2005uh.b(new FU(interfaceC2005uh, ((Number) obj).intValue()), BU.e);
        }
        throw new ClassCastException();
    }
}
