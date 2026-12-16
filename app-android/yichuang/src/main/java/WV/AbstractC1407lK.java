package WV;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.lK, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1407lK {
    public static InputStream a(WG wg) {
        TD td;
        Z9 f = wg.a.f(wg.d);
        ArrayList arrayList = new ArrayList();
        arrayList.add(f);
        ArrayList arrayList2 = wg.c;
        if (!arrayList2.isEmpty()) {
            int i = TD.b;
            ArrayList arrayList3 = new ArrayList();
            Iterator it = arrayList2.iterator();
            if (!it.hasNext()) {
                if (!arrayList3.isEmpty()) {
                    td = new TD(f, arrayList3);
                } else {
                    td = null;
                }
                if (td != null) {
                    arrayList.add(td);
                }
            } else {
                it.next().getClass();
                throw new ClassCastException();
            }
        }
        C0047Bv listIterator = wg.b.listIterator(0);
        if (!listIterator.hasNext()) {
            Collections.reverse(arrayList);
            return (InputStream) arrayList.get(0);
        }
        if (listIterator.next() == null) {
            throw null;
        }
        throw new ClassCastException();
    }
}
