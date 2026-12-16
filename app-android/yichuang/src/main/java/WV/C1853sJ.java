package WV;

import java.util.ArrayList;
import java.util.concurrent.ExecutorService;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.sJ, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1853sJ implements InterfaceC0940e4 {
    public final LK a;
    public final ExecutorService b;

    public C1853sJ(LK lk, ExecutorService executorService) {
        this.a = lk;
        this.b = executorService;
    }

    @Override // WV.InterfaceC0940e4
    public final InterfaceFutureC1704pz apply(Object obj) {
        final I10 i10 = (I10) obj;
        LK lk = this.a;
        int i = lk.d;
        ArrayList arrayList = new ArrayList(i);
        C0047Bv listIterator = lk.listIterator(0);
        if (!listIterator.hasNext()) {
            final UV b = VV.b(new C1726qJ(this, arrayList, i));
            EnumC0295Lj enumC0295Lj = EnumC0295Lj.a;
            C1917tJ c1917tJ = i10.a;
            c1917tJ.i.getClass();
            F d = AbstractC0587Wq.d(AbstractC0587Wq.c(c1917tJ.f.a()), VV.b(new InterfaceC0940e4() { // from class: WV.H10
                @Override // WV.InterfaceC0940e4
                public final InterfaceFutureC1704pz apply(Object obj2) {
                    GP gp = I10.this.a.c;
                    UV uv = b;
                    EnumC0295Lj enumC0295Lj2 = EnumC0295Lj.a;
                    return gp.i.a(VV.a(new DP(gp, gp.a(), uv, enumC0295Lj2)), enumC0295Lj2);
                }
            }), enumC0295Lj);
            Object obj2 = new Object();
            int i2 = H.g;
            H h = new H(d, obj2);
            d.a(h, enumC0295Lj);
            return AbstractC0587Wq.d(h, VV.b(new C1726qJ(this, i, arrayList)), enumC0295Lj);
        }
        listIterator.next().getClass();
        throw new ClassCastException();
    }
}
