package android.net;

import android.app.PendingIntent;
import android.net.IConnectivityDiagnosticsCallback;
import android.net.INetworkAgent;
import android.net.connectivity.android.net.ConnectionInfo;
import android.net.connectivity.android.net.INetworkActivityListener;
import android.net.connectivity.android.net.INetworkOfferCallback;
import android.net.connectivity.android.net.IOnCompleteListener;
import android.net.connectivity.android.net.IQosCallback;
import android.net.connectivity.android.net.ISocketKeepaliveCallback;
import android.net.connectivity.android.net.LocalNetworkConfig;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Messenger;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.PersistableBundle;
import android.os.RemoteException;
import android.os.UserHandle;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public interface IConnectivityManager extends IInterface {
    void declareNetworkRequestUnfulfillable(NetworkRequest networkRequest) throws RemoteException;

    void factoryReset() throws RemoteException;

    LinkProperties getActiveLinkProperties() throws RemoteException;

    Network getActiveNetwork() throws RemoteException;

    Network getActiveNetworkForUid(int i, boolean z) throws RemoteException;

    NetworkInfo getActiveNetworkInfo() throws RemoteException;

    NetworkInfo getActiveNetworkInfoForUid(int i, boolean z) throws RemoteException;

    NetworkInfo[] getAllNetworkInfo() throws RemoteException;

    NetworkState[] getAllNetworkState() throws RemoteException;

    List<NetworkStateSnapshot> getAllNetworkStateSnapshots() throws RemoteException;

    Network[] getAllNetworks() throws RemoteException;

    String getCaptivePortalServerUrl() throws RemoteException;

    IBinder getCompanionDeviceManagerProxyService() throws RemoteException;

    int getConnectionOwnerUid(ConnectionInfo connectionInfo) throws RemoteException;

    NetworkCapabilities[] getDefaultNetworkCapabilitiesForUser(int i, String str, String str2) throws RemoteException;

    NetworkRequest getDefaultRequest() throws RemoteException;

    long getEnabledConnectivityManagerFeatures() throws RemoteException;

    boolean getFirewallChainEnabled(int i) throws RemoteException;

    ProxyInfo getGlobalProxy() throws RemoteException;

    int getLastTetherError(String str) throws RemoteException;

    LinkProperties getLinkProperties(Network network) throws RemoteException;

    LinkProperties getLinkPropertiesForType(int i) throws RemoteException;

    int getMultipathPreference(Network network) throws RemoteException;

    NetworkCapabilities getNetworkCapabilities(Network network, String str, String str2) throws RemoteException;

    Network getNetworkForType(int i) throws RemoteException;

    NetworkInfo getNetworkInfo(int i) throws RemoteException;

    NetworkInfo getNetworkInfoForUid(Network network, int i, boolean z) throws RemoteException;

    byte[] getNetworkWatchlistConfigHash() throws RemoteException;

    ProxyInfo getProxyForNetwork(Network network) throws RemoteException;

    LinkProperties getRedactedLinkPropertiesForPackage(LinkProperties linkProperties, int i, String str, String str2) throws RemoteException;

    NetworkCapabilities getRedactedNetworkCapabilitiesForPackage(NetworkCapabilities networkCapabilities, int i, String str, String str2) throws RemoteException;

    int getRestoreDefaultNetworkDelay(int i) throws RemoteException;

    int getRestrictBackgroundStatusByCaller() throws RemoteException;

    IBinder getRoutingCoordinatorService() throws RemoteException;

    int[] getSupportedKeepalives() throws RemoteException;

    String[] getTetherableIfaces() throws RemoteException;

    String[] getTetherableUsbRegexs() throws RemoteException;

    String[] getTetherableWifiRegexs() throws RemoteException;

    String[] getTetheredIfaces() throws RemoteException;

    String[] getTetheringErroredIfaces() throws RemoteException;

    int getUidFirewallRule(int i, int i2) throws RemoteException;

    boolean isActiveNetworkMetered() throws RemoteException;

    boolean isDefaultNetworkActive() throws RemoteException;

    boolean isNetworkSupported(int i) throws RemoteException;

    NetworkRequest listenForNetwork(NetworkCapabilities networkCapabilities, Messenger messenger, IBinder iBinder, int i, String str, String str2) throws RemoteException;

    void offerNetwork(int i, NetworkScore networkScore, NetworkCapabilities networkCapabilities, INetworkOfferCallback iNetworkOfferCallback) throws RemoteException;

    void pendingListenForNetwork(NetworkCapabilities networkCapabilities, PendingIntent pendingIntent, String str, String str2) throws RemoteException;

    NetworkRequest pendingRequestForNetwork(NetworkCapabilities networkCapabilities, PendingIntent pendingIntent, String str, String str2) throws RemoteException;

    void registerConnectivityDiagnosticsCallback(IConnectivityDiagnosticsCallback iConnectivityDiagnosticsCallback, NetworkRequest networkRequest, String str) throws RemoteException;

    void registerNetworkActivityListener(INetworkActivityListener iNetworkActivityListener) throws RemoteException;

    Network registerNetworkAgent(INetworkAgent iNetworkAgent, NetworkInfo networkInfo, LinkProperties linkProperties, NetworkCapabilities networkCapabilities, NetworkScore networkScore, LocalNetworkConfig localNetworkConfig, NetworkAgentConfig networkAgentConfig, int i) throws RemoteException;

    int registerNetworkProvider(Messenger messenger, String str) throws RemoteException;

    void registerQosSocketCallback(QosSocketInfo qosSocketInfo, IQosCallback iQosCallback) throws RemoteException;

    void releaseNetworkRequest(NetworkRequest networkRequest) throws RemoteException;

    void releasePendingNetworkRequest(PendingIntent pendingIntent) throws RemoteException;

    void replaceFirewallChain(int i, int[] iArr) throws RemoteException;

    void reportInetCondition(int i, int i2) throws RemoteException;

    void reportNetworkConnectivity(Network network, boolean z) throws RemoteException;

    boolean requestBandwidthUpdate(Network network) throws RemoteException;

    NetworkRequest requestNetwork(int i, NetworkCapabilities networkCapabilities, int i2, Messenger messenger, int i3, IBinder iBinder, int i4, int i5, String str, String str2) throws RemoteException;

    boolean requestRouteToHostAddress(int i, byte[] bArr, String str, String str2) throws RemoteException;

    void setAcceptPartialConnectivity(Network network, boolean z, boolean z2) throws RemoteException;

    void setAcceptUnvalidated(Network network, boolean z, boolean z2) throws RemoteException;

    void setAirplaneMode(boolean z) throws RemoteException;

    void setAvoidUnvalidated(Network network) throws RemoteException;

    void setDataSaverEnabled(boolean z) throws RemoteException;

    void setFirewallChainEnabled(int i, boolean z) throws RemoteException;

    void setGlobalProxy(ProxyInfo proxyInfo) throws RemoteException;

    void setLegacyLockdownVpnEnabled(boolean z) throws RemoteException;

    void setOemNetworkPreference(OemNetworkPreferences oemNetworkPreferences, IOnCompleteListener iOnCompleteListener) throws RemoteException;

    void setProfileNetworkPreferences(UserHandle userHandle, List<ProfileNetworkPreference> list, IOnCompleteListener iOnCompleteListener) throws RemoteException;

    void setProvisioningNotificationVisible(boolean z, int i, String str) throws RemoteException;

    void setRequireVpnForUids(boolean z, UidRange[] uidRangeArr) throws RemoteException;

    void setTestAllowBadWifiUntil(long j) throws RemoteException;

    void setTestLowTcpPollingTimerForKeepalive(long j) throws RemoteException;

    void setUidFirewallRule(int i, int i2, int i3) throws RemoteException;

    void setVpnNetworkPreference(String str, UidRange[] uidRangeArr) throws RemoteException;

    boolean shouldAvoidBadWifi() throws RemoteException;

    void simulateDataStall(int i, long j, Network network, PersistableBundle persistableBundle) throws RemoteException;

    void startCaptivePortalApp(Network network) throws RemoteException;

    void startCaptivePortalAppInternal(Network network, Bundle bundle) throws RemoteException;

    void startNattKeepalive(Network network, int i, ISocketKeepaliveCallback iSocketKeepaliveCallback, String str, int i2, String str2) throws RemoteException;

    void startNattKeepaliveWithFd(Network network, ParcelFileDescriptor parcelFileDescriptor, int i, int i2, ISocketKeepaliveCallback iSocketKeepaliveCallback, String str, String str2, boolean z, Network network2) throws RemoteException;

    IBinder startOrGetTestNetworkService() throws RemoteException;

    void startTcpKeepalive(Network network, ParcelFileDescriptor parcelFileDescriptor, int i, ISocketKeepaliveCallback iSocketKeepaliveCallback) throws RemoteException;

    void stopKeepalive(ISocketKeepaliveCallback iSocketKeepaliveCallback) throws RemoteException;

    void systemReady() throws RemoteException;

    void unofferNetwork(INetworkOfferCallback iNetworkOfferCallback) throws RemoteException;

    void unregisterConnectivityDiagnosticsCallback(IConnectivityDiagnosticsCallback iConnectivityDiagnosticsCallback) throws RemoteException;

    void unregisterNetworkActivityListener(INetworkActivityListener iNetworkActivityListener) throws RemoteException;

    void unregisterNetworkProvider(Messenger messenger) throws RemoteException;

    void unregisterQosCallback(IQosCallback iQosCallback) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class Default implements IConnectivityManager {
        @Override // android.net.IConnectivityManager
        public Network getActiveNetwork() throws RemoteException {
            return null;
        }

        @Override // android.net.IConnectivityManager
        public Network getActiveNetworkForUid(int uid, boolean ignoreBlocked) throws RemoteException {
            return null;
        }

        @Override // android.net.IConnectivityManager
        public NetworkInfo getActiveNetworkInfo() throws RemoteException {
            return null;
        }

        @Override // android.net.IConnectivityManager
        public NetworkInfo getActiveNetworkInfoForUid(int uid, boolean ignoreBlocked) throws RemoteException {
            return null;
        }

        @Override // android.net.IConnectivityManager
        public NetworkInfo getNetworkInfo(int networkType) throws RemoteException {
            return null;
        }

        @Override // android.net.IConnectivityManager
        public NetworkInfo getNetworkInfoForUid(Network network, int uid, boolean ignoreBlocked) throws RemoteException {
            return null;
        }

        @Override // android.net.IConnectivityManager
        public NetworkInfo[] getAllNetworkInfo() throws RemoteException {
            return null;
        }

        @Override // android.net.IConnectivityManager
        public Network getNetworkForType(int networkType) throws RemoteException {
            return null;
        }

        @Override // android.net.IConnectivityManager
        public Network[] getAllNetworks() throws RemoteException {
            return null;
        }

        @Override // android.net.IConnectivityManager
        public NetworkCapabilities[] getDefaultNetworkCapabilitiesForUser(int userId, String callingPackageName, String callingAttributionTag) throws RemoteException {
            return null;
        }

        @Override // android.net.IConnectivityManager
        public boolean isNetworkSupported(int networkType) throws RemoteException {
            return false;
        }

        @Override // android.net.IConnectivityManager
        public LinkProperties getActiveLinkProperties() throws RemoteException {
            return null;
        }

        @Override // android.net.IConnectivityManager
        public LinkProperties getLinkPropertiesForType(int networkType) throws RemoteException {
            return null;
        }

        @Override // android.net.IConnectivityManager
        public LinkProperties getLinkProperties(Network network) throws RemoteException {
            return null;
        }

        @Override // android.net.IConnectivityManager
        public LinkProperties getRedactedLinkPropertiesForPackage(LinkProperties lp, int uid, String packageName, String callingAttributionTag) throws RemoteException {
            return null;
        }

        @Override // android.net.IConnectivityManager
        public NetworkCapabilities getNetworkCapabilities(Network network, String callingPackageName, String callingAttributionTag) throws RemoteException {
            return null;
        }

        @Override // android.net.IConnectivityManager
        public NetworkCapabilities getRedactedNetworkCapabilitiesForPackage(NetworkCapabilities nc, int uid, String callingPackageName, String callingAttributionTag) throws RemoteException {
            return null;
        }

        @Override // android.net.IConnectivityManager
        public NetworkState[] getAllNetworkState() throws RemoteException {
            return null;
        }

        @Override // android.net.IConnectivityManager
        public List<NetworkStateSnapshot> getAllNetworkStateSnapshots() throws RemoteException {
            return null;
        }

        @Override // android.net.IConnectivityManager
        public boolean isActiveNetworkMetered() throws RemoteException {
            return false;
        }

        @Override // android.net.IConnectivityManager
        public boolean requestRouteToHostAddress(int networkType, byte[] hostAddress, String callingPackageName, String callingAttributionTag) throws RemoteException {
            return false;
        }

        @Override // android.net.IConnectivityManager
        public int getLastTetherError(String iface) throws RemoteException {
            return 0;
        }

        @Override // android.net.IConnectivityManager
        public String[] getTetherableIfaces() throws RemoteException {
            return null;
        }

        @Override // android.net.IConnectivityManager
        public String[] getTetheredIfaces() throws RemoteException {
            return null;
        }

        @Override // android.net.IConnectivityManager
        public String[] getTetheringErroredIfaces() throws RemoteException {
            return null;
        }

        @Override // android.net.IConnectivityManager
        public String[] getTetherableUsbRegexs() throws RemoteException {
            return null;
        }

        @Override // android.net.IConnectivityManager
        public String[] getTetherableWifiRegexs() throws RemoteException {
            return null;
        }

        @Override // android.net.IConnectivityManager
        public void reportInetCondition(int networkType, int percentage) throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public void reportNetworkConnectivity(Network network, boolean hasConnectivity) throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public ProxyInfo getGlobalProxy() throws RemoteException {
            return null;
        }

        @Override // android.net.IConnectivityManager
        public void setGlobalProxy(ProxyInfo p) throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public ProxyInfo getProxyForNetwork(Network nework) throws RemoteException {
            return null;
        }

        @Override // android.net.IConnectivityManager
        public void setRequireVpnForUids(boolean requireVpn, UidRange[] ranges) throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public void setLegacyLockdownVpnEnabled(boolean enabled) throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public void setProvisioningNotificationVisible(boolean visible, int networkType, String action) throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public void setAirplaneMode(boolean enable) throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public boolean requestBandwidthUpdate(Network network) throws RemoteException {
            return false;
        }

        @Override // android.net.IConnectivityManager
        public int registerNetworkProvider(Messenger messenger, String name) throws RemoteException {
            return 0;
        }

        @Override // android.net.IConnectivityManager
        public void unregisterNetworkProvider(Messenger messenger) throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public void declareNetworkRequestUnfulfillable(NetworkRequest request) throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public Network registerNetworkAgent(INetworkAgent na, NetworkInfo ni, LinkProperties lp, NetworkCapabilities nc, NetworkScore score, LocalNetworkConfig localNetworkConfig, NetworkAgentConfig config, int factorySerialNumber) throws RemoteException {
            return null;
        }

        @Override // android.net.IConnectivityManager
        public NetworkRequest requestNetwork(int uid, NetworkCapabilities networkCapabilities, int reqType, Messenger messenger, int timeoutSec, IBinder binder, int legacy, int callbackFlags, String callingPackageName, String callingAttributionTag) throws RemoteException {
            return null;
        }

        @Override // android.net.IConnectivityManager
        public NetworkRequest pendingRequestForNetwork(NetworkCapabilities networkCapabilities, PendingIntent operation, String callingPackageName, String callingAttributionTag) throws RemoteException {
            return null;
        }

        @Override // android.net.IConnectivityManager
        public void releasePendingNetworkRequest(PendingIntent operation) throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public NetworkRequest listenForNetwork(NetworkCapabilities networkCapabilities, Messenger messenger, IBinder binder, int callbackFlags, String callingPackageName, String callingAttributionTag) throws RemoteException {
            return null;
        }

        @Override // android.net.IConnectivityManager
        public void pendingListenForNetwork(NetworkCapabilities networkCapabilities, PendingIntent operation, String callingPackageName, String callingAttributionTag) throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public void releaseNetworkRequest(NetworkRequest networkRequest) throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public void setAcceptUnvalidated(Network network, boolean accept, boolean always) throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public void setAcceptPartialConnectivity(Network network, boolean accept, boolean always) throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public void setAvoidUnvalidated(Network network) throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public void startCaptivePortalApp(Network network) throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public void startCaptivePortalAppInternal(Network network, Bundle appExtras) throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public boolean shouldAvoidBadWifi() throws RemoteException {
            return false;
        }

        @Override // android.net.IConnectivityManager
        public int getMultipathPreference(Network Network) throws RemoteException {
            return 0;
        }

        @Override // android.net.IConnectivityManager
        public NetworkRequest getDefaultRequest() throws RemoteException {
            return null;
        }

        @Override // android.net.IConnectivityManager
        public int getRestoreDefaultNetworkDelay(int networkType) throws RemoteException {
            return 0;
        }

        @Override // android.net.IConnectivityManager
        public void factoryReset() throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public void startNattKeepalive(Network network, int intervalSeconds, ISocketKeepaliveCallback cb, String srcAddr, int srcPort, String dstAddr) throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public void startNattKeepaliveWithFd(Network network, ParcelFileDescriptor pfd, int resourceId, int intervalSeconds, ISocketKeepaliveCallback cb, String srcAddr, String dstAddr, boolean automaticOnOffKeepalives, Network underpinnedNetwork) throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public void startTcpKeepalive(Network network, ParcelFileDescriptor pfd, int intervalSeconds, ISocketKeepaliveCallback cb) throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public void stopKeepalive(ISocketKeepaliveCallback cb) throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public int[] getSupportedKeepalives() throws RemoteException {
            return null;
        }

        @Override // android.net.IConnectivityManager
        public String getCaptivePortalServerUrl() throws RemoteException {
            return null;
        }

        @Override // android.net.IConnectivityManager
        public byte[] getNetworkWatchlistConfigHash() throws RemoteException {
            return null;
        }

        @Override // android.net.IConnectivityManager
        public int getConnectionOwnerUid(ConnectionInfo connectionInfo) throws RemoteException {
            return 0;
        }

        @Override // android.net.IConnectivityManager
        public void registerConnectivityDiagnosticsCallback(IConnectivityDiagnosticsCallback callback, NetworkRequest request, String callingPackageName) throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public void unregisterConnectivityDiagnosticsCallback(IConnectivityDiagnosticsCallback callback) throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public IBinder startOrGetTestNetworkService() throws RemoteException {
            return null;
        }

        @Override // android.net.IConnectivityManager
        public void simulateDataStall(int detectionMethod, long timestampMillis, Network network, PersistableBundle extras) throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public void systemReady() throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public void registerNetworkActivityListener(INetworkActivityListener l) throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public void unregisterNetworkActivityListener(INetworkActivityListener l) throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public boolean isDefaultNetworkActive() throws RemoteException {
            return false;
        }

        @Override // android.net.IConnectivityManager
        public void registerQosSocketCallback(QosSocketInfo socketInfo, IQosCallback callback) throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public void unregisterQosCallback(IQosCallback callback) throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public void setOemNetworkPreference(OemNetworkPreferences preference, IOnCompleteListener listener) throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public void setProfileNetworkPreferences(UserHandle profile, List<ProfileNetworkPreference> preferences, IOnCompleteListener listener) throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public int getRestrictBackgroundStatusByCaller() throws RemoteException {
            return 0;
        }

        @Override // android.net.IConnectivityManager
        public void offerNetwork(int providerId, NetworkScore score, NetworkCapabilities caps, INetworkOfferCallback callback) throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public void unofferNetwork(INetworkOfferCallback callback) throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public void setTestAllowBadWifiUntil(long timeMs) throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public void setDataSaverEnabled(boolean enable) throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public void setUidFirewallRule(int chain, int uid, int rule) throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public int getUidFirewallRule(int chain, int uid) throws RemoteException {
            return 0;
        }

        @Override // android.net.IConnectivityManager
        public void setFirewallChainEnabled(int chain, boolean enable) throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public boolean getFirewallChainEnabled(int chain) throws RemoteException {
            return false;
        }

        @Override // android.net.IConnectivityManager
        public void replaceFirewallChain(int chain, int[] uids) throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public IBinder getCompanionDeviceManagerProxyService() throws RemoteException {
            return null;
        }

        @Override // android.net.IConnectivityManager
        public void setVpnNetworkPreference(String session, UidRange[] ranges) throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public void setTestLowTcpPollingTimerForKeepalive(long timeMs) throws RemoteException {
        }

        @Override // android.net.IConnectivityManager
        public IBinder getRoutingCoordinatorService() throws RemoteException {
            return null;
        }

        @Override // android.net.IConnectivityManager
        public long getEnabledConnectivityManagerFeatures() throws RemoteException {
            return 0L;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static abstract class Stub extends Binder implements IConnectivityManager {
        public static final String DESCRIPTOR = "android.net.IConnectivityManager";
        static final int TRANSACTION_declareNetworkRequestUnfulfillable = 40;
        static final int TRANSACTION_factoryReset = 57;
        static final int TRANSACTION_getActiveLinkProperties = 12;
        static final int TRANSACTION_getActiveNetwork = 1;
        static final int TRANSACTION_getActiveNetworkForUid = 2;
        static final int TRANSACTION_getActiveNetworkInfo = 3;
        static final int TRANSACTION_getActiveNetworkInfoForUid = 4;
        static final int TRANSACTION_getAllNetworkInfo = 7;
        static final int TRANSACTION_getAllNetworkState = 18;
        static final int TRANSACTION_getAllNetworkStateSnapshots = 19;
        static final int TRANSACTION_getAllNetworks = 9;
        static final int TRANSACTION_getCaptivePortalServerUrl = 63;
        static final int TRANSACTION_getCompanionDeviceManagerProxyService = 88;
        static final int TRANSACTION_getConnectionOwnerUid = 65;
        static final int TRANSACTION_getDefaultNetworkCapabilitiesForUser = 10;
        static final int TRANSACTION_getDefaultRequest = 55;
        static final int TRANSACTION_getEnabledConnectivityManagerFeatures = 92;
        static final int TRANSACTION_getFirewallChainEnabled = 86;
        static final int TRANSACTION_getGlobalProxy = 30;
        static final int TRANSACTION_getLastTetherError = 22;
        static final int TRANSACTION_getLinkProperties = 14;
        static final int TRANSACTION_getLinkPropertiesForType = 13;
        static final int TRANSACTION_getMultipathPreference = 54;
        static final int TRANSACTION_getNetworkCapabilities = 16;
        static final int TRANSACTION_getNetworkForType = 8;
        static final int TRANSACTION_getNetworkInfo = 5;
        static final int TRANSACTION_getNetworkInfoForUid = 6;
        static final int TRANSACTION_getNetworkWatchlistConfigHash = 64;
        static final int TRANSACTION_getProxyForNetwork = 32;
        static final int TRANSACTION_getRedactedLinkPropertiesForPackage = 15;
        static final int TRANSACTION_getRedactedNetworkCapabilitiesForPackage = 17;
        static final int TRANSACTION_getRestoreDefaultNetworkDelay = 56;
        static final int TRANSACTION_getRestrictBackgroundStatusByCaller = 78;
        static final int TRANSACTION_getRoutingCoordinatorService = 91;
        static final int TRANSACTION_getSupportedKeepalives = 62;
        static final int TRANSACTION_getTetherableIfaces = 23;
        static final int TRANSACTION_getTetherableUsbRegexs = 26;
        static final int TRANSACTION_getTetherableWifiRegexs = 27;
        static final int TRANSACTION_getTetheredIfaces = 24;
        static final int TRANSACTION_getTetheringErroredIfaces = 25;
        static final int TRANSACTION_getUidFirewallRule = 84;
        static final int TRANSACTION_isActiveNetworkMetered = 20;
        static final int TRANSACTION_isDefaultNetworkActive = 73;
        static final int TRANSACTION_isNetworkSupported = 11;
        static final int TRANSACTION_listenForNetwork = 45;
        static final int TRANSACTION_offerNetwork = 79;
        static final int TRANSACTION_pendingListenForNetwork = 46;
        static final int TRANSACTION_pendingRequestForNetwork = 43;
        static final int TRANSACTION_registerConnectivityDiagnosticsCallback = 66;
        static final int TRANSACTION_registerNetworkActivityListener = 71;
        static final int TRANSACTION_registerNetworkAgent = 41;
        static final int TRANSACTION_registerNetworkProvider = 38;
        static final int TRANSACTION_registerQosSocketCallback = 74;
        static final int TRANSACTION_releaseNetworkRequest = 47;
        static final int TRANSACTION_releasePendingNetworkRequest = 44;
        static final int TRANSACTION_replaceFirewallChain = 87;
        static final int TRANSACTION_reportInetCondition = 28;
        static final int TRANSACTION_reportNetworkConnectivity = 29;
        static final int TRANSACTION_requestBandwidthUpdate = 37;
        static final int TRANSACTION_requestNetwork = 42;
        static final int TRANSACTION_requestRouteToHostAddress = 21;
        static final int TRANSACTION_setAcceptPartialConnectivity = 49;
        static final int TRANSACTION_setAcceptUnvalidated = 48;
        static final int TRANSACTION_setAirplaneMode = 36;
        static final int TRANSACTION_setAvoidUnvalidated = 50;
        static final int TRANSACTION_setDataSaverEnabled = 82;
        static final int TRANSACTION_setFirewallChainEnabled = 85;
        static final int TRANSACTION_setGlobalProxy = 31;
        static final int TRANSACTION_setLegacyLockdownVpnEnabled = 34;
        static final int TRANSACTION_setOemNetworkPreference = 76;
        static final int TRANSACTION_setProfileNetworkPreferences = 77;
        static final int TRANSACTION_setProvisioningNotificationVisible = 35;
        static final int TRANSACTION_setRequireVpnForUids = 33;
        static final int TRANSACTION_setTestAllowBadWifiUntil = 81;
        static final int TRANSACTION_setTestLowTcpPollingTimerForKeepalive = 90;
        static final int TRANSACTION_setUidFirewallRule = 83;
        static final int TRANSACTION_setVpnNetworkPreference = 89;
        static final int TRANSACTION_shouldAvoidBadWifi = 53;
        static final int TRANSACTION_simulateDataStall = 69;
        static final int TRANSACTION_startCaptivePortalApp = 51;
        static final int TRANSACTION_startCaptivePortalAppInternal = 52;
        static final int TRANSACTION_startNattKeepalive = 58;
        static final int TRANSACTION_startNattKeepaliveWithFd = 59;
        static final int TRANSACTION_startOrGetTestNetworkService = 68;
        static final int TRANSACTION_startTcpKeepalive = 60;
        static final int TRANSACTION_stopKeepalive = 61;
        static final int TRANSACTION_systemReady = 70;
        static final int TRANSACTION_unofferNetwork = 80;
        static final int TRANSACTION_unregisterConnectivityDiagnosticsCallback = 67;
        static final int TRANSACTION_unregisterNetworkActivityListener = 72;
        static final int TRANSACTION_unregisterNetworkProvider = 39;
        static final int TRANSACTION_unregisterQosCallback = 75;

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IConnectivityManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof IConnectivityManager)) {
                return (IConnectivityManager) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static String getDefaultTransactionName(int transactionCode) {
            switch (transactionCode) {
                case 1:
                    return "getActiveNetwork";
                case 2:
                    return "getActiveNetworkForUid";
                case 3:
                    return "getActiveNetworkInfo";
                case 4:
                    return "getActiveNetworkInfoForUid";
                case 5:
                    return "getNetworkInfo";
                case 6:
                    return "getNetworkInfoForUid";
                case 7:
                    return "getAllNetworkInfo";
                case 8:
                    return "getNetworkForType";
                case 9:
                    return "getAllNetworks";
                case 10:
                    return "getDefaultNetworkCapabilitiesForUser";
                case 11:
                    return "isNetworkSupported";
                case 12:
                    return "getActiveLinkProperties";
                case 13:
                    return "getLinkPropertiesForType";
                case 14:
                    return "getLinkProperties";
                case 15:
                    return "getRedactedLinkPropertiesForPackage";
                case 16:
                    return "getNetworkCapabilities";
                case 17:
                    return "getRedactedNetworkCapabilitiesForPackage";
                case 18:
                    return "getAllNetworkState";
                case 19:
                    return "getAllNetworkStateSnapshots";
                case 20:
                    return "isActiveNetworkMetered";
                case 21:
                    return "requestRouteToHostAddress";
                case 22:
                    return "getLastTetherError";
                case 23:
                    return "getTetherableIfaces";
                case 24:
                    return "getTetheredIfaces";
                case 25:
                    return "getTetheringErroredIfaces";
                case 26:
                    return "getTetherableUsbRegexs";
                case 27:
                    return "getTetherableWifiRegexs";
                case 28:
                    return "reportInetCondition";
                case 29:
                    return "reportNetworkConnectivity";
                case 30:
                    return "getGlobalProxy";
                case 31:
                    return "setGlobalProxy";
                case 32:
                    return "getProxyForNetwork";
                case 33:
                    return "setRequireVpnForUids";
                case 34:
                    return "setLegacyLockdownVpnEnabled";
                case 35:
                    return "setProvisioningNotificationVisible";
                case 36:
                    return "setAirplaneMode";
                case 37:
                    return "requestBandwidthUpdate";
                case 38:
                    return "registerNetworkProvider";
                case TRANSACTION_unregisterNetworkProvider /* 39 */:
                    return "unregisterNetworkProvider";
                case 40:
                    return "declareNetworkRequestUnfulfillable";
                case TRANSACTION_registerNetworkAgent /* 41 */:
                    return "registerNetworkAgent";
                case 42:
                    return "requestNetwork";
                case TRANSACTION_pendingRequestForNetwork /* 43 */:
                    return "pendingRequestForNetwork";
                case TRANSACTION_releasePendingNetworkRequest /* 44 */:
                    return "releasePendingNetworkRequest";
                case TRANSACTION_listenForNetwork /* 45 */:
                    return "listenForNetwork";
                case TRANSACTION_pendingListenForNetwork /* 46 */:
                    return "pendingListenForNetwork";
                case TRANSACTION_releaseNetworkRequest /* 47 */:
                    return "releaseNetworkRequest";
                case TRANSACTION_setAcceptUnvalidated /* 48 */:
                    return "setAcceptUnvalidated";
                case TRANSACTION_setAcceptPartialConnectivity /* 49 */:
                    return "setAcceptPartialConnectivity";
                case TRANSACTION_setAvoidUnvalidated /* 50 */:
                    return "setAvoidUnvalidated";
                case TRANSACTION_startCaptivePortalApp /* 51 */:
                    return "startCaptivePortalApp";
                case TRANSACTION_startCaptivePortalAppInternal /* 52 */:
                    return "startCaptivePortalAppInternal";
                case TRANSACTION_shouldAvoidBadWifi /* 53 */:
                    return "shouldAvoidBadWifi";
                case TRANSACTION_getMultipathPreference /* 54 */:
                    return "getMultipathPreference";
                case TRANSACTION_getDefaultRequest /* 55 */:
                    return "getDefaultRequest";
                case TRANSACTION_getRestoreDefaultNetworkDelay /* 56 */:
                    return "getRestoreDefaultNetworkDelay";
                case TRANSACTION_factoryReset /* 57 */:
                    return "factoryReset";
                case TRANSACTION_startNattKeepalive /* 58 */:
                    return "startNattKeepalive";
                case TRANSACTION_startNattKeepaliveWithFd /* 59 */:
                    return "startNattKeepaliveWithFd";
                case 60:
                    return "startTcpKeepalive";
                case TRANSACTION_stopKeepalive /* 61 */:
                    return "stopKeepalive";
                case TRANSACTION_getSupportedKeepalives /* 62 */:
                    return "getSupportedKeepalives";
                case TRANSACTION_getCaptivePortalServerUrl /* 63 */:
                    return "getCaptivePortalServerUrl";
                case 64:
                    return "getNetworkWatchlistConfigHash";
                case TRANSACTION_getConnectionOwnerUid /* 65 */:
                    return "getConnectionOwnerUid";
                case TRANSACTION_registerConnectivityDiagnosticsCallback /* 66 */:
                    return "registerConnectivityDiagnosticsCallback";
                case TRANSACTION_unregisterConnectivityDiagnosticsCallback /* 67 */:
                    return "unregisterConnectivityDiagnosticsCallback";
                case 68:
                    return "startOrGetTestNetworkService";
                case TRANSACTION_simulateDataStall /* 69 */:
                    return "simulateDataStall";
                case TRANSACTION_systemReady /* 70 */:
                    return "systemReady";
                case TRANSACTION_registerNetworkActivityListener /* 71 */:
                    return "registerNetworkActivityListener";
                case TRANSACTION_unregisterNetworkActivityListener /* 72 */:
                    return "unregisterNetworkActivityListener";
                case TRANSACTION_isDefaultNetworkActive /* 73 */:
                    return "isDefaultNetworkActive";
                case TRANSACTION_registerQosSocketCallback /* 74 */:
                    return "registerQosSocketCallback";
                case TRANSACTION_unregisterQosCallback /* 75 */:
                    return "unregisterQosCallback";
                case TRANSACTION_setOemNetworkPreference /* 76 */:
                    return "setOemNetworkPreference";
                case TRANSACTION_setProfileNetworkPreferences /* 77 */:
                    return "setProfileNetworkPreferences";
                case TRANSACTION_getRestrictBackgroundStatusByCaller /* 78 */:
                    return "getRestrictBackgroundStatusByCaller";
                case TRANSACTION_offerNetwork /* 79 */:
                    return "offerNetwork";
                case TRANSACTION_unofferNetwork /* 80 */:
                    return "unofferNetwork";
                case TRANSACTION_setTestAllowBadWifiUntil /* 81 */:
                    return "setTestAllowBadWifiUntil";
                case TRANSACTION_setDataSaverEnabled /* 82 */:
                    return "setDataSaverEnabled";
                case TRANSACTION_setUidFirewallRule /* 83 */:
                    return "setUidFirewallRule";
                case TRANSACTION_getUidFirewallRule /* 84 */:
                    return "getUidFirewallRule";
                case TRANSACTION_setFirewallChainEnabled /* 85 */:
                    return "setFirewallChainEnabled";
                case TRANSACTION_getFirewallChainEnabled /* 86 */:
                    return "getFirewallChainEnabled";
                case TRANSACTION_replaceFirewallChain /* 87 */:
                    return "replaceFirewallChain";
                case TRANSACTION_getCompanionDeviceManagerProxyService /* 88 */:
                    return "getCompanionDeviceManagerProxyService";
                case TRANSACTION_setVpnNetworkPreference /* 89 */:
                    return "setVpnNetworkPreference";
                case TRANSACTION_setTestLowTcpPollingTimerForKeepalive /* 90 */:
                    return "setTestLowTcpPollingTimerForKeepalive";
                case TRANSACTION_getRoutingCoordinatorService /* 91 */:
                    return "getRoutingCoordinatorService";
                case TRANSACTION_getEnabledConnectivityManagerFeatures /* 92 */:
                    return "getEnabledConnectivityManagerFeatures";
                default:
                    return null;
            }
        }

        public String getTransactionName(int transactionCode) {
            return getDefaultTransactionName(transactionCode);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    Network _result = getActiveNetwork();
                    reply.writeNoException();
                    reply.writeTypedObject(_result, 1);
                    return true;
                case 2:
                    int _arg0 = data.readInt();
                    boolean _arg1 = data.readBoolean();
                    Network _result2 = getActiveNetworkForUid(_arg0, _arg1);
                    reply.writeNoException();
                    reply.writeTypedObject(_result2, 1);
                    return true;
                case 3:
                    NetworkInfo _result3 = getActiveNetworkInfo();
                    reply.writeNoException();
                    reply.writeTypedObject(_result3, 1);
                    return true;
                case 4:
                    int _arg02 = data.readInt();
                    boolean _arg12 = data.readBoolean();
                    NetworkInfo _result4 = getActiveNetworkInfoForUid(_arg02, _arg12);
                    reply.writeNoException();
                    reply.writeTypedObject(_result4, 1);
                    return true;
                case 5:
                    int _arg03 = data.readInt();
                    NetworkInfo _result5 = getNetworkInfo(_arg03);
                    reply.writeNoException();
                    reply.writeTypedObject(_result5, 1);
                    return true;
                case 6:
                    Network _arg04 = (Network) data.readTypedObject(Network.CREATOR);
                    int _arg13 = data.readInt();
                    boolean _arg2 = data.readBoolean();
                    NetworkInfo _result6 = getNetworkInfoForUid(_arg04, _arg13, _arg2);
                    reply.writeNoException();
                    reply.writeTypedObject(_result6, 1);
                    return true;
                case 7:
                    NetworkInfo[] _result7 = getAllNetworkInfo();
                    reply.writeNoException();
                    reply.writeTypedArray(_result7, 1);
                    return true;
                case 8:
                    int _arg05 = data.readInt();
                    Network _result8 = getNetworkForType(_arg05);
                    reply.writeNoException();
                    reply.writeTypedObject(_result8, 1);
                    return true;
                case 9:
                    Network[] _result9 = getAllNetworks();
                    reply.writeNoException();
                    reply.writeTypedArray(_result9, 1);
                    return true;
                case 10:
                    int _arg06 = data.readInt();
                    String _arg14 = data.readString();
                    String _arg22 = data.readString();
                    NetworkCapabilities[] _result10 = getDefaultNetworkCapabilitiesForUser(_arg06, _arg14, _arg22);
                    reply.writeNoException();
                    reply.writeTypedArray(_result10, 1);
                    return true;
                case 11:
                    int _arg07 = data.readInt();
                    boolean _result11 = isNetworkSupported(_arg07);
                    reply.writeNoException();
                    reply.writeBoolean(_result11);
                    return true;
                case 12:
                    LinkProperties _result12 = getActiveLinkProperties();
                    reply.writeNoException();
                    reply.writeTypedObject(_result12, 1);
                    return true;
                case 13:
                    int _arg08 = data.readInt();
                    LinkProperties _result13 = getLinkPropertiesForType(_arg08);
                    reply.writeNoException();
                    reply.writeTypedObject(_result13, 1);
                    return true;
                case 14:
                    Network _arg09 = (Network) data.readTypedObject(Network.CREATOR);
                    LinkProperties _result14 = getLinkProperties(_arg09);
                    reply.writeNoException();
                    reply.writeTypedObject(_result14, 1);
                    return true;
                case 15:
                    LinkProperties _arg010 = (LinkProperties) data.readTypedObject(LinkProperties.CREATOR);
                    int _arg15 = data.readInt();
                    String _arg23 = data.readString();
                    String _arg3 = data.readString();
                    LinkProperties _result15 = getRedactedLinkPropertiesForPackage(_arg010, _arg15, _arg23, _arg3);
                    reply.writeNoException();
                    reply.writeTypedObject(_result15, 1);
                    return true;
                case 16:
                    Network _arg011 = (Network) data.readTypedObject(Network.CREATOR);
                    String _arg16 = data.readString();
                    String _arg24 = data.readString();
                    NetworkCapabilities _result16 = getNetworkCapabilities(_arg011, _arg16, _arg24);
                    reply.writeNoException();
                    reply.writeTypedObject(_result16, 1);
                    return true;
                case 17:
                    NetworkCapabilities _arg012 = (NetworkCapabilities) data.readTypedObject(NetworkCapabilities.CREATOR);
                    int _arg17 = data.readInt();
                    String _arg25 = data.readString();
                    String _arg32 = data.readString();
                    NetworkCapabilities _result17 = getRedactedNetworkCapabilitiesForPackage(_arg012, _arg17, _arg25, _arg32);
                    reply.writeNoException();
                    reply.writeTypedObject(_result17, 1);
                    return true;
                case 18:
                    NetworkState[] _result18 = getAllNetworkState();
                    reply.writeNoException();
                    reply.writeTypedArray(_result18, 1);
                    return true;
                case 19:
                    List<NetworkStateSnapshot> _result19 = getAllNetworkStateSnapshots();
                    reply.writeNoException();
                    _Parcel.writeTypedList(reply, _result19, 1);
                    return true;
                case 20:
                    boolean _result20 = isActiveNetworkMetered();
                    reply.writeNoException();
                    reply.writeBoolean(_result20);
                    return true;
                case 21:
                    int _arg013 = data.readInt();
                    byte[] _arg18 = data.createByteArray();
                    String _arg26 = data.readString();
                    String _arg33 = data.readString();
                    boolean _result21 = requestRouteToHostAddress(_arg013, _arg18, _arg26, _arg33);
                    reply.writeNoException();
                    reply.writeBoolean(_result21);
                    return true;
                case 22:
                    String _arg014 = data.readString();
                    int _result22 = getLastTetherError(_arg014);
                    reply.writeNoException();
                    reply.writeInt(_result22);
                    return true;
                case 23:
                    String[] _result23 = getTetherableIfaces();
                    reply.writeNoException();
                    reply.writeStringArray(_result23);
                    return true;
                case 24:
                    String[] _result24 = getTetheredIfaces();
                    reply.writeNoException();
                    reply.writeStringArray(_result24);
                    return true;
                case 25:
                    String[] _result25 = getTetheringErroredIfaces();
                    reply.writeNoException();
                    reply.writeStringArray(_result25);
                    return true;
                case 26:
                    String[] _result26 = getTetherableUsbRegexs();
                    reply.writeNoException();
                    reply.writeStringArray(_result26);
                    return true;
                case 27:
                    String[] _result27 = getTetherableWifiRegexs();
                    reply.writeNoException();
                    reply.writeStringArray(_result27);
                    return true;
                case 28:
                    int _arg015 = data.readInt();
                    int _arg19 = data.readInt();
                    reportInetCondition(_arg015, _arg19);
                    reply.writeNoException();
                    return true;
                case 29:
                    Network _arg016 = (Network) data.readTypedObject(Network.CREATOR);
                    boolean _arg110 = data.readBoolean();
                    reportNetworkConnectivity(_arg016, _arg110);
                    reply.writeNoException();
                    return true;
                case 30:
                    ProxyInfo _result28 = getGlobalProxy();
                    reply.writeNoException();
                    reply.writeTypedObject(_result28, 1);
                    return true;
                case 31:
                    ProxyInfo _arg017 = (ProxyInfo) data.readTypedObject(ProxyInfo.CREATOR);
                    setGlobalProxy(_arg017);
                    reply.writeNoException();
                    return true;
                case 32:
                    Network _arg018 = (Network) data.readTypedObject(Network.CREATOR);
                    ProxyInfo _result29 = getProxyForNetwork(_arg018);
                    reply.writeNoException();
                    reply.writeTypedObject(_result29, 1);
                    return true;
                case 33:
                    boolean _arg019 = data.readBoolean();
                    UidRange[] _arg111 = (UidRange[]) data.createTypedArray(UidRange.CREATOR);
                    setRequireVpnForUids(_arg019, _arg111);
                    reply.writeNoException();
                    return true;
                case 34:
                    boolean _arg020 = data.readBoolean();
                    setLegacyLockdownVpnEnabled(_arg020);
                    reply.writeNoException();
                    return true;
                case 35:
                    boolean _arg021 = data.readBoolean();
                    int _arg112 = data.readInt();
                    String _arg27 = data.readString();
                    setProvisioningNotificationVisible(_arg021, _arg112, _arg27);
                    reply.writeNoException();
                    return true;
                case 36:
                    boolean _arg022 = data.readBoolean();
                    setAirplaneMode(_arg022);
                    reply.writeNoException();
                    return true;
                case 37:
                    Network _arg023 = (Network) data.readTypedObject(Network.CREATOR);
                    boolean _result30 = requestBandwidthUpdate(_arg023);
                    reply.writeNoException();
                    reply.writeBoolean(_result30);
                    return true;
                case 38:
                    Messenger _arg024 = (Messenger) data.readTypedObject(Messenger.CREATOR);
                    String _arg113 = data.readString();
                    int _result31 = registerNetworkProvider(_arg024, _arg113);
                    reply.writeNoException();
                    reply.writeInt(_result31);
                    return true;
                case TRANSACTION_unregisterNetworkProvider /* 39 */:
                    Messenger _arg025 = (Messenger) data.readTypedObject(Messenger.CREATOR);
                    unregisterNetworkProvider(_arg025);
                    reply.writeNoException();
                    return true;
                case 40:
                    NetworkRequest _arg026 = (NetworkRequest) data.readTypedObject(NetworkRequest.CREATOR);
                    declareNetworkRequestUnfulfillable(_arg026);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_registerNetworkAgent /* 41 */:
                    INetworkAgent _arg027 = INetworkAgent.Stub.asInterface(data.readStrongBinder());
                    NetworkInfo _arg114 = (NetworkInfo) data.readTypedObject(NetworkInfo.CREATOR);
                    LinkProperties _arg28 = (LinkProperties) data.readTypedObject(LinkProperties.CREATOR);
                    NetworkCapabilities _arg34 = (NetworkCapabilities) data.readTypedObject(NetworkCapabilities.CREATOR);
                    NetworkScore _arg4 = (NetworkScore) data.readTypedObject(NetworkScore.CREATOR);
                    LocalNetworkConfig _arg5 = (LocalNetworkConfig) data.readTypedObject(LocalNetworkConfig.CREATOR);
                    NetworkAgentConfig _arg6 = (NetworkAgentConfig) data.readTypedObject(NetworkAgentConfig.CREATOR);
                    int _arg7 = data.readInt();
                    Network _result32 = registerNetworkAgent(_arg027, _arg114, _arg28, _arg34, _arg4, _arg5, _arg6, _arg7);
                    reply.writeNoException();
                    reply.writeTypedObject(_result32, 1);
                    return true;
                case 42:
                    int _arg028 = data.readInt();
                    NetworkCapabilities _arg115 = (NetworkCapabilities) data.readTypedObject(NetworkCapabilities.CREATOR);
                    int _arg29 = data.readInt();
                    Messenger _arg35 = (Messenger) data.readTypedObject(Messenger.CREATOR);
                    int _arg42 = data.readInt();
                    IBinder _arg52 = data.readStrongBinder();
                    int _arg62 = data.readInt();
                    int _arg72 = data.readInt();
                    String _arg8 = data.readString();
                    String _arg9 = data.readString();
                    NetworkRequest _result33 = requestNetwork(_arg028, _arg115, _arg29, _arg35, _arg42, _arg52, _arg62, _arg72, _arg8, _arg9);
                    reply.writeNoException();
                    reply.writeTypedObject(_result33, 1);
                    return true;
                case TRANSACTION_pendingRequestForNetwork /* 43 */:
                    NetworkCapabilities _arg029 = (NetworkCapabilities) data.readTypedObject(NetworkCapabilities.CREATOR);
                    PendingIntent _arg116 = (PendingIntent) data.readTypedObject(PendingIntent.CREATOR);
                    String _arg210 = data.readString();
                    String _arg36 = data.readString();
                    NetworkRequest _result34 = pendingRequestForNetwork(_arg029, _arg116, _arg210, _arg36);
                    reply.writeNoException();
                    reply.writeTypedObject(_result34, 1);
                    return true;
                case TRANSACTION_releasePendingNetworkRequest /* 44 */:
                    PendingIntent _arg030 = (PendingIntent) data.readTypedObject(PendingIntent.CREATOR);
                    releasePendingNetworkRequest(_arg030);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_listenForNetwork /* 45 */:
                    NetworkCapabilities _arg031 = (NetworkCapabilities) data.readTypedObject(NetworkCapabilities.CREATOR);
                    Messenger _arg117 = (Messenger) data.readTypedObject(Messenger.CREATOR);
                    IBinder _arg211 = data.readStrongBinder();
                    int _arg37 = data.readInt();
                    String _arg43 = data.readString();
                    String _arg53 = data.readString();
                    NetworkRequest _result35 = listenForNetwork(_arg031, _arg117, _arg211, _arg37, _arg43, _arg53);
                    reply.writeNoException();
                    reply.writeTypedObject(_result35, 1);
                    return true;
                case TRANSACTION_pendingListenForNetwork /* 46 */:
                    NetworkCapabilities _arg032 = (NetworkCapabilities) data.readTypedObject(NetworkCapabilities.CREATOR);
                    PendingIntent _arg118 = (PendingIntent) data.readTypedObject(PendingIntent.CREATOR);
                    String _arg212 = data.readString();
                    String _arg38 = data.readString();
                    pendingListenForNetwork(_arg032, _arg118, _arg212, _arg38);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_releaseNetworkRequest /* 47 */:
                    NetworkRequest _arg033 = (NetworkRequest) data.readTypedObject(NetworkRequest.CREATOR);
                    releaseNetworkRequest(_arg033);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_setAcceptUnvalidated /* 48 */:
                    Network _arg034 = (Network) data.readTypedObject(Network.CREATOR);
                    boolean _arg119 = data.readBoolean();
                    boolean _arg213 = data.readBoolean();
                    setAcceptUnvalidated(_arg034, _arg119, _arg213);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_setAcceptPartialConnectivity /* 49 */:
                    Network _arg035 = (Network) data.readTypedObject(Network.CREATOR);
                    boolean _arg120 = data.readBoolean();
                    boolean _arg214 = data.readBoolean();
                    setAcceptPartialConnectivity(_arg035, _arg120, _arg214);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_setAvoidUnvalidated /* 50 */:
                    Network _arg036 = (Network) data.readTypedObject(Network.CREATOR);
                    setAvoidUnvalidated(_arg036);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_startCaptivePortalApp /* 51 */:
                    Network _arg037 = (Network) data.readTypedObject(Network.CREATOR);
                    startCaptivePortalApp(_arg037);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_startCaptivePortalAppInternal /* 52 */:
                    Network _arg038 = (Network) data.readTypedObject(Network.CREATOR);
                    Bundle _arg121 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    startCaptivePortalAppInternal(_arg038, _arg121);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_shouldAvoidBadWifi /* 53 */:
                    boolean _result36 = shouldAvoidBadWifi();
                    reply.writeNoException();
                    reply.writeBoolean(_result36);
                    return true;
                case TRANSACTION_getMultipathPreference /* 54 */:
                    Network _arg039 = (Network) data.readTypedObject(Network.CREATOR);
                    int _result37 = getMultipathPreference(_arg039);
                    reply.writeNoException();
                    reply.writeInt(_result37);
                    return true;
                case TRANSACTION_getDefaultRequest /* 55 */:
                    NetworkRequest _result38 = getDefaultRequest();
                    reply.writeNoException();
                    reply.writeTypedObject(_result38, 1);
                    return true;
                case TRANSACTION_getRestoreDefaultNetworkDelay /* 56 */:
                    int _arg040 = data.readInt();
                    int _result39 = getRestoreDefaultNetworkDelay(_arg040);
                    reply.writeNoException();
                    reply.writeInt(_result39);
                    return true;
                case TRANSACTION_factoryReset /* 57 */:
                    factoryReset();
                    reply.writeNoException();
                    return true;
                case TRANSACTION_startNattKeepalive /* 58 */:
                    Network _arg041 = (Network) data.readTypedObject(Network.CREATOR);
                    int _arg122 = data.readInt();
                    ISocketKeepaliveCallback _arg215 = ISocketKeepaliveCallback.Stub.asInterface(data.readStrongBinder());
                    String _arg39 = data.readString();
                    int _arg44 = data.readInt();
                    String _arg54 = data.readString();
                    startNattKeepalive(_arg041, _arg122, _arg215, _arg39, _arg44, _arg54);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_startNattKeepaliveWithFd /* 59 */:
                    Network _arg042 = (Network) data.readTypedObject(Network.CREATOR);
                    ParcelFileDescriptor _arg123 = (ParcelFileDescriptor) data.readTypedObject(ParcelFileDescriptor.CREATOR);
                    int _arg216 = data.readInt();
                    int _arg310 = data.readInt();
                    ISocketKeepaliveCallback _arg45 = ISocketKeepaliveCallback.Stub.asInterface(data.readStrongBinder());
                    String _arg55 = data.readString();
                    String _arg63 = data.readString();
                    boolean _arg73 = data.readBoolean();
                    Network _arg82 = (Network) data.readTypedObject(Network.CREATOR);
                    startNattKeepaliveWithFd(_arg042, _arg123, _arg216, _arg310, _arg45, _arg55, _arg63, _arg73, _arg82);
                    reply.writeNoException();
                    return true;
                case 60:
                    Network _arg043 = (Network) data.readTypedObject(Network.CREATOR);
                    ParcelFileDescriptor _arg124 = (ParcelFileDescriptor) data.readTypedObject(ParcelFileDescriptor.CREATOR);
                    int _arg217 = data.readInt();
                    ISocketKeepaliveCallback _arg311 = ISocketKeepaliveCallback.Stub.asInterface(data.readStrongBinder());
                    startTcpKeepalive(_arg043, _arg124, _arg217, _arg311);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_stopKeepalive /* 61 */:
                    ISocketKeepaliveCallback _arg044 = ISocketKeepaliveCallback.Stub.asInterface(data.readStrongBinder());
                    stopKeepalive(_arg044);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_getSupportedKeepalives /* 62 */:
                    int[] _result40 = getSupportedKeepalives();
                    reply.writeNoException();
                    reply.writeIntArray(_result40);
                    return true;
                case TRANSACTION_getCaptivePortalServerUrl /* 63 */:
                    String _result41 = getCaptivePortalServerUrl();
                    reply.writeNoException();
                    reply.writeString(_result41);
                    return true;
                case 64:
                    byte[] _result42 = getNetworkWatchlistConfigHash();
                    reply.writeNoException();
                    reply.writeByteArray(_result42);
                    return true;
                case TRANSACTION_getConnectionOwnerUid /* 65 */:
                    ConnectionInfo _arg045 = (ConnectionInfo) data.readTypedObject(ConnectionInfo.CREATOR);
                    int _result43 = getConnectionOwnerUid(_arg045);
                    reply.writeNoException();
                    reply.writeInt(_result43);
                    return true;
                case TRANSACTION_registerConnectivityDiagnosticsCallback /* 66 */:
                    IConnectivityDiagnosticsCallback _arg046 = IConnectivityDiagnosticsCallback.Stub.asInterface(data.readStrongBinder());
                    NetworkRequest _arg125 = (NetworkRequest) data.readTypedObject(NetworkRequest.CREATOR);
                    String _arg218 = data.readString();
                    registerConnectivityDiagnosticsCallback(_arg046, _arg125, _arg218);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_unregisterConnectivityDiagnosticsCallback /* 67 */:
                    IBinder _result44 = data.readStrongBinder();
                    IConnectivityDiagnosticsCallback _arg047 = IConnectivityDiagnosticsCallback.Stub.asInterface(_result44);
                    unregisterConnectivityDiagnosticsCallback(_arg047);
                    reply.writeNoException();
                    return true;
                case 68:
                    IBinder _result45 = startOrGetTestNetworkService();
                    reply.writeNoException();
                    reply.writeStrongBinder(_result45);
                    return true;
                case TRANSACTION_simulateDataStall /* 69 */:
                    int _arg048 = data.readInt();
                    long _arg126 = data.readLong();
                    Network _arg219 = (Network) data.readTypedObject(Network.CREATOR);
                    PersistableBundle _arg312 = (PersistableBundle) data.readTypedObject(PersistableBundle.CREATOR);
                    simulateDataStall(_arg048, _arg126, _arg219, _arg312);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_systemReady /* 70 */:
                    systemReady();
                    reply.writeNoException();
                    return true;
                case TRANSACTION_registerNetworkActivityListener /* 71 */:
                    INetworkActivityListener _arg049 = INetworkActivityListener.Stub.asInterface(data.readStrongBinder());
                    registerNetworkActivityListener(_arg049);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_unregisterNetworkActivityListener /* 72 */:
                    INetworkActivityListener _arg050 = INetworkActivityListener.Stub.asInterface(data.readStrongBinder());
                    unregisterNetworkActivityListener(_arg050);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_isDefaultNetworkActive /* 73 */:
                    boolean _result46 = isDefaultNetworkActive();
                    reply.writeNoException();
                    reply.writeBoolean(_result46);
                    return true;
                case TRANSACTION_registerQosSocketCallback /* 74 */:
                    QosSocketInfo _arg051 = (QosSocketInfo) data.readTypedObject(QosSocketInfo.CREATOR);
                    IQosCallback _arg127 = IQosCallback.Stub.asInterface(data.readStrongBinder());
                    registerQosSocketCallback(_arg051, _arg127);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_unregisterQosCallback /* 75 */:
                    IQosCallback _arg052 = IQosCallback.Stub.asInterface(data.readStrongBinder());
                    unregisterQosCallback(_arg052);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_setOemNetworkPreference /* 76 */:
                    OemNetworkPreferences _arg053 = (OemNetworkPreferences) data.readTypedObject(OemNetworkPreferences.CREATOR);
                    IOnCompleteListener _arg128 = IOnCompleteListener.Stub.asInterface(data.readStrongBinder());
                    setOemNetworkPreference(_arg053, _arg128);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_setProfileNetworkPreferences /* 77 */:
                    UserHandle _arg054 = (UserHandle) data.readTypedObject(UserHandle.CREATOR);
                    List<ProfileNetworkPreference> _arg129 = data.createTypedArrayList(ProfileNetworkPreference.CREATOR);
                    IOnCompleteListener _arg220 = IOnCompleteListener.Stub.asInterface(data.readStrongBinder());
                    setProfileNetworkPreferences(_arg054, _arg129, _arg220);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_getRestrictBackgroundStatusByCaller /* 78 */:
                    int _result47 = getRestrictBackgroundStatusByCaller();
                    reply.writeNoException();
                    reply.writeInt(_result47);
                    return true;
                case TRANSACTION_offerNetwork /* 79 */:
                    int _arg055 = data.readInt();
                    NetworkScore _arg130 = (NetworkScore) data.readTypedObject(NetworkScore.CREATOR);
                    NetworkCapabilities _arg221 = (NetworkCapabilities) data.readTypedObject(NetworkCapabilities.CREATOR);
                    INetworkOfferCallback _arg313 = INetworkOfferCallback.Stub.asInterface(data.readStrongBinder());
                    offerNetwork(_arg055, _arg130, _arg221, _arg313);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_unofferNetwork /* 80 */:
                    INetworkOfferCallback _arg056 = INetworkOfferCallback.Stub.asInterface(data.readStrongBinder());
                    unofferNetwork(_arg056);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_setTestAllowBadWifiUntil /* 81 */:
                    long _arg057 = data.readLong();
                    setTestAllowBadWifiUntil(_arg057);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_setDataSaverEnabled /* 82 */:
                    boolean _arg058 = data.readBoolean();
                    setDataSaverEnabled(_arg058);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_setUidFirewallRule /* 83 */:
                    int _arg059 = data.readInt();
                    int _arg131 = data.readInt();
                    int _arg222 = data.readInt();
                    setUidFirewallRule(_arg059, _arg131, _arg222);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_getUidFirewallRule /* 84 */:
                    int _arg060 = data.readInt();
                    int _arg132 = data.readInt();
                    int _result48 = getUidFirewallRule(_arg060, _arg132);
                    reply.writeNoException();
                    reply.writeInt(_result48);
                    return true;
                case TRANSACTION_setFirewallChainEnabled /* 85 */:
                    int _arg061 = data.readInt();
                    boolean _arg133 = data.readBoolean();
                    setFirewallChainEnabled(_arg061, _arg133);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_getFirewallChainEnabled /* 86 */:
                    int _arg062 = data.readInt();
                    boolean _result49 = getFirewallChainEnabled(_arg062);
                    reply.writeNoException();
                    reply.writeBoolean(_result49);
                    return true;
                case TRANSACTION_replaceFirewallChain /* 87 */:
                    int _arg063 = data.readInt();
                    int[] _arg134 = data.createIntArray();
                    replaceFirewallChain(_arg063, _arg134);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_getCompanionDeviceManagerProxyService /* 88 */:
                    IBinder _result50 = getCompanionDeviceManagerProxyService();
                    reply.writeNoException();
                    reply.writeStrongBinder(_result50);
                    return true;
                case TRANSACTION_setVpnNetworkPreference /* 89 */:
                    String _arg064 = data.readString();
                    UidRange[] _arg135 = (UidRange[]) data.createTypedArray(UidRange.CREATOR);
                    setVpnNetworkPreference(_arg064, _arg135);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_setTestLowTcpPollingTimerForKeepalive /* 90 */:
                    long _arg065 = data.readLong();
                    setTestLowTcpPollingTimerForKeepalive(_arg065);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_getRoutingCoordinatorService /* 91 */:
                    IBinder _result51 = getRoutingCoordinatorService();
                    reply.writeNoException();
                    reply.writeStrongBinder(_result51);
                    return true;
                case TRANSACTION_getEnabledConnectivityManagerFeatures /* 92 */:
                    long _result52 = getEnabledConnectivityManagerFeatures();
                    reply.writeNoException();
                    reply.writeLong(_result52);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
        private static class Proxy implements IConnectivityManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            @Override // android.net.IConnectivityManager
            public Network getActiveNetwork() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    Network _result = (Network) _reply.readTypedObject(Network.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public Network getActiveNetworkForUid(int uid, boolean ignoreBlocked) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeBoolean(ignoreBlocked);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    Network _result = (Network) _reply.readTypedObject(Network.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public NetworkInfo getActiveNetworkInfo() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    NetworkInfo _result = (NetworkInfo) _reply.readTypedObject(NetworkInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public NetworkInfo getActiveNetworkInfoForUid(int uid, boolean ignoreBlocked) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeBoolean(ignoreBlocked);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    NetworkInfo _result = (NetworkInfo) _reply.readTypedObject(NetworkInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public NetworkInfo getNetworkInfo(int networkType) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(networkType);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    NetworkInfo _result = (NetworkInfo) _reply.readTypedObject(NetworkInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public NetworkInfo getNetworkInfoForUid(Network network, int uid, boolean ignoreBlocked) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(network, 0);
                    _data.writeInt(uid);
                    _data.writeBoolean(ignoreBlocked);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    NetworkInfo _result = (NetworkInfo) _reply.readTypedObject(NetworkInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public NetworkInfo[] getAllNetworkInfo() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    NetworkInfo[] _result = (NetworkInfo[]) _reply.createTypedArray(NetworkInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public Network getNetworkForType(int networkType) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(networkType);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    Network _result = (Network) _reply.readTypedObject(Network.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public Network[] getAllNetworks() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    Network[] _result = (Network[]) _reply.createTypedArray(Network.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public NetworkCapabilities[] getDefaultNetworkCapabilitiesForUser(int userId, String callingPackageName, String callingAttributionTag) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeString(callingPackageName);
                    _data.writeString(callingAttributionTag);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    NetworkCapabilities[] _result = (NetworkCapabilities[]) _reply.createTypedArray(NetworkCapabilities.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public boolean isNetworkSupported(int networkType) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(networkType);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public LinkProperties getActiveLinkProperties() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                    LinkProperties _result = (LinkProperties) _reply.readTypedObject(LinkProperties.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public LinkProperties getLinkPropertiesForType(int networkType) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(networkType);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                    LinkProperties _result = (LinkProperties) _reply.readTypedObject(LinkProperties.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public LinkProperties getLinkProperties(Network network) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(network, 0);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                    LinkProperties _result = (LinkProperties) _reply.readTypedObject(LinkProperties.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public LinkProperties getRedactedLinkPropertiesForPackage(LinkProperties lp, int uid, String packageName, String callingAttributionTag) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(lp, 0);
                    _data.writeInt(uid);
                    _data.writeString(packageName);
                    _data.writeString(callingAttributionTag);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                    LinkProperties _result = (LinkProperties) _reply.readTypedObject(LinkProperties.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public NetworkCapabilities getNetworkCapabilities(Network network, String callingPackageName, String callingAttributionTag) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(network, 0);
                    _data.writeString(callingPackageName);
                    _data.writeString(callingAttributionTag);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                    NetworkCapabilities _result = (NetworkCapabilities) _reply.readTypedObject(NetworkCapabilities.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public NetworkCapabilities getRedactedNetworkCapabilitiesForPackage(NetworkCapabilities nc, int uid, String callingPackageName, String callingAttributionTag) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(nc, 0);
                    _data.writeInt(uid);
                    _data.writeString(callingPackageName);
                    _data.writeString(callingAttributionTag);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                    NetworkCapabilities _result = (NetworkCapabilities) _reply.readTypedObject(NetworkCapabilities.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public NetworkState[] getAllNetworkState() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                    NetworkState[] _result = (NetworkState[]) _reply.createTypedArray(NetworkState.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public List<NetworkStateSnapshot> getAllNetworkStateSnapshots() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                    List<NetworkStateSnapshot> _result = _reply.createTypedArrayList(NetworkStateSnapshot.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public boolean isActiveNetworkMetered() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public boolean requestRouteToHostAddress(int networkType, byte[] hostAddress, String callingPackageName, String callingAttributionTag) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(networkType);
                    _data.writeByteArray(hostAddress);
                    _data.writeString(callingPackageName);
                    _data.writeString(callingAttributionTag);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public int getLastTetherError(String iface) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(iface);
                    this.mRemote.transact(22, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public String[] getTetherableIfaces() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(23, _data, _reply, 0);
                    _reply.readException();
                    String[] _result = _reply.createStringArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public String[] getTetheredIfaces() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(24, _data, _reply, 0);
                    _reply.readException();
                    String[] _result = _reply.createStringArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public String[] getTetheringErroredIfaces() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(25, _data, _reply, 0);
                    _reply.readException();
                    String[] _result = _reply.createStringArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public String[] getTetherableUsbRegexs() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(26, _data, _reply, 0);
                    _reply.readException();
                    String[] _result = _reply.createStringArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public String[] getTetherableWifiRegexs() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(27, _data, _reply, 0);
                    _reply.readException();
                    String[] _result = _reply.createStringArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void reportInetCondition(int networkType, int percentage) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(networkType);
                    _data.writeInt(percentage);
                    this.mRemote.transact(28, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void reportNetworkConnectivity(Network network, boolean hasConnectivity) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(network, 0);
                    _data.writeBoolean(hasConnectivity);
                    this.mRemote.transact(29, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public ProxyInfo getGlobalProxy() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(30, _data, _reply, 0);
                    _reply.readException();
                    ProxyInfo _result = (ProxyInfo) _reply.readTypedObject(ProxyInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void setGlobalProxy(ProxyInfo p) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(p, 0);
                    this.mRemote.transact(31, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public ProxyInfo getProxyForNetwork(Network nework) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(nework, 0);
                    this.mRemote.transact(32, _data, _reply, 0);
                    _reply.readException();
                    ProxyInfo _result = (ProxyInfo) _reply.readTypedObject(ProxyInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void setRequireVpnForUids(boolean requireVpn, UidRange[] ranges) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(requireVpn);
                    _data.writeTypedArray(ranges, 0);
                    this.mRemote.transact(33, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void setLegacyLockdownVpnEnabled(boolean enabled) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(enabled);
                    this.mRemote.transact(34, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void setProvisioningNotificationVisible(boolean visible, int networkType, String action) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(visible);
                    _data.writeInt(networkType);
                    _data.writeString(action);
                    this.mRemote.transact(35, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void setAirplaneMode(boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(36, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public boolean requestBandwidthUpdate(Network network) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(network, 0);
                    this.mRemote.transact(37, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public int registerNetworkProvider(Messenger messenger, String name) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(messenger, 0);
                    _data.writeString(name);
                    this.mRemote.transact(38, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void unregisterNetworkProvider(Messenger messenger) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(messenger, 0);
                    this.mRemote.transact(Stub.TRANSACTION_unregisterNetworkProvider, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void declareNetworkRequestUnfulfillable(NetworkRequest request) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(request, 0);
                    this.mRemote.transact(40, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public Network registerNetworkAgent(INetworkAgent na, NetworkInfo ni, LinkProperties lp, NetworkCapabilities nc, NetworkScore score, LocalNetworkConfig localNetworkConfig, NetworkAgentConfig config, int factorySerialNumber) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(na);
                    _data.writeTypedObject(ni, 0);
                    _data.writeTypedObject(lp, 0);
                    _data.writeTypedObject(nc, 0);
                    _data.writeTypedObject(score, 0);
                    _data.writeTypedObject(localNetworkConfig, 0);
                    _data.writeTypedObject(config, 0);
                    _data.writeInt(factorySerialNumber);
                    this.mRemote.transact(Stub.TRANSACTION_registerNetworkAgent, _data, _reply, 0);
                    _reply.readException();
                    Network _result = (Network) _reply.readTypedObject(Network.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public NetworkRequest requestNetwork(int uid, NetworkCapabilities networkCapabilities, int reqType, Messenger messenger, int timeoutSec, IBinder binder, int legacy, int callbackFlags, String callingPackageName, String callingAttributionTag) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeTypedObject(networkCapabilities, 0);
                    _data.writeInt(reqType);
                    _data.writeTypedObject(messenger, 0);
                    _data.writeInt(timeoutSec);
                    _data.writeStrongBinder(binder);
                    _data.writeInt(legacy);
                    _data.writeInt(callbackFlags);
                    _data.writeString(callingPackageName);
                    _data.writeString(callingAttributionTag);
                    this.mRemote.transact(42, _data, _reply, 0);
                    _reply.readException();
                    NetworkRequest _result = (NetworkRequest) _reply.readTypedObject(NetworkRequest.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public NetworkRequest pendingRequestForNetwork(NetworkCapabilities networkCapabilities, PendingIntent operation, String callingPackageName, String callingAttributionTag) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(networkCapabilities, 0);
                    _data.writeTypedObject(operation, 0);
                    _data.writeString(callingPackageName);
                    _data.writeString(callingAttributionTag);
                    this.mRemote.transact(Stub.TRANSACTION_pendingRequestForNetwork, _data, _reply, 0);
                    _reply.readException();
                    NetworkRequest _result = (NetworkRequest) _reply.readTypedObject(NetworkRequest.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void releasePendingNetworkRequest(PendingIntent operation) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(operation, 0);
                    this.mRemote.transact(Stub.TRANSACTION_releasePendingNetworkRequest, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public NetworkRequest listenForNetwork(NetworkCapabilities networkCapabilities, Messenger messenger, IBinder binder, int callbackFlags, String callingPackageName, String callingAttributionTag) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(networkCapabilities, 0);
                    _data.writeTypedObject(messenger, 0);
                    _data.writeStrongBinder(binder);
                    _data.writeInt(callbackFlags);
                    _data.writeString(callingPackageName);
                    _data.writeString(callingAttributionTag);
                    this.mRemote.transact(Stub.TRANSACTION_listenForNetwork, _data, _reply, 0);
                    _reply.readException();
                    NetworkRequest _result = (NetworkRequest) _reply.readTypedObject(NetworkRequest.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void pendingListenForNetwork(NetworkCapabilities networkCapabilities, PendingIntent operation, String callingPackageName, String callingAttributionTag) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(networkCapabilities, 0);
                    _data.writeTypedObject(operation, 0);
                    _data.writeString(callingPackageName);
                    _data.writeString(callingAttributionTag);
                    this.mRemote.transact(Stub.TRANSACTION_pendingListenForNetwork, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void releaseNetworkRequest(NetworkRequest networkRequest) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(networkRequest, 0);
                    this.mRemote.transact(Stub.TRANSACTION_releaseNetworkRequest, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void setAcceptUnvalidated(Network network, boolean accept, boolean always) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(network, 0);
                    _data.writeBoolean(accept);
                    _data.writeBoolean(always);
                    this.mRemote.transact(Stub.TRANSACTION_setAcceptUnvalidated, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void setAcceptPartialConnectivity(Network network, boolean accept, boolean always) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(network, 0);
                    _data.writeBoolean(accept);
                    _data.writeBoolean(always);
                    this.mRemote.transact(Stub.TRANSACTION_setAcceptPartialConnectivity, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void setAvoidUnvalidated(Network network) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(network, 0);
                    this.mRemote.transact(Stub.TRANSACTION_setAvoidUnvalidated, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void startCaptivePortalApp(Network network) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(network, 0);
                    this.mRemote.transact(Stub.TRANSACTION_startCaptivePortalApp, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void startCaptivePortalAppInternal(Network network, Bundle appExtras) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(network, 0);
                    _data.writeTypedObject(appExtras, 0);
                    this.mRemote.transact(Stub.TRANSACTION_startCaptivePortalAppInternal, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public boolean shouldAvoidBadWifi() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_shouldAvoidBadWifi, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public int getMultipathPreference(Network Network) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(Network, 0);
                    this.mRemote.transact(Stub.TRANSACTION_getMultipathPreference, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public NetworkRequest getDefaultRequest() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getDefaultRequest, _data, _reply, 0);
                    _reply.readException();
                    NetworkRequest _result = (NetworkRequest) _reply.readTypedObject(NetworkRequest.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public int getRestoreDefaultNetworkDelay(int networkType) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(networkType);
                    this.mRemote.transact(Stub.TRANSACTION_getRestoreDefaultNetworkDelay, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void factoryReset() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_factoryReset, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void startNattKeepalive(Network network, int intervalSeconds, ISocketKeepaliveCallback cb, String srcAddr, int srcPort, String dstAddr) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(network, 0);
                    _data.writeInt(intervalSeconds);
                    _data.writeStrongInterface(cb);
                    _data.writeString(srcAddr);
                    _data.writeInt(srcPort);
                    _data.writeString(dstAddr);
                    this.mRemote.transact(Stub.TRANSACTION_startNattKeepalive, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void startNattKeepaliveWithFd(Network network, ParcelFileDescriptor pfd, int resourceId, int intervalSeconds, ISocketKeepaliveCallback cb, String srcAddr, String dstAddr, boolean automaticOnOffKeepalives, Network underpinnedNetwork) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(network, 0);
                    _data.writeTypedObject(pfd, 0);
                    _data.writeInt(resourceId);
                    _data.writeInt(intervalSeconds);
                    _data.writeStrongInterface(cb);
                    _data.writeString(srcAddr);
                    _data.writeString(dstAddr);
                    _data.writeBoolean(automaticOnOffKeepalives);
                    _data.writeTypedObject(underpinnedNetwork, 0);
                    this.mRemote.transact(Stub.TRANSACTION_startNattKeepaliveWithFd, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void startTcpKeepalive(Network network, ParcelFileDescriptor pfd, int intervalSeconds, ISocketKeepaliveCallback cb) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(network, 0);
                    _data.writeTypedObject(pfd, 0);
                    _data.writeInt(intervalSeconds);
                    _data.writeStrongInterface(cb);
                    this.mRemote.transact(60, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void stopKeepalive(ISocketKeepaliveCallback cb) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(cb);
                    this.mRemote.transact(Stub.TRANSACTION_stopKeepalive, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public int[] getSupportedKeepalives() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getSupportedKeepalives, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public String getCaptivePortalServerUrl() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getCaptivePortalServerUrl, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public byte[] getNetworkWatchlistConfigHash() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(64, _data, _reply, 0);
                    _reply.readException();
                    byte[] _result = _reply.createByteArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public int getConnectionOwnerUid(ConnectionInfo connectionInfo) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(connectionInfo, 0);
                    this.mRemote.transact(Stub.TRANSACTION_getConnectionOwnerUid, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void registerConnectivityDiagnosticsCallback(IConnectivityDiagnosticsCallback callback, NetworkRequest request, String callingPackageName) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    _data.writeTypedObject(request, 0);
                    _data.writeString(callingPackageName);
                    this.mRemote.transact(Stub.TRANSACTION_registerConnectivityDiagnosticsCallback, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void unregisterConnectivityDiagnosticsCallback(IConnectivityDiagnosticsCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_unregisterConnectivityDiagnosticsCallback, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public IBinder startOrGetTestNetworkService() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(68, _data, _reply, 0);
                    _reply.readException();
                    IBinder _result = _reply.readStrongBinder();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void simulateDataStall(int detectionMethod, long timestampMillis, Network network, PersistableBundle extras) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(detectionMethod);
                    _data.writeLong(timestampMillis);
                    _data.writeTypedObject(network, 0);
                    _data.writeTypedObject(extras, 0);
                    this.mRemote.transact(Stub.TRANSACTION_simulateDataStall, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void systemReady() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_systemReady, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void registerNetworkActivityListener(INetworkActivityListener l) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(l);
                    this.mRemote.transact(Stub.TRANSACTION_registerNetworkActivityListener, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void unregisterNetworkActivityListener(INetworkActivityListener l) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(l);
                    this.mRemote.transact(Stub.TRANSACTION_unregisterNetworkActivityListener, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public boolean isDefaultNetworkActive() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_isDefaultNetworkActive, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void registerQosSocketCallback(QosSocketInfo socketInfo, IQosCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(socketInfo, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_registerQosSocketCallback, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void unregisterQosCallback(IQosCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_unregisterQosCallback, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void setOemNetworkPreference(OemNetworkPreferences preference, IOnCompleteListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(preference, 0);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(Stub.TRANSACTION_setOemNetworkPreference, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void setProfileNetworkPreferences(UserHandle profile, List<ProfileNetworkPreference> preferences, IOnCompleteListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(profile, 0);
                    _Parcel.writeTypedList(_data, preferences, 0);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(Stub.TRANSACTION_setProfileNetworkPreferences, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public int getRestrictBackgroundStatusByCaller() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getRestrictBackgroundStatusByCaller, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void offerNetwork(int providerId, NetworkScore score, NetworkCapabilities caps, INetworkOfferCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(providerId);
                    _data.writeTypedObject(score, 0);
                    _data.writeTypedObject(caps, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_offerNetwork, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void unofferNetwork(INetworkOfferCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(Stub.TRANSACTION_unofferNetwork, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void setTestAllowBadWifiUntil(long timeMs) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeLong(timeMs);
                    this.mRemote.transact(Stub.TRANSACTION_setTestAllowBadWifiUntil, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void setDataSaverEnabled(boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(Stub.TRANSACTION_setDataSaverEnabled, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void setUidFirewallRule(int chain, int uid, int rule) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(chain);
                    _data.writeInt(uid);
                    _data.writeInt(rule);
                    this.mRemote.transact(Stub.TRANSACTION_setUidFirewallRule, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public int getUidFirewallRule(int chain, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(chain);
                    _data.writeInt(uid);
                    this.mRemote.transact(Stub.TRANSACTION_getUidFirewallRule, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void setFirewallChainEnabled(int chain, boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(chain);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(Stub.TRANSACTION_setFirewallChainEnabled, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public boolean getFirewallChainEnabled(int chain) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(chain);
                    this.mRemote.transact(Stub.TRANSACTION_getFirewallChainEnabled, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void replaceFirewallChain(int chain, int[] uids) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(chain);
                    _data.writeIntArray(uids);
                    this.mRemote.transact(Stub.TRANSACTION_replaceFirewallChain, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public IBinder getCompanionDeviceManagerProxyService() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getCompanionDeviceManagerProxyService, _data, _reply, 0);
                    _reply.readException();
                    IBinder _result = _reply.readStrongBinder();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void setVpnNetworkPreference(String session, UidRange[] ranges) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(session);
                    _data.writeTypedArray(ranges, 0);
                    this.mRemote.transact(Stub.TRANSACTION_setVpnNetworkPreference, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public void setTestLowTcpPollingTimerForKeepalive(long timeMs) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeLong(timeMs);
                    this.mRemote.transact(Stub.TRANSACTION_setTestLowTcpPollingTimerForKeepalive, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public IBinder getRoutingCoordinatorService() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getRoutingCoordinatorService, _data, _reply, 0);
                    _reply.readException();
                    IBinder _result = _reply.readStrongBinder();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityManager
            public long getEnabledConnectivityManagerFeatures() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getEnabledConnectivityManagerFeatures, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return TRANSACTION_getRoutingCoordinatorService;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class _Parcel {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void writeTypedList(Parcel parcel, List<T> value, int parcelableFlags) {
            if (value == null) {
                parcel.writeInt(-1);
                return;
            }
            int N = value.size();
            parcel.writeInt(N);
            for (int i = 0; i < N; i++) {
                parcel.writeTypedObject(value.get(i), parcelableFlags);
            }
        }
    }
}
