package WV;

import com.android.webview.chromium.PrefetchNetworkException;
import org.chromium.support_lib_boundary.PrefetchNetworkExceptionBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.aS, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0706aS implements PrefetchNetworkExceptionBoundaryInterface {
    public PrefetchNetworkException a;

    @Override // org.chromium.support_lib_boundary.PrefetchExceptionBoundaryInterface
    public final Throwable getCause() {
        return this.a.getCause();
    }

    @Override // org.chromium.support_lib_boundary.PrefetchNetworkExceptionBoundaryInterface
    public final int getHttpResponseStatusCode() {
        return this.a.a;
    }

    @Override // org.chromium.support_lib_boundary.PrefetchExceptionBoundaryInterface
    public final String getMessage() {
        return this.a.getMessage();
    }
}
