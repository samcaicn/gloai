package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.dz, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0932dz {
    public static InterfaceC0126Ew a(long j, Object obj) {
        int i;
        InterfaceC0126Ew interfaceC0126Ew = (InterfaceC0126Ew) ZW.c.j(j, obj);
        if (!((AbstractC1896t) interfaceC0126Ew).a) {
            int size = interfaceC0126Ew.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size * 2;
            }
            InterfaceC0126Ew a = interfaceC0126Ew.a(i);
            ZW.k(obj, j, a);
            return a;
        }
        return interfaceC0126Ew;
    }
}
