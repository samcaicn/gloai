package com.android.internal.telephony.imsphone;

import android.os.Message;
import android.telephony.ServiceState;
import com.android.ims.ImsCall;
import com.android.ims.ImsConnectionStateListener;
import com.android.internal.telephony.Phone;
import com.android.internal.telephony.common.IOplusCommonFeature;
import com.android.internal.telephony.common.OplusFeatureList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IOplusImsPhone extends IOplusCommonFeature {
    public static final IOplusImsPhone DEFAULT = new IOplusImsPhone() { // from class: com.android.internal.telephony.imsphone.IOplusImsPhone.1
    };
    public static final String TAG = "IOplusImsPhone";

    default void addImsConnectionStateListener(ImsConnectionStateListener imsConnectionStateListener) {
    }

    default void approveEccRedial(boolean z, ImsCall imsCall) {
    }

    default void broadcastMoMtFailureEvent(int i, String str, String str2) {
    }

    default int getWfcRegErrorCode() {
        return 0;
    }

    default boolean handle1xInCallMmiCode(String str, ImsPhoneCall imsPhoneCall) {
        return false;
    }

    default boolean isSupportMims() {
        return true;
    }

    default boolean isUssdOverImsdEnabled() {
        return false;
    }

    default boolean isVideoCallForwarding(int i, boolean z) {
        return false;
    }

    default void removeImsConnectionStateListener(ImsConnectionStateListener imsConnectionStateListener) {
    }

    default int setCallForwardingServiceClass(int i) {
        return i;
    }

    default int setCallForwardingTimer(Phone phone, int i, int i2) {
        return i2;
    }

    default void setRoamingStateUpdate(String str) {
    }

    default void setRusConfig(boolean z) {
    }

    default void setUserAgentToMd() {
    }

    default boolean trySsCdmaCsPreferred(Message message) {
        return false;
    }

    default void updateIsEmergencyOnly() {
    }

    default boolean updateRoamingState(ServiceState serviceState) {
        return false;
    }

    default void updateWfcMode(boolean z) {
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusImsPhone;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default IOplusImsPhone getDefault() {
        return DEFAULT;
    }

    default String getRoamingStateUpdate() {
        return "none";
    }
}
