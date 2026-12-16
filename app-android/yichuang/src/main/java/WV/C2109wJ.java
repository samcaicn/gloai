package WV;

import java.util.concurrent.ConcurrentHashMap;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.wJ, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2109wJ {
    public static final C2109wJ c = new C2109wJ();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final C1077gB a = new C1077gB();

    public final InterfaceC1154hN a(Class cls) {
        C1049fm c1049fm;
        InterfaceC1154hN C;
        AbstractC0152Fw.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        InterfaceC1154hN interfaceC1154hN = (InterfaceC1154hN) concurrentHashMap.get(cls);
        if (interfaceC1154hN == null) {
            C1077gB c1077gB = this.a;
            c1077gB.getClass();
            OW ow = AbstractC1219iN.a;
            AbstractC1823rr.class.isAssignableFrom(cls);
            C1216iK b = c1077gB.a.b(cls);
            if ((b.d & 2) == 2) {
                OW ow2 = AbstractC1219iN.a;
                C1049fm c1049fm2 = AbstractC1114gm.a;
                C = new C1014fD(ow2, b.a);
            } else {
                YE ye = ZE.a;
                C0932dz c0932dz = AbstractC0997ez.a;
                OW ow3 = AbstractC1219iN.a;
                if (AbstractC2244yQ.c(b.a()) != 1) {
                    c1049fm = AbstractC1114gm.a;
                } else {
                    c1049fm = null;
                }
                C1049fm c1049fm3 = c1049fm;
                C1781rB c1781rB = AbstractC1845sB.a;
                int[] iArr = C0949eD.p;
                if (b instanceof C1216iK) {
                    C = C0949eD.C(b, ye, c0932dz, ow3, c1049fm3, c1781rB);
                } else {
                    b.getClass();
                    throw new ClassCastException();
                }
            }
            InterfaceC1154hN interfaceC1154hN2 = (InterfaceC1154hN) concurrentHashMap.putIfAbsent(cls, C);
            if (interfaceC1154hN2 != null) {
                return interfaceC1154hN2;
            }
            return C;
        }
        return interfaceC1154hN;
    }

    public final InterfaceC1154hN b(Object obj) {
        return a(obj.getClass());
    }
}
