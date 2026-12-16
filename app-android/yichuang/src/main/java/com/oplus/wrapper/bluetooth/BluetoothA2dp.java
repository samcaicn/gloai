package com.oplus.wrapper.bluetooth;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class BluetoothA2dp {
    private final android.bluetooth.BluetoothA2dp mBluetoothA2dp;

    public BluetoothA2dp(android.bluetooth.BluetoothA2dp bluetoothA2dp) {
        this.mBluetoothA2dp = bluetoothA2dp;
    }

    public boolean setActiveDevice(android.bluetooth.BluetoothDevice device) {
        return this.mBluetoothA2dp.setActiveDevice(device);
    }
}
