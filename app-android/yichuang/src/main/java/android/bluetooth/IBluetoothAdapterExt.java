package android.bluetooth;

import android.bluetooth.BluetoothProfile;
import android.content.AttributionSource;
import android.content.Context;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IBluetoothAdapterExt {
    default boolean hookEnable(String permission, int pid, int uid) {
        return false;
    }

    default boolean hookDisable(String permission, int pid, int uid) {
        return false;
    }

    default void setSpeakerphoneOn(boolean on, int callingPid, String callingPackage) {
    }

    default boolean isBluetoothScoAvailableOffCall() {
        return true;
    }

    default void startBluetoothSco(int callingPid, String callingPackage) {
    }

    default void stopBluetoothSco(int callingPid, String callingPackage) {
    }

    default void setMode(int mode, int callingPid, String callingPackage) {
    }

    default void closeProfileProxy(int profile, BluetoothProfile proxy) {
    }

    default boolean getProfileProxy(Context context, BluetoothProfile.ServiceListener listener, int profile) {
        return false;
    }

    default boolean isBroadcastActive(AttributionSource attributionSource) {
        return false;
    }

    default void setCommunicationDevice(int callingPid, String callingPackage, int deviceType) {
    }

    default void clearCommunicationDevice(int callingPid, String callingPackage) {
    }

    default void onVoipCallStateChange(int callState, String packageName) {
    }

    default boolean oplusSetBTCTddMode(int tddMode) {
        return false;
    }

    default boolean allowToEnableFddMode() {
        return true;
    }
}
