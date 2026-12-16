package android.bluetooth;

import android.bluetooth.IOplusBluetooth;
import android.bluetooth.IOplusBluetoothCallback;
import android.bluetooth.IOplusBluetoothOobDataCallback;
import android.bluetooth.le.IOplusChreScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanSettings;
import android.content.AttributionSource;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.oplus.bluetooth.OplusBluetoothQoSData;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.IntConsumer;
import java.util.stream.IntStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusBluetooth extends IInterface {
    public static final String DESCRIPTOR = "android.bluetooth.IOplusBluetooth";

    void addCarkit(BluetoothDevice bluetoothDevice, int i, int i2) throws RemoteException;

    boolean allowToEnableFddMode() throws RemoteException;

    void clearCommunicationDevice(int i, String str) throws RemoteException;

    boolean createBondOutOfBand(int i, BluetoothDevice bluetoothDevice, OplusBluetoothOobData oplusBluetoothOobData, OplusBluetoothOobData oplusBluetoothOobData2, AttributionSource attributionSource) throws RemoteException;

    void deinitChre(String str) throws RemoteException;

    void disableAutoConnectPolicy(BluetoothDevice bluetoothDevice) throws RemoteException;

    boolean disableBrOptimizeParams(String str, int i, int i2, boolean z, boolean z2) throws RemoteException;

    void enableAutoConnectPolicy(BluetoothDevice bluetoothDevice) throws RemoteException;

    boolean enableBrOptimizeParams(String str, int i, int i2, boolean z, int i3, boolean z2, int i4, int i5) throws RemoteException;

    void generateLocalOobData(int i, IOplusBluetoothOobDataCallback iOplusBluetoothOobDataCallback, AttributionSource attributionSource) throws RemoteException;

    int[] getBluetoothConnectedAppPID() throws RemoteException;

    int getBluetoothConnectionCount() throws RemoteException;

    Map<String, String> getBluetoothMonitorReport(int i, boolean z) throws RemoteException;

    int getBluetoothRecordConnectedType() throws RemoteException;

    int getConfigDelayReport(BluetoothDevice bluetoothDevice, String str) throws RemoteException;

    OplusBluetoothQoSData getLinkStatus() throws RemoteException;

    int getPageScanCfg() throws RemoteException;

    String getRandomAddress() throws RemoteException;

    int getRemoteClass(BluetoothDevice bluetoothDevice) throws RemoteException;

    int getRemoteDelayReport(BluetoothDevice bluetoothDevice) throws RemoteException;

    long getRemoteOplusFeatures(BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    int initChre(String str) throws RemoteException;

    boolean isAbsoluteVolumeOn(BluetoothDevice bluetoothDevice) throws RemoteException;

    boolean isBluetoothRecordConnected() throws RemoteException;

    boolean isBluetoothScoAvailableOffCall() throws RemoteException;

    boolean isCarkit(BluetoothDevice bluetoothDevice) throws RemoteException;

    int isCarkitExt(BluetoothDevice bluetoothDevice) throws RemoteException;

    boolean isPreferAbsoluteVolumeOff(BluetoothDevice bluetoothDevice) throws RemoteException;

    boolean isSupportAbsoluteVolume(BluetoothDevice bluetoothDevice) throws RemoteException;

    void onVoipCallStateChange(int i, String str) throws RemoteException;

    void oplusEnableVerboseLogging(boolean z) throws RemoteException;

    boolean oplusSetBTCTddMode(int i) throws RemoteException;

    void registerBluetoothCallback(IOplusBluetoothCallback iOplusBluetoothCallback) throws RemoteException;

    void rejectScoState(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, String str, boolean z7) throws RemoteException;

    void removeCarkit(BluetoothDevice bluetoothDevice) throws RemoteException;

    boolean setAbsoluteVolumeOn(BluetoothDevice bluetoothDevice, boolean z) throws RemoteException;

    boolean setApplicationBleScanMode(int i, String str, int i2) throws RemoteException;

    void setBLBlackOrWhiteList(List<String> list, int i, boolean z) throws RemoteException;

    boolean setBluetoothDeviceCod(BluetoothDevice bluetoothDevice, int i, AttributionSource attributionSource) throws RemoteException;

    void setCommunicationDevice(int i, String str, int i2) throws RemoteException;

    void setConfigDelayReport(BluetoothDevice bluetoothDevice, String str, int i) throws RemoteException;

    void setInsecureRfcommEnhanceMode(String str, String str2, int i, int i2) throws RemoteException;

    void setMode(int i, int i2, String str) throws RemoteException;

    boolean setPageScanCfg(int i) throws RemoteException;

    void setSpatialAudioState(String str, boolean z, AttributionSource attributionSource) throws RemoteException;

    void setSpeakerphoneOn(boolean z, int i, String str) throws RemoteException;

    void smartAudioEchoTest(int i, int i2, int i3, int i4) throws RemoteException;

    void startBluetoothSco(int i, String str) throws RemoteException;

    int startChreScan(String str, List<ScanFilter> list, byte[] bArr, ScanSettings scanSettings, int i, IOplusChreScanCallback iOplusChreScanCallback) throws RemoteException;

    void stopBluetoothSco(int i, String str) throws RemoteException;

    void stopChreScan(String str) throws RemoteException;

    void triggerFirmwareCrash(String str) throws RemoteException;

    void unRegisterBluetoothCallback(IOplusBluetoothCallback iOplusBluetoothCallback) throws RemoteException;

    boolean updateEirManufactureSpecificData(int i, int i2, String str) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements IOplusBluetooth {
        @Override // android.bluetooth.IOplusBluetooth
        public void setBLBlackOrWhiteList(List<String> addressList, int btCustomizeMode, boolean enable) throws RemoteException {
        }

        @Override // android.bluetooth.IOplusBluetooth
        public boolean isBluetoothScoAvailableOffCall() throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IOplusBluetooth
        public int getBluetoothConnectionCount() throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IOplusBluetooth
        public int[] getBluetoothConnectedAppPID() throws RemoteException {
            return null;
        }

        @Override // android.bluetooth.IOplusBluetooth
        public void enableAutoConnectPolicy(BluetoothDevice device) throws RemoteException {
        }

        @Override // android.bluetooth.IOplusBluetooth
        public void disableAutoConnectPolicy(BluetoothDevice device) throws RemoteException {
        }

        @Override // android.bluetooth.IOplusBluetooth
        public void triggerFirmwareCrash(String callingPackage) throws RemoteException {
        }

        @Override // android.bluetooth.IOplusBluetooth
        public void oplusEnableVerboseLogging(boolean verbose) throws RemoteException {
        }

        @Override // android.bluetooth.IOplusBluetooth
        public boolean isCarkit(BluetoothDevice device) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IOplusBluetooth
        public int isCarkitExt(BluetoothDevice device) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IOplusBluetooth
        public void addCarkit(BluetoothDevice device, int brand, int identifyType) throws RemoteException {
        }

        @Override // android.bluetooth.IOplusBluetooth
        public void removeCarkit(BluetoothDevice device) throws RemoteException {
        }

        @Override // android.bluetooth.IOplusBluetooth
        public Map<String, String> getBluetoothMonitorReport(int monitorId, boolean reset) throws RemoteException {
            return null;
        }

        @Override // android.bluetooth.IOplusBluetooth
        public void onVoipCallStateChange(int callState, String packageName) throws RemoteException {
        }

        @Override // android.bluetooth.IOplusBluetooth
        public void registerBluetoothCallback(IOplusBluetoothCallback iCallback) throws RemoteException {
        }

        @Override // android.bluetooth.IOplusBluetooth
        public void unRegisterBluetoothCallback(IOplusBluetoothCallback iCallback) throws RemoteException {
        }

        @Override // android.bluetooth.IOplusBluetooth
        public void setMode(int mode, int callingPid, String callingPackage) throws RemoteException {
        }

        @Override // android.bluetooth.IOplusBluetooth
        public int getBluetoothRecordConnectedType() throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IOplusBluetooth
        public boolean isBluetoothRecordConnected() throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IOplusBluetooth
        public void setSpeakerphoneOn(boolean on, int callingPid, String callingPackage) throws RemoteException {
        }

        @Override // android.bluetooth.IOplusBluetooth
        public void startBluetoothSco(int callingPid, String callingPackage) throws RemoteException {
        }

        @Override // android.bluetooth.IOplusBluetooth
        public void stopBluetoothSco(int callingPid, String callingPackage) throws RemoteException {
        }

        @Override // android.bluetooth.IOplusBluetooth
        public void setCommunicationDevice(int callingPid, String callingPackage, int deviceType) throws RemoteException {
        }

        @Override // android.bluetooth.IOplusBluetooth
        public void clearCommunicationDevice(int callingPid, String callingPackage) throws RemoteException {
        }

        @Override // android.bluetooth.IOplusBluetooth
        public String getRandomAddress() throws RemoteException {
            return null;
        }

        @Override // android.bluetooth.IOplusBluetooth
        public void rejectScoState(boolean scostate, boolean isforeground, boolean isSetMode, boolean isRecordingActive, boolean isPlaybackActive, boolean isPackageInFocus, String callingPackage, boolean detectResult) throws RemoteException {
        }

        @Override // android.bluetooth.IOplusBluetooth
        public boolean oplusSetBTCTddMode(int tddMode) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IOplusBluetooth
        public boolean allowToEnableFddMode() throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IOplusBluetooth
        public void setInsecureRfcommEnhanceMode(String address, String uuid, int port, int mode) throws RemoteException {
        }

        @Override // android.bluetooth.IOplusBluetooth
        public boolean createBondOutOfBand(int transport, BluetoothDevice device, OplusBluetoothOobData remoteP192Data, OplusBluetoothOobData remoteP256Data, AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IOplusBluetooth
        public void generateLocalOobData(int transport, IOplusBluetoothOobDataCallback callback, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IOplusBluetooth
        public boolean isSupportAbsoluteVolume(BluetoothDevice device) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IOplusBluetooth
        public boolean isAbsoluteVolumeOn(BluetoothDevice device) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IOplusBluetooth
        public boolean isPreferAbsoluteVolumeOff(BluetoothDevice device) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IOplusBluetooth
        public boolean setAbsoluteVolumeOn(BluetoothDevice device, boolean on) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IOplusBluetooth
        public OplusBluetoothQoSData getLinkStatus() throws RemoteException {
            return null;
        }

        @Override // android.bluetooth.IOplusBluetooth
        public boolean setApplicationBleScanMode(int appUid, String appName, int mode) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IOplusBluetooth
        public int getRemoteClass(BluetoothDevice device) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IOplusBluetooth
        public void setConfigDelayReport(BluetoothDevice device, String avPlayer, int delayReport) throws RemoteException {
        }

        @Override // android.bluetooth.IOplusBluetooth
        public int getRemoteDelayReport(BluetoothDevice device) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IOplusBluetooth
        public int getConfigDelayReport(BluetoothDevice device, String avPlayer) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IOplusBluetooth
        public void setSpatialAudioState(String deviceAddr, boolean spatialaudio, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IOplusBluetooth
        public long getRemoteOplusFeatures(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
            return 0L;
        }

        @Override // android.bluetooth.IOplusBluetooth
        public boolean setPageScanCfg(int interval) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IOplusBluetooth
        public int getPageScanCfg() throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IOplusBluetooth
        public boolean updateEirManufactureSpecificData(int featureId, int dataLength, String manufacSpecData) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IOplusBluetooth
        public boolean enableBrOptimizeParams(String btAddr, int btTransport, int featureID, boolean enableAutoFlush, int flushTimout, boolean enableLongDisMode, int transportRate, int maxPayload) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IOplusBluetooth
        public boolean disableBrOptimizeParams(String btAddr, int btTransport, int featureID, boolean enableAutoFlush, boolean enableLongDisMode) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IOplusBluetooth
        public void smartAudioEchoTest(int echo_cmd_id, int message_type, int echo_p1, int echo_p2) throws RemoteException {
        }

        @Override // android.bluetooth.IOplusBluetooth
        public boolean setBluetoothDeviceCod(BluetoothDevice device, int cod, AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IOplusBluetooth
        public int initChre(String appId) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IOplusBluetooth
        public void deinitChre(String appId) throws RemoteException {
        }

        @Override // android.bluetooth.IOplusBluetooth
        public int startChreScan(String appId, List<ScanFilter> hwFilters, byte[] oemData, ScanSettings settings, int cacheExpireMs, IOplusChreScanCallback callback) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IOplusBluetooth
        public void stopChreScan(String appId) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements IOplusBluetooth {
        static final int TRANSACTION_addCarkit = 11;
        static final int TRANSACTION_allowToEnableFddMode = 28;
        static final int TRANSACTION_clearCommunicationDevice = 24;
        static final int TRANSACTION_createBondOutOfBand = 30;
        static final int TRANSACTION_deinitChre = 52;
        static final int TRANSACTION_disableAutoConnectPolicy = 6;
        static final int TRANSACTION_disableBrOptimizeParams = 48;
        static final int TRANSACTION_enableAutoConnectPolicy = 5;
        static final int TRANSACTION_enableBrOptimizeParams = 47;
        static final int TRANSACTION_generateLocalOobData = 31;
        static final int TRANSACTION_getBluetoothConnectedAppPID = 4;
        static final int TRANSACTION_getBluetoothConnectionCount = 3;
        static final int TRANSACTION_getBluetoothMonitorReport = 13;
        static final int TRANSACTION_getBluetoothRecordConnectedType = 18;
        static final int TRANSACTION_getConfigDelayReport = 41;
        static final int TRANSACTION_getLinkStatus = 36;
        static final int TRANSACTION_getPageScanCfg = 45;
        static final int TRANSACTION_getRandomAddress = 25;
        static final int TRANSACTION_getRemoteClass = 38;
        static final int TRANSACTION_getRemoteDelayReport = 40;
        static final int TRANSACTION_getRemoteOplusFeatures = 43;
        static final int TRANSACTION_initChre = 51;
        static final int TRANSACTION_isAbsoluteVolumeOn = 33;
        static final int TRANSACTION_isBluetoothRecordConnected = 19;
        static final int TRANSACTION_isBluetoothScoAvailableOffCall = 2;
        static final int TRANSACTION_isCarkit = 9;
        static final int TRANSACTION_isCarkitExt = 10;
        static final int TRANSACTION_isPreferAbsoluteVolumeOff = 34;
        static final int TRANSACTION_isSupportAbsoluteVolume = 32;
        static final int TRANSACTION_onVoipCallStateChange = 14;
        static final int TRANSACTION_oplusEnableVerboseLogging = 8;
        static final int TRANSACTION_oplusSetBTCTddMode = 27;
        static final int TRANSACTION_registerBluetoothCallback = 15;
        static final int TRANSACTION_rejectScoState = 26;
        static final int TRANSACTION_removeCarkit = 12;
        static final int TRANSACTION_setAbsoluteVolumeOn = 35;
        static final int TRANSACTION_setApplicationBleScanMode = 37;
        static final int TRANSACTION_setBLBlackOrWhiteList = 1;
        static final int TRANSACTION_setBluetoothDeviceCod = 50;
        static final int TRANSACTION_setCommunicationDevice = 23;
        static final int TRANSACTION_setConfigDelayReport = 39;
        static final int TRANSACTION_setInsecureRfcommEnhanceMode = 29;
        static final int TRANSACTION_setMode = 17;
        static final int TRANSACTION_setPageScanCfg = 44;
        static final int TRANSACTION_setSpatialAudioState = 42;
        static final int TRANSACTION_setSpeakerphoneOn = 20;
        static final int TRANSACTION_smartAudioEchoTest = 49;
        static final int TRANSACTION_startBluetoothSco = 21;
        static final int TRANSACTION_startChreScan = 53;
        static final int TRANSACTION_stopBluetoothSco = 22;
        static final int TRANSACTION_stopChreScan = 54;
        static final int TRANSACTION_triggerFirmwareCrash = 7;
        static final int TRANSACTION_unRegisterBluetoothCallback = 16;
        static final int TRANSACTION_updateEirManufactureSpecificData = 46;

        public Stub() {
            attachInterface(this, IOplusBluetooth.DESCRIPTOR);
        }

        public static IOplusBluetooth asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IOplusBluetooth.DESCRIPTOR);
            if (iin != null && (iin instanceof IOplusBluetooth)) {
                return (IOplusBluetooth) iin;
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
                    return "setBLBlackOrWhiteList";
                case 2:
                    return "isBluetoothScoAvailableOffCall";
                case 3:
                    return "getBluetoothConnectionCount";
                case 4:
                    return "getBluetoothConnectedAppPID";
                case 5:
                    return "enableAutoConnectPolicy";
                case 6:
                    return "disableAutoConnectPolicy";
                case 7:
                    return "triggerFirmwareCrash";
                case 8:
                    return "oplusEnableVerboseLogging";
                case 9:
                    return "isCarkit";
                case 10:
                    return "isCarkitExt";
                case 11:
                    return "addCarkit";
                case 12:
                    return "removeCarkit";
                case 13:
                    return "getBluetoothMonitorReport";
                case 14:
                    return "onVoipCallStateChange";
                case 15:
                    return "registerBluetoothCallback";
                case 16:
                    return "unRegisterBluetoothCallback";
                case 17:
                    return "setMode";
                case 18:
                    return "getBluetoothRecordConnectedType";
                case 19:
                    return "isBluetoothRecordConnected";
                case 20:
                    return "setSpeakerphoneOn";
                case 21:
                    return "startBluetoothSco";
                case 22:
                    return "stopBluetoothSco";
                case 23:
                    return "setCommunicationDevice";
                case 24:
                    return "clearCommunicationDevice";
                case 25:
                    return "getRandomAddress";
                case 26:
                    return "rejectScoState";
                case 27:
                    return "oplusSetBTCTddMode";
                case 28:
                    return "allowToEnableFddMode";
                case 29:
                    return "setInsecureRfcommEnhanceMode";
                case 30:
                    return "createBondOutOfBand";
                case 31:
                    return "generateLocalOobData";
                case 32:
                    return "isSupportAbsoluteVolume";
                case 33:
                    return "isAbsoluteVolumeOn";
                case 34:
                    return "isPreferAbsoluteVolumeOff";
                case 35:
                    return "setAbsoluteVolumeOn";
                case 36:
                    return "getLinkStatus";
                case 37:
                    return "setApplicationBleScanMode";
                case 38:
                    return "getRemoteClass";
                case 39:
                    return "setConfigDelayReport";
                case 40:
                    return "getRemoteDelayReport";
                case 41:
                    return "getConfigDelayReport";
                case 42:
                    return "setSpatialAudioState";
                case 43:
                    return "getRemoteOplusFeatures";
                case 44:
                    return "setPageScanCfg";
                case 45:
                    return "getPageScanCfg";
                case 46:
                    return "updateEirManufactureSpecificData";
                case 47:
                    return "enableBrOptimizeParams";
                case 48:
                    return "disableBrOptimizeParams";
                case 49:
                    return "smartAudioEchoTest";
                case 50:
                    return "setBluetoothDeviceCod";
                case 51:
                    return "initChre";
                case 52:
                    return "deinitChre";
                case 53:
                    return "startChreScan";
                case 54:
                    return "stopChreScan";
                default:
                    return null;
            }
        }

        public String getTransactionName(int transactionCode) {
            return getDefaultTransactionName(transactionCode);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, final Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IOplusBluetooth.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IOplusBluetooth.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    List<String> _arg0 = data.createStringArrayList();
                    int _arg1 = data.readInt();
                    boolean _arg2 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setBLBlackOrWhiteList(_arg0, _arg1, _arg2);
                    return true;
                case 2:
                    boolean _result = isBluetoothScoAvailableOffCall();
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                case 3:
                    int _result2 = getBluetoothConnectionCount();
                    reply.writeNoException();
                    reply.writeInt(_result2);
                    return true;
                case 4:
                    int[] _result3 = getBluetoothConnectedAppPID();
                    reply.writeNoException();
                    reply.writeIntArray(_result3);
                    return true;
                case 5:
                    BluetoothDevice _arg02 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    data.enforceNoDataAvail();
                    enableAutoConnectPolicy(_arg02);
                    return true;
                case 6:
                    BluetoothDevice _arg03 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    data.enforceNoDataAvail();
                    disableAutoConnectPolicy(_arg03);
                    return true;
                case 7:
                    String _arg04 = data.readString();
                    data.enforceNoDataAvail();
                    triggerFirmwareCrash(_arg04);
                    return true;
                case 8:
                    boolean _arg05 = data.readBoolean();
                    data.enforceNoDataAvail();
                    oplusEnableVerboseLogging(_arg05);
                    return true;
                case 9:
                    BluetoothDevice _arg06 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result4 = isCarkit(_arg06);
                    reply.writeNoException();
                    reply.writeBoolean(_result4);
                    return true;
                case 10:
                    BluetoothDevice _arg07 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    data.enforceNoDataAvail();
                    int _result5 = isCarkitExt(_arg07);
                    reply.writeNoException();
                    reply.writeInt(_result5);
                    return true;
                case 11:
                    BluetoothDevice _arg08 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    int _arg12 = data.readInt();
                    int _arg22 = data.readInt();
                    data.enforceNoDataAvail();
                    addCarkit(_arg08, _arg12, _arg22);
                    return true;
                case 12:
                    BluetoothDevice _arg09 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    data.enforceNoDataAvail();
                    removeCarkit(_arg09);
                    return true;
                case 13:
                    int _arg010 = data.readInt();
                    boolean _arg13 = data.readBoolean();
                    data.enforceNoDataAvail();
                    Map<String, String> _result6 = getBluetoothMonitorReport(_arg010, _arg13);
                    reply.writeNoException();
                    if (_result6 == null) {
                        reply.writeInt(-1);
                    } else {
                        reply.writeInt(_result6.size());
                        _result6.forEach(new BiConsumer() { // from class: android.bluetooth.IOplusBluetooth$Stub$$ExternalSyntheticLambda0
                            @Override // java.util.function.BiConsumer
                            public final void accept(Object obj, Object obj2) {
                                IOplusBluetooth.Stub.lambda$onTransact$0(reply, (String) obj, (String) obj2);
                            }
                        });
                    }
                    return true;
                case 14:
                    int _arg011 = data.readInt();
                    String _arg14 = data.readString();
                    data.enforceNoDataAvail();
                    onVoipCallStateChange(_arg011, _arg14);
                    return true;
                case 15:
                    IOplusBluetoothCallback _arg012 = IOplusBluetoothCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerBluetoothCallback(_arg012);
                    return true;
                case 16:
                    IOplusBluetoothCallback _arg013 = IOplusBluetoothCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unRegisterBluetoothCallback(_arg013);
                    return true;
                case 17:
                    int _arg014 = data.readInt();
                    int _arg15 = data.readInt();
                    String _arg23 = data.readString();
                    data.enforceNoDataAvail();
                    setMode(_arg014, _arg15, _arg23);
                    return true;
                case 18:
                    int _result7 = getBluetoothRecordConnectedType();
                    reply.writeNoException();
                    reply.writeInt(_result7);
                    return true;
                case 19:
                    boolean _result8 = isBluetoothRecordConnected();
                    reply.writeNoException();
                    reply.writeBoolean(_result8);
                    return true;
                case 20:
                    boolean _arg015 = data.readBoolean();
                    int _arg16 = data.readInt();
                    String _arg24 = data.readString();
                    data.enforceNoDataAvail();
                    setSpeakerphoneOn(_arg015, _arg16, _arg24);
                    return true;
                case 21:
                    int _arg016 = data.readInt();
                    String _arg17 = data.readString();
                    data.enforceNoDataAvail();
                    startBluetoothSco(_arg016, _arg17);
                    return true;
                case 22:
                    int _arg017 = data.readInt();
                    String _arg18 = data.readString();
                    data.enforceNoDataAvail();
                    stopBluetoothSco(_arg017, _arg18);
                    return true;
                case 23:
                    int _arg018 = data.readInt();
                    String _arg19 = data.readString();
                    int _arg25 = data.readInt();
                    data.enforceNoDataAvail();
                    setCommunicationDevice(_arg018, _arg19, _arg25);
                    return true;
                case 24:
                    int _arg019 = data.readInt();
                    String _arg110 = data.readString();
                    data.enforceNoDataAvail();
                    clearCommunicationDevice(_arg019, _arg110);
                    return true;
                case 25:
                    String _result9 = getRandomAddress();
                    reply.writeNoException();
                    reply.writeString(_result9);
                    return true;
                case 26:
                    boolean _arg020 = data.readBoolean();
                    boolean _arg111 = data.readBoolean();
                    boolean _arg26 = data.readBoolean();
                    boolean _arg3 = data.readBoolean();
                    boolean _arg4 = data.readBoolean();
                    boolean _arg5 = data.readBoolean();
                    String _arg6 = data.readString();
                    boolean _arg7 = data.readBoolean();
                    data.enforceNoDataAvail();
                    rejectScoState(_arg020, _arg111, _arg26, _arg3, _arg4, _arg5, _arg6, _arg7);
                    return true;
                case 27:
                    int _arg021 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result10 = oplusSetBTCTddMode(_arg021);
                    reply.writeNoException();
                    reply.writeBoolean(_result10);
                    return true;
                case 28:
                    boolean _result11 = allowToEnableFddMode();
                    reply.writeNoException();
                    reply.writeBoolean(_result11);
                    return true;
                case 29:
                    String _arg022 = data.readString();
                    String _arg112 = data.readString();
                    int _arg27 = data.readInt();
                    int _arg32 = data.readInt();
                    data.enforceNoDataAvail();
                    setInsecureRfcommEnhanceMode(_arg022, _arg112, _arg27, _arg32);
                    return true;
                case 30:
                    int _arg023 = data.readInt();
                    BluetoothDevice _arg113 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    OplusBluetoothOobData _arg28 = (OplusBluetoothOobData) data.readTypedObject(OplusBluetoothOobData.CREATOR);
                    OplusBluetoothOobData _arg33 = (OplusBluetoothOobData) data.readTypedObject(OplusBluetoothOobData.CREATOR);
                    AttributionSource _arg42 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result12 = createBondOutOfBand(_arg023, _arg113, _arg28, _arg33, _arg42);
                    reply.writeNoException();
                    reply.writeBoolean(_result12);
                    return true;
                case 31:
                    int _arg024 = data.readInt();
                    IOplusBluetoothOobDataCallback _arg114 = IOplusBluetoothOobDataCallback.Stub.asInterface(data.readStrongBinder());
                    AttributionSource _arg29 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    generateLocalOobData(_arg024, _arg114, _arg29);
                    return true;
                case 32:
                    BluetoothDevice _arg025 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result13 = isSupportAbsoluteVolume(_arg025);
                    reply.writeNoException();
                    reply.writeBoolean(_result13);
                    return true;
                case 33:
                    BluetoothDevice _arg026 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result14 = isAbsoluteVolumeOn(_arg026);
                    reply.writeNoException();
                    reply.writeBoolean(_result14);
                    return true;
                case 34:
                    BluetoothDevice _arg027 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result15 = isPreferAbsoluteVolumeOff(_arg027);
                    reply.writeNoException();
                    reply.writeBoolean(_result15);
                    return true;
                case 35:
                    BluetoothDevice _arg028 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    boolean _arg115 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result16 = setAbsoluteVolumeOn(_arg028, _arg115);
                    reply.writeNoException();
                    reply.writeBoolean(_result16);
                    return true;
                case 36:
                    OplusBluetoothQoSData _result17 = getLinkStatus();
                    reply.writeNoException();
                    reply.writeTypedObject(_result17, 1);
                    return true;
                case 37:
                    int _arg029 = data.readInt();
                    String _arg116 = data.readString();
                    int _arg210 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result18 = setApplicationBleScanMode(_arg029, _arg116, _arg210);
                    reply.writeNoException();
                    reply.writeBoolean(_result18);
                    return true;
                case 38:
                    BluetoothDevice _arg030 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    data.enforceNoDataAvail();
                    int _result19 = getRemoteClass(_arg030);
                    reply.writeNoException();
                    reply.writeInt(_result19);
                    return true;
                case 39:
                    BluetoothDevice _arg031 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    String _arg117 = data.readString();
                    int _arg211 = data.readInt();
                    data.enforceNoDataAvail();
                    setConfigDelayReport(_arg031, _arg117, _arg211);
                    reply.writeNoException();
                    return true;
                case 40:
                    BluetoothDevice _arg032 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    data.enforceNoDataAvail();
                    int _result20 = getRemoteDelayReport(_arg032);
                    reply.writeNoException();
                    reply.writeInt(_result20);
                    return true;
                case 41:
                    BluetoothDevice _arg033 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    String _arg118 = data.readString();
                    data.enforceNoDataAvail();
                    int _result21 = getConfigDelayReport(_arg033, _arg118);
                    reply.writeNoException();
                    reply.writeInt(_result21);
                    return true;
                case 42:
                    String _arg034 = data.readString();
                    boolean _arg119 = data.readBoolean();
                    AttributionSource _arg212 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    setSpatialAudioState(_arg034, _arg119, _arg212);
                    return true;
                case 43:
                    BluetoothDevice _arg035 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg120 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    long _result22 = getRemoteOplusFeatures(_arg035, _arg120);
                    reply.writeNoException();
                    reply.writeLong(_result22);
                    return true;
                case 44:
                    int _arg036 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result23 = setPageScanCfg(_arg036);
                    reply.writeNoException();
                    reply.writeBoolean(_result23);
                    return true;
                case 45:
                    int _result24 = getPageScanCfg();
                    reply.writeNoException();
                    reply.writeInt(_result24);
                    return true;
                case 46:
                    int _arg037 = data.readInt();
                    int _arg121 = data.readInt();
                    String _arg213 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result25 = updateEirManufactureSpecificData(_arg037, _arg121, _arg213);
                    reply.writeNoException();
                    reply.writeBoolean(_result25);
                    return true;
                case 47:
                    String _arg038 = data.readString();
                    int _arg122 = data.readInt();
                    int _arg214 = data.readInt();
                    boolean _arg34 = data.readBoolean();
                    int _arg43 = data.readInt();
                    boolean _arg52 = data.readBoolean();
                    int _arg62 = data.readInt();
                    int _arg72 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result26 = enableBrOptimizeParams(_arg038, _arg122, _arg214, _arg34, _arg43, _arg52, _arg62, _arg72);
                    reply.writeNoException();
                    reply.writeBoolean(_result26);
                    return true;
                case 48:
                    String _arg039 = data.readString();
                    int _arg123 = data.readInt();
                    int _arg215 = data.readInt();
                    boolean _arg35 = data.readBoolean();
                    boolean _arg44 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result27 = disableBrOptimizeParams(_arg039, _arg123, _arg215, _arg35, _arg44);
                    reply.writeNoException();
                    reply.writeBoolean(_result27);
                    return true;
                case 49:
                    int _arg040 = data.readInt();
                    int _arg124 = data.readInt();
                    int _arg216 = data.readInt();
                    int _arg36 = data.readInt();
                    data.enforceNoDataAvail();
                    smartAudioEchoTest(_arg040, _arg124, _arg216, _arg36);
                    return true;
                case 50:
                    BluetoothDevice _arg041 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    int _arg125 = data.readInt();
                    AttributionSource _arg217 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result28 = setBluetoothDeviceCod(_arg041, _arg125, _arg217);
                    reply.writeNoException();
                    reply.writeBoolean(_result28);
                    return true;
                case 51:
                    String _arg042 = data.readString();
                    data.enforceNoDataAvail();
                    int _result29 = initChre(_arg042);
                    reply.writeNoException();
                    reply.writeInt(_result29);
                    return true;
                case 52:
                    String _arg043 = data.readString();
                    data.enforceNoDataAvail();
                    deinitChre(_arg043);
                    reply.writeNoException();
                    return true;
                case 53:
                    String _arg044 = data.readString();
                    List<ScanFilter> _arg126 = data.createTypedArrayList(ScanFilter.CREATOR);
                    byte[] _arg218 = data.createByteArray();
                    ScanSettings _arg37 = (ScanSettings) data.readTypedObject(ScanSettings.CREATOR);
                    int _arg45 = data.readInt();
                    IOplusChreScanCallback _arg53 = IOplusChreScanCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result30 = startChreScan(_arg044, _arg126, _arg218, _arg37, _arg45, _arg53);
                    reply.writeNoException();
                    reply.writeInt(_result30);
                    return true;
                case 54:
                    String _arg045 = data.readString();
                    data.enforceNoDataAvail();
                    stopChreScan(_arg045);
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

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IOplusBluetooth {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOplusBluetooth.DESCRIPTOR;
            }

            @Override // android.bluetooth.IOplusBluetooth
            public void setBLBlackOrWhiteList(List<String> addressList, int btCustomizeMode, boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeStringList(addressList);
                    _data.writeInt(btCustomizeMode);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public boolean isBluetoothScoAvailableOffCall() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public int getBluetoothConnectionCount() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public int[] getBluetoothConnectedAppPID() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public void enableAutoConnectPolicy(BluetoothDevice device) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    this.mRemote.transact(5, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public void disableAutoConnectPolicy(BluetoothDevice device) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    this.mRemote.transact(6, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public void triggerFirmwareCrash(String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(7, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public void oplusEnableVerboseLogging(boolean verbose) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeBoolean(verbose);
                    this.mRemote.transact(8, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public boolean isCarkit(BluetoothDevice device) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public int isCarkitExt(BluetoothDevice device) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public void addCarkit(BluetoothDevice device, int brand, int identifyType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeInt(brand);
                    _data.writeInt(identifyType);
                    this.mRemote.transact(11, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public void removeCarkit(BluetoothDevice device) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    this.mRemote.transact(12, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public Map<String, String> getBluetoothMonitorReport(int monitorId, boolean reset) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                final Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeInt(monitorId);
                    _data.writeBoolean(reset);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                    int N = _reply.readInt();
                    final Map<String, String> _result = N < 0 ? null : new HashMap<>();
                    IntStream.range(0, N).forEach(new IntConsumer() { // from class: android.bluetooth.IOplusBluetooth$Stub$Proxy$$ExternalSyntheticLambda0
                        @Override // java.util.function.IntConsumer
                        public final void accept(int i) {
                            IOplusBluetooth.Stub.Proxy.lambda$getBluetoothMonitorReport$0(_reply, _result, i);
                        }
                    });
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            public static /* synthetic */ void lambda$getBluetoothMonitorReport$0(Parcel _reply, Map _result, int i) {
                String k = _reply.readString();
                String v = _reply.readString();
                _result.put(k, v);
            }

            @Override // android.bluetooth.IOplusBluetooth
            public void onVoipCallStateChange(int callState, String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeInt(callState);
                    _data.writeString(packageName);
                    this.mRemote.transact(14, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public void registerBluetoothCallback(IOplusBluetoothCallback iCallback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeStrongInterface(iCallback);
                    this.mRemote.transact(15, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public void unRegisterBluetoothCallback(IOplusBluetoothCallback iCallback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeStrongInterface(iCallback);
                    this.mRemote.transact(16, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public void setMode(int mode, int callingPid, String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeInt(mode);
                    _data.writeInt(callingPid);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(17, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public int getBluetoothRecordConnectedType() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public boolean isBluetoothRecordConnected() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public void setSpeakerphoneOn(boolean on, int callingPid, String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeBoolean(on);
                    _data.writeInt(callingPid);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(20, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public void startBluetoothSco(int callingPid, String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeInt(callingPid);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(21, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public void stopBluetoothSco(int callingPid, String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeInt(callingPid);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(22, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public void setCommunicationDevice(int callingPid, String callingPackage, int deviceType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeInt(callingPid);
                    _data.writeString(callingPackage);
                    _data.writeInt(deviceType);
                    this.mRemote.transact(23, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public void clearCommunicationDevice(int callingPid, String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeInt(callingPid);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(24, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public String getRandomAddress() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    this.mRemote.transact(25, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public void rejectScoState(boolean scostate, boolean isforeground, boolean isSetMode, boolean isRecordingActive, boolean isPlaybackActive, boolean isPackageInFocus, String callingPackage, boolean detectResult) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeBoolean(scostate);
                    _data.writeBoolean(isforeground);
                    _data.writeBoolean(isSetMode);
                    _data.writeBoolean(isRecordingActive);
                    _data.writeBoolean(isPlaybackActive);
                    _data.writeBoolean(isPackageInFocus);
                    _data.writeString(callingPackage);
                    _data.writeBoolean(detectResult);
                    this.mRemote.transact(26, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public boolean oplusSetBTCTddMode(int tddMode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeInt(tddMode);
                    this.mRemote.transact(27, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public boolean allowToEnableFddMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    this.mRemote.transact(28, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public void setInsecureRfcommEnhanceMode(String address, String uuid, int port, int mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeString(address);
                    _data.writeString(uuid);
                    _data.writeInt(port);
                    _data.writeInt(mode);
                    this.mRemote.transact(29, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public boolean createBondOutOfBand(int transport, BluetoothDevice device, OplusBluetoothOobData remoteP192Data, OplusBluetoothOobData remoteP256Data, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeInt(transport);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(remoteP192Data, 0);
                    _data.writeTypedObject(remoteP256Data, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(30, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public void generateLocalOobData(int transport, IOplusBluetoothOobDataCallback callback, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeInt(transport);
                    _data.writeStrongInterface(callback);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(31, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public boolean isSupportAbsoluteVolume(BluetoothDevice device) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    this.mRemote.transact(32, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public boolean isAbsoluteVolumeOn(BluetoothDevice device) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    this.mRemote.transact(33, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public boolean isPreferAbsoluteVolumeOff(BluetoothDevice device) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    this.mRemote.transact(34, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public boolean setAbsoluteVolumeOn(BluetoothDevice device, boolean on) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeBoolean(on);
                    this.mRemote.transact(35, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public OplusBluetoothQoSData getLinkStatus() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    this.mRemote.transact(36, _data, _reply, 0);
                    _reply.readException();
                    OplusBluetoothQoSData _result = (OplusBluetoothQoSData) _reply.readTypedObject(OplusBluetoothQoSData.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public boolean setApplicationBleScanMode(int appUid, String appName, int mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeInt(appUid);
                    _data.writeString(appName);
                    _data.writeInt(mode);
                    this.mRemote.transact(37, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public int getRemoteClass(BluetoothDevice device) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    this.mRemote.transact(38, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public void setConfigDelayReport(BluetoothDevice device, String avPlayer, int delayReport) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeString(avPlayer);
                    _data.writeInt(delayReport);
                    this.mRemote.transact(39, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public int getRemoteDelayReport(BluetoothDevice device) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    this.mRemote.transact(40, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public int getConfigDelayReport(BluetoothDevice device, String avPlayer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeString(avPlayer);
                    this.mRemote.transact(41, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public void setSpatialAudioState(String deviceAddr, boolean spatialaudio, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeString(deviceAddr);
                    _data.writeBoolean(spatialaudio);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(42, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public long getRemoteOplusFeatures(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(43, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public boolean setPageScanCfg(int interval) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeInt(interval);
                    this.mRemote.transact(44, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public int getPageScanCfg() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    this.mRemote.transact(45, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public boolean updateEirManufactureSpecificData(int featureId, int dataLength, String manufacSpecData) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeInt(featureId);
                    _data.writeInt(dataLength);
                    _data.writeString(manufacSpecData);
                    this.mRemote.transact(46, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public boolean enableBrOptimizeParams(String btAddr, int btTransport, int featureID, boolean enableAutoFlush, int flushTimout, boolean enableLongDisMode, int transportRate, int maxPayload) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeString(btAddr);
                    _data.writeInt(btTransport);
                    _data.writeInt(featureID);
                    _data.writeBoolean(enableAutoFlush);
                    _data.writeInt(flushTimout);
                    _data.writeBoolean(enableLongDisMode);
                    _data.writeInt(transportRate);
                    _data.writeInt(maxPayload);
                    this.mRemote.transact(47, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public boolean disableBrOptimizeParams(String btAddr, int btTransport, int featureID, boolean enableAutoFlush, boolean enableLongDisMode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeString(btAddr);
                    _data.writeInt(btTransport);
                    _data.writeInt(featureID);
                    _data.writeBoolean(enableAutoFlush);
                    _data.writeBoolean(enableLongDisMode);
                    this.mRemote.transact(48, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public void smartAudioEchoTest(int echo_cmd_id, int message_type, int echo_p1, int echo_p2) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeInt(echo_cmd_id);
                    _data.writeInt(message_type);
                    _data.writeInt(echo_p1);
                    _data.writeInt(echo_p2);
                    this.mRemote.transact(49, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public boolean setBluetoothDeviceCod(BluetoothDevice device, int cod, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeInt(cod);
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

            @Override // android.bluetooth.IOplusBluetooth
            public int initChre(String appId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeString(appId);
                    this.mRemote.transact(51, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public void deinitChre(String appId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeString(appId);
                    this.mRemote.transact(52, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public int startChreScan(String appId, List<ScanFilter> hwFilters, byte[] oemData, ScanSettings settings, int cacheExpireMs, IOplusChreScanCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeString(appId);
                    _data.writeTypedList(hwFilters, 0);
                    _data.writeByteArray(oemData);
                    _data.writeTypedObject(settings, 0);
                    _data.writeInt(cacheExpireMs);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(53, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IOplusBluetooth
            public void stopChreScan(String appId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBluetooth.DESCRIPTOR);
                    _data.writeString(appId);
                    this.mRemote.transact(54, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 53;
        }
    }
}
