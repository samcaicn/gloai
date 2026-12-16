package android.bluetooth;

import android.bluetooth.IOplusBluetoothOobDataCallback;
import android.bluetooth.le.AdvertiseCallback;
import android.bluetooth.le.AdvertiseData;
import android.bluetooth.le.AdvertiseSettings;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanSettings;
import android.content.AttributionSource;
import android.content.Context;
import android.os.SystemProperties;
import android.util.Log;
import com.oplus.bluetooth.OplusBluetoothQoSData;
import java.io.IOException;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public final class OplusBluetoothAdapter {
    public static final String ACTION_BLUETOOTH_CHANNEL_STATE = "com.oplus.bluetooth.a2dp.path";
    public static final int APP_SCAN_RESUME_MODE = 2;
    public static final int APP_SCAN_SUSPEND_MODE = 1;
    public static final int CARKIT_IDENTIFICATION_BY_BT_FEATURE = 1;
    public static final int CARKIT_IDENTIFICATION_BY_BT_WHITELIST = 2;
    public static final int CARKIT_IDENTIFICATION_BY_CARPLUS_PROTOCAL = 3;
    public static final int CARKIT_IDENTIFICATION_BY_CARPLUS_WHITELIST = 4;
    public static final int CARKIT_IDENTIFICATION_NOT_CAKIT = 0;
    public static final int CHRE_BLE_ALREADY = 2;
    public static final int CHRE_BLE_FAILED = -1;
    public static final int CHRE_BLE_SUCCESS = 0;
    public static final int CHRE_BLE_UNSUPPORTED = 1;
    public static final long FEATURE_CALL_SWITCH_DURING_CALL = 1;
    public static final int PATH_EAR = 0;
    public static final int PATH_MQBT = 1;
    public static final String TAG = "OplusBluetoothAdapter";
    public static final int TYPE_BLUEOOTH_RECORD_DUAL_EAR_DUAL_CHANNEL = 1;
    public static final int TYPE_BLUEOOTH_RECORD_DUAL_EAR_FOUR_CHANNEL = 2;
    public static final int TYPE_BLUEOOTH_RECORD_NOT_CONNECTED = 0;
    private static OplusBluetoothAdapter sAdapter;

    public static synchronized OplusBluetoothAdapter getOplusBluetoothAdapter() {
        OplusBluetoothAdapter oplusBluetoothAdapter;
        synchronized (OplusBluetoothAdapter.class) {
            if (sAdapter == null) {
                sAdapter = new OplusBluetoothAdapter();
            }
            oplusBluetoothAdapter = sAdapter;
        }
        return oplusBluetoothAdapter;
    }

    public void oplusEnableAutoConnectPolicy(BluetoothDevice device) {
        BluetoothAdapterExtImpl bluetoothAdapterExtImp = BluetoothAdapterExtImpl.getInstance();
        if (bluetoothAdapterExtImp != null) {
            bluetoothAdapterExtImp.enableAutoConnectPolicy(device);
        }
    }

    public boolean setPageScanInterval(int interval) {
        BluetoothAdapterExtImpl bluetoothAdapterExtImp = BluetoothAdapterExtImpl.getInstance();
        if (bluetoothAdapterExtImp != null) {
            return bluetoothAdapterExtImp.setPageScanCfg(interval);
        }
        return false;
    }

    public int getPageScanInterval() {
        BluetoothAdapterExtImpl bluetoothAdapterExtImp = BluetoothAdapterExtImpl.getInstance();
        if (bluetoothAdapterExtImp != null) {
            return bluetoothAdapterExtImp.getPageScanCfg();
        }
        return 0;
    }

    public void oplusDisableAutoConnectPolicy(BluetoothDevice device) {
        BluetoothAdapterExtImpl bluetoothAdapterExtImp = BluetoothAdapterExtImpl.getInstance();
        if (bluetoothAdapterExtImp != null) {
            bluetoothAdapterExtImp.disableAutoConnectPolicy(device);
        }
    }

    public boolean registerOplusBluetoothRssiDetectCallback(OplusBluetoothRssiDetectCallback callback) {
        if (callback == null) {
            Log.w(TAG, "callback null!");
            return false;
        }
        BluetoothAdapterExtImpl bluetoothAdapterExtImp = BluetoothAdapterExtImpl.getInstance();
        if (bluetoothAdapterExtImp == null) {
            return false;
        }
        return bluetoothAdapterExtImp.registerBluetoothRssiDetectCallback(callback);
    }

    public boolean unregisterOplusBluetoothRssiDetectCallback(OplusBluetoothRssiDetectCallback callback) {
        if (callback == null) {
            Log.w(TAG, "callback null!");
            return false;
        }
        BluetoothAdapterExtImpl bluetoothAdapterExtImp = BluetoothAdapterExtImpl.getInstance();
        if (bluetoothAdapterExtImp != null) {
            return bluetoothAdapterExtImp.unregisterBluetoothRssiDetectCallback(callback);
        }
        Log.w(TAG, "bluetoothAdapterExtImp null!");
        return false;
    }

    public boolean registerFilteredBluetoothRssiDetectCallback(OplusBluetoothRssiDetectCallback callback, List<ScanFilter> filters) {
        if (callback == null || filters == null || filters.size() == 0) {
            Log.w(TAG, "callback or filters null!");
            return false;
        }
        BluetoothAdapterExtImpl bluetoothAdapterExtImp = BluetoothAdapterExtImpl.getInstance();
        if (bluetoothAdapterExtImp == null) {
            return false;
        }
        return bluetoothAdapterExtImp.registerFilteredBluetoothRssiDetectCallback(callback, filters);
    }

    public int getBluetoothConnectionCount() {
        BluetoothAdapterExtImpl bluetoothAdapterExtImp = BluetoothAdapterExtImpl.getInstance();
        if (bluetoothAdapterExtImp == null) {
            return 0;
        }
        return bluetoothAdapterExtImp.getBluetoothConnectionCount();
    }

    public int[] getBluetoothConnectedAppPID() {
        BluetoothAdapterExtImpl bluetoothAdapterExtImp = BluetoothAdapterExtImpl.getInstance();
        if (bluetoothAdapterExtImp != null) {
            return bluetoothAdapterExtImp.getBluetoothConnectedAppPID();
        }
        return new int[0];
    }

    public int getBluetoothRecordConnectedType() {
        BluetoothAdapterExtImpl bluetoothAdapterExtImp = BluetoothAdapterExtImpl.getInstance();
        if (bluetoothAdapterExtImp != null) {
            return bluetoothAdapterExtImp.getBluetoothRecordConnectedType();
        }
        return 0;
    }

    public boolean isBluetoothRecordConnected() {
        BluetoothAdapterExtImpl bluetoothAdapterExtImp = BluetoothAdapterExtImpl.getInstance();
        if (bluetoothAdapterExtImp != null) {
            return bluetoothAdapterExtImp.isBluetoothRecordConnected();
        }
        return false;
    }

    public void startSenselessConnectionLeAdvertising(AdvertiseSettings settings, AdvertiseData advertiseData, AdvertiseData scanResponse, AdvertiseCallback appCallback) {
        BluetoothAdapterExtImpl bluetoothAdapterExtImp = BluetoothAdapterExtImpl.getInstance();
        if (bluetoothAdapterExtImp != null) {
            bluetoothAdapterExtImp.senselessConnectionStartLeAdvertising(settings, advertiseData, scanResponse, appCallback);
        } else if (appCallback != null) {
            appCallback.onStartFailure(4);
        }
    }

    public void startSenselessConnectionLeScan(List<ScanFilter> filters, ScanSettings settings, ScanCallback callback) {
        BluetoothAdapterExtImpl bluetoothAdapterExtImp = BluetoothAdapterExtImpl.getInstance();
        if (bluetoothAdapterExtImp != null) {
            bluetoothAdapterExtImp.senselessConnectionStartLeScan(filters, settings, callback);
        } else if (callback != null) {
            callback.onScanFailed(3);
        }
    }

    public boolean isHDTSupported(BluetoothDevice device) {
        BluetoothAdapterExtImpl bluetoothAdapterExtImp = BluetoothAdapterExtImpl.getInstance();
        if (bluetoothAdapterExtImp != null) {
            return bluetoothAdapterExtImp.isHDTSupported(device);
        }
        Log.w(TAG, "bluetoothAdapterExtImp null in isHDTSupported!");
        return false;
    }

    public int getA2dpTransmissionPath() {
        BluetoothAdapterExtImpl bluetoothAdapterExtImp = BluetoothAdapterExtImpl.getInstance();
        if (bluetoothAdapterExtImp != null) {
            return bluetoothAdapterExtImp.getA2dpTransmissionPath();
        }
        Log.w(TAG, "bluetoothAdapterExtImp null in getA2dpTransmissionPath!");
        return 1;
    }

    public void setHDTEnable(boolean enable) {
        BluetoothAdapterExtImpl bluetoothAdapterExtImp = BluetoothAdapterExtImpl.getInstance();
        if (bluetoothAdapterExtImp != null) {
            bluetoothAdapterExtImp.setHDTEnable(enable);
        } else {
            Log.w(TAG, "bluetoothAdapterExtImp null in setHDTEnable!");
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private class WrappedOobDataCallback extends IOplusBluetoothOobDataCallback.Stub {
        private final OplusOobDataCallback mCallback;
        private final Executor mExecutor;

        WrappedOobDataCallback(OplusOobDataCallback callback, Executor executor) {
            this.mCallback = callback;
            this.mExecutor = executor;
        }

        @Override // android.bluetooth.IOplusBluetoothOobDataCallback
        public void onOobData(final int transport, final OplusBluetoothOobData oobData) {
            this.mExecutor.execute(new Runnable() { // from class: android.bluetooth.OplusBluetoothAdapter.WrappedOobDataCallback.1
                @Override // java.lang.Runnable
                public void run() {
                    WrappedOobDataCallback.this.mCallback.onOobData(transport, oobData);
                }
            });
        }

        @Override // android.bluetooth.IOplusBluetoothOobDataCallback
        public void onError(final int errorCode) {
            this.mExecutor.execute(new Runnable() { // from class: android.bluetooth.OplusBluetoothAdapter.WrappedOobDataCallback.2
                @Override // java.lang.Runnable
                public void run() {
                    WrappedOobDataCallback.this.mCallback.onError(errorCode);
                }
            });
        }
    }

    public void generateLocalOobData(int transport, Executor executor, OplusOobDataCallback callback) {
        if (transport != 1 && transport != 2) {
            throw new IllegalArgumentException("Invalid transport '" + transport + "'!");
        }
        if (!BluetoothAdapter.getDefaultAdapter().isEnabled()) {
            Log.w(TAG, "generateLocalOobData(): Adapter isn't enabled!");
            callback.onError(1);
            return;
        }
        BluetoothAdapterExtImpl bluetoothAdapterExtImp = BluetoothAdapterExtImpl.getInstance();
        if (bluetoothAdapterExtImp != null) {
            bluetoothAdapterExtImp.generateLocalOobData(transport, new WrappedOobDataCallback(callback, executor), AttributionSource.myAttributionSource());
        } else if (callback != null) {
            callback.onError(1);
        }
    }

    public void sendDataToController(byte[] data) {
        BluetoothAdapterExtImpl bluetoothAdapterExtImp = BluetoothAdapterExtImpl.getInstance();
        if (bluetoothAdapterExtImp != null) {
            bluetoothAdapterExtImp.sendDataToController(data);
        } else {
            Log.w(TAG, "bluetoothAdapterExtImp null in sendDataToController!");
        }
    }

    public OplusBluetoothQoSData getLinkStatus() {
        BluetoothAdapterExtImpl bluetoothAdapterExtImp = BluetoothAdapterExtImpl.getInstance();
        if (bluetoothAdapterExtImp != null) {
            return bluetoothAdapterExtImp.getLinkStatus();
        }
        Log.w(TAG, "bluetoothAdapterExtImp null in getLinkStatus!");
        return null;
    }

    public void setSpatialAudioState(String deviceAddr, boolean spatialaudio) {
        BluetoothAdapterExtImpl bluetoothAdapterExtImp = BluetoothAdapterExtImpl.getInstance();
        if (bluetoothAdapterExtImp != null) {
            bluetoothAdapterExtImp.setSpatialAudioState(deviceAddr, spatialaudio, AttributionSource.myAttributionSource());
        } else {
            Log.w(TAG, "bluetoothAdapterExtImp null in setSpatialAudioState!");
        }
    }

    public boolean setApplicationBleScanMode(int appUid, String appName, int mode) {
        BluetoothAdapterExtImpl bluetoothAdapterExtImp = BluetoothAdapterExtImpl.getInstance();
        if (bluetoothAdapterExtImp != null) {
            return bluetoothAdapterExtImp.setApplicationBleScanMode(appUid, appName, mode);
        }
        Log.w(TAG, "setApplicationBleScanMode null!");
        return false;
    }

    public boolean isCallSwitchSupported(BluetoothDevice device) {
        BluetoothAdapterExtImpl bluetoothAdapterExtImp = BluetoothAdapterExtImpl.getInstance();
        if (bluetoothAdapterExtImp != null) {
            return bluetoothAdapterExtImp.isCallSwitchSupported(device, AttributionSource.myAttributionSource());
        }
        Log.w(TAG, "isCallSwitchSupported null!");
        return false;
    }

    public BluetoothServerSocket listenUsingInsecureRfcommWithServiceRecord(String name, UUID uuid) throws IOException {
        BluetoothServerSocket socket = BluetoothAdapter.getDefaultAdapter().listenUsingInsecureRfcommWithServiceRecord(name, uuid);
        socket.setChannel(socket.mSocket.getPort());
        return socket;
    }

    public int isCarkit(BluetoothDevice device) {
        BluetoothAdapterExtImpl bluetoothAdapterExtImp = BluetoothAdapterExtImpl.getInstance();
        if (bluetoothAdapterExtImp != null) {
            return bluetoothAdapterExtImp.isCarkitExt(device);
        }
        Log.w(TAG, "bluetoothAdapterExtImp null in isCarkit!");
        return 0;
    }

    public void addCarkit(BluetoothDevice device, int brand, int identifyType) {
        BluetoothAdapterExtImpl bluetoothAdapterExtImp = BluetoothAdapterExtImpl.getInstance();
        if (bluetoothAdapterExtImp != null) {
            bluetoothAdapterExtImp.addCarkit(device, brand, identifyType);
        } else {
            Log.w(TAG, "bluetoothAdapterExtImp null in addCarkit!");
        }
    }

    public synchronized int initChre(Context context) {
        if (isChreBleScanFeatureRusOff()) {
            Log.e(TAG, "ChreBleScan feature is off");
            return 1;
        }
        if (context == null) {
            Log.e(TAG, "context cannot be null");
            return -1;
        }
        String name = context.getPackageName();
        BluetoothAdapterExtImpl bluetoothAdapterExtImp = BluetoothAdapterExtImpl.getInstance();
        if (bluetoothAdapterExtImp == null) {
            return -1;
        }
        return bluetoothAdapterExtImp.initChre(name);
    }

    public synchronized void deinitChre(Context context) {
        if (isChreBleScanFeatureRusOff()) {
            Log.e(TAG, "ChreBleScan feature is off");
            return;
        }
        if (context == null) {
            Log.e(TAG, "context cannot be null");
            return;
        }
        String name = context.getPackageName();
        BluetoothAdapterExtImpl bluetoothAdapterExtImp = BluetoothAdapterExtImpl.getInstance();
        if (bluetoothAdapterExtImp != null) {
            bluetoothAdapterExtImp.deinitChre(name);
        }
    }

    public synchronized int startChreScan(Context context, List<ScanFilter> hwFilters, byte[] oemData, ScanSettings settings, int cacheExpireMs, ScanCallback callback) {
        if (isChreBleScanFeatureRusOff()) {
            Log.e(TAG, "ChreBleScan feature is off");
            return 1;
        }
        if (context == null) {
            Log.e(TAG, "context cannot be null");
            return -1;
        }
        String name = context.getPackageName();
        BluetoothAdapterExtImpl bluetoothAdapterExtImp = BluetoothAdapterExtImpl.getInstance();
        if (bluetoothAdapterExtImp == null) {
            return -1;
        }
        return bluetoothAdapterExtImp.startChreScan(name, hwFilters, oemData, settings, cacheExpireMs, callback);
    }

    public synchronized void stopChreScan(Context context) {
        if (isChreBleScanFeatureRusOff()) {
            Log.e(TAG, "ChreBleScan feature is off");
            return;
        }
        if (context == null) {
            Log.e(TAG, "context cannot be null");
            return;
        }
        String name = context.getPackageName();
        BluetoothAdapterExtImpl bluetoothAdapterExtImp = BluetoothAdapterExtImpl.getInstance();
        if (bluetoothAdapterExtImp != null) {
            bluetoothAdapterExtImp.stopChreScan(name);
        }
    }

    private boolean isChreBleScanFeatureRusOff() {
        return !SystemProperties.getBoolean("persist.sys.oplus.bt.chre_ble_scan", false);
    }
}
