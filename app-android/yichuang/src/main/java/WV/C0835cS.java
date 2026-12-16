package WV;

import com.android.webview.chromium.PrefetchException;
import com.android.webview.chromium.PrefetchNetworkException;
import org.chromium.support_lib_boundary.PrefetchOperationCallbackBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.cS, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0835cS {
    public final /* synthetic */ PrefetchOperationCallbackBoundaryInterface a;

    public C0835cS(PrefetchOperationCallbackBoundaryInterface prefetchOperationCallbackBoundaryInterface) {
        this.a = prefetchOperationCallbackBoundaryInterface;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [WV.ZR, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3, types: [WV.aS, java.lang.Object] */
    public final void a(PrefetchException prefetchException) {
        Object obj;
        if (prefetchException instanceof PrefetchNetworkException) {
            ?? obj2 = new Object();
            obj2.a = (PrefetchNetworkException) prefetchException;
            obj = obj2;
        } else {
            ?? obj3 = new Object();
            obj3.a = prefetchException;
            obj = obj3;
        }
        this.a.onFailure(AbstractC0183Hb.c(obj));
    }
}
