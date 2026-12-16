package WV;

import android.content.Context;
import android.os.Handler;
import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import org.chromium.base.Callback;
import org.chromium.ui.base.WindowAndroid;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class X0 extends WindowAndroid {
    public C0255Jv o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v0, types: [WV.L0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v3, types: [WV.W0, java.lang.Object] */
    public X0(C1299je c1299je, C1189hw c1189hw) {
        super(c1299je, AbstractC1047fk.a(c1299je));
        Object obj;
        WeakReference weakReference = new WeakReference(AbstractC0721ah.a(c1299je));
        ?? obj2 = new Object();
        obj2.a = new Handler();
        obj2.b = new SparseArray();
        obj2.d = weakReference;
        Q0 q0 = new Q0(new WeakReference(AbstractC0721ah.a(c1299je)));
        this.a = c1189hw;
        if (AbstractC0721ah.a(c1299je) != null) {
            C0128Ey c0128Ey = new C0128Ey(new Object());
            if (q0.a.c != 0) {
                C0697aJ c0697aJ = c0128Ey.a;
                if (c0697aJ.a != 1 && !c0128Ey.b) {
                    C1275jG c1275jG = new C1275jG();
                    c0697aJ.a = 1;
                    c0697aJ.b = c1275jG;
                    LinkedList linkedList = c0697aJ.c;
                    Iterator it = linkedList.iterator();
                    while (it.hasNext()) {
                        c0697aJ.d.post(((Callback) it.next()).b(c1275jG));
                    }
                    linkedList.clear();
                    c0128Ey.b = true;
                }
                if (c0697aJ.a == 1) {
                    obj = c0697aJ.b;
                } else {
                    obj = null;
                }
                final C1275jG c1275jG2 = (C1275jG) obj;
                C1403lG c1403lG = c1275jG2.c;
                final P0 p0 = q0.c;
                c1403lG.b(p0);
                final Object obj3 = c1275jG2.b;
                if (obj3 != null) {
                    c1275jG2.a.post(new Runnable() { // from class: WV.iG
                        @Override // java.lang.Runnable
                        public final void run() {
                            C1275jG c1275jG3 = C1275jG.this;
                            if (c1275jG3.b == obj3) {
                                ArrayList arrayList = c1275jG3.c.a;
                                P0 p02 = p0;
                                if (arrayList.contains(p02)) {
                                    p02.a(c1275jG3.b);
                                }
                            }
                        }
                    });
                }
            }
            int i = C1767qy.b;
            this.f = obj2;
            return;
        }
        throw new IllegalArgumentException("Context is not and does not wrap an Activity");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [WV.Jv, java.lang.ref.WeakReference] */
    @Override // org.chromium.ui.base.WindowAndroid
    public final C0255Jv a() {
        if (this.o == null) {
            this.o = new WeakReference(AbstractC0721ah.a((Context) this.d.get()));
        }
        return this.o;
    }

    @Override // org.chromium.ui.base.WindowAndroid
    public final void b() {
    }
}
