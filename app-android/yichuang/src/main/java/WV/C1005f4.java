package WV;

import android.util.SparseArray;
import org.chromium.base.TraceEvent;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.f4, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1005f4 extends AbstractC1455m4 {
    public final int g;
    public final /* synthetic */ AbstractC1135h4 h;

    public C1005f4(AbstractC1135h4 abstractC1135h4, int i) {
        this.h = abstractC1135h4;
        this.g = i;
    }

    @Override // WV.AbstractC1455m4
    public final Object b() {
        int i = this.g;
        AbstractC1135h4 abstractC1135h4 = this.h;
        abstractC1135h4.getClass();
        try {
            TraceEvent.a("AsyncPreloadResourceLoader.createResource", null);
            return abstractC1135h4.d.a(i);
        } finally {
            TraceEvent.b("AsyncPreloadResourceLoader.createResource");
        }
    }

    @Override // WV.AbstractC1455m4
    public final void g(Object obj) {
        C1286jR c1286jR = (C1286jR) obj;
        AbstractC1135h4 abstractC1135h4 = this.h;
        SparseArray sparseArray = abstractC1135h4.c;
        int i = this.g;
        if (sparseArray.get(i) == null) {
            return;
        }
        abstractC1135h4.b(i, c1286jR);
        abstractC1135h4.c.remove(i);
    }
}
