package WV;

import java.io.Closeable;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class y10 {
    public C0836cT[] a;

    public final Object a(WG wg) {
        UD ud;
        OutputStream c = wg.a.c(wg.d);
        ArrayList arrayList = new ArrayList();
        arrayList.add(c);
        ArrayList arrayList2 = wg.c;
        if (!arrayList2.isEmpty()) {
            int i = UD.b;
            ArrayList arrayList3 = new ArrayList();
            Iterator it = arrayList2.iterator();
            if (!it.hasNext()) {
                if (!arrayList3.isEmpty()) {
                    ud = new UD(c, arrayList3);
                } else {
                    ud = null;
                }
                if (ud != null) {
                    arrayList.add(ud);
                }
            } else {
                it.next().getClass();
                throw new ClassCastException();
            }
        }
        C0047Bv listIterator = wg.b.listIterator(0);
        if (!listIterator.hasNext()) {
            Collections.reverse(arrayList);
            C0836cT[] c0836cTArr = this.a;
            if (c0836cTArr != null) {
                for (C0836cT c0836cT : c0836cTArr) {
                    c0836cT.getClass();
                    Closeable closeable = (OutputStream) AbstractC2085vx.a(arrayList);
                    if (closeable instanceof XS) {
                        c0836cT.b = (XS) closeable;
                        c0836cT.a = (OutputStream) arrayList.get(0);
                    }
                }
            }
            return (OutputStream) arrayList.get(0);
        }
        if (listIterator.next() == null) {
            throw null;
        }
        throw new ClassCastException();
    }
}
