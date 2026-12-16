package WV;

import org.chromium.content.browser.input.ImeAdapterImpl;
import org.chromium.gfx.mojom.Rect;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.mv, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1508mv {
    public final /* synthetic */ ImeAdapterImpl a;

    public /* synthetic */ C1508mv(ImeAdapterImpl imeAdapterImpl) {
        this.a = imeAdapterImpl;
    }

    public void a(int i, ER er) {
        ImeAdapterImpl imeAdapterImpl = this.a;
        long j = imeAdapterImpl.a;
        if (j == 0) {
            return;
        }
        int i2 = (int) imeAdapterImpl.f.h.k;
        er.d.c -= i2;
        Rect rect = er.e;
        if (rect != null) {
            rect.c -= i2;
        }
        J.N.VIJOO(9, i, j, imeAdapterImpl, er.b());
    }
}
