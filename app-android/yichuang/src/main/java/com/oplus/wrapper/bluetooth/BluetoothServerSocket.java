package com.oplus.wrapper.bluetooth;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public final class BluetoothServerSocket {
    private final android.bluetooth.BluetoothServerSocket mBluetoothServerSocket;

    public BluetoothServerSocket(android.bluetooth.BluetoothServerSocket bluetoothServerSocket) {
        this.mBluetoothServerSocket = bluetoothServerSocket;
    }

    public int getChannel() {
        return this.mBluetoothServerSocket.getChannel();
    }
}
