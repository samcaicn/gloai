package WV;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ap, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0015Ap {
    public boolean a = false;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public AbstractC0431Qq c;
    public final /* synthetic */ C0301Lp d;

    public C0015Ap(C0301Lp c0301Lp) {
        this.d = c0301Lp;
    }

    public final void a() {
        final C0301Lp c0301Lp = this.d;
        V9 v9 = c0301Lp.h;
        if (v9 != null) {
            v9.r = false;
            v9.d();
            V9 v92 = c0301Lp.h;
            Runnable runnable = new Runnable() { // from class: WV.xp
                @Override // java.lang.Runnable
                public final void run() {
                    Iterator it = C0301Lp.this.n.iterator();
                    if (!it.hasNext()) {
                        return;
                    }
                    it.next().getClass();
                    throw new ClassCastException();
                }
            };
            if (v92.p == null) {
                v92.p = new ArrayList();
            }
            v92.p.add(runnable);
            c0301Lp.h.e(false, true);
            c0301Lp.i = true;
            c0301Lp.y(true);
            c0301Lp.B();
            c0301Lp.i = false;
            c0301Lp.h = null;
        }
    }
}
