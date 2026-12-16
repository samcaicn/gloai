package android.bluetooth;

import android.content.AttributionSource;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IBluetoothDeviceSocExt {
    default void setBondingInitiatedLocally(IBluetooth service, AttributionSource attributionSource, BluetoothDevice device, boolean localInitiated) {
    }

    default int getDeviceType(IBluetooth service, AttributionSource attributionSource, BluetoothDevice device) {
        return -1;
    }

    default boolean setLeAudioStatus(IBluetooth service, AttributionSource attributionSource, BluetoothDevice device, int value) {
        return false;
    }

    default int getLeAudioStatus(IBluetooth service, AttributionSource attributionSource, BluetoothDevice device) {
        return 0;
    }

    default boolean isLeAudioDevice(IBluetooth service, AttributionSource attributionSource, String addr) {
        return false;
    }

    default boolean isConnectableDevice(IBluetooth service, AttributionSource attributionSource, String addr) {
        return false;
    }

    default BluetoothDevice findBrDevice(IBluetooth service, AttributionSource attributionSource, String addr) {
        return null;
    }

    default List<BluetoothDevice> findLeAudioDevices(IBluetooth service, AttributionSource attributionSource, String addr) {
        return null;
    }
}
