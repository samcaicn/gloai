package WV;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.hM, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class C1153hM implements Iterable {
    public C0958eM a;
    public C0958eM b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    public C0958eM b(Object obj) {
        C0958eM c0958eM = this.a;
        while (c0958eM != null && !c0958eM.a.equals(obj)) {
            c0958eM = c0958eM.c;
        }
        return c0958eM;
    }

    public Object c(Object obj) {
        C0958eM b = b(obj);
        if (b == null) {
            return null;
        }
        this.d--;
        WeakHashMap weakHashMap = this.c;
        if (!weakHashMap.isEmpty()) {
            Iterator it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((AbstractC1088gM) it.next()).a(b);
            }
        }
        C0958eM c0958eM = b.d;
        if (c0958eM != null) {
            c0958eM.c = b.c;
        } else {
            this.a = b.c;
        }
        C0958eM c0958eM2 = b.c;
        if (c0958eM2 != null) {
            c0958eM2.d = c0958eM;
        } else {
            this.b = c0958eM;
        }
        b.c = null;
        b.d = null;
        return b.b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0048, code lost:
    
        if (r1.hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0050, code lost:
    
        if (((WV.C0894dM) r6).hasNext() != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0052, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0053, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 1
            if (r6 != r5) goto L4
            return r0
        L4:
            boolean r1 = r6 instanceof WV.C1153hM
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            WV.hM r6 = (WV.C1153hM) r6
            int r1 = r5.d
            int r3 = r6.d
            if (r1 == r3) goto L13
            return r2
        L13:
            java.util.Iterator r5 = r5.iterator()
            java.util.Iterator r6 = r6.iterator()
        L1b:
            r1 = r5
            WV.dM r1 = (WV.C0894dM) r1
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L44
            r3 = r6
            WV.dM r3 = (WV.C0894dM) r3
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L44
            java.lang.Object r1 = r1.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r3 = r3.next()
            if (r1 != 0) goto L3b
            if (r3 != 0) goto L43
        L3b:
            if (r1 == 0) goto L1b
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L1b
        L43:
            return r2
        L44:
            boolean r5 = r1.hasNext()
            if (r5 != 0) goto L53
            WV.dM r6 = (WV.C0894dM) r6
            boolean r5 = r6.hasNext()
            if (r5 != 0) goto L53
            return r0
        L53:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C1153hM.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i = 0;
        while (true) {
            C0894dM c0894dM = (C0894dM) it;
            if (c0894dM.hasNext()) {
                i += ((Map.Entry) c0894dM.next()).hashCode();
            } else {
                return i;
            }
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        C0894dM c0894dM = new C0894dM(this.a, this.b, 0);
        this.c.put(c0894dM, Boolean.FALSE);
        return c0894dM;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            C0894dM c0894dM = (C0894dM) it;
            if (c0894dM.hasNext()) {
                sb.append(((Map.Entry) c0894dM.next()).toString());
                if (c0894dM.hasNext()) {
                    sb.append(", ");
                }
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }
}
