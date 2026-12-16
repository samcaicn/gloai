package android.net.wifi;

import android.net.Network;
import android.net.wifi.INeworkSelectionOptCb;
import android.net.wifi.IOplusWifiBwCallback;
import android.net.wifi.IOplusWifiEventCallback;
import android.net.wifi.IOplusWifiManager;
import android.net.wifi.IOplusWifiOlkEventCallback;
import android.net.wifi.IPreCacResultCb;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.IntConsumer;
import java.util.stream.IntStream;
import oplus.net.wifi.HotspotClient;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusWifiManager extends IInterface {
    public static final String DESCRIPTOR = "android.net.wifi.IOplusWifiManager";

    void addDnsRecord(int i, int i2, int i3, String str, String[] strArr) throws RemoteException;

    void addTcpRttRecord(long[] jArr) throws RemoteException;

    void addTcpSyncRecord(int i, int i2, int i3, int i4, String str) throws RemoteException;

    boolean agingTestForWifi() throws RemoteException;

    boolean attRequestAuthenticationBeforeTurnOnHotspot(int i, boolean z, int i2) throws RemoteException;

    boolean changeConnectionMode(int i) throws RemoteException;

    boolean checkFWKSupplicantScanBusy() throws RemoteException;

    boolean checkFWKSupportPasspoint() throws RemoteException;

    boolean checkInternalPasspointPresetProvider(String str) throws RemoteException;

    boolean checkPasspointCAExist(String str) throws RemoteException;

    boolean checkPasspointXMLCAExpired(String str) throws RemoteException;

    boolean checkPreCacSupported() throws RemoteException;

    boolean checkSupportP2p5G160M(IPreCacResultCb iPreCacResultCb, int i, boolean z) throws RemoteException;

    boolean checkWiFiDriverStatus() throws RemoteException;

    void clearScanThrottleInfoList() throws RemoteException;

    void clearWifiEventCallback() throws RemoteException;

    void clearWifiOCloudData(boolean z) throws RemoteException;

    void connect(int i, ExtendsWifiConfig extendsWifiConfig, String str, int i2, IBinder iBinder, IBinder iBinder2, int i3) throws RemoteException;

    void dealWithCloudBackupResult(List<String> list, String str) throws RemoteException;

    void dealWithCloudRecoveryData(List<String> list, String str) throws RemoteException;

    void disableDualSta() throws RemoteException;

    boolean disableP2p5G160M() throws RemoteException;

    boolean disableP2p6g320M() throws RemoteException;

    void disableQoEMonitor(String str) throws RemoteException;

    void doRecoveryFromSettingsForSsv() throws RemoteException;

    int enable5g160MSoftAp(boolean z, int i) throws RemoteException;

    boolean enableNetwork(int i, boolean z) throws RemoteException;

    boolean enableP2p5G160M() throws RemoteException;

    boolean enableP2p6g320M(int i) throws RemoteException;

    void enableQoEMonitor(String str) throws RemoteException;

    boolean executeDriverCommand(String str) throws RemoteException;

    String executeDriverCommandWithResult(String str) throws RemoteException;

    void factoryReset() throws RemoteException;

    String[] getAllDualStaApps() throws RemoteException;

    List<OplusScanStatistics> getAllScanStatisticsList(int i) throws RemoteException;

    String[] getAllSlaAcceleratedApps() throws RemoteException;

    String[] getAllSlaAppsAndStates() throws RemoteException;

    List<HotspotClient> getAllowedHotspotClients() throws RemoteException;

    int[] getAvoidChannels() throws RemoteException;

    List<HotspotClient> getBlockedHotspotClients() throws RemoteException;

    List<ScanResult> getCandiateNetwork(String str) throws RemoteException;

    String getCarDistanceDetectionDevices(int i) throws RemoteException;

    Bundle getConfiguredNetworkFromPairedDevice(String str, int i) throws RemoteException;

    List<Bundle> getConfiguredNetworksFromPairedDevice() throws RemoteException;

    List<HotspotClient> getConnectedHotspotClients() throws RemoteException;

    int getCurNetworkState(String str) throws RemoteException;

    Network getCurrentNetwork() throws RemoteException;

    int getDBSCapacity() throws RemoteException;

    String getDeviceName() throws RemoteException;

    int getDualStaEnableState(String str) throws RemoteException;

    int getFTMState() throws RemoteException;

    Map<String, String> getFullLinkStatus(int i) throws RemoteException;

    String getFwStatus() throws RemoteException;

    Map<String, String> getGameMainStreamServIp() throws RemoteException;

    List<ScanResult> getIOTConnectScanResults() throws RemoteException;

    Map getL2Param(String str, int i) throws RemoteException;

    String getNetStateInfo(int i) throws RemoteException;

    int getNetworkAutoChangeDefaultValue() throws RemoteException;

    int getNetworkWlanAssistDefaultValue() throws RemoteException;

    int getORouterBoostSate(String str) throws RemoteException;

    ExtendsWifiInfo getOplusSta2ConnectionInfo() throws RemoteException;

    String getOplusSta2CurConfigKey() throws RemoteException;

    long getOplusSupportedFeatures() throws RemoteException;

    int getPHYCapacity(int i) throws RemoteException;

    boolean getPasspointCertifiedState(String str) throws RemoteException;

    String getPasspointUserName(String str) throws RemoteException;

    int getPreCacStatus() throws RemoteException;

    List<OplusScanStatistics> getScanStatisticsList(String str, int i) throws RemoteException;

    Network getSecondaryWifiNetwork() throws RemoteException;

    boolean getSlaAppState(String str) throws RemoteException;

    long getSlaTotalTraffic() throws RemoteException;

    int getSlaWorkMode() throws RemoteException;

    int getSnifferState() throws RemoteException;

    int[] getSupportedChannels(int i) throws RemoteException;

    String getTargetMacAddress(String str) throws RemoteException;

    int getULLState(String str) throws RemoteException;

    boolean getWJDLinkStats(int i, String[] strArr, Map<String, String> map, boolean[] zArr, Map<String, String> map2, Map<String, String> map3) throws RemoteException;

    Map getWcnBootStatus() throws RemoteException;

    int getWifiBw(int i, int i2) throws RemoteException;

    List<String> getWifiOCloudData(boolean z) throws RemoteException;

    List<String> getWifiRestrictionList(String str, String str2) throws RemoteException;

    int handlePhoneCloneStatus(int i) throws RemoteException;

    boolean hasOCloudDirtyData() throws RemoteException;

    boolean iotConnectScanBusy() throws RemoteException;

    boolean isInSnifferMode() throws RemoteException;

    boolean isOpenApiSupported() throws RemoteException;

    boolean isP2PBeingUsedByForeground() throws RemoteException;

    boolean isP2p5GSupported() throws RemoteException;

    boolean isP2p6GHzBandSupported() throws RemoteException;

    boolean isP2pActiveWithP2p5G160M() throws RemoteException;

    boolean isPrimaryWifi(Network network) throws RemoteException;

    boolean isSoftap5GSupported() throws RemoteException;

    boolean isSoftap6GHzBandSupported() throws RemoteException;

    boolean isSubwifiManuconnect() throws RemoteException;

    boolean isSupport5g160MSoftAp() throws RemoteException;

    boolean isSupport5g160MStaForPhoneClone() throws RemoteException;

    boolean isSupportP2p6G320M() throws RemoteException;

    boolean isSupportSnifferCaptureWithUdp() throws RemoteException;

    boolean isSupportedBwCallback(int i) throws RemoteException;

    boolean isWcnLoadSuccess() throws RemoteException;

    boolean isWifiAutoConnectionDisabled() throws RemoteException;

    int keepSnifferMode(int i) throws RemoteException;

    void manualReconnect() throws RemoteException;

    void notifyGameHighTemperature(int i, String str) throws RemoteException;

    void notifyGameInfoJsonStr(String str) throws RemoteException;

    void notifyGameLatency(String str, String str2) throws RemoteException;

    void notifyGameModeState(boolean z, String str) throws RemoteException;

    void notifyMediaEventToWifi(String str, String str2) throws RemoteException;

    void notifyMeetingWorkingState(boolean z, String str) throws RemoteException;

    List<ScanResult> passpointANQPScanResults(List<ScanResult> list) throws RemoteException;

    void registerCarDistanceDetectionListener(int i, IBinder iBinder) throws RemoteException;

    void registerNetworkSelectionOpt(String str, INeworkSelectionOptCb iNeworkSelectionOptCb) throws RemoteException;

    void registerPreCacResultCallback(IPreCacResultCb iPreCacResultCb) throws RemoteException;

    boolean registerWifiBwCallback(IOplusWifiBwCallback iOplusWifiBwCallback, int[] iArr, int i, int i2, int[] iArr2) throws RemoteException;

    void registerWifiOlkEventCallback(String str, IOplusWifiOlkEventCallback iOplusWifiOlkEventCallback) throws RemoteException;

    int releaseDualSta(String str) throws RemoteException;

    void releaseDualStaNetwork(String str) throws RemoteException;

    boolean removeFromRestrictionList(String str, List<String> list, String str2) throws RemoteException;

    void removeHeIeFromProbeRequest(boolean z) throws RemoteException;

    void removeNetworkByGlobalId(String str, String str2, boolean z) throws RemoteException;

    void removeWifiEventCallback(IOplusWifiEventCallback iOplusWifiEventCallback) throws RemoteException;

    void reportBssScore(String str, Map<String, String> map) throws RemoteException;

    int requestDualSta(String str) throws RemoteException;

    void requestDualStaNetwork(String str) throws RemoteException;

    boolean resetConnectionMode() throws RemoteException;

    boolean restoreWifiNetworkHistoryData(String str) throws RemoteException;

    void resumeFWKPeriodicScan() throws RemoteException;

    String retrieveWifiNetworkHistoryData() throws RemoteException;

    void saveExternalPeerAddress(String str) throws RemoteException;

    void sendABRchange(String str, int i, int i2) throws RemoteException;

    void sendCarKeyConnectState(int i, String str, int i2, String str2) throws RemoteException;

    int sendFTMCommand(String str) throws RemoteException;

    boolean sendIOTConnectProbeReq(String str, int[] iArr, String str2) throws RemoteException;

    void sendStartScoreChange(String str, int i, int i2) throws RemoteException;

    void setAllowedHotspotClients(List<HotspotClient> list) throws RemoteException;

    void setBlockedHotspotClients(List<HotspotClient> list) throws RemoteException;

    void setCastContent(int i, int i2, int i3, String str) throws RemoteException;

    void setCastStatus(int i, int i2, int i3, String str) throws RemoteException;

    void setDirtyFlag(String str, boolean z) throws RemoteException;

    void setLogDump() throws RemoteException;

    void setLogOff() throws RemoteException;

    void setLogOn(long j, String str) throws RemoteException;

    boolean setNfcTriggered(boolean z) throws RemoteException;

    void setOshareEnabled(boolean z, int i, boolean z2, boolean z3) throws RemoteException;

    void setP2pPowerSave(boolean z) throws RemoteException;

    boolean setPasspointCertifiedState(String str) throws RemoteException;

    boolean setPcAutonomousGo(boolean z, int i, String str) throws RemoteException;

    void setScanThrottleInfoList(List<ScanThrottleInfo> list, boolean z) throws RemoteException;

    boolean setSlaAppState(String str, boolean z) throws RemoteException;

    int setSnifferParamWithUdp(int i, int i2, boolean z, boolean z2, boolean z3, int i3) throws RemoteException;

    boolean setSoftApHighTempLimitLevel(int i, int i2) throws RemoteException;

    void setSpecialScanMode(int i, Bundle bundle) throws RemoteException;

    int setToWifiSnifferMode(boolean z, boolean z2) throws RemoteException;

    boolean setWifiAssistantPolicies(int i) throws RemoteException;

    boolean setWifiAutoConnectionDisabled(boolean z) throws RemoteException;

    boolean setWifiEnabledOnlyForTest(boolean z) throws RemoteException;

    void setWifiEventCallback(IOplusWifiEventCallback iOplusWifiEventCallback) throws RemoteException;

    boolean setWifiLowLatencyEnabled(boolean z) throws RemoteException;

    boolean setWifiRestrictionList(String str, List<String> list, String str2) throws RemoteException;

    boolean setWifiSmartAntennaAction(int i) throws RemoteException;

    void settingsDispatchOplusWifi(int i, Bundle bundle) throws RemoteException;

    boolean setupFTMdaemon() throws RemoteException;

    boolean shouldLaunchBrowser(Network network, String str) throws RemoteException;

    int shouldRemoveOplusUrl(int i, String str) throws RemoteException;

    int startFTMMode() throws RemoteException;

    boolean startRxSensTest(ExtendsWifiConfig extendsWifiConfig, String str) throws RemoteException;

    int startSnifferCaptureWithUdp(int i) throws RemoteException;

    int startSnifferMode(int i, int i2, int i3, int i4) throws RemoteException;

    int stopFTMMode() throws RemoteException;

    void stopPreCac() throws RemoteException;

    void stopRxSensTest() throws RemoteException;

    int stopSnifferCaptureWithUdp() throws RemoteException;

    int stopSnifferMode() throws RemoteException;

    boolean suspendFWKPeriodicScan(int i) throws RemoteException;

    void triggerNetworkSelection(String str, int i) throws RemoteException;

    boolean triggerPreCac() throws RemoteException;

    int tryToRestoreWifiSetting() throws RemoteException;

    void unregisterCarDistanceDetectionListener(IBinder iBinder) throws RemoteException;

    void unregisterNetworkSelectionOpt(String str, INeworkSelectionOptCb iNeworkSelectionOptCb) throws RemoteException;

    void unregisterPreCacResultCallback(IPreCacResultCb iPreCacResultCb) throws RemoteException;

    boolean unregisterWifiBwCallback(IOplusWifiBwCallback iOplusWifiBwCallback, int i) throws RemoteException;

    void unregisterWifiOlkEventCallback(String str, IOplusWifiOlkEventCallback iOplusWifiOlkEventCallback) throws RemoteException;

    void updateGlobalId(int i, String str) throws RemoteException;

    boolean wifiLoadDriver(boolean z) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements IOplusWifiManager {
        @Override // android.net.wifi.IOplusWifiManager
        public long getOplusSupportedFeatures() throws RemoteException {
            return 0L;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean setSlaAppState(String pkgName, boolean enabled) throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean getSlaAppState(String pkgName) throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void disableDualSta() throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public String[] getAllSlaAppsAndStates() throws RemoteException {
            return null;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public String[] getAllSlaAcceleratedApps() throws RemoteException {
            return null;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public String[] getAllDualStaApps() throws RemoteException {
            return null;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public int getSlaWorkMode() throws RemoteException {
            return 0;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public long getSlaTotalTraffic() throws RemoteException {
            return 0L;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public ExtendsWifiInfo getOplusSta2ConnectionInfo() throws RemoteException {
            return null;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public String getOplusSta2CurConfigKey() throws RemoteException {
            return null;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public String getTargetMacAddress(String targetIpAddress) throws RemoteException {
            return null;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public Map<String, String> getFullLinkStatus(int ifname) throws RemoteException {
            return null;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean setWifiRestrictionList(String packageName, List<String> list, String type) throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public List<String> getWifiRestrictionList(String packageName, String type) throws RemoteException {
            return null;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean removeFromRestrictionList(String packageName, List<String> list, String type) throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean setWifiAutoConnectionDisabled(boolean disable) throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean isWifiAutoConnectionDisabled() throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void requestDualStaNetwork(String pkgName) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void releaseDualStaNetwork(String pkgName) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean isPrimaryWifi(Network network) throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public Network getSecondaryWifiNetwork() throws RemoteException {
            return null;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean shouldLaunchBrowser(Network network, String redirectUrl) throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void clearWifiOCloudData(boolean hardDelete) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public List<String> getWifiOCloudData(boolean dirtyOnly) throws RemoteException {
            return null;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void updateGlobalId(int itemId, String globalId) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void removeNetworkByGlobalId(String configKey, String globalId, boolean hardDelete) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void setDirtyFlag(String globalId, boolean value) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean hasOCloudDirtyData() throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void dealWithCloudBackupResult(List<String> cloudData, String type) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void dealWithCloudRecoveryData(List<String> cloudData, String type) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean checkPasspointCAExist(String fqdn) throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean checkPasspointXMLCAExpired(String fqdn) throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public List<ScanResult> passpointANQPScanResults(List<ScanResult> scanResults) throws RemoteException {
            return null;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean checkInternalPasspointPresetProvider(String fqdn) throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean checkFWKSupportPasspoint() throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean setPasspointCertifiedState(String signature) throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public String getPasspointUserName(String fqdn) throws RemoteException {
            return null;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean getPasspointCertifiedState(String fqdn) throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean isP2p5GSupported() throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean isSoftap5GSupported() throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean isP2p6GHzBandSupported() throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean isSoftap6GHzBandSupported() throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void setBlockedHotspotClients(List<HotspotClient> clientList) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void setAllowedHotspotClients(List<HotspotClient> clientList) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public List<HotspotClient> getBlockedHotspotClients() throws RemoteException {
            return null;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public List<HotspotClient> getAllowedHotspotClients() throws RemoteException {
            return null;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public List<HotspotClient> getConnectedHotspotClients() throws RemoteException {
            return null;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void notifyGameModeState(boolean state, String pkgName) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void notifyGameLatency(String latencyInfo, String pkgName) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void notifyGameHighTemperature(int temperature, String pkgName) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void notifyGameInfoJsonStr(String gameInfo) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void notifyMeetingWorkingState(boolean state, String pkgName) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public Map<String, String> getGameMainStreamServIp() throws RemoteException {
            return null;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void addDnsRecord(int errCode, int latencyMs, int netId, String hostname, String[] ipAddresses) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void addTcpSyncRecord(int netId, int uid, int errCode, int latency, String ipAddr) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void addTcpRttRecord(long[] data) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public int startSnifferMode(int channel, int bandwidth, int maxPacketNum, int maxPacketSize) throws RemoteException {
            return 0;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public int stopSnifferMode() throws RemoteException {
            return 0;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public int getSnifferState() throws RemoteException {
            return 0;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public int startFTMMode() throws RemoteException {
            return 0;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public int stopFTMMode() throws RemoteException {
            return 0;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public int sendFTMCommand(String ftmCmd) throws RemoteException {
            return 0;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public int getFTMState() throws RemoteException {
            return 0;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean resetConnectionMode() throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean changeConnectionMode(int mode) throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean setupFTMdaemon() throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean executeDriverCommand(String command) throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public String executeDriverCommandWithResult(String command) throws RemoteException {
            return null;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean wifiLoadDriver(boolean enable) throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean checkWiFiDriverStatus() throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public String getFwStatus() throws RemoteException {
            return null;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean agingTestForWifi() throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean setWifiSmartAntennaAction(int action) throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public String getDeviceName() throws RemoteException {
            return null;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void removeHeIeFromProbeRequest(boolean remove) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void setP2pPowerSave(boolean enable) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public int getDBSCapacity() throws RemoteException {
            return 0;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public int getPHYCapacity(int band) throws RemoteException {
            return 0;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public int[] getSupportedChannels(int band) throws RemoteException {
            return null;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public int[] getAvoidChannels() throws RemoteException {
            return null;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean sendIOTConnectProbeReq(String addVendorIE, int[] channels, String hiddenSSIDList) throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public List<ScanResult> getIOTConnectScanResults() throws RemoteException {
            return null;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean suspendFWKPeriodicScan(int disableInterval) throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void resumeFWKPeriodicScan() throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean iotConnectScanBusy() throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean checkFWKSupplicantScanBusy() throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean isSupport5g160MSoftAp() throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean isSupport5g160MStaForPhoneClone() throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public int enable5g160MSoftAp(boolean enabled, int channel) throws RemoteException {
            return 0;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public List<OplusScanStatistics> getScanStatisticsList(String packageName, int timeAgo) throws RemoteException {
            return null;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public List<OplusScanStatistics> getAllScanStatisticsList(int timeAgo) throws RemoteException {
            return null;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public int handlePhoneCloneStatus(int cloneStatus) throws RemoteException {
            return 0;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean enableNetwork(int netId, boolean attemptConnect) throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void connect(int configState, ExtendsWifiConfig config, String pkgeName, int networkId, IBinder binder, IBinder callback, int callbackIdentifier) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public List<ScanResult> getCandiateNetwork(String pkgName) throws RemoteException {
            return null;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public int getCurNetworkState(String pkgName) throws RemoteException {
            return 0;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public Network getCurrentNetwork() throws RemoteException {
            return null;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean isSubwifiManuconnect() throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void setLogOn(long size, String param) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void setLogOff() throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void setLogDump() throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public int tryToRestoreWifiSetting() throws RemoteException {
            return 0;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean isSupportSnifferCaptureWithUdp() throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean isInSnifferMode() throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public int keepSnifferMode(int timeout) throws RemoteException {
            return 0;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public int setToWifiSnifferMode(boolean enable, boolean restoreWifi) throws RemoteException {
            return 0;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public int setSnifferParamWithUdp(int freq, int bandWidth, boolean hT40Above, boolean discardDataBody, boolean discardMgmtBody, int filter) throws RemoteException {
            return 0;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public int startSnifferCaptureWithUdp(int port) throws RemoteException {
            return 0;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public int stopSnifferCaptureWithUdp() throws RemoteException {
            return 0;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean setWifiEnabledOnlyForTest(boolean enable) throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean setWifiAssistantPolicies(int mode) throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean startRxSensTest(ExtendsWifiConfig config, String ip) throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void stopRxSensTest() throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public String getNetStateInfo(int type) throws RemoteException {
            return null;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean attRequestAuthenticationBeforeTurnOnHotspot(int type, boolean state, int carrierId) throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public int getDualStaEnableState(String pkgName) throws RemoteException {
            return 0;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public int getULLState(String pkgName) throws RemoteException {
            return 0;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public int getORouterBoostSate(String pkgName) throws RemoteException {
            return 0;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void enableQoEMonitor(String pkgName) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void disableQoEMonitor(String pkgName) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public Map getL2Param(String pkgName, int netId) throws RemoteException {
            return null;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void sendABRchange(String pkgName, int netId, int abrGear) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void sendStartScoreChange(String pkgName, int netId, int score) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void setWifiEventCallback(IOplusWifiEventCallback callback) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void removeWifiEventCallback(IOplusWifiEventCallback callback) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void clearWifiEventCallback() throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void setScanThrottleInfoList(List<ScanThrottleInfo> exceptionList, boolean foreground) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void clearScanThrottleInfoList() throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean setNfcTriggered(boolean enable) throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void saveExternalPeerAddress(String address) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void setOshareEnabled(boolean enable, int freq, boolean isGo, boolean isStaticIp) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean setPcAutonomousGo(boolean enable, int freq, String reverse) throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void setCastStatus(int type, int state, int role, String reverse) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void setCastContent(int type, int state, int role, String reverse) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void doRecoveryFromSettingsForSsv() throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void notifyMediaEventToWifi(String msg, String pkgName) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public Bundle getConfiguredNetworkFromPairedDevice(String ssid, int keymgmt) throws RemoteException {
            return null;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public List<Bundle> getConfiguredNetworksFromPairedDevice() throws RemoteException {
            return null;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean isWcnLoadSuccess() throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public Map getWcnBootStatus() throws RemoteException {
            return null;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public int requestDualSta(String pkgName) throws RemoteException {
            return 0;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public int releaseDualSta(String pkgName) throws RemoteException {
            return 0;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void registerNetworkSelectionOpt(String pkgName, INeworkSelectionOptCb nwSelectionOptCb) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void unregisterNetworkSelectionOpt(String pkgName, INeworkSelectionOptCb nwSelectionOptCb) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void reportBssScore(String pkgName, Map<String, String> map) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void triggerNetworkSelection(String pkgName, int reason) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean isOpenApiSupported() throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void registerWifiOlkEventCallback(String pkgName, IOplusWifiOlkEventCallback wifiOlkCallback) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void unregisterWifiOlkEventCallback(String pkgName, IOplusWifiOlkEventCallback wifiOlkCallback) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void manualReconnect() throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void settingsDispatchOplusWifi(int eventType, Bundle bundle) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean getWJDLinkStats(int iface, String[] skInfoParaIn, Map<String, String> skInfoOut, boolean[] jitterParaIn, Map<String, String> jitterInfoOut, Map<String, String> jitterDetailOut) throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void factoryReset() throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public int getNetworkAutoChangeDefaultValue() throws RemoteException {
            return 0;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public int getNetworkWlanAssistDefaultValue() throws RemoteException {
            return 0;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean isP2PBeingUsedByForeground() throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean enableP2p6g320M(int freq) throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean disableP2p6g320M() throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean isSupportP2p6G320M() throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean setWifiLowLatencyEnabled(boolean enable) throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public String retrieveWifiNetworkHistoryData() throws RemoteException {
            return null;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean restoreWifiNetworkHistoryData(String data) throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean registerWifiBwCallback(IOplusWifiBwCallback callback, int[] bwBound, int ifaceType, int protocolType, int[] levelDuration) throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean unregisterWifiBwCallback(IOplusWifiBwCallback callback, int ifaceType) throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public int getWifiBw(int ifaceType, int protocolType) throws RemoteException {
            return 0;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean isSupportedBwCallback(int ifaceType) throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean checkPreCacSupported() throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean triggerPreCac() throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public int getPreCacStatus() throws RemoteException {
            return 0;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void stopPreCac() throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void registerPreCacResultCallback(IPreCacResultCb callback) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void unregisterPreCacResultCallback(IPreCacResultCb callback) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean checkSupportP2p5G160M(IPreCacResultCb callback, int identifierin, boolean needCac) throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean isP2pActiveWithP2p5G160M() throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean enableP2p5G160M() throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean disableP2p5G160M() throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public String getCarDistanceDetectionDevices(int type) throws RemoteException {
            return null;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void registerCarDistanceDetectionListener(int type, IBinder callback) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void unregisterCarDistanceDetectionListener(IBinder callback) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void sendCarKeyConnectState(int type, String address, int clientId, String packageName) throws RemoteException {
        }

        @Override // android.net.wifi.IOplusWifiManager
        public boolean setSoftApHighTempLimitLevel(int level, int scene) throws RemoteException {
            return false;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public int shouldRemoveOplusUrl(int uid, String iface) throws RemoteException {
            return 0;
        }

        @Override // android.net.wifi.IOplusWifiManager
        public void setSpecialScanMode(int eventType, Bundle bundle) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements IOplusWifiManager {
        static final int TRANSACTION_addDnsRecord = 55;
        static final int TRANSACTION_addTcpRttRecord = 57;
        static final int TRANSACTION_addTcpSyncRecord = 56;
        static final int TRANSACTION_agingTestForWifi = 73;
        static final int TRANSACTION_attRequestAuthenticationBeforeTurnOnHotspot = 116;
        static final int TRANSACTION_changeConnectionMode = 66;
        static final int TRANSACTION_checkFWKSupplicantScanBusy = 87;
        static final int TRANSACTION_checkFWKSupportPasspoint = 36;
        static final int TRANSACTION_checkInternalPasspointPresetProvider = 35;
        static final int TRANSACTION_checkPasspointCAExist = 32;
        static final int TRANSACTION_checkPasspointXMLCAExpired = 33;
        static final int TRANSACTION_checkPreCacSupported = 168;
        static final int TRANSACTION_checkSupportP2p5G160M = 174;
        static final int TRANSACTION_checkWiFiDriverStatus = 71;
        static final int TRANSACTION_clearScanThrottleInfoList = 129;
        static final int TRANSACTION_clearWifiEventCallback = 127;
        static final int TRANSACTION_clearWifiOCloudData = 24;
        static final int TRANSACTION_connect = 95;
        static final int TRANSACTION_dealWithCloudBackupResult = 30;
        static final int TRANSACTION_dealWithCloudRecoveryData = 31;
        static final int TRANSACTION_disableDualSta = 4;
        static final int TRANSACTION_disableP2p5G160M = 177;
        static final int TRANSACTION_disableP2p6g320M = 159;
        static final int TRANSACTION_disableQoEMonitor = 121;
        static final int TRANSACTION_doRecoveryFromSettingsForSsv = 136;
        static final int TRANSACTION_enable5g160MSoftAp = 90;
        static final int TRANSACTION_enableNetwork = 94;
        static final int TRANSACTION_enableP2p5G160M = 176;
        static final int TRANSACTION_enableP2p6g320M = 158;
        static final int TRANSACTION_enableQoEMonitor = 120;
        static final int TRANSACTION_executeDriverCommand = 68;
        static final int TRANSACTION_executeDriverCommandWithResult = 69;
        static final int TRANSACTION_factoryReset = 154;
        static final int TRANSACTION_getAllDualStaApps = 7;
        static final int TRANSACTION_getAllScanStatisticsList = 92;
        static final int TRANSACTION_getAllSlaAcceleratedApps = 6;
        static final int TRANSACTION_getAllSlaAppsAndStates = 5;
        static final int TRANSACTION_getAllowedHotspotClients = 47;
        static final int TRANSACTION_getAvoidChannels = 81;
        static final int TRANSACTION_getBlockedHotspotClients = 46;
        static final int TRANSACTION_getCandiateNetwork = 96;
        static final int TRANSACTION_getCarDistanceDetectionDevices = 178;
        static final int TRANSACTION_getConfiguredNetworkFromPairedDevice = 138;
        static final int TRANSACTION_getConfiguredNetworksFromPairedDevice = 139;
        static final int TRANSACTION_getConnectedHotspotClients = 48;
        static final int TRANSACTION_getCurNetworkState = 97;
        static final int TRANSACTION_getCurrentNetwork = 98;
        static final int TRANSACTION_getDBSCapacity = 78;
        static final int TRANSACTION_getDeviceName = 75;
        static final int TRANSACTION_getDualStaEnableState = 117;
        static final int TRANSACTION_getFTMState = 64;
        static final int TRANSACTION_getFullLinkStatus = 13;
        static final int TRANSACTION_getFwStatus = 72;
        static final int TRANSACTION_getGameMainStreamServIp = 54;
        static final int TRANSACTION_getIOTConnectScanResults = 83;
        static final int TRANSACTION_getL2Param = 122;
        static final int TRANSACTION_getNetStateInfo = 115;
        static final int TRANSACTION_getNetworkAutoChangeDefaultValue = 155;
        static final int TRANSACTION_getNetworkWlanAssistDefaultValue = 156;
        static final int TRANSACTION_getORouterBoostSate = 119;
        static final int TRANSACTION_getOplusSta2ConnectionInfo = 10;
        static final int TRANSACTION_getOplusSta2CurConfigKey = 11;
        static final int TRANSACTION_getOplusSupportedFeatures = 1;
        static final int TRANSACTION_getPHYCapacity = 79;
        static final int TRANSACTION_getPasspointCertifiedState = 39;
        static final int TRANSACTION_getPasspointUserName = 38;
        static final int TRANSACTION_getPreCacStatus = 170;
        static final int TRANSACTION_getScanStatisticsList = 91;
        static final int TRANSACTION_getSecondaryWifiNetwork = 22;
        static final int TRANSACTION_getSlaAppState = 3;
        static final int TRANSACTION_getSlaTotalTraffic = 9;
        static final int TRANSACTION_getSlaWorkMode = 8;
        static final int TRANSACTION_getSnifferState = 60;
        static final int TRANSACTION_getSupportedChannels = 80;
        static final int TRANSACTION_getTargetMacAddress = 12;
        static final int TRANSACTION_getULLState = 118;
        static final int TRANSACTION_getWJDLinkStats = 153;
        static final int TRANSACTION_getWcnBootStatus = 141;
        static final int TRANSACTION_getWifiBw = 166;
        static final int TRANSACTION_getWifiOCloudData = 25;
        static final int TRANSACTION_getWifiRestrictionList = 15;
        static final int TRANSACTION_handlePhoneCloneStatus = 93;
        static final int TRANSACTION_hasOCloudDirtyData = 29;
        static final int TRANSACTION_iotConnectScanBusy = 86;
        static final int TRANSACTION_isInSnifferMode = 105;
        static final int TRANSACTION_isOpenApiSupported = 148;
        static final int TRANSACTION_isP2PBeingUsedByForeground = 157;
        static final int TRANSACTION_isP2p5GSupported = 40;
        static final int TRANSACTION_isP2p6GHzBandSupported = 42;
        static final int TRANSACTION_isP2pActiveWithP2p5G160M = 175;
        static final int TRANSACTION_isPrimaryWifi = 21;
        static final int TRANSACTION_isSoftap5GSupported = 41;
        static final int TRANSACTION_isSoftap6GHzBandSupported = 43;
        static final int TRANSACTION_isSubwifiManuconnect = 99;
        static final int TRANSACTION_isSupport5g160MSoftAp = 88;
        static final int TRANSACTION_isSupport5g160MStaForPhoneClone = 89;
        static final int TRANSACTION_isSupportP2p6G320M = 160;
        static final int TRANSACTION_isSupportSnifferCaptureWithUdp = 104;
        static final int TRANSACTION_isSupportedBwCallback = 167;
        static final int TRANSACTION_isWcnLoadSuccess = 140;
        static final int TRANSACTION_isWifiAutoConnectionDisabled = 18;
        static final int TRANSACTION_keepSnifferMode = 106;
        static final int TRANSACTION_manualReconnect = 151;
        static final int TRANSACTION_notifyGameHighTemperature = 51;
        static final int TRANSACTION_notifyGameInfoJsonStr = 52;
        static final int TRANSACTION_notifyGameLatency = 50;
        static final int TRANSACTION_notifyGameModeState = 49;
        static final int TRANSACTION_notifyMediaEventToWifi = 137;
        static final int TRANSACTION_notifyMeetingWorkingState = 53;
        static final int TRANSACTION_passpointANQPScanResults = 34;
        static final int TRANSACTION_registerCarDistanceDetectionListener = 179;
        static final int TRANSACTION_registerNetworkSelectionOpt = 144;
        static final int TRANSACTION_registerPreCacResultCallback = 172;
        static final int TRANSACTION_registerWifiBwCallback = 164;
        static final int TRANSACTION_registerWifiOlkEventCallback = 149;
        static final int TRANSACTION_releaseDualSta = 143;
        static final int TRANSACTION_releaseDualStaNetwork = 20;
        static final int TRANSACTION_removeFromRestrictionList = 16;
        static final int TRANSACTION_removeHeIeFromProbeRequest = 76;
        static final int TRANSACTION_removeNetworkByGlobalId = 27;
        static final int TRANSACTION_removeWifiEventCallback = 126;
        static final int TRANSACTION_reportBssScore = 146;
        static final int TRANSACTION_requestDualSta = 142;
        static final int TRANSACTION_requestDualStaNetwork = 19;
        static final int TRANSACTION_resetConnectionMode = 65;
        static final int TRANSACTION_restoreWifiNetworkHistoryData = 163;
        static final int TRANSACTION_resumeFWKPeriodicScan = 85;
        static final int TRANSACTION_retrieveWifiNetworkHistoryData = 162;
        static final int TRANSACTION_saveExternalPeerAddress = 131;
        static final int TRANSACTION_sendABRchange = 123;
        static final int TRANSACTION_sendCarKeyConnectState = 181;
        static final int TRANSACTION_sendFTMCommand = 63;
        static final int TRANSACTION_sendIOTConnectProbeReq = 82;
        static final int TRANSACTION_sendStartScoreChange = 124;
        static final int TRANSACTION_setAllowedHotspotClients = 45;
        static final int TRANSACTION_setBlockedHotspotClients = 44;
        static final int TRANSACTION_setCastContent = 135;
        static final int TRANSACTION_setCastStatus = 134;
        static final int TRANSACTION_setDirtyFlag = 28;
        static final int TRANSACTION_setLogDump = 102;
        static final int TRANSACTION_setLogOff = 101;
        static final int TRANSACTION_setLogOn = 100;
        static final int TRANSACTION_setNfcTriggered = 130;
        static final int TRANSACTION_setOshareEnabled = 132;
        static final int TRANSACTION_setP2pPowerSave = 77;
        static final int TRANSACTION_setPasspointCertifiedState = 37;
        static final int TRANSACTION_setPcAutonomousGo = 133;
        static final int TRANSACTION_setScanThrottleInfoList = 128;
        static final int TRANSACTION_setSlaAppState = 2;
        static final int TRANSACTION_setSnifferParamWithUdp = 108;
        static final int TRANSACTION_setSoftApHighTempLimitLevel = 182;
        static final int TRANSACTION_setSpecialScanMode = 184;
        static final int TRANSACTION_setToWifiSnifferMode = 107;
        static final int TRANSACTION_setWifiAssistantPolicies = 112;
        static final int TRANSACTION_setWifiAutoConnectionDisabled = 17;
        static final int TRANSACTION_setWifiEnabledOnlyForTest = 111;
        static final int TRANSACTION_setWifiEventCallback = 125;
        static final int TRANSACTION_setWifiLowLatencyEnabled = 161;
        static final int TRANSACTION_setWifiRestrictionList = 14;
        static final int TRANSACTION_setWifiSmartAntennaAction = 74;
        static final int TRANSACTION_settingsDispatchOplusWifi = 152;
        static final int TRANSACTION_setupFTMdaemon = 67;
        static final int TRANSACTION_shouldLaunchBrowser = 23;
        static final int TRANSACTION_shouldRemoveOplusUrl = 183;
        static final int TRANSACTION_startFTMMode = 61;
        static final int TRANSACTION_startRxSensTest = 113;
        static final int TRANSACTION_startSnifferCaptureWithUdp = 109;
        static final int TRANSACTION_startSnifferMode = 58;
        static final int TRANSACTION_stopFTMMode = 62;
        static final int TRANSACTION_stopPreCac = 171;
        static final int TRANSACTION_stopRxSensTest = 114;
        static final int TRANSACTION_stopSnifferCaptureWithUdp = 110;
        static final int TRANSACTION_stopSnifferMode = 59;
        static final int TRANSACTION_suspendFWKPeriodicScan = 84;
        static final int TRANSACTION_triggerNetworkSelection = 147;
        static final int TRANSACTION_triggerPreCac = 169;
        static final int TRANSACTION_tryToRestoreWifiSetting = 103;
        static final int TRANSACTION_unregisterCarDistanceDetectionListener = 180;
        static final int TRANSACTION_unregisterNetworkSelectionOpt = 145;
        static final int TRANSACTION_unregisterPreCacResultCallback = 173;
        static final int TRANSACTION_unregisterWifiBwCallback = 165;
        static final int TRANSACTION_unregisterWifiOlkEventCallback = 150;
        static final int TRANSACTION_updateGlobalId = 26;
        static final int TRANSACTION_wifiLoadDriver = 70;

        public Stub() {
            attachInterface(this, IOplusWifiManager.DESCRIPTOR);
        }

        public static IOplusWifiManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IOplusWifiManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IOplusWifiManager)) {
                return (IOplusWifiManager) iin;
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
                    return "getOplusSupportedFeatures";
                case 2:
                    return "setSlaAppState";
                case 3:
                    return "getSlaAppState";
                case 4:
                    return "disableDualSta";
                case 5:
                    return "getAllSlaAppsAndStates";
                case 6:
                    return "getAllSlaAcceleratedApps";
                case 7:
                    return "getAllDualStaApps";
                case 8:
                    return "getSlaWorkMode";
                case 9:
                    return "getSlaTotalTraffic";
                case 10:
                    return "getOplusSta2ConnectionInfo";
                case 11:
                    return "getOplusSta2CurConfigKey";
                case 12:
                    return "getTargetMacAddress";
                case 13:
                    return "getFullLinkStatus";
                case 14:
                    return "setWifiRestrictionList";
                case 15:
                    return "getWifiRestrictionList";
                case 16:
                    return "removeFromRestrictionList";
                case 17:
                    return "setWifiAutoConnectionDisabled";
                case 18:
                    return "isWifiAutoConnectionDisabled";
                case 19:
                    return "requestDualStaNetwork";
                case 20:
                    return "releaseDualStaNetwork";
                case 21:
                    return "isPrimaryWifi";
                case 22:
                    return "getSecondaryWifiNetwork";
                case 23:
                    return "shouldLaunchBrowser";
                case 24:
                    return "clearWifiOCloudData";
                case 25:
                    return "getWifiOCloudData";
                case 26:
                    return "updateGlobalId";
                case 27:
                    return "removeNetworkByGlobalId";
                case 28:
                    return "setDirtyFlag";
                case 29:
                    return "hasOCloudDirtyData";
                case 30:
                    return "dealWithCloudBackupResult";
                case 31:
                    return "dealWithCloudRecoveryData";
                case 32:
                    return "checkPasspointCAExist";
                case 33:
                    return "checkPasspointXMLCAExpired";
                case 34:
                    return "passpointANQPScanResults";
                case 35:
                    return "checkInternalPasspointPresetProvider";
                case 36:
                    return "checkFWKSupportPasspoint";
                case 37:
                    return "setPasspointCertifiedState";
                case 38:
                    return "getPasspointUserName";
                case 39:
                    return "getPasspointCertifiedState";
                case 40:
                    return "isP2p5GSupported";
                case 41:
                    return "isSoftap5GSupported";
                case 42:
                    return "isP2p6GHzBandSupported";
                case 43:
                    return "isSoftap6GHzBandSupported";
                case 44:
                    return "setBlockedHotspotClients";
                case 45:
                    return "setAllowedHotspotClients";
                case 46:
                    return "getBlockedHotspotClients";
                case 47:
                    return "getAllowedHotspotClients";
                case 48:
                    return "getConnectedHotspotClients";
                case 49:
                    return "notifyGameModeState";
                case 50:
                    return "notifyGameLatency";
                case 51:
                    return "notifyGameHighTemperature";
                case 52:
                    return "notifyGameInfoJsonStr";
                case 53:
                    return "notifyMeetingWorkingState";
                case 54:
                    return "getGameMainStreamServIp";
                case 55:
                    return "addDnsRecord";
                case 56:
                    return "addTcpSyncRecord";
                case 57:
                    return "addTcpRttRecord";
                case 58:
                    return "startSnifferMode";
                case 59:
                    return "stopSnifferMode";
                case 60:
                    return "getSnifferState";
                case 61:
                    return "startFTMMode";
                case 62:
                    return "stopFTMMode";
                case 63:
                    return "sendFTMCommand";
                case 64:
                    return "getFTMState";
                case 65:
                    return "resetConnectionMode";
                case 66:
                    return "changeConnectionMode";
                case 67:
                    return "setupFTMdaemon";
                case 68:
                    return "executeDriverCommand";
                case 69:
                    return "executeDriverCommandWithResult";
                case 70:
                    return "wifiLoadDriver";
                case 71:
                    return "checkWiFiDriverStatus";
                case 72:
                    return "getFwStatus";
                case 73:
                    return "agingTestForWifi";
                case 74:
                    return "setWifiSmartAntennaAction";
                case 75:
                    return "getDeviceName";
                case 76:
                    return "removeHeIeFromProbeRequest";
                case 77:
                    return "setP2pPowerSave";
                case 78:
                    return "getDBSCapacity";
                case 79:
                    return "getPHYCapacity";
                case 80:
                    return "getSupportedChannels";
                case 81:
                    return "getAvoidChannels";
                case 82:
                    return "sendIOTConnectProbeReq";
                case 83:
                    return "getIOTConnectScanResults";
                case 84:
                    return "suspendFWKPeriodicScan";
                case 85:
                    return "resumeFWKPeriodicScan";
                case 86:
                    return "iotConnectScanBusy";
                case 87:
                    return "checkFWKSupplicantScanBusy";
                case 88:
                    return "isSupport5g160MSoftAp";
                case 89:
                    return "isSupport5g160MStaForPhoneClone";
                case 90:
                    return "enable5g160MSoftAp";
                case 91:
                    return "getScanStatisticsList";
                case 92:
                    return "getAllScanStatisticsList";
                case 93:
                    return "handlePhoneCloneStatus";
                case 94:
                    return "enableNetwork";
                case 95:
                    return "connect";
                case 96:
                    return "getCandiateNetwork";
                case 97:
                    return "getCurNetworkState";
                case 98:
                    return "getCurrentNetwork";
                case 99:
                    return "isSubwifiManuconnect";
                case 100:
                    return "setLogOn";
                case 101:
                    return "setLogOff";
                case 102:
                    return "setLogDump";
                case 103:
                    return "tryToRestoreWifiSetting";
                case 104:
                    return "isSupportSnifferCaptureWithUdp";
                case 105:
                    return "isInSnifferMode";
                case 106:
                    return "keepSnifferMode";
                case 107:
                    return "setToWifiSnifferMode";
                case 108:
                    return "setSnifferParamWithUdp";
                case 109:
                    return "startSnifferCaptureWithUdp";
                case 110:
                    return "stopSnifferCaptureWithUdp";
                case 111:
                    return "setWifiEnabledOnlyForTest";
                case 112:
                    return "setWifiAssistantPolicies";
                case 113:
                    return "startRxSensTest";
                case 114:
                    return "stopRxSensTest";
                case 115:
                    return "getNetStateInfo";
                case 116:
                    return "attRequestAuthenticationBeforeTurnOnHotspot";
                case 117:
                    return "getDualStaEnableState";
                case 118:
                    return "getULLState";
                case 119:
                    return "getORouterBoostSate";
                case 120:
                    return "enableQoEMonitor";
                case 121:
                    return "disableQoEMonitor";
                case 122:
                    return "getL2Param";
                case 123:
                    return "sendABRchange";
                case 124:
                    return "sendStartScoreChange";
                case 125:
                    return "setWifiEventCallback";
                case 126:
                    return "removeWifiEventCallback";
                case 127:
                    return "clearWifiEventCallback";
                case 128:
                    return "setScanThrottleInfoList";
                case 129:
                    return "clearScanThrottleInfoList";
                case 130:
                    return "setNfcTriggered";
                case 131:
                    return "saveExternalPeerAddress";
                case 132:
                    return "setOshareEnabled";
                case 133:
                    return "setPcAutonomousGo";
                case 134:
                    return "setCastStatus";
                case 135:
                    return "setCastContent";
                case 136:
                    return "doRecoveryFromSettingsForSsv";
                case 137:
                    return "notifyMediaEventToWifi";
                case 138:
                    return "getConfiguredNetworkFromPairedDevice";
                case 139:
                    return "getConfiguredNetworksFromPairedDevice";
                case 140:
                    return "isWcnLoadSuccess";
                case 141:
                    return "getWcnBootStatus";
                case 142:
                    return "requestDualSta";
                case 143:
                    return "releaseDualSta";
                case 144:
                    return "registerNetworkSelectionOpt";
                case 145:
                    return "unregisterNetworkSelectionOpt";
                case 146:
                    return "reportBssScore";
                case 147:
                    return "triggerNetworkSelection";
                case 148:
                    return "isOpenApiSupported";
                case 149:
                    return "registerWifiOlkEventCallback";
                case 150:
                    return "unregisterWifiOlkEventCallback";
                case 151:
                    return "manualReconnect";
                case 152:
                    return "settingsDispatchOplusWifi";
                case 153:
                    return "getWJDLinkStats";
                case 154:
                    return "factoryReset";
                case 155:
                    return "getNetworkAutoChangeDefaultValue";
                case 156:
                    return "getNetworkWlanAssistDefaultValue";
                case 157:
                    return "isP2PBeingUsedByForeground";
                case 158:
                    return "enableP2p6g320M";
                case 159:
                    return "disableP2p6g320M";
                case 160:
                    return "isSupportP2p6G320M";
                case 161:
                    return "setWifiLowLatencyEnabled";
                case TRANSACTION_retrieveWifiNetworkHistoryData /* 162 */:
                    return "retrieveWifiNetworkHistoryData";
                case 163:
                    return "restoreWifiNetworkHistoryData";
                case 164:
                    return "registerWifiBwCallback";
                case 165:
                    return "unregisterWifiBwCallback";
                case 166:
                    return "getWifiBw";
                case 167:
                    return "isSupportedBwCallback";
                case 168:
                    return "checkPreCacSupported";
                case 169:
                    return "triggerPreCac";
                case 170:
                    return "getPreCacStatus";
                case 171:
                    return "stopPreCac";
                case 172:
                    return "registerPreCacResultCallback";
                case 173:
                    return "unregisterPreCacResultCallback";
                case 174:
                    return "checkSupportP2p5G160M";
                case 175:
                    return "isP2pActiveWithP2p5G160M";
                case 176:
                    return "enableP2p5G160M";
                case 177:
                    return "disableP2p5G160M";
                case 178:
                    return "getCarDistanceDetectionDevices";
                case 179:
                    return "registerCarDistanceDetectionListener";
                case 180:
                    return "unregisterCarDistanceDetectionListener";
                case 181:
                    return "sendCarKeyConnectState";
                case 182:
                    return "setSoftApHighTempLimitLevel";
                case 183:
                    return "shouldRemoveOplusUrl";
                case 184:
                    return "setSpecialScanMode";
                default:
                    return null;
            }
        }

        public String getTransactionName(int transactionCode) {
            return getDefaultTransactionName(transactionCode);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, final Parcel data, final Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IOplusWifiManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IOplusWifiManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    long _result = getOplusSupportedFeatures();
                    reply.writeNoException();
                    reply.writeLong(_result);
                    return true;
                case 2:
                    String _arg0 = data.readString();
                    boolean _arg1 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result2 = setSlaAppState(_arg0, _arg1);
                    reply.writeNoException();
                    reply.writeBoolean(_result2);
                    return true;
                case 3:
                    String _arg02 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result3 = getSlaAppState(_arg02);
                    reply.writeNoException();
                    reply.writeBoolean(_result3);
                    return true;
                case 4:
                    disableDualSta();
                    reply.writeNoException();
                    return true;
                case 5:
                    String[] _result4 = getAllSlaAppsAndStates();
                    reply.writeNoException();
                    reply.writeStringArray(_result4);
                    return true;
                case 6:
                    String[] _result5 = getAllSlaAcceleratedApps();
                    reply.writeNoException();
                    reply.writeStringArray(_result5);
                    return true;
                case 7:
                    String[] _result6 = getAllDualStaApps();
                    reply.writeNoException();
                    reply.writeStringArray(_result6);
                    return true;
                case 8:
                    int _result7 = getSlaWorkMode();
                    reply.writeNoException();
                    reply.writeInt(_result7);
                    return true;
                case 9:
                    long _result8 = getSlaTotalTraffic();
                    reply.writeNoException();
                    reply.writeLong(_result8);
                    return true;
                case 10:
                    ExtendsWifiInfo _result9 = getOplusSta2ConnectionInfo();
                    reply.writeNoException();
                    reply.writeTypedObject(_result9, 1);
                    return true;
                case 11:
                    String _result10 = getOplusSta2CurConfigKey();
                    reply.writeNoException();
                    reply.writeString(_result10);
                    return true;
                case 12:
                    String _arg03 = data.readString();
                    data.enforceNoDataAvail();
                    String _result11 = getTargetMacAddress(_arg03);
                    reply.writeNoException();
                    reply.writeString(_result11);
                    return true;
                case 13:
                    int _arg04 = data.readInt();
                    data.enforceNoDataAvail();
                    Map<String, String> _result12 = getFullLinkStatus(_arg04);
                    reply.writeNoException();
                    if (_result12 == null) {
                        reply.writeInt(-1);
                    } else {
                        reply.writeInt(_result12.size());
                        _result12.forEach(new BiConsumer() { // from class: android.net.wifi.IOplusWifiManager$Stub$$ExternalSyntheticLambda0
                            @Override // java.util.function.BiConsumer
                            public final void accept(Object obj, Object obj2) {
                                IOplusWifiManager.Stub.lambda$onTransact$0(reply, (String) obj, (String) obj2);
                            }
                        });
                    }
                    return true;
                case 14:
                    String _arg05 = data.readString();
                    List<String> _arg12 = data.createStringArrayList();
                    String _arg2 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result13 = setWifiRestrictionList(_arg05, _arg12, _arg2);
                    reply.writeNoException();
                    reply.writeBoolean(_result13);
                    return true;
                case 15:
                    String _arg06 = data.readString();
                    String _arg13 = data.readString();
                    data.enforceNoDataAvail();
                    List<String> _result14 = getWifiRestrictionList(_arg06, _arg13);
                    reply.writeNoException();
                    reply.writeStringList(_result14);
                    return true;
                case 16:
                    String _arg07 = data.readString();
                    List<String> _arg14 = data.createStringArrayList();
                    String _arg22 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result15 = removeFromRestrictionList(_arg07, _arg14, _arg22);
                    reply.writeNoException();
                    reply.writeBoolean(_result15);
                    return true;
                case 17:
                    boolean _arg08 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result16 = setWifiAutoConnectionDisabled(_arg08);
                    reply.writeNoException();
                    reply.writeBoolean(_result16);
                    return true;
                case 18:
                    boolean _result17 = isWifiAutoConnectionDisabled();
                    reply.writeNoException();
                    reply.writeBoolean(_result17);
                    return true;
                case 19:
                    String _arg09 = data.readString();
                    data.enforceNoDataAvail();
                    requestDualStaNetwork(_arg09);
                    reply.writeNoException();
                    return true;
                case 20:
                    String _arg010 = data.readString();
                    data.enforceNoDataAvail();
                    releaseDualStaNetwork(_arg010);
                    reply.writeNoException();
                    return true;
                case 21:
                    Network _arg011 = (Network) data.readTypedObject(Network.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result18 = isPrimaryWifi(_arg011);
                    reply.writeNoException();
                    reply.writeBoolean(_result18);
                    return true;
                case 22:
                    Network _result19 = getSecondaryWifiNetwork();
                    reply.writeNoException();
                    reply.writeTypedObject(_result19, 1);
                    return true;
                case 23:
                    Network _arg012 = (Network) data.readTypedObject(Network.CREATOR);
                    String _arg15 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result20 = shouldLaunchBrowser(_arg012, _arg15);
                    reply.writeNoException();
                    reply.writeBoolean(_result20);
                    return true;
                case 24:
                    boolean _arg013 = data.readBoolean();
                    data.enforceNoDataAvail();
                    clearWifiOCloudData(_arg013);
                    reply.writeNoException();
                    return true;
                case 25:
                    boolean _arg014 = data.readBoolean();
                    data.enforceNoDataAvail();
                    List<String> _result21 = getWifiOCloudData(_arg014);
                    reply.writeNoException();
                    reply.writeStringList(_result21);
                    return true;
                case 26:
                    int _arg015 = data.readInt();
                    String _arg16 = data.readString();
                    data.enforceNoDataAvail();
                    updateGlobalId(_arg015, _arg16);
                    reply.writeNoException();
                    return true;
                case 27:
                    String _arg016 = data.readString();
                    String _arg17 = data.readString();
                    boolean _arg23 = data.readBoolean();
                    data.enforceNoDataAvail();
                    removeNetworkByGlobalId(_arg016, _arg17, _arg23);
                    reply.writeNoException();
                    return true;
                case 28:
                    String _arg017 = data.readString();
                    boolean _arg18 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setDirtyFlag(_arg017, _arg18);
                    reply.writeNoException();
                    return true;
                case 29:
                    boolean _result22 = hasOCloudDirtyData();
                    reply.writeNoException();
                    reply.writeBoolean(_result22);
                    return true;
                case 30:
                    List<String> _arg018 = data.createStringArrayList();
                    String _arg19 = data.readString();
                    data.enforceNoDataAvail();
                    dealWithCloudBackupResult(_arg018, _arg19);
                    reply.writeNoException();
                    return true;
                case 31:
                    List<String> _arg019 = data.createStringArrayList();
                    String _arg110 = data.readString();
                    data.enforceNoDataAvail();
                    dealWithCloudRecoveryData(_arg019, _arg110);
                    reply.writeNoException();
                    return true;
                case 32:
                    String _arg020 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result23 = checkPasspointCAExist(_arg020);
                    reply.writeNoException();
                    reply.writeBoolean(_result23);
                    return true;
                case 33:
                    String _arg021 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result24 = checkPasspointXMLCAExpired(_arg021);
                    reply.writeNoException();
                    reply.writeBoolean(_result24);
                    return true;
                case 34:
                    List<ScanResult> _arg022 = data.createTypedArrayList(ScanResult.CREATOR);
                    data.enforceNoDataAvail();
                    List<ScanResult> _result25 = passpointANQPScanResults(_arg022);
                    reply.writeNoException();
                    reply.writeTypedList(_result25, 1);
                    return true;
                case 35:
                    String _arg023 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result26 = checkInternalPasspointPresetProvider(_arg023);
                    reply.writeNoException();
                    reply.writeBoolean(_result26);
                    return true;
                case 36:
                    boolean _result27 = checkFWKSupportPasspoint();
                    reply.writeNoException();
                    reply.writeBoolean(_result27);
                    return true;
                case 37:
                    String _arg024 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result28 = setPasspointCertifiedState(_arg024);
                    reply.writeNoException();
                    reply.writeBoolean(_result28);
                    return true;
                case 38:
                    String _arg025 = data.readString();
                    data.enforceNoDataAvail();
                    String _result29 = getPasspointUserName(_arg025);
                    reply.writeNoException();
                    reply.writeString(_result29);
                    return true;
                case 39:
                    String _arg026 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result30 = getPasspointCertifiedState(_arg026);
                    reply.writeNoException();
                    reply.writeBoolean(_result30);
                    return true;
                case 40:
                    boolean _result31 = isP2p5GSupported();
                    reply.writeNoException();
                    reply.writeBoolean(_result31);
                    return true;
                case 41:
                    boolean _result32 = isSoftap5GSupported();
                    reply.writeNoException();
                    reply.writeBoolean(_result32);
                    return true;
                case 42:
                    boolean _result33 = isP2p6GHzBandSupported();
                    reply.writeNoException();
                    reply.writeBoolean(_result33);
                    return true;
                case 43:
                    boolean _result34 = isSoftap6GHzBandSupported();
                    reply.writeNoException();
                    reply.writeBoolean(_result34);
                    return true;
                case 44:
                    List<HotspotClient> _arg027 = data.createTypedArrayList(HotspotClient.CREATOR);
                    data.enforceNoDataAvail();
                    setBlockedHotspotClients(_arg027);
                    reply.writeNoException();
                    return true;
                case 45:
                    List<HotspotClient> _arg028 = data.createTypedArrayList(HotspotClient.CREATOR);
                    data.enforceNoDataAvail();
                    setAllowedHotspotClients(_arg028);
                    reply.writeNoException();
                    return true;
                case 46:
                    List<HotspotClient> _result35 = getBlockedHotspotClients();
                    reply.writeNoException();
                    reply.writeTypedList(_result35, 1);
                    return true;
                case 47:
                    List<HotspotClient> _result36 = getAllowedHotspotClients();
                    reply.writeNoException();
                    reply.writeTypedList(_result36, 1);
                    return true;
                case 48:
                    List<HotspotClient> _result37 = getConnectedHotspotClients();
                    reply.writeNoException();
                    reply.writeTypedList(_result37, 1);
                    return true;
                case 49:
                    boolean _arg029 = data.readBoolean();
                    String _arg111 = data.readString();
                    data.enforceNoDataAvail();
                    notifyGameModeState(_arg029, _arg111);
                    reply.writeNoException();
                    return true;
                case 50:
                    String _arg030 = data.readString();
                    String _arg112 = data.readString();
                    data.enforceNoDataAvail();
                    notifyGameLatency(_arg030, _arg112);
                    reply.writeNoException();
                    return true;
                case 51:
                    int _arg031 = data.readInt();
                    String _arg113 = data.readString();
                    data.enforceNoDataAvail();
                    notifyGameHighTemperature(_arg031, _arg113);
                    reply.writeNoException();
                    return true;
                case 52:
                    String _arg032 = data.readString();
                    data.enforceNoDataAvail();
                    notifyGameInfoJsonStr(_arg032);
                    reply.writeNoException();
                    return true;
                case 53:
                    boolean _arg033 = data.readBoolean();
                    String _arg114 = data.readString();
                    data.enforceNoDataAvail();
                    notifyMeetingWorkingState(_arg033, _arg114);
                    reply.writeNoException();
                    return true;
                case 54:
                    Map<String, String> _result38 = getGameMainStreamServIp();
                    reply.writeNoException();
                    if (_result38 == null) {
                        reply.writeInt(-1);
                    } else {
                        reply.writeInt(_result38.size());
                        _result38.forEach(new BiConsumer() { // from class: android.net.wifi.IOplusWifiManager$Stub$$ExternalSyntheticLambda1
                            @Override // java.util.function.BiConsumer
                            public final void accept(Object obj, Object obj2) {
                                IOplusWifiManager.Stub.lambda$onTransact$1(reply, (String) obj, (String) obj2);
                            }
                        });
                    }
                    return true;
                case 55:
                    int _arg034 = data.readInt();
                    int _arg115 = data.readInt();
                    int _arg24 = data.readInt();
                    String _arg3 = data.readString();
                    String[] _arg4 = data.createStringArray();
                    data.enforceNoDataAvail();
                    addDnsRecord(_arg034, _arg115, _arg24, _arg3, _arg4);
                    reply.writeNoException();
                    return true;
                case 56:
                    int _arg035 = data.readInt();
                    int _arg116 = data.readInt();
                    int _arg25 = data.readInt();
                    int _arg32 = data.readInt();
                    String _arg42 = data.readString();
                    data.enforceNoDataAvail();
                    addTcpSyncRecord(_arg035, _arg116, _arg25, _arg32, _arg42);
                    reply.writeNoException();
                    return true;
                case 57:
                    long[] _arg036 = data.createLongArray();
                    data.enforceNoDataAvail();
                    addTcpRttRecord(_arg036);
                    reply.writeNoException();
                    return true;
                case 58:
                    int _arg037 = data.readInt();
                    int _arg117 = data.readInt();
                    int _arg26 = data.readInt();
                    int _arg33 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result39 = startSnifferMode(_arg037, _arg117, _arg26, _arg33);
                    reply.writeNoException();
                    reply.writeInt(_result39);
                    return true;
                case 59:
                    int _result40 = stopSnifferMode();
                    reply.writeNoException();
                    reply.writeInt(_result40);
                    return true;
                case 60:
                    int _result41 = getSnifferState();
                    reply.writeNoException();
                    reply.writeInt(_result41);
                    return true;
                case 61:
                    int _result42 = startFTMMode();
                    reply.writeNoException();
                    reply.writeInt(_result42);
                    return true;
                case 62:
                    int _result43 = stopFTMMode();
                    reply.writeNoException();
                    reply.writeInt(_result43);
                    return true;
                case 63:
                    String _arg038 = data.readString();
                    data.enforceNoDataAvail();
                    int _result44 = sendFTMCommand(_arg038);
                    reply.writeNoException();
                    reply.writeInt(_result44);
                    return true;
                case 64:
                    int _result45 = getFTMState();
                    reply.writeNoException();
                    reply.writeInt(_result45);
                    return true;
                case 65:
                    boolean _result46 = resetConnectionMode();
                    reply.writeNoException();
                    reply.writeBoolean(_result46);
                    return true;
                case 66:
                    int _arg039 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result47 = changeConnectionMode(_arg039);
                    reply.writeNoException();
                    reply.writeBoolean(_result47);
                    return true;
                case 67:
                    boolean _result48 = setupFTMdaemon();
                    reply.writeNoException();
                    reply.writeBoolean(_result48);
                    return true;
                case 68:
                    String _arg040 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result49 = executeDriverCommand(_arg040);
                    reply.writeNoException();
                    reply.writeBoolean(_result49);
                    return true;
                case 69:
                    String _arg041 = data.readString();
                    data.enforceNoDataAvail();
                    String _result50 = executeDriverCommandWithResult(_arg041);
                    reply.writeNoException();
                    reply.writeString(_result50);
                    return true;
                case 70:
                    boolean _arg042 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result51 = wifiLoadDriver(_arg042);
                    reply.writeNoException();
                    reply.writeBoolean(_result51);
                    return true;
                case 71:
                    boolean _result52 = checkWiFiDriverStatus();
                    reply.writeNoException();
                    reply.writeBoolean(_result52);
                    return true;
                case 72:
                    String _result53 = getFwStatus();
                    reply.writeNoException();
                    reply.writeString(_result53);
                    return true;
                case 73:
                    boolean _result54 = agingTestForWifi();
                    reply.writeNoException();
                    reply.writeBoolean(_result54);
                    return true;
                case 74:
                    int _arg043 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result55 = setWifiSmartAntennaAction(_arg043);
                    reply.writeNoException();
                    reply.writeBoolean(_result55);
                    return true;
                case 75:
                    String _result56 = getDeviceName();
                    reply.writeNoException();
                    reply.writeString(_result56);
                    return true;
                case 76:
                    boolean _arg044 = data.readBoolean();
                    data.enforceNoDataAvail();
                    removeHeIeFromProbeRequest(_arg044);
                    reply.writeNoException();
                    return true;
                case 77:
                    boolean _arg045 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setP2pPowerSave(_arg045);
                    reply.writeNoException();
                    return true;
                case 78:
                    int _result57 = getDBSCapacity();
                    reply.writeNoException();
                    reply.writeInt(_result57);
                    return true;
                case 79:
                    int _arg046 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result58 = getPHYCapacity(_arg046);
                    reply.writeNoException();
                    reply.writeInt(_result58);
                    return true;
                case 80:
                    int _arg047 = data.readInt();
                    data.enforceNoDataAvail();
                    int[] _result59 = getSupportedChannels(_arg047);
                    reply.writeNoException();
                    reply.writeIntArray(_result59);
                    return true;
                case 81:
                    int[] _result60 = getAvoidChannels();
                    reply.writeNoException();
                    reply.writeIntArray(_result60);
                    return true;
                case 82:
                    String _arg048 = data.readString();
                    int[] _arg118 = data.createIntArray();
                    String _arg27 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result61 = sendIOTConnectProbeReq(_arg048, _arg118, _arg27);
                    reply.writeNoException();
                    reply.writeBoolean(_result61);
                    return true;
                case 83:
                    List<ScanResult> _result62 = getIOTConnectScanResults();
                    reply.writeNoException();
                    reply.writeTypedList(_result62, 1);
                    return true;
                case 84:
                    int _arg049 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result63 = suspendFWKPeriodicScan(_arg049);
                    reply.writeNoException();
                    reply.writeBoolean(_result63);
                    return true;
                case 85:
                    resumeFWKPeriodicScan();
                    reply.writeNoException();
                    return true;
                case 86:
                    boolean _result64 = iotConnectScanBusy();
                    reply.writeNoException();
                    reply.writeBoolean(_result64);
                    return true;
                case 87:
                    boolean _result65 = checkFWKSupplicantScanBusy();
                    reply.writeNoException();
                    reply.writeBoolean(_result65);
                    return true;
                case 88:
                    boolean _result66 = isSupport5g160MSoftAp();
                    reply.writeNoException();
                    reply.writeBoolean(_result66);
                    return true;
                case 89:
                    boolean _result67 = isSupport5g160MStaForPhoneClone();
                    reply.writeNoException();
                    reply.writeBoolean(_result67);
                    return true;
                case 90:
                    boolean _arg050 = data.readBoolean();
                    int _arg119 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result68 = enable5g160MSoftAp(_arg050, _arg119);
                    reply.writeNoException();
                    reply.writeInt(_result68);
                    return true;
                case 91:
                    String _arg051 = data.readString();
                    int _arg120 = data.readInt();
                    data.enforceNoDataAvail();
                    List<OplusScanStatistics> _result69 = getScanStatisticsList(_arg051, _arg120);
                    reply.writeNoException();
                    reply.writeTypedList(_result69, 1);
                    return true;
                case 92:
                    int _arg052 = data.readInt();
                    data.enforceNoDataAvail();
                    List<OplusScanStatistics> _result70 = getAllScanStatisticsList(_arg052);
                    reply.writeNoException();
                    reply.writeTypedList(_result70, 1);
                    return true;
                case 93:
                    int _arg053 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result71 = handlePhoneCloneStatus(_arg053);
                    reply.writeNoException();
                    reply.writeInt(_result71);
                    return true;
                case 94:
                    int _arg054 = data.readInt();
                    boolean _arg121 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result72 = enableNetwork(_arg054, _arg121);
                    reply.writeNoException();
                    reply.writeBoolean(_result72);
                    return true;
                case 95:
                    int _arg055 = data.readInt();
                    ExtendsWifiConfig _arg122 = (ExtendsWifiConfig) data.readTypedObject(ExtendsWifiConfig.CREATOR);
                    String _arg28 = data.readString();
                    int _arg34 = data.readInt();
                    IBinder _arg43 = data.readStrongBinder();
                    IBinder _arg5 = data.readStrongBinder();
                    int _arg6 = data.readInt();
                    data.enforceNoDataAvail();
                    connect(_arg055, _arg122, _arg28, _arg34, _arg43, _arg5, _arg6);
                    reply.writeNoException();
                    return true;
                case 96:
                    String _arg056 = data.readString();
                    data.enforceNoDataAvail();
                    List<ScanResult> _result73 = getCandiateNetwork(_arg056);
                    reply.writeNoException();
                    reply.writeTypedList(_result73, 1);
                    return true;
                case 97:
                    String _arg057 = data.readString();
                    data.enforceNoDataAvail();
                    int _result74 = getCurNetworkState(_arg057);
                    reply.writeNoException();
                    reply.writeInt(_result74);
                    return true;
                case 98:
                    Network _result75 = getCurrentNetwork();
                    reply.writeNoException();
                    reply.writeTypedObject(_result75, 1);
                    return true;
                case 99:
                    boolean _result76 = isSubwifiManuconnect();
                    reply.writeNoException();
                    reply.writeBoolean(_result76);
                    return true;
                case 100:
                    long _arg058 = data.readLong();
                    String _arg123 = data.readString();
                    data.enforceNoDataAvail();
                    setLogOn(_arg058, _arg123);
                    reply.writeNoException();
                    return true;
                case 101:
                    setLogOff();
                    reply.writeNoException();
                    return true;
                case 102:
                    setLogDump();
                    reply.writeNoException();
                    return true;
                case 103:
                    int _result77 = tryToRestoreWifiSetting();
                    reply.writeNoException();
                    reply.writeInt(_result77);
                    return true;
                case 104:
                    boolean _result78 = isSupportSnifferCaptureWithUdp();
                    reply.writeNoException();
                    reply.writeBoolean(_result78);
                    return true;
                case 105:
                    boolean _result79 = isInSnifferMode();
                    reply.writeNoException();
                    reply.writeBoolean(_result79);
                    return true;
                case 106:
                    int _arg059 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result80 = keepSnifferMode(_arg059);
                    reply.writeNoException();
                    reply.writeInt(_result80);
                    return true;
                case 107:
                    boolean _arg060 = data.readBoolean();
                    boolean _arg124 = data.readBoolean();
                    data.enforceNoDataAvail();
                    int _result81 = setToWifiSnifferMode(_arg060, _arg124);
                    reply.writeNoException();
                    reply.writeInt(_result81);
                    return true;
                case 108:
                    int _arg061 = data.readInt();
                    int _arg125 = data.readInt();
                    boolean _arg29 = data.readBoolean();
                    boolean _arg35 = data.readBoolean();
                    boolean _arg44 = data.readBoolean();
                    int _arg52 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result82 = setSnifferParamWithUdp(_arg061, _arg125, _arg29, _arg35, _arg44, _arg52);
                    reply.writeNoException();
                    reply.writeInt(_result82);
                    return true;
                case 109:
                    int _arg062 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result83 = startSnifferCaptureWithUdp(_arg062);
                    reply.writeNoException();
                    reply.writeInt(_result83);
                    return true;
                case 110:
                    int _result84 = stopSnifferCaptureWithUdp();
                    reply.writeNoException();
                    reply.writeInt(_result84);
                    return true;
                case 111:
                    boolean _arg063 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result85 = setWifiEnabledOnlyForTest(_arg063);
                    reply.writeNoException();
                    reply.writeBoolean(_result85);
                    return true;
                case 112:
                    int _arg064 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result86 = setWifiAssistantPolicies(_arg064);
                    reply.writeNoException();
                    reply.writeBoolean(_result86);
                    return true;
                case 113:
                    ExtendsWifiConfig _arg065 = (ExtendsWifiConfig) data.readTypedObject(ExtendsWifiConfig.CREATOR);
                    String _arg126 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result87 = startRxSensTest(_arg065, _arg126);
                    reply.writeNoException();
                    reply.writeBoolean(_result87);
                    return true;
                case 114:
                    stopRxSensTest();
                    reply.writeNoException();
                    return true;
                case 115:
                    int _arg066 = data.readInt();
                    data.enforceNoDataAvail();
                    String _result88 = getNetStateInfo(_arg066);
                    reply.writeNoException();
                    reply.writeString(_result88);
                    return true;
                case 116:
                    int _arg067 = data.readInt();
                    boolean _arg127 = data.readBoolean();
                    int _arg210 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result89 = attRequestAuthenticationBeforeTurnOnHotspot(_arg067, _arg127, _arg210);
                    reply.writeNoException();
                    reply.writeBoolean(_result89);
                    return true;
                case 117:
                    String _arg068 = data.readString();
                    data.enforceNoDataAvail();
                    int _result90 = getDualStaEnableState(_arg068);
                    reply.writeNoException();
                    reply.writeInt(_result90);
                    return true;
                case 118:
                    String _arg069 = data.readString();
                    data.enforceNoDataAvail();
                    int _result91 = getULLState(_arg069);
                    reply.writeNoException();
                    reply.writeInt(_result91);
                    return true;
                case 119:
                    String _arg070 = data.readString();
                    data.enforceNoDataAvail();
                    int _result92 = getORouterBoostSate(_arg070);
                    reply.writeNoException();
                    reply.writeInt(_result92);
                    return true;
                case 120:
                    String _arg071 = data.readString();
                    data.enforceNoDataAvail();
                    enableQoEMonitor(_arg071);
                    reply.writeNoException();
                    return true;
                case 121:
                    String _arg072 = data.readString();
                    data.enforceNoDataAvail();
                    disableQoEMonitor(_arg072);
                    reply.writeNoException();
                    return true;
                case 122:
                    String _arg073 = data.readString();
                    int _arg128 = data.readInt();
                    data.enforceNoDataAvail();
                    Map _result93 = getL2Param(_arg073, _arg128);
                    reply.writeNoException();
                    reply.writeMap(_result93);
                    return true;
                case 123:
                    String _arg074 = data.readString();
                    int _arg129 = data.readInt();
                    int _arg211 = data.readInt();
                    data.enforceNoDataAvail();
                    sendABRchange(_arg074, _arg129, _arg211);
                    reply.writeNoException();
                    return true;
                case 124:
                    String _arg075 = data.readString();
                    int _arg130 = data.readInt();
                    int _arg212 = data.readInt();
                    data.enforceNoDataAvail();
                    sendStartScoreChange(_arg075, _arg130, _arg212);
                    reply.writeNoException();
                    return true;
                case 125:
                    IOplusWifiEventCallback _arg076 = IOplusWifiEventCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    setWifiEventCallback(_arg076);
                    reply.writeNoException();
                    return true;
                case 126:
                    IOplusWifiEventCallback _arg077 = IOplusWifiEventCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    removeWifiEventCallback(_arg077);
                    reply.writeNoException();
                    return true;
                case 127:
                    clearWifiEventCallback();
                    reply.writeNoException();
                    return true;
                case 128:
                    List<ScanThrottleInfo> _arg078 = data.createTypedArrayList(ScanThrottleInfo.CREATOR);
                    boolean _arg131 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setScanThrottleInfoList(_arg078, _arg131);
                    reply.writeNoException();
                    return true;
                case 129:
                    clearScanThrottleInfoList();
                    reply.writeNoException();
                    return true;
                case 130:
                    boolean _arg079 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result94 = setNfcTriggered(_arg079);
                    reply.writeNoException();
                    reply.writeBoolean(_result94);
                    return true;
                case 131:
                    String _arg080 = data.readString();
                    data.enforceNoDataAvail();
                    saveExternalPeerAddress(_arg080);
                    reply.writeNoException();
                    return true;
                case 132:
                    boolean _arg081 = data.readBoolean();
                    int _arg132 = data.readInt();
                    boolean _arg213 = data.readBoolean();
                    boolean _arg36 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setOshareEnabled(_arg081, _arg132, _arg213, _arg36);
                    reply.writeNoException();
                    return true;
                case 133:
                    boolean _arg082 = data.readBoolean();
                    int _arg133 = data.readInt();
                    String _arg214 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result95 = setPcAutonomousGo(_arg082, _arg133, _arg214);
                    reply.writeNoException();
                    reply.writeBoolean(_result95);
                    return true;
                case 134:
                    int _arg083 = data.readInt();
                    int _arg134 = data.readInt();
                    int _arg215 = data.readInt();
                    String _arg37 = data.readString();
                    data.enforceNoDataAvail();
                    setCastStatus(_arg083, _arg134, _arg215, _arg37);
                    reply.writeNoException();
                    return true;
                case 135:
                    int _arg084 = data.readInt();
                    int _arg135 = data.readInt();
                    int _arg216 = data.readInt();
                    String _arg38 = data.readString();
                    data.enforceNoDataAvail();
                    setCastContent(_arg084, _arg135, _arg216, _arg38);
                    reply.writeNoException();
                    return true;
                case 136:
                    doRecoveryFromSettingsForSsv();
                    reply.writeNoException();
                    return true;
                case 137:
                    String _arg085 = data.readString();
                    String _arg136 = data.readString();
                    data.enforceNoDataAvail();
                    notifyMediaEventToWifi(_arg085, _arg136);
                    reply.writeNoException();
                    return true;
                case 138:
                    String _arg086 = data.readString();
                    int _arg137 = data.readInt();
                    data.enforceNoDataAvail();
                    Bundle _result96 = getConfiguredNetworkFromPairedDevice(_arg086, _arg137);
                    reply.writeNoException();
                    reply.writeTypedObject(_result96, 1);
                    return true;
                case 139:
                    List<Bundle> _result97 = getConfiguredNetworksFromPairedDevice();
                    reply.writeNoException();
                    reply.writeTypedList(_result97, 1);
                    return true;
                case 140:
                    boolean _result98 = isWcnLoadSuccess();
                    reply.writeNoException();
                    reply.writeBoolean(_result98);
                    return true;
                case 141:
                    Map _result99 = getWcnBootStatus();
                    reply.writeNoException();
                    reply.writeMap(_result99);
                    return true;
                case 142:
                    String _arg087 = data.readString();
                    data.enforceNoDataAvail();
                    int _result100 = requestDualSta(_arg087);
                    reply.writeNoException();
                    reply.writeInt(_result100);
                    return true;
                case 143:
                    String _arg088 = data.readString();
                    data.enforceNoDataAvail();
                    int _result101 = releaseDualSta(_arg088);
                    reply.writeNoException();
                    reply.writeInt(_result101);
                    return true;
                case 144:
                    String _arg089 = data.readString();
                    INeworkSelectionOptCb _arg138 = INeworkSelectionOptCb.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerNetworkSelectionOpt(_arg089, _arg138);
                    reply.writeNoException();
                    return true;
                case 145:
                    String _arg090 = data.readString();
                    INeworkSelectionOptCb _arg139 = INeworkSelectionOptCb.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterNetworkSelectionOpt(_arg090, _arg139);
                    reply.writeNoException();
                    return true;
                case 146:
                    String _arg091 = data.readString();
                    int N = data.readInt();
                    final Map<String, String> _arg140 = N < 0 ? null : new HashMap<>();
                    IntStream.range(0, N).forEach(new IntConsumer() { // from class: android.net.wifi.IOplusWifiManager$Stub$$ExternalSyntheticLambda2
                        @Override // java.util.function.IntConsumer
                        public final void accept(int i) {
                            IOplusWifiManager.Stub.lambda$onTransact$2(data, _arg140, i);
                        }
                    });
                    data.enforceNoDataAvail();
                    reportBssScore(_arg091, _arg140);
                    reply.writeNoException();
                    return true;
                case 147:
                    String _arg092 = data.readString();
                    int _arg141 = data.readInt();
                    data.enforceNoDataAvail();
                    triggerNetworkSelection(_arg092, _arg141);
                    reply.writeNoException();
                    return true;
                case 148:
                    boolean _result102 = isOpenApiSupported();
                    reply.writeNoException();
                    reply.writeBoolean(_result102);
                    return true;
                case 149:
                    String _arg093 = data.readString();
                    IOplusWifiOlkEventCallback _arg142 = IOplusWifiOlkEventCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerWifiOlkEventCallback(_arg093, _arg142);
                    reply.writeNoException();
                    return true;
                case 150:
                    String _arg094 = data.readString();
                    IOplusWifiOlkEventCallback _arg143 = IOplusWifiOlkEventCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterWifiOlkEventCallback(_arg094, _arg143);
                    reply.writeNoException();
                    return true;
                case 151:
                    manualReconnect();
                    reply.writeNoException();
                    return true;
                case 152:
                    int _arg095 = data.readInt();
                    Bundle _arg144 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    settingsDispatchOplusWifi(_arg095, _arg144);
                    reply.writeNoException();
                    return true;
                case 153:
                    int _arg096 = data.readInt();
                    String[] _arg145 = data.createStringArray();
                    Map<String, String> _arg217 = new HashMap<>();
                    boolean[] _arg39 = data.createBooleanArray();
                    Map<String, String> _arg45 = new HashMap<>();
                    Map<String, String> _arg53 = new HashMap<>();
                    data.enforceNoDataAvail();
                    boolean _result103 = getWJDLinkStats(_arg096, _arg145, _arg217, _arg39, _arg45, _arg53);
                    reply.writeNoException();
                    reply.writeBoolean(_result103);
                    reply.writeInt(_arg217.size());
                    _arg217.forEach(new BiConsumer() { // from class: android.net.wifi.IOplusWifiManager$Stub$$ExternalSyntheticLambda3
                        @Override // java.util.function.BiConsumer
                        public final void accept(Object obj, Object obj2) {
                            IOplusWifiManager.Stub.lambda$onTransact$3(reply, (String) obj, (String) obj2);
                        }
                    });
                    reply.writeInt(_arg45.size());
                    _arg45.forEach(new BiConsumer() { // from class: android.net.wifi.IOplusWifiManager$Stub$$ExternalSyntheticLambda4
                        @Override // java.util.function.BiConsumer
                        public final void accept(Object obj, Object obj2) {
                            IOplusWifiManager.Stub.lambda$onTransact$4(reply, (String) obj, (String) obj2);
                        }
                    });
                    reply.writeInt(_arg53.size());
                    _arg53.forEach(new BiConsumer() { // from class: android.net.wifi.IOplusWifiManager$Stub$$ExternalSyntheticLambda5
                        @Override // java.util.function.BiConsumer
                        public final void accept(Object obj, Object obj2) {
                            IOplusWifiManager.Stub.lambda$onTransact$5(reply, (String) obj, (String) obj2);
                        }
                    });
                    return true;
                case 154:
                    factoryReset();
                    reply.writeNoException();
                    return true;
                case 155:
                    int _result104 = getNetworkAutoChangeDefaultValue();
                    reply.writeNoException();
                    reply.writeInt(_result104);
                    return true;
                case 156:
                    int _result105 = getNetworkWlanAssistDefaultValue();
                    reply.writeNoException();
                    reply.writeInt(_result105);
                    return true;
                case 157:
                    boolean _result106 = isP2PBeingUsedByForeground();
                    reply.writeNoException();
                    reply.writeBoolean(_result106);
                    return true;
                case 158:
                    int _arg097 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result107 = enableP2p6g320M(_arg097);
                    reply.writeNoException();
                    reply.writeBoolean(_result107);
                    return true;
                case 159:
                    boolean _result108 = disableP2p6g320M();
                    reply.writeNoException();
                    reply.writeBoolean(_result108);
                    return true;
                case 160:
                    boolean _result109 = isSupportP2p6G320M();
                    reply.writeNoException();
                    reply.writeBoolean(_result109);
                    return true;
                case 161:
                    boolean _arg098 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result110 = setWifiLowLatencyEnabled(_arg098);
                    reply.writeNoException();
                    reply.writeBoolean(_result110);
                    return true;
                case TRANSACTION_retrieveWifiNetworkHistoryData /* 162 */:
                    String _result111 = retrieveWifiNetworkHistoryData();
                    reply.writeNoException();
                    reply.writeString(_result111);
                    return true;
                case 163:
                    String _arg099 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result112 = restoreWifiNetworkHistoryData(_arg099);
                    reply.writeNoException();
                    reply.writeBoolean(_result112);
                    return true;
                case 164:
                    IOplusWifiBwCallback _arg0100 = IOplusWifiBwCallback.Stub.asInterface(data.readStrongBinder());
                    int[] _arg146 = data.createIntArray();
                    int _arg218 = data.readInt();
                    int _arg310 = data.readInt();
                    int[] _arg46 = data.createIntArray();
                    data.enforceNoDataAvail();
                    boolean _result113 = registerWifiBwCallback(_arg0100, _arg146, _arg218, _arg310, _arg46);
                    reply.writeNoException();
                    reply.writeBoolean(_result113);
                    return true;
                case 165:
                    IOplusWifiBwCallback _arg0101 = IOplusWifiBwCallback.Stub.asInterface(data.readStrongBinder());
                    int _arg147 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result114 = unregisterWifiBwCallback(_arg0101, _arg147);
                    reply.writeNoException();
                    reply.writeBoolean(_result114);
                    return true;
                case 166:
                    int _arg0102 = data.readInt();
                    int _arg148 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result115 = getWifiBw(_arg0102, _arg148);
                    reply.writeNoException();
                    reply.writeInt(_result115);
                    return true;
                case 167:
                    int _arg0103 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result116 = isSupportedBwCallback(_arg0103);
                    reply.writeNoException();
                    reply.writeBoolean(_result116);
                    return true;
                case 168:
                    boolean _result117 = checkPreCacSupported();
                    reply.writeNoException();
                    reply.writeBoolean(_result117);
                    return true;
                case 169:
                    boolean _result118 = triggerPreCac();
                    reply.writeNoException();
                    reply.writeBoolean(_result118);
                    return true;
                case 170:
                    int _result119 = getPreCacStatus();
                    reply.writeNoException();
                    reply.writeInt(_result119);
                    return true;
                case 171:
                    stopPreCac();
                    reply.writeNoException();
                    return true;
                case 172:
                    IPreCacResultCb _arg0104 = IPreCacResultCb.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerPreCacResultCallback(_arg0104);
                    reply.writeNoException();
                    return true;
                case 173:
                    IPreCacResultCb _arg0105 = IPreCacResultCb.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterPreCacResultCallback(_arg0105);
                    reply.writeNoException();
                    return true;
                case 174:
                    IPreCacResultCb _arg0106 = IPreCacResultCb.Stub.asInterface(data.readStrongBinder());
                    int _arg149 = data.readInt();
                    boolean _arg219 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result120 = checkSupportP2p5G160M(_arg0106, _arg149, _arg219);
                    reply.writeNoException();
                    reply.writeBoolean(_result120);
                    return true;
                case 175:
                    boolean _result121 = isP2pActiveWithP2p5G160M();
                    reply.writeNoException();
                    reply.writeBoolean(_result121);
                    return true;
                case 176:
                    boolean _result122 = enableP2p5G160M();
                    reply.writeNoException();
                    reply.writeBoolean(_result122);
                    return true;
                case 177:
                    boolean _result123 = disableP2p5G160M();
                    reply.writeNoException();
                    reply.writeBoolean(_result123);
                    return true;
                case 178:
                    int _arg0107 = data.readInt();
                    data.enforceNoDataAvail();
                    String _result124 = getCarDistanceDetectionDevices(_arg0107);
                    reply.writeNoException();
                    reply.writeString(_result124);
                    return true;
                case 179:
                    int _arg0108 = data.readInt();
                    IBinder _arg150 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    registerCarDistanceDetectionListener(_arg0108, _arg150);
                    reply.writeNoException();
                    return true;
                case 180:
                    IBinder _arg0109 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    unregisterCarDistanceDetectionListener(_arg0109);
                    reply.writeNoException();
                    return true;
                case 181:
                    int _arg0110 = data.readInt();
                    String _arg151 = data.readString();
                    int _arg220 = data.readInt();
                    String _arg311 = data.readString();
                    data.enforceNoDataAvail();
                    sendCarKeyConnectState(_arg0110, _arg151, _arg220, _arg311);
                    return true;
                case 182:
                    int _arg0111 = data.readInt();
                    int _arg152 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result125 = setSoftApHighTempLimitLevel(_arg0111, _arg152);
                    reply.writeNoException();
                    reply.writeBoolean(_result125);
                    return true;
                case 183:
                    int _arg0112 = data.readInt();
                    String _arg153 = data.readString();
                    data.enforceNoDataAvail();
                    int _result126 = shouldRemoveOplusUrl(_arg0112, _arg153);
                    reply.writeNoException();
                    reply.writeInt(_result126);
                    return true;
                case 184:
                    int _arg0113 = data.readInt();
                    Bundle _arg154 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    setSpecialScanMode(_arg0113, _arg154);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$onTransact$0(Parcel reply, String k, String v) {
            reply.writeString(k);
            reply.writeString(v);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$onTransact$1(Parcel reply, String k, String v) {
            reply.writeString(k);
            reply.writeString(v);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$onTransact$2(Parcel data, Map _arg1, int i) {
            String k = data.readString();
            String v = data.readString();
            _arg1.put(k, v);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$onTransact$3(Parcel reply, String k, String v) {
            reply.writeString(k);
            reply.writeString(v);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$onTransact$4(Parcel reply, String k, String v) {
            reply.writeString(k);
            reply.writeString(v);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$onTransact$5(Parcel reply, String k, String v) {
            reply.writeString(k);
            reply.writeString(v);
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IOplusWifiManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOplusWifiManager.DESCRIPTOR;
            }

            @Override // android.net.wifi.IOplusWifiManager
            public long getOplusSupportedFeatures() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean setSlaAppState(String pkgName, boolean enabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeBoolean(enabled);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean getSlaAppState(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void disableDualSta() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public String[] getAllSlaAppsAndStates() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    String[] _result = _reply.createStringArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public String[] getAllSlaAcceleratedApps() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    String[] _result = _reply.createStringArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public String[] getAllDualStaApps() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    String[] _result = _reply.createStringArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public int getSlaWorkMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public long getSlaTotalTraffic() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public ExtendsWifiInfo getOplusSta2ConnectionInfo() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    ExtendsWifiInfo _result = (ExtendsWifiInfo) _reply.readTypedObject(ExtendsWifiInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public String getOplusSta2CurConfigKey() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public String getTargetMacAddress(String targetIpAddress) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(targetIpAddress);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public Map<String, String> getFullLinkStatus(int ifname) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                final Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeInt(ifname);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                    int N = _reply.readInt();
                    final Map<String, String> _result = N < 0 ? null : new HashMap<>();
                    IntStream.range(0, N).forEach(new IntConsumer() { // from class: android.net.wifi.IOplusWifiManager$Stub$Proxy$$ExternalSyntheticLambda5
                        @Override // java.util.function.IntConsumer
                        public final void accept(int i) {
                            IOplusWifiManager.Stub.Proxy.lambda$getFullLinkStatus$0(_reply, _result, i);
                        }
                    });
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            public static /* synthetic */ void lambda$getFullLinkStatus$0(Parcel _reply, Map _result, int i) {
                String k = _reply.readString();
                String v = _reply.readString();
                _result.put(k, v);
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean setWifiRestrictionList(String packageName, List<String> list, String type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeStringList(list);
                    _data.writeString(type);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public List<String> getWifiRestrictionList(String packageName, String type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeString(type);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean removeFromRestrictionList(String packageName, List<String> list, String type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeStringList(list);
                    _data.writeString(type);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean setWifiAutoConnectionDisabled(boolean disable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeBoolean(disable);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean isWifiAutoConnectionDisabled() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void requestDualStaNetwork(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void releaseDualStaNetwork(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean isPrimaryWifi(Network network) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeTypedObject(network, 0);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public Network getSecondaryWifiNetwork() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(22, _data, _reply, 0);
                    _reply.readException();
                    Network _result = (Network) _reply.readTypedObject(Network.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean shouldLaunchBrowser(Network network, String redirectUrl) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeTypedObject(network, 0);
                    _data.writeString(redirectUrl);
                    this.mRemote.transact(23, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void clearWifiOCloudData(boolean hardDelete) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeBoolean(hardDelete);
                    this.mRemote.transact(24, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public List<String> getWifiOCloudData(boolean dirtyOnly) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeBoolean(dirtyOnly);
                    this.mRemote.transact(25, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void updateGlobalId(int itemId, String globalId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeInt(itemId);
                    _data.writeString(globalId);
                    this.mRemote.transact(26, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void removeNetworkByGlobalId(String configKey, String globalId, boolean hardDelete) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(configKey);
                    _data.writeString(globalId);
                    _data.writeBoolean(hardDelete);
                    this.mRemote.transact(27, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void setDirtyFlag(String globalId, boolean value) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(globalId);
                    _data.writeBoolean(value);
                    this.mRemote.transact(28, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean hasOCloudDirtyData() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(29, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void dealWithCloudBackupResult(List<String> cloudData, String type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeStringList(cloudData);
                    _data.writeString(type);
                    this.mRemote.transact(30, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void dealWithCloudRecoveryData(List<String> cloudData, String type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeStringList(cloudData);
                    _data.writeString(type);
                    this.mRemote.transact(31, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean checkPasspointCAExist(String fqdn) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(fqdn);
                    this.mRemote.transact(32, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean checkPasspointXMLCAExpired(String fqdn) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(fqdn);
                    this.mRemote.transact(33, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public List<ScanResult> passpointANQPScanResults(List<ScanResult> scanResults) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeTypedList(scanResults, 0);
                    this.mRemote.transact(34, _data, _reply, 0);
                    _reply.readException();
                    List<ScanResult> _result = _reply.createTypedArrayList(ScanResult.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean checkInternalPasspointPresetProvider(String fqdn) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(fqdn);
                    this.mRemote.transact(35, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean checkFWKSupportPasspoint() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(36, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean setPasspointCertifiedState(String signature) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(signature);
                    this.mRemote.transact(37, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public String getPasspointUserName(String fqdn) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(fqdn);
                    this.mRemote.transact(38, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean getPasspointCertifiedState(String fqdn) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(fqdn);
                    this.mRemote.transact(39, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean isP2p5GSupported() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(40, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean isSoftap5GSupported() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(41, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean isP2p6GHzBandSupported() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(42, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean isSoftap6GHzBandSupported() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(43, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void setBlockedHotspotClients(List<HotspotClient> clientList) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeTypedList(clientList, 0);
                    this.mRemote.transact(44, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void setAllowedHotspotClients(List<HotspotClient> clientList) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeTypedList(clientList, 0);
                    this.mRemote.transact(45, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public List<HotspotClient> getBlockedHotspotClients() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(46, _data, _reply, 0);
                    _reply.readException();
                    List<HotspotClient> _result = _reply.createTypedArrayList(HotspotClient.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public List<HotspotClient> getAllowedHotspotClients() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(47, _data, _reply, 0);
                    _reply.readException();
                    List<HotspotClient> _result = _reply.createTypedArrayList(HotspotClient.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public List<HotspotClient> getConnectedHotspotClients() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(48, _data, _reply, 0);
                    _reply.readException();
                    List<HotspotClient> _result = _reply.createTypedArrayList(HotspotClient.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void notifyGameModeState(boolean state, String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeBoolean(state);
                    _data.writeString(pkgName);
                    this.mRemote.transact(49, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void notifyGameLatency(String latencyInfo, String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(latencyInfo);
                    _data.writeString(pkgName);
                    this.mRemote.transact(50, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void notifyGameHighTemperature(int temperature, String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeInt(temperature);
                    _data.writeString(pkgName);
                    this.mRemote.transact(51, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void notifyGameInfoJsonStr(String gameInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(gameInfo);
                    this.mRemote.transact(52, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void notifyMeetingWorkingState(boolean state, String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeBoolean(state);
                    _data.writeString(pkgName);
                    this.mRemote.transact(53, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public Map<String, String> getGameMainStreamServIp() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                final Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(54, _data, _reply, 0);
                    _reply.readException();
                    int N = _reply.readInt();
                    final Map<String, String> _result = N < 0 ? null : new HashMap<>();
                    IntStream.range(0, N).forEach(new IntConsumer() { // from class: android.net.wifi.IOplusWifiManager$Stub$Proxy$$ExternalSyntheticLambda4
                        @Override // java.util.function.IntConsumer
                        public final void accept(int i) {
                            IOplusWifiManager.Stub.Proxy.lambda$getGameMainStreamServIp$1(_reply, _result, i);
                        }
                    });
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            public static /* synthetic */ void lambda$getGameMainStreamServIp$1(Parcel _reply, Map _result, int i) {
                String k = _reply.readString();
                String v = _reply.readString();
                _result.put(k, v);
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void addDnsRecord(int errCode, int latencyMs, int netId, String hostname, String[] ipAddresses) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeInt(errCode);
                    _data.writeInt(latencyMs);
                    _data.writeInt(netId);
                    _data.writeString(hostname);
                    _data.writeStringArray(ipAddresses);
                    this.mRemote.transact(55, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void addTcpSyncRecord(int netId, int uid, int errCode, int latency, String ipAddr) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeInt(netId);
                    _data.writeInt(uid);
                    _data.writeInt(errCode);
                    _data.writeInt(latency);
                    _data.writeString(ipAddr);
                    this.mRemote.transact(56, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void addTcpRttRecord(long[] data) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeLongArray(data);
                    this.mRemote.transact(57, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public int startSnifferMode(int channel, int bandwidth, int maxPacketNum, int maxPacketSize) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeInt(channel);
                    _data.writeInt(bandwidth);
                    _data.writeInt(maxPacketNum);
                    _data.writeInt(maxPacketSize);
                    this.mRemote.transact(58, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public int stopSnifferMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(59, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public int getSnifferState() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(60, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public int startFTMMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(61, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public int stopFTMMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(62, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public int sendFTMCommand(String ftmCmd) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(ftmCmd);
                    this.mRemote.transact(63, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public int getFTMState() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(64, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean resetConnectionMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(65, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean changeConnectionMode(int mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeInt(mode);
                    this.mRemote.transact(66, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean setupFTMdaemon() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(67, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean executeDriverCommand(String command) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(command);
                    this.mRemote.transact(68, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public String executeDriverCommandWithResult(String command) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(command);
                    this.mRemote.transact(69, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean wifiLoadDriver(boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(70, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean checkWiFiDriverStatus() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(71, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public String getFwStatus() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(72, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean agingTestForWifi() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(73, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean setWifiSmartAntennaAction(int action) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeInt(action);
                    this.mRemote.transact(74, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public String getDeviceName() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(75, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void removeHeIeFromProbeRequest(boolean remove) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeBoolean(remove);
                    this.mRemote.transact(76, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void setP2pPowerSave(boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(77, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public int getDBSCapacity() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(78, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public int getPHYCapacity(int band) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeInt(band);
                    this.mRemote.transact(79, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public int[] getSupportedChannels(int band) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeInt(band);
                    this.mRemote.transact(80, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public int[] getAvoidChannels() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(81, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean sendIOTConnectProbeReq(String addVendorIE, int[] channels, String hiddenSSIDList) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(addVendorIE);
                    _data.writeIntArray(channels);
                    _data.writeString(hiddenSSIDList);
                    this.mRemote.transact(82, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public List<ScanResult> getIOTConnectScanResults() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(83, _data, _reply, 0);
                    _reply.readException();
                    List<ScanResult> _result = _reply.createTypedArrayList(ScanResult.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean suspendFWKPeriodicScan(int disableInterval) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeInt(disableInterval);
                    this.mRemote.transact(84, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void resumeFWKPeriodicScan() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(85, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean iotConnectScanBusy() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(86, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean checkFWKSupplicantScanBusy() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(87, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean isSupport5g160MSoftAp() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(88, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean isSupport5g160MStaForPhoneClone() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(89, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public int enable5g160MSoftAp(boolean enabled, int channel) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeBoolean(enabled);
                    _data.writeInt(channel);
                    this.mRemote.transact(90, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public List<OplusScanStatistics> getScanStatisticsList(String packageName, int timeAgo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(timeAgo);
                    this.mRemote.transact(91, _data, _reply, 0);
                    _reply.readException();
                    List<OplusScanStatistics> _result = _reply.createTypedArrayList(OplusScanStatistics.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public List<OplusScanStatistics> getAllScanStatisticsList(int timeAgo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeInt(timeAgo);
                    this.mRemote.transact(92, _data, _reply, 0);
                    _reply.readException();
                    List<OplusScanStatistics> _result = _reply.createTypedArrayList(OplusScanStatistics.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public int handlePhoneCloneStatus(int cloneStatus) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeInt(cloneStatus);
                    this.mRemote.transact(93, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean enableNetwork(int netId, boolean attemptConnect) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeInt(netId);
                    _data.writeBoolean(attemptConnect);
                    this.mRemote.transact(94, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void connect(int configState, ExtendsWifiConfig config, String pkgeName, int networkId, IBinder binder, IBinder callback, int callbackIdentifier) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeInt(configState);
                    _data.writeTypedObject(config, 0);
                    _data.writeString(pkgeName);
                    _data.writeInt(networkId);
                    _data.writeStrongBinder(binder);
                    _data.writeStrongBinder(callback);
                    _data.writeInt(callbackIdentifier);
                    this.mRemote.transact(95, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public List<ScanResult> getCandiateNetwork(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(96, _data, _reply, 0);
                    _reply.readException();
                    List<ScanResult> _result = _reply.createTypedArrayList(ScanResult.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public int getCurNetworkState(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(97, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public Network getCurrentNetwork() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(98, _data, _reply, 0);
                    _reply.readException();
                    Network _result = (Network) _reply.readTypedObject(Network.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean isSubwifiManuconnect() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(99, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void setLogOn(long size, String param) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeLong(size);
                    _data.writeString(param);
                    this.mRemote.transact(100, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void setLogOff() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(101, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void setLogDump() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(102, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public int tryToRestoreWifiSetting() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(103, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean isSupportSnifferCaptureWithUdp() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(104, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean isInSnifferMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(105, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public int keepSnifferMode(int timeout) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeInt(timeout);
                    this.mRemote.transact(106, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public int setToWifiSnifferMode(boolean enable, boolean restoreWifi) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    _data.writeBoolean(restoreWifi);
                    this.mRemote.transact(107, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public int setSnifferParamWithUdp(int freq, int bandWidth, boolean hT40Above, boolean discardDataBody, boolean discardMgmtBody, int filter) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeInt(freq);
                    _data.writeInt(bandWidth);
                    _data.writeBoolean(hT40Above);
                    _data.writeBoolean(discardDataBody);
                    _data.writeBoolean(discardMgmtBody);
                    _data.writeInt(filter);
                    this.mRemote.transact(108, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public int startSnifferCaptureWithUdp(int port) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeInt(port);
                    this.mRemote.transact(109, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public int stopSnifferCaptureWithUdp() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(110, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean setWifiEnabledOnlyForTest(boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(111, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean setWifiAssistantPolicies(int mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeInt(mode);
                    this.mRemote.transact(112, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean startRxSensTest(ExtendsWifiConfig config, String ip) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeTypedObject(config, 0);
                    _data.writeString(ip);
                    this.mRemote.transact(113, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void stopRxSensTest() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(114, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public String getNetStateInfo(int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeInt(type);
                    this.mRemote.transact(115, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean attRequestAuthenticationBeforeTurnOnHotspot(int type, boolean state, int carrierId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeInt(type);
                    _data.writeBoolean(state);
                    _data.writeInt(carrierId);
                    this.mRemote.transact(116, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public int getDualStaEnableState(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(117, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public int getULLState(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(118, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public int getORouterBoostSate(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(119, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void enableQoEMonitor(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(120, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void disableQoEMonitor(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(121, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public Map getL2Param(String pkgName, int netId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeInt(netId);
                    this.mRemote.transact(122, _data, _reply, 0);
                    _reply.readException();
                    ClassLoader cl = getClass().getClassLoader();
                    Map _result = _reply.readHashMap(cl);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void sendABRchange(String pkgName, int netId, int abrGear) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeInt(netId);
                    _data.writeInt(abrGear);
                    this.mRemote.transact(123, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void sendStartScoreChange(String pkgName, int netId, int score) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeInt(netId);
                    _data.writeInt(score);
                    this.mRemote.transact(124, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void setWifiEventCallback(IOplusWifiEventCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(125, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void removeWifiEventCallback(IOplusWifiEventCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(126, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void clearWifiEventCallback() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(127, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void setScanThrottleInfoList(List<ScanThrottleInfo> exceptionList, boolean foreground) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeTypedList(exceptionList, 0);
                    _data.writeBoolean(foreground);
                    this.mRemote.transact(128, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void clearScanThrottleInfoList() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(129, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean setNfcTriggered(boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(130, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void saveExternalPeerAddress(String address) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(address);
                    this.mRemote.transact(131, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void setOshareEnabled(boolean enable, int freq, boolean isGo, boolean isStaticIp) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    _data.writeInt(freq);
                    _data.writeBoolean(isGo);
                    _data.writeBoolean(isStaticIp);
                    this.mRemote.transact(132, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean setPcAutonomousGo(boolean enable, int freq, String reverse) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    _data.writeInt(freq);
                    _data.writeString(reverse);
                    this.mRemote.transact(133, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void setCastStatus(int type, int state, int role, String reverse) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeInt(type);
                    _data.writeInt(state);
                    _data.writeInt(role);
                    _data.writeString(reverse);
                    this.mRemote.transact(134, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void setCastContent(int type, int state, int role, String reverse) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeInt(type);
                    _data.writeInt(state);
                    _data.writeInt(role);
                    _data.writeString(reverse);
                    this.mRemote.transact(135, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void doRecoveryFromSettingsForSsv() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(136, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void notifyMediaEventToWifi(String msg, String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(msg);
                    _data.writeString(pkgName);
                    this.mRemote.transact(137, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public Bundle getConfiguredNetworkFromPairedDevice(String ssid, int keymgmt) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(ssid);
                    _data.writeInt(keymgmt);
                    this.mRemote.transact(138, _data, _reply, 0);
                    _reply.readException();
                    Bundle _result = (Bundle) _reply.readTypedObject(Bundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public List<Bundle> getConfiguredNetworksFromPairedDevice() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(139, _data, _reply, 0);
                    _reply.readException();
                    List<Bundle> _result = _reply.createTypedArrayList(Bundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean isWcnLoadSuccess() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(140, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public Map getWcnBootStatus() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(141, _data, _reply, 0);
                    _reply.readException();
                    ClassLoader cl = getClass().getClassLoader();
                    Map _result = _reply.readHashMap(cl);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public int requestDualSta(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(142, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public int releaseDualSta(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(143, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void registerNetworkSelectionOpt(String pkgName, INeworkSelectionOptCb nwSelectionOptCb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeStrongInterface(nwSelectionOptCb);
                    this.mRemote.transact(144, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void unregisterNetworkSelectionOpt(String pkgName, INeworkSelectionOptCb nwSelectionOptCb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeStrongInterface(nwSelectionOptCb);
                    this.mRemote.transact(145, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void reportBssScore(String pkgName, Map<String, String> map) throws RemoteException {
                final Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    if (map == null) {
                        _data.writeInt(-1);
                    } else {
                        _data.writeInt(map.size());
                        map.forEach(new BiConsumer() { // from class: android.net.wifi.IOplusWifiManager$Stub$Proxy$$ExternalSyntheticLambda0
                            @Override // java.util.function.BiConsumer
                            public final void accept(Object obj, Object obj2) {
                                IOplusWifiManager.Stub.Proxy.lambda$reportBssScore$2(_data, (String) obj, (String) obj2);
                            }
                        });
                    }
                    this.mRemote.transact(146, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            public static /* synthetic */ void lambda$reportBssScore$2(Parcel _data, String k, String v) {
                _data.writeString(k);
                _data.writeString(v);
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void triggerNetworkSelection(String pkgName, int reason) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeInt(reason);
                    this.mRemote.transact(147, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean isOpenApiSupported() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(148, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void registerWifiOlkEventCallback(String pkgName, IOplusWifiOlkEventCallback wifiOlkCallback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeStrongInterface(wifiOlkCallback);
                    this.mRemote.transact(149, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void unregisterWifiOlkEventCallback(String pkgName, IOplusWifiOlkEventCallback wifiOlkCallback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeStrongInterface(wifiOlkCallback);
                    this.mRemote.transact(150, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void manualReconnect() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(151, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void settingsDispatchOplusWifi(int eventType, Bundle bundle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeInt(eventType);
                    _data.writeTypedObject(bundle, 0);
                    this.mRemote.transact(152, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean getWJDLinkStats(int iface, String[] skInfoParaIn, final Map<String, String> skInfoOut, boolean[] jitterParaIn, final Map<String, String> jitterInfoOut, final Map<String, String> jitterDetailOut) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                final Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeInt(iface);
                    _data.writeStringArray(skInfoParaIn);
                    _data.writeBooleanArray(jitterParaIn);
                    this.mRemote.transact(153, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    if (skInfoOut != null) {
                        skInfoOut.clear();
                    }
                    IntStream.range(0, _reply.readInt()).forEach(new IntConsumer() { // from class: android.net.wifi.IOplusWifiManager$Stub$Proxy$$ExternalSyntheticLambda1
                        @Override // java.util.function.IntConsumer
                        public final void accept(int i) {
                            IOplusWifiManager.Stub.Proxy.lambda$getWJDLinkStats$3(_reply, skInfoOut, i);
                        }
                    });
                    if (jitterInfoOut != null) {
                        jitterInfoOut.clear();
                    }
                    IntStream.range(0, _reply.readInt()).forEach(new IntConsumer() { // from class: android.net.wifi.IOplusWifiManager$Stub$Proxy$$ExternalSyntheticLambda2
                        @Override // java.util.function.IntConsumer
                        public final void accept(int i) {
                            IOplusWifiManager.Stub.Proxy.lambda$getWJDLinkStats$4(_reply, jitterInfoOut, i);
                        }
                    });
                    if (jitterDetailOut != null) {
                        jitterDetailOut.clear();
                    }
                    IntStream.range(0, _reply.readInt()).forEach(new IntConsumer() { // from class: android.net.wifi.IOplusWifiManager$Stub$Proxy$$ExternalSyntheticLambda3
                        @Override // java.util.function.IntConsumer
                        public final void accept(int i) {
                            IOplusWifiManager.Stub.Proxy.lambda$getWJDLinkStats$5(_reply, jitterDetailOut, i);
                        }
                    });
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            public static /* synthetic */ void lambda$getWJDLinkStats$3(Parcel _reply, Map skInfoOut, int i) {
                String k = _reply.readString();
                String v = _reply.readString();
                skInfoOut.put(k, v);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            public static /* synthetic */ void lambda$getWJDLinkStats$4(Parcel _reply, Map jitterInfoOut, int i) {
                String k = _reply.readString();
                String v = _reply.readString();
                jitterInfoOut.put(k, v);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            public static /* synthetic */ void lambda$getWJDLinkStats$5(Parcel _reply, Map jitterDetailOut, int i) {
                String k = _reply.readString();
                String v = _reply.readString();
                jitterDetailOut.put(k, v);
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void factoryReset() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(154, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public int getNetworkAutoChangeDefaultValue() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(155, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public int getNetworkWlanAssistDefaultValue() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(156, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean isP2PBeingUsedByForeground() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(157, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean enableP2p6g320M(int freq) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeInt(freq);
                    this.mRemote.transact(158, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean disableP2p6g320M() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(159, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean isSupportP2p6G320M() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(160, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean setWifiLowLatencyEnabled(boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(161, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public String retrieveWifiNetworkHistoryData() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_retrieveWifiNetworkHistoryData, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean restoreWifiNetworkHistoryData(String data) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeString(data);
                    this.mRemote.transact(163, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean registerWifiBwCallback(IOplusWifiBwCallback callback, int[] bwBound, int ifaceType, int protocolType, int[] levelDuration) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    _data.writeIntArray(bwBound);
                    _data.writeInt(ifaceType);
                    _data.writeInt(protocolType);
                    _data.writeIntArray(levelDuration);
                    this.mRemote.transact(164, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean unregisterWifiBwCallback(IOplusWifiBwCallback callback, int ifaceType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    _data.writeInt(ifaceType);
                    this.mRemote.transact(165, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public int getWifiBw(int ifaceType, int protocolType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeInt(ifaceType);
                    _data.writeInt(protocolType);
                    this.mRemote.transact(166, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean isSupportedBwCallback(int ifaceType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeInt(ifaceType);
                    this.mRemote.transact(167, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean checkPreCacSupported() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(168, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean triggerPreCac() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(169, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public int getPreCacStatus() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(170, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void stopPreCac() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(171, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void registerPreCacResultCallback(IPreCacResultCb callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(172, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void unregisterPreCacResultCallback(IPreCacResultCb callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(173, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean checkSupportP2p5G160M(IPreCacResultCb callback, int identifierin, boolean needCac) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    _data.writeInt(identifierin);
                    _data.writeBoolean(needCac);
                    this.mRemote.transact(174, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean isP2pActiveWithP2p5G160M() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(175, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean enableP2p5G160M() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(176, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean disableP2p5G160M() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    this.mRemote.transact(177, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public String getCarDistanceDetectionDevices(int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeInt(type);
                    this.mRemote.transact(178, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void registerCarDistanceDetectionListener(int type, IBinder callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeInt(type);
                    _data.writeStrongBinder(callback);
                    this.mRemote.transact(179, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void unregisterCarDistanceDetectionListener(IBinder callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeStrongBinder(callback);
                    this.mRemote.transact(180, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void sendCarKeyConnectState(int type, String address, int clientId, String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeInt(type);
                    _data.writeString(address);
                    _data.writeInt(clientId);
                    _data.writeString(packageName);
                    this.mRemote.transact(181, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public boolean setSoftApHighTempLimitLevel(int level, int scene) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeInt(level);
                    _data.writeInt(scene);
                    this.mRemote.transact(182, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public int shouldRemoveOplusUrl(int uid, String iface) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeString(iface);
                    this.mRemote.transact(183, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.wifi.IOplusWifiManager
            public void setSpecialScanMode(int eventType, Bundle bundle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusWifiManager.DESCRIPTOR);
                    _data.writeInt(eventType);
                    _data.writeTypedObject(bundle, 0);
                    this.mRemote.transact(184, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 183;
        }
    }
}
