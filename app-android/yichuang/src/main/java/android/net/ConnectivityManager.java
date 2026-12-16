package android.net;

import android.annotation.SystemApi;
import android.app.PendingIntent;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.IpSecManager;
import android.net.NetworkRequest;
import android.net.ProfileNetworkPreference;
import android.net.QosCallback;
import android.net.SocketKeepalive;
import android.net.TetheringManager;
import android.net.connectivity.android.net.ConnectionInfo;
import android.net.connectivity.android.net.INetworkActivityListener;
import android.net.connectivity.android.net.INetworkOfferCallback;
import android.net.connectivity.android.net.IOnCompleteListener;
import android.net.connectivity.android.net.IRoutingCoordinator;
import android.net.connectivity.android.net.ISocketKeepaliveCallback;
import android.net.connectivity.android.net.ITestNetworkManager;
import android.net.connectivity.android.net.LocalNetworkConfig;
import android.net.connectivity.android.net.NattSocketKeepalive;
import android.net.connectivity.android.net.NetworkStackBpfNetMaps;
import android.net.connectivity.android.net.QosCallbackConnection;
import android.net.connectivity.android.net.TcpSocketKeepalive;
import android.net.connectivity.com.android.modules.utils.build.SdkLevel;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.ParcelFileDescriptor;
import android.os.PersistableBundle;
import android.os.Process;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.ServiceSpecificException;
import android.os.UserHandle;
import android.provider.Settings;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.util.ArrayMap;
import android.util.Log;
import android.util.Range;
import android.util.SparseIntArray;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import libcore.net.event.NetworkEventDispatcher;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public class ConnectivityManager {

    @Deprecated
    public static final String ACTION_BACKGROUND_DATA_SETTING_CHANGED = "android.net.conn.BACKGROUND_DATA_SETTING_CHANGED";
    public static final String ACTION_CAPTIVE_PORTAL_SIGN_IN = "android.net.conn.CAPTIVE_PORTAL";
    public static final String ACTION_CAPTIVE_PORTAL_TEST_COMPLETED = "android.net.conn.CAPTIVE_PORTAL_TEST_COMPLETED";

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final String ACTION_CLEAR_DNS_CACHE = "android.net.action.CLEAR_DNS_CACHE";
    public static final String ACTION_DATA_ACTIVITY_CHANGE = "android.net.conn.DATA_ACTIVITY_CHANGE";

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final String ACTION_PROMPT_LOST_VALIDATION = "android.net.action.PROMPT_LOST_VALIDATION";

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final String ACTION_PROMPT_PARTIAL_CONNECTIVITY = "android.net.action.PROMPT_PARTIAL_CONNECTIVITY";

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final String ACTION_PROMPT_UNVALIDATED = "android.net.action.PROMPT_UNVALIDATED";
    public static final String ACTION_RESTRICT_BACKGROUND_CHANGED = "android.net.conn.RESTRICT_BACKGROUND_CHANGED";
    public static final String ACTION_TETHER_STATE_CHANGED = "android.net.conn.TETHER_STATE_CHANGED";

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int BLOCKED_METERED_REASON_ADMIN_DISABLED = 262144;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int BLOCKED_METERED_REASON_DATA_SAVER = 65536;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int BLOCKED_METERED_REASON_MASK = -65536;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int BLOCKED_METERED_REASON_USER_RESTRICTED = 131072;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int BLOCKED_REASON_APP_BACKGROUND = 64;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int BLOCKED_REASON_APP_STANDBY = 4;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int BLOCKED_REASON_BATTERY_SAVER = 1;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int BLOCKED_REASON_DOZE = 2;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int BLOCKED_REASON_LOCKDOWN_VPN = 16;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int BLOCKED_REASON_LOW_POWER_STANDBY = 32;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int BLOCKED_REASON_NETWORK_RESTRICTED = 256;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int BLOCKED_REASON_NONE = 0;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int BLOCKED_REASON_OEM_DENY = 128;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int BLOCKED_REASON_RESTRICTED_MODE = 8;
    public static final int CALLBACK_AVAILABLE = 2;
    public static final int CALLBACK_BLK_CHANGED = 11;
    public static final int CALLBACK_CAP_CHANGED = 6;
    public static final int CALLBACK_IP_CHANGED = 7;
    public static final int CALLBACK_LOCAL_NETWORK_INFO_CHANGED = 12;
    public static final int CALLBACK_LOSING = 3;
    public static final int CALLBACK_LOST = 4;
    public static final int CALLBACK_PRECHECK = 1;
    public static final int CALLBACK_RESUMED = 10;
    public static final int CALLBACK_SUSPENDED = 9;
    public static final int CALLBACK_UNAVAIL = 5;

    @Deprecated
    public static final String CONNECTIVITY_ACTION = "android.net.conn.CONNECTIVITY_CHANGE";

    @Deprecated
    public static final int DEFAULT_NETWORK_PREFERENCE = 1;
    private static final int DEPRECATED_PHONE_CONSTANT_APN_ALREADY_ACTIVE = 0;
    private static final int DEPRECATED_PHONE_CONSTANT_APN_REQUEST_FAILED = 3;
    private static final int DEPRECATED_PHONE_CONSTANT_APN_REQUEST_STARTED = 1;
    private static final int EXPIRE_LEGACY_REQUEST = 8;
    public static final String EXTRA_ACTIVE_LOCAL_ONLY = "android.net.extra.ACTIVE_LOCAL_ONLY";
    public static final String EXTRA_ACTIVE_TETHER = "tetherArray";
    public static final String EXTRA_ADD_TETHER_TYPE = "extraAddTetherType";
    public static final String EXTRA_AVAILABLE_TETHER = "availableArray";
    public static final String EXTRA_CAPTIVE_PORTAL = "android.net.extra.CAPTIVE_PORTAL";

    @SystemApi
    public static final String EXTRA_CAPTIVE_PORTAL_PROBE_SPEC = "android.net.extra.CAPTIVE_PORTAL_PROBE_SPEC";
    public static final String EXTRA_CAPTIVE_PORTAL_URL = "android.net.extra.CAPTIVE_PORTAL_URL";

    @SystemApi
    public static final String EXTRA_CAPTIVE_PORTAL_USER_AGENT = "android.net.extra.CAPTIVE_PORTAL_USER_AGENT";
    public static final String EXTRA_DEVICE_TYPE = "deviceType";
    public static final String EXTRA_ERRORED_TETHER = "erroredArray";

    @Deprecated
    public static final String EXTRA_EXTRA_INFO = "extraInfo";
    public static final String EXTRA_INET_CONDITION = "inetCondition";
    public static final String EXTRA_IS_ACTIVE = "isActive";
    public static final String EXTRA_IS_CAPTIVE_PORTAL = "captivePortal";

    @Deprecated
    public static final String EXTRA_IS_FAILOVER = "isFailover";
    public static final String EXTRA_NETWORK = "android.net.extra.NETWORK";

    @Deprecated
    public static final String EXTRA_NETWORK_INFO = "networkInfo";
    public static final String EXTRA_NETWORK_REQUEST = "android.net.extra.NETWORK_REQUEST";

    @Deprecated
    public static final String EXTRA_NETWORK_TYPE = "networkType";
    public static final String EXTRA_NO_CONNECTIVITY = "noConnectivity";

    @Deprecated
    public static final String EXTRA_OTHER_NETWORK_INFO = "otherNetwork";
    public static final String EXTRA_PROVISION_CALLBACK = "extraProvisionCallback";
    public static final String EXTRA_REALTIME_NS = "tsNanos";
    public static final String EXTRA_REASON = "reason";
    public static final String EXTRA_REM_TETHER_TYPE = "extraRemTetherType";
    public static final String EXTRA_RUN_PROVISION = "extraRunProvision";
    public static final String EXTRA_SET_ALARM = "extraSetAlarm";
    public static final long FEATURE_USE_DECLARED_METHODS_FOR_CALLBACKS = 1;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int FIREWALL_CHAIN_BACKGROUND = 6;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int FIREWALL_CHAIN_DOZABLE = 1;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int FIREWALL_CHAIN_LOW_POWER_STANDBY = 5;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int FIREWALL_CHAIN_METERED_ALLOW = 10;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int FIREWALL_CHAIN_METERED_DENY_ADMIN = 12;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int FIREWALL_CHAIN_METERED_DENY_USER = 11;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int FIREWALL_CHAIN_OEM_DENY_1 = 7;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int FIREWALL_CHAIN_OEM_DENY_2 = 8;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int FIREWALL_CHAIN_OEM_DENY_3 = 9;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int FIREWALL_CHAIN_POWERSAVE = 3;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int FIREWALL_CHAIN_RESTRICTED = 4;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int FIREWALL_CHAIN_STANDBY = 2;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int FIREWALL_RULE_ALLOW = 1;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int FIREWALL_RULE_DEFAULT = 0;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int FIREWALL_RULE_DENY = 2;
    public static final String INET_CONDITION_ACTION = "android.net.conn.INET_CONDITION_ACTION";
    public static final int MAX_NETWORK_TYPE = 18;
    public static final int MAX_RADIO_TYPE = 18;
    private static final int MIN_NETWORK_TYPE = 0;
    public static final int MULTIPATH_PREFERENCE_HANDOVER = 1;
    public static final int MULTIPATH_PREFERENCE_PERFORMANCE = 4;
    public static final int MULTIPATH_PREFERENCE_RELIABILITY = 2;
    public static final int MULTIPATH_PREFERENCE_UNMETERED = 7;
    public static final int NETID_UNSET = 0;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int PROFILE_NETWORK_PREFERENCE_DEFAULT = 0;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int PROFILE_NETWORK_PREFERENCE_ENTERPRISE = 1;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int PROFILE_NETWORK_PREFERENCE_ENTERPRISE_BLOCKING = 3;

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static final int PROFILE_NETWORK_PREFERENCE_ENTERPRISE_NO_FALLBACK = 2;
    public static final int REQUEST_ID_UNSET = 0;
    public static final int RESTRICT_BACKGROUND_STATUS_DISABLED = 1;
    public static final int RESTRICT_BACKGROUND_STATUS_ENABLED = 3;
    public static final int RESTRICT_BACKGROUND_STATUS_WHITELISTED = 2;

    @SystemApi
    public static final int TETHERING_BLUETOOTH = 2;
    public static final int TETHERING_INVALID = -1;

    @SystemApi
    public static final int TETHERING_USB = 1;

    @SystemApi
    public static final int TETHERING_WIFI = 0;
    public static final int TETHERING_WIFI_P2P = 3;

    @Deprecated
    public static final int TETHER_ERROR_DHCPSERVER_ERROR = 12;

    @Deprecated
    public static final int TETHER_ERROR_DISABLE_NAT_ERROR = 9;

    @Deprecated
    public static final int TETHER_ERROR_ENABLE_NAT_ERROR = 8;

    @SystemApi
    @Deprecated
    public static final int TETHER_ERROR_ENTITLEMENT_UNKONWN = 13;

    @Deprecated
    public static final int TETHER_ERROR_IFACE_CFG_ERROR = 10;

    @Deprecated
    public static final int TETHER_ERROR_MASTER_ERROR = 5;

    @SystemApi
    @Deprecated
    public static final int TETHER_ERROR_NO_ERROR = 0;

    @SystemApi
    @Deprecated
    public static final int TETHER_ERROR_PROVISION_FAILED = 11;

    @Deprecated
    public static final int TETHER_ERROR_SERVICE_UNAVAIL = 2;

    @Deprecated
    public static final int TETHER_ERROR_TETHER_IFACE_ERROR = 6;

    @Deprecated
    public static final int TETHER_ERROR_UNAVAIL_IFACE = 4;

    @Deprecated
    public static final int TETHER_ERROR_UNKNOWN_IFACE = 1;

    @Deprecated
    public static final int TETHER_ERROR_UNSUPPORTED = 3;

    @Deprecated
    public static final int TETHER_ERROR_UNTETHER_IFACE_ERROR = 7;
    private static final int TUN_INTF_NETID_RANGE = 1024;
    private static final int TUN_INTF_NETID_START = 64512;

    @Deprecated
    public static final int TYPE_BLUETOOTH = 7;

    @Deprecated
    public static final int TYPE_DUMMY = 8;

    @Deprecated
    public static final int TYPE_ETHERNET = 9;

    @Deprecated
    public static final int TYPE_MOBILE = 0;

    @Deprecated
    public static final int TYPE_MOBILE_CBS = 12;

    @Deprecated
    public static final int TYPE_MOBILE_DUN = 4;

    @Deprecated
    public static final int TYPE_MOBILE_EMERGENCY = 15;

    @Deprecated
    public static final int TYPE_MOBILE_FOTA = 10;

    @Deprecated
    public static final int TYPE_MOBILE_HIPRI = 5;

    @Deprecated
    public static final int TYPE_MOBILE_IA = 14;

    @Deprecated
    public static final int TYPE_MOBILE_IMS = 11;

    @Deprecated
    public static final int TYPE_MOBILE_MMS = 2;

    @Deprecated
    public static final int TYPE_MOBILE_SUPL = 3;

    @SystemApi
    public static final int TYPE_NONE = -1;

    @SystemApi
    @Deprecated
    public static final int TYPE_PROXY = 16;

    @Deprecated
    public static final int TYPE_TEST = 18;

    @Deprecated
    public static final int TYPE_VPN = 17;

    @Deprecated
    public static final int TYPE_WIFI = 1;

    @SystemApi
    @Deprecated
    public static final int TYPE_WIFI_P2P = 13;

    @Deprecated
    public static final int TYPE_WIMAX = 6;
    private static CallbackHandler sCallbackHandler;
    private static final HashMap<NetworkRequest, NetworkCallback> sCallbacks;
    private static ConnectivityManager sInstance;
    private static final SparseIntArray sLegacyTypeToCapability;
    private static RoutingCoordinatorManager sRoutingCoordinatorManager;
    private static final Object sRoutingCoordinatorManagerLock;
    private final Context mContext;
    private Long mEnabledConnectivityManagerFeatures;
    private final Object mEnabledConnectivityManagerFeaturesLock;
    private final ArrayMap<OnNetworkActiveListener, INetworkActivityListener> mNetworkActivityListeners;
    private final List<QosCallbackConnection> mQosCallbackConnections;
    private final IConnectivityManager mService;
    private final ArrayMap<OnTetheringEventCallback, TetheringManager.TetheringEventCallback> mTetheringEventCallbacks;
    private TetheringManager mTetheringManager;
    private static final String TAG = "ConnectivityManager";
    private static final boolean DEBUG = Log.isLoggable(TAG, 3);
    private static final NetworkRequest ALREADY_UNREGISTERED = new NetworkRequest.Builder().clearCapabilities().build();
    private static final HashMap<NetworkCapabilities, LegacyRequest> sLegacyRequests = new HashMap<>();
    private static final SparseIntArray sLegacyTypeToTransport = new SparseIntArray();

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public @interface BlockedReason {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public @interface ConnectivityManagerFeature {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public @interface EntitlementResultCode {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public interface Errors {
        public static final int TOO_MANY_REQUESTS = 1;
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public @interface FirewallChain {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public @interface FirewallRule {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class Flags {
        static final String BASIC_BACKGROUND_RESTRICTIONS_ENABLED = "com.android.net.flags.basic_background_restrictions_enabled";
        static final String BLOCKED_REASON_NETWORK_RESTRICTED = "com.android.net.flags.blocked_reason_network_restricted";
        static final String BLOCKED_REASON_OEM_DENY_CHAINS = "com.android.net.flags.blocked_reason_oem_deny_chains";
        static final String METERED_NETWORK_FIREWALL_CHAINS = "com.android.net.flags.metered_network_firewall_chains";
        static final String SET_DATA_SAVER_VIA_CM = "com.android.net.flags.set_data_saver_via_cm";
        static final String SUPPORT_IS_UID_NETWORKING_BLOCKED = "com.android.net.flags.support_is_uid_networking_blocked";
    }

    @Retention(RetentionPolicy.SOURCE)
    @Deprecated
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public @interface LegacyNetworkType {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public @interface MultipathPreference {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public interface OnNetworkActiveListener {
        void onNetworkActive();
    }

    @SystemApi
    @Deprecated
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public interface OnTetheringEntitlementResultListener {
        void onTetheringEntitlementResult(int i);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public @interface ProfileNetworkPreferencePolicy {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public @interface RestrictBackgroundStatus {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class TooManyRequestsException extends RuntimeException {
    }

    static {
        sLegacyTypeToTransport.put(0, 0);
        sLegacyTypeToTransport.put(12, 0);
        sLegacyTypeToTransport.put(4, 0);
        sLegacyTypeToTransport.put(10, 0);
        sLegacyTypeToTransport.put(5, 0);
        sLegacyTypeToTransport.put(11, 0);
        sLegacyTypeToTransport.put(2, 0);
        sLegacyTypeToTransport.put(3, 0);
        sLegacyTypeToTransport.put(1, 1);
        sLegacyTypeToTransport.put(13, 1);
        sLegacyTypeToTransport.put(7, 2);
        sLegacyTypeToTransport.put(9, 3);
        sLegacyTypeToCapability = new SparseIntArray();
        sLegacyTypeToCapability.put(12, 5);
        sLegacyTypeToCapability.put(4, 2);
        sLegacyTypeToCapability.put(10, 3);
        sLegacyTypeToCapability.put(11, 4);
        sLegacyTypeToCapability.put(2, 0);
        sLegacyTypeToCapability.put(3, 1);
        sLegacyTypeToCapability.put(13, 6);
        sCallbacks = new HashMap<>();
        sRoutingCoordinatorManagerLock = new Object();
        sRoutingCoordinatorManager = null;
    }

    private TetheringManager getTetheringManager() {
        TetheringManager tetheringManager;
        synchronized (this.mTetheringEventCallbacks) {
            if (this.mTetheringManager == null) {
                this.mTetheringManager = (TetheringManager) this.mContext.getSystemService(TetheringManager.class);
            }
            tetheringManager = this.mTetheringManager;
        }
        return tetheringManager;
    }

    @Deprecated
    public static boolean isNetworkTypeValid(int networkType) {
        return networkType >= 0 && networkType <= 18;
    }

    @Deprecated
    public static String getNetworkTypeName(int type) {
        switch (type) {
            case -1:
                return "NONE";
            case 0:
                return "MOBILE";
            case 1:
                return "WIFI";
            case 2:
                return "MOBILE_MMS";
            case 3:
                return "MOBILE_SUPL";
            case 4:
                return "MOBILE_DUN";
            case 5:
                return "MOBILE_HIPRI";
            case 6:
                return "WIMAX";
            case 7:
                return "BLUETOOTH";
            case 8:
                return "DUMMY";
            case 9:
                return "ETHERNET";
            case 10:
                return "MOBILE_FOTA";
            case 11:
                return "MOBILE_IMS";
            case 12:
                return "MOBILE_CBS";
            case 13:
                return "WIFI_P2P";
            case 14:
                return "MOBILE_IA";
            case 15:
                return "MOBILE_EMERGENCY";
            case 16:
                return "PROXY";
            case 17:
                return "VPN";
            case 18:
                return "TEST";
            default:
                return Integer.toString(type);
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void systemReady() {
        try {
            this.mService.systemReady();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @Deprecated
    public static boolean isNetworkTypeMobile(int networkType) {
        switch (networkType) {
            case 0:
            case 2:
            case 3:
            case 4:
            case 5:
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
                return true;
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
            case 13:
            default:
                return false;
        }
    }

    @Deprecated
    public static boolean isNetworkTypeWifi(int networkType) {
        switch (networkType) {
            case 1:
            case 13:
                return true;
            default:
                return false;
        }
    }

    @Deprecated
    public void setNetworkPreference(int preference) {
    }

    @Deprecated
    public int getNetworkPreference() {
        return -1;
    }

    @Deprecated
    public NetworkInfo getActiveNetworkInfo() {
        try {
            return this.mService.getActiveNetworkInfo();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public Network getActiveNetwork() {
        try {
            return this.mService.getActiveNetwork();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public Network getActiveNetworkForUid(int uid) {
        return getActiveNetworkForUid(uid, false);
    }

    public Network getActiveNetworkForUid(int uid, boolean ignoreBlocked) {
        try {
            return this.mService.getActiveNetworkForUid(uid, ignoreBlocked);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    private static UidRange[] getUidRangeArray(Collection<Range<Integer>> ranges) {
        Objects.requireNonNull(ranges);
        UidRange[] rangesArray = new UidRange[ranges.size()];
        int index = 0;
        for (Range<Integer> range : ranges) {
            rangesArray[index] = new UidRange(range.getLower().intValue(), range.getUpper().intValue());
            index++;
        }
        return rangesArray;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void setRequireVpnForUids(boolean requireVpn, Collection<Range<Integer>> ranges) {
        Objects.requireNonNull(ranges);
        UidRange[] rangesArray = getUidRangeArray(ranges);
        try {
            this.mService.setRequireVpnForUids(requireVpn, rangesArray);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void setVpnDefaultForUids(String session, Collection<Range<Integer>> ranges) {
        Objects.requireNonNull(ranges);
        UidRange[] rangesArray = getUidRangeArray(ranges);
        try {
            this.mService.setVpnNetworkPreference(session, rangesArray);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setTestLowTcpPollingTimerForKeepalive(long timeMs) {
        try {
            this.mService.setTestLowTcpPollingTimerForKeepalive(timeMs);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void setLegacyLockdownVpnEnabled(boolean enabled) {
        try {
            this.mService.setLegacyLockdownVpnEnabled(enabled);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public NetworkInfo getActiveNetworkInfoForUid(int uid) {
        return getActiveNetworkInfoForUid(uid, false);
    }

    public NetworkInfo getActiveNetworkInfoForUid(int uid, boolean ignoreBlocked) {
        try {
            return this.mService.getActiveNetworkInfoForUid(uid, ignoreBlocked);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @Deprecated
    public NetworkInfo getNetworkInfo(int networkType) {
        try {
            return this.mService.getNetworkInfo(networkType);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @Deprecated
    public NetworkInfo getNetworkInfo(Network network) {
        return getNetworkInfoForUid(network, Process.myUid(), false);
    }

    public NetworkInfo getNetworkInfoForUid(Network network, int uid, boolean ignoreBlocked) {
        try {
            return this.mService.getNetworkInfoForUid(network, uid, ignoreBlocked);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @Deprecated
    public NetworkInfo[] getAllNetworkInfo() {
        try {
            return this.mService.getAllNetworkInfo();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public List<NetworkStateSnapshot> getAllNetworkStateSnapshots() {
        try {
            return this.mService.getAllNetworkStateSnapshots();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @Deprecated
    public Network getNetworkForType(int networkType) {
        try {
            return this.mService.getNetworkForType(networkType);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @Deprecated
    public Network[] getAllNetworks() {
        try {
            return this.mService.getAllNetworks();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public NetworkCapabilities[] getDefaultNetworkCapabilitiesForUser(int userId) {
        try {
            return this.mService.getDefaultNetworkCapabilitiesForUser(userId, this.mContext.getOpPackageName(), getAttributionTag());
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public LinkProperties getActiveLinkProperties() {
        try {
            return this.mService.getActiveLinkProperties();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @Deprecated
    public LinkProperties getLinkProperties(int networkType) {
        try {
            return this.mService.getLinkPropertiesForType(networkType);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public LinkProperties getLinkProperties(Network network) {
        try {
            return this.mService.getLinkProperties(network);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public LinkProperties getRedactedLinkPropertiesForPackage(LinkProperties lp, int uid, String packageName) {
        try {
            return this.mService.getRedactedLinkPropertiesForPackage(lp, uid, packageName, getAttributionTag());
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public NetworkCapabilities getNetworkCapabilities(Network network) {
        try {
            return this.mService.getNetworkCapabilities(network, this.mContext.getOpPackageName(), getAttributionTag());
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public NetworkCapabilities getRedactedNetworkCapabilitiesForPackage(NetworkCapabilities nc, int uid, String packageName) {
        try {
            return this.mService.getRedactedNetworkCapabilitiesForPackage(nc, uid, packageName, getAttributionTag());
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi
    @Deprecated
    public String getCaptivePortalServerUrl() {
        try {
            return this.mService.getCaptivePortalServerUrl();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @Deprecated
    public int startUsingNetworkFeature(int networkType, String feature) {
        checkLegacyRoutingApiAccess();
        NetworkCapabilities netCap = networkCapabilitiesForFeature(networkType, feature);
        if (netCap == null) {
            Log.d(TAG, "Can't satisfy startUsingNetworkFeature for " + networkType + ", " + feature);
            return 3;
        }
        synchronized (sLegacyRequests) {
            LegacyRequest l = sLegacyRequests.get(netCap);
            if (l != null) {
                Log.d(TAG, "renewing startUsingNetworkFeature request " + l.networkRequest);
                renewRequestLocked(l);
                return l.currentNetwork != null ? 0 : 1;
            }
            NetworkRequest request = requestNetworkForFeatureLocked(netCap);
            if (request != null) {
                Log.d(TAG, "starting startUsingNetworkFeature for request " + request);
                return 1;
            }
            Log.d(TAG, " request Failed");
            return 3;
        }
    }

    @Deprecated
    public int stopUsingNetworkFeature(int networkType, String feature) {
        checkLegacyRoutingApiAccess();
        NetworkCapabilities netCap = networkCapabilitiesForFeature(networkType, feature);
        if (netCap == null) {
            Log.d(TAG, "Can't satisfy stopUsingNetworkFeature for " + networkType + ", " + feature);
            return -1;
        }
        if (removeRequestForFeature(netCap)) {
            Log.d(TAG, "stopUsingNetworkFeature for " + networkType + ", " + feature);
            return 1;
        }
        return 1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0048, code lost:
    
        if (r9.equals("enableDUN") != false) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.net.NetworkCapabilities networkCapabilitiesForFeature(int r8, java.lang.String r9) {
        /*
            r7 = this;
            r0 = 0
            r1 = 1
            if (r8 != 0) goto L8d
            int r2 = r9.hashCode()
            r3 = 3
            r4 = 2
            r5 = 5
            r6 = 4
            switch(r2) {
                case -1451370941: goto L55;
                case -631682191: goto L4b;
                case -631680646: goto L42;
                case -631676084: goto L38;
                case -631672240: goto L2e;
                case 1892790521: goto L24;
                case 1893183457: goto L1a;
                case 1998933033: goto L10;
                default: goto Lf;
            }
        Lf:
            goto L5f
        L10:
            java.lang.String r1 = "enableDUNAlways"
            boolean r1 = r9.equals(r1)
            if (r1 == 0) goto Lf
            r1 = r4
            goto L60
        L1a:
            java.lang.String r1 = "enableSUPL"
            boolean r1 = r9.equals(r1)
            if (r1 == 0) goto Lf
            r1 = 7
            goto L60
        L24:
            java.lang.String r1 = "enableFOTA"
            boolean r1 = r9.equals(r1)
            if (r1 == 0) goto Lf
            r1 = r3
            goto L60
        L2e:
            java.lang.String r1 = "enableMMS"
            boolean r1 = r9.equals(r1)
            if (r1 == 0) goto Lf
            r1 = 6
            goto L60
        L38:
            java.lang.String r1 = "enableIMS"
            boolean r1 = r9.equals(r1)
            if (r1 == 0) goto Lf
            r1 = r5
            goto L60
        L42:
            java.lang.String r2 = "enableDUN"
            boolean r2 = r9.equals(r2)
            if (r2 == 0) goto Lf
            goto L60
        L4b:
            java.lang.String r1 = "enableCBS"
            boolean r1 = r9.equals(r1)
            if (r1 == 0) goto Lf
            r1 = 0
            goto L60
        L55:
            java.lang.String r1 = "enableHIPRI"
            boolean r1 = r9.equals(r1)
            if (r1 == 0) goto Lf
            r1 = r6
            goto L60
        L5f:
            r1 = -1
        L60:
            switch(r1) {
                case 0: goto L86;
                case 1: goto L81;
                case 2: goto L81;
                case 3: goto L7a;
                case 4: goto L75;
                case 5: goto L6e;
                case 6: goto L69;
                case 7: goto L64;
                default: goto L63;
            }
        L63:
            return r0
        L64:
            android.net.NetworkCapabilities r0 = networkCapabilitiesForType(r3)
            return r0
        L69:
            android.net.NetworkCapabilities r0 = networkCapabilitiesForType(r4)
            return r0
        L6e:
            r0 = 11
            android.net.NetworkCapabilities r0 = networkCapabilitiesForType(r0)
            return r0
        L75:
            android.net.NetworkCapabilities r0 = networkCapabilitiesForType(r5)
            return r0
        L7a:
            r0 = 10
            android.net.NetworkCapabilities r0 = networkCapabilitiesForType(r0)
            return r0
        L81:
            android.net.NetworkCapabilities r0 = networkCapabilitiesForType(r6)
            return r0
        L86:
            r0 = 12
            android.net.NetworkCapabilities r0 = networkCapabilitiesForType(r0)
            return r0
        L8d:
            if (r8 != r1) goto L9e
            java.lang.String r1 = "p2p"
            boolean r1 = r1.equals(r9)
            if (r1 == 0) goto L9e
            r0 = 13
            android.net.NetworkCapabilities r0 = networkCapabilitiesForType(r0)
            return r0
        L9e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.net.ConnectivityManager.networkCapabilitiesForFeature(int, java.lang.String):android.net.NetworkCapabilities");
    }

    private int legacyTypeForNetworkCapabilities(NetworkCapabilities netCap) {
        if (netCap == null) {
            return -1;
        }
        if (netCap.hasCapability(5)) {
            return 12;
        }
        if (netCap.hasCapability(4)) {
            return 11;
        }
        if (netCap.hasCapability(3)) {
            return 10;
        }
        if (netCap.hasCapability(2)) {
            return 4;
        }
        if (netCap.hasCapability(1)) {
            return 3;
        }
        if (netCap.hasCapability(0)) {
            return 2;
        }
        if (netCap.hasCapability(12)) {
            return 5;
        }
        if (!netCap.hasCapability(6)) {
            return -1;
        }
        return 13;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class LegacyRequest {
        Network currentNetwork;
        int delay;
        int expireSequenceNumber;
        NetworkCallback networkCallback;
        NetworkCapabilities networkCapabilities;
        NetworkRequest networkRequest;

        private LegacyRequest() {
            this.delay = -1;
            this.networkCallback = new NetworkCallback() { // from class: android.net.ConnectivityManager.LegacyRequest.1
                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onAvailable(Network network) {
                    LegacyRequest.this.currentNetwork = network;
                    Log.d(ConnectivityManager.TAG, "startUsingNetworkFeature got Network:" + network);
                    ConnectivityManager.setProcessDefaultNetworkForHostResolution(network);
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onLost(Network network) {
                    if (network.equals(LegacyRequest.this.currentNetwork)) {
                        LegacyRequest.this.clearDnsBinding();
                    }
                    Log.d(ConnectivityManager.TAG, "startUsingNetworkFeature lost Network:" + network);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDnsBinding() {
            if (this.currentNetwork != null) {
                this.currentNetwork = null;
                ConnectivityManager.setProcessDefaultNetworkForHostResolution(null);
            }
        }
    }

    private NetworkRequest findRequestForFeature(NetworkCapabilities netCap) {
        synchronized (sLegacyRequests) {
            LegacyRequest l = sLegacyRequests.get(netCap);
            if (l == null) {
                return null;
            }
            return l.networkRequest;
        }
    }

    private void renewRequestLocked(LegacyRequest l) {
        l.expireSequenceNumber++;
        Log.d(TAG, "renewing request to seqNum " + l.expireSequenceNumber);
        sendExpireMsgForFeature(l.networkCapabilities, l.expireSequenceNumber, l.delay);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void expireRequest(NetworkCapabilities netCap, int sequenceNum) {
        synchronized (sLegacyRequests) {
            LegacyRequest l = sLegacyRequests.get(netCap);
            if (l == null) {
                return;
            }
            int ourSeqNum = l.expireSequenceNumber;
            if (l.expireSequenceNumber == sequenceNum) {
                removeRequestForFeature(netCap);
            }
            Log.d(TAG, "expireRequest with " + ourSeqNum + ", " + sequenceNum);
        }
    }

    private NetworkRequest requestNetworkForFeatureLocked(NetworkCapabilities netCap) {
        int type = legacyTypeForNetworkCapabilities(netCap);
        try {
            int delay = this.mService.getRestoreDefaultNetworkDelay(type);
            LegacyRequest l = new LegacyRequest();
            l.networkCapabilities = netCap;
            l.delay = delay;
            l.expireSequenceNumber = 0;
            l.networkRequest = sendRequestForNetwork(netCap, l.networkCallback, 0, NetworkRequest.Type.REQUEST, type, getDefaultHandler());
            if (l.networkRequest == null) {
                return null;
            }
            sLegacyRequests.put(netCap, l);
            sendExpireMsgForFeature(netCap, l.expireSequenceNumber, delay);
            return l.networkRequest;
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    private void sendExpireMsgForFeature(NetworkCapabilities netCap, int seqNum, int delay) {
        if (delay >= 0) {
            Log.d(TAG, "sending expire msg with seqNum " + seqNum + " and delay " + delay);
            CallbackHandler handler = getDefaultHandler();
            Message msg = handler.obtainMessage(8, seqNum, 0, netCap);
            handler.sendMessageDelayed(msg, delay);
        }
    }

    private boolean removeRequestForFeature(NetworkCapabilities netCap) {
        LegacyRequest l;
        synchronized (sLegacyRequests) {
            l = sLegacyRequests.remove(netCap);
        }
        if (l == null) {
            return false;
        }
        unregisterNetworkCallback(l.networkCallback);
        l.clearDnsBinding();
        return true;
    }

    public static NetworkCapabilities networkCapabilitiesForType(int type) {
        NetworkCapabilities nc = new NetworkCapabilities();
        int transport = sLegacyTypeToTransport.get(type, -1);
        if (transport == -1) {
            throw new IllegalArgumentException("unknown legacy type: " + type);
        }
        nc.addTransportType(transport);
        nc.addCapability(sLegacyTypeToCapability.get(type, 12));
        nc.maybeMarkCapabilitiesRestricted();
        return nc;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class PacketKeepaliveCallback {
        public void onStarted() {
        }

        public void onResumed() {
        }

        public void onStopped() {
        }

        public void onPaused() {
        }

        public void onError(int error) {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public class PacketKeepalive {
        public static final int BINDER_DIED = -10;
        public static final int ERROR_HARDWARE_ERROR = -31;
        public static final int ERROR_HARDWARE_UNSUPPORTED = -30;
        public static final int ERROR_INVALID_INTERVAL = -24;
        public static final int ERROR_INVALID_IP_ADDRESS = -21;
        public static final int ERROR_INVALID_LENGTH = -23;
        public static final int ERROR_INVALID_NETWORK = -20;
        public static final int ERROR_INVALID_PORT = -22;
        public static final int MIN_INTERVAL = 10;
        public static final int NATT_PORT = 4500;
        public static final int NO_KEEPALIVE = -1;
        public static final int SUCCESS = 0;
        private static final String TAG = "PacketKeepalive";
        private final ISocketKeepaliveCallback mCallback;
        private final ExecutorService mExecutor;
        private final Network mNetwork;

        public void stop() {
            try {
                this.mExecutor.execute(new Runnable() { // from class: android.net.ConnectivityManager$PacketKeepalive$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ConnectivityManager.PacketKeepalive.this.lambda$stop$0();
                    }
                });
            } catch (RejectedExecutionException e) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$stop$0() {
            try {
                ConnectivityManager.this.mService.stopKeepalive(this.mCallback);
            } catch (RemoteException e) {
                Log.e(TAG, "Error stopping packet keepalive: ", e);
                throw e.rethrowFromSystemServer();
            }
        }

        private PacketKeepalive(Network network, PacketKeepaliveCallback callback) {
            Objects.requireNonNull(network, "network cannot be null");
            Objects.requireNonNull(callback, "callback cannot be null");
            this.mNetwork = network;
            this.mExecutor = Executors.newSingleThreadExecutor();
            this.mCallback = new AnonymousClass1(ConnectivityManager.this, callback);
        }

        /* renamed from: android.net.ConnectivityManager$PacketKeepalive$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
        class AnonymousClass1 extends ISocketKeepaliveCallback.Stub {
            final /* synthetic */ PacketKeepaliveCallback val$callback;
            final /* synthetic */ ConnectivityManager val$this$0;

            AnonymousClass1(ConnectivityManager connectivityManager, PacketKeepaliveCallback packetKeepaliveCallback) {
                this.val$this$0 = connectivityManager;
                this.val$callback = packetKeepaliveCallback;
            }

            @Override // android.net.connectivity.android.net.ISocketKeepaliveCallback
            public void onStarted() {
                long token = Binder.clearCallingIdentity();
                try {
                    ExecutorService executorService = PacketKeepalive.this.mExecutor;
                    final PacketKeepaliveCallback packetKeepaliveCallback = this.val$callback;
                    executorService.execute(new Runnable() { // from class: android.net.ConnectivityManager$PacketKeepalive$1$$ExternalSyntheticLambda3
                        @Override // java.lang.Runnable
                        public final void run() {
                            ConnectivityManager.PacketKeepaliveCallback.this.onStarted();
                        }
                    });
                } finally {
                    Binder.restoreCallingIdentity(token);
                }
            }

            @Override // android.net.connectivity.android.net.ISocketKeepaliveCallback
            public void onResumed() {
                long token = Binder.clearCallingIdentity();
                try {
                    ExecutorService executorService = PacketKeepalive.this.mExecutor;
                    final PacketKeepaliveCallback packetKeepaliveCallback = this.val$callback;
                    executorService.execute(new Runnable() { // from class: android.net.ConnectivityManager$PacketKeepalive$1$$ExternalSyntheticLambda4
                        @Override // java.lang.Runnable
                        public final void run() {
                            ConnectivityManager.PacketKeepaliveCallback.this.onResumed();
                        }
                    });
                } finally {
                    Binder.restoreCallingIdentity(token);
                }
            }

            @Override // android.net.connectivity.android.net.ISocketKeepaliveCallback
            public void onStopped() {
                long token = Binder.clearCallingIdentity();
                try {
                    ExecutorService executorService = PacketKeepalive.this.mExecutor;
                    final PacketKeepaliveCallback packetKeepaliveCallback = this.val$callback;
                    executorService.execute(new Runnable() { // from class: android.net.ConnectivityManager$PacketKeepalive$1$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            ConnectivityManager.PacketKeepaliveCallback.this.onStopped();
                        }
                    });
                    Binder.restoreCallingIdentity(token);
                    PacketKeepalive.this.mExecutor.shutdown();
                } catch (Throwable th) {
                    Binder.restoreCallingIdentity(token);
                    throw th;
                }
            }

            @Override // android.net.connectivity.android.net.ISocketKeepaliveCallback
            public void onPaused() {
                long token = Binder.clearCallingIdentity();
                try {
                    ExecutorService executorService = PacketKeepalive.this.mExecutor;
                    final PacketKeepaliveCallback packetKeepaliveCallback = this.val$callback;
                    executorService.execute(new Runnable() { // from class: android.net.ConnectivityManager$PacketKeepalive$1$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            ConnectivityManager.PacketKeepaliveCallback.this.onPaused();
                        }
                    });
                    Binder.restoreCallingIdentity(token);
                    PacketKeepalive.this.mExecutor.shutdown();
                } catch (Throwable th) {
                    Binder.restoreCallingIdentity(token);
                    throw th;
                }
            }

            @Override // android.net.connectivity.android.net.ISocketKeepaliveCallback
            public void onError(final int error) {
                long token = Binder.clearCallingIdentity();
                try {
                    ExecutorService executorService = PacketKeepalive.this.mExecutor;
                    final PacketKeepaliveCallback packetKeepaliveCallback = this.val$callback;
                    executorService.execute(new Runnable() { // from class: android.net.ConnectivityManager$PacketKeepalive$1$$ExternalSyntheticLambda2
                        @Override // java.lang.Runnable
                        public final void run() {
                            ConnectivityManager.PacketKeepaliveCallback.this.onError(error);
                        }
                    });
                    Binder.restoreCallingIdentity(token);
                    PacketKeepalive.this.mExecutor.shutdown();
                } catch (Throwable th) {
                    Binder.restoreCallingIdentity(token);
                    throw th;
                }
            }

            @Override // android.net.connectivity.android.net.ISocketKeepaliveCallback
            public void onDataReceived() {
            }
        }
    }

    public PacketKeepalive startNattKeepalive(Network network, int intervalSeconds, PacketKeepaliveCallback callback, InetAddress srcAddr, int srcPort, InetAddress dstAddr) {
        PacketKeepalive k = new PacketKeepalive(network, callback);
        try {
            this.mService.startNattKeepalive(network, intervalSeconds, k.mCallback, srcAddr.getHostAddress(), srcPort, dstAddr.getHostAddress());
            return k;
        } catch (RemoteException e) {
            Log.e(TAG, "Error starting packet keepalive: ", e);
            throw e.rethrowFromSystemServer();
        }
    }

    private ParcelFileDescriptor createInvalidFd() {
        return ParcelFileDescriptor.adoptFd(-1);
    }

    public SocketKeepalive createSocketKeepalive(Network network, IpSecManager.UdpEncapsulationSocket socket, InetAddress source, InetAddress destination, Executor executor, SocketKeepalive.Callback callback) {
        ParcelFileDescriptor dup;
        try {
            dup = ParcelFileDescriptor.dup(socket.getFileDescriptor());
        } catch (IOException e) {
            dup = createInvalidFd();
        }
        return new NattSocketKeepalive(this.mService, network, dup, socket.getResourceId(), source, destination, executor, callback);
    }

    @SystemApi
    public SocketKeepalive createNattKeepalive(Network network, ParcelFileDescriptor pfd, InetAddress source, InetAddress destination, Executor executor, SocketKeepalive.Callback callback) {
        ParcelFileDescriptor dup;
        try {
            dup = pfd.dup();
        } catch (IOException e) {
            dup = createInvalidFd();
        }
        return new NattSocketKeepalive(this.mService, network, dup, -1, source, destination, executor, callback);
    }

    @SystemApi
    public SocketKeepalive createSocketKeepalive(Network network, Socket socket, Executor executor, SocketKeepalive.Callback callback) {
        ParcelFileDescriptor dup;
        try {
            dup = ParcelFileDescriptor.fromSocket(socket);
        } catch (UncheckedIOException e) {
            dup = createInvalidFd();
        }
        return new TcpSocketKeepalive(this.mService, network, dup, executor, callback);
    }

    public int[] getSupportedKeepalives() {
        try {
            return this.mService.getSupportedKeepalives();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @Deprecated
    public boolean requestRouteToHost(int networkType, int hostAddress) {
        return requestRouteToHostAddress(networkType, NetworkUtils.intToInetAddress(hostAddress));
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    @Deprecated
    public boolean requestRouteToHostAddress(int networkType, InetAddress hostAddress) {
        checkLegacyRoutingApiAccess();
        try {
            return this.mService.requestRouteToHostAddress(networkType, hostAddress.getAddress(), this.mContext.getOpPackageName(), getAttributionTag());
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    private String getAttributionTag() {
        return this.mContext.getAttributionTag();
    }

    @Deprecated
    public boolean getBackgroundDataSetting() {
        return true;
    }

    @Deprecated
    public void setBackgroundDataSetting(boolean allowBackgroundData) {
    }

    @Deprecated
    public boolean getMobileDataEnabled() {
        TelephonyManager tm = (TelephonyManager) this.mContext.getSystemService(TelephonyManager.class);
        if (tm == null) {
            Log.d(TAG, "getMobileDataEnabled()- remote exception retVal=false");
            return false;
        }
        int subId = SubscriptionManager.getDefaultDataSubscriptionId();
        Log.d(TAG, "getMobileDataEnabled()+ subId=" + subId);
        boolean retVal = tm.createForSubscriptionId(subId).isDataEnabled();
        Log.d(TAG, "getMobileDataEnabled()- subId=" + subId + " retVal=" + retVal);
        return retVal;
    }

    public void addDefaultNetworkActiveListener(final OnNetworkActiveListener l) {
        INetworkActivityListener rl = new INetworkActivityListener.Stub() { // from class: android.net.ConnectivityManager.1
            @Override // android.net.connectivity.android.net.INetworkActivityListener
            public void onNetworkActive() throws RemoteException {
                l.onNetworkActive();
            }
        };
        synchronized (this.mNetworkActivityListeners) {
            try {
                try {
                    this.mService.registerNetworkActivityListener(rl);
                    this.mNetworkActivityListeners.put(l, rl);
                } catch (RemoteException e) {
                    throw e.rethrowFromSystemServer();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void removeDefaultNetworkActiveListener(OnNetworkActiveListener l) {
        synchronized (this.mNetworkActivityListeners) {
            INetworkActivityListener rl = this.mNetworkActivityListeners.get(l);
            if (rl == null) {
                throw new IllegalArgumentException("Listener was not registered.");
            }
            try {
                this.mService.unregisterNetworkActivityListener(rl);
                this.mNetworkActivityListeners.remove(l);
            } catch (RemoteException e) {
                throw e.rethrowFromSystemServer();
            }
        }
    }

    public boolean isDefaultNetworkActive() {
        try {
            return this.mService.isDefaultNetworkActive();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public ConnectivityManager(Context context, IConnectivityManager service) {
        this(context, service, true);
    }

    private ConnectivityManager(Context context, IConnectivityManager service, boolean newStatic) {
        this.mEnabledConnectivityManagerFeaturesLock = new Object();
        this.mEnabledConnectivityManagerFeatures = null;
        this.mNetworkActivityListeners = new ArrayMap<>();
        this.mTetheringEventCallbacks = new ArrayMap<>();
        this.mQosCallbackConnections = new ArrayList();
        this.mContext = (Context) Objects.requireNonNull(context, "missing context");
        this.mService = (IConnectivityManager) Objects.requireNonNull(service, "missing IConnectivityManager");
        if (sInstance == null && newStatic) {
            Context appContext = this.mContext.getApplicationContext();
            sInstance = new ConnectivityManager(appContext != null ? appContext : context, service, false);
        }
    }

    public static ConnectivityManager from(Context context) {
        return (ConnectivityManager) context.getSystemService("connectivity");
    }

    public NetworkRequest getDefaultRequest() {
        try {
            return this.mService.getDefaultRequest();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    private static boolean checkAndNoteWriteSettingsOperation(Context context, int uid, String callingPackage, String callingAttributionTag, boolean throwException) {
        return Settings.checkAndNoteWriteSettingsOperation(context, uid, callingPackage, callingAttributionTag, throwException);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Deprecated
    public static ConnectivityManager getInstanceOrNull() {
        return sInstance;
    }

    @Deprecated
    private static ConnectivityManager getInstance() {
        if (getInstanceOrNull() == null) {
            throw new IllegalStateException("No ConnectivityManager yet constructed");
        }
        return getInstanceOrNull();
    }

    @Deprecated
    public String[] getTetherableIfaces() {
        return getTetheringManager().getTetherableIfaces();
    }

    @Deprecated
    public String[] getTetheredIfaces() {
        return getTetheringManager().getTetheredIfaces();
    }

    @Deprecated
    public String[] getTetheringErroredIfaces() {
        return getTetheringManager().getTetheringErroredIfaces();
    }

    @Deprecated
    public String[] getTetheredDhcpRanges() {
        throw new UnsupportedOperationException("getTetheredDhcpRanges is not supported");
    }

    @Deprecated
    public int tether(String iface) {
        return getTetheringManager().tether(iface);
    }

    @Deprecated
    public int untether(String iface) {
        return getTetheringManager().untether(iface);
    }

    @SystemApi
    public boolean isTetheringSupported() {
        return getTetheringManager().isTetheringSupported();
    }

    @SystemApi
    @Deprecated
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static abstract class OnStartTetheringCallback {
        public void onTetheringStarted() {
        }

        public void onTetheringFailed() {
        }
    }

    @SystemApi
    @Deprecated
    public void startTethering(int type, boolean showProvisioningUi, OnStartTetheringCallback callback) {
        startTethering(type, showProvisioningUi, callback, null);
    }

    @SystemApi
    @Deprecated
    public void startTethering(int type, boolean showProvisioningUi, final OnStartTetheringCallback callback, final Handler handler) {
        Objects.requireNonNull(callback, "OnStartTetheringCallback cannot be null.");
        Executor executor = new Executor() { // from class: android.net.ConnectivityManager.2
            @Override // java.util.concurrent.Executor
            public void execute(Runnable command) {
                if (handler == null) {
                    command.run();
                } else {
                    handler.post(command);
                }
            }
        };
        TetheringManager.StartTetheringCallback tetheringCallback = new TetheringManager.StartTetheringCallback() { // from class: android.net.ConnectivityManager.3
            public void onTetheringStarted() {
                callback.onTetheringStarted();
            }

            public void onTetheringFailed(int error) {
                callback.onTetheringFailed();
            }
        };
        TetheringManager.TetheringRequest request = new TetheringManager.TetheringRequest.Builder(type).setShouldShowEntitlementUi(showProvisioningUi).build();
        getTetheringManager().startTethering(request, executor, tetheringCallback);
    }

    @SystemApi
    @Deprecated
    public void stopTethering(int type) {
        getTetheringManager().stopTethering(type);
    }

    @SystemApi
    @Deprecated
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static abstract class OnTetheringEventCallback {
        public void onUpstreamChanged(Network network) {
        }
    }

    @SystemApi
    @Deprecated
    public void registerTetheringEventCallback(Executor executor, final OnTetheringEventCallback callback) {
        Objects.requireNonNull(callback, "OnTetheringEventCallback cannot be null.");
        TetheringManager.TetheringEventCallback tetherCallback = new TetheringManager.TetheringEventCallback() { // from class: android.net.ConnectivityManager.4
            public void onUpstreamChanged(Network network) {
                callback.onUpstreamChanged(network);
            }
        };
        synchronized (this.mTetheringEventCallbacks) {
            this.mTetheringEventCallbacks.put(callback, tetherCallback);
            getTetheringManager().registerTetheringEventCallback(executor, tetherCallback);
        }
    }

    @SystemApi
    @Deprecated
    public void unregisterTetheringEventCallback(OnTetheringEventCallback callback) {
        Objects.requireNonNull(callback, "The callback must be non-null");
        synchronized (this.mTetheringEventCallbacks) {
            TetheringManager.TetheringEventCallback tetherCallback = this.mTetheringEventCallbacks.remove(callback);
            getTetheringManager().unregisterTetheringEventCallback(tetherCallback);
        }
    }

    @Deprecated
    public String[] getTetherableUsbRegexs() {
        return getTetheringManager().getTetherableUsbRegexs();
    }

    @Deprecated
    public String[] getTetherableWifiRegexs() {
        return getTetheringManager().getTetherableWifiRegexs();
    }

    @Deprecated
    public String[] getTetherableBluetoothRegexs() {
        return getTetheringManager().getTetherableBluetoothRegexs();
    }

    @Deprecated
    public int setUsbTethering(boolean enable) {
        return getTetheringManager().setUsbTethering(enable);
    }

    @Deprecated
    public int getLastTetherError(String iface) {
        int error = getTetheringManager().getLastTetherError(iface);
        if (error == 16) {
            return 1;
        }
        return error;
    }

    /* renamed from: android.net.ConnectivityManager$5, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    class AnonymousClass5 extends ResultReceiver {
        final /* synthetic */ Executor val$executor;
        final /* synthetic */ OnTetheringEntitlementResultListener val$listener;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass5(Handler arg1, Executor executor, OnTetheringEntitlementResultListener onTetheringEntitlementResultListener) {
            super(arg1);
            this.val$executor = executor;
            this.val$listener = onTetheringEntitlementResultListener;
        }

        @Override // android.os.ResultReceiver
        protected void onReceiveResult(final int resultCode, Bundle resultData) {
            long token = Binder.clearCallingIdentity();
            try {
                Executor executor = this.val$executor;
                final OnTetheringEntitlementResultListener onTetheringEntitlementResultListener = this.val$listener;
                executor.execute(new Runnable() { // from class: android.net.ConnectivityManager$5$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ConnectivityManager.OnTetheringEntitlementResultListener.this.onTetheringEntitlementResult(resultCode);
                    }
                });
            } finally {
                Binder.restoreCallingIdentity(token);
            }
        }
    }

    @SystemApi
    @Deprecated
    public void getLatestTetheringEntitlementResult(int type, boolean showEntitlementUi, Executor executor, OnTetheringEntitlementResultListener listener) {
        Objects.requireNonNull(listener, "TetheringEntitlementResultListener cannot be null.");
        ResultReceiver wrappedListener = new AnonymousClass5(null, executor, listener);
        getTetheringManager().requestLatestTetheringEntitlementResult(type, wrappedListener, showEntitlementUi);
    }

    public void reportInetCondition(int networkType, int percentage) {
        printStackTrace();
        try {
            this.mService.reportInetCondition(networkType, percentage);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @Deprecated
    public void reportBadNetwork(Network network) {
        printStackTrace();
        try {
            this.mService.reportNetworkConnectivity(network, true);
            this.mService.reportNetworkConnectivity(network, false);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void reportNetworkConnectivity(Network network, boolean hasConnectivity) {
        printStackTrace();
        try {
            this.mService.reportNetworkConnectivity(network, hasConnectivity);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void setGlobalProxy(ProxyInfo p) {
        try {
            this.mService.setGlobalProxy(p);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public ProxyInfo getGlobalProxy() {
        try {
            return this.mService.getGlobalProxy();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public ProxyInfo getProxyForNetwork(Network network) {
        try {
            return this.mService.getProxyForNetwork(network);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public ProxyInfo getDefaultProxy() {
        return getProxyForNetwork(getBoundNetworkForProcess());
    }

    @Deprecated
    public boolean isNetworkSupported(int networkType) {
        try {
            return this.mService.isNetworkSupported(networkType);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean isActiveNetworkMetered() {
        try {
            return this.mService.isActiveNetworkMetered();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @Deprecated
    public void setProvisioningNotificationVisible(boolean visible, int networkType, String action) {
        try {
            this.mService.setProvisioningNotificationVisible(visible, networkType, action);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi
    public void setAirplaneMode(boolean enable) {
        try {
            this.mService.setAirplaneMode(enable);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi
    public int registerNetworkProvider(NetworkProvider provider) {
        if (provider.getProviderId() != -1) {
            throw new IllegalStateException("NetworkProviders can only be registered once");
        }
        try {
            int providerId = this.mService.registerNetworkProvider(provider.getMessenger(), provider.getName());
            provider.setProviderId(providerId);
            return provider.getProviderId();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi
    public void unregisterNetworkProvider(NetworkProvider provider) {
        try {
            this.mService.unregisterNetworkProvider(provider.getMessenger());
            provider.setProviderId(-1);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void offerNetwork(int providerId, NetworkScore score, NetworkCapabilities caps, INetworkOfferCallback callback) {
        try {
            this.mService.offerNetwork(providerId, (NetworkScore) Objects.requireNonNull(score, "null score"), (NetworkCapabilities) Objects.requireNonNull(caps, "null caps"), (INetworkOfferCallback) Objects.requireNonNull(callback, "null callback"));
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void unofferNetwork(INetworkOfferCallback callback) {
        try {
            this.mService.unofferNetwork((INetworkOfferCallback) Objects.requireNonNull(callback));
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void declareNetworkRequestUnfulfillable(NetworkRequest request) {
        try {
            this.mService.declareNetworkRequestUnfulfillable(request);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public Network registerNetworkAgent(INetworkAgent na, NetworkInfo ni, LinkProperties lp, NetworkCapabilities nc, NetworkScore score, NetworkAgentConfig config, int providerId) {
        return registerNetworkAgent(na, ni, lp, nc, null, score, config, providerId);
    }

    public Network registerNetworkAgent(INetworkAgent na, NetworkInfo ni, LinkProperties lp, NetworkCapabilities nc, LocalNetworkConfig localNetworkConfig, NetworkScore score, NetworkAgentConfig config, int providerId) {
        try {
            return this.mService.registerNetworkAgent(na, ni, lp, nc, score, localNetworkConfig, config, providerId);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class NetworkCallback {
        public static final int FLAG_INCLUDE_LOCATION_INFO = 1;
        public static final int FLAG_NONE = 0;
        private static final int VALID_FLAGS = 1;
        private final int mFlags;
        private NetworkRequest networkRequest;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
        public @interface Flag {
        }

        public NetworkCallback() {
            this(0);
        }

        public NetworkCallback(int flags) {
            if ((flags & 1) != flags) {
                throw new IllegalArgumentException("Invalid flags");
            }
            this.mFlags = flags;
        }

        public void onPreCheck(Network network) {
        }

        public final void onAvailable(Network network, NetworkCapabilities networkCapabilities, LinkProperties linkProperties, LocalNetworkInfo localInfo, int blocked) {
            onAvailable(network, networkCapabilities, linkProperties, blocked != 0);
            if (localInfo != null) {
                onLocalNetworkInfoChanged(network, localInfo);
            }
            onBlockedStatusChanged(network, blocked);
        }

        public void onAvailable(Network network, NetworkCapabilities networkCapabilities, LinkProperties linkProperties, boolean blocked) {
            onAvailable(network);
            if (!networkCapabilities.hasCapability(21)) {
                onNetworkSuspended(network);
            }
            onCapabilitiesChanged(network, networkCapabilities);
            onLinkPropertiesChanged(network, linkProperties);
        }

        public void onAvailable(Network network) {
        }

        public void onLosing(Network network, int maxMsToLive) {
        }

        public void onLost(Network network) {
        }

        public void onUnavailable() {
        }

        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        }

        public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        }

        public void onLocalNetworkInfoChanged(Network network, LocalNetworkInfo localNetworkInfo) {
        }

        public void onNetworkSuspended(Network network) {
        }

        public void onNetworkResumed(Network network) {
        }

        public void onBlockedStatusChanged(Network network, boolean blocked) {
        }

        @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
        public void onBlockedStatusChanged(Network network, int blocked) {
            onBlockedStatusChanged(network, blocked != 0);
        }
    }

    private static RuntimeException convertServiceException(ServiceSpecificException e) {
        switch (e.errorCode) {
            case 1:
                return new TooManyRequestsException();
            default:
                Log.w(TAG, "Unknown service error code " + e.errorCode);
                return new RuntimeException((Throwable) e);
        }
    }

    public static String getCallbackName(int whichCallback) {
        switch (whichCallback) {
            case 1:
                return "CALLBACK_PRECHECK";
            case 2:
                return "CALLBACK_AVAILABLE";
            case 3:
                return "CALLBACK_LOSING";
            case 4:
                return "CALLBACK_LOST";
            case 5:
                return "CALLBACK_UNAVAIL";
            case 6:
                return "CALLBACK_CAP_CHANGED";
            case 7:
                return "CALLBACK_IP_CHANGED";
            case 8:
                return "EXPIRE_LEGACY_REQUEST";
            case 9:
                return "CALLBACK_SUSPENDED";
            case 10:
                return "CALLBACK_RESUMED";
            case 11:
                return "CALLBACK_BLK_CHANGED";
            case 12:
                return "CALLBACK_LOCAL_NETWORK_INFO_CHANGED";
            default:
                return Integer.toString(whichCallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class CallbackHandler extends Handler {
        private static final boolean DBG = false;
        private static final String TAG = "ConnectivityManager.CallbackHandler";

        CallbackHandler(Looper looper) {
            super(looper);
        }

        CallbackHandler(Handler handler) {
            this(((Handler) Objects.requireNonNull(handler, "Handler cannot be null.")).getLooper());
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 8) {
                ConnectivityManager.sInstance.expireRequest((NetworkCapabilities) message.obj, message.arg1);
                return;
            }
            NetworkRequest request = (NetworkRequest) getObject(message, NetworkRequest.class);
            Network network = (Network) getObject(message, Network.class);
            synchronized (ConnectivityManager.sCallbacks) {
                NetworkCallback callback = (NetworkCallback) ConnectivityManager.sCallbacks.get(request);
                if (callback == null) {
                    Log.w(TAG, "callback not found for " + ConnectivityManager.getCallbackName(message.what) + " message");
                    return;
                }
                if (message.what == 5) {
                    ConnectivityManager.sCallbacks.remove(request);
                    callback.networkRequest = ConnectivityManager.ALREADY_UNREGISTERED;
                }
                switch (message.what) {
                    case 1:
                        callback.onPreCheck(network);
                        return;
                    case 2:
                        NetworkCapabilities cap = (NetworkCapabilities) getObject(message, NetworkCapabilities.class);
                        LinkProperties lp = (LinkProperties) getObject(message, LinkProperties.class);
                        LocalNetworkInfo lni = (LocalNetworkInfo) getObject(message, LocalNetworkInfo.class);
                        callback.onAvailable(network, cap, lp, lni, message.arg1);
                        return;
                    case 3:
                        callback.onLosing(network, message.arg1);
                        return;
                    case 4:
                        callback.onLost(network);
                        return;
                    case 5:
                        callback.onUnavailable();
                        return;
                    case 6:
                        NetworkCapabilities cap2 = (NetworkCapabilities) getObject(message, NetworkCapabilities.class);
                        callback.onCapabilitiesChanged(network, cap2);
                        return;
                    case 7:
                        LinkProperties lp2 = (LinkProperties) getObject(message, LinkProperties.class);
                        callback.onLinkPropertiesChanged(network, lp2);
                        return;
                    case 8:
                    default:
                        return;
                    case 9:
                        callback.onNetworkSuspended(network);
                        return;
                    case 10:
                        callback.onNetworkResumed(network);
                        return;
                    case 11:
                        callback.onBlockedStatusChanged(network, message.arg1);
                        return;
                    case 12:
                        LocalNetworkInfo info = (LocalNetworkInfo) getObject(message, LocalNetworkInfo.class);
                        callback.onLocalNetworkInfoChanged(network, info);
                        return;
                }
            }
        }

        private <T> T getObject(Message message, Class<T> cls) {
            return (T) message.getData().getParcelable(cls.getSimpleName());
        }
    }

    private CallbackHandler getDefaultHandler() {
        CallbackHandler callbackHandler;
        synchronized (sCallbacks) {
            if (sCallbackHandler == null) {
                sCallbackHandler = new CallbackHandler(ConnectivityThread.getInstanceLooper());
            }
            callbackHandler = sCallbackHandler;
        }
        return callbackHandler;
    }

    private NetworkRequest sendRequestForNetwork(int asUid, NetworkCapabilities need, NetworkCallback callback, int timeoutMs, NetworkRequest.Type reqType, int legacyType, CallbackHandler handler) {
        NetworkRequest request;
        printStackTrace();
        checkCallbackNotNull(callback);
        if (reqType != NetworkRequest.Type.TRACK_DEFAULT && reqType != NetworkRequest.Type.TRACK_SYSTEM_DEFAULT && need == null) {
            throw new IllegalArgumentException("null NetworkCapabilities");
        }
        String callingPackageName = this.mContext.getOpPackageName();
        try {
            synchronized (sCallbacks) {
                if (callback.networkRequest != null && callback.networkRequest != ALREADY_UNREGISTERED) {
                    Log.e(TAG, "NetworkCallback was already registered");
                }
                Messenger messenger = new Messenger(handler);
                Binder binder = new Binder();
                int callbackFlags = callback.mFlags;
                if (reqType == NetworkRequest.Type.LISTEN) {
                    request = this.mService.listenForNetwork(need, messenger, binder, callbackFlags, callingPackageName, getAttributionTag());
                } else {
                    request = this.mService.requestNetwork(asUid, need, reqType.ordinal(), messenger, timeoutMs, binder, legacyType, callbackFlags, callingPackageName, getAttributionTag());
                }
                if (request != null) {
                    sCallbacks.put(request, callback);
                }
                callback.networkRequest = request;
            }
            return request;
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        } catch (ServiceSpecificException e2) {
            throw convertServiceException(e2);
        }
    }

    private boolean isFeatureEnabled(long connectivityManagerFeature) {
        boolean z;
        synchronized (this.mEnabledConnectivityManagerFeaturesLock) {
            if (this.mEnabledConnectivityManagerFeatures == null) {
                try {
                    this.mEnabledConnectivityManagerFeatures = Long.valueOf(this.mService.getEnabledConnectivityManagerFeatures());
                } catch (RemoteException e) {
                    e.rethrowFromSystemServer();
                }
            }
            z = (this.mEnabledConnectivityManagerFeatures.longValue() & connectivityManagerFeature) != 0;
        }
        return z;
    }

    private NetworkRequest sendRequestForNetwork(NetworkCapabilities need, NetworkCallback callback, int timeoutMs, NetworkRequest.Type reqType, int legacyType, CallbackHandler handler) {
        return sendRequestForNetwork(-1, need, callback, timeoutMs, reqType, legacyType, handler);
    }

    @SystemApi
    public void requestNetwork(NetworkRequest request, int timeoutMs, int legacyType, Handler handler, NetworkCallback networkCallback) {
        if (legacyType == -1) {
            throw new IllegalArgumentException("TYPE_NONE is meaningless legacy type");
        }
        CallbackHandler cbHandler = new CallbackHandler(handler);
        NetworkCapabilities nc = request.networkCapabilities;
        sendRequestForNetwork(nc, networkCallback, timeoutMs, NetworkRequest.Type.REQUEST, legacyType, cbHandler);
    }

    public void requestNetwork(NetworkRequest request, NetworkCallback networkCallback) {
        requestNetwork(request, networkCallback, getDefaultHandler());
    }

    public void requestNetwork(NetworkRequest request, NetworkCallback networkCallback, Handler handler) {
        CallbackHandler cbHandler = new CallbackHandler(handler);
        NetworkCapabilities nc = request.networkCapabilities;
        sendRequestForNetwork(nc, networkCallback, 0, NetworkRequest.Type.REQUEST, -1, cbHandler);
    }

    public void requestNetwork(NetworkRequest request, NetworkCallback networkCallback, int timeoutMs) {
        checkTimeout(timeoutMs);
        NetworkCapabilities nc = request.networkCapabilities;
        sendRequestForNetwork(nc, networkCallback, timeoutMs, NetworkRequest.Type.REQUEST, -1, getDefaultHandler());
    }

    public void requestNetwork(NetworkRequest request, NetworkCallback networkCallback, Handler handler, int timeoutMs) {
        checkTimeout(timeoutMs);
        CallbackHandler cbHandler = new CallbackHandler(handler);
        NetworkCapabilities nc = request.networkCapabilities;
        sendRequestForNetwork(nc, networkCallback, timeoutMs, NetworkRequest.Type.REQUEST, -1, cbHandler);
    }

    public void requestNetwork(NetworkRequest request, PendingIntent operation) {
        printStackTrace();
        checkPendingIntentNotNull(operation);
        try {
            this.mService.pendingRequestForNetwork(request.networkCapabilities, operation, this.mContext.getOpPackageName(), getAttributionTag());
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        } catch (ServiceSpecificException e2) {
            throw convertServiceException(e2);
        }
    }

    public void releaseNetworkRequest(PendingIntent operation) {
        printStackTrace();
        checkPendingIntentNotNull(operation);
        try {
            this.mService.releasePendingNetworkRequest(operation);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    private static void checkPendingIntentNotNull(PendingIntent intent) {
        Objects.requireNonNull(intent, "PendingIntent cannot be null.");
    }

    private static void checkCallbackNotNull(NetworkCallback callback) {
        Objects.requireNonNull(callback, "null NetworkCallback");
    }

    private static void checkTimeout(int timeoutMs) {
        if (timeoutMs <= 0) {
            throw new IllegalArgumentException("timeoutMs must be strictly positive.");
        }
    }

    public void registerNetworkCallback(NetworkRequest request, NetworkCallback networkCallback) {
        registerNetworkCallback(request, networkCallback, getDefaultHandler());
    }

    public void registerNetworkCallback(NetworkRequest request, NetworkCallback networkCallback, Handler handler) {
        CallbackHandler cbHandler = new CallbackHandler(handler);
        NetworkCapabilities nc = request.networkCapabilities;
        sendRequestForNetwork(nc, networkCallback, 0, NetworkRequest.Type.LISTEN, -1, cbHandler);
    }

    public void registerNetworkCallback(NetworkRequest request, PendingIntent operation) {
        printStackTrace();
        checkPendingIntentNotNull(operation);
        try {
            this.mService.pendingListenForNetwork(request.networkCapabilities, operation, this.mContext.getOpPackageName(), getAttributionTag());
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        } catch (ServiceSpecificException e2) {
            throw convertServiceException(e2);
        }
    }

    public void registerDefaultNetworkCallback(NetworkCallback networkCallback) {
        registerDefaultNetworkCallback(networkCallback, getDefaultHandler());
    }

    public void registerDefaultNetworkCallback(NetworkCallback networkCallback, Handler handler) {
        registerDefaultNetworkCallbackForUid(-1, networkCallback, handler);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void registerDefaultNetworkCallbackForUid(int uid, NetworkCallback networkCallback, Handler handler) {
        CallbackHandler cbHandler = new CallbackHandler(handler);
        sendRequestForNetwork(uid, null, networkCallback, 0, NetworkRequest.Type.TRACK_DEFAULT, -1, cbHandler);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void registerSystemDefaultNetworkCallback(NetworkCallback networkCallback, Handler handler) {
        CallbackHandler cbHandler = new CallbackHandler(handler);
        sendRequestForNetwork(null, networkCallback, 0, NetworkRequest.Type.TRACK_SYSTEM_DEFAULT, -1, cbHandler);
    }

    public void registerBestMatchingNetworkCallback(NetworkRequest request, NetworkCallback networkCallback, Handler handler) {
        NetworkCapabilities nc = request.networkCapabilities;
        CallbackHandler cbHandler = new CallbackHandler(handler);
        sendRequestForNetwork(nc, networkCallback, 0, NetworkRequest.Type.LISTEN_FOR_BEST, -1, cbHandler);
    }

    public boolean requestBandwidthUpdate(Network network) {
        try {
            return this.mService.requestBandwidthUpdate(network);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void unregisterNetworkCallback(NetworkCallback networkCallback) {
        printStackTrace();
        checkCallbackNotNull(networkCallback);
        List<NetworkRequest> reqs = new ArrayList<>();
        synchronized (sCallbacks) {
            if (networkCallback.networkRequest == null) {
                throw new IllegalArgumentException("NetworkCallback was not registered");
            }
            if (networkCallback.networkRequest == ALREADY_UNREGISTERED) {
                Log.d(TAG, "NetworkCallback was already unregistered");
                return;
            }
            for (Map.Entry<NetworkRequest, NetworkCallback> e : sCallbacks.entrySet()) {
                if (e.getValue() == networkCallback) {
                    reqs.add(e.getKey());
                }
            }
            for (NetworkRequest r : reqs) {
                try {
                    this.mService.releaseNetworkRequest(r);
                    sCallbacks.remove(r);
                } catch (RemoteException e2) {
                    throw e2.rethrowFromSystemServer();
                }
            }
            networkCallback.networkRequest = ALREADY_UNREGISTERED;
        }
    }

    public void unregisterNetworkCallback(PendingIntent operation) {
        releaseNetworkRequest(operation);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void setAcceptUnvalidated(Network network, boolean accept, boolean always) {
        try {
            this.mService.setAcceptUnvalidated(network, accept, always);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void setAcceptPartialConnectivity(Network network, boolean accept, boolean always) {
        try {
            this.mService.setAcceptPartialConnectivity(network, accept, always);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void setAvoidUnvalidated(Network network) {
        try {
            this.mService.setAvoidUnvalidated(network);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public void setTestAllowBadWifiUntil(long timeMs) {
        try {
            this.mService.setTestAllowBadWifiUntil(timeMs);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void startCaptivePortalApp(Network network) {
        try {
            this.mService.startCaptivePortalApp(network);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi
    public void startCaptivePortalApp(Network network, Bundle appExtras) {
        try {
            this.mService.startCaptivePortalAppInternal(network, appExtras);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi
    public boolean shouldAvoidBadWifi() {
        try {
            return this.mService.shouldAvoidBadWifi();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public int getMultipathPreference(Network network) {
        try {
            return this.mService.getMultipathPreference(network);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void factoryReset() {
        try {
            this.mService.factoryReset();
            getTetheringManager().stopAllTethering();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean bindProcessToNetwork(Network network) {
        return setProcessDefaultNetwork(network);
    }

    @Deprecated
    public static boolean setProcessDefaultNetwork(Network network) {
        int netId = network == null ? 0 : network.netId;
        boolean isSameNetId = netId == NetworkUtils.getBoundNetworkForProcess();
        if (netId != 0) {
            netId = network.getNetIdForResolv();
        }
        if (!NetworkUtils.bindProcessToNetwork(netId)) {
            return false;
        }
        if (!isSameNetId) {
            try {
                Proxy.setHttpProxyConfiguration(getInstance().getDefaultProxy());
            } catch (SecurityException e) {
                Log.e(TAG, "Can't set proxy properties", e);
            }
            InetAddress.clearDnsCache();
            NetworkEventDispatcher.getInstance().dispatchNetworkConfigurationChange();
        }
        return true;
    }

    public Network getBoundNetworkForProcess() {
        return getProcessDefaultNetwork();
    }

    @Deprecated
    public static Network getProcessDefaultNetwork() {
        int netId = NetworkUtils.getBoundNetworkForProcess();
        if (netId == 0) {
            return null;
        }
        return new Network(netId);
    }

    private void unsupportedStartingFrom(int version) {
        if (Process.myUid() != 1000 && this.mContext.getApplicationInfo().targetSdkVersion >= version) {
            throw new UnsupportedOperationException("This method is not supported in target SDK version " + version + " and above");
        }
    }

    private void checkLegacyRoutingApiAccess() {
        unsupportedStartingFrom(23);
    }

    @Deprecated
    public static boolean setProcessDefaultNetworkForHostResolution(Network network) {
        return NetworkUtils.bindProcessToNetworkForHostResolution(network == null ? 0 : network.getNetIdForResolv());
    }

    public int getRestrictBackgroundStatus() {
        try {
            return this.mService.getRestrictBackgroundStatusByCaller();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public byte[] getNetworkWatchlistConfigHash() {
        try {
            return this.mService.getNetworkWatchlistConfigHash();
        } catch (RemoteException e) {
            Log.e(TAG, "Unable to get watchlist config hash");
            throw e.rethrowFromSystemServer();
        }
    }

    public int getConnectionOwnerUid(int protocol, InetSocketAddress local, InetSocketAddress remote) {
        ConnectionInfo connectionInfo = new ConnectionInfo(protocol, local, remote);
        try {
            return this.mService.getConnectionOwnerUid(connectionInfo);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    private void printStackTrace() {
        String stackTrace;
        if (DEBUG) {
            StackTraceElement[] callStack = Thread.currentThread().getStackTrace();
            StringBuffer sb = new StringBuffer();
            for (int i = 3; i < callStack.length && (stackTrace = callStack[i].toString()) != null && !stackTrace.contains("android.os"); i++) {
                sb.append(" [").append(stackTrace).append("]");
            }
            Log.d(TAG, "StackLog:" + sb.toString());
        }
    }

    public TestNetworkManager startOrGetTestNetworkManager() {
        try {
            IBinder tnBinder = this.mService.startOrGetTestNetworkService();
            return new TestNetworkManager(ITestNetworkManager.Stub.asInterface(tnBinder));
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public ConnectivityDiagnosticsManager createDiagnosticsManager() {
        return new ConnectivityDiagnosticsManager(this.mContext, this.mService);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void simulateDataStall(int detectionMethod, long timestampMillis, Network network, PersistableBundle extras) {
        try {
            this.mService.simulateDataStall(detectionMethod, timestampMillis, network, extras);
        } catch (RemoteException e) {
            e.rethrowFromSystemServer();
        }
    }

    @SystemApi
    public void registerQosCallback(QosSocketInfo socketInfo, Executor executor, QosCallback callback) {
        Objects.requireNonNull(socketInfo, "socketInfo must be non-null");
        Objects.requireNonNull(executor, "executor must be non-null");
        Objects.requireNonNull(callback, "callback must be non-null");
        try {
            synchronized (this.mQosCallbackConnections) {
                if (getQosCallbackConnection(callback) == null) {
                    QosCallbackConnection connection = new QosCallbackConnection(this, callback, executor);
                    this.mQosCallbackConnections.add(connection);
                    this.mService.registerQosSocketCallback(socketInfo, connection);
                } else {
                    Log.e(TAG, "registerQosCallback: Callback already registered");
                    throw new QosCallback.QosCallbackRegistrationException();
                }
            }
        } catch (RemoteException e) {
            Log.e(TAG, "registerQosCallback: Error while registering ", e);
            unregisterQosCallback(callback);
            e.rethrowFromSystemServer();
        } catch (ServiceSpecificException e2) {
            Log.e(TAG, "registerQosCallback: Error while registering ", e2);
            unregisterQosCallback(callback);
            throw convertServiceException(e2);
        }
    }

    @SystemApi
    public void unregisterQosCallback(QosCallback callback) {
        Objects.requireNonNull(callback, "The callback must be non-null");
        try {
            synchronized (this.mQosCallbackConnections) {
                QosCallbackConnection connection = getQosCallbackConnection(callback);
                if (connection != null) {
                    connection.stopReceivingMessages();
                    this.mService.unregisterQosCallback(connection);
                    this.mQosCallbackConnections.remove(connection);
                } else {
                    Log.d(TAG, "unregisterQosCallback: Callback not registered");
                }
            }
        } catch (RemoteException e) {
            Log.e(TAG, "unregisterQosCallback: Error while unregistering ", e);
            e.rethrowFromSystemServer();
        }
    }

    private QosCallbackConnection getQosCallbackConnection(QosCallback callback) {
        for (QosCallbackConnection connection : this.mQosCallbackConnections) {
            if (connection.getCallback() == callback) {
                return connection;
            }
        }
        return null;
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void requestBackgroundNetwork(NetworkRequest request, NetworkCallback networkCallback, Handler handler) {
        NetworkCapabilities nc = request.networkCapabilities;
        sendRequestForNetwork(nc, networkCallback, 0, NetworkRequest.Type.BACKGROUND_REQUEST, -1, new CallbackHandler(handler));
    }

    @SystemApi
    public void setOemNetworkPreference(OemNetworkPreferences preference, final Executor executor, final Runnable listener) {
        Objects.requireNonNull(preference, "OemNetworkPreferences must be non-null");
        if (listener != null) {
            Objects.requireNonNull(executor, "Executor must be non-null");
        }
        IOnCompleteListener listenerInternal = listener == null ? null : new IOnCompleteListener.Stub() { // from class: android.net.ConnectivityManager.6
            @Override // android.net.connectivity.android.net.IOnCompleteListener
            public void onComplete() {
                Executor executor2 = executor;
                Runnable runnable = listener;
                Objects.requireNonNull(runnable);
                executor2.execute(new ConnectivityManager$6$$ExternalSyntheticLambda0(runnable));
            }
        };
        try {
            this.mService.setOemNetworkPreference(preference, listenerInternal);
        } catch (RemoteException e) {
            Log.e(TAG, "setOemNetworkPreference() failed for preference: " + preference.toString());
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    @Deprecated
    public void setProfileNetworkPreference(UserHandle profile, int preference, Executor executor, Runnable listener) {
        ProfileNetworkPreference.Builder preferenceBuilder = new ProfileNetworkPreference.Builder();
        preferenceBuilder.setPreference(preference);
        if (preference != 0) {
            preferenceBuilder.setPreferenceEnterpriseId(1);
        }
        setProfileNetworkPreferences(profile, List.of(preferenceBuilder.build()), executor, listener);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void setProfileNetworkPreferences(UserHandle profile, List<ProfileNetworkPreference> profileNetworkPreferences, final Executor executor, final Runnable listener) {
        IOnCompleteListener proxy;
        if (listener != null) {
            Objects.requireNonNull(executor, "Pass a non-null executor, or a null listener");
        }
        if (listener == null) {
            proxy = null;
        } else {
            proxy = new IOnCompleteListener.Stub() { // from class: android.net.ConnectivityManager.7
                @Override // android.net.connectivity.android.net.IOnCompleteListener
                public void onComplete() {
                    Executor executor2 = executor;
                    Runnable runnable = listener;
                    Objects.requireNonNull(runnable);
                    executor2.execute(new ConnectivityManager$6$$ExternalSyntheticLambda0(runnable));
                }
            };
        }
        try {
            this.mService.setProfileNetworkPreferences(profile, profileNetworkPreferences, proxy);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public static Range<Integer> getIpSecNetIdRange() {
        return new Range<>(Integer.valueOf(TUN_INTF_NETID_START), 65535);
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void setDataSaverEnabled(boolean enable) {
        try {
            this.mService.setDataSaverEnabled(enable);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void addUidToMeteredNetworkAllowList(int uid) {
        try {
            this.mService.setUidFirewallRule(10, uid, 1);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void removeUidFromMeteredNetworkAllowList(int uid) {
        try {
            this.mService.setUidFirewallRule(10, uid, 2);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void addUidToMeteredNetworkDenyList(int uid) {
        try {
            this.mService.setUidFirewallRule(11, uid, 2);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void removeUidFromMeteredNetworkDenyList(int uid) {
        try {
            this.mService.setUidFirewallRule(11, uid, 1);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void setUidFirewallRule(int chain, int uid, int rule) {
        try {
            this.mService.setUidFirewallRule(chain, uid, rule);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public int getUidFirewallRule(int chain, int uid) {
        try {
            return this.mService.getUidFirewallRule(chain, uid);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void setFirewallChainEnabled(int chain, boolean enable) {
        try {
            this.mService.setFirewallChainEnabled(chain, enable);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public boolean getFirewallChainEnabled(int chain) {
        try {
            return this.mService.getFirewallChainEnabled(chain);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public void replaceFirewallChain(int chain, int[] uids) {
        Objects.requireNonNull(uids);
        try {
            this.mService.replaceFirewallChain(chain, uids);
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    @SystemApi(client = SystemApi.Client.MODULE_LIBRARIES)
    public boolean isUidNetworkingBlocked(int uid, boolean isNetworkMetered) {
        if (!SdkLevel.isAtLeastU()) {
            throw new IllegalStateException("isUidNetworkingBlocked is not supported on pre-U devices");
        }
        NetworkStackBpfNetMaps reader = NetworkStackBpfNetMaps.getInstance();
        return reader.isUidNetworkingBlocked(uid, isNetworkMetered);
    }

    public IBinder getCompanionDeviceManagerProxyService() {
        try {
            return this.mService.getCompanionDeviceManagerProxyService();
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }

    public RoutingCoordinatorManager getRoutingCoordinatorManager() {
        RoutingCoordinatorManager routingCoordinatorManager;
        try {
            synchronized (sRoutingCoordinatorManagerLock) {
                if (sRoutingCoordinatorManager == null) {
                    sRoutingCoordinatorManager = new RoutingCoordinatorManager(this.mContext, IRoutingCoordinator.Stub.asInterface(this.mService.getRoutingCoordinatorService()));
                }
                routingCoordinatorManager = sRoutingCoordinatorManager;
            }
            return routingCoordinatorManager;
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }
}
