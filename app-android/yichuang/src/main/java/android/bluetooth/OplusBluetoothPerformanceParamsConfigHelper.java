package android.bluetooth;

import android.util.Log;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusBluetoothPerformanceParamsConfigHelper {
    private static final String TAG = "OplusBluetoothPerformanceParamsConfigHelper";
    private static OplusBluetoothPerformanceParamsConfigHelper sInstance;
    private int MIN_DEFAULT_EIRMANUFACTURE_SPECIFIC_LENGTH = 0;
    private int MAX_DEFAULT_EIRMANUFACTURE_SPECIFIC_LENGTH = 136;
    private int MIN_DEFAULT_AUTOFLUSH_TIMEOUT = 500;
    private int MIN_DEFAULT_CODE_RATE = 0;
    private int MAX_DEFAULT_CODE_RATE = 1306;
    private int MIN_DEFAULT_PAYLOAD = 0;
    private int MAX_DEFAULT_PAYLOAD = 1021;
    private int MIN_DEFAULT_FEATURE_ID = 0;
    private int MAX_DEFAULT_FEATURE_ID = 255;
    private BluetoothAdapterExtImpl mBluetoothAdapterExtImpl = BluetoothAdapterExtImpl.getInstance();

    public static synchronized OplusBluetoothPerformanceParamsConfigHelper getInstance() {
        OplusBluetoothPerformanceParamsConfigHelper oplusBluetoothPerformanceParamsConfigHelper;
        synchronized (OplusBluetoothPerformanceParamsConfigHelper.class) {
            if (sInstance == null) {
                sInstance = new OplusBluetoothPerformanceParamsConfigHelper();
            }
            oplusBluetoothPerformanceParamsConfigHelper = sInstance;
        }
        return oplusBluetoothPerformanceParamsConfigHelper;
    }

    public boolean updateEirManufactureSpecificData(int featureId, int dataLength, String manufacSpecData) {
        if (this.mBluetoothAdapterExtImpl == null) {
            Log.e(TAG, "mBluetoothAdapterExtImpl get null");
            return false;
        }
        if (featureId < this.MIN_DEFAULT_FEATURE_ID || featureId > this.MAX_DEFAULT_FEATURE_ID) {
            Log.e(TAG, "The featureid is invalid");
            return false;
        }
        if (dataLength > this.MAX_DEFAULT_EIRMANUFACTURE_SPECIFIC_LENGTH || dataLength < this.MIN_DEFAULT_EIRMANUFACTURE_SPECIFIC_LENGTH) {
            Log.e(TAG, "The dataLength is too loong more than maxDefaultEirDataLength or dataLength is invalid");
            return false;
        }
        if (dataLength != manufacSpecData.length()) {
            Log.e(TAG, "The dataLength is not match with manufacSpecData.length()");
            return false;
        }
        return this.mBluetoothAdapterExtImpl.updateEirManufactureSpecificData(featureId, dataLength, manufacSpecData);
    }

    public boolean enableBrOptimizeParams(String btAddr, int btTransport, int featureId, boolean enableAutoFlush, int flushTimout, boolean enableLongDisMode, int transportRate, int maxPayload) {
        if (this.mBluetoothAdapterExtImpl == null) {
            Log.e(TAG, "mBluetoothAdapterExtImpl get null");
            return false;
        }
        if (!btAddr.isEmpty() && featureId >= this.MIN_DEFAULT_FEATURE_ID) {
            if (featureId <= this.MAX_DEFAULT_FEATURE_ID) {
                if (flushTimout < this.MIN_DEFAULT_AUTOFLUSH_TIMEOUT) {
                    Log.e(TAG, "enableBrOptimizeParams enableAutoFlush is true,but the flushtimeout is smaller than 500ms");
                    return false;
                }
                if (transportRate < this.MIN_DEFAULT_CODE_RATE || transportRate > this.MAX_DEFAULT_PAYLOAD || maxPayload > this.MAX_DEFAULT_PAYLOAD || maxPayload < this.MIN_DEFAULT_PAYLOAD) {
                    Log.e(TAG, "enableBrOptimizeParams enableLongDisMode,but the transportRate or maxPayload is invalid");
                    Log.e(TAG, "enableBrOptimizeParams enableLongDisMode,the transportRate is 10 ~ 120 ms,the payload is 0~1021 bytes");
                    return false;
                }
                return this.mBluetoothAdapterExtImpl.enableBrOptimizeParams(btAddr, btTransport, featureId, enableAutoFlush, flushTimout, enableLongDisMode, transportRate, maxPayload);
            }
        }
        Log.e(TAG, "enableBrOptimizeParams the addr is empty or featureId is invalid");
        return false;
    }

    public boolean disableBrOptimizeParams(String btAddr, int btTransport, int featureId, boolean enableAutoFlush, boolean enableLongDisMode) {
        if (this.mBluetoothAdapterExtImpl == null) {
            Log.e(TAG, "bluetoothAdapterExtImp get null");
            return false;
        }
        if (btAddr.isEmpty() || featureId < this.MIN_DEFAULT_FEATURE_ID || featureId > this.MAX_DEFAULT_FEATURE_ID) {
            Log.e(TAG, "disableBrOptimizeParams the addr is empty or featureId is invalid");
            return false;
        }
        return this.mBluetoothAdapterExtImpl.disableBrOptimizeParams(btAddr, btTransport, featureId, enableAutoFlush, enableLongDisMode);
    }
}
