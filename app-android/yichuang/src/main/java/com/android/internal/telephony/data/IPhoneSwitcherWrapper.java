package com.android.internal.telephony.data;

import com.android.internal.telephony.Phone;
import com.android.internal.telephony.data.DataNetworkController;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IPhoneSwitcherWrapper {
    default void cancelPendingAutoDataSwitch() {
    }

    default void evaluateIfDataSwitchIsNeeded(String str) {
    }

    default DataNetworkController.NetworkRequestList getNetworkRequestList() {
        return null;
    }

    default int getPhoneIdInVoiceCall() {
        return -1;
    }

    default int getPrimaryDataPhoneId() {
        return -1;
    }

    default int getPrimaryDataSubId() {
        return -1;
    }

    default boolean hasEmergencyOverrideReq() {
        return false;
    }

    default boolean isHalCommandReady() {
        return false;
    }

    default boolean isImsOnOriginalNetwork(Phone phone) {
        return true;
    }

    default void onDdsSwitchCriteriaChange(int i, boolean z) {
    }

    default void onDdsSwitchRecommendation(int i) {
    }

    default void preciseCallStateChanged() {
    }

    default void resetAndEvaluateAutoDataSwitch() {
    }

    default void updateHalCommandWhenNotReady() {
    }

    default void updateMaxDataAllowed(int i) {
    }
}
