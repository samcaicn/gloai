package WV;

import org.chromium.support_lib_boundary.WebResourceErrorBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.wS, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2118wS implements WebResourceErrorBoundaryInterface {
    public final C0879d7 a;

    public C2118wS(C0879d7 c0879d7) {
        this.a = c0879d7;
    }

    @Override // org.chromium.support_lib_boundary.WebResourceErrorBoundaryInterface
    public final CharSequence getDescription() {
        return this.a.b;
    }

    @Override // org.chromium.support_lib_boundary.WebResourceErrorBoundaryInterface
    public final int getErrorCode() {
        return this.a.a;
    }
}
