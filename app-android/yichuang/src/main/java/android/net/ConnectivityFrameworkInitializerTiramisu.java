package android.net;

import android.annotation.SystemApi;
import android.app.SystemServiceRegistry;
import android.app.usage.NetworkStatsManager;
import android.content.Context;
import android.net.IEthernetManager;
import android.net.IIpSecService;
import android.net.INetworkStatsService;
import android.net.connectivity.android.net.mdns.aidl.IMDns;
import android.net.connectivity.android.net.nsd.MDnsManager;
import android.net.connectivity.android.net.thread.IThreadNetworkManager;
import android.net.connectivity.com.android.modules.utils.build.SdkLevel;
import android.net.nsd.INsdManager;
import android.net.nsd.NsdManager;
import android.net.thread.ThreadNetworkManager;
import android.os.IBinder;

@SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public final class ConnectivityFrameworkInitializerTiramisu {
    private ConnectivityFrameworkInitializerTiramisu() {
    }

    public static void registerServiceWrappers() {
        SystemServiceRegistry.registerContextAwareService("servicediscovery", NsdManager.class, new SystemServiceRegistry.ContextAwareServiceProducerWithBinder() { // from class: android.net.ConnectivityFrameworkInitializerTiramisu$$ExternalSyntheticLambda0
            public final Object createService(Context context, IBinder iBinder) {
                return ConnectivityFrameworkInitializerTiramisu.lambda$registerServiceWrappers$0(context, iBinder);
            }
        });
        SystemServiceRegistry.registerContextAwareService("ipsec", IpSecManager.class, new SystemServiceRegistry.ContextAwareServiceProducerWithBinder() { // from class: android.net.ConnectivityFrameworkInitializerTiramisu$$ExternalSyntheticLambda1
            public final Object createService(Context context, IBinder iBinder) {
                return ConnectivityFrameworkInitializerTiramisu.lambda$registerServiceWrappers$1(context, iBinder);
            }
        });
        SystemServiceRegistry.registerContextAwareService("netstats", NetworkStatsManager.class, new SystemServiceRegistry.ContextAwareServiceProducerWithBinder() { // from class: android.net.ConnectivityFrameworkInitializerTiramisu$$ExternalSyntheticLambda2
            public final Object createService(Context context, IBinder iBinder) {
                return ConnectivityFrameworkInitializerTiramisu.lambda$registerServiceWrappers$2(context, iBinder);
            }
        });
        SystemServiceRegistry.registerContextAwareService("ethernet", EthernetManager.class, new SystemServiceRegistry.ContextAwareServiceProducerWithBinder() { // from class: android.net.ConnectivityFrameworkInitializerTiramisu$$ExternalSyntheticLambda3
            public final Object createService(Context context, IBinder iBinder) {
                return ConnectivityFrameworkInitializerTiramisu.lambda$registerServiceWrappers$3(context, iBinder);
            }
        });
        if (!SdkLevel.isAtLeastV()) {
            SystemServiceRegistry.registerStaticService(MDnsManager.MDNS_SERVICE, MDnsManager.class, new SystemServiceRegistry.StaticServiceProducerWithBinder() { // from class: android.net.ConnectivityFrameworkInitializerTiramisu$$ExternalSyntheticLambda4
                public final Object createService(IBinder iBinder) {
                    return ConnectivityFrameworkInitializerTiramisu.lambda$registerServiceWrappers$4(iBinder);
                }
            });
        }
        SystemServiceRegistry.registerContextAwareService(ThreadNetworkManager.SERVICE_NAME, ThreadNetworkManager.class, new SystemServiceRegistry.ContextAwareServiceProducerWithBinder() { // from class: android.net.ConnectivityFrameworkInitializerTiramisu$$ExternalSyntheticLambda5
            public final Object createService(Context context, IBinder iBinder) {
                return ConnectivityFrameworkInitializerTiramisu.lambda$registerServiceWrappers$5(context, iBinder);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ NsdManager lambda$registerServiceWrappers$0(Context context, IBinder serviceBinder) {
        INsdManager service = INsdManager.Stub.asInterface(serviceBinder);
        return new NsdManager(context, service);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ IpSecManager lambda$registerServiceWrappers$1(Context context, IBinder serviceBinder) {
        IIpSecService service = IIpSecService.Stub.asInterface(serviceBinder);
        return new IpSecManager(context, service);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ NetworkStatsManager lambda$registerServiceWrappers$2(Context context, IBinder serviceBinder) {
        INetworkStatsService service = INetworkStatsService.Stub.asInterface(serviceBinder);
        return new NetworkStatsManager(context, service);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ EthernetManager lambda$registerServiceWrappers$3(Context context, IBinder serviceBinder) {
        IEthernetManager service = IEthernetManager.Stub.asInterface(serviceBinder);
        return new EthernetManager(context, service);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ MDnsManager lambda$registerServiceWrappers$4(IBinder serviceBinder) {
        IMDns service = IMDns.Stub.asInterface(serviceBinder);
        return new MDnsManager(service);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ ThreadNetworkManager lambda$registerServiceWrappers$5(Context context, IBinder serviceBinder) {
        IThreadNetworkManager managerService = IThreadNetworkManager.Stub.asInterface(serviceBinder);
        return new ThreadNetworkManager(context, managerService);
    }
}
