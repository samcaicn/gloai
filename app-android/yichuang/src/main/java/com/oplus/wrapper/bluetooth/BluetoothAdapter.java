package com.oplus.wrapper.bluetooth;

import android.os.ParcelUuid;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class BluetoothAdapter {
    private final android.bluetooth.BluetoothAdapter mBluetoothAdapter;

    public BluetoothAdapter(android.bluetooth.BluetoothAdapter bluetoothAdapter) {
        this.mBluetoothAdapter = bluetoothAdapter;
    }

    public int getConnectionState() {
        return this.mBluetoothAdapter.getConnectionState();
    }

    public ParcelUuid[] getUuids() {
        return this.mBluetoothAdapter.getUuids();
    }

    public int setScanMode(int mode) {
        return this.mBluetoothAdapter.setScanMode(mode);
    }

    public boolean enableNoAutoConnect() {
        return this.mBluetoothAdapter.enableNoAutoConnect();
    }

    public List<Integer> getSupportedProfiles() {
        return this.mBluetoothAdapter.getSupportedProfiles();
    }

    public int getMaxConnectedAudioDevices() {
        return this.mBluetoothAdapter.getMaxConnectedAudioDevices();
    }

    public List<android.bluetooth.BluetoothDevice> getActiveDevices(int profile) {
        return this.mBluetoothAdapter.getActiveDevices(profile);
    }

    public boolean enableBLE() {
        return this.mBluetoothAdapter.enableBLE();
    }

    public boolean disableBLE() {
        return this.mBluetoothAdapter.disableBLE();
    }
}
