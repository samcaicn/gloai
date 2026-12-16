package android.bluetooth;

import android.app.PendingIntent;
import android.bluetooth.IBluetoothGattCallback;
import android.bluetooth.IBluetoothGattServerCallback;
import android.bluetooth.le.AdvertiseData;
import android.bluetooth.le.AdvertisingSetParameters;
import android.bluetooth.le.DistanceMeasurementMethod;
import android.bluetooth.le.DistanceMeasurementParams;
import android.bluetooth.le.IAdvertisingSetCallback;
import android.bluetooth.le.IDistanceMeasurementCallback;
import android.bluetooth.le.IPeriodicAdvertisingCallback;
import android.bluetooth.le.IScannerCallback;
import android.bluetooth.le.PeriodicAdvertisingParameters;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.content.AttributionSource;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelUuid;
import android.os.RemoteException;
import android.os.WorkSource;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IBluetoothGatt extends IInterface {
    void addService(int i, BluetoothGattService bluetoothGattService, AttributionSource attributionSource) throws RemoteException;

    void beginReliableWrite(int i, String str, AttributionSource attributionSource) throws RemoteException;

    void clearServices(int i, AttributionSource attributionSource) throws RemoteException;

    void clientConnect(int i, String str, int i2, boolean z, int i3, boolean z2, int i4, AttributionSource attributionSource) throws RemoteException;

    void clientDisconnect(int i, String str, AttributionSource attributionSource) throws RemoteException;

    void clientReadPhy(int i, String str, AttributionSource attributionSource) throws RemoteException;

    void clientSetPreferredPhy(int i, String str, int i2, int i3, int i4, AttributionSource attributionSource) throws RemoteException;

    void configureMTU(int i, String str, int i2, AttributionSource attributionSource) throws RemoteException;

    void connectionParameterUpdate(int i, String str, int i2, AttributionSource attributionSource) throws RemoteException;

    void disconnectAll(AttributionSource attributionSource) throws RemoteException;

    void discoverServiceByUuid(int i, String str, ParcelUuid parcelUuid, AttributionSource attributionSource) throws RemoteException;

    void discoverServices(int i, String str, AttributionSource attributionSource) throws RemoteException;

    void enableAdvertisingSet(int i, boolean z, int i2, int i3, AttributionSource attributionSource) throws RemoteException;

    void endReliableWrite(int i, String str, boolean z, AttributionSource attributionSource) throws RemoteException;

    void flushPendingBatchResults(int i, AttributionSource attributionSource) throws RemoteException;

    int getChannelSoundingMaxSupportedSecurityLevel(BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    List<BluetoothDevice> getDevicesMatchingConnectionStates(int[] iArr, AttributionSource attributionSource) throws RemoteException;

    int getLocalChannelSoundingMaxSupportedSecurityLevel(AttributionSource attributionSource) throws RemoteException;

    void getOwnAddress(int i, AttributionSource attributionSource) throws RemoteException;

    List<DistanceMeasurementMethod> getSupportedDistanceMeasurementMethods(AttributionSource attributionSource) throws RemoteException;

    void leConnectionUpdate(int i, String str, int i2, int i3, int i4, int i5, int i6, int i7, AttributionSource attributionSource) throws RemoteException;

    void leSubrateRequest(int i, String str, int i2, int i3, int i4, int i5, int i6, AttributionSource attributionSource) throws RemoteException;

    int numHwTrackFiltersAvailable(AttributionSource attributionSource) throws RemoteException;

    void readCharacteristic(int i, String str, int i2, int i3, AttributionSource attributionSource) throws RemoteException;

    void readDescriptor(int i, String str, int i2, int i3, AttributionSource attributionSource) throws RemoteException;

    void readRemoteRssi(int i, String str, AttributionSource attributionSource) throws RemoteException;

    void readUsingCharacteristicUuid(int i, String str, ParcelUuid parcelUuid, int i2, int i3, int i4, AttributionSource attributionSource) throws RemoteException;

    void refreshDevice(int i, String str, AttributionSource attributionSource) throws RemoteException;

    void registerClient(ParcelUuid parcelUuid, IBluetoothGattCallback iBluetoothGattCallback, boolean z, AttributionSource attributionSource) throws RemoteException;

    void registerForNotification(int i, String str, int i2, boolean z, AttributionSource attributionSource) throws RemoteException;

    void registerScanner(IScannerCallback iScannerCallback, WorkSource workSource, AttributionSource attributionSource) throws RemoteException;

    void registerServer(ParcelUuid parcelUuid, IBluetoothGattServerCallback iBluetoothGattServerCallback, boolean z, AttributionSource attributionSource) throws RemoteException;

    void registerSync(ScanResult scanResult, int i, int i2, IPeriodicAdvertisingCallback iPeriodicAdvertisingCallback, AttributionSource attributionSource) throws RemoteException;

    void removeService(int i, int i2, AttributionSource attributionSource) throws RemoteException;

    int sendNotification(int i, String str, int i2, boolean z, byte[] bArr, AttributionSource attributionSource) throws RemoteException;

    void sendResponse(int i, String str, int i2, int i3, int i4, byte[] bArr, AttributionSource attributionSource) throws RemoteException;

    void serverConnect(int i, String str, int i2, boolean z, int i3, AttributionSource attributionSource) throws RemoteException;

    void serverDisconnect(int i, String str, AttributionSource attributionSource) throws RemoteException;

    void serverReadPhy(int i, String str, AttributionSource attributionSource) throws RemoteException;

    void serverSetPreferredPhy(int i, String str, int i2, int i3, int i4, AttributionSource attributionSource) throws RemoteException;

    void setAdvertisingData(int i, AdvertiseData advertiseData, AttributionSource attributionSource) throws RemoteException;

    void setAdvertisingParameters(int i, AdvertisingSetParameters advertisingSetParameters, AttributionSource attributionSource) throws RemoteException;

    void setPeriodicAdvertisingData(int i, AdvertiseData advertiseData, AttributionSource attributionSource) throws RemoteException;

    void setPeriodicAdvertisingEnable(int i, boolean z, AttributionSource attributionSource) throws RemoteException;

    void setPeriodicAdvertisingParameters(int i, PeriodicAdvertisingParameters periodicAdvertisingParameters, AttributionSource attributionSource) throws RemoteException;

    void setScanResponseData(int i, AdvertiseData advertiseData, AttributionSource attributionSource) throws RemoteException;

    void startAdvertisingSet(AdvertisingSetParameters advertisingSetParameters, AdvertiseData advertiseData, AdvertiseData advertiseData2, PeriodicAdvertisingParameters periodicAdvertisingParameters, AdvertiseData advertiseData3, int i, int i2, int i3, IAdvertisingSetCallback iAdvertisingSetCallback, AttributionSource attributionSource) throws RemoteException;

    void startDistanceMeasurement(ParcelUuid parcelUuid, DistanceMeasurementParams distanceMeasurementParams, IDistanceMeasurementCallback iDistanceMeasurementCallback, AttributionSource attributionSource) throws RemoteException;

    void startScan(int i, ScanSettings scanSettings, List<ScanFilter> list, AttributionSource attributionSource) throws RemoteException;

    void startScanForIntent(PendingIntent pendingIntent, ScanSettings scanSettings, List<ScanFilter> list, AttributionSource attributionSource) throws RemoteException;

    void stopAdvertisingSet(IAdvertisingSetCallback iAdvertisingSetCallback, AttributionSource attributionSource) throws RemoteException;

    int stopDistanceMeasurement(ParcelUuid parcelUuid, BluetoothDevice bluetoothDevice, int i, AttributionSource attributionSource) throws RemoteException;

    void stopScan(int i, AttributionSource attributionSource) throws RemoteException;

    void stopScanForIntent(PendingIntent pendingIntent, AttributionSource attributionSource) throws RemoteException;

    void subrateModeRequest(int i, String str, int i2, AttributionSource attributionSource) throws RemoteException;

    void transferSetInfo(BluetoothDevice bluetoothDevice, int i, int i2, IPeriodicAdvertisingCallback iPeriodicAdvertisingCallback, AttributionSource attributionSource) throws RemoteException;

    void transferSync(BluetoothDevice bluetoothDevice, int i, int i2, AttributionSource attributionSource) throws RemoteException;

    void unregisterClient(int i, AttributionSource attributionSource) throws RemoteException;

    void unregisterScanner(int i, AttributionSource attributionSource) throws RemoteException;

    void unregisterServer(int i, AttributionSource attributionSource) throws RemoteException;

    void unregisterSync(IPeriodicAdvertisingCallback iPeriodicAdvertisingCallback, AttributionSource attributionSource) throws RemoteException;

    int writeCharacteristic(int i, String str, int i2, int i3, int i4, byte[] bArr, AttributionSource attributionSource) throws RemoteException;

    int writeDescriptor(int i, String str, int i2, int i3, byte[] bArr, AttributionSource attributionSource) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static class Default implements IBluetoothGatt {
        @Override // android.bluetooth.IBluetoothGatt
        public List<BluetoothDevice> getDevicesMatchingConnectionStates(int[] states, AttributionSource attributionSource) throws RemoteException {
            return null;
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void registerScanner(IScannerCallback callback, WorkSource workSource, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void unregisterScanner(int scannerId, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void startScan(int scannerId, ScanSettings settings, List<ScanFilter> filters, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void startScanForIntent(PendingIntent intent, ScanSettings settings, List<ScanFilter> filters, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void stopScanForIntent(PendingIntent intent, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void stopScan(int scannerId, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void flushPendingBatchResults(int scannerId, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void startAdvertisingSet(AdvertisingSetParameters parameters, AdvertiseData advertiseData, AdvertiseData scanResponse, PeriodicAdvertisingParameters periodicParameters, AdvertiseData periodicData, int duration, int maxExtAdvEvents, int gattServerIf, IAdvertisingSetCallback callback, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void stopAdvertisingSet(IAdvertisingSetCallback callback, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void getOwnAddress(int advertiserId, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void enableAdvertisingSet(int advertiserId, boolean enable, int duration, int maxExtAdvEvents, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void setAdvertisingData(int advertiserId, AdvertiseData data, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void setScanResponseData(int advertiserId, AdvertiseData data, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void setAdvertisingParameters(int advertiserId, AdvertisingSetParameters parameters, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void setPeriodicAdvertisingParameters(int advertiserId, PeriodicAdvertisingParameters parameters, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void setPeriodicAdvertisingData(int advertiserId, AdvertiseData data, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void setPeriodicAdvertisingEnable(int advertiserId, boolean enable, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void registerSync(ScanResult scanResult, int skip, int timeout, IPeriodicAdvertisingCallback callback, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void unregisterSync(IPeriodicAdvertisingCallback callback, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void transferSync(BluetoothDevice bda, int serviceData, int syncHandle, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void transferSetInfo(BluetoothDevice bda, int serviceData, int advertisingHandle, IPeriodicAdvertisingCallback callback, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void registerClient(ParcelUuid appId, IBluetoothGattCallback callback, boolean eatt_support, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void unregisterClient(int clientIf, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void clientConnect(int clientIf, String address, int addressType, boolean isDirect, int transport, boolean opportunistic, int phy, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void clientDisconnect(int clientIf, String address, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void clientSetPreferredPhy(int clientIf, String address, int txPhy, int rxPhy, int phyOptions, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void clientReadPhy(int clientIf, String address, AttributionSource attributionSources) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void refreshDevice(int clientIf, String address, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void discoverServices(int clientIf, String address, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void discoverServiceByUuid(int clientIf, String address, ParcelUuid uuid, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void readCharacteristic(int clientIf, String address, int handle, int authReq, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void readUsingCharacteristicUuid(int clientIf, String address, ParcelUuid uuid, int startHandle, int endHandle, int authReq, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public int writeCharacteristic(int clientIf, String address, int handle, int writeType, int authReq, byte[] value, AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void readDescriptor(int clientIf, String address, int handle, int authReq, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public int writeDescriptor(int clientIf, String address, int handle, int authReq, byte[] value, AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void registerForNotification(int clientIf, String address, int handle, boolean enable, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void beginReliableWrite(int clientIf, String address, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void endReliableWrite(int clientIf, String address, boolean execute, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void readRemoteRssi(int clientIf, String address, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void configureMTU(int clientIf, String address, int mtu, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void connectionParameterUpdate(int clientIf, String address, int connectionPriority, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void leConnectionUpdate(int clientIf, String address, int minInterval, int maxInterval, int peripheralLatency, int supervisionTimeout, int minConnectionEventLen, int maxConnectionEventLen, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void registerServer(ParcelUuid appId, IBluetoothGattServerCallback callback, boolean eatt_support, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void unregisterServer(int serverIf, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void serverConnect(int serverIf, String address, int addressType, boolean isDirect, int transport, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void serverDisconnect(int serverIf, String address, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void serverSetPreferredPhy(int clientIf, String address, int txPhy, int rxPhy, int phyOptions, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void serverReadPhy(int clientIf, String address, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void addService(int serverIf, BluetoothGattService service, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void removeService(int serverIf, int handle, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void clearServices(int serverIf, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void sendResponse(int serverIf, String address, int requestId, int status, int offset, byte[] value, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public int sendNotification(int serverIf, String address, int handle, boolean confirm, byte[] value, AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void disconnectAll(AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public int numHwTrackFiltersAvailable(AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void leSubrateRequest(int clientIf, String address, int subrateMin, int subrateMax, int maxLatency, int contNumber, int supervisionTimeout, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void subrateModeRequest(int clientIf, String address, int subrateMode, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public List<DistanceMeasurementMethod> getSupportedDistanceMeasurementMethods(AttributionSource attributionSource) throws RemoteException {
            return null;
        }

        @Override // android.bluetooth.IBluetoothGatt
        public void startDistanceMeasurement(ParcelUuid uuid, DistanceMeasurementParams params, IDistanceMeasurementCallback callback, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothGatt
        public int stopDistanceMeasurement(ParcelUuid uuid, BluetoothDevice device, int method, AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetoothGatt
        public int getChannelSoundingMaxSupportedSecurityLevel(BluetoothDevice remoteDevice, AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetoothGatt
        public int getLocalChannelSoundingMaxSupportedSecurityLevel(AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static abstract class Stub extends Binder implements IBluetoothGatt {
        public static final String DESCRIPTOR = "android.bluetooth.IBluetoothGatt";
        static final int TRANSACTION_addService = 50;
        static final int TRANSACTION_beginReliableWrite = 38;
        static final int TRANSACTION_clearServices = 52;
        static final int TRANSACTION_clientConnect = 25;
        static final int TRANSACTION_clientDisconnect = 26;
        static final int TRANSACTION_clientReadPhy = 28;
        static final int TRANSACTION_clientSetPreferredPhy = 27;
        static final int TRANSACTION_configureMTU = 41;
        static final int TRANSACTION_connectionParameterUpdate = 42;
        static final int TRANSACTION_disconnectAll = 55;
        static final int TRANSACTION_discoverServiceByUuid = 31;
        static final int TRANSACTION_discoverServices = 30;
        static final int TRANSACTION_enableAdvertisingSet = 12;
        static final int TRANSACTION_endReliableWrite = 39;
        static final int TRANSACTION_flushPendingBatchResults = 8;
        static final int TRANSACTION_getChannelSoundingMaxSupportedSecurityLevel = 62;
        static final int TRANSACTION_getDevicesMatchingConnectionStates = 1;
        static final int TRANSACTION_getLocalChannelSoundingMaxSupportedSecurityLevel = 63;
        static final int TRANSACTION_getOwnAddress = 11;
        static final int TRANSACTION_getSupportedDistanceMeasurementMethods = 59;
        static final int TRANSACTION_leConnectionUpdate = 43;
        static final int TRANSACTION_leSubrateRequest = 57;
        static final int TRANSACTION_numHwTrackFiltersAvailable = 56;
        static final int TRANSACTION_readCharacteristic = 32;
        static final int TRANSACTION_readDescriptor = 35;
        static final int TRANSACTION_readRemoteRssi = 40;
        static final int TRANSACTION_readUsingCharacteristicUuid = 33;
        static final int TRANSACTION_refreshDevice = 29;
        static final int TRANSACTION_registerClient = 23;
        static final int TRANSACTION_registerForNotification = 37;
        static final int TRANSACTION_registerScanner = 2;
        static final int TRANSACTION_registerServer = 44;
        static final int TRANSACTION_registerSync = 19;
        static final int TRANSACTION_removeService = 51;
        static final int TRANSACTION_sendNotification = 54;
        static final int TRANSACTION_sendResponse = 53;
        static final int TRANSACTION_serverConnect = 46;
        static final int TRANSACTION_serverDisconnect = 47;
        static final int TRANSACTION_serverReadPhy = 49;
        static final int TRANSACTION_serverSetPreferredPhy = 48;
        static final int TRANSACTION_setAdvertisingData = 13;
        static final int TRANSACTION_setAdvertisingParameters = 15;
        static final int TRANSACTION_setPeriodicAdvertisingData = 17;
        static final int TRANSACTION_setPeriodicAdvertisingEnable = 18;
        static final int TRANSACTION_setPeriodicAdvertisingParameters = 16;
        static final int TRANSACTION_setScanResponseData = 14;
        static final int TRANSACTION_startAdvertisingSet = 9;
        static final int TRANSACTION_startDistanceMeasurement = 60;
        static final int TRANSACTION_startScan = 4;
        static final int TRANSACTION_startScanForIntent = 5;
        static final int TRANSACTION_stopAdvertisingSet = 10;
        static final int TRANSACTION_stopDistanceMeasurement = 61;
        static final int TRANSACTION_stopScan = 7;
        static final int TRANSACTION_stopScanForIntent = 6;
        static final int TRANSACTION_subrateModeRequest = 58;
        static final int TRANSACTION_transferSetInfo = 22;
        static final int TRANSACTION_transferSync = 21;
        static final int TRANSACTION_unregisterClient = 24;
        static final int TRANSACTION_unregisterScanner = 3;
        static final int TRANSACTION_unregisterServer = 45;
        static final int TRANSACTION_unregisterSync = 20;
        static final int TRANSACTION_writeCharacteristic = 34;
        static final int TRANSACTION_writeDescriptor = 36;

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IBluetoothGatt asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof IBluetoothGatt)) {
                return (IBluetoothGatt) iin;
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
                    return "getDevicesMatchingConnectionStates";
                case 2:
                    return "registerScanner";
                case 3:
                    return "unregisterScanner";
                case 4:
                    return "startScan";
                case 5:
                    return "startScanForIntent";
                case 6:
                    return "stopScanForIntent";
                case 7:
                    return "stopScan";
                case 8:
                    return "flushPendingBatchResults";
                case 9:
                    return "startAdvertisingSet";
                case 10:
                    return "stopAdvertisingSet";
                case 11:
                    return "getOwnAddress";
                case 12:
                    return "enableAdvertisingSet";
                case 13:
                    return "setAdvertisingData";
                case 14:
                    return "setScanResponseData";
                case 15:
                    return "setAdvertisingParameters";
                case 16:
                    return "setPeriodicAdvertisingParameters";
                case 17:
                    return "setPeriodicAdvertisingData";
                case 18:
                    return "setPeriodicAdvertisingEnable";
                case 19:
                    return "registerSync";
                case 20:
                    return "unregisterSync";
                case 21:
                    return "transferSync";
                case 22:
                    return "transferSetInfo";
                case 23:
                    return "registerClient";
                case 24:
                    return "unregisterClient";
                case 25:
                    return "clientConnect";
                case 26:
                    return "clientDisconnect";
                case 27:
                    return "clientSetPreferredPhy";
                case 28:
                    return "clientReadPhy";
                case 29:
                    return "refreshDevice";
                case 30:
                    return "discoverServices";
                case 31:
                    return "discoverServiceByUuid";
                case 32:
                    return "readCharacteristic";
                case 33:
                    return "readUsingCharacteristicUuid";
                case 34:
                    return "writeCharacteristic";
                case 35:
                    return "readDescriptor";
                case 36:
                    return "writeDescriptor";
                case 37:
                    return "registerForNotification";
                case 38:
                    return "beginReliableWrite";
                case 39:
                    return "endReliableWrite";
                case 40:
                    return "readRemoteRssi";
                case 41:
                    return "configureMTU";
                case 42:
                    return "connectionParameterUpdate";
                case 43:
                    return "leConnectionUpdate";
                case 44:
                    return "registerServer";
                case 45:
                    return "unregisterServer";
                case 46:
                    return "serverConnect";
                case 47:
                    return "serverDisconnect";
                case 48:
                    return "serverSetPreferredPhy";
                case 49:
                    return "serverReadPhy";
                case 50:
                    return "addService";
                case 51:
                    return "removeService";
                case 52:
                    return "clearServices";
                case 53:
                    return "sendResponse";
                case 54:
                    return "sendNotification";
                case 55:
                    return "disconnectAll";
                case 56:
                    return "numHwTrackFiltersAvailable";
                case 57:
                    return "leSubrateRequest";
                case 58:
                    return "subrateModeRequest";
                case 59:
                    return "getSupportedDistanceMeasurementMethods";
                case 60:
                    return "startDistanceMeasurement";
                case 61:
                    return "stopDistanceMeasurement";
                case 62:
                    return "getChannelSoundingMaxSupportedSecurityLevel";
                case 63:
                    return "getLocalChannelSoundingMaxSupportedSecurityLevel";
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
                    int[] _arg0 = data.createIntArray();
                    AttributionSource _arg1 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    List<BluetoothDevice> _result = getDevicesMatchingConnectionStates(_arg0, _arg1);
                    reply.writeNoException();
                    reply.writeTypedList(_result, 1);
                    return true;
                case 2:
                    IScannerCallback _arg02 = IScannerCallback.Stub.asInterface(data.readStrongBinder());
                    WorkSource _arg12 = (WorkSource) data.readTypedObject(WorkSource.CREATOR);
                    AttributionSource _arg2 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    registerScanner(_arg02, _arg12, _arg2);
                    reply.writeNoException();
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    AttributionSource _arg13 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    unregisterScanner(_arg03, _arg13);
                    reply.writeNoException();
                    return true;
                case 4:
                    int _arg04 = data.readInt();
                    ScanSettings _arg14 = (ScanSettings) data.readTypedObject(ScanSettings.CREATOR);
                    List<ScanFilter> _arg22 = data.createTypedArrayList(ScanFilter.CREATOR);
                    AttributionSource _arg3 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    startScan(_arg04, _arg14, _arg22, _arg3);
                    reply.writeNoException();
                    return true;
                case 5:
                    PendingIntent _arg05 = (PendingIntent) data.readTypedObject(PendingIntent.CREATOR);
                    ScanSettings _arg15 = (ScanSettings) data.readTypedObject(ScanSettings.CREATOR);
                    List<ScanFilter> _arg23 = data.createTypedArrayList(ScanFilter.CREATOR);
                    AttributionSource _arg32 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    startScanForIntent(_arg05, _arg15, _arg23, _arg32);
                    reply.writeNoException();
                    return true;
                case 6:
                    PendingIntent _arg06 = (PendingIntent) data.readTypedObject(PendingIntent.CREATOR);
                    AttributionSource _arg16 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    stopScanForIntent(_arg06, _arg16);
                    reply.writeNoException();
                    return true;
                case 7:
                    int _arg07 = data.readInt();
                    AttributionSource _arg17 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    stopScan(_arg07, _arg17);
                    reply.writeNoException();
                    return true;
                case 8:
                    int _arg08 = data.readInt();
                    AttributionSource _arg18 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    flushPendingBatchResults(_arg08, _arg18);
                    reply.writeNoException();
                    return true;
                case 9:
                    AdvertisingSetParameters _arg09 = (AdvertisingSetParameters) data.readTypedObject(AdvertisingSetParameters.CREATOR);
                    AdvertiseData _arg19 = (AdvertiseData) data.readTypedObject(AdvertiseData.CREATOR);
                    AdvertiseData _arg24 = (AdvertiseData) data.readTypedObject(AdvertiseData.CREATOR);
                    PeriodicAdvertisingParameters _arg33 = (PeriodicAdvertisingParameters) data.readTypedObject(PeriodicAdvertisingParameters.CREATOR);
                    AdvertiseData _arg4 = (AdvertiseData) data.readTypedObject(AdvertiseData.CREATOR);
                    int _arg5 = data.readInt();
                    int _arg6 = data.readInt();
                    int _arg7 = data.readInt();
                    IAdvertisingSetCallback _arg8 = IAdvertisingSetCallback.Stub.asInterface(data.readStrongBinder());
                    AttributionSource _arg9 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    startAdvertisingSet(_arg09, _arg19, _arg24, _arg33, _arg4, _arg5, _arg6, _arg7, _arg8, _arg9);
                    reply.writeNoException();
                    return true;
                case 10:
                    IAdvertisingSetCallback _arg010 = IAdvertisingSetCallback.Stub.asInterface(data.readStrongBinder());
                    AttributionSource _arg110 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    stopAdvertisingSet(_arg010, _arg110);
                    reply.writeNoException();
                    return true;
                case 11:
                    int _arg011 = data.readInt();
                    AttributionSource _arg111 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    getOwnAddress(_arg011, _arg111);
                    reply.writeNoException();
                    return true;
                case 12:
                    int _arg012 = data.readInt();
                    boolean _arg112 = data.readBoolean();
                    int _arg25 = data.readInt();
                    int _arg34 = data.readInt();
                    AttributionSource _arg42 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    enableAdvertisingSet(_arg012, _arg112, _arg25, _arg34, _arg42);
                    reply.writeNoException();
                    return true;
                case 13:
                    int _arg013 = data.readInt();
                    AdvertiseData _arg113 = (AdvertiseData) data.readTypedObject(AdvertiseData.CREATOR);
                    AttributionSource _arg26 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    setAdvertisingData(_arg013, _arg113, _arg26);
                    reply.writeNoException();
                    return true;
                case 14:
                    int _arg014 = data.readInt();
                    AdvertiseData _arg114 = (AdvertiseData) data.readTypedObject(AdvertiseData.CREATOR);
                    AttributionSource _arg27 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    setScanResponseData(_arg014, _arg114, _arg27);
                    reply.writeNoException();
                    return true;
                case 15:
                    int _arg015 = data.readInt();
                    AdvertisingSetParameters _arg115 = (AdvertisingSetParameters) data.readTypedObject(AdvertisingSetParameters.CREATOR);
                    AttributionSource _arg28 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    setAdvertisingParameters(_arg015, _arg115, _arg28);
                    reply.writeNoException();
                    return true;
                case 16:
                    int _arg016 = data.readInt();
                    PeriodicAdvertisingParameters _arg116 = (PeriodicAdvertisingParameters) data.readTypedObject(PeriodicAdvertisingParameters.CREATOR);
                    AttributionSource _arg29 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    setPeriodicAdvertisingParameters(_arg016, _arg116, _arg29);
                    reply.writeNoException();
                    return true;
                case 17:
                    int _arg017 = data.readInt();
                    AdvertiseData _arg117 = (AdvertiseData) data.readTypedObject(AdvertiseData.CREATOR);
                    AttributionSource _arg210 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    setPeriodicAdvertisingData(_arg017, _arg117, _arg210);
                    reply.writeNoException();
                    return true;
                case 18:
                    int _arg018 = data.readInt();
                    boolean _arg118 = data.readBoolean();
                    AttributionSource _arg211 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    setPeriodicAdvertisingEnable(_arg018, _arg118, _arg211);
                    reply.writeNoException();
                    return true;
                case 19:
                    ScanResult _arg019 = (ScanResult) data.readTypedObject(ScanResult.CREATOR);
                    int _arg119 = data.readInt();
                    int _arg212 = data.readInt();
                    IPeriodicAdvertisingCallback _arg35 = IPeriodicAdvertisingCallback.Stub.asInterface(data.readStrongBinder());
                    AttributionSource _arg43 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    registerSync(_arg019, _arg119, _arg212, _arg35, _arg43);
                    reply.writeNoException();
                    return true;
                case 20:
                    IPeriodicAdvertisingCallback _arg020 = IPeriodicAdvertisingCallback.Stub.asInterface(data.readStrongBinder());
                    AttributionSource _arg120 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    unregisterSync(_arg020, _arg120);
                    reply.writeNoException();
                    return true;
                case 21:
                    BluetoothDevice _arg021 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    int _arg121 = data.readInt();
                    int _arg213 = data.readInt();
                    AttributionSource _arg36 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    transferSync(_arg021, _arg121, _arg213, _arg36);
                    reply.writeNoException();
                    return true;
                case 22:
                    BluetoothDevice _arg022 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    int _arg122 = data.readInt();
                    int _arg214 = data.readInt();
                    IPeriodicAdvertisingCallback _arg37 = IPeriodicAdvertisingCallback.Stub.asInterface(data.readStrongBinder());
                    AttributionSource _arg44 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    transferSetInfo(_arg022, _arg122, _arg214, _arg37, _arg44);
                    reply.writeNoException();
                    return true;
                case 23:
                    ParcelUuid _arg023 = (ParcelUuid) data.readTypedObject(ParcelUuid.CREATOR);
                    IBluetoothGattCallback _arg123 = IBluetoothGattCallback.Stub.asInterface(data.readStrongBinder());
                    boolean _arg215 = data.readBoolean();
                    AttributionSource _arg38 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    registerClient(_arg023, _arg123, _arg215, _arg38);
                    reply.writeNoException();
                    return true;
                case 24:
                    int _arg024 = data.readInt();
                    AttributionSource _arg124 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    unregisterClient(_arg024, _arg124);
                    reply.writeNoException();
                    return true;
                case 25:
                    int _arg025 = data.readInt();
                    String _arg125 = data.readString();
                    int _arg216 = data.readInt();
                    boolean _arg39 = data.readBoolean();
                    int _arg45 = data.readInt();
                    boolean _arg52 = data.readBoolean();
                    int _arg62 = data.readInt();
                    AttributionSource _arg72 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    clientConnect(_arg025, _arg125, _arg216, _arg39, _arg45, _arg52, _arg62, _arg72);
                    reply.writeNoException();
                    return true;
                case 26:
                    int _arg026 = data.readInt();
                    String _arg126 = data.readString();
                    AttributionSource _arg217 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    clientDisconnect(_arg026, _arg126, _arg217);
                    reply.writeNoException();
                    return true;
                case 27:
                    int _arg027 = data.readInt();
                    String _arg127 = data.readString();
                    int _arg218 = data.readInt();
                    int _arg310 = data.readInt();
                    int _arg46 = data.readInt();
                    AttributionSource _arg53 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    clientSetPreferredPhy(_arg027, _arg127, _arg218, _arg310, _arg46, _arg53);
                    reply.writeNoException();
                    return true;
                case 28:
                    int _arg028 = data.readInt();
                    String _arg128 = data.readString();
                    AttributionSource _arg219 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    clientReadPhy(_arg028, _arg128, _arg219);
                    reply.writeNoException();
                    return true;
                case 29:
                    int _arg029 = data.readInt();
                    String _arg129 = data.readString();
                    AttributionSource _arg220 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    refreshDevice(_arg029, _arg129, _arg220);
                    reply.writeNoException();
                    return true;
                case 30:
                    int _arg030 = data.readInt();
                    String _arg130 = data.readString();
                    AttributionSource _arg221 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    discoverServices(_arg030, _arg130, _arg221);
                    reply.writeNoException();
                    return true;
                case 31:
                    int _arg031 = data.readInt();
                    String _arg131 = data.readString();
                    ParcelUuid _arg222 = (ParcelUuid) data.readTypedObject(ParcelUuid.CREATOR);
                    AttributionSource _arg311 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    discoverServiceByUuid(_arg031, _arg131, _arg222, _arg311);
                    reply.writeNoException();
                    return true;
                case 32:
                    int _arg032 = data.readInt();
                    String _arg132 = data.readString();
                    int _arg223 = data.readInt();
                    int _arg312 = data.readInt();
                    AttributionSource _arg47 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    readCharacteristic(_arg032, _arg132, _arg223, _arg312, _arg47);
                    reply.writeNoException();
                    return true;
                case 33:
                    int _arg033 = data.readInt();
                    String _arg133 = data.readString();
                    ParcelUuid _arg224 = (ParcelUuid) data.readTypedObject(ParcelUuid.CREATOR);
                    int _arg313 = data.readInt();
                    int _arg48 = data.readInt();
                    int _arg54 = data.readInt();
                    AttributionSource _arg63 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    readUsingCharacteristicUuid(_arg033, _arg133, _arg224, _arg313, _arg48, _arg54, _arg63);
                    reply.writeNoException();
                    return true;
                case 34:
                    int _arg034 = data.readInt();
                    String _arg134 = data.readString();
                    int _arg225 = data.readInt();
                    int _arg314 = data.readInt();
                    int _arg49 = data.readInt();
                    byte[] _arg55 = data.createByteArray();
                    AttributionSource _arg64 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result2 = writeCharacteristic(_arg034, _arg134, _arg225, _arg314, _arg49, _arg55, _arg64);
                    reply.writeNoException();
                    reply.writeInt(_result2);
                    return true;
                case 35:
                    int _arg035 = data.readInt();
                    String _arg135 = data.readString();
                    int _arg226 = data.readInt();
                    int _arg315 = data.readInt();
                    AttributionSource _arg410 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    readDescriptor(_arg035, _arg135, _arg226, _arg315, _arg410);
                    reply.writeNoException();
                    return true;
                case 36:
                    int _arg036 = data.readInt();
                    String _arg136 = data.readString();
                    int _arg227 = data.readInt();
                    int _arg316 = data.readInt();
                    byte[] _arg411 = data.createByteArray();
                    AttributionSource _arg56 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result3 = writeDescriptor(_arg036, _arg136, _arg227, _arg316, _arg411, _arg56);
                    reply.writeNoException();
                    reply.writeInt(_result3);
                    return true;
                case 37:
                    int _arg037 = data.readInt();
                    String _arg137 = data.readString();
                    int _arg228 = data.readInt();
                    boolean _arg317 = data.readBoolean();
                    AttributionSource _arg412 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    registerForNotification(_arg037, _arg137, _arg228, _arg317, _arg412);
                    reply.writeNoException();
                    return true;
                case 38:
                    int _arg038 = data.readInt();
                    String _arg138 = data.readString();
                    AttributionSource _arg229 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    beginReliableWrite(_arg038, _arg138, _arg229);
                    reply.writeNoException();
                    return true;
                case 39:
                    int _arg039 = data.readInt();
                    String _arg139 = data.readString();
                    boolean _arg230 = data.readBoolean();
                    AttributionSource _arg318 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    endReliableWrite(_arg039, _arg139, _arg230, _arg318);
                    reply.writeNoException();
                    return true;
                case 40:
                    int _arg040 = data.readInt();
                    String _arg140 = data.readString();
                    AttributionSource _arg231 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    readRemoteRssi(_arg040, _arg140, _arg231);
                    reply.writeNoException();
                    return true;
                case 41:
                    int _arg041 = data.readInt();
                    String _arg141 = data.readString();
                    int _arg232 = data.readInt();
                    AttributionSource _arg319 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    configureMTU(_arg041, _arg141, _arg232, _arg319);
                    reply.writeNoException();
                    return true;
                case 42:
                    int _arg042 = data.readInt();
                    String _arg142 = data.readString();
                    int _arg233 = data.readInt();
                    AttributionSource _arg320 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    connectionParameterUpdate(_arg042, _arg142, _arg233, _arg320);
                    reply.writeNoException();
                    return true;
                case 43:
                    int _arg043 = data.readInt();
                    String _arg143 = data.readString();
                    int _arg234 = data.readInt();
                    int _arg321 = data.readInt();
                    int _arg413 = data.readInt();
                    int _arg57 = data.readInt();
                    int _arg65 = data.readInt();
                    int _arg73 = data.readInt();
                    AttributionSource _arg82 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    leConnectionUpdate(_arg043, _arg143, _arg234, _arg321, _arg413, _arg57, _arg65, _arg73, _arg82);
                    reply.writeNoException();
                    return true;
                case 44:
                    ParcelUuid _arg044 = (ParcelUuid) data.readTypedObject(ParcelUuid.CREATOR);
                    IBluetoothGattServerCallback _arg144 = IBluetoothGattServerCallback.Stub.asInterface(data.readStrongBinder());
                    boolean _arg235 = data.readBoolean();
                    AttributionSource _arg322 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    registerServer(_arg044, _arg144, _arg235, _arg322);
                    reply.writeNoException();
                    return true;
                case 45:
                    int _arg045 = data.readInt();
                    AttributionSource _arg145 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    unregisterServer(_arg045, _arg145);
                    reply.writeNoException();
                    return true;
                case 46:
                    int _arg046 = data.readInt();
                    String _arg146 = data.readString();
                    int _arg236 = data.readInt();
                    boolean _arg323 = data.readBoolean();
                    int _arg414 = data.readInt();
                    AttributionSource _arg58 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    serverConnect(_arg046, _arg146, _arg236, _arg323, _arg414, _arg58);
                    reply.writeNoException();
                    return true;
                case 47:
                    int _arg047 = data.readInt();
                    String _arg147 = data.readString();
                    AttributionSource _arg237 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    serverDisconnect(_arg047, _arg147, _arg237);
                    reply.writeNoException();
                    return true;
                case 48:
                    int _arg048 = data.readInt();
                    String _arg148 = data.readString();
                    int _arg238 = data.readInt();
                    int _arg324 = data.readInt();
                    int _arg415 = data.readInt();
                    AttributionSource _arg59 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    serverSetPreferredPhy(_arg048, _arg148, _arg238, _arg324, _arg415, _arg59);
                    reply.writeNoException();
                    return true;
                case 49:
                    int _arg049 = data.readInt();
                    String _arg149 = data.readString();
                    AttributionSource _arg239 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    serverReadPhy(_arg049, _arg149, _arg239);
                    reply.writeNoException();
                    return true;
                case 50:
                    int _arg050 = data.readInt();
                    BluetoothGattService _arg150 = (BluetoothGattService) data.readTypedObject(BluetoothGattService.CREATOR);
                    AttributionSource _arg240 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    addService(_arg050, _arg150, _arg240);
                    reply.writeNoException();
                    return true;
                case 51:
                    int _arg051 = data.readInt();
                    int _arg151 = data.readInt();
                    AttributionSource _arg241 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    removeService(_arg051, _arg151, _arg241);
                    reply.writeNoException();
                    return true;
                case 52:
                    int _arg052 = data.readInt();
                    AttributionSource _arg152 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    clearServices(_arg052, _arg152);
                    reply.writeNoException();
                    return true;
                case 53:
                    int _arg053 = data.readInt();
                    String _arg153 = data.readString();
                    int _arg242 = data.readInt();
                    int _arg325 = data.readInt();
                    int _arg416 = data.readInt();
                    byte[] _arg510 = data.createByteArray();
                    AttributionSource _arg66 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    sendResponse(_arg053, _arg153, _arg242, _arg325, _arg416, _arg510, _arg66);
                    reply.writeNoException();
                    return true;
                case 54:
                    int _arg054 = data.readInt();
                    String _arg154 = data.readString();
                    int _arg243 = data.readInt();
                    boolean _arg326 = data.readBoolean();
                    byte[] _arg417 = data.createByteArray();
                    AttributionSource _arg511 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result4 = sendNotification(_arg054, _arg154, _arg243, _arg326, _arg417, _arg511);
                    reply.writeNoException();
                    reply.writeInt(_result4);
                    return true;
                case 55:
                    AttributionSource _arg055 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    disconnectAll(_arg055);
                    reply.writeNoException();
                    return true;
                case 56:
                    AttributionSource _arg056 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result5 = numHwTrackFiltersAvailable(_arg056);
                    reply.writeNoException();
                    reply.writeInt(_result5);
                    return true;
                case 57:
                    int _arg057 = data.readInt();
                    String _arg155 = data.readString();
                    int _arg244 = data.readInt();
                    int _arg327 = data.readInt();
                    int _arg418 = data.readInt();
                    int _arg512 = data.readInt();
                    int _arg67 = data.readInt();
                    AttributionSource _arg74 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    leSubrateRequest(_arg057, _arg155, _arg244, _arg327, _arg418, _arg512, _arg67, _arg74);
                    reply.writeNoException();
                    return true;
                case 58:
                    int _arg058 = data.readInt();
                    String _arg156 = data.readString();
                    int _arg245 = data.readInt();
                    AttributionSource _arg328 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    subrateModeRequest(_arg058, _arg156, _arg245, _arg328);
                    reply.writeNoException();
                    return true;
                case 59:
                    AttributionSource _arg059 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    List<DistanceMeasurementMethod> _result6 = getSupportedDistanceMeasurementMethods(_arg059);
                    reply.writeNoException();
                    reply.writeTypedList(_result6, 1);
                    return true;
                case 60:
                    ParcelUuid _arg060 = (ParcelUuid) data.readTypedObject(ParcelUuid.CREATOR);
                    DistanceMeasurementParams _arg157 = (DistanceMeasurementParams) data.readTypedObject(DistanceMeasurementParams.CREATOR);
                    IDistanceMeasurementCallback _arg246 = IDistanceMeasurementCallback.Stub.asInterface(data.readStrongBinder());
                    AttributionSource _arg329 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    startDistanceMeasurement(_arg060, _arg157, _arg246, _arg329);
                    reply.writeNoException();
                    return true;
                case 61:
                    ParcelUuid _arg061 = (ParcelUuid) data.readTypedObject(ParcelUuid.CREATOR);
                    BluetoothDevice _arg158 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    int _arg247 = data.readInt();
                    AttributionSource _arg330 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result7 = stopDistanceMeasurement(_arg061, _arg158, _arg247, _arg330);
                    reply.writeNoException();
                    reply.writeInt(_result7);
                    return true;
                case 62:
                    BluetoothDevice _arg062 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg159 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result8 = getChannelSoundingMaxSupportedSecurityLevel(_arg062, _arg159);
                    reply.writeNoException();
                    reply.writeInt(_result8);
                    return true;
                case 63:
                    AttributionSource _arg063 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result9 = getLocalChannelSoundingMaxSupportedSecurityLevel(_arg063);
                    reply.writeNoException();
                    reply.writeInt(_result9);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
        public static class Proxy implements IBluetoothGatt {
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

            @Override // android.bluetooth.IBluetoothGatt
            public List<BluetoothDevice> getDevicesMatchingConnectionStates(int[] states, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeIntArray(states);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    List<BluetoothDevice> _result = _reply.createTypedArrayList(BluetoothDevice.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void registerScanner(IScannerCallback callback, WorkSource workSource, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    _data.writeTypedObject(workSource, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void unregisterScanner(int scannerId, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(scannerId);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void startScan(int scannerId, ScanSettings settings, List<ScanFilter> filters, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(scannerId);
                    _data.writeTypedObject(settings, 0);
                    _data.writeTypedList(filters, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void startScanForIntent(PendingIntent intent, ScanSettings settings, List<ScanFilter> filters, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(intent, 0);
                    _data.writeTypedObject(settings, 0);
                    _data.writeTypedList(filters, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void stopScanForIntent(PendingIntent intent, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(intent, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void stopScan(int scannerId, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(scannerId);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void flushPendingBatchResults(int scannerId, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(scannerId);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void startAdvertisingSet(AdvertisingSetParameters parameters, AdvertiseData advertiseData, AdvertiseData scanResponse, PeriodicAdvertisingParameters periodicParameters, AdvertiseData periodicData, int duration, int maxExtAdvEvents, int gattServerIf, IAdvertisingSetCallback callback, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(parameters, 0);
                    _data.writeTypedObject(advertiseData, 0);
                    _data.writeTypedObject(scanResponse, 0);
                    _data.writeTypedObject(periodicParameters, 0);
                    _data.writeTypedObject(periodicData, 0);
                    _data.writeInt(duration);
                    _data.writeInt(maxExtAdvEvents);
                    _data.writeInt(gattServerIf);
                    _data.writeStrongInterface(callback);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void stopAdvertisingSet(IAdvertisingSetCallback callback, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void getOwnAddress(int advertiserId, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(advertiserId);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void enableAdvertisingSet(int advertiserId, boolean enable, int duration, int maxExtAdvEvents, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(advertiserId);
                    _data.writeBoolean(enable);
                    _data.writeInt(duration);
                    _data.writeInt(maxExtAdvEvents);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void setAdvertisingData(int advertiserId, AdvertiseData data, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(advertiserId);
                    _data.writeTypedObject(data, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void setScanResponseData(int advertiserId, AdvertiseData data, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(advertiserId);
                    _data.writeTypedObject(data, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void setAdvertisingParameters(int advertiserId, AdvertisingSetParameters parameters, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(advertiserId);
                    _data.writeTypedObject(parameters, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void setPeriodicAdvertisingParameters(int advertiserId, PeriodicAdvertisingParameters parameters, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(advertiserId);
                    _data.writeTypedObject(parameters, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void setPeriodicAdvertisingData(int advertiserId, AdvertiseData data, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(advertiserId);
                    _data.writeTypedObject(data, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void setPeriodicAdvertisingEnable(int advertiserId, boolean enable, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(advertiserId);
                    _data.writeBoolean(enable);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void registerSync(ScanResult scanResult, int skip, int timeout, IPeriodicAdvertisingCallback callback, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(scanResult, 0);
                    _data.writeInt(skip);
                    _data.writeInt(timeout);
                    _data.writeStrongInterface(callback);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void unregisterSync(IPeriodicAdvertisingCallback callback, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void transferSync(BluetoothDevice bda, int serviceData, int syncHandle, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(bda, 0);
                    _data.writeInt(serviceData);
                    _data.writeInt(syncHandle);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void transferSetInfo(BluetoothDevice bda, int serviceData, int advertisingHandle, IPeriodicAdvertisingCallback callback, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(bda, 0);
                    _data.writeInt(serviceData);
                    _data.writeInt(advertisingHandle);
                    _data.writeStrongInterface(callback);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(22, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void registerClient(ParcelUuid appId, IBluetoothGattCallback callback, boolean eatt_support, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(appId, 0);
                    _data.writeStrongInterface(callback);
                    _data.writeBoolean(eatt_support);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(23, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void unregisterClient(int clientIf, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(clientIf);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(24, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void clientConnect(int clientIf, String address, int addressType, boolean isDirect, int transport, boolean opportunistic, int phy, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(clientIf);
                    _data.writeString(address);
                    _data.writeInt(addressType);
                    _data.writeBoolean(isDirect);
                    _data.writeInt(transport);
                    _data.writeBoolean(opportunistic);
                    _data.writeInt(phy);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(25, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void clientDisconnect(int clientIf, String address, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(clientIf);
                    _data.writeString(address);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(26, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void clientSetPreferredPhy(int clientIf, String address, int txPhy, int rxPhy, int phyOptions, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(clientIf);
                    _data.writeString(address);
                    _data.writeInt(txPhy);
                    _data.writeInt(rxPhy);
                    _data.writeInt(phyOptions);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(27, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void clientReadPhy(int clientIf, String address, AttributionSource attributionSources) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(clientIf);
                    _data.writeString(address);
                    _data.writeTypedObject(attributionSources, 0);
                    this.mRemote.transact(28, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void refreshDevice(int clientIf, String address, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(clientIf);
                    _data.writeString(address);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(29, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void discoverServices(int clientIf, String address, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(clientIf);
                    _data.writeString(address);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(30, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void discoverServiceByUuid(int clientIf, String address, ParcelUuid uuid, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(clientIf);
                    _data.writeString(address);
                    _data.writeTypedObject(uuid, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(31, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void readCharacteristic(int clientIf, String address, int handle, int authReq, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(clientIf);
                    _data.writeString(address);
                    _data.writeInt(handle);
                    _data.writeInt(authReq);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(32, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void readUsingCharacteristicUuid(int clientIf, String address, ParcelUuid uuid, int startHandle, int endHandle, int authReq, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(clientIf);
                    _data.writeString(address);
                    _data.writeTypedObject(uuid, 0);
                    _data.writeInt(startHandle);
                    _data.writeInt(endHandle);
                    _data.writeInt(authReq);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(33, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public int writeCharacteristic(int clientIf, String address, int handle, int writeType, int authReq, byte[] value, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(clientIf);
                    _data.writeString(address);
                    _data.writeInt(handle);
                    _data.writeInt(writeType);
                    _data.writeInt(authReq);
                    _data.writeByteArray(value);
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

            @Override // android.bluetooth.IBluetoothGatt
            public void readDescriptor(int clientIf, String address, int handle, int authReq, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(clientIf);
                    _data.writeString(address);
                    _data.writeInt(handle);
                    _data.writeInt(authReq);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(35, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public int writeDescriptor(int clientIf, String address, int handle, int authReq, byte[] value, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(clientIf);
                    _data.writeString(address);
                    _data.writeInt(handle);
                    _data.writeInt(authReq);
                    _data.writeByteArray(value);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(36, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void registerForNotification(int clientIf, String address, int handle, boolean enable, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(clientIf);
                    _data.writeString(address);
                    _data.writeInt(handle);
                    _data.writeBoolean(enable);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(37, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void beginReliableWrite(int clientIf, String address, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(clientIf);
                    _data.writeString(address);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(38, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void endReliableWrite(int clientIf, String address, boolean execute, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(clientIf);
                    _data.writeString(address);
                    _data.writeBoolean(execute);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(39, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void readRemoteRssi(int clientIf, String address, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(clientIf);
                    _data.writeString(address);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(40, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void configureMTU(int clientIf, String address, int mtu, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(clientIf);
                    _data.writeString(address);
                    _data.writeInt(mtu);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(41, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void connectionParameterUpdate(int clientIf, String address, int connectionPriority, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(clientIf);
                    _data.writeString(address);
                    _data.writeInt(connectionPriority);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(42, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void leConnectionUpdate(int clientIf, String address, int minInterval, int maxInterval, int peripheralLatency, int supervisionTimeout, int minConnectionEventLen, int maxConnectionEventLen, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(clientIf);
                    _data.writeString(address);
                    _data.writeInt(minInterval);
                    _data.writeInt(maxInterval);
                    _data.writeInt(peripheralLatency);
                    _data.writeInt(supervisionTimeout);
                    _data.writeInt(minConnectionEventLen);
                    _data.writeInt(maxConnectionEventLen);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(43, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void registerServer(ParcelUuid appId, IBluetoothGattServerCallback callback, boolean eatt_support, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(appId, 0);
                    _data.writeStrongInterface(callback);
                    _data.writeBoolean(eatt_support);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(44, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void unregisterServer(int serverIf, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(serverIf);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(45, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void serverConnect(int serverIf, String address, int addressType, boolean isDirect, int transport, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(serverIf);
                    _data.writeString(address);
                    _data.writeInt(addressType);
                    _data.writeBoolean(isDirect);
                    _data.writeInt(transport);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(46, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void serverDisconnect(int serverIf, String address, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(serverIf);
                    _data.writeString(address);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(47, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void serverSetPreferredPhy(int clientIf, String address, int txPhy, int rxPhy, int phyOptions, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(clientIf);
                    _data.writeString(address);
                    _data.writeInt(txPhy);
                    _data.writeInt(rxPhy);
                    _data.writeInt(phyOptions);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(48, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void serverReadPhy(int clientIf, String address, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(clientIf);
                    _data.writeString(address);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(49, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void addService(int serverIf, BluetoothGattService service, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(serverIf);
                    _data.writeTypedObject(service, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(50, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void removeService(int serverIf, int handle, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(serverIf);
                    _data.writeInt(handle);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(51, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void clearServices(int serverIf, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(serverIf);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(52, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void sendResponse(int serverIf, String address, int requestId, int status, int offset, byte[] value, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(serverIf);
                    _data.writeString(address);
                    _data.writeInt(requestId);
                    _data.writeInt(status);
                    _data.writeInt(offset);
                    _data.writeByteArray(value);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(53, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public int sendNotification(int serverIf, String address, int handle, boolean confirm, byte[] value, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(serverIf);
                    _data.writeString(address);
                    _data.writeInt(handle);
                    _data.writeBoolean(confirm);
                    _data.writeByteArray(value);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(54, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void disconnectAll(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(55, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public int numHwTrackFiltersAvailable(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(56, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void leSubrateRequest(int clientIf, String address, int subrateMin, int subrateMax, int maxLatency, int contNumber, int supervisionTimeout, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(clientIf);
                    _data.writeString(address);
                    _data.writeInt(subrateMin);
                    _data.writeInt(subrateMax);
                    _data.writeInt(maxLatency);
                    _data.writeInt(contNumber);
                    _data.writeInt(supervisionTimeout);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(57, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void subrateModeRequest(int clientIf, String address, int subrateMode, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(clientIf);
                    _data.writeString(address);
                    _data.writeInt(subrateMode);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(58, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public List<DistanceMeasurementMethod> getSupportedDistanceMeasurementMethods(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(59, _data, _reply, 0);
                    _reply.readException();
                    List<DistanceMeasurementMethod> _result = _reply.createTypedArrayList(DistanceMeasurementMethod.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public void startDistanceMeasurement(ParcelUuid uuid, DistanceMeasurementParams params, IDistanceMeasurementCallback callback, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(uuid, 0);
                    _data.writeTypedObject(params, 0);
                    _data.writeStrongInterface(callback);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(60, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public int stopDistanceMeasurement(ParcelUuid uuid, BluetoothDevice device, int method, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(uuid, 0);
                    _data.writeTypedObject(device, 0);
                    _data.writeInt(method);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(61, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public int getChannelSoundingMaxSupportedSecurityLevel(BluetoothDevice remoteDevice, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(remoteDevice, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(62, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothGatt
            public int getLocalChannelSoundingMaxSupportedSecurityLevel(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(63, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 62;
        }
    }
}
