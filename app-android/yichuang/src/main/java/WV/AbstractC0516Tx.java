package WV;

/* renamed from: WV.Tx, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0516Tx {
    /* JADX WARN: Type inference failed for: r2v0, types: [WV.sq, WV.Qq] */
    public static InterfaceC1497mk a(InterfaceC0438Qx interfaceC0438Qx, boolean z, AbstractC0568Vx abstractC0568Vx, int i) {
        boolean z2 = false;
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = true;
        }
        if (interfaceC0438Qx instanceof C0672Zx) {
            return ((C0672Zx) interfaceC0438Qx).z(z, z2, abstractC0568Vx);
        }
        ?? abstractC0431Qq = new AbstractC0431Qq(1, abstractC0568Vx, InterfaceC0230Iw.class, "invoke", "invoke(Ljava/lang/Throwable;)V");
        C0672Zx c0672Zx = (C0672Zx) interfaceC0438Qx;
        c0672Zx.getClass();
        return c0672Zx.z(z, z2, new C0204Hw(abstractC0431Qq));
    }
}
