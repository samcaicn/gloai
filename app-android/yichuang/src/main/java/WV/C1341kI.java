package WV;

import android.util.Log;
import com.google.android.gms.common.api.Status;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.kI, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1341kI implements AG {
    public final /* synthetic */ Q8 a;

    public C1341kI(Q8 q8) {
        this.a = q8;
    }

    @Override // WV.AG
    public final void a(ET et) {
        boolean z;
        Q8 q8 = this.a;
        if (et.j()) {
            CM cm = (CM) ((BM) et.i()).a;
            Status status = cm.a;
            if (status != null && status.S()) {
                z = cm.b;
            } else {
                z = false;
            }
            q8.a(Boolean.valueOf(z));
            return;
        }
        Log.e("cr_PlatformSer-Internal", "Unable to determine Safe Browsing user opt-in preference");
        q8.a(null);
    }
}
