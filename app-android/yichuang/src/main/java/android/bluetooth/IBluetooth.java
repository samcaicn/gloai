package android.bluetooth;

import android.app.PendingIntent;
import android.bluetooth.IBluetoothActivityEnergyInfoListener;
import android.bluetooth.IBluetoothCallback;
import android.bluetooth.IBluetoothConnectionCallback;
import android.bluetooth.IBluetoothMetadataListener;
import android.bluetooth.IBluetoothOobDataCallback;
import android.bluetooth.IBluetoothPreferredAudioProfilesCallback;
import android.bluetooth.IBluetoothQualityReportReadyCallback;
import android.bluetooth.IBluetoothSocketManager;
import android.content.AttributionSource;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelUuid;
import android.os.RemoteException;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IBluetooth extends IInterface {
    boolean allowLowLatencyAudio(boolean z, BluetoothDevice bluetoothDevice) throws RemoteException;

    boolean canBondWithoutDialog(BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    boolean cancelBondProcess(BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    boolean cancelDiscovery(AttributionSource attributionSource) throws RemoteException;

    int connectAllEnabledProfiles(BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    boolean createBond(BluetoothDevice bluetoothDevice, int i, OobData oobData, OobData oobData2, AttributionSource attributionSource) throws RemoteException;

    void disable(AttributionSource attributionSource) throws RemoteException;

    int disconnectAllEnabledProfiles(BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    void enable(boolean z, AttributionSource attributionSource) throws RemoteException;

    boolean factoryReset(AttributionSource attributionSource) throws RemoteException;

    boolean fetchRemoteUuids(BluetoothDevice bluetoothDevice, int i, AttributionSource attributionSource) throws RemoteException;

    BluetoothDevice findBrDevice(String str, AttributionSource attributionSource) throws RemoteException;

    List<BluetoothDevice> findLeAudioDevices(String str, AttributionSource attributionSource) throws RemoteException;

    void generateLocalOobData(int i, IBluetoothOobDataCallback iBluetoothOobDataCallback, AttributionSource attributionSource) throws RemoteException;

    int getActiveAudioDevicePolicy(BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    List<BluetoothDevice> getActiveDevices(int i, AttributionSource attributionSource) throws RemoteException;

    int getAdapterConnectionState() throws RemoteException;

    String getAddress(AttributionSource attributionSource) throws RemoteException;

    int getBatteryLevel(BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    IBinder getBluetoothGatt() throws RemoteException;

    IBinder getBluetoothScan() throws RemoteException;

    int getBondState(BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    List<BluetoothDevice> getBondedDevices(AttributionSource attributionSource) throws RemoteException;

    int getConnectionHandle(BluetoothDevice bluetoothDevice, int i, AttributionSource attributionSource) throws RemoteException;

    int getConnectionState(BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    long getDiscoverableTimeout(AttributionSource attributionSource) throws RemoteException;

    long getDiscoveryEndMillis(AttributionSource attributionSource) throws RemoteException;

    String getIdentityAddress(String str) throws RemoteException;

    int getLeAudioStatus(BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    int getLeMaximumAdvertisingDataLength() throws RemoteException;

    int getMaxConnectedAudioDevices(AttributionSource attributionSource) throws RemoteException;

    int getMessageAccessPermission(BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    byte[] getMetadata(BluetoothDevice bluetoothDevice, int i, AttributionSource attributionSource) throws RemoteException;

    List<BluetoothDevice> getMostRecentlyConnectedDevices(AttributionSource attributionSource) throws RemoteException;

    String getName(AttributionSource attributionSource) throws RemoteException;

    int getNameLengthForAdvertise(AttributionSource attributionSource) throws RemoteException;

    int getOffloadedTransportDiscoveryDataScanSupported(AttributionSource attributionSource) throws RemoteException;

    String getPackageNameOfBondingApplication(BluetoothDevice bluetoothDevice) throws RemoteException;

    int getPhonebookAccessPermission(BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    Bundle getPreferredAudioProfiles(BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    IBinder getProfile(int i) throws RemoteException;

    int getProfileConnectionState(int i, AttributionSource attributionSource) throws RemoteException;

    String getRemoteAlias(BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    int getRemoteClass(BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    String getRemoteName(BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    int getRemoteType(BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    List<ParcelUuid> getRemoteUuids(BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    BluetoothSinkAudioPolicy getRequestedAudioPolicyAsSink(BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    int getScanMode(AttributionSource attributionSource) throws RemoteException;

    boolean getSilenceMode(BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    int getSimAccessPermission(BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    IBluetoothSocketManager getSocketManager() throws RemoteException;

    int getState() throws RemoteException;

    long getSupportedProfiles(AttributionSource attributionSource) throws RemoteException;

    List<ParcelUuid> getUuids(AttributionSource attributionSource) throws RemoteException;

    boolean isActivityAndEnergyReportingSupported() throws RemoteException;

    boolean isBondingInitiatedLocally(BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    boolean isConnectableDevice(String str, AttributionSource attributionSource) throws RemoteException;

    boolean isDiscovering(AttributionSource attributionSource) throws RemoteException;

    int isDistanceMeasurementSupported(AttributionSource attributionSource) throws RemoteException;

    boolean isLe2MPhySupported() throws RemoteException;

    int isLeAudioBroadcastAssistantSupported() throws RemoteException;

    int isLeAudioBroadcastSourceSupported() throws RemoteException;

    boolean isLeAudioDevice(String str, AttributionSource attributionSource) throws RemoteException;

    int isLeAudioSupported() throws RemoteException;

    boolean isLeCodedPhySupported() throws RemoteException;

    boolean isLeExtendedAdvertisingSupported() throws RemoteException;

    boolean isLePeriodicAdvertisingSupported() throws RemoteException;

    boolean isLogRedactionEnabled() throws RemoteException;

    boolean isMediaProfileConnected(AttributionSource attributionSource) throws RemoteException;

    boolean isMultiAdvertisementSupported() throws RemoteException;

    boolean isOffloadedFilteringSupported() throws RemoteException;

    boolean isOffloadedScanBatchingSupported() throws RemoteException;

    int isRequestAudioPolicyAsSinkSupported(BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    void killBluetoothProcess() throws RemoteException;

    void logL2capcocClientConnection(BluetoothDevice bluetoothDevice, int i, boolean z, int i2, long j, long j2, long j3) throws RemoteException;

    void logL2capcocServerConnection(BluetoothDevice bluetoothDevice, int i, boolean z, int i2, long j, long j2, long j3, long j4) throws RemoteException;

    void logRfcommConnectionAttempt(BluetoothDevice bluetoothDevice, boolean z, int i, long j, boolean z2) throws RemoteException;

    int notifyActiveDeviceChangeApplied(BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    void registerBluetoothConnectionCallback(IBluetoothConnectionCallback iBluetoothConnectionCallback, AttributionSource attributionSource) throws RemoteException;

    int registerBluetoothQualityReportReadyCallback(IBluetoothQualityReportReadyCallback iBluetoothQualityReportReadyCallback, AttributionSource attributionSource) throws RemoteException;

    void registerCallback(IBluetoothCallback iBluetoothCallback, AttributionSource attributionSource) throws RemoteException;

    boolean registerMetadataListener(IBluetoothMetadataListener iBluetoothMetadataListener, BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    int registerPreferredAudioProfilesChangedCallback(IBluetoothPreferredAudioProfilesCallback iBluetoothPreferredAudioProfilesCallback, AttributionSource attributionSource) throws RemoteException;

    boolean removeActiveDevice(int i, AttributionSource attributionSource) throws RemoteException;

    boolean removeBond(BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    BluetoothActivityEnergyInfo reportActivityInfo(AttributionSource attributionSource) throws RemoteException;

    void requestActivityInfo(IBluetoothActivityEnergyInfoListener iBluetoothActivityEnergyInfoListener, AttributionSource attributionSource) throws RemoteException;

    int requestAudioPolicyAsSink(BluetoothDevice bluetoothDevice, BluetoothSinkAudioPolicy bluetoothSinkAudioPolicy, AttributionSource attributionSource) throws RemoteException;

    IncomingRfcommSocketInfo retrievePendingSocketForServiceRecord(ParcelUuid parcelUuid, AttributionSource attributionSource) throws RemoteException;

    boolean sdpSearch(BluetoothDevice bluetoothDevice, ParcelUuid parcelUuid, AttributionSource attributionSource) throws RemoteException;

    int setActiveAudioDevicePolicy(BluetoothDevice bluetoothDevice, int i, AttributionSource attributionSource) throws RemoteException;

    boolean setActiveDevice(BluetoothDevice bluetoothDevice, int i, AttributionSource attributionSource) throws RemoteException;

    int setDiscoverableTimeout(long j, AttributionSource attributionSource) throws RemoteException;

    void setForegroundUserId(int i, AttributionSource attributionSource) throws RemoteException;

    boolean setLeAudioStatus(BluetoothDevice bluetoothDevice, int i, AttributionSource attributionSource) throws RemoteException;

    boolean setMessageAccessPermission(BluetoothDevice bluetoothDevice, int i, AttributionSource attributionSource) throws RemoteException;

    boolean setMetadata(BluetoothDevice bluetoothDevice, int i, byte[] bArr, AttributionSource attributionSource) throws RemoteException;

    boolean setName(String str, AttributionSource attributionSource) throws RemoteException;

    boolean setPairingConfirmation(BluetoothDevice bluetoothDevice, boolean z, AttributionSource attributionSource) throws RemoteException;

    boolean setPasskey(BluetoothDevice bluetoothDevice, boolean z, int i, byte[] bArr, AttributionSource attributionSource) throws RemoteException;

    boolean setPhonebookAccessPermission(BluetoothDevice bluetoothDevice, int i, AttributionSource attributionSource) throws RemoteException;

    boolean setPin(BluetoothDevice bluetoothDevice, boolean z, int i, byte[] bArr, AttributionSource attributionSource) throws RemoteException;

    int setPreferredAudioProfiles(BluetoothDevice bluetoothDevice, Bundle bundle, AttributionSource attributionSource) throws RemoteException;

    int setRemoteAlias(BluetoothDevice bluetoothDevice, String str, AttributionSource attributionSource) throws RemoteException;

    int setScanMode(int i, AttributionSource attributionSource) throws RemoteException;

    boolean setSilenceMode(BluetoothDevice bluetoothDevice, boolean z, AttributionSource attributionSource) throws RemoteException;

    boolean setSimAccessPermission(BluetoothDevice bluetoothDevice, int i, AttributionSource attributionSource) throws RemoteException;

    void startBrEdr(AttributionSource attributionSource) throws RemoteException;

    boolean startDiscovery(AttributionSource attributionSource) throws RemoteException;

    int startRfcommListener(String str, ParcelUuid parcelUuid, PendingIntent pendingIntent, AttributionSource attributionSource) throws RemoteException;

    void stopBle(AttributionSource attributionSource) throws RemoteException;

    int stopRfcommListener(ParcelUuid parcelUuid, AttributionSource attributionSource) throws RemoteException;

    void unregAllGattClient(AttributionSource attributionSource) throws RemoteException;

    void unregisterBluetoothConnectionCallback(IBluetoothConnectionCallback iBluetoothConnectionCallback, AttributionSource attributionSource) throws RemoteException;

    int unregisterBluetoothQualityReportReadyCallback(IBluetoothQualityReportReadyCallback iBluetoothQualityReportReadyCallback, AttributionSource attributionSource) throws RemoteException;

    void unregisterCallback(IBluetoothCallback iBluetoothCallback, AttributionSource attributionSource) throws RemoteException;

    boolean unregisterMetadataListener(BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    int unregisterPreferredAudioProfilesChangedCallback(IBluetoothPreferredAudioProfilesCallback iBluetoothPreferredAudioProfilesCallback, AttributionSource attributionSource) throws RemoteException;

    void updateQuietModeStatus(boolean z, AttributionSource attributionSource) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static class Default implements IBluetooth {
        @Override // android.bluetooth.IBluetooth
        public int getState() throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetooth
        public void enable(boolean quietMode, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetooth
        public void disable(AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetooth
        public String getAddress(AttributionSource attributionSource) throws RemoteException {
            return null;
        }

        @Override // android.bluetooth.IBluetooth
        public boolean isLogRedactionEnabled() throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetooth
        public List<ParcelUuid> getUuids(AttributionSource attributionSource) throws RemoteException {
            return null;
        }

        @Override // android.bluetooth.IBluetooth
        public boolean setName(String name, AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetooth
        public String getIdentityAddress(String address) throws RemoteException {
            return null;
        }

        @Override // android.bluetooth.IBluetooth
        public String getName(AttributionSource attributionSource) throws RemoteException {
            return null;
        }

        @Override // android.bluetooth.IBluetooth
        public int getNameLengthForAdvertise(AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetooth
        public int getScanMode(AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetooth
        public int setScanMode(int mode, AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetooth
        public long getDiscoverableTimeout(AttributionSource attributionSource) throws RemoteException {
            return 0L;
        }

        @Override // android.bluetooth.IBluetooth
        public int setDiscoverableTimeout(long timeout, AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetooth
        public boolean startDiscovery(AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetooth
        public boolean cancelDiscovery(AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetooth
        public boolean isDiscovering(AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetooth
        public long getDiscoveryEndMillis(AttributionSource attributionSource) throws RemoteException {
            return 0L;
        }

        @Override // android.bluetooth.IBluetooth
        public int getAdapterConnectionState() throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetooth
        public int getProfileConnectionState(int profile, AttributionSource source) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetooth
        public List<BluetoothDevice> getBondedDevices(AttributionSource attributionSource) throws RemoteException {
            return null;
        }

        @Override // android.bluetooth.IBluetooth
        public boolean createBond(BluetoothDevice device, int transport, OobData p192Data, OobData p256Data, AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetooth
        public boolean cancelBondProcess(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetooth
        public boolean removeBond(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetooth
        public int getBondState(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetooth
        public boolean isBondingInitiatedLocally(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetooth
        public long getSupportedProfiles(AttributionSource attributionSource) throws RemoteException {
            return 0L;
        }

        @Override // android.bluetooth.IBluetooth
        public int getConnectionState(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetooth
        public int getConnectionHandle(BluetoothDevice device, int transport, AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetooth
        public String getRemoteName(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
            return null;
        }

        @Override // android.bluetooth.IBluetooth
        public int getRemoteType(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetooth
        public String getRemoteAlias(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
            return null;
        }

        @Override // android.bluetooth.IBluetooth
        public int setRemoteAlias(BluetoothDevice device, String name, AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetooth
        public int getRemoteClass(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetooth
        public List<ParcelUuid> getRemoteUuids(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
            return null;
        }

        @Override // android.bluetooth.IBluetooth
        public boolean fetchRemoteUuids(BluetoothDevice device, int transport, AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetooth
        public boolean sdpSearch(BluetoothDevice device, ParcelUuid uuid, AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetooth
        public int getBatteryLevel(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetooth
        public int getMaxConnectedAudioDevices(AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetooth
        public boolean setPin(BluetoothDevice device, boolean accept, int len, byte[] pinCode, AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetooth
        public boolean setPasskey(BluetoothDevice device, boolean accept, int len, byte[] passkey, AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetooth
        public boolean setPairingConfirmation(BluetoothDevice device, boolean accept, AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetooth
        public int getPhonebookAccessPermission(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetooth
        public boolean setSilenceMode(BluetoothDevice device, boolean silence, AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetooth
        public boolean getSilenceMode(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetooth
        public boolean setPhonebookAccessPermission(BluetoothDevice device, int value, AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetooth
        public int getMessageAccessPermission(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetooth
        public boolean setMessageAccessPermission(BluetoothDevice device, int value, AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetooth
        public int getSimAccessPermission(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetooth
        public boolean setSimAccessPermission(BluetoothDevice device, int value, AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetooth
        public void registerCallback(IBluetoothCallback callback, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetooth
        public void unregisterCallback(IBluetoothCallback callback, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetooth
        public void logL2capcocServerConnection(BluetoothDevice device, int port, boolean isSecured, int result, long socketCreationTimeMillis, long socketCreationLatencyMillis, long socketConnectionTimeMillis, long timeoutMillis) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetooth
        public IBluetoothSocketManager getSocketManager() throws RemoteException {
            return null;
        }

        @Override // android.bluetooth.IBluetooth
        public void logL2capcocClientConnection(BluetoothDevice device, int port, boolean isSecured, int result, long socketCreationTimeNanos, long socketCreationLatencyNanos, long socketConnectionTimeNanos) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetooth
        public void logRfcommConnectionAttempt(BluetoothDevice device, boolean isSecured, int resultCode, long socketCreationTimeNanos, boolean isSerialPort) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetooth
        public boolean factoryReset(AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetooth
        public boolean isMultiAdvertisementSupported() throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetooth
        public boolean isOffloadedFilteringSupported() throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetooth
        public boolean isOffloadedScanBatchingSupported() throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetooth
        public boolean isActivityAndEnergyReportingSupported() throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetooth
        public boolean isLe2MPhySupported() throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetooth
        public boolean isLeCodedPhySupported() throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetooth
        public boolean isLeExtendedAdvertisingSupported() throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetooth
        public boolean isLePeriodicAdvertisingSupported() throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetooth
        public int isLeAudioSupported() throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetooth
        public int isLeAudioBroadcastSourceSupported() throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetooth
        public int isLeAudioBroadcastAssistantSupported() throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetooth
        public int isDistanceMeasurementSupported(AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetooth
        public int getLeMaximumAdvertisingDataLength() throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetooth
        public BluetoothActivityEnergyInfo reportActivityInfo(AttributionSource attributionSource) throws RemoteException {
            return null;
        }

        @Override // android.bluetooth.IBluetooth
        public boolean registerMetadataListener(IBluetoothMetadataListener listener, BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetooth
        public boolean unregisterMetadataListener(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetooth
        public boolean setMetadata(BluetoothDevice device, int key, byte[] value, AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetooth
        public byte[] getMetadata(BluetoothDevice device, int key, AttributionSource attributionSource) throws RemoteException {
            return null;
        }

        @Override // android.bluetooth.IBluetooth
        public void requestActivityInfo(IBluetoothActivityEnergyInfoListener listener, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetooth
        public void startBrEdr(AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetooth
        public void stopBle(AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetooth
        public int connectAllEnabledProfiles(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetooth
        public int disconnectAllEnabledProfiles(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetooth
        public boolean setActiveDevice(BluetoothDevice device, int profiles, AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetooth
        public List<BluetoothDevice> getActiveDevices(int profile, AttributionSource attributionSource) throws RemoteException {
            return null;
        }

        @Override // android.bluetooth.IBluetooth
        public List<BluetoothDevice> getMostRecentlyConnectedDevices(AttributionSource attributionSource) throws RemoteException {
            return null;
        }

        @Override // android.bluetooth.IBluetooth
        public boolean removeActiveDevice(int profiles, AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetooth
        public void registerBluetoothConnectionCallback(IBluetoothConnectionCallback callback, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetooth
        public void unregisterBluetoothConnectionCallback(IBluetoothConnectionCallback callback, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetooth
        public boolean canBondWithoutDialog(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetooth
        public String getPackageNameOfBondingApplication(BluetoothDevice device) throws RemoteException {
            return null;
        }

        @Override // android.bluetooth.IBluetooth
        public void generateLocalOobData(int transport, IBluetoothOobDataCallback callback, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetooth
        public boolean allowLowLatencyAudio(boolean allowed, BluetoothDevice device) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetooth
        public void updateQuietModeStatus(boolean quietMode, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetooth
        public int isRequestAudioPolicyAsSinkSupported(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetooth
        public int requestAudioPolicyAsSink(BluetoothDevice device, BluetoothSinkAudioPolicy policies, AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetooth
        public BluetoothSinkAudioPolicy getRequestedAudioPolicyAsSink(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
            return null;
        }

        @Override // android.bluetooth.IBluetooth
        public int startRfcommListener(String name, ParcelUuid uuid, PendingIntent intent, AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetooth
        public int stopRfcommListener(ParcelUuid uuid, AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetooth
        public IncomingRfcommSocketInfo retrievePendingSocketForServiceRecord(ParcelUuid uuid, AttributionSource attributionSource) throws RemoteException {
            return null;
        }

        @Override // android.bluetooth.IBluetooth
        public boolean setLeAudioStatus(BluetoothDevice device, int value, AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetooth
        public int getLeAudioStatus(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetooth
        public boolean isLeAudioDevice(String address, AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetooth
        public boolean isConnectableDevice(String address, AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetooth
        public BluetoothDevice findBrDevice(String address, AttributionSource attributionSource) throws RemoteException {
            return null;
        }

        @Override // android.bluetooth.IBluetooth
        public List<BluetoothDevice> findLeAudioDevices(String address, AttributionSource attributionSource) throws RemoteException {
            return null;
        }

        @Override // android.bluetooth.IBluetooth
        public void setForegroundUserId(int userId, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetooth
        public int setPreferredAudioProfiles(BluetoothDevice device, Bundle modeToProfileBundle, AttributionSource source) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetooth
        public Bundle getPreferredAudioProfiles(BluetoothDevice device, AttributionSource source) throws RemoteException {
            return null;
        }

        @Override // android.bluetooth.IBluetooth
        public int registerPreferredAudioProfilesChangedCallback(IBluetoothPreferredAudioProfilesCallback callback, AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetooth
        public int unregisterPreferredAudioProfilesChangedCallback(IBluetoothPreferredAudioProfilesCallback callback, AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetooth
        public int notifyActiveDeviceChangeApplied(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetooth
        public int registerBluetoothQualityReportReadyCallback(IBluetoothQualityReportReadyCallback callback, AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetooth
        public int unregisterBluetoothQualityReportReadyCallback(IBluetoothQualityReportReadyCallback callback, AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetooth
        public int getOffloadedTransportDiscoveryDataScanSupported(AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetooth
        public boolean isMediaProfileConnected(AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetooth
        public IBinder getBluetoothGatt() throws RemoteException {
            return null;
        }

        @Override // android.bluetooth.IBluetooth
        public IBinder getBluetoothScan() throws RemoteException {
            return null;
        }

        @Override // android.bluetooth.IBluetooth
        public void unregAllGattClient(AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetooth
        public IBinder getProfile(int profile) throws RemoteException {
            return null;
        }

        @Override // android.bluetooth.IBluetooth
        public int setActiveAudioDevicePolicy(BluetoothDevice device, int activeAudioDevicePolicy, AttributionSource source) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetooth
        public int getActiveAudioDevicePolicy(BluetoothDevice device, AttributionSource source) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetooth
        public void killBluetoothProcess() throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static abstract class Stub extends Binder implements IBluetooth {
        public static final String DESCRIPTOR = "android.bluetooth.IBluetooth";
        static final int TRANSACTION_allowLowLatencyAudio = 90;
        static final int TRANSACTION_canBondWithoutDialog = 87;
        static final int TRANSACTION_cancelBondProcess = 23;
        static final int TRANSACTION_cancelDiscovery = 16;
        static final int TRANSACTION_connectAllEnabledProfiles = 79;
        static final int TRANSACTION_createBond = 22;
        static final int TRANSACTION_disable = 3;
        static final int TRANSACTION_disconnectAllEnabledProfiles = 80;
        static final int TRANSACTION_enable = 2;
        static final int TRANSACTION_factoryReset = 57;
        static final int TRANSACTION_fetchRemoteUuids = 36;
        static final int TRANSACTION_findBrDevice = 102;
        static final int TRANSACTION_findLeAudioDevices = 103;
        static final int TRANSACTION_generateLocalOobData = 89;
        static final int TRANSACTION_getActiveAudioDevicePolicy = 119;
        static final int TRANSACTION_getActiveDevices = 82;
        static final int TRANSACTION_getAdapterConnectionState = 19;
        static final int TRANSACTION_getAddress = 4;
        static final int TRANSACTION_getBatteryLevel = 38;
        static final int TRANSACTION_getBluetoothGatt = 114;
        static final int TRANSACTION_getBluetoothScan = 115;
        static final int TRANSACTION_getBondState = 25;
        static final int TRANSACTION_getBondedDevices = 21;
        static final int TRANSACTION_getConnectionHandle = 29;
        static final int TRANSACTION_getConnectionState = 28;
        static final int TRANSACTION_getDiscoverableTimeout = 13;
        static final int TRANSACTION_getDiscoveryEndMillis = 18;
        static final int TRANSACTION_getIdentityAddress = 8;
        static final int TRANSACTION_getLeAudioStatus = 99;
        static final int TRANSACTION_getLeMaximumAdvertisingDataLength = 70;
        static final int TRANSACTION_getMaxConnectedAudioDevices = 39;
        static final int TRANSACTION_getMessageAccessPermission = 47;
        static final int TRANSACTION_getMetadata = 75;
        static final int TRANSACTION_getMostRecentlyConnectedDevices = 83;
        static final int TRANSACTION_getName = 9;
        static final int TRANSACTION_getNameLengthForAdvertise = 10;
        static final int TRANSACTION_getOffloadedTransportDiscoveryDataScanSupported = 112;
        static final int TRANSACTION_getPackageNameOfBondingApplication = 88;
        static final int TRANSACTION_getPhonebookAccessPermission = 43;
        static final int TRANSACTION_getPreferredAudioProfiles = 106;
        static final int TRANSACTION_getProfile = 117;
        static final int TRANSACTION_getProfileConnectionState = 20;
        static final int TRANSACTION_getRemoteAlias = 32;
        static final int TRANSACTION_getRemoteClass = 34;
        static final int TRANSACTION_getRemoteName = 30;
        static final int TRANSACTION_getRemoteType = 31;
        static final int TRANSACTION_getRemoteUuids = 35;
        static final int TRANSACTION_getRequestedAudioPolicyAsSink = 94;
        static final int TRANSACTION_getScanMode = 11;
        static final int TRANSACTION_getSilenceMode = 45;
        static final int TRANSACTION_getSimAccessPermission = 49;
        static final int TRANSACTION_getSocketManager = 54;
        static final int TRANSACTION_getState = 1;
        static final int TRANSACTION_getSupportedProfiles = 27;
        static final int TRANSACTION_getUuids = 6;
        static final int TRANSACTION_isActivityAndEnergyReportingSupported = 61;
        static final int TRANSACTION_isBondingInitiatedLocally = 26;
        static final int TRANSACTION_isConnectableDevice = 101;
        static final int TRANSACTION_isDiscovering = 17;
        static final int TRANSACTION_isDistanceMeasurementSupported = 69;
        static final int TRANSACTION_isLe2MPhySupported = 62;
        static final int TRANSACTION_isLeAudioBroadcastAssistantSupported = 68;
        static final int TRANSACTION_isLeAudioBroadcastSourceSupported = 67;
        static final int TRANSACTION_isLeAudioDevice = 100;
        static final int TRANSACTION_isLeAudioSupported = 66;
        static final int TRANSACTION_isLeCodedPhySupported = 63;
        static final int TRANSACTION_isLeExtendedAdvertisingSupported = 64;
        static final int TRANSACTION_isLePeriodicAdvertisingSupported = 65;
        static final int TRANSACTION_isLogRedactionEnabled = 5;
        static final int TRANSACTION_isMediaProfileConnected = 113;
        static final int TRANSACTION_isMultiAdvertisementSupported = 58;
        static final int TRANSACTION_isOffloadedFilteringSupported = 59;
        static final int TRANSACTION_isOffloadedScanBatchingSupported = 60;
        static final int TRANSACTION_isRequestAudioPolicyAsSinkSupported = 92;
        static final int TRANSACTION_killBluetoothProcess = 120;
        static final int TRANSACTION_logL2capcocClientConnection = 55;
        static final int TRANSACTION_logL2capcocServerConnection = 53;
        static final int TRANSACTION_logRfcommConnectionAttempt = 56;
        static final int TRANSACTION_notifyActiveDeviceChangeApplied = 109;
        static final int TRANSACTION_registerBluetoothConnectionCallback = 85;
        static final int TRANSACTION_registerBluetoothQualityReportReadyCallback = 110;
        static final int TRANSACTION_registerCallback = 51;
        static final int TRANSACTION_registerMetadataListener = 72;
        static final int TRANSACTION_registerPreferredAudioProfilesChangedCallback = 107;
        static final int TRANSACTION_removeActiveDevice = 84;
        static final int TRANSACTION_removeBond = 24;
        static final int TRANSACTION_reportActivityInfo = 71;
        static final int TRANSACTION_requestActivityInfo = 76;
        static final int TRANSACTION_requestAudioPolicyAsSink = 93;
        static final int TRANSACTION_retrievePendingSocketForServiceRecord = 97;
        static final int TRANSACTION_sdpSearch = 37;
        static final int TRANSACTION_setActiveAudioDevicePolicy = 118;
        static final int TRANSACTION_setActiveDevice = 81;
        static final int TRANSACTION_setDiscoverableTimeout = 14;
        static final int TRANSACTION_setForegroundUserId = 104;
        static final int TRANSACTION_setLeAudioStatus = 98;
        static final int TRANSACTION_setMessageAccessPermission = 48;
        static final int TRANSACTION_setMetadata = 74;
        static final int TRANSACTION_setName = 7;
        static final int TRANSACTION_setPairingConfirmation = 42;
        static final int TRANSACTION_setPasskey = 41;
        static final int TRANSACTION_setPhonebookAccessPermission = 46;
        static final int TRANSACTION_setPin = 40;
        static final int TRANSACTION_setPreferredAudioProfiles = 105;
        static final int TRANSACTION_setRemoteAlias = 33;
        static final int TRANSACTION_setScanMode = 12;
        static final int TRANSACTION_setSilenceMode = 44;
        static final int TRANSACTION_setSimAccessPermission = 50;
        static final int TRANSACTION_startBrEdr = 77;
        static final int TRANSACTION_startDiscovery = 15;
        static final int TRANSACTION_startRfcommListener = 95;
        static final int TRANSACTION_stopBle = 78;
        static final int TRANSACTION_stopRfcommListener = 96;
        static final int TRANSACTION_unregAllGattClient = 116;
        static final int TRANSACTION_unregisterBluetoothConnectionCallback = 86;
        static final int TRANSACTION_unregisterBluetoothQualityReportReadyCallback = 111;
        static final int TRANSACTION_unregisterCallback = 52;
        static final int TRANSACTION_unregisterMetadataListener = 73;
        static final int TRANSACTION_unregisterPreferredAudioProfilesChangedCallback = 108;
        static final int TRANSACTION_updateQuietModeStatus = 91;

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IBluetooth asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof IBluetooth)) {
                return (IBluetooth) iin;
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
                    return "getState";
                case 2:
                    return "enable";
                case 3:
                    return "disable";
                case 4:
                    return "getAddress";
                case 5:
                    return "isLogRedactionEnabled";
                case 6:
                    return "getUuids";
                case 7:
                    return "setName";
                case 8:
                    return "getIdentityAddress";
                case 9:
                    return "getName";
                case 10:
                    return "getNameLengthForAdvertise";
                case 11:
                    return "getScanMode";
                case 12:
                    return "setScanMode";
                case 13:
                    return "getDiscoverableTimeout";
                case 14:
                    return "setDiscoverableTimeout";
                case 15:
                    return "startDiscovery";
                case 16:
                    return "cancelDiscovery";
                case 17:
                    return "isDiscovering";
                case 18:
                    return "getDiscoveryEndMillis";
                case 19:
                    return "getAdapterConnectionState";
                case 20:
                    return "getProfileConnectionState";
                case 21:
                    return "getBondedDevices";
                case 22:
                    return "createBond";
                case 23:
                    return "cancelBondProcess";
                case 24:
                    return "removeBond";
                case 25:
                    return "getBondState";
                case 26:
                    return "isBondingInitiatedLocally";
                case 27:
                    return "getSupportedProfiles";
                case 28:
                    return "getConnectionState";
                case 29:
                    return "getConnectionHandle";
                case 30:
                    return "getRemoteName";
                case 31:
                    return "getRemoteType";
                case 32:
                    return "getRemoteAlias";
                case 33:
                    return "setRemoteAlias";
                case 34:
                    return "getRemoteClass";
                case 35:
                    return "getRemoteUuids";
                case 36:
                    return "fetchRemoteUuids";
                case 37:
                    return "sdpSearch";
                case 38:
                    return "getBatteryLevel";
                case 39:
                    return "getMaxConnectedAudioDevices";
                case 40:
                    return "setPin";
                case 41:
                    return "setPasskey";
                case 42:
                    return "setPairingConfirmation";
                case 43:
                    return "getPhonebookAccessPermission";
                case 44:
                    return "setSilenceMode";
                case 45:
                    return "getSilenceMode";
                case 46:
                    return "setPhonebookAccessPermission";
                case 47:
                    return "getMessageAccessPermission";
                case 48:
                    return "setMessageAccessPermission";
                case 49:
                    return "getSimAccessPermission";
                case 50:
                    return "setSimAccessPermission";
                case 51:
                    return "registerCallback";
                case 52:
                    return "unregisterCallback";
                case 53:
                    return "logL2capcocServerConnection";
                case 54:
                    return "getSocketManager";
                case 55:
                    return "logL2capcocClientConnection";
                case 56:
                    return "logRfcommConnectionAttempt";
                case 57:
                    return "factoryReset";
                case 58:
                    return "isMultiAdvertisementSupported";
                case 59:
                    return "isOffloadedFilteringSupported";
                case 60:
                    return "isOffloadedScanBatchingSupported";
                case 61:
                    return "isActivityAndEnergyReportingSupported";
                case 62:
                    return "isLe2MPhySupported";
                case 63:
                    return "isLeCodedPhySupported";
                case 64:
                    return "isLeExtendedAdvertisingSupported";
                case 65:
                    return "isLePeriodicAdvertisingSupported";
                case 66:
                    return "isLeAudioSupported";
                case 67:
                    return "isLeAudioBroadcastSourceSupported";
                case 68:
                    return "isLeAudioBroadcastAssistantSupported";
                case 69:
                    return "isDistanceMeasurementSupported";
                case 70:
                    return "getLeMaximumAdvertisingDataLength";
                case 71:
                    return "reportActivityInfo";
                case 72:
                    return "registerMetadataListener";
                case 73:
                    return "unregisterMetadataListener";
                case 74:
                    return "setMetadata";
                case 75:
                    return "getMetadata";
                case 76:
                    return "requestActivityInfo";
                case 77:
                    return "startBrEdr";
                case 78:
                    return "stopBle";
                case 79:
                    return "connectAllEnabledProfiles";
                case 80:
                    return "disconnectAllEnabledProfiles";
                case 81:
                    return "setActiveDevice";
                case 82:
                    return "getActiveDevices";
                case 83:
                    return "getMostRecentlyConnectedDevices";
                case 84:
                    return "removeActiveDevice";
                case 85:
                    return "registerBluetoothConnectionCallback";
                case 86:
                    return "unregisterBluetoothConnectionCallback";
                case 87:
                    return "canBondWithoutDialog";
                case 88:
                    return "getPackageNameOfBondingApplication";
                case 89:
                    return "generateLocalOobData";
                case 90:
                    return "allowLowLatencyAudio";
                case 91:
                    return "updateQuietModeStatus";
                case 92:
                    return "isRequestAudioPolicyAsSinkSupported";
                case 93:
                    return "requestAudioPolicyAsSink";
                case 94:
                    return "getRequestedAudioPolicyAsSink";
                case 95:
                    return "startRfcommListener";
                case 96:
                    return "stopRfcommListener";
                case 97:
                    return "retrievePendingSocketForServiceRecord";
                case 98:
                    return "setLeAudioStatus";
                case 99:
                    return "getLeAudioStatus";
                case 100:
                    return "isLeAudioDevice";
                case 101:
                    return "isConnectableDevice";
                case 102:
                    return "findBrDevice";
                case 103:
                    return "findLeAudioDevices";
                case 104:
                    return "setForegroundUserId";
                case 105:
                    return "setPreferredAudioProfiles";
                case 106:
                    return "getPreferredAudioProfiles";
                case 107:
                    return "registerPreferredAudioProfilesChangedCallback";
                case 108:
                    return "unregisterPreferredAudioProfilesChangedCallback";
                case 109:
                    return "notifyActiveDeviceChangeApplied";
                case 110:
                    return "registerBluetoothQualityReportReadyCallback";
                case 111:
                    return "unregisterBluetoothQualityReportReadyCallback";
                case 112:
                    return "getOffloadedTransportDiscoveryDataScanSupported";
                case 113:
                    return "isMediaProfileConnected";
                case 114:
                    return "getBluetoothGatt";
                case 115:
                    return "getBluetoothScan";
                case 116:
                    return "unregAllGattClient";
                case 117:
                    return "getProfile";
                case 118:
                    return "setActiveAudioDevicePolicy";
                case 119:
                    return "getActiveAudioDevicePolicy";
                case 120:
                    return "killBluetoothProcess";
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
                    int _result = getState();
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                case 2:
                    boolean _arg0 = data.readBoolean();
                    AttributionSource _arg1 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    enable(_arg0, _arg1);
                    return true;
                case 3:
                    AttributionSource _arg02 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    disable(_arg02);
                    return true;
                case 4:
                    AttributionSource _arg03 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    String _result2 = getAddress(_arg03);
                    reply.writeNoException();
                    reply.writeString(_result2);
                    return true;
                case 5:
                    boolean _result3 = isLogRedactionEnabled();
                    reply.writeNoException();
                    reply.writeBoolean(_result3);
                    return true;
                case 6:
                    AttributionSource _arg04 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    List<ParcelUuid> _result4 = getUuids(_arg04);
                    reply.writeNoException();
                    reply.writeTypedList(_result4, 1);
                    return true;
                case 7:
                    String _arg05 = data.readString();
                    AttributionSource _arg12 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result5 = setName(_arg05, _arg12);
                    reply.writeNoException();
                    reply.writeBoolean(_result5);
                    return true;
                case 8:
                    String _arg06 = data.readString();
                    data.enforceNoDataAvail();
                    String _result6 = getIdentityAddress(_arg06);
                    reply.writeNoException();
                    reply.writeString(_result6);
                    return true;
                case 9:
                    AttributionSource _arg07 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    String _result7 = getName(_arg07);
                    reply.writeNoException();
                    reply.writeString(_result7);
                    return true;
                case 10:
                    AttributionSource _arg08 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result8 = getNameLengthForAdvertise(_arg08);
                    reply.writeNoException();
                    reply.writeInt(_result8);
                    return true;
                case 11:
                    AttributionSource _arg09 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result9 = getScanMode(_arg09);
                    reply.writeNoException();
                    reply.writeInt(_result9);
                    return true;
                case 12:
                    int _arg010 = data.readInt();
                    AttributionSource _arg13 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result10 = setScanMode(_arg010, _arg13);
                    reply.writeNoException();
                    reply.writeInt(_result10);
                    return true;
                case 13:
                    AttributionSource _arg011 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    long _result11 = getDiscoverableTimeout(_arg011);
                    reply.writeNoException();
                    reply.writeLong(_result11);
                    return true;
                case 14:
                    long _arg012 = data.readLong();
                    AttributionSource _arg14 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result12 = setDiscoverableTimeout(_arg012, _arg14);
                    reply.writeNoException();
                    reply.writeInt(_result12);
                    return true;
                case 15:
                    AttributionSource _arg013 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result13 = startDiscovery(_arg013);
                    reply.writeNoException();
                    reply.writeBoolean(_result13);
                    return true;
                case 16:
                    AttributionSource _arg014 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result14 = cancelDiscovery(_arg014);
                    reply.writeNoException();
                    reply.writeBoolean(_result14);
                    return true;
                case 17:
                    AttributionSource _arg015 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result15 = isDiscovering(_arg015);
                    reply.writeNoException();
                    reply.writeBoolean(_result15);
                    return true;
                case 18:
                    AttributionSource _arg016 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    long _result16 = getDiscoveryEndMillis(_arg016);
                    reply.writeNoException();
                    reply.writeLong(_result16);
                    return true;
                case 19:
                    int _result17 = getAdapterConnectionState();
                    reply.writeNoException();
                    reply.writeInt(_result17);
                    return true;
                case 20:
                    int _arg017 = data.readInt();
                    AttributionSource _arg15 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result18 = getProfileConnectionState(_arg017, _arg15);
                    reply.writeNoException();
                    reply.writeInt(_result18);
                    return true;
                case 21:
                    AttributionSource _arg018 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    List<BluetoothDevice> _result19 = getBondedDevices(_arg018);
                    reply.writeNoException();
                    reply.writeTypedList(_result19, 1);
                    return true;
                case 22:
                    BluetoothDevice _arg019 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    int _arg16 = data.readInt();
                    OobData _arg2 = (OobData) data.readTypedObject(OobData.CREATOR);
                    OobData _arg3 = (OobData) data.readTypedObject(OobData.CREATOR);
                    AttributionSource _arg4 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result20 = createBond(_arg019, _arg16, _arg2, _arg3, _arg4);
                    reply.writeNoException();
                    reply.writeBoolean(_result20);
                    return true;
                case 23:
                    BluetoothDevice _arg020 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg17 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result21 = cancelBondProcess(_arg020, _arg17);
                    reply.writeNoException();
                    reply.writeBoolean(_result21);
                    return true;
                case 24:
                    BluetoothDevice _arg021 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg18 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result22 = removeBond(_arg021, _arg18);
                    reply.writeNoException();
                    reply.writeBoolean(_result22);
                    return true;
                case 25:
                    BluetoothDevice _arg022 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg19 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result23 = getBondState(_arg022, _arg19);
                    reply.writeNoException();
                    reply.writeInt(_result23);
                    return true;
                case 26:
                    BluetoothDevice _arg023 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg110 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result24 = isBondingInitiatedLocally(_arg023, _arg110);
                    reply.writeNoException();
                    reply.writeBoolean(_result24);
                    return true;
                case 27:
                    AttributionSource _arg024 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    long _result25 = getSupportedProfiles(_arg024);
                    reply.writeNoException();
                    reply.writeLong(_result25);
                    return true;
                case 28:
                    BluetoothDevice _arg025 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg111 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result26 = getConnectionState(_arg025, _arg111);
                    reply.writeNoException();
                    reply.writeInt(_result26);
                    return true;
                case 29:
                    BluetoothDevice _arg026 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    int _arg112 = data.readInt();
                    AttributionSource _arg22 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result27 = getConnectionHandle(_arg026, _arg112, _arg22);
                    reply.writeNoException();
                    reply.writeInt(_result27);
                    return true;
                case 30:
                    BluetoothDevice _arg027 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg113 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    String _result28 = getRemoteName(_arg027, _arg113);
                    reply.writeNoException();
                    reply.writeString(_result28);
                    return true;
                case 31:
                    BluetoothDevice _arg028 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg114 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result29 = getRemoteType(_arg028, _arg114);
                    reply.writeNoException();
                    reply.writeInt(_result29);
                    return true;
                case 32:
                    BluetoothDevice _arg029 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg115 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    String _result30 = getRemoteAlias(_arg029, _arg115);
                    reply.writeNoException();
                    reply.writeString(_result30);
                    return true;
                case 33:
                    BluetoothDevice _arg030 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    String _arg116 = data.readString();
                    AttributionSource _arg23 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result31 = setRemoteAlias(_arg030, _arg116, _arg23);
                    reply.writeNoException();
                    reply.writeInt(_result31);
                    return true;
                case 34:
                    BluetoothDevice _arg031 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg117 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result32 = getRemoteClass(_arg031, _arg117);
                    reply.writeNoException();
                    reply.writeInt(_result32);
                    return true;
                case 35:
                    BluetoothDevice _arg032 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg118 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    List<ParcelUuid> _result33 = getRemoteUuids(_arg032, _arg118);
                    reply.writeNoException();
                    reply.writeTypedList(_result33, 1);
                    return true;
                case 36:
                    BluetoothDevice _arg033 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    int _arg119 = data.readInt();
                    AttributionSource _arg24 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result34 = fetchRemoteUuids(_arg033, _arg119, _arg24);
                    reply.writeNoException();
                    reply.writeBoolean(_result34);
                    return true;
                case 37:
                    BluetoothDevice _arg034 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    ParcelUuid _arg120 = (ParcelUuid) data.readTypedObject(ParcelUuid.CREATOR);
                    AttributionSource _arg25 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result35 = sdpSearch(_arg034, _arg120, _arg25);
                    reply.writeNoException();
                    reply.writeBoolean(_result35);
                    return true;
                case 38:
                    BluetoothDevice _arg035 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg121 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result36 = getBatteryLevel(_arg035, _arg121);
                    reply.writeNoException();
                    reply.writeInt(_result36);
                    return true;
                case 39:
                    AttributionSource _arg036 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result37 = getMaxConnectedAudioDevices(_arg036);
                    reply.writeNoException();
                    reply.writeInt(_result37);
                    return true;
                case 40:
                    BluetoothDevice _arg037 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    boolean _arg122 = data.readBoolean();
                    int _arg26 = data.readInt();
                    byte[] _arg32 = data.createByteArray();
                    AttributionSource _arg42 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result38 = setPin(_arg037, _arg122, _arg26, _arg32, _arg42);
                    reply.writeNoException();
                    reply.writeBoolean(_result38);
                    return true;
                case 41:
                    BluetoothDevice _arg038 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    boolean _arg123 = data.readBoolean();
                    int _arg27 = data.readInt();
                    byte[] _arg33 = data.createByteArray();
                    AttributionSource _arg43 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result39 = setPasskey(_arg038, _arg123, _arg27, _arg33, _arg43);
                    reply.writeNoException();
                    reply.writeBoolean(_result39);
                    return true;
                case 42:
                    BluetoothDevice _arg039 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    boolean _arg124 = data.readBoolean();
                    AttributionSource _arg28 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result40 = setPairingConfirmation(_arg039, _arg124, _arg28);
                    reply.writeNoException();
                    reply.writeBoolean(_result40);
                    return true;
                case 43:
                    BluetoothDevice _arg040 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg125 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result41 = getPhonebookAccessPermission(_arg040, _arg125);
                    reply.writeNoException();
                    reply.writeInt(_result41);
                    return true;
                case 44:
                    BluetoothDevice _arg041 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    boolean _arg126 = data.readBoolean();
                    AttributionSource _arg29 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result42 = setSilenceMode(_arg041, _arg126, _arg29);
                    reply.writeNoException();
                    reply.writeBoolean(_result42);
                    return true;
                case 45:
                    BluetoothDevice _arg042 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg127 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result43 = getSilenceMode(_arg042, _arg127);
                    reply.writeNoException();
                    reply.writeBoolean(_result43);
                    return true;
                case 46:
                    BluetoothDevice _arg043 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    int _arg128 = data.readInt();
                    AttributionSource _arg210 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result44 = setPhonebookAccessPermission(_arg043, _arg128, _arg210);
                    reply.writeNoException();
                    reply.writeBoolean(_result44);
                    return true;
                case 47:
                    BluetoothDevice _arg044 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg129 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result45 = getMessageAccessPermission(_arg044, _arg129);
                    reply.writeNoException();
                    reply.writeInt(_result45);
                    return true;
                case 48:
                    BluetoothDevice _arg045 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    int _arg130 = data.readInt();
                    AttributionSource _arg211 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result46 = setMessageAccessPermission(_arg045, _arg130, _arg211);
                    reply.writeNoException();
                    reply.writeBoolean(_result46);
                    return true;
                case 49:
                    BluetoothDevice _arg046 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg131 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result47 = getSimAccessPermission(_arg046, _arg131);
                    reply.writeNoException();
                    reply.writeInt(_result47);
                    return true;
                case 50:
                    BluetoothDevice _arg047 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    int _arg132 = data.readInt();
                    AttributionSource _arg212 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result48 = setSimAccessPermission(_arg047, _arg132, _arg212);
                    reply.writeNoException();
                    reply.writeBoolean(_result48);
                    return true;
                case 51:
                    IBluetoothCallback _arg048 = IBluetoothCallback.Stub.asInterface(data.readStrongBinder());
                    AttributionSource _arg133 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    registerCallback(_arg048, _arg133);
                    return true;
                case 52:
                    IBluetoothCallback _arg049 = IBluetoothCallback.Stub.asInterface(data.readStrongBinder());
                    AttributionSource _arg134 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    unregisterCallback(_arg049, _arg134);
                    return true;
                case 53:
                    BluetoothDevice _arg050 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    int _arg135 = data.readInt();
                    boolean _arg213 = data.readBoolean();
                    int _arg34 = data.readInt();
                    long _arg44 = data.readLong();
                    long _arg5 = data.readLong();
                    long _arg6 = data.readLong();
                    long _arg7 = data.readLong();
                    data.enforceNoDataAvail();
                    logL2capcocServerConnection(_arg050, _arg135, _arg213, _arg34, _arg44, _arg5, _arg6, _arg7);
                    reply.writeNoException();
                    return true;
                case 54:
                    IBluetoothSocketManager _result49 = getSocketManager();
                    reply.writeNoException();
                    reply.writeStrongInterface(_result49);
                    return true;
                case 55:
                    BluetoothDevice _arg051 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    int _arg136 = data.readInt();
                    boolean _arg214 = data.readBoolean();
                    int _arg35 = data.readInt();
                    long _arg45 = data.readLong();
                    long _arg52 = data.readLong();
                    long _arg62 = data.readLong();
                    data.enforceNoDataAvail();
                    logL2capcocClientConnection(_arg051, _arg136, _arg214, _arg35, _arg45, _arg52, _arg62);
                    reply.writeNoException();
                    return true;
                case 56:
                    BluetoothDevice _arg052 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    boolean _arg137 = data.readBoolean();
                    int _arg215 = data.readInt();
                    long _arg36 = data.readLong();
                    boolean _arg46 = data.readBoolean();
                    data.enforceNoDataAvail();
                    logRfcommConnectionAttempt(_arg052, _arg137, _arg215, _arg36, _arg46);
                    reply.writeNoException();
                    return true;
                case 57:
                    AttributionSource _arg053 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result50 = factoryReset(_arg053);
                    reply.writeNoException();
                    reply.writeBoolean(_result50);
                    return true;
                case 58:
                    boolean _result51 = isMultiAdvertisementSupported();
                    reply.writeNoException();
                    reply.writeBoolean(_result51);
                    return true;
                case 59:
                    boolean _result52 = isOffloadedFilteringSupported();
                    reply.writeNoException();
                    reply.writeBoolean(_result52);
                    return true;
                case 60:
                    boolean _result53 = isOffloadedScanBatchingSupported();
                    reply.writeNoException();
                    reply.writeBoolean(_result53);
                    return true;
                case 61:
                    boolean _result54 = isActivityAndEnergyReportingSupported();
                    reply.writeNoException();
                    reply.writeBoolean(_result54);
                    return true;
                case 62:
                    boolean _result55 = isLe2MPhySupported();
                    reply.writeNoException();
                    reply.writeBoolean(_result55);
                    return true;
                case 63:
                    boolean _result56 = isLeCodedPhySupported();
                    reply.writeNoException();
                    reply.writeBoolean(_result56);
                    return true;
                case 64:
                    boolean _result57 = isLeExtendedAdvertisingSupported();
                    reply.writeNoException();
                    reply.writeBoolean(_result57);
                    return true;
                case 65:
                    boolean _result58 = isLePeriodicAdvertisingSupported();
                    reply.writeNoException();
                    reply.writeBoolean(_result58);
                    return true;
                case 66:
                    int _result59 = isLeAudioSupported();
                    reply.writeNoException();
                    reply.writeInt(_result59);
                    return true;
                case 67:
                    int _result60 = isLeAudioBroadcastSourceSupported();
                    reply.writeNoException();
                    reply.writeInt(_result60);
                    return true;
                case 68:
                    int _result61 = isLeAudioBroadcastAssistantSupported();
                    reply.writeNoException();
                    reply.writeInt(_result61);
                    return true;
                case 69:
                    AttributionSource _arg054 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result62 = isDistanceMeasurementSupported(_arg054);
                    reply.writeNoException();
                    reply.writeInt(_result62);
                    return true;
                case 70:
                    int _result63 = getLeMaximumAdvertisingDataLength();
                    reply.writeNoException();
                    reply.writeInt(_result63);
                    return true;
                case 71:
                    AttributionSource _arg055 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    BluetoothActivityEnergyInfo _result64 = reportActivityInfo(_arg055);
                    reply.writeNoException();
                    reply.writeTypedObject(_result64, 1);
                    return true;
                case 72:
                    IBluetoothMetadataListener _arg056 = IBluetoothMetadataListener.Stub.asInterface(data.readStrongBinder());
                    BluetoothDevice _arg138 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg216 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result65 = registerMetadataListener(_arg056, _arg138, _arg216);
                    reply.writeNoException();
                    reply.writeBoolean(_result65);
                    return true;
                case 73:
                    BluetoothDevice _arg057 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg139 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result66 = unregisterMetadataListener(_arg057, _arg139);
                    reply.writeNoException();
                    reply.writeBoolean(_result66);
                    return true;
                case 74:
                    BluetoothDevice _arg058 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    int _arg140 = data.readInt();
                    byte[] _arg217 = data.createByteArray();
                    AttributionSource _arg37 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result67 = setMetadata(_arg058, _arg140, _arg217, _arg37);
                    reply.writeNoException();
                    reply.writeBoolean(_result67);
                    return true;
                case 75:
                    BluetoothDevice _arg059 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    int _arg141 = data.readInt();
                    AttributionSource _arg218 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    byte[] _result68 = getMetadata(_arg059, _arg141, _arg218);
                    reply.writeNoException();
                    reply.writeByteArray(_result68);
                    return true;
                case 76:
                    IBluetoothActivityEnergyInfoListener _arg060 = IBluetoothActivityEnergyInfoListener.Stub.asInterface(data.readStrongBinder());
                    AttributionSource _arg142 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    requestActivityInfo(_arg060, _arg142);
                    return true;
                case 77:
                    AttributionSource _arg061 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    startBrEdr(_arg061);
                    return true;
                case 78:
                    AttributionSource _arg062 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    stopBle(_arg062);
                    return true;
                case 79:
                    BluetoothDevice _arg063 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg143 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result69 = connectAllEnabledProfiles(_arg063, _arg143);
                    reply.writeNoException();
                    reply.writeInt(_result69);
                    return true;
                case 80:
                    BluetoothDevice _arg064 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg144 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result70 = disconnectAllEnabledProfiles(_arg064, _arg144);
                    reply.writeNoException();
                    reply.writeInt(_result70);
                    return true;
                case 81:
                    BluetoothDevice _arg065 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    int _arg145 = data.readInt();
                    AttributionSource _arg219 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result71 = setActiveDevice(_arg065, _arg145, _arg219);
                    reply.writeNoException();
                    reply.writeBoolean(_result71);
                    return true;
                case 82:
                    int _arg066 = data.readInt();
                    AttributionSource _arg146 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    List<BluetoothDevice> _result72 = getActiveDevices(_arg066, _arg146);
                    reply.writeNoException();
                    reply.writeTypedList(_result72, 1);
                    return true;
                case 83:
                    AttributionSource _arg067 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    List<BluetoothDevice> _result73 = getMostRecentlyConnectedDevices(_arg067);
                    reply.writeNoException();
                    reply.writeTypedList(_result73, 1);
                    return true;
                case 84:
                    int _arg068 = data.readInt();
                    AttributionSource _arg147 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result74 = removeActiveDevice(_arg068, _arg147);
                    reply.writeNoException();
                    reply.writeBoolean(_result74);
                    return true;
                case 85:
                    IBluetoothConnectionCallback _arg069 = IBluetoothConnectionCallback.Stub.asInterface(data.readStrongBinder());
                    AttributionSource _arg148 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    registerBluetoothConnectionCallback(_arg069, _arg148);
                    return true;
                case 86:
                    IBluetoothConnectionCallback _arg070 = IBluetoothConnectionCallback.Stub.asInterface(data.readStrongBinder());
                    AttributionSource _arg149 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    unregisterBluetoothConnectionCallback(_arg070, _arg149);
                    return true;
                case 87:
                    BluetoothDevice _arg071 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg150 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result75 = canBondWithoutDialog(_arg071, _arg150);
                    reply.writeNoException();
                    reply.writeBoolean(_result75);
                    return true;
                case 88:
                    BluetoothDevice _arg072 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    data.enforceNoDataAvail();
                    String _result76 = getPackageNameOfBondingApplication(_arg072);
                    reply.writeNoException();
                    reply.writeString(_result76);
                    return true;
                case 89:
                    int _arg073 = data.readInt();
                    IBluetoothOobDataCallback _arg151 = IBluetoothOobDataCallback.Stub.asInterface(data.readStrongBinder());
                    AttributionSource _arg220 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    generateLocalOobData(_arg073, _arg151, _arg220);
                    reply.writeNoException();
                    return true;
                case 90:
                    boolean _arg074 = data.readBoolean();
                    BluetoothDevice _arg152 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result77 = allowLowLatencyAudio(_arg074, _arg152);
                    reply.writeNoException();
                    reply.writeBoolean(_result77);
                    return true;
                case 91:
                    boolean _arg075 = data.readBoolean();
                    AttributionSource _arg153 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    updateQuietModeStatus(_arg075, _arg153);
                    reply.writeNoException();
                    return true;
                case 92:
                    BluetoothDevice _arg076 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg154 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result78 = isRequestAudioPolicyAsSinkSupported(_arg076, _arg154);
                    reply.writeNoException();
                    reply.writeInt(_result78);
                    return true;
                case 93:
                    BluetoothDevice _arg077 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    BluetoothSinkAudioPolicy _arg155 = (BluetoothSinkAudioPolicy) data.readTypedObject(BluetoothSinkAudioPolicy.CREATOR);
                    AttributionSource _arg221 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result79 = requestAudioPolicyAsSink(_arg077, _arg155, _arg221);
                    reply.writeNoException();
                    reply.writeInt(_result79);
                    return true;
                case 94:
                    BluetoothDevice _arg078 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg156 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    BluetoothSinkAudioPolicy _result80 = getRequestedAudioPolicyAsSink(_arg078, _arg156);
                    reply.writeNoException();
                    reply.writeTypedObject(_result80, 1);
                    return true;
                case 95:
                    String _arg079 = data.readString();
                    ParcelUuid _arg157 = (ParcelUuid) data.readTypedObject(ParcelUuid.CREATOR);
                    PendingIntent _arg222 = (PendingIntent) data.readTypedObject(PendingIntent.CREATOR);
                    AttributionSource _arg38 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result81 = startRfcommListener(_arg079, _arg157, _arg222, _arg38);
                    reply.writeNoException();
                    reply.writeInt(_result81);
                    return true;
                case 96:
                    ParcelUuid _arg080 = (ParcelUuid) data.readTypedObject(ParcelUuid.CREATOR);
                    AttributionSource _arg158 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result82 = stopRfcommListener(_arg080, _arg158);
                    reply.writeNoException();
                    reply.writeInt(_result82);
                    return true;
                case 97:
                    ParcelUuid _arg081 = (ParcelUuid) data.readTypedObject(ParcelUuid.CREATOR);
                    AttributionSource _arg159 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    IncomingRfcommSocketInfo _result83 = retrievePendingSocketForServiceRecord(_arg081, _arg159);
                    reply.writeNoException();
                    reply.writeTypedObject(_result83, 1);
                    return true;
                case 98:
                    BluetoothDevice _arg082 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    int _arg160 = data.readInt();
                    AttributionSource _arg223 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result84 = setLeAudioStatus(_arg082, _arg160, _arg223);
                    reply.writeNoException();
                    reply.writeBoolean(_result84);
                    return true;
                case 99:
                    BluetoothDevice _arg083 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg161 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result85 = getLeAudioStatus(_arg083, _arg161);
                    reply.writeNoException();
                    reply.writeInt(_result85);
                    return true;
                case 100:
                    String _arg084 = data.readString();
                    AttributionSource _arg162 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result86 = isLeAudioDevice(_arg084, _arg162);
                    reply.writeNoException();
                    reply.writeBoolean(_result86);
                    return true;
                case 101:
                    String _arg085 = data.readString();
                    AttributionSource _arg163 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result87 = isConnectableDevice(_arg085, _arg163);
                    reply.writeNoException();
                    reply.writeBoolean(_result87);
                    return true;
                case 102:
                    String _arg086 = data.readString();
                    AttributionSource _arg164 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    BluetoothDevice _result88 = findBrDevice(_arg086, _arg164);
                    reply.writeNoException();
                    reply.writeTypedObject(_result88, 1);
                    return true;
                case 103:
                    String _arg087 = data.readString();
                    AttributionSource _arg165 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    List<BluetoothDevice> _result89 = findLeAudioDevices(_arg087, _arg165);
                    reply.writeNoException();
                    reply.writeTypedList(_result89, 1);
                    return true;
                case 104:
                    int _arg088 = data.readInt();
                    AttributionSource _arg166 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    setForegroundUserId(_arg088, _arg166);
                    return true;
                case 105:
                    BluetoothDevice _arg089 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    Bundle _arg167 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    AttributionSource _arg224 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result90 = setPreferredAudioProfiles(_arg089, _arg167, _arg224);
                    reply.writeNoException();
                    reply.writeInt(_result90);
                    return true;
                case 106:
                    BluetoothDevice _arg090 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg168 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    Bundle _result91 = getPreferredAudioProfiles(_arg090, _arg168);
                    reply.writeNoException();
                    reply.writeTypedObject(_result91, 1);
                    return true;
                case 107:
                    IBluetoothPreferredAudioProfilesCallback _arg091 = IBluetoothPreferredAudioProfilesCallback.Stub.asInterface(data.readStrongBinder());
                    AttributionSource _arg169 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result92 = registerPreferredAudioProfilesChangedCallback(_arg091, _arg169);
                    reply.writeNoException();
                    reply.writeInt(_result92);
                    return true;
                case 108:
                    IBluetoothPreferredAudioProfilesCallback _arg092 = IBluetoothPreferredAudioProfilesCallback.Stub.asInterface(data.readStrongBinder());
                    AttributionSource _arg170 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result93 = unregisterPreferredAudioProfilesChangedCallback(_arg092, _arg170);
                    reply.writeNoException();
                    reply.writeInt(_result93);
                    return true;
                case 109:
                    BluetoothDevice _arg093 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg171 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result94 = notifyActiveDeviceChangeApplied(_arg093, _arg171);
                    reply.writeNoException();
                    reply.writeInt(_result94);
                    return true;
                case 110:
                    IBluetoothQualityReportReadyCallback _arg094 = IBluetoothQualityReportReadyCallback.Stub.asInterface(data.readStrongBinder());
                    AttributionSource _arg172 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result95 = registerBluetoothQualityReportReadyCallback(_arg094, _arg172);
                    reply.writeNoException();
                    reply.writeInt(_result95);
                    return true;
                case 111:
                    IBluetoothQualityReportReadyCallback _arg095 = IBluetoothQualityReportReadyCallback.Stub.asInterface(data.readStrongBinder());
                    AttributionSource _arg173 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result96 = unregisterBluetoothQualityReportReadyCallback(_arg095, _arg173);
                    reply.writeNoException();
                    reply.writeInt(_result96);
                    return true;
                case 112:
                    AttributionSource _arg096 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result97 = getOffloadedTransportDiscoveryDataScanSupported(_arg096);
                    reply.writeNoException();
                    reply.writeInt(_result97);
                    return true;
                case 113:
                    AttributionSource _arg097 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result98 = isMediaProfileConnected(_arg097);
                    reply.writeNoException();
                    reply.writeBoolean(_result98);
                    return true;
                case 114:
                    IBinder _result99 = getBluetoothGatt();
                    reply.writeNoException();
                    reply.writeStrongBinder(_result99);
                    return true;
                case 115:
                    IBinder _result100 = getBluetoothScan();
                    reply.writeNoException();
                    reply.writeStrongBinder(_result100);
                    return true;
                case 116:
                    AttributionSource _arg098 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    unregAllGattClient(_arg098);
                    return true;
                case 117:
                    int _arg099 = data.readInt();
                    data.enforceNoDataAvail();
                    IBinder _result101 = getProfile(_arg099);
                    reply.writeNoException();
                    reply.writeStrongBinder(_result101);
                    return true;
                case 118:
                    BluetoothDevice _arg0100 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    int _arg174 = data.readInt();
                    AttributionSource _arg225 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result102 = setActiveAudioDevicePolicy(_arg0100, _arg174, _arg225);
                    reply.writeNoException();
                    reply.writeInt(_result102);
                    return true;
                case 119:
                    BluetoothDevice _arg0101 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg175 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result103 = getActiveAudioDevicePolicy(_arg0101, _arg175);
                    reply.writeNoException();
                    reply.writeInt(_result103);
                    return true;
                case 120:
                    killBluetoothProcess();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
        public static class Proxy implements IBluetooth {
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

            @Override // android.bluetooth.IBluetooth
            public int getState() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public void enable(boolean quietMode, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(quietMode);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public void disable(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public String getAddress(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public boolean isLogRedactionEnabled() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public List<ParcelUuid> getUuids(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    List<ParcelUuid> _result = _reply.createTypedArrayList(ParcelUuid.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public boolean setName(String name, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public String getIdentityAddress(String address) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(address);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public String getName(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public int getNameLengthForAdvertise(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public int getScanMode(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public int setScanMode(int mode, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(mode);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public long getDiscoverableTimeout(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public int setDiscoverableTimeout(long timeout, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeLong(timeout);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public boolean startDiscovery(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public boolean cancelDiscovery(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public boolean isDiscovering(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public long getDiscoveryEndMillis(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public int getAdapterConnectionState() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public int getProfileConnectionState(int profile, AttributionSource source) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(profile);
                    _data.writeTypedObject(source, 0);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public List<BluetoothDevice> getBondedDevices(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                    List<BluetoothDevice> _result = _reply.createTypedArrayList(BluetoothDevice.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public boolean createBond(BluetoothDevice device, int transport, OobData p192Data, OobData p256Data, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeInt(transport);
                    _data.writeTypedObject(p192Data, 0);
                    _data.writeTypedObject(p256Data, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(22, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public boolean cancelBondProcess(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(23, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public boolean removeBond(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(24, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public int getBondState(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(25, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public boolean isBondingInitiatedLocally(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(26, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public long getSupportedProfiles(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(27, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public int getConnectionState(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(28, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public int getConnectionHandle(BluetoothDevice device, int transport, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeInt(transport);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(29, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public String getRemoteName(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(30, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public int getRemoteType(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(31, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public String getRemoteAlias(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(32, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public int setRemoteAlias(BluetoothDevice device, String name, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeString(name);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(33, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public int getRemoteClass(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(34, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public List<ParcelUuid> getRemoteUuids(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(35, _data, _reply, 0);
                    _reply.readException();
                    List<ParcelUuid> _result = _reply.createTypedArrayList(ParcelUuid.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public boolean fetchRemoteUuids(BluetoothDevice device, int transport, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeInt(transport);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(36, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public boolean sdpSearch(BluetoothDevice device, ParcelUuid uuid, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(uuid, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(37, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public int getBatteryLevel(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(38, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public int getMaxConnectedAudioDevices(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(39, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public boolean setPin(BluetoothDevice device, boolean accept, int len, byte[] pinCode, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeBoolean(accept);
                    _data.writeInt(len);
                    _data.writeByteArray(pinCode);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(40, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public boolean setPasskey(BluetoothDevice device, boolean accept, int len, byte[] passkey, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeBoolean(accept);
                    _data.writeInt(len);
                    _data.writeByteArray(passkey);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(41, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public boolean setPairingConfirmation(BluetoothDevice device, boolean accept, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeBoolean(accept);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(42, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public int getPhonebookAccessPermission(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(43, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public boolean setSilenceMode(BluetoothDevice device, boolean silence, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeBoolean(silence);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(44, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public boolean getSilenceMode(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(45, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public boolean setPhonebookAccessPermission(BluetoothDevice device, int value, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeInt(value);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(46, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public int getMessageAccessPermission(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(47, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public boolean setMessageAccessPermission(BluetoothDevice device, int value, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeInt(value);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(48, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public int getSimAccessPermission(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(49, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public boolean setSimAccessPermission(BluetoothDevice device, int value, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeInt(value);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(50, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public void registerCallback(IBluetoothCallback callback, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(51, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public void unregisterCallback(IBluetoothCallback callback, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(52, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public void logL2capcocServerConnection(BluetoothDevice device, int port, boolean isSecured, int result, long socketCreationTimeMillis, long socketCreationLatencyMillis, long socketConnectionTimeMillis, long timeoutMillis) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeInt(port);
                    try {
                        _data.writeBoolean(isSecured);
                        try {
                            _data.writeInt(result);
                        } catch (Throwable th) {
                            th = th;
                            _reply.recycle();
                            _data.recycle();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
                try {
                    _data.writeLong(socketCreationTimeMillis);
                    try {
                        _data.writeLong(socketCreationLatencyMillis);
                        try {
                            _data.writeLong(socketConnectionTimeMillis);
                            try {
                                _data.writeLong(timeoutMillis);
                                try {
                                    this.mRemote.transact(53, _data, _reply, 0);
                                    _reply.readException();
                                    _reply.recycle();
                                    _data.recycle();
                                } catch (Throwable th4) {
                                    th = th4;
                                    _reply.recycle();
                                    _data.recycle();
                                    throw th;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            _reply.recycle();
                            _data.recycle();
                            throw th;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    _reply.recycle();
                    _data.recycle();
                    throw th;
                }
            }

            @Override // android.bluetooth.IBluetooth
            public IBluetoothSocketManager getSocketManager() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(54, _data, _reply, 0);
                    _reply.readException();
                    IBluetoothSocketManager _result = IBluetoothSocketManager.Stub.asInterface(_reply.readStrongBinder());
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public void logL2capcocClientConnection(BluetoothDevice device, int port, boolean isSecured, int result, long socketCreationTimeNanos, long socketCreationLatencyNanos, long socketConnectionTimeNanos) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeInt(port);
                    _data.writeBoolean(isSecured);
                    _data.writeInt(result);
                    _data.writeLong(socketCreationTimeNanos);
                    _data.writeLong(socketCreationLatencyNanos);
                    _data.writeLong(socketConnectionTimeNanos);
                    this.mRemote.transact(55, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public void logRfcommConnectionAttempt(BluetoothDevice device, boolean isSecured, int resultCode, long socketCreationTimeNanos, boolean isSerialPort) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeBoolean(isSecured);
                    _data.writeInt(resultCode);
                    _data.writeLong(socketCreationTimeNanos);
                    _data.writeBoolean(isSerialPort);
                    this.mRemote.transact(56, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public boolean factoryReset(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(57, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public boolean isMultiAdvertisementSupported() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(58, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public boolean isOffloadedFilteringSupported() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(59, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public boolean isOffloadedScanBatchingSupported() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(60, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public boolean isActivityAndEnergyReportingSupported() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(61, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public boolean isLe2MPhySupported() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(62, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public boolean isLeCodedPhySupported() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(63, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public boolean isLeExtendedAdvertisingSupported() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(64, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public boolean isLePeriodicAdvertisingSupported() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(65, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public int isLeAudioSupported() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(66, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public int isLeAudioBroadcastSourceSupported() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(67, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public int isLeAudioBroadcastAssistantSupported() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(68, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public int isDistanceMeasurementSupported(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(69, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public int getLeMaximumAdvertisingDataLength() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(70, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public BluetoothActivityEnergyInfo reportActivityInfo(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(71, _data, _reply, 0);
                    _reply.readException();
                    BluetoothActivityEnergyInfo _result = (BluetoothActivityEnergyInfo) _reply.readTypedObject(BluetoothActivityEnergyInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public boolean registerMetadataListener(IBluetoothMetadataListener listener, BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(72, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public boolean unregisterMetadataListener(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(73, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public boolean setMetadata(BluetoothDevice device, int key, byte[] value, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeInt(key);
                    _data.writeByteArray(value);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(74, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public byte[] getMetadata(BluetoothDevice device, int key, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeInt(key);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(75, _data, _reply, 0);
                    _reply.readException();
                    byte[] _result = _reply.createByteArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public void requestActivityInfo(IBluetoothActivityEnergyInfoListener listener, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(76, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public void startBrEdr(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(77, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public void stopBle(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(78, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public int connectAllEnabledProfiles(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(79, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public int disconnectAllEnabledProfiles(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(80, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public boolean setActiveDevice(BluetoothDevice device, int profiles, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeInt(profiles);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(81, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public List<BluetoothDevice> getActiveDevices(int profile, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(profile);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(82, _data, _reply, 0);
                    _reply.readException();
                    List<BluetoothDevice> _result = _reply.createTypedArrayList(BluetoothDevice.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public List<BluetoothDevice> getMostRecentlyConnectedDevices(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(83, _data, _reply, 0);
                    _reply.readException();
                    List<BluetoothDevice> _result = _reply.createTypedArrayList(BluetoothDevice.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public boolean removeActiveDevice(int profiles, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(profiles);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(84, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public void registerBluetoothConnectionCallback(IBluetoothConnectionCallback callback, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(85, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public void unregisterBluetoothConnectionCallback(IBluetoothConnectionCallback callback, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(86, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public boolean canBondWithoutDialog(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(87, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public String getPackageNameOfBondingApplication(BluetoothDevice device) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    this.mRemote.transact(88, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public void generateLocalOobData(int transport, IBluetoothOobDataCallback callback, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(transport);
                    _data.writeStrongInterface(callback);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(89, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public boolean allowLowLatencyAudio(boolean allowed, BluetoothDevice device) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(allowed);
                    _data.writeTypedObject(device, 0);
                    this.mRemote.transact(90, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public void updateQuietModeStatus(boolean quietMode, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(quietMode);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(91, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public int isRequestAudioPolicyAsSinkSupported(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(92, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public int requestAudioPolicyAsSink(BluetoothDevice device, BluetoothSinkAudioPolicy policies, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(policies, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(93, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public BluetoothSinkAudioPolicy getRequestedAudioPolicyAsSink(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(94, _data, _reply, 0);
                    _reply.readException();
                    BluetoothSinkAudioPolicy _result = (BluetoothSinkAudioPolicy) _reply.readTypedObject(BluetoothSinkAudioPolicy.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public int startRfcommListener(String name, ParcelUuid uuid, PendingIntent intent, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeTypedObject(uuid, 0);
                    _data.writeTypedObject(intent, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(95, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public int stopRfcommListener(ParcelUuid uuid, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(uuid, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(96, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public IncomingRfcommSocketInfo retrievePendingSocketForServiceRecord(ParcelUuid uuid, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(uuid, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(97, _data, _reply, 0);
                    _reply.readException();
                    IncomingRfcommSocketInfo _result = (IncomingRfcommSocketInfo) _reply.readTypedObject(IncomingRfcommSocketInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public boolean setLeAudioStatus(BluetoothDevice device, int value, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeInt(value);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(98, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public int getLeAudioStatus(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(99, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public boolean isLeAudioDevice(String address, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(address);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(100, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public boolean isConnectableDevice(String address, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(address);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(101, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public BluetoothDevice findBrDevice(String address, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(address);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(102, _data, _reply, 0);
                    _reply.readException();
                    BluetoothDevice _result = (BluetoothDevice) _reply.readTypedObject(BluetoothDevice.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public List<BluetoothDevice> findLeAudioDevices(String address, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(address);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(103, _data, _reply, 0);
                    _reply.readException();
                    List<BluetoothDevice> _result = _reply.createTypedArrayList(BluetoothDevice.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public void setForegroundUserId(int userId, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(104, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public int setPreferredAudioProfiles(BluetoothDevice device, Bundle modeToProfileBundle, AttributionSource source) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(modeToProfileBundle, 0);
                    _data.writeTypedObject(source, 0);
                    this.mRemote.transact(105, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public Bundle getPreferredAudioProfiles(BluetoothDevice device, AttributionSource source) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(source, 0);
                    this.mRemote.transact(106, _data, _reply, 0);
                    _reply.readException();
                    Bundle _result = (Bundle) _reply.readTypedObject(Bundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public int registerPreferredAudioProfilesChangedCallback(IBluetoothPreferredAudioProfilesCallback callback, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(107, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public int unregisterPreferredAudioProfilesChangedCallback(IBluetoothPreferredAudioProfilesCallback callback, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(108, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public int notifyActiveDeviceChangeApplied(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(109, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public int registerBluetoothQualityReportReadyCallback(IBluetoothQualityReportReadyCallback callback, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(110, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public int unregisterBluetoothQualityReportReadyCallback(IBluetoothQualityReportReadyCallback callback, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(111, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public int getOffloadedTransportDiscoveryDataScanSupported(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(112, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public boolean isMediaProfileConnected(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(113, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public IBinder getBluetoothGatt() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(114, _data, _reply, 0);
                    _reply.readException();
                    IBinder _result = _reply.readStrongBinder();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public IBinder getBluetoothScan() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(115, _data, _reply, 0);
                    _reply.readException();
                    IBinder _result = _reply.readStrongBinder();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public void unregAllGattClient(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(116, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public IBinder getProfile(int profile) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(profile);
                    this.mRemote.transact(117, _data, _reply, 0);
                    _reply.readException();
                    IBinder _result = _reply.readStrongBinder();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public int setActiveAudioDevicePolicy(BluetoothDevice device, int activeAudioDevicePolicy, AttributionSource source) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeInt(activeAudioDevicePolicy);
                    _data.writeTypedObject(source, 0);
                    this.mRemote.transact(118, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public int getActiveAudioDevicePolicy(BluetoothDevice device, AttributionSource source) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(source, 0);
                    this.mRemote.transact(119, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetooth
            public void killBluetoothProcess() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(120, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 119;
        }
    }
}
