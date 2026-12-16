package WV;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.yg, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2260yg implements AH {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ C0006Ag b;

    public C2260yg(C0006Ag c0006Ag, BasePendingResult basePendingResult) {
        this.a = basePendingResult;
        this.b = c0006Ag;
    }

    @Override // WV.AH
    public final void a(Status status) {
        this.b.a.remove(this.a);
    }
}
