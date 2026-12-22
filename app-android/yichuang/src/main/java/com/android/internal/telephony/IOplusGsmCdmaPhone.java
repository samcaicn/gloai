package com.android.internal.telephony;

import android.content.Context;
import android.net.LinkProperties;
import android.os.Handler;
import android.os.Message;
import android.service.carrier.CarrierIdentifier;
import android.telephony.data.DataProfile;
import com.android.internal.telephony.PhoneConstants;
import com.android.internal.telephony.common.IOplusCommonFeature;
import com.android.internal.telephony.common.OplusFeatureList;
import com.android.internal.telephony.gsm.GsmMmiCode;
import com.android.internal.telephony.uicc.IccRecords;
import com.android.internal.telephony.uicc.UiccController;
import com.android.internal.telephony.uicc.UiccProfile;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IOplusGsmCdmaPhone extends IOplusCommonFeature {
    public static final IOplusGsmCdmaPhone DEFAULT = new IOplusGsmCdmaPhone() { // from class: com.android.internal.telephony.IOplusGsmCdmaPhone.1
    };

    default void broadcastMoMtFailureEvent(int i, String str, String str2) {
    }

    default void clearPhoneTypeSwitchPending() {
    }

    default boolean disallowUssdWhenInVolteCall(GsmMmiCode gsmMmiCode) {
        return false;
    }

    default boolean forceEmergencyCallToIms(boolean z, boolean z2) {
        return z2;
    }

    default int getCarrierId() {
        return -1;
    }

    default CarrierIdentifier getCarrierIdentifier() {
        return null;
    }

    default String getGroupIdLevel1() {
        return null;
    }

    default String getGroupIdLevel2() {
        return null;
    }

    default int getHysteresisDb(int i) {
        return i;
    }

    default String getIccSerialNumber() {
        return null;
    }

    default void getLteWifiCoexistStatus() {
    }

    default int getSpecificCarrierId() {
        return -1;
    }

    default PhoneConstants.State getState(PhoneConstants.State state) {
        return state;
    }

    default String getSubscriberId() {
        return null;
    }

    default boolean handleCalloutControl(String str) {
        return false;
    }

    default String ignoreSimVmNumberIfNeed(String str) {
        return str;
    }

    default boolean isDuringVoLteCall() {
        return false;
    }

    default boolean isImsUseEnabled(boolean z) {
        return z;
    }

    default boolean isInImsCall() {
        return false;
    }

    default boolean isManualSelectNetworksAllowed(ServiceStateTracker serviceStateTracker) {
        return true;
    }

    default boolean isNumberWhiteListedByFDN(int i, String str) {
        return false;
    }

    default boolean isOemInCall() {
        return false;
    }

    default boolean isPhoneTypeSwitchPending() {
        return false;
    }

    default boolean isUssdEnabled() {
        return false;
    }

    default boolean isUssdEnabledInVolteCall() {
        return false;
    }

    default boolean isVolteToCs(ServiceStateTracker serviceStateTracker, Phone phone, Context context) {
        return false;
    }

    default boolean onCheckIfForceHandleInCallMmiByCS() {
        return false;
    }

    default boolean onSetUseImsForCall(boolean z) {
        return z;
    }

    default boolean onSetUseImsForUt(boolean z) {
        return z;
    }

    default boolean onlyGetSimMsisdn() {
        return true;
    }

    default void registerForCrssSuppServiceNotification(Handler handler, int i, Object obj) {
    }

    default void resetImsSS(Phone phone) {
    }

    default void rollbackSubinfoForSetFail(UiccController uiccController, boolean z, int i) {
    }

    default void runGbaAuthentication(String str, String str2, boolean z, int i, Message message) {
    }

    default void setCdmaSimVoiceRadioTech(int i, UiccProfile uiccProfile) {
    }

    default void setFR1Enable(boolean z) {
    }

    default void setImsRegistrationState(boolean z) {
    }

    default boolean setPhoneTypeSwitchPending() {
        return false;
    }

    default void setupDataCallSlice(int i, DataProfile dataProfile, boolean z, boolean z2, int i2, LinkProperties linkProperties, Message message) {
    }

    default void stopSoftApEmergencyCall(int i, boolean z) {
    }

    default void syncClirSetting(int i) {
    }

    default void unregisterForCrssSuppServiceNotification(Handler handler) {
    }

    default void updateLteWifiCoexist(boolean z) {
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusGsmCdmaPhone;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default IOplusGsmCdmaPhone getDefault() {
        return DEFAULT;
    }

    default String handlePreCheckCFDialingNumber(String str) {
        return PhoneConfigurationManager.SSSS;
    }

    default String oemGetFullIccSerialNumber(IccRecords iccRecords, UiccController uiccController) {
        return PhoneConfigurationManager.SSSS;
    }

    default String getIccCardType() {
        return PhoneConfigurationManager.SSSS;
    }

    default String getDefaultVMByImsi(String str) {
        return PhoneConfigurationManager.SSSS;
    }
}
