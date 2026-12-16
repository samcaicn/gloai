package com.android.internal.telephony.imsphone;

import com.android.ims.ImsCall;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IImsPhoneCallTrackerWrapper {
    public static final int EVENT_DIAL_PENDINGMO = 20;

    default ImsPhoneConnection findConnection(ImsCall imsCall) {
        return null;
    }

    default int getEventDialPendingmo() {
        return 20;
    }

    default void handleDataEnabledChange(boolean z, int i) {
    }

    default void maybeNotifyDataDisabled(boolean z, int i) {
    }

    default void resetImsCapabilities() {
    }

    default void setCarrierConfigLoadedForSubscription(boolean z) {
    }

    default void setPendingMO(ImsPhoneConnection imsPhoneConnection) {
    }

    default boolean shouldUpdateImsConfigOnDisconnect() {
        return false;
    }

    default void updatePhoneState() {
    }
}
