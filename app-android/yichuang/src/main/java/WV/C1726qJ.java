package WV;

import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.qJ, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class C1726qJ implements InterfaceC0940e4 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ C1853sJ b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ C1726qJ(C1853sJ c1853sJ, int i, ArrayList arrayList) {
        this.b = c1853sJ;
        this.c = i;
        this.d = arrayList;
    }

    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object, java.util.concurrent.Callable] */
    @Override // WV.InterfaceC0940e4
    public final InterfaceFutureC1704pz apply(Object obj) {
        switch (this.a) {
            case 0:
                final RC rc = (RC) obj;
                final C1853sJ c1853sJ = this.b;
                c1853sJ.getClass();
                final ArrayList arrayList = this.d;
                AbstractC0125Ev k = AbstractC0125Ev.k(arrayList);
                final int i = this.c;
                TV a = VV.a(new InterfaceC0876d4() { // from class: WV.rJ
                    @Override // WV.InterfaceC0876d4
                    public final InterfaceFutureC1704pz call() {
                        C1853sJ c1853sJ2 = C1853sJ.this;
                        c1853sJ2.getClass();
                        C2147wv b = AbstractC0587Wq.b(rc);
                        for (int i2 = 0; i2 < i; i2++) {
                            if (((Boolean) AbstractC0587Wq.a((Future) arrayList.get(i2))).booleanValue()) {
                                c1853sJ2.a.get(i2);
                                throw new ClassCastException();
                            }
                        }
                        return b;
                    }
                });
                com.google.common.util.concurrent.o oVar = new com.google.common.util.concurrent.o(k, false);
                oVar.i = new C0083Df(oVar, a, c1853sJ.b);
                oVar.G();
                return oVar;
            default:
                C1853sJ c1853sJ2 = this.b;
                c1853sJ2.getClass();
                int i2 = this.c;
                ArrayList arrayList2 = new ArrayList(i2);
                for (int i3 = 0; i3 < i2; i3++) {
                    if (((Boolean) AbstractC0587Wq.a((Future) this.d.get(i3))).booleanValue()) {
                        c1853sJ2.a.get(i3);
                        throw new ClassCastException();
                    }
                }
                AbstractC0125Ev k2 = AbstractC0125Ev.k(arrayList2);
                ?? obj2 = new Object();
                com.google.common.util.concurrent.o oVar2 = new com.google.common.util.concurrent.o(k2, true);
                oVar2.i = new C0083Df(oVar2, (Callable) obj2);
                oVar2.G();
                return oVar2;
        }
    }

    public /* synthetic */ C1726qJ(C1853sJ c1853sJ, ArrayList arrayList, int i) {
        this.b = c1853sJ;
        this.d = arrayList;
        this.c = i;
    }
}
