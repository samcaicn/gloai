package android.bluetooth;

import android.content.AttributionSource;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IBluetoothLeAudioSocExt {
    default boolean isFallbackDeviceUsable(IBluetoothLeAudio service, AttributionSource attributionSource) {
        return false;
    }

    default int getAudioLocationOfSrc(BluetoothDevice device, IBluetoothLeAudio service, AttributionSource attributionSource) {
        return 0;
    }

    default boolean isBroadcastEnable(IBluetoothLeAudio service, AttributionSource attributionSource) {
        return false;
    }

    default boolean isPreventUnicastProfile(IBluetoothLeAudio service, AttributionSource attributionSource) {
        return false;
    }

    default void pauseBroadcastAndActiveUnicast(IBluetoothLeAudio service, AttributionSource attributionSource) {
    }

    default void inactiveUnicastProfile(IBluetoothLeAudio service, AttributionSource attributionSource) {
    }

    default void setCallState(IBluetoothLeAudio service, AttributionSource attributionSource, boolean isCalling) {
    }
}
