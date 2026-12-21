package com.android.internal.telephony.data;

import android.net.NetworkRequest;
import com.android.internal.telephony.Phone;
import com.android.internal.telephony.common.IOplusCommonFeature;
import com.android.internal.telephony.common.OplusFeatureList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IOplusPhoneSwitcher extends IOplusCommonFeature {
    public static final IOplusPhoneSwitcher DEFAULT = new IOplusPhoneSwitcher() { // from class: com.android.internal.telephony.data.IOplusPhoneSwitcher.1
    };
    public static final String TAG = "IOplusPhoneSwitcher";

    default boolean canEvaluate() {
        return true;
    }

    default boolean canSendRilCommands() {
        return true;
    }

    default void handlePrimaryDataSubChanged(int i) {
    }

    default boolean hasSmartDdsSwitchInCallFeature() {
        return false;
    }

    default boolean ignoreCheckingAutoSwitchBack() {
        return false;
    }

    default boolean ignorePreciseCallDialingState() {
        return false;
    }

    default boolean isNeedAvoidPdnActiveDeactive() {
        return false;
    }

    default boolean isNonDdsInternetNotAllowed(NetworkRequest networkRequest) {
        return true;
    }

    default boolean isSmartDdsSwitchInCallStrategyActive() {
        return false;
    }

    default boolean isTelephonyTempDdsSwitchEnabled() {
        return true;
    }

    default void onDdsSwitchResponseExt() {
    }

    default void onDsdaStateChanged() {
    }

    default void onMultiSimConfigChanged(Phone[] phoneArr) {
    }

    default boolean oplusCheckIsSwitchAvailable(int i) {
        return true;
    }

    default int oplusGetPhoneIdInVoiceCall() {
        return -1;
    }

    default boolean oplusGetTempDataSwitchState() {
        return false;
    }

    default void releaseTempDdsSwitchStrategy() {
    }

    default void sendRilCommandsExt(int i, boolean z) {
    }

    default void setTelephonyTempDdsSwitch(boolean z, int i) {
    }

    default boolean setTempDdsSwitchStrategy() {
        return false;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusPhoneSwitcher;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default IOplusCommonFeature getDefault() {
        return DEFAULT;
    }

    default boolean isAutoDataSwitchEnabledOnPhone(Phone phone) {
        return phone != null && phone.isDataAllowed();
    }
}
