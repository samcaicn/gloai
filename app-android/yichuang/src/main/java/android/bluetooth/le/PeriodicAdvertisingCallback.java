package android.bluetooth.le;

import android.bluetooth.BluetoothDevice;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public abstract class PeriodicAdvertisingCallback {
    public static final int SYNC_NO_RESOURCES = 2;
    public static final int SYNC_NO_RESPONSE = 1;
    public static final int SYNC_SUCCESS = 0;

    public void onSyncEstablished(int syncHandle, BluetoothDevice device, int advertisingSid, int skip, int timeout, int status) {
    }

    public void onPeriodicAdvertisingReport(PeriodicAdvertisingReport report) {
    }

    public void onSyncLost(int syncHandle) {
    }

    public void onSyncTransferred(BluetoothDevice device, int status) {
    }

    public void onBigInfoAdvertisingReport(int syncHandle, boolean encrypted) {
    }
}
