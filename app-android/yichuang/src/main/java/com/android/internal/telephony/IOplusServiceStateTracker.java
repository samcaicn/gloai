package com.android.internal.telephony;

import android.content.Context;
import android.os.AsyncResult;
import android.os.Handler;
import android.os.Message;
import android.telephony.CellIdentity;
import android.telephony.CellInfo;
import android.telephony.NetworkRegistrationInfo;
import android.telephony.PhysicalChannelConfig;
import android.telephony.ServiceState;
import android.telephony.SignalStrength;
import com.android.internal.telephony.common.IOplusCommonFeature;
import com.android.internal.telephony.common.OplusFeatureList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IOplusServiceStateTracker extends IOplusCommonFeature {
    public static final IOplusServiceStateTracker DEFAULT = new IOplusServiceStateTracker() { // from class: com.android.internal.telephony.IOplusServiceStateTracker.1
    };
    public static final int DUPLEX_MODE_CHANGED = 5;
    public static final int DUPLEX_MODE_CHANGED_DONE = 6;
    public static final int MODEM_RESET = 1;
    public static final int MODEM_RESET_TIMEOUT = 2;
    public static final int RADIO_RESET_NONE = 0;
    public static final int RADIO_RESTART = 3;
    public static final int RADIO_RESTART_TIMEOUT = 4;
    public static final String TAG = "IOplusServiceStateTracker";

    default void addDataCallCount() {
    }

    default void addNitzCount() {
    }

    default void addSmsSendCount() {
    }

    default void broadcastCellIdentityOperatorChange(String str) {
    }

    default void broadcastPcoStateWhenNetworkDenied(int i) {
    }

    default void checkDataRoamingType(ServiceState serviceState, ServiceState serviceState2, RegistrantList registrantList) {
    }

    default boolean checkDeepSleepStatus(Context context, List<CellInfo> list, Message message) {
        return false;
    }

    default boolean checkRealPrevSubId(int i) {
        return false;
    }

    default void countModemActivityData(int i, long j, int[] iArr, int[] iArr2) {
    }

    default boolean get5GAState() {
        return false;
    }

    default int getChinaRoamingState() {
        return 0;
    }

    default int getHysteresisDb(int i) {
        return i;
    }

    default long[] getModemTxTime() {
        return null;
    }

    default boolean getNeedNotifyStatus() {
        return false;
    }

    default boolean getNew5GAState() {
        return false;
    }

    default int getNrIconType() {
        return -1;
    }

    default int getNrToe() {
        return 0;
    }

    default String getOemRes(Context context, String str, String str2) {
        return null;
    }

    default SignalStrength getOrigSignalStrength() {
        return null;
    }

    default int getRealNrState() {
        return -1;
    }

    default SignalStrength getSignalStrength(int i, SignalStrength signalStrength) {
        return signalStrength;
    }

    default void getSignalStrengthLevel(SignalStrength signalStrength, boolean z) {
    }

    default double getTelephonyPowerLost() {
        return -1.0d;
    }

    default boolean getUpdatedisplayinfoCschanged() {
        return false;
    }

    default boolean handlePollStateResultMessageExt(boolean z, NetworkRegistrationInfo networkRegistrationInfo) {
        return z;
    }

    default void hangupAllImsCall(boolean z) {
    }

    default boolean isAlreadyUpdated() {
        return false;
    }

    default boolean isConsumerSessionAvailable() {
        return false;
    }

    default boolean isIgnoreGooleNotification() {
        return false;
    }

    default boolean isImsCallingEnabled() {
        return false;
    }

    default boolean isInCnList(Context context, String str) {
        return false;
    }

    default boolean isInDeepSleepStatus(Context context) {
        return false;
    }

    default boolean isInDelayOOSState() {
        return false;
    }

    default boolean isNeedNotifySS() {
        return true;
    }

    default boolean isNeedupdateNitzTime() {
        return false;
    }

    default boolean isNotNotifyMergeServiceOperator(ServiceState serviceState) {
        return false;
    }

    default boolean isOncePollStateDone() {
        return true;
    }

    default boolean isRegionLockedState(ServiceState serviceState, CellIdentity cellIdentity, boolean z) {
        return false;
    }

    default boolean isSimProtectSms(Context context, String str) {
        return false;
    }

    default boolean isTurboSSAlive() {
        return false;
    }

    default boolean isVirtualConsumerDevice() {
        return false;
    }

    default boolean isVirtualDeviceAndDataOnly(ServiceState serviceState) {
        return false;
    }

    default void needRefreshSpn(boolean z) {
    }

    default boolean needSkipDetachNotifyWhenUpdatingPhoneType(ServiceState serviceState, ServiceState serviceState2) {
        return false;
    }

    default void notifyChinaRoamingStateChange(int i, int i2, int i3) {
    }

    default void notifyRoamingTypeChange(int i, boolean z) {
    }

    default void notifyServiceStatus() {
    }

    default void oemFemtoCellDetect(int i) {
    }

    default boolean oemPowerOffRadioSafely(Handler handler, Message message) {
        return false;
    }

    default boolean onSignalStrengthResultExt(AsyncResult asyncResult, SignalStrength signalStrength) {
        return false;
    }

    default void onSubscriptionsChangedExt(int i) {
    }

    default boolean pollStateDoneExt(ServiceState serviceState) {
        return false;
    }

    default boolean refreshSpn(ServiceState serviceState, boolean z) {
        return false;
    }

    default void registerForChinaRoamingStateChange(Handler handler, int i, Object obj) {
    }

    default void registerForOemDataRoamingTypeChange(Handler handler, int i, Object obj) {
    }

    default void resetOosDelayState() {
    }

    default void resetRealPrevSubId() {
    }

    default void saveOplusUserPrefNetworkInDb(Context context, int i, int i2) {
    }

    default void set5gIconDelayTimer(int i) {
    }

    default void setElevEnable(boolean z) {
    }

    default void setElevMaxAllowTimePerDay(int i) {
    }

    default void setLocatedPlmn(String str) {
    }

    default void setLteThresholdsByBand(int i) {
    }

    default void setNeedNotifyStatus(boolean z) {
    }

    default void setNetworkRoamingTypeForPhone(int i, int i2) {
    }

    default void setRadioResetState(int i) {
    }

    default void setUpdatedisplayinfoCschanged(boolean z) {
    }

    default boolean shouldSkipSignalStrengthReports() {
        return false;
    }

    default void startRadioSmooth() {
    }

    default void unregisterForChinaRoamingStateChange(Handler handler) {
    }

    default void unregisterForOemDataRoamingTypeChange(Handler handler) {
    }

    default void updateCSCellularState(NetworkRegistrationInfo networkRegistrationInfo) {
    }

    default void updateDisplayInfoForNRPhysicalChanged(List<PhysicalChannelConfig> list, List<PhysicalChannelConfig> list2) {
    }

    default void updateLastNotifiedNtnModeAndNotifyExt(Phone phone, boolean z) {
    }

    default int updateNrState(int i, boolean z, ServiceState serviceState) {
        return i;
    }

    default boolean updateOperatorRoaming(ServiceState serviceState, String str, boolean z) {
        return z;
    }

    default void updatePSCellularState(NetworkRegistrationInfo networkRegistrationInfo) {
    }

    default void updateRadioState(int i) {
    }

    default void updateVoiceRegState(int i) {
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusServiceStateTracker;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default IOplusCommonFeature getDefault() {
        return DEFAULT;
    }

    default String getOemSpn() {
        return PhoneConfigurationManager.SSSS;
    }

    default String getTelephonyPowerState() {
        return PhoneConfigurationManager.SSSS;
    }

    default String getLocatedPlmn() {
        return PhoneConfigurationManager.SSSS;
    }
}
