package WV;

import java.util.Iterator;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class GY {
    public final HY a = new HY();

    public final void a() {
        HY hy = this.a;
        if (hy != null && !hy.d) {
            hy.d = true;
            synchronized (hy.a) {
                try {
                    Iterator it = hy.b.values().iterator();
                    while (it.hasNext()) {
                        HY.a((AutoCloseable) it.next());
                    }
                    Iterator it2 = hy.c.iterator();
                    while (it2.hasNext()) {
                        HY.a((AutoCloseable) it2.next());
                    }
                    hy.c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        b();
    }

    public void b() {
    }
}
