package android.webkit;

import android.annotation.SystemApi;
import android.app.SystemServiceRegistry;
import android.os.IBinder;
import android.webkit.IWebViewUpdateService;

@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public class WebViewBootstrapFrameworkInitializer {
    private WebViewBootstrapFrameworkInitializer() {
    }

    public static void registerServiceWrappers() {
        SystemServiceRegistry.registerForeverStaticService("webviewupdate", WebViewUpdateManager.class, new SystemServiceRegistry.StaticServiceProducerWithBinder() { // from class: android.webkit.WebViewBootstrapFrameworkInitializer$$ExternalSyntheticLambda0
            public final Object createService(IBinder iBinder) {
                return WebViewBootstrapFrameworkInitializer.lambda$registerServiceWrappers$0(iBinder);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ WebViewUpdateManager lambda$registerServiceWrappers$0(IBinder b) {
        return new WebViewUpdateManager(IWebViewUpdateService.Stub.asInterface(b));
    }
}
