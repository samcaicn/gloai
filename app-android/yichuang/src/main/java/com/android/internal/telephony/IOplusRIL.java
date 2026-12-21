package com.android.internal.telephony;

import android.hardware.radio.V1_0.IRadio;
import android.os.Message;
import com.android.internal.telephony.common.IOplusCommonFeature;
import com.android.internal.telephony.common.OplusFeatureList;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IOplusRIL extends IOplusCommonFeature {
    public static final IOplusRIL DEFAULT = new IOplusRIL() { // from class: com.android.internal.telephony.IOplusRIL.1
    };

    default void acceptCall() {
    }

    default boolean getCellInfoList(Message message) {
        return false;
    }

    default boolean getDataRegistrationState(int i) {
        return false;
    }

    default boolean getNetworkSelectionMode(int i) {
        return false;
    }

    default boolean getOperator(int i) {
        return false;
    }

    default HalVersion getVirtualHalVersion(HalVersion halVersion) {
        return halVersion;
    }

    default boolean getVoiceRegistrationState(int i) {
        return false;
    }

    default boolean getWlanRegistrationState(Message message) {
        return false;
    }

    default void hangupConnection(int i) {
    }

    default void notifyServiceStateChanged() {
    }

    default void physicalChannelConfigsIndication(List<? extends Object> list) {
    }

    default void removePhoneCallTimeoutMessage() {
    }

    default boolean sendSMS(String str, String str2, int i) {
        return false;
    }

    default boolean sendSMSExpectMore(String str, String str2, int i) {
        return false;
    }

    default void setResponseFunctions(RadioResponse radioResponse, RadioIndication radioIndication) {
    }

    default IRadio setVirtualRadio(IRadio iRadio, Map<Integer, HalVersion> map) {
        return iRadio;
    }

    default void setVirtualServiceProxy(RadioServiceProxy radioServiceProxy, int i, Map<Integer, HalVersion> map) {
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusRIL;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default IOplusCommonFeature getDefault() {
        return DEFAULT;
    }
}
