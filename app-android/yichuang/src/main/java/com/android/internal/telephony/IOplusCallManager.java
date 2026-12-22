package com.android.internal.telephony;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.telephony.ims.ImsCallProfile;
import com.android.internal.telephony.MmiCode;
import com.android.internal.telephony.common.IOplusCommonFeature;
import com.android.internal.telephony.common.OplusFeatureList;
import com.android.internal.telephony.imsphone.ImsPhone;
import com.android.internal.telephony.imsphone.ImsPhoneConnection;
import com.android.internal.telephony.imsphone.ImsPhoneMmiCode;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IOplusCallManager extends IOplusCommonFeature {
    public static final IOplusCallManager DEFAULT = new IOplusCallManager() { // from class: com.android.internal.telephony.IOplusCallManager.1
    };
    public static final String TAG = "IOplusNetworkManager";

    default boolean allowedUpdateMOAddress() {
        return false;
    }

    default int applyLocalCallCapabilities(ImsPhoneConnection imsPhoneConnection, ImsCallProfile imsCallProfile, int i) {
        return i;
    }

    default int applyVideoRingtoneCapabilities(ImsCallProfile imsCallProfile, int i) {
        return i;
    }

    default void bindAndRegisterWifiOffloadService() {
    }

    default void checkVoocState(String str) {
    }

    default android.telecom.Connection getConnection(Bundle bundle) {
        return null;
    }

    default boolean handleInCallMmiForSpecificOp(ImsPhone imsPhone, ImsPhoneMmiCode imsPhoneMmiCode, MmiCode.State state, CharSequence charSequence, String str) throws CallStateException {
        return false;
    }

    default void handleSetCFFDone(Phone phone, int i, boolean z, String str) {
    }

    default boolean isCallExsitOnAnotherSlot(Context context, int i) {
        return false;
    }

    default boolean isCallExsitOnCurrentSlot(Context context, int i) {
        return false;
    }

    default boolean isConferenceHostConnection(boolean z, String str, Phone phone) {
        return false;
    }

    default boolean isCtcCardCtaTest(Context context, Phone phone) {
        return false;
    }

    default boolean isCurrPhoneInCall(Phone phone) {
        return false;
    }

    default boolean isNeedUpdateCallFailRecord(int i, boolean z) {
        return false;
    }

    default boolean isOtherPhoneInCall(Phone phone) {
        return false;
    }

    default boolean isRestricted(int i, int i2) {
        return false;
    }

    default boolean isUssiEnabled(Phone phone) {
        return false;
    }

    default boolean noCallExsitOnBothSlot(Context context) {
        return true;
    }

    default void notifyCallForwardingIndicatorWithoutCheckSimState(int i) {
    }

    default android.telecom.Connection placeCall(Uri uri, Bundle bundle) {
        return null;
    }

    default void registerForCallForwardingInfo(Handler handler, int i, Object obj, int i2) {
    }

    default void registerForDsbpStateChanged(Phone phone) {
    }

    default void setConnectionAddressDisplay(ImsPhoneConnection imsPhoneConnection) {
    }

    default void setEccMode(int i, String str, int i2, int i3, int i4, Message message) {
    }

    default boolean shouldConsiderDataPhoneId() {
        return false;
    }

    default boolean skipSwitchingCallToForeground(ImsPhoneConnection imsPhoneConnection) {
        return false;
    }

    default void switchCallToBackgroundIfNecessary(ImsPhoneConnection imsPhoneConnection) {
    }

    default void triggerModeSwitchByEcc(int i, int i2, Message message) {
    }

    default void unregisterForCallForwardingInfo(Handler handler, int i) {
    }

    default void updateCallRecord(Context context) {
    }

    default int useDataPhoneIdForVzw(int i) {
        return i;
    }

    default boolean validatePhoneId(int i, int i2) {
        return false;
    }

    default void writeCallLogforAutoRejectNum(Phone phone, String str) {
    }

    default void writeCallRecord(Connection connection, Context context) {
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusCallManager;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default IOplusCommonFeature getDefault() {
        return DEFAULT;
    }

    default String getNetworkOperator(Phone phone) {
        return PhoneConfigurationManager.SSSS;
    }

    default String getSignalQuality(Connection connection) {
        return PhoneConfigurationManager.SSSS;
    }

    default String getLoc(Connection connection) {
        return PhoneConfigurationManager.SSSS;
    }

    default String dealWithAddress(String str, boolean z) {
        return PhoneConfigurationManager.SSSS;
    }

    default String getCurrentDateStr() {
        return PhoneConfigurationManager.SSSS;
    }
}
