package WV;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class M {
    public HashMap a;
    public HashSet b;
    public HashSet c;
    public HashMap d;
    public HashMap e;
    public C1166hZ f;

    public final void a() {
        HashMap hashMap = this.e;
        Iterator it = hashMap.keySet().iterator();
        while (it.hasNext()) {
            this.f.a.k.removeCallbacks((Runnable) hashMap.get((Long) it.next()));
        }
        hashMap.clear();
    }
}
