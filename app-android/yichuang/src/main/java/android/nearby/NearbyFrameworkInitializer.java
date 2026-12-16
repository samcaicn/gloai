package android.nearby;

import android.annotation.SystemApi;
import android.app.SystemServiceRegistry;
import android.content.Context;
import android.nearby.INearbyManager;
import android.os.IBinder;

@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public final class NearbyFrameworkInitializer {
    private NearbyFrameworkInitializer() {
    }

    public static void registerServiceWrappers() {
        SystemServiceRegistry.registerContextAwareService("nearby", NearbyManager.class, new SystemServiceRegistry.ContextAwareServiceProducerWithBinder() { // from class: android.nearby.NearbyFrameworkInitializer$$ExternalSyntheticLambda0
            public final Object createService(Context context, IBinder iBinder) {
                return NearbyFrameworkInitializer.lambda$registerServiceWrappers$0(context, iBinder);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ NearbyManager lambda$registerServiceWrappers$0(Context context, IBinder serviceBinder) {
        INearbyManager service = INearbyManager.Stub.asInterface(serviceBinder);
        return new NearbyManager(context, service);
    }
}
