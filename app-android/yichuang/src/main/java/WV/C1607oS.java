package WV;

import java.util.ArrayList;
import java.util.List;
import org.chromium.support_lib_boundary.WebViewStartUpResultBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.oS, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1607oS implements WebViewStartUpResultBoundaryInterface {
    public Long a;
    public Long b;
    public ArrayList c;

    @Override // org.chromium.support_lib_boundary.WebViewStartUpResultBoundaryInterface
    public final List getBlockingStartUpLocations() {
        return this.c;
    }

    @Override // org.chromium.support_lib_boundary.WebViewStartUpResultBoundaryInterface
    public final Long getMaxTimePerTaskInUiThreadMillis() {
        return this.b;
    }

    @Override // org.chromium.support_lib_boundary.WebViewStartUpResultBoundaryInterface
    public final Long getTotalTimeInUiThreadMillis() {
        return this.a;
    }
}
