package android.provider;

import android.app.SystemServiceRegistry;
import android.content.Context;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public class ProviderFrameworkInitializer {
    private ProviderFrameworkInitializer() {
    }

    public static void registerServiceWrappers() {
        SystemServiceRegistry.registerContextAwareService("blocked_numbers", BlockedNumbersManager.class, new SystemServiceRegistry.ContextAwareServiceProducerWithoutBinder() { // from class: android.provider.ProviderFrameworkInitializer$$ExternalSyntheticLambda0
            public final Object createService(Context context) {
                return ProviderFrameworkInitializer.lambda$registerServiceWrappers$0(context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ BlockedNumbersManager lambda$registerServiceWrappers$0(Context context) {
        return new BlockedNumbersManager(context);
    }
}
