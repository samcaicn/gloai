package WV;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.mG, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1467mG extends AbstractC2214xy implements InterfaceC1886sq {
    public final /* synthetic */ int b;
    public final /* synthetic */ C2042vG c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1467mG(C2042vG c2042vG, int i) {
        super(1);
        this.b = i;
        this.c = c2042vG;
    }

    @Override // WV.InterfaceC1886sq
    public final Object g(Object obj) {
        Object obj2;
        Object obj3;
        switch (this.b) {
            case 0:
                C2042vG c2042vG = this.c;
                R3 r3 = c2042vG.b;
                r3.getClass();
                ListIterator listIterator = r3.listIterator(r3.c);
                while (true) {
                    if (listIterator.hasPrevious()) {
                        obj2 = listIterator.previous();
                        if (((C0015Ap) obj2).a) {
                        }
                    } else {
                        obj2 = null;
                    }
                }
                C0015Ap c0015Ap = (C0015Ap) obj2;
                if (c2042vG.c != null) {
                    c2042vG.a();
                }
                c2042vG.c = c0015Ap;
                if (c0015Ap != null) {
                    C0301Lp c0301Lp = c0015Ap.d;
                    c0301Lp.v();
                    c0301Lp.w(new C0275Kp(c0301Lp), false);
                }
                return MW.a;
            default:
                U9 u9 = (U9) obj;
                C2042vG c2042vG2 = this.c;
                C0015Ap c0015Ap2 = c2042vG2.c;
                if (c0015Ap2 == null) {
                    R3 r32 = c2042vG2.b;
                    r32.getClass();
                    ListIterator listIterator2 = r32.listIterator(r32.c);
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            obj3 = listIterator2.previous();
                            if (((C0015Ap) obj3).a) {
                            }
                        } else {
                            obj3 = null;
                        }
                    }
                    c0015Ap2 = (C0015Ap) obj3;
                }
                if (c0015Ap2 != null) {
                    C0301Lp c0301Lp2 = c0015Ap2.d;
                    if (c0301Lp2.h != null) {
                        Iterator it = c0301Lp2.e(new ArrayList(Collections.singletonList(c0301Lp2.h)), 0, 1).iterator();
                        while (it.hasNext()) {
                            ArrayList arrayList = ((C0852cj) it.next()).c;
                            ArrayList arrayList2 = new ArrayList();
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj4 = arrayList.get(i);
                                i++;
                                Cif.a(arrayList2, ((C2180xQ) obj4).k);
                            }
                            List b = AbstractC0784bf.b(AbstractC0784bf.c(arrayList2));
                            int size2 = b.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                ((AbstractC2116wQ) b.get(i2)).c(u9);
                            }
                        }
                        Iterator it2 = c0301Lp2.n.iterator();
                        if (it2.hasNext()) {
                            it2.next().getClass();
                            throw new ClassCastException();
                        }
                    }
                }
                return MW.a;
        }
    }
}
