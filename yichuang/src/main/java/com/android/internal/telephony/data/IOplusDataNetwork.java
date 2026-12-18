package com.android.internal.telephony.data;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.net.NetworkCapabilities;
import android.telephony.data.ApnSetting;
import android.telephony.data.DataCallResponse;
import android.telephony.data.DataProfile;
import com.android.internal.telephony.Phone;
import com.android.internal.telephony.common.IOplusCommonFeature;
import com.android.internal.telephony.common.OplusFeatureList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IOplusDataNetwork extends IOplusCommonFeature {
    public static final IOplusDataNetwork DEFAULT = new IOplusDataNetwork() { // from class: com.android.internal.telephony.data.IOplusDataNetwork.1
    };
    public static final int STATE_CONNECTED = 2;
    public static final int STATE_CONNECTING = 1;
    public static final int STATE_DEFAULT = 0;
    public static final int STATE_DISCONNECTED = 4;
    public static final int STATE_DISCONNECTING = 3;
    public static final int STATE_HANDOVER = 5;
    public static final String TAG = "IOplusDataNetwork";

    default void addSliceCapabilityForBuilder(DataProfile dataProfile, NetworkCapabilities.Builder builder) {
    }

    default void enterState(int i) {
    }

    default void exitState(int i) {
    }

    default int getCustomizedMtu(ApnSetting apnSetting, int i) {
        return 0;
    }

    default boolean getSuspendState(boolean z) {
        return z;
    }

    default boolean handleSetupResponse(int i, @Nullable DataCallResponse dataCallResponse) {
        return false;
    }

    default boolean hasRaCapability() {
        return false;
    }

    default boolean isDataAllowedForConcurrent(int i) {
        return true;
    }

    default boolean isDefaultDataPhone(Phone phone) {
        return false;
    }

    default boolean isInCall() {
        return false;
    }

    default boolean isPreferredDataPhone(Phone phone) {
        return false;
    }

    default boolean isTestIccCard(int i) {
        return false;
    }

    default boolean isWifiCallingEnabled() {
        return false;
    }

    default void notifyVoiceCallEvent() {
    }

    default void onDetachNetworkRequest(@NonNull TelephonyNetworkRequest telephonyNetworkRequest) {
    }

    default void oplusTearDownNetwork(DataProfile dataProfile) {
    }

    default void oplusTearDownNetworkComplete(DataProfile dataProfile) {
    }

    default DataProfile replaceDataProfileIfNeeded(DataProfile dataProfile, int i) {
        return dataProfile;
    }

    default int replaceTearDownReason(int i) {
        return i;
    }

    default boolean skipDataStallAlarm(String str) {
        return false;
    }

    default void updateLogTag(String str) {
    }

    default void updateNetworkCapabilities(NetworkCapabilities.Builder builder) {
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusDataNetwork;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default IOplusCommonFeature getDefault() {
        return DEFAULT;
    }
}
