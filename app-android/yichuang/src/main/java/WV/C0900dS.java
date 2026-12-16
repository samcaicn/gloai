package WV;

import android.os.CancellationSignal;
import android.webkit.CookieManager;
import android.webkit.GeolocationPermissions;
import android.webkit.ServiceWorkerController;
import android.webkit.WebStorage;
import java.lang.reflect.InvocationHandler;
import java.util.concurrent.Executor;
import org.chromium.support_lib_boundary.PrefetchOperationCallbackBoundaryInterface;
import org.chromium.support_lib_boundary.ProfileBoundaryInterface;
import org.chromium.support_lib_boundary.SpeculativeLoadingParametersBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.dS, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0900dS implements ProfileBoundaryInterface {
    public final XI a;

    public C0900dS(XI xi) {
        this.a = xi;
    }

    @Override // org.chromium.support_lib_boundary.ProfileBoundaryInterface
    public final void clearPrefetch(String str, Executor executor, InvocationHandler invocationHandler) {
        GS.a(110);
        this.a.getClass();
    }

    @Override // org.chromium.support_lib_boundary.ProfileBoundaryInterface
    public final CookieManager getCookieManager() {
        GS.a(89);
        return this.a.c;
    }

    @Override // org.chromium.support_lib_boundary.ProfileBoundaryInterface
    public final GeolocationPermissions getGeoLocationPermissions() {
        GS.a(91);
        return this.a.e;
    }

    @Override // org.chromium.support_lib_boundary.ProfileBoundaryInterface
    public final String getName() {
        GS.a(88);
        return this.a.b;
    }

    @Override // org.chromium.support_lib_boundary.ProfileBoundaryInterface
    public final ServiceWorkerController getServiceWorkerController() {
        GS.a(92);
        return this.a.f;
    }

    @Override // org.chromium.support_lib_boundary.ProfileBoundaryInterface
    public final WebStorage getWebStorage() {
        GS.a(90);
        return this.a.d;
    }

    @Override // org.chromium.support_lib_boundary.ProfileBoundaryInterface
    public final void prefetchUrl(String str, CancellationSignal cancellationSignal, Executor executor, InvocationHandler invocationHandler) {
        GS.a(108);
        if (cancellationSignal != null) {
            cancellationSignal.setOnCancelListener(new C0771bS(this, str));
        }
        this.a.a(str, null, executor, new C0835cS((PrefetchOperationCallbackBoundaryInterface) AbstractC0183Hb.a(PrefetchOperationCallbackBoundaryInterface.class, invocationHandler)));
    }

    @Override // org.chromium.support_lib_boundary.ProfileBoundaryInterface
    public final void setSpeculativeLoadingConfig(InvocationHandler invocationHandler) {
        GS.a(119);
        if (AbstractC0183Hb.a(AQ.class, invocationHandler) == null) {
            this.a.getClass();
            return;
        }
        throw new ClassCastException();
    }

    @Override // org.chromium.support_lib_boundary.ProfileBoundaryInterface
    public final void prefetchUrl(String str, CancellationSignal cancellationSignal, Executor executor, InvocationHandler invocationHandler, InvocationHandler invocationHandler2) {
        GS.a(109);
        SpeculativeLoadingParametersBoundaryInterface speculativeLoadingParametersBoundaryInterface = (SpeculativeLoadingParametersBoundaryInterface) AbstractC0183Hb.a(SpeculativeLoadingParametersBoundaryInterface.class, invocationHandler);
        if (cancellationSignal != null) {
            cancellationSignal.setOnCancelListener(new C0771bS(this, str));
        }
        this.a.a(str, AbstractC1543nS.a(speculativeLoadingParametersBoundaryInterface), executor, new C0835cS((PrefetchOperationCallbackBoundaryInterface) AbstractC0183Hb.a(PrefetchOperationCallbackBoundaryInterface.class, invocationHandler2)));
    }
}
