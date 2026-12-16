package WV;

import android.os.Build;
import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.SafeBrowsingResponse;
import android.webkit.ServiceWorkerWebSettings;
import android.webkit.WebMessagePort;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebStorage;
import com.android.webview.chromium.C2344a;
import com.android.webview.chromium.C2350g;
import com.android.webview.chromium.ContentSettingsAdapter;
import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class LS implements WebkitToCompatConverterBoundaryInterface {
    @Override // org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface
    public final InvocationHandler convertCookieManager(Object obj) {
        return AbstractC0183Hb.c(new IS(((C2344a) ((CookieManager) obj)).a));
    }

    @Override // org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface
    public final InvocationHandler convertSafeBrowsingResponse(Object obj) {
        return AbstractC0183Hb.c(new C1224iS(((ZL) ((SafeBrowsingResponse) obj)).a));
    }

    @Override // org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface
    public final InvocationHandler convertServiceWorkerSettings(Object obj) {
        return AbstractC0183Hb.c(new C1479mS(((FO) ((ServiceWorkerWebSettings) obj)).a));
    }

    @Override // org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface
    public final InvocationHandler convertSettings(WebSettings webSettings) {
        try {
            return AbstractC0183Hb.c(new C2246yS(((ContentSettingsAdapter) webSettings).a));
        } catch (ClassCastException e) {
            if (Build.VERSION.SDK_INT == 30 && "android.webkit.WebSettingsWrapper".equals(webSettings.getClass().getCanonicalName())) {
                Log.e("cr_SupportLibAdapter", "Error converting WebSettings to Chrome implementation. All AndroidX method calls on this WebSettings instance will be no-op calls. See https://crbug.com/388824130 for more info.", e);
                return AbstractC0183Hb.c(new Object());
            }
            throw e;
        }
    }

    @Override // org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface
    public final Object convertWebMessagePort(InvocationHandler invocationHandler) {
        return new C1997uZ(((C2054vS) (invocationHandler == null ? null : ((C0157Gb) invocationHandler).a)).a);
    }

    @Override // org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface
    public final InvocationHandler convertWebResourceError(Object obj) {
        return AbstractC0183Hb.c(new C2118wS(((C2061vZ) ((WebResourceError) obj)).a));
    }

    @Override // org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface
    public final InvocationHandler convertWebResourceRequest(WebResourceRequest webResourceRequest) {
        return AbstractC0183Hb.c(new C2182xS(((C2125wZ) webResourceRequest).a));
    }

    @Override // org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface
    public final InvocationHandler convertWebStorage(Object obj) {
        return AbstractC0183Hb.c(new BS(((C2350g) ((WebStorage) obj)).b));
    }

    @Override // org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface
    public final Object convertSafeBrowsingResponse(InvocationHandler invocationHandler) {
        return new ZL(((C1224iS) (invocationHandler == null ? null : ((C0157Gb) invocationHandler).a)).a);
    }

    @Override // org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface
    public final Object convertServiceWorkerSettings(InvocationHandler invocationHandler) {
        return new FO(((C1479mS) (invocationHandler == null ? null : ((C0157Gb) invocationHandler).a)).a);
    }

    @Override // org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface
    public final Object convertWebResourceError(InvocationHandler invocationHandler) {
        return new C2061vZ(((C2118wS) (invocationHandler == null ? null : ((C0157Gb) invocationHandler).a)).a);
    }

    @Override // org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface
    public final InvocationHandler convertWebMessagePort(Object obj) {
        return AbstractC0183Hb.c(new C2054vS(((C1997uZ) ((WebMessagePort) obj)).a));
    }
}
