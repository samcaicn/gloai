package com.oplus.wrapper.bluetooth;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class BluetoothGatt {
    private final android.bluetooth.BluetoothGatt mBluetoothGatt;

    public BluetoothGatt(android.bluetooth.BluetoothGatt bluetoothGatt) {
        this.mBluetoothGatt = bluetoothGatt;
    }

    public boolean refresh() {
        return this.mBluetoothGatt.refresh();
    }

    public boolean requestLeConnectionUpdate(int minConnectionInterval, int maxConnectionInterval, int slaveLatency, int supervisionTimeout, int minConnectionEventLen, int maxConnectionEventLen) {
        return this.mBluetoothGatt.requestLeConnectionUpdate(minConnectionInterval, maxConnectionInterval, slaveLatency, supervisionTimeout, minConnectionEventLen, maxConnectionEventLen);
    }
}
