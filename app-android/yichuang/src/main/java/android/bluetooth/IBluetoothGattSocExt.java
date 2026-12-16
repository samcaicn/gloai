package android.bluetooth;

import android.content.AttributionSource;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IBluetoothGattSocExt {
    default boolean subrateModeRequest(IBluetoothGatt iGatt, int clientIf, String address, int subrateMode, AttributionSource attributionSource) {
        return true;
    }

    default boolean leSubrateRequest(IBluetoothGatt iGatt, int clientIf, String address, int subrateMin, int subrateMax, int maxLatency, int contNumber, int supervisionTimeout, AttributionSource attributionSource) {
        return true;
    }
}
