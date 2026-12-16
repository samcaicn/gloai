package WV;

import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.pJ, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1662pJ {
    public final Object a;
    public final C1470mJ b;
    public final InterfaceC1598oJ c;
    public final C1534nJ d = new C1534nJ(this);

    public C1662pJ(C1470mJ c1470mJ, Object obj, InterfaceC1598oJ interfaceC1598oJ, boolean z) {
        this.b = c1470mJ;
        this.a = obj;
        this.c = interfaceC1598oJ;
        if (z) {
            ArrayList e = c1470mJ.e();
            int size = e.size();
            int i = 0;
            while (i < size) {
                Object obj2 = e.get(i);
                i++;
                this.c.a(this.b, this.a, obj2);
            }
        }
        c1470mJ.a.b(this.d);
    }
}
