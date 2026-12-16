package android.app.usage;

import android.annotation.SystemApi;
import android.app.usage.NetworkStats;
import android.app.usage.NetworkStatsManager;
import android.content.Context;
import android.net.DataUsageRequest;
import android.net.INetworkStatsService;
import android.net.Network;
import android.net.NetworkStateSnapshot;
import android.net.NetworkTemplate;
import android.net.UnderlyingNetworkInfo;
import android.net.connectivity.android.net.netstats.IUsageCallback;
import android.net.connectivity.com.android.net.module.util.NetworkIdentityUtils;
import android.net.netstats.provider.INetworkStatsProviderCallback;
import android.net.netstats.provider.NetworkStatsProvider;
import android.net.nsd.NsdManager;
import android.os.Handler;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public class NetworkStatsManager {
    public static final int CALLBACK_LIMIT_REACHED = 0;
    public static final int CALLBACK_RELEASED = 1;
    private static final boolean DBG = false;
    public static final int FLAG_AUGMENT_WITH_SUBSCRIPTION_PLAN = 4;
    public static final int FLAG_POLL_FORCE = 2;
    public static final int FLAG_POLL_ON_OPEN = 1;
    public static final long MIN_THRESHOLD_BYTES = 2097152;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int NETWORK_TYPE_5G_NSA = -2;

    @Deprecated
    public static final String PREFIX_DEV = "dev";
    private static final String TAG = "NetworkStatsManager";
    private final Context mContext;
    private int mFlags;
    private final INetworkStatsService mService;

    public NetworkStatsManager(Context context, INetworkStatsService service) {
        this.mContext = context;
        this.mService = service;
        setPollOnOpen(true);
        setAugmentWithSubscriptionPlan(true);
    }

    public INetworkStatsService getBinder() {
        return this.mService;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void setPollOnOpen(boolean pollOnOpen) {
        if (pollOnOpen) {
            this.mFlags |= 1;
        } else {
            this.mFlags &= -2;
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void setPollForce(boolean pollForce) {
        if (pollForce) {
            this.mFlags |= 2;
        } else {
            this.mFlags &= -3;
        }
    }

    public void setAugmentWithSubscriptionPlan(boolean augmentWithSubscriptionPlan) {
        if (augmentWithSubscriptionPlan) {
            this.mFlags |= 4;
        } else {
            this.mFlags &= -5;
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public NetworkStats.Bucket querySummaryForDevice(NetworkTemplate template, long startTime, long endTime) {
        Objects.requireNonNull(template);
        try {
            NetworkStats stats = new NetworkStats(this.mContext, template, this.mFlags, startTime, endTime, this.mService);
            NetworkStats.Bucket bucket = stats.getDeviceSummaryForNetwork();
            stats.close();
            return bucket;
        } catch (RemoteException e) {
            e.rethrowFromSystemServer();
            return null;
        }
    }

    public NetworkStats.Bucket querySummaryForDevice(int networkType, String subscriberId, long startTime, long endTime) throws SecurityException, RemoteException {
        try {
            NetworkTemplate template = createTemplate(networkType, subscriberId);
            return querySummaryForDevice(template, startTime, endTime);
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    public NetworkStats.Bucket querySummaryForUser(int networkType, String subscriberId, long startTime, long endTime) throws SecurityException, RemoteException {
        try {
            NetworkTemplate template = createTemplate(networkType, subscriberId);
            NetworkStats stats = new NetworkStats(this.mContext, template, this.mFlags, startTime, endTime, this.mService);
            stats.startSummaryEnumeration();
            stats.close();
            return stats.getSummaryAggregate();
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    public NetworkStats querySummary(int networkType, String subscriberId, long startTime, long endTime) throws SecurityException, RemoteException {
        try {
            NetworkTemplate template = createTemplate(networkType, subscriberId);
            return querySummary(template, startTime, endTime);
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public NetworkStats querySummary(NetworkTemplate template, long startTime, long endTime) throws SecurityException {
        Objects.requireNonNull(template);
        try {
            NetworkStats result = new NetworkStats(this.mContext, template, this.mFlags, startTime, endTime, this.mService);
            result.startSummaryEnumeration();
            return result;
        } catch (RemoteException e) {
            e.rethrowFromSystemServer();
            return null;
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public NetworkStats queryTaggedSummary(NetworkTemplate template, long startTime, long endTime) throws SecurityException {
        Objects.requireNonNull(template);
        try {
            NetworkStats result = new NetworkStats(this.mContext, template, this.mFlags, startTime, endTime, this.mService);
            result.startTaggedSummaryEnumeration();
            return result;
        } catch (RemoteException e) {
            e.rethrowFromSystemServer();
            return null;
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public NetworkStats queryDetailsForDevice(NetworkTemplate template, long startTime, long endTime) {
        Objects.requireNonNull(template);
        try {
            NetworkStats result = new NetworkStats(this.mContext, template, this.mFlags, startTime, endTime, this.mService);
            result.startHistoryDeviceEnumeration();
            return result;
        } catch (RemoteException e) {
            e.rethrowFromSystemServer();
            return null;
        }
    }

    public NetworkStats queryDetailsForUid(int networkType, String subscriberId, long startTime, long endTime, int uid) throws SecurityException {
        return queryDetailsForUidTagState(networkType, subscriberId, startTime, endTime, uid, 0, -1);
    }

    public NetworkStats queryDetailsForUid(NetworkTemplate template, long startTime, long endTime, int uid) throws SecurityException {
        return queryDetailsForUidTagState(template, startTime, endTime, uid, 0, -1);
    }

    public NetworkStats queryDetailsForUidTag(int networkType, String subscriberId, long startTime, long endTime, int uid, int tag) throws SecurityException {
        return queryDetailsForUidTagState(networkType, subscriberId, startTime, endTime, uid, tag, -1);
    }

    public NetworkStats queryDetailsForUidTagState(int networkType, String subscriberId, long startTime, long endTime, int uid, int tag, int state) throws SecurityException {
        NetworkTemplate template = createTemplate(networkType, subscriberId);
        return queryDetailsForUidTagState(template, startTime, endTime, uid, tag, state);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public NetworkStats queryDetailsForUidTagState(NetworkTemplate template, long startTime, long endTime, int uid, int tag, int state) throws SecurityException {
        Objects.requireNonNull(template);
        try {
            NetworkStats result = new NetworkStats(this.mContext, template, this.mFlags, startTime, endTime, this.mService);
            result.startHistoryUidEnumeration(uid, tag, state);
            return result;
        } catch (RemoteException e) {
            Log.e(TAG, "Error while querying stats for uid=" + uid + " tag=" + tag + " state=" + state, e);
            e.rethrowFromSystemServer();
            return null;
        }
    }

    public NetworkStats queryDetails(int networkType, String subscriberId, long startTime, long endTime) throws SecurityException, RemoteException {
        try {
            NetworkTemplate template = createTemplate(networkType, subscriberId);
            NetworkStats result = new NetworkStats(this.mContext, template, this.mFlags, startTime, endTime, this.mService);
            result.startUserUidEnumeration();
            return result;
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public android.net.NetworkStats getMobileUidStats() {
        try {
            return this.mService.getUidStatsForTransport(0);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public android.net.NetworkStats getWifiUidStats() {
        try {
            return this.mService.getUidStatsForTransport(1);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void registerUsageCallback(NetworkTemplate template, long thresholdBytes, Executor executor, UsageCallback callback) {
        Objects.requireNonNull(template, "NetworkTemplate cannot be null");
        Objects.requireNonNull(callback, "UsageCallback cannot be null");
        Objects.requireNonNull(executor, "Executor cannot be null");
        DataUsageRequest request = new DataUsageRequest(0, template, thresholdBytes);
        try {
            UsageCallbackWrapper callbackWrapper = new UsageCallbackWrapper(executor, callback);
            callback.request = this.mService.registerUsageCallback(this.mContext.getOpPackageName(), request, callbackWrapper);
            if (callback.request == null) {
                Log.e(TAG, "Request from callback is null; should not happen");
            }
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void registerUsageCallback(int networkType, String subscriberId, long thresholdBytes, UsageCallback callback) {
        registerUsageCallback(networkType, subscriberId, thresholdBytes, callback, null);
    }

    public void registerUsageCallback(int networkType, String subscriberId, long thresholdBytes, UsageCallback callback, final Handler handler) {
        NetworkTemplate template = createTemplate(networkType, subscriberId);
        Executor executor = handler == null ? new Executor() { // from class: android.app.usage.NetworkStatsManager$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                runnable.run();
            }
        } : new Executor() { // from class: android.app.usage.NetworkStatsManager$$ExternalSyntheticLambda1
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                handler.post(runnable);
            }
        };
        registerUsageCallback(template, thresholdBytes, executor, callback);
    }

    public void unregisterUsageCallback(UsageCallback callback) {
        if (callback == null || callback.request == null || callback.request.requestId == 0) {
            throw new IllegalArgumentException("Invalid UsageCallback");
        }
        try {
            this.mService.unregisterUsageRequest(callback.request);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static abstract class UsageCallback {
        private DataUsageRequest request;

        public abstract void onThresholdReached(int i, String str);

        @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
        public void onThresholdReached(NetworkTemplate template) {
            int networkType = networkTypeForTemplate(template);
            if (networkType != -1) {
                String subscriberId = template.getSubscriberIds().isEmpty() ? null : template.getSubscriberIds().iterator().next();
                onThresholdReached(networkType, subscriberId);
            }
        }

        private static int networkTypeForTemplate(NetworkTemplate template) {
            switch (template.getMatchRule()) {
                case 1:
                    return 0;
                case 4:
                    return 1;
                default:
                    return -1;
            }
        }
    }

    @SystemApi
    public void registerNetworkStatsProvider(String tag, NetworkStatsProvider provider) {
        try {
            if (provider.getProviderCallbackBinder() != null) {
                throw new IllegalArgumentException("provider is already registered");
            }
            INetworkStatsProviderCallback cbBinder = this.mService.registerNetworkStatsProvider(tag, provider.getProviderBinder());
            provider.setProviderCallbackBinder(cbBinder);
        } catch (RemoteException e) {
            e.rethrowAsRuntimeException();
        }
    }

    @SystemApi
    public void unregisterNetworkStatsProvider(NetworkStatsProvider provider) {
        try {
            provider.getProviderCallbackBinderOrThrow().unregister();
        } catch (RemoteException e) {
            e.rethrowAsRuntimeException();
        }
    }

    private static NetworkTemplate createTemplate(int networkType, String subscriberId) {
        switch (networkType) {
            case 0:
                if (subscriberId == null) {
                    NetworkTemplate template = new NetworkTemplate.Builder(1).setMeteredness(1).build();
                    return template;
                }
                NetworkTemplate template2 = new NetworkTemplate.Builder(1).setMeteredness(1).setSubscriberIds(Set.of(subscriberId)).build();
                return template2;
            case 1:
                if (TextUtils.isEmpty(subscriberId)) {
                    NetworkTemplate template3 = new NetworkTemplate.Builder(4).build();
                    return template3;
                }
                NetworkTemplate template4 = new NetworkTemplate.Builder(4).setSubscriberIds(Set.of(subscriberId)).build();
                return template4;
            default:
                throw new IllegalArgumentException("Cannot create template for network type " + networkType + ", subscriberId '" + NetworkIdentityUtils.scrubSubscriberId(subscriberId) + "'.");
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void notifyNetworkStatus(List<Network> defaultNetworks, List<NetworkStateSnapshot> networkStateSnapshots, String activeIface, List<UnderlyingNetworkInfo> underlyingNetworkInfos) {
        try {
            Objects.requireNonNull(defaultNetworks);
            Objects.requireNonNull(networkStateSnapshots);
            Objects.requireNonNull(underlyingNetworkInfos);
            this.mService.notifyNetworkStatus((Network[]) defaultNetworks.toArray(new Network[0]), (NetworkStateSnapshot[]) networkStateSnapshots.toArray(new NetworkStateSnapshot[0]), activeIface, (UnderlyingNetworkInfo[]) underlyingNetworkInfos.toArray(new UnderlyingNetworkInfo[0]));
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static class UsageCallbackWrapper extends IUsageCallback.Stub {
        private volatile UsageCallback mCallback;
        private final Executor mExecutor;

        UsageCallbackWrapper(Executor executor, UsageCallback callback) {
            this.mCallback = callback;
            this.mExecutor = executor;
        }

        @Override // android.net.connectivity.android.net.netstats.IUsageCallback
        public void onThresholdReached(final DataUsageRequest request) {
            final UsageCallback callback = this.mCallback;
            if (callback != null) {
                this.mExecutor.execute(new Runnable() { // from class: android.app.usage.NetworkStatsManager$UsageCallbackWrapper$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        NetworkStatsManager.UsageCallback.this.onThresholdReached(request.template);
                    }
                });
            } else {
                Log.e(NetworkStatsManager.TAG, "onThresholdReached with released callback for " + request);
            }
        }

        @Override // android.net.connectivity.android.net.netstats.IUsageCallback
        public void onCallbackReleased(DataUsageRequest request) {
            this.mCallback = null;
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void noteUidForeground(int uid, boolean uidForeground) {
        try {
            this.mService.noteUidForeground(uid, uidForeground);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void setDefaultGlobalAlert(long alertBytes) {
        try {
            this.mService.advisePersistThreshold(alertBytes);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void forceUpdate() {
        try {
            this.mService.forceUpdate();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void setStatsProviderWarningAndLimitAsync(String iface, long warning, long limit) {
        try {
            this.mService.setStatsProviderWarningAndLimitAsync(iface, warning, limit);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static int getCollapsedRatType(int ratType) {
        switch (ratType) {
            case -2:
                return -2;
            case -1:
            case 0:
            case NsdManager.DAEMON_STARTUP /* 19 */:
            default:
                return 0;
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
            case 16:
                return 16;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case NsdManager.RESOLVE_SERVICE /* 15 */:
            case NsdManager.RESOLVE_SERVICE_SUCCEEDED /* 17 */:
                return 3;
            case 13:
            case NsdManager.DAEMON_CLEANUP /* 18 */:
                return 13;
            case NsdManager.MDNS_SERVICE_EVENT /* 20 */:
                return 20;
        }
    }
}
