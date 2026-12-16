package WV;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class QA implements Iterable {
    public final C1403lG a = new C1403lG();
    public final ArrayList b = new ArrayList();

    public final void b(PA pa) {
        ArrayList arrayList = this.b;
        arrayList.add(pa);
        arrayList.size();
        C1403lG c1403lG = this.a;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((PD) a.next()).a.notifyDataSetChanged();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.b.iterator();
    }
}
