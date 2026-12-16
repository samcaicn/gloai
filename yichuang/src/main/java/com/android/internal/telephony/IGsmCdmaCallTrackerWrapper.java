package com.android.internal.telephony;

import android.os.Message;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IGsmCdmaCallTrackerWrapper {
    default void checkAndEnableDataCallAfterEmergencyCallDropped() {
    }

    default boolean getIsInEmergencyCall() {
        return false;
    }

    default Message getLastRelevantPoll() {
        return null;
    }

    default int getPendingCallClirMode() {
        return -1;
    }

    default boolean getPendingCallInEcm() {
        return false;
    }

    default GsmCdmaConnection getPendingMO() {
        return null;
    }

    default int getPendingOperations() {
        return 0;
    }

    default boolean isHangupPendingMO() {
        return false;
    }

    default Message obtainCompleteMessage() {
        return null;
    }

    default void operationComplete() {
    }

    default void pollCallsWhenSafe() {
    }

    default void setHangupPendingMO(boolean z) {
    }

    default void setPendingCallInEcm(boolean z) {
    }

    default void setPendingMO(GsmCdmaConnection gsmCdmaConnection) {
    }

    default void setPendingOperations(int i) {
    }

    default void updatePhoneState() {
    }
}
