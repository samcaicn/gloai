package WV;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class G10 implements InterfaceC0876d4 {
    public List a;
    public final /* synthetic */ C1917tJ b;

    public G10(C1917tJ c1917tJ) {
        this.b = c1917tJ;
    }

    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object, com.google.common.util.concurrent.m] */
    @Override // WV.InterfaceC0876d4
    public final InterfaceFutureC1704pz call() {
        C1917tJ c1917tJ = this.b;
        RunnableC1285jQ a = c1917tJ.i.a("Initialize " + c1917tJ.a);
        try {
            synchronized (this.b.h) {
                try {
                    if (this.a == null) {
                        C1917tJ c1917tJ2 = this.b;
                        this.a = c1917tJ2.j;
                        c1917tJ2.j = Collections.EMPTY_LIST;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            ArrayList arrayList = new ArrayList(this.a.size());
            I10 i10 = new I10(this.b);
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                try {
                    arrayList.add(((InterfaceC0940e4) it.next()).apply(i10));
                } catch (Exception e) {
                    ?? obj = new Object();
                    obj.v(e);
                    arrayList.add(obj);
                }
            }
            AbstractC0125Ev k = AbstractC0125Ev.k(arrayList);
            Callable callable = new Callable() { // from class: WV.F10
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    G10 g10 = G10.this;
                    synchronized (g10.b.h) {
                        g10.a = null;
                    }
                    return null;
                }
            };
            com.google.common.util.concurrent.o oVar = new com.google.common.util.concurrent.o(k, true);
            oVar.i = new C0083Df(oVar, callable);
            oVar.G();
            a.a(oVar);
            a.close();
            return oVar;
        } catch (Throwable th2) {
            try {
                a.close();
            } catch (Throwable unused) {
            }
            throw th2;
        }
    }
}
