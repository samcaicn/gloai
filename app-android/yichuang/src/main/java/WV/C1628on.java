package WV;

import android.os.SystemClock;
import java.util.List;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.on, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class C1628on implements HG, EG {
    public final /* synthetic */ C0065Cn a;

    @Override // WV.HG
    public void b(Object obj) {
        int size = ((List) obj).size();
        C0065Cn c0065Cn = this.a;
        if (c0065Cn.a != null) {
            return;
        }
        c0065Cn.a = new C0039Bn(size, SystemClock.elapsedRealtime(), true);
        c0065Cn.a();
    }

    @Override // WV.EG
    public void d(Exception exc) {
        C0065Cn c0065Cn = this.a;
        if (c0065Cn.a != null) {
            return;
        }
        c0065Cn.a = new C0039Bn(-1, 0L, false);
        c0065Cn.a();
    }
}
