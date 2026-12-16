package WV;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.mJ, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1470mJ {
    public final C1403lG a = new C1403lG();
    public final HashMap b;

    public C1470mJ(HashMap hashMap) {
        this.b = hashMap;
    }

    public static HashMap a(AbstractC0955eJ[] abstractC0955eJArr) {
        HashMap hashMap = new HashMap();
        for (AbstractC0955eJ abstractC0955eJ : abstractC0955eJArr) {
            if (!hashMap.containsKey(abstractC0955eJ)) {
                hashMap.put(abstractC0955eJ, null);
            } else {
                throw new IllegalArgumentException("Duplicate key: ".concat(String.valueOf(abstractC0955eJ)));
            }
        }
        return hashMap;
    }

    public final int b(C1150hJ c1150hJ) {
        C0891dJ c0891dJ = (C0891dJ) this.b.get(c1150hJ);
        if (c0891dJ == null) {
            return 0;
        }
        return c0891dJ.a;
    }

    public final Object c(C1085gJ c1085gJ) {
        C1020fJ c1020fJ = (C1020fJ) this.b.get(c1085gJ);
        if (c1020fJ == null) {
            return null;
        }
        return c1020fJ.a;
    }

    public final boolean d(C1085gJ c1085gJ) {
        C0762bJ c0762bJ = (C0762bJ) this.b.get(c1085gJ);
        if (c0762bJ == null) {
            return false;
        }
        return c0762bJ.a;
    }

    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.b.entrySet()) {
            if (entry.getValue() != null) {
                arrayList.add((AbstractC0955eJ) entry.getKey());
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(C1278jJ c1278jJ, boolean z) {
        C0762bJ c0762bJ;
        HashMap hashMap = this.b;
        C0762bJ c0762bJ2 = (C0762bJ) hashMap.get(c1278jJ);
        if (c0762bJ2 == null) {
            Object obj = new Object();
            hashMap.put(c1278jJ, obj);
            c0762bJ = obj;
        } else {
            boolean z2 = c0762bJ2.a;
            c0762bJ = c0762bJ2;
            if (z2 == z) {
                return;
            }
        }
        c0762bJ.a = z;
        C1403lG c1403lG = this.a;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            C1662pJ c1662pJ = ((C1534nJ) a.next()).a;
            c1662pJ.c.a(c1662pJ.b, c1662pJ.a, c1278jJ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(C1342kJ c1342kJ, int i) {
        C0891dJ c0891dJ;
        HashMap hashMap = this.b;
        C0891dJ c0891dJ2 = (C0891dJ) hashMap.get(c1342kJ);
        if (c0891dJ2 == null) {
            Object obj = new Object();
            hashMap.put(c1342kJ, obj);
            c0891dJ = obj;
        } else {
            int i2 = c0891dJ2.a;
            c0891dJ = c0891dJ2;
            if (i2 == i) {
                return;
            }
        }
        c0891dJ.a = i;
        C1403lG c1403lG = this.a;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            C1662pJ c1662pJ = ((C1534nJ) a.next()).a;
            c1662pJ.c.a(c1662pJ.b, c1662pJ.a, c1342kJ);
        }
    }
}
