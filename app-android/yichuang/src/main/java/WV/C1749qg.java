package WV;

import android.database.ContentObserver;
import java.util.Iterator;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.qg, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1749qg extends ContentObserver {
    public final /* synthetic */ C1812rg a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1749qg(C1812rg c1812rg) {
        super(null);
        this.a = c1812rg;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        C1812rg c1812rg = this.a;
        synchronized (c1812rg.e) {
            c1812rg.f = null;
            c1812rg.c.run();
        }
        synchronized (c1812rg) {
            try {
                Iterator it = c1812rg.g.iterator();
                if (it.hasNext()) {
                    if (it.next() == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
