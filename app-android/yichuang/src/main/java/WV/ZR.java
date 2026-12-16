package WV;

import com.android.webview.chromium.PrefetchException;
import org.chromium.support_lib_boundary.PrefetchExceptionBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ZR implements PrefetchExceptionBoundaryInterface {
    public PrefetchException a;

    @Override // org.chromium.support_lib_boundary.PrefetchExceptionBoundaryInterface
    public final Throwable getCause() {
        return this.a.getCause();
    }

    @Override // org.chromium.support_lib_boundary.PrefetchExceptionBoundaryInterface
    public final String getMessage() {
        return this.a.getMessage();
    }
}
