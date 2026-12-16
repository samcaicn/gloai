package android.net;

import android.annotation.SystemApi;
import android.app.SystemServiceRegistry;
import android.content.Context;
import android.net.IConnectivityManager;
import android.net.connectivity.android.net.DnsResolverServiceManager;
import android.os.IBinder;

@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public final class ConnectivityFrameworkInitializer {
    private ConnectivityFrameworkInitializer() {
    }

    public static void registerServiceWrappers() {
        SystemServiceRegistry.registerContextAwareService("connectivity", ConnectivityManager.class, new SystemServiceRegistry.ContextAwareServiceProducerWithBinder() { // from class: android.net.ConnectivityFrameworkInitializer$$ExternalSyntheticLambda0
            public final Object createService(Context context, IBinder iBinder) {
                return ConnectivityFrameworkInitializer.lambda$registerServiceWrappers$0(context, iBinder);
            }
        });
        SystemServiceRegistry.registerContextAwareService("connectivity_diagnostics", ConnectivityDiagnosticsManager.class, new SystemServiceRegistry.ContextAwareServiceProducerWithoutBinder() { // from class: android.net.ConnectivityFrameworkInitializer$$ExternalSyntheticLambda1
            public final Object createService(Context context) {
                return ConnectivityFrameworkInitializer.lambda$registerServiceWrappers$1(context);
            }
        });
        SystemServiceRegistry.registerContextAwareService("test_network", TestNetworkManager.class, new SystemServiceRegistry.ContextAwareServiceProducerWithoutBinder() { // from class: android.net.ConnectivityFrameworkInitializer$$ExternalSyntheticLambda2
            public final Object createService(Context context) {
                return ConnectivityFrameworkInitializer.lambda$registerServiceWrappers$2(context);
            }
        });
        SystemServiceRegistry.registerContextAwareService(DnsResolverServiceManager.DNS_RESOLVER_SERVICE, DnsResolverServiceManager.class, new SystemServiceRegistry.ContextAwareServiceProducerWithBinder() { // from class: android.net.ConnectivityFrameworkInitializer$$ExternalSyntheticLambda3
            public final Object createService(Context context, IBinder iBinder) {
                return ConnectivityFrameworkInitializer.lambda$registerServiceWrappers$3(context, iBinder);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ ConnectivityManager lambda$registerServiceWrappers$0(Context context, IBinder serviceBinder) {
        IConnectivityManager icm = IConnectivityManager.Stub.asInterface(serviceBinder);
        return new ConnectivityManager(context, icm);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ ConnectivityDiagnosticsManager lambda$registerServiceWrappers$1(Context context) {
        ConnectivityManager cm = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
        return cm.createDiagnosticsManager();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ TestNetworkManager lambda$registerServiceWrappers$2(Context context) {
        ConnectivityManager cm = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
        return cm.startOrGetTestNetworkManager();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ DnsResolverServiceManager lambda$registerServiceWrappers$3(Context context, IBinder serviceBinder) {
        return new DnsResolverServiceManager(serviceBinder);
    }
}
