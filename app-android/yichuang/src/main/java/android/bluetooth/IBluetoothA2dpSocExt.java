package android.bluetooth;

import android.content.AttributionSource;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IBluetoothA2dpSocExt {
    default boolean isFallbackDeviceUsable(IBluetoothA2dp service, AttributionSource attributionSource) {
        return false;
    }
}
