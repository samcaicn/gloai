package WV;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class UW {
    public final Set b = Collections.newSetFromMap(new WeakHashMap());
    public final Class a = C1260j10.class;

    public final void a(TW tw) {
        final RW rw;
        Set set = this.b;
        ArrayList arrayList = new ArrayList(set);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            final TW tw2 = (TW) obj;
            if (tw.equals(tw2)) {
                tw2.a.getClass();
                WeakReference weakReference = (WeakReference) tw2.c.remove(this);
                if (weakReference != null && (rw = (RW) weakReference.get()) != null) {
                    tw2.b.post(new Runnable(tw2, rw) { // from class: WV.SW
                        public final /* synthetic */ RW a;

                        {
                            this.a = rw;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1260j10 c1260j10 = (C1260j10) this.a;
                            c1260j10.b = null;
                            k10.d(l10.a).removeWindowLayoutInfoListener(c1260j10.a);
                        }
                    });
                }
                set.remove(tw2);
            }
        }
    }
}
