package android.bluetooth;

import android.content.AttributionSource;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IBluetoothHeadsetSocExt {
    default void phoneStateChangedDsDa(IBluetoothHeadset headsetService, AttributionSource attributionSource, int numActive, int numHeld, int callState, String number, int type, String name) {
    }

    default void clccResponseDsDa(IBluetoothHeadset headsetService, AttributionSource attributionSource, int index, int direction, int status, int mode, boolean mpty, String number, int type) {
    }
}
