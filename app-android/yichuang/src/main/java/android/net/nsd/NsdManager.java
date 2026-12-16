package android.net.nsd;

import android.annotation.SystemApi;
import android.app.compat.CompatChanges;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.ConnectivityThread;
import android.net.Network;
import android.net.NetworkRequest;
import android.net.connectivity.android.net.nsd.AdvertisingRequest;
import android.net.connectivity.android.net.nsd.INsdManagerCallback;
import android.net.connectivity.android.net.nsd.INsdServiceConnector;
import android.net.connectivity.android.net.nsd.IOffloadEngine;
import android.net.connectivity.com.android.modules.utils.build.SdkLevel;
import android.net.connectivity.com.android.net.module.util.CollectionUtils;
import android.net.nsd.DiscoveryRequest;
import android.net.nsd.NsdManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public final class NsdManager {
    public static final String ACTION_NSD_STATE_CHANGED = "android.net.nsd.STATE_CHANGED";
    public static final int DAEMON_CLEANUP = 18;
    public static final int DAEMON_STARTUP = 19;
    private static final boolean DBG = false;
    public static final int DISCOVER_SERVICES = 1;
    public static final int DISCOVER_SERVICES_FAILED = 3;
    public static final int DISCOVER_SERVICES_STARTED = 2;
    private static final int DNSSEC_PROTOCOL = 3;
    public static final String EXTRA_NSD_STATE = "nsd_state";
    public static final int FAILURE_ALREADY_ACTIVE = 3;
    public static final int FAILURE_BAD_PARAMETERS = 6;
    public static final int FAILURE_INTERNAL_ERROR = 0;
    public static final int FAILURE_MAX_LIMIT = 4;
    public static final int FAILURE_OPERATION_NOT_RUNNING = 5;
    private static final int FIRST_LISTENER_KEY = 1;
    public static final int MDNS_DISCOVERY_MANAGER_EVENT = 23;
    public static final int MDNS_SERVICE_EVENT = 20;
    public static final int NSD_STATE_DISABLED = 1;
    public static final int NSD_STATE_ENABLED = 2;
    public static final int PROTOCOL_DNS_SD = 1;
    public static final int REGISTER_CLIENT = 21;
    public static final int REGISTER_OFFLOAD_ENGINE = 33;
    public static final int REGISTER_SERVICE = 9;
    public static final int REGISTER_SERVICE_CALLBACK = 27;
    public static final int REGISTER_SERVICE_CALLBACK_FAILED = 28;
    public static final int REGISTER_SERVICE_FAILED = 10;
    public static final int REGISTER_SERVICE_SUCCEEDED = 11;
    public static final int RESOLVE_SERVICE = 15;
    public static final int RESOLVE_SERVICE_FAILED = 16;
    public static final int RESOLVE_SERVICE_SUCCEEDED = 17;
    public static final int SERVICE_FOUND = 4;
    public static final int SERVICE_LOST = 5;
    public static final int SERVICE_UPDATED = 29;
    public static final int SERVICE_UPDATED_LOST = 30;
    public static final int STOP_DISCOVERY = 6;
    public static final int STOP_DISCOVERY_FAILED = 7;
    public static final int STOP_DISCOVERY_SUCCEEDED = 8;
    public static final int STOP_RESOLUTION = 24;
    public static final int STOP_RESOLUTION_FAILED = 25;
    public static final int STOP_RESOLUTION_SUCCEEDED = 26;
    public static final String SUBTYPE_LABEL_REGEX = "_[\\x20-\\x2b\\x2d\\x2f-\\x7e]{1,62}";
    public static final long TTL_SECONDS_MAX = 36000;
    public static final long TTL_SECONDS_MIN = 30;
    public static final String TYPE_LABEL_REGEX = "_[a-zA-Z0-9-_]{1,61}[a-zA-Z0-9]";
    public static final String TYPE_REGEX = "^(?:(_[\\x20-\\x2b\\x2d\\x2f-\\x7e]{1,62})\\.)?(_[a-zA-Z0-9-_]{1,61}[a-zA-Z0-9]\\._(?:tcp|udp))\\.?((?:,_[\\x20-\\x2b\\x2d\\x2f-\\x7e]{1,62})*)$";
    public static final int UNREGISTER_CLIENT = 22;
    public static final int UNREGISTER_OFFLOAD_ENGINE = 34;
    public static final int UNREGISTER_SERVICE = 12;
    public static final int UNREGISTER_SERVICE_CALLBACK = 31;
    public static final int UNREGISTER_SERVICE_CALLBACK_SUCCEEDED = 32;
    public static final int UNREGISTER_SERVICE_FAILED = 13;
    public static final int UNREGISTER_SERVICE_SUCCEEDED = 14;
    private final Context mContext;
    private final INsdServiceConnector mService;
    private static final String TAG = NsdManager.class.getSimpleName();
    private static final SparseArray<String> EVENT_NAMES = new SparseArray<>();
    private int mListenerKey = 1;
    private final SparseArray mListenerMap = new SparseArray();
    private final SparseArray<NsdServiceInfo> mServiceMap = new SparseArray<>();
    private final SparseArray<DiscoveryRequest> mDiscoveryMap = new SparseArray<>();
    private final SparseArray<Executor> mExecutorMap = new SparseArray<>();
    private final Object mMapLock = new Object();
    private final ArrayMap<Integer, PerNetworkDiscoveryTracker> mPerNetworkDiscoveryMap = new ArrayMap<>();
    private final ArrayList<OffloadEngineProxy> mOffloadEngines = new ArrayList<>();
    private final ServiceHandler mHandler = new ServiceHandler(ConnectivityThread.getInstanceLooper());

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public interface DiscoveryListener {
        void onDiscoveryStarted(String str);

        void onDiscoveryStopped(String str);

        void onServiceFound(NsdServiceInfo nsdServiceInfo);

        void onServiceLost(NsdServiceInfo nsdServiceInfo);

        void onStartDiscoveryFailed(String str, int i);

        void onStopDiscoveryFailed(String str, int i);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static class Flags {
        static final String ADVERTISE_REQUEST_API = "com.android.net.flags.advertise_request_api";
        static final String NSD_CUSTOM_HOSTNAME_ENABLED = "com.android.net.flags.nsd_custom_hostname_enabled";
        static final String NSD_CUSTOM_TTL_ENABLED = "com.android.net.flags.nsd_custom_ttl_enabled";
        static final String NSD_SUBTYPES_SUPPORT_ENABLED = "com.android.net.flags.nsd_subtypes_support_enabled";
        static final String REGISTER_NSD_OFFLOAD_ENGINE_API = "com.android.net.flags.register_nsd_offload_engine_api";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public enum HostValidationType {
        DEFAULT_HOST,
        CUSTOM_HOST,
        CUSTOM_HOST_NO_ADDRESS
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public enum PublicKeyValidationType {
        NO_KEY,
        HAS_KEY
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public interface RegistrationListener {
        void onRegistrationFailed(NsdServiceInfo nsdServiceInfo, int i);

        void onServiceRegistered(NsdServiceInfo nsdServiceInfo);

        void onServiceUnregistered(NsdServiceInfo nsdServiceInfo);

        void onUnregistrationFailed(NsdServiceInfo nsdServiceInfo, int i);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public @interface ResolutionFailureCode {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public interface ServiceInfoCallback {
        void onServiceInfoCallbackRegistrationFailed(int i);

        void onServiceInfoCallbackUnregistered();

        void onServiceLost();

        void onServiceUpdated(NsdServiceInfo nsdServiceInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public enum ServiceValidationType {
        NO_SERVICE,
        HAS_SERVICE,
        HAS_SERVICE_ZERO_PORT
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public @interface StopOperationFailureCode {
    }

    static {
        EVENT_NAMES.put(1, "DISCOVER_SERVICES");
        EVENT_NAMES.put(2, "DISCOVER_SERVICES_STARTED");
        EVENT_NAMES.put(3, "DISCOVER_SERVICES_FAILED");
        EVENT_NAMES.put(4, "SERVICE_FOUND");
        EVENT_NAMES.put(5, "SERVICE_LOST");
        EVENT_NAMES.put(6, "STOP_DISCOVERY");
        EVENT_NAMES.put(7, "STOP_DISCOVERY_FAILED");
        EVENT_NAMES.put(8, "STOP_DISCOVERY_SUCCEEDED");
        EVENT_NAMES.put(9, "REGISTER_SERVICE");
        EVENT_NAMES.put(10, "REGISTER_SERVICE_FAILED");
        EVENT_NAMES.put(11, "REGISTER_SERVICE_SUCCEEDED");
        EVENT_NAMES.put(12, "UNREGISTER_SERVICE");
        EVENT_NAMES.put(13, "UNREGISTER_SERVICE_FAILED");
        EVENT_NAMES.put(14, "UNREGISTER_SERVICE_SUCCEEDED");
        EVENT_NAMES.put(15, "RESOLVE_SERVICE");
        EVENT_NAMES.put(16, "RESOLVE_SERVICE_FAILED");
        EVENT_NAMES.put(17, "RESOLVE_SERVICE_SUCCEEDED");
        EVENT_NAMES.put(18, "DAEMON_CLEANUP");
        EVENT_NAMES.put(19, "DAEMON_STARTUP");
        EVENT_NAMES.put(20, "MDNS_SERVICE_EVENT");
        EVENT_NAMES.put(24, "STOP_RESOLUTION");
        EVENT_NAMES.put(25, "STOP_RESOLUTION_FAILED");
        EVENT_NAMES.put(26, "STOP_RESOLUTION_SUCCEEDED");
        EVENT_NAMES.put(27, "REGISTER_SERVICE_CALLBACK");
        EVENT_NAMES.put(28, "REGISTER_SERVICE_CALLBACK_FAILED");
        EVENT_NAMES.put(29, "SERVICE_UPDATED");
        EVENT_NAMES.put(31, "UNREGISTER_SERVICE_CALLBACK");
        EVENT_NAMES.put(32, "UNREGISTER_SERVICE_CALLBACK_SUCCEEDED");
        EVENT_NAMES.put(23, "MDNS_DISCOVERY_MANAGER_EVENT");
        EVENT_NAMES.put(21, "REGISTER_CLIENT");
        EVENT_NAMES.put(22, "UNREGISTER_CLIENT");
    }

    public static String nameOf(int event) {
        String name = EVENT_NAMES.get(event);
        if (name == null) {
            return Integer.toString(event);
        }
        return name;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static class OffloadEngineProxy extends IOffloadEngine.Stub {
        private final OffloadEngine mEngine;
        private final Executor mExecutor;

        private OffloadEngineProxy(Executor executor, OffloadEngine appCb) {
            this.mExecutor = executor;
            this.mEngine = appCb;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onOffloadServiceUpdated$0(OffloadServiceInfo info) {
            this.mEngine.onOffloadServiceUpdated(info);
        }

        @Override // android.net.connectivity.android.net.nsd.IOffloadEngine
        public void onOffloadServiceUpdated(final OffloadServiceInfo info) {
            this.mExecutor.execute(new Runnable() { // from class: android.net.nsd.NsdManager$OffloadEngineProxy$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    NsdManager.OffloadEngineProxy.this.lambda$onOffloadServiceUpdated$0(info);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onOffloadServiceRemoved$1(OffloadServiceInfo info) {
            this.mEngine.onOffloadServiceRemoved(info);
        }

        @Override // android.net.connectivity.android.net.nsd.IOffloadEngine
        public void onOffloadServiceRemoved(final OffloadServiceInfo info) {
            this.mExecutor.execute(new Runnable() { // from class: android.net.nsd.NsdManager$OffloadEngineProxy$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    NsdManager.OffloadEngineProxy.this.lambda$onOffloadServiceRemoved$1(info);
                }
            });
        }
    }

    @SystemApi
    public void registerOffloadEngine(String ifaceName, long offloadType, long offloadCapability, Executor executor, final OffloadEngine engine) {
        Objects.requireNonNull(ifaceName);
        Objects.requireNonNull(executor);
        Objects.requireNonNull(engine);
        OffloadEngineProxy cbImpl = new OffloadEngineProxy(executor, engine);
        synchronized (this.mOffloadEngines) {
            if (CollectionUtils.contains(this.mOffloadEngines, new Predicate() { // from class: android.net.nsd.NsdManager$$ExternalSyntheticLambda2
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return NsdManager.lambda$registerOffloadEngine$0(OffloadEngine.this, (NsdManager.OffloadEngineProxy) obj);
                }
            })) {
                throw new IllegalStateException("This engine is already registered");
            }
            this.mOffloadEngines.add(cbImpl);
        }
        try {
            this.mService.registerOffloadEngine(ifaceName, cbImpl, offloadCapability, offloadType);
        } catch (RemoteException e) {
            e.rethrowFromSystemServer();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$registerOffloadEngine$0(OffloadEngine engine, OffloadEngineProxy impl) {
        if (impl.mEngine == engine) {
            return true;
        }
        return DBG;
    }

    @SystemApi
    public void unregisterOffloadEngine(final OffloadEngine engine) {
        OffloadEngineProxy cbImpl;
        Objects.requireNonNull(engine);
        synchronized (this.mOffloadEngines) {
            int index = CollectionUtils.indexOf(this.mOffloadEngines, new Predicate() { // from class: android.net.nsd.NsdManager$$ExternalSyntheticLambda1
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return NsdManager.lambda$unregisterOffloadEngine$1(OffloadEngine.this, (NsdManager.OffloadEngineProxy) obj);
                }
            });
            if (index < 0) {
                throw new IllegalStateException("This engine is not registered");
            }
            cbImpl = this.mOffloadEngines.remove(index);
        }
        try {
            this.mService.unregisterOffloadEngine(cbImpl);
        } catch (RemoteException e) {
            e.rethrowFromSystemServer();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$unregisterOffloadEngine$1(OffloadEngine engine, OffloadEngineProxy impl) {
        if (impl.mEngine == engine) {
            return true;
        }
        return DBG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public class PerNetworkDiscoveryTracker {
        final Executor mBaseExecutor;
        final DiscoveryListener mBaseListener;
        final ConnectivityManager.NetworkCallback mNetworkCb;
        final ArrayMap<Network, DelegatingDiscoveryListener> mPerNetworkListeners;
        final int mProtocolType;
        final String mServiceType;
        private boolean mStopRequested;

        public void start(NetworkRequest request) {
            ConnectivityManager cm = (ConnectivityManager) NsdManager.this.mContext.getSystemService(ConnectivityManager.class);
            cm.registerNetworkCallback(request, this.mNetworkCb, NsdManager.this.mHandler);
            NsdManager.this.mHandler.post(new Runnable() { // from class: android.net.nsd.NsdManager$PerNetworkDiscoveryTracker$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    NsdManager.PerNetworkDiscoveryTracker.this.lambda$start$1();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$start$1() {
            this.mBaseExecutor.execute(new Runnable() { // from class: android.net.nsd.NsdManager$PerNetworkDiscoveryTracker$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    NsdManager.PerNetworkDiscoveryTracker.this.lambda$start$0();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$start$0() {
            this.mBaseListener.onDiscoveryStarted(this.mServiceType);
        }

        public void requestStop() {
            NsdManager.this.mHandler.post(new Runnable() { // from class: android.net.nsd.NsdManager$PerNetworkDiscoveryTracker$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    NsdManager.PerNetworkDiscoveryTracker.this.lambda$requestStop$3();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$requestStop$3() {
            this.mStopRequested = true;
            ConnectivityManager cm = (ConnectivityManager) NsdManager.this.mContext.getSystemService(ConnectivityManager.class);
            cm.unregisterNetworkCallback(this.mNetworkCb);
            if (this.mPerNetworkListeners.size() == 0) {
                this.mBaseExecutor.execute(new Runnable() { // from class: android.net.nsd.NsdManager$PerNetworkDiscoveryTracker$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        NsdManager.PerNetworkDiscoveryTracker.this.lambda$requestStop$2();
                    }
                });
                return;
            }
            for (int i = 0; i < this.mPerNetworkListeners.size(); i++) {
                DelegatingDiscoveryListener listener = this.mPerNetworkListeners.valueAt(i);
                NsdManager.this.stopServiceDiscovery(listener);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$requestStop$2() {
            this.mBaseListener.onDiscoveryStopped(this.mServiceType);
        }

        private PerNetworkDiscoveryTracker(String serviceType, int protocolType, Executor baseExecutor, DiscoveryListener baseListener) {
            this.mPerNetworkListeners = new ArrayMap<>();
            this.mNetworkCb = new ConnectivityManager.NetworkCallback() { // from class: android.net.nsd.NsdManager.PerNetworkDiscoveryTracker.1
                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onAvailable(Network network) {
                    DelegatingDiscoveryListener wrappedListener = new DelegatingDiscoveryListener(network, PerNetworkDiscoveryTracker.this.mBaseListener, PerNetworkDiscoveryTracker.this.mBaseExecutor);
                    PerNetworkDiscoveryTracker.this.mPerNetworkListeners.put(network, wrappedListener);
                    NsdManager.this.discoverServices(PerNetworkDiscoveryTracker.this.mServiceType, PerNetworkDiscoveryTracker.this.mProtocolType, network, new NsdManager$$ExternalSyntheticLambda0(), wrappedListener);
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onLost(Network network) {
                    DelegatingDiscoveryListener listener = PerNetworkDiscoveryTracker.this.mPerNetworkListeners.get(network);
                    if (listener == null) {
                        return;
                    }
                    listener.notifyAllServicesLost();
                    NsdManager.this.stopServiceDiscovery(listener);
                }
            };
            this.mServiceType = serviceType;
            this.mProtocolType = protocolType;
            this.mBaseExecutor = baseExecutor;
            this.mBaseListener = baseListener;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
        public class TrackedNsdInfo {
            private final String mServiceName;
            private final String mServiceType;

            TrackedNsdInfo(NsdServiceInfo info) {
                this.mServiceName = info.getServiceName();
                this.mServiceType = info.getServiceType();
            }

            public int hashCode() {
                return Objects.hash(this.mServiceName, this.mServiceType);
            }

            public boolean equals(Object obj) {
                if (!(obj instanceof TrackedNsdInfo)) {
                    return NsdManager.DBG;
                }
                TrackedNsdInfo other = (TrackedNsdInfo) obj;
                if (Objects.equals(this.mServiceName, other.mServiceName) && Objects.equals(this.mServiceType, other.mServiceType)) {
                    return true;
                }
                return NsdManager.DBG;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
        public class DelegatingDiscoveryListener implements DiscoveryListener {
            private boolean mAllServicesLost;
            private final ArraySet<TrackedNsdInfo> mFoundInfo;
            private final Network mNetwork;
            private final DiscoveryListener mWrapped;
            private final Executor mWrappedExecutor;

            private DelegatingDiscoveryListener(Network network, DiscoveryListener listener, Executor executor) {
                this.mFoundInfo = new ArraySet<>();
                this.mAllServicesLost = NsdManager.DBG;
                this.mNetwork = network;
                this.mWrapped = listener;
                this.mWrappedExecutor = executor;
            }

            void notifyAllServicesLost() {
                for (int i = 0; i < this.mFoundInfo.size(); i++) {
                    TrackedNsdInfo trackedInfo = this.mFoundInfo.valueAt(i);
                    final NsdServiceInfo serviceInfo = new NsdServiceInfo(trackedInfo.mServiceName, trackedInfo.mServiceType);
                    serviceInfo.setNetwork(this.mNetwork);
                    this.mWrappedExecutor.execute(new Runnable() { // from class: android.net.nsd.NsdManager$PerNetworkDiscoveryTracker$DelegatingDiscoveryListener$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            NsdManager.PerNetworkDiscoveryTracker.DelegatingDiscoveryListener.this.lambda$notifyAllServicesLost$0(serviceInfo);
                        }
                    });
                }
                this.mAllServicesLost = true;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$notifyAllServicesLost$0(NsdServiceInfo serviceInfo) {
                this.mWrapped.onServiceLost(serviceInfo);
            }

            @Override // android.net.nsd.NsdManager.DiscoveryListener
            public void onStartDiscoveryFailed(String serviceType, int errorCode) {
                Log.e(NsdManager.TAG, "Failed to start discovery for " + serviceType + " on " + this.mNetwork + " with code " + errorCode);
                PerNetworkDiscoveryTracker.this.mPerNetworkListeners.remove(this.mNetwork);
            }

            @Override // android.net.nsd.NsdManager.DiscoveryListener
            public void onDiscoveryStarted(String serviceType) {
            }

            @Override // android.net.nsd.NsdManager.DiscoveryListener
            public void onStopDiscoveryFailed(final String serviceType, int errorCode) {
                Log.e(NsdManager.TAG, "Failed to stop discovery for " + serviceType + " on " + this.mNetwork + " with code " + errorCode);
                PerNetworkDiscoveryTracker.this.mPerNetworkListeners.remove(this.mNetwork);
                if (PerNetworkDiscoveryTracker.this.mStopRequested && PerNetworkDiscoveryTracker.this.mPerNetworkListeners.size() == 0) {
                    this.mWrappedExecutor.execute(new Runnable() { // from class: android.net.nsd.NsdManager$PerNetworkDiscoveryTracker$DelegatingDiscoveryListener$$ExternalSyntheticLambda4
                        @Override // java.lang.Runnable
                        public final void run() {
                            NsdManager.PerNetworkDiscoveryTracker.DelegatingDiscoveryListener.this.lambda$onStopDiscoveryFailed$1(serviceType);
                        }
                    });
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$onStopDiscoveryFailed$1(String serviceType) {
                this.mWrapped.onDiscoveryStopped(serviceType);
            }

            @Override // android.net.nsd.NsdManager.DiscoveryListener
            public void onDiscoveryStopped(final String serviceType) {
                PerNetworkDiscoveryTracker.this.mPerNetworkListeners.remove(this.mNetwork);
                if (PerNetworkDiscoveryTracker.this.mStopRequested && PerNetworkDiscoveryTracker.this.mPerNetworkListeners.size() == 0) {
                    this.mWrappedExecutor.execute(new Runnable() { // from class: android.net.nsd.NsdManager$PerNetworkDiscoveryTracker$DelegatingDiscoveryListener$$ExternalSyntheticLambda3
                        @Override // java.lang.Runnable
                        public final void run() {
                            NsdManager.PerNetworkDiscoveryTracker.DelegatingDiscoveryListener.this.lambda$onDiscoveryStopped$2(serviceType);
                        }
                    });
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$onDiscoveryStopped$2(String serviceType) {
                this.mWrapped.onDiscoveryStopped(serviceType);
            }

            @Override // android.net.nsd.NsdManager.DiscoveryListener
            public void onServiceFound(final NsdServiceInfo serviceInfo) {
                if (this.mAllServicesLost) {
                    return;
                }
                this.mFoundInfo.add(new TrackedNsdInfo(serviceInfo));
                this.mWrappedExecutor.execute(new Runnable() { // from class: android.net.nsd.NsdManager$PerNetworkDiscoveryTracker$DelegatingDiscoveryListener$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        NsdManager.PerNetworkDiscoveryTracker.DelegatingDiscoveryListener.this.lambda$onServiceFound$3(serviceInfo);
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$onServiceFound$3(NsdServiceInfo serviceInfo) {
                this.mWrapped.onServiceFound(serviceInfo);
            }

            @Override // android.net.nsd.NsdManager.DiscoveryListener
            public void onServiceLost(final NsdServiceInfo serviceInfo) {
                if (this.mAllServicesLost) {
                    return;
                }
                this.mFoundInfo.remove(new TrackedNsdInfo(serviceInfo));
                this.mWrappedExecutor.execute(new Runnable() { // from class: android.net.nsd.NsdManager$PerNetworkDiscoveryTracker$DelegatingDiscoveryListener$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        NsdManager.PerNetworkDiscoveryTracker.DelegatingDiscoveryListener.this.lambda$onServiceLost$4(serviceInfo);
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$onServiceLost$4(NsdServiceInfo serviceInfo) {
                this.mWrapped.onServiceLost(serviceInfo);
            }
        }
    }

    public NsdManager(Context context, INsdManager service) {
        this.mContext = context;
        try {
            this.mService = service.connect(new NsdCallbackImpl(this.mHandler), CompatChanges.isChangeEnabled(270306772L));
            if (!CompatChanges.isChangeEnabled(235355681L) && !SdkLevel.isAtLeastV()) {
                try {
                    this.mService.startDaemon();
                } catch (RemoteException e) {
                    Log.e(TAG, "Failed to proactively start daemon");
                }
            }
        } catch (RemoteException e2) {
            throw new RuntimeException("Failed to connect to NsdService");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    private static class NsdCallbackImpl extends INsdManagerCallback.Stub {
        private final Handler mServHandler;

        NsdCallbackImpl(Handler serviceHandler) {
            this.mServHandler = serviceHandler;
        }

        private void sendInfo(int message, int listenerKey, NsdServiceInfo info) {
            this.mServHandler.sendMessage(this.mServHandler.obtainMessage(message, 0, listenerKey, info));
        }

        private void sendDiscoveryRequest(int message, int listenerKey, DiscoveryRequest discoveryRequest) {
            this.mServHandler.sendMessage(this.mServHandler.obtainMessage(message, 0, listenerKey, discoveryRequest));
        }

        private void sendError(int message, int listenerKey, int error) {
            this.mServHandler.sendMessage(this.mServHandler.obtainMessage(message, error, listenerKey));
        }

        private void sendNoArg(int message, int listenerKey) {
            this.mServHandler.sendMessage(this.mServHandler.obtainMessage(message, 0, listenerKey));
        }

        @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
        public void onDiscoverServicesStarted(int listenerKey, DiscoveryRequest discoveryRequest) {
            sendDiscoveryRequest(2, listenerKey, discoveryRequest);
        }

        @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
        public void onDiscoverServicesFailed(int listenerKey, int error) {
            sendError(3, listenerKey, error);
        }

        @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
        public void onServiceFound(int listenerKey, NsdServiceInfo info) {
            sendInfo(4, listenerKey, info);
        }

        @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
        public void onServiceLost(int listenerKey, NsdServiceInfo info) {
            sendInfo(5, listenerKey, info);
        }

        @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
        public void onStopDiscoveryFailed(int listenerKey, int error) {
            sendError(7, listenerKey, error);
        }

        @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
        public void onStopDiscoverySucceeded(int listenerKey) {
            sendNoArg(8, listenerKey);
        }

        @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
        public void onRegisterServiceFailed(int listenerKey, int error) {
            sendError(10, listenerKey, error);
        }

        @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
        public void onRegisterServiceSucceeded(int listenerKey, NsdServiceInfo info) {
            sendInfo(11, listenerKey, info);
        }

        @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
        public void onUnregisterServiceFailed(int listenerKey, int error) {
            sendError(13, listenerKey, error);
        }

        @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
        public void onUnregisterServiceSucceeded(int listenerKey) {
            sendNoArg(14, listenerKey);
        }

        @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
        public void onResolveServiceFailed(int listenerKey, int error) {
            sendError(16, listenerKey, error);
        }

        @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
        public void onResolveServiceSucceeded(int listenerKey, NsdServiceInfo info) {
            sendInfo(17, listenerKey, info);
        }

        @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
        public void onStopResolutionFailed(int listenerKey, int error) {
            sendError(25, listenerKey, error);
        }

        @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
        public void onStopResolutionSucceeded(int listenerKey) {
            sendNoArg(26, listenerKey);
        }

        @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
        public void onServiceInfoCallbackRegistrationFailed(int listenerKey, int error) {
            sendError(28, listenerKey, error);
        }

        @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
        public void onServiceUpdated(int listenerKey, NsdServiceInfo info) {
            sendInfo(29, listenerKey, info);
        }

        @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
        public void onServiceUpdatedLost(int listenerKey) {
            sendNoArg(30, listenerKey);
        }

        @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
        public void onServiceInfoCallbackUnregistered(int listenerKey) {
            sendNoArg(32, listenerKey);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public interface ResolveListener {
        void onResolveFailed(NsdServiceInfo nsdServiceInfo, int i);

        void onServiceResolved(NsdServiceInfo nsdServiceInfo);

        default void onResolutionStopped(NsdServiceInfo serviceInfo) {
        }

        default void onStopResolutionFailed(NsdServiceInfo serviceInfo, int errorCode) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public class ServiceHandler extends Handler {
        ServiceHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            final Object listener;
            final NsdServiceInfo ns;
            final DiscoveryRequest discoveryRequest;
            Executor executor;
            int what = message.what;
            final int errorCode = message.arg1;
            int key = message.arg2;
            final Object obj = message.obj;
            synchronized (NsdManager.this.mMapLock) {
                listener = NsdManager.this.mListenerMap.get(key);
                ns = (NsdServiceInfo) NsdManager.this.mServiceMap.get(key);
                discoveryRequest = (DiscoveryRequest) NsdManager.this.mDiscoveryMap.get(key);
                executor = (Executor) NsdManager.this.mExecutorMap.get(key);
            }
            if (listener == null) {
                Log.d(NsdManager.TAG, "Stale key " + key);
                return;
            }
            switch (what) {
                case 2:
                    final String s = NsdManager.getNsdServiceInfoType((DiscoveryRequest) obj);
                    executor.execute(new Runnable() { // from class: android.net.nsd.NsdManager$ServiceHandler$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            ((NsdManager.DiscoveryListener) listener).onDiscoveryStarted(s);
                        }
                    });
                    return;
                case 3:
                    NsdManager.this.removeListener(key);
                    executor.execute(new Runnable() { // from class: android.net.nsd.NsdManager$ServiceHandler$$ExternalSyntheticLambda9
                        @Override // java.lang.Runnable
                        public final void run() {
                            ((NsdManager.DiscoveryListener) listener).onStartDiscoveryFailed(NsdManager.getNsdServiceInfoType(discoveryRequest), errorCode);
                        }
                    });
                    return;
                case 4:
                    executor.execute(new Runnable() { // from class: android.net.nsd.NsdManager$ServiceHandler$$ExternalSyntheticLambda10
                        @Override // java.lang.Runnable
                        public final void run() {
                            ((NsdManager.DiscoveryListener) listener).onServiceFound((NsdServiceInfo) obj);
                        }
                    });
                    return;
                case 5:
                    executor.execute(new Runnable() { // from class: android.net.nsd.NsdManager$ServiceHandler$$ExternalSyntheticLambda11
                        @Override // java.lang.Runnable
                        public final void run() {
                            ((NsdManager.DiscoveryListener) listener).onServiceLost((NsdServiceInfo) obj);
                        }
                    });
                    return;
                case 6:
                case 9:
                case 12:
                case NsdManager.RESOLVE_SERVICE /* 15 */:
                case NsdManager.DAEMON_CLEANUP /* 18 */:
                case NsdManager.DAEMON_STARTUP /* 19 */:
                case NsdManager.MDNS_SERVICE_EVENT /* 20 */:
                case NsdManager.REGISTER_CLIENT /* 21 */:
                case 22:
                case NsdManager.MDNS_DISCOVERY_MANAGER_EVENT /* 23 */:
                case NsdManager.STOP_RESOLUTION /* 24 */:
                case NsdManager.REGISTER_SERVICE_CALLBACK /* 27 */:
                case NsdManager.UNREGISTER_SERVICE_CALLBACK /* 31 */:
                default:
                    Log.d(NsdManager.TAG, "Ignored " + message);
                    return;
                case 7:
                    NsdManager.this.removeListener(key);
                    executor.execute(new Runnable() { // from class: android.net.nsd.NsdManager$ServiceHandler$$ExternalSyntheticLambda12
                        @Override // java.lang.Runnable
                        public final void run() {
                            ((NsdManager.DiscoveryListener) listener).onStopDiscoveryFailed(NsdManager.getNsdServiceInfoType(discoveryRequest), errorCode);
                        }
                    });
                    return;
                case 8:
                    NsdManager.this.removeListener(key);
                    executor.execute(new Runnable() { // from class: android.net.nsd.NsdManager$ServiceHandler$$ExternalSyntheticLambda13
                        @Override // java.lang.Runnable
                        public final void run() {
                            ((NsdManager.DiscoveryListener) listener).onDiscoveryStopped(NsdManager.getNsdServiceInfoType(discoveryRequest));
                        }
                    });
                    return;
                case 10:
                    NsdManager.this.removeListener(key);
                    executor.execute(new Runnable() { // from class: android.net.nsd.NsdManager$ServiceHandler$$ExternalSyntheticLambda14
                        @Override // java.lang.Runnable
                        public final void run() {
                            ((NsdManager.RegistrationListener) listener).onRegistrationFailed(ns, errorCode);
                        }
                    });
                    return;
                case 11:
                    executor.execute(new Runnable() { // from class: android.net.nsd.NsdManager$ServiceHandler$$ExternalSyntheticLambda15
                        @Override // java.lang.Runnable
                        public final void run() {
                            ((NsdManager.RegistrationListener) listener).onServiceRegistered((NsdServiceInfo) obj);
                        }
                    });
                    return;
                case 13:
                    NsdManager.this.removeListener(key);
                    executor.execute(new Runnable() { // from class: android.net.nsd.NsdManager$ServiceHandler$$ExternalSyntheticLambda16
                        @Override // java.lang.Runnable
                        public final void run() {
                            ((NsdManager.RegistrationListener) listener).onUnregistrationFailed(ns, errorCode);
                        }
                    });
                    return;
                case 14:
                    NsdManager.this.removeListener(key);
                    executor.execute(new Runnable() { // from class: android.net.nsd.NsdManager$ServiceHandler$$ExternalSyntheticLambda17
                        @Override // java.lang.Runnable
                        public final void run() {
                            ((NsdManager.RegistrationListener) listener).onServiceUnregistered(ns);
                        }
                    });
                    return;
                case 16:
                    NsdManager.this.removeListener(key);
                    executor.execute(new Runnable() { // from class: android.net.nsd.NsdManager$ServiceHandler$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            ((NsdManager.ResolveListener) listener).onResolveFailed(ns, errorCode);
                        }
                    });
                    return;
                case NsdManager.RESOLVE_SERVICE_SUCCEEDED /* 17 */:
                    NsdManager.this.removeListener(key);
                    executor.execute(new Runnable() { // from class: android.net.nsd.NsdManager$ServiceHandler$$ExternalSyntheticLambda2
                        @Override // java.lang.Runnable
                        public final void run() {
                            ((NsdManager.ResolveListener) listener).onServiceResolved((NsdServiceInfo) obj);
                        }
                    });
                    return;
                case NsdManager.STOP_RESOLUTION_FAILED /* 25 */:
                    NsdManager.this.removeListener(key);
                    executor.execute(new Runnable() { // from class: android.net.nsd.NsdManager$ServiceHandler$$ExternalSyntheticLambda3
                        @Override // java.lang.Runnable
                        public final void run() {
                            ((NsdManager.ResolveListener) listener).onStopResolutionFailed(ns, errorCode);
                        }
                    });
                    return;
                case 26:
                    NsdManager.this.removeListener(key);
                    executor.execute(new Runnable() { // from class: android.net.nsd.NsdManager$ServiceHandler$$ExternalSyntheticLambda4
                        @Override // java.lang.Runnable
                        public final void run() {
                            ((NsdManager.ResolveListener) listener).onResolutionStopped(ns);
                        }
                    });
                    return;
                case NsdManager.REGISTER_SERVICE_CALLBACK_FAILED /* 28 */:
                    NsdManager.this.removeListener(key);
                    executor.execute(new Runnable() { // from class: android.net.nsd.NsdManager$ServiceHandler$$ExternalSyntheticLambda5
                        @Override // java.lang.Runnable
                        public final void run() {
                            ((NsdManager.ServiceInfoCallback) listener).onServiceInfoCallbackRegistrationFailed(errorCode);
                        }
                    });
                    return;
                case NsdManager.SERVICE_UPDATED /* 29 */:
                    executor.execute(new Runnable() { // from class: android.net.nsd.NsdManager$ServiceHandler$$ExternalSyntheticLambda6
                        @Override // java.lang.Runnable
                        public final void run() {
                            ((NsdManager.ServiceInfoCallback) listener).onServiceUpdated((NsdServiceInfo) obj);
                        }
                    });
                    return;
                case NsdManager.SERVICE_UPDATED_LOST /* 30 */:
                    executor.execute(new Runnable() { // from class: android.net.nsd.NsdManager$ServiceHandler$$ExternalSyntheticLambda7
                        @Override // java.lang.Runnable
                        public final void run() {
                            ((NsdManager.ServiceInfoCallback) listener).onServiceLost();
                        }
                    });
                    return;
                case 32:
                    NsdManager.this.removeListener(key);
                    executor.execute(new Runnable() { // from class: android.net.nsd.NsdManager$ServiceHandler$$ExternalSyntheticLambda8
                        @Override // java.lang.Runnable
                        public final void run() {
                            ((NsdManager.ServiceInfoCallback) listener).onServiceInfoCallbackUnregistered();
                        }
                    });
                    return;
            }
        }
    }

    private int nextListenerKey() {
        this.mListenerKey = Math.max(1, this.mListenerKey + 1);
        return this.mListenerKey;
    }

    private int putListener(Object listener, Executor e, NsdServiceInfo serviceInfo) {
        int putListener;
        synchronized (this.mMapLock) {
            putListener = putListener(listener, e, this.mServiceMap, serviceInfo);
        }
        return putListener;
    }

    private int putListener(Object listener, Executor e, DiscoveryRequest discoveryRequest) {
        int putListener;
        synchronized (this.mMapLock) {
            putListener = putListener(listener, e, this.mDiscoveryMap, discoveryRequest);
        }
        return putListener;
    }

    private <T> int putListener(Object listener, Executor e, SparseArray<T> map, T value) {
        int key;
        synchronized (this.mMapLock) {
            checkListener(listener);
            int valueIndex = this.mListenerMap.indexOfValue(listener);
            if (valueIndex != -1) {
                throw new IllegalArgumentException("listener already in use");
            }
            key = nextListenerKey();
            this.mListenerMap.put(key, listener);
            map.put(key, value);
            this.mExecutorMap.put(key, e);
        }
        return key;
    }

    private int updateRegisteredListener(Object listener, Executor e, NsdServiceInfo s) {
        int key;
        synchronized (this.mMapLock) {
            key = getListenerKey(listener);
            this.mServiceMap.put(key, s);
            this.mExecutorMap.put(key, e);
        }
        return key;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeListener(int key) {
        synchronized (this.mMapLock) {
            this.mListenerMap.remove(key);
            this.mServiceMap.remove(key);
            this.mDiscoveryMap.remove(key);
            this.mExecutorMap.remove(key);
        }
    }

    private int getListenerKey(Object listener) {
        int keyAt;
        checkListener(listener);
        synchronized (this.mMapLock) {
            int valueIndex = this.mListenerMap.indexOfValue(listener);
            if (valueIndex == -1) {
                throw new IllegalArgumentException("listener not registered");
            }
            keyAt = this.mListenerMap.keyAt(valueIndex);
        }
        return keyAt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getNsdServiceInfoType(DiscoveryRequest r) {
        return r == null ? "?" : r.getServiceType();
    }

    public void registerService(NsdServiceInfo serviceInfo, int protocolType, RegistrationListener listener) {
        registerService(serviceInfo, protocolType, new NsdManager$$ExternalSyntheticLambda0(), listener);
    }

    public void registerService(NsdServiceInfo serviceInfo, int protocolType, Executor executor, RegistrationListener listener) {
        checkServiceInfoForRegistration(serviceInfo);
        checkProtocol(protocolType);
        AdvertisingRequest.Builder builder = new AdvertisingRequest.Builder(serviceInfo, protocolType);
        if (isSubtypeUpdateRequest(serviceInfo, listener)) {
            builder.setAdvertisingConfig(1L);
        }
        registerService(builder.build(), executor, listener);
    }

    private boolean isSubtypeUpdateRequest(NsdServiceInfo serviceInfo, RegistrationListener listener) {
        synchronized (this.mMapLock) {
            int valueIndex = this.mListenerMap.indexOfValue(listener);
            boolean z = DBG;
            if (valueIndex == -1) {
                return DBG;
            }
            int key = this.mListenerMap.keyAt(valueIndex);
            NsdServiceInfo existingService = this.mServiceMap.get(key);
            if (existingService == null) {
                return DBG;
            }
            Pair<String, String> existingTypeSubtype = getTypeAndSubtypes(existingService.getServiceType());
            Pair<String, String> newTypeSubtype = getTypeAndSubtypes(serviceInfo.getServiceType());
            if (existingTypeSubtype != null && newTypeSubtype != null) {
                boolean existingHasNoSubtype = TextUtils.isEmpty((CharSequence) existingTypeSubtype.second);
                boolean updatedHasNoSubtype = TextUtils.isEmpty((CharSequence) newTypeSubtype.second);
                if (existingHasNoSubtype && updatedHasNoSubtype) {
                    return DBG;
                }
                if (Objects.equals(existingService.getServiceName(), serviceInfo.getServiceName()) && Objects.equals(existingTypeSubtype.first, newTypeSubtype.first)) {
                    z = true;
                }
                return z;
            }
            return DBG;
        }
    }

    private static Pair<String, String> getTypeAndSubtypes(String typeWithSubtype) {
        if (typeWithSubtype == null) {
            return null;
        }
        Matcher matcher = Pattern.compile(TYPE_REGEX).matcher(typeWithSubtype);
        if (!matcher.matches() || !TextUtils.isEmpty(matcher.group(1))) {
            return null;
        }
        return new Pair<>(matcher.group(2), matcher.group(3));
    }

    public void registerService(AdvertisingRequest advertisingRequest, Executor executor, RegistrationListener listener) {
        int key;
        NsdServiceInfo serviceInfo = advertisingRequest.getServiceInfo();
        int protocolType = advertisingRequest.getProtocolType();
        checkServiceInfoForRegistration(serviceInfo);
        checkProtocol(protocolType);
        if ((advertisingRequest.getAdvertisingConfig() & 1) > 0) {
            key = updateRegisteredListener(listener, executor, serviceInfo);
        } else {
            key = putListener(listener, executor, serviceInfo);
        }
        try {
            this.mService.registerService(key, advertisingRequest);
        } catch (RemoteException e) {
            e.rethrowFromSystemServer();
        }
    }

    public void unregisterService(RegistrationListener listener) {
        int id = getListenerKey(listener);
        try {
            this.mService.unregisterService(id);
        } catch (RemoteException e) {
            e.rethrowFromSystemServer();
        }
    }

    public void discoverServices(String serviceType, int protocolType, DiscoveryListener listener) {
        discoverServices(serviceType, protocolType, (Network) null, new NsdManager$$ExternalSyntheticLambda0(), listener);
    }

    public void discoverServices(String serviceType, int protocolType, Network network, Executor executor, DiscoveryListener listener) {
        if (TextUtils.isEmpty(serviceType)) {
            throw new IllegalArgumentException("Service type cannot be empty");
        }
        DiscoveryRequest request = new DiscoveryRequest.Builder(protocolType, serviceType).setNetwork(network).build();
        discoverServices(request, executor, listener);
    }

    public void discoverServices(DiscoveryRequest discoveryRequest, Executor executor, DiscoveryListener listener) {
        int key = putListener(listener, executor, discoveryRequest);
        try {
            this.mService.discoverServices(key, discoveryRequest);
        } catch (RemoteException e) {
            e.rethrowFromSystemServer();
        }
    }

    public void discoverServices(String serviceType, int protocolType, NetworkRequest networkRequest, Executor executor, DiscoveryListener listener) {
        if (TextUtils.isEmpty(serviceType)) {
            throw new IllegalArgumentException("Service type cannot be empty");
        }
        Objects.requireNonNull(networkRequest, "NetworkRequest cannot be null");
        DiscoveryRequest discoveryRequest = new DiscoveryRequest.Builder(protocolType, serviceType).build();
        int baseListenerKey = putListener(listener, executor, discoveryRequest);
        PerNetworkDiscoveryTracker discoveryInfo = new PerNetworkDiscoveryTracker(serviceType, protocolType, executor, listener);
        synchronized (this.mPerNetworkDiscoveryMap) {
            this.mPerNetworkDiscoveryMap.put(Integer.valueOf(baseListenerKey), discoveryInfo);
            discoveryInfo.start(networkRequest);
        }
    }

    public void stopServiceDiscovery(DiscoveryListener listener) {
        int id = getListenerKey(listener);
        synchronized (this.mPerNetworkDiscoveryMap) {
            PerNetworkDiscoveryTracker info = this.mPerNetworkDiscoveryMap.get(Integer.valueOf(id));
            if (info != null) {
                info.requestStop();
                return;
            }
            try {
                this.mService.stopDiscovery(id);
            } catch (RemoteException e) {
                e.rethrowFromSystemServer();
            }
        }
    }

    @Deprecated
    public void resolveService(NsdServiceInfo serviceInfo, ResolveListener listener) {
        resolveService(serviceInfo, new NsdManager$$ExternalSyntheticLambda0(), listener);
    }

    @Deprecated
    public void resolveService(NsdServiceInfo serviceInfo, Executor executor, ResolveListener listener) {
        checkServiceInfoForResolution(serviceInfo);
        int key = putListener(listener, executor, serviceInfo);
        try {
            this.mService.resolveService(key, serviceInfo);
        } catch (RemoteException e) {
            e.rethrowFromSystemServer();
        }
    }

    public void stopServiceResolution(ResolveListener listener) {
        int id = getListenerKey(listener);
        try {
            this.mService.stopResolution(id);
        } catch (RemoteException e) {
            e.rethrowFromSystemServer();
        }
    }

    public void registerServiceInfoCallback(NsdServiceInfo serviceInfo, Executor executor, ServiceInfoCallback listener) {
        checkServiceInfoForResolution(serviceInfo);
        int key = putListener(listener, executor, serviceInfo);
        try {
            this.mService.registerServiceInfoCallback(key, serviceInfo);
        } catch (RemoteException e) {
            e.rethrowFromSystemServer();
        }
    }

    public void unregisterServiceInfoCallback(ServiceInfoCallback listener) {
        int id = getListenerKey(listener);
        try {
            this.mService.unregisterServiceInfoCallback(id);
        } catch (RemoteException e) {
            e.rethrowFromSystemServer();
        }
    }

    private static void checkListener(Object listener) {
        Objects.requireNonNull(listener, "listener cannot be null");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void checkProtocol(int protocolType) {
        if (protocolType != 1) {
            throw new IllegalArgumentException("Unsupported protocol");
        }
    }

    private static void checkServiceInfoForResolution(NsdServiceInfo serviceInfo) {
        Objects.requireNonNull(serviceInfo, "NsdServiceInfo cannot be null");
        if (TextUtils.isEmpty(serviceInfo.getServiceName())) {
            throw new IllegalArgumentException("Service name cannot be empty");
        }
        if (TextUtils.isEmpty(serviceInfo.getServiceType())) {
            throw new IllegalArgumentException("Service type cannot be empty");
        }
    }

    private static ServiceValidationType validateService(NsdServiceInfo serviceInfo) {
        boolean hasServiceName = !TextUtils.isEmpty(serviceInfo.getServiceName());
        boolean hasServiceType = !TextUtils.isEmpty(serviceInfo.getServiceType());
        if (!hasServiceName && !hasServiceType && serviceInfo.getPort() == 0) {
            return ServiceValidationType.NO_SERVICE;
        }
        if (!hasServiceName || !hasServiceType) {
            throw new IllegalArgumentException("The service name or the service type is missing");
        }
        if (serviceInfo.getPort() < 0) {
            throw new IllegalArgumentException("Invalid port");
        }
        if (serviceInfo.getPort() == 0) {
            return ServiceValidationType.HAS_SERVICE_ZERO_PORT;
        }
        return ServiceValidationType.HAS_SERVICE;
    }

    private static HostValidationType validateHost(NsdServiceInfo serviceInfo) {
        boolean hasHostname = !TextUtils.isEmpty(serviceInfo.getHostname());
        boolean hasHostAddresses = !CollectionUtils.isEmpty(serviceInfo.getHostAddresses());
        if (!hasHostname) {
            return HostValidationType.DEFAULT_HOST;
        }
        if (!hasHostAddresses) {
            return HostValidationType.CUSTOM_HOST_NO_ADDRESS;
        }
        return HostValidationType.CUSTOM_HOST;
    }

    private static PublicKeyValidationType validatePublicKey(NsdServiceInfo serviceInfo) {
        byte[] publicKey = serviceInfo.getPublicKey();
        if (publicKey == null) {
            return PublicKeyValidationType.NO_KEY;
        }
        if (publicKey.length < 4) {
            throw new IllegalArgumentException("The public key should be at least 4 bytes long");
        }
        int protocol = publicKey[2];
        if (protocol == 3) {
            return PublicKeyValidationType.HAS_KEY;
        }
        throw new IllegalArgumentException("The public key's protocol (" + protocol + ") is invalid. It should be DNSSEC_PROTOCOL (3)");
    }

    public static void checkServiceInfoForRegistration(NsdServiceInfo serviceInfo) {
        Objects.requireNonNull(serviceInfo, "NsdServiceInfo cannot be null");
        ServiceValidationType serviceValidation = validateService(serviceInfo);
        HostValidationType hostValidation = validateHost(serviceInfo);
        PublicKeyValidationType publicKeyValidation = validatePublicKey(serviceInfo);
        if (serviceValidation == ServiceValidationType.NO_SERVICE && hostValidation == HostValidationType.DEFAULT_HOST) {
            throw new IllegalArgumentException("Nothing to register");
        }
        if (publicKeyValidation == PublicKeyValidationType.NO_KEY) {
            if (serviceValidation == ServiceValidationType.HAS_SERVICE_ZERO_PORT) {
                throw new IllegalArgumentException("The port is missing");
            }
            if (serviceValidation == ServiceValidationType.NO_SERVICE && hostValidation == HostValidationType.CUSTOM_HOST_NO_ADDRESS) {
                throw new IllegalArgumentException("The host addresses must be specified unless there is a service");
            }
        }
    }
}
