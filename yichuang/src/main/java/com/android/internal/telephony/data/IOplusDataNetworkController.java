package com.android.internal.telephony.data;

import androidx.annotation.NonNull;
import android.telephony.PcoData;
import android.telephony.ServiceState;
import android.telephony.data.ApnSetting;
import android.telephony.data.DataProfile;
import com.android.internal.telephony.PhoneConfigurationManager;
import com.android.internal.telephony.common.IOplusCommonFeature;
import com.android.internal.telephony.common.OplusFeatureList;
import com.android.internal.telephony.data.DataEvaluation;
import com.android.internal.telephony.data.DataNetworkController;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IOplusDataNetworkController extends IOplusCommonFeature {
    public static final IOplusDataNetworkController DEFAULT = new IOplusDataNetworkController() { // from class: com.android.internal.telephony.data.IOplusDataNetworkController.1
    };
    public static final String TAG = "IOplusDataNetworkController";
    public static final int WAIT_SIM_LOADED_IS_FALSE = 0;

    default void addDisallowedReasonsForDun(DataNetwork dataNetwork, DataEvaluation dataEvaluation, List<DataNetwork> list) {
    }

    default void blockBackgroundData(boolean z) {
    }

    default boolean canContinueSetUpDataOem(List<DataNetwork> list) {
        return true;
    }

    default void catchErrorCode(long j, int i) {
    }

    default DataNetworkController.NetworkRequestList checkAndAddSliceNetworkRequest(DataNetworkController.NetworkRequestList networkRequestList, DataProfile dataProfile) {
        return networkRequestList;
    }

    default void checkDataEvaluationForSimStateAndSecureMode(DataEvaluation dataEvaluation) {
    }

    default boolean checkIfNeedDataStall() {
        return true;
    }

    default boolean checkSimAndNetworkRequest(@NonNull TelephonyNetworkRequest telephonyNetworkRequest) {
        return false;
    }

    default void doDataRoamingAlertCheck(@NonNull TelephonyNetworkRequest telephonyNetworkRequest) {
    }

    default void evaluateAndSendDataDuringVoiceCallInfo(int i, String str) {
    }

    default boolean evaluateDataNetworkSlave(DataNetwork dataNetwork, DataEvaluation.DataEvaluationReason dataEvaluationReason, DataEvaluation dataEvaluation) {
        return false;
    }

    default boolean evaluateNetworkRequestSlave(TelephonyNetworkRequest telephonyNetworkRequest, DataEvaluation.DataEvaluationReason dataEvaluationReason, int i, DataEvaluation dataEvaluation) {
        return false;
    }

    default void fdnStateChanged() {
    }

    default String getEnhancedRadioCapability() {
        return null;
    }

    default long getMtMmsTime() {
        return 0L;
    }

    default long getRetrySetupAfterDisconnectMillis(DataNetwork dataNetwork, int i, long j) {
        return j;
    }

    default ServiceState getTurboSS() {
        return null;
    }

    default int getWaitLoadSimStatus(int i) {
        return 0;
    }

    default void handlePcoStateUsv(DataProfile dataProfile, PcoData pcoData) {
    }

    default boolean haveVsimIgnoreUserDataSetting() {
        return false;
    }

    default boolean informNewSimCardLoaded(int i) {
        return false;
    }

    default boolean isInBootwizard(@NonNull TelephonyNetworkRequest telephonyNetworkRequest) {
        return false;
    }

    default boolean isInEmergencyCall() {
        return false;
    }

    default boolean isOplusRoamingAllowed() {
        return true;
    }

    default boolean isPdpRejectRetryOngoing(TelephonyNetworkRequest telephonyNetworkRequest) {
        return false;
    }

    default boolean isShareSlaveDevice() {
        return false;
    }

    default void noDataIconErrorDetect(@NonNull TelephonyNetworkRequest telephonyNetworkRequest, boolean z, List<DataEvaluation.DataDisallowedReason> list) {
    }

    default void noDataIconRecovery(DataNetwork dataNetwork) {
    }

    default void oemIsCloseSAReason(DataNetwork dataNetwork, int i) {
    }

    default void onCarrierConfigLoadedForEssentialRecords() {
    }

    default boolean onDataEnabledChanged(boolean z, int i) {
        return false;
    }

    default void onDataEnabledOverrideChanged(boolean z, int i) {
    }

    default void onDataNetworkConnected(@NonNull DataNetwork dataNetwork) {
    }

    default void onDataNetworkDisconnected(@NonNull DataNetwork dataNetwork, int i) {
    }

    default void onDataSetupCompleteOem(DataNetwork dataNetwork, boolean z, int i) {
    }

    default void onServiceStateChanged(ServiceState serviceState) {
    }

    default void onSubscriptionChanged() {
    }

    default void oplusEvaluateDataNetwork(@NonNull DataEvaluation dataEvaluation, @NonNull DataNetwork dataNetwork, @NonNull DataEvaluation.DataEvaluationReason dataEvaluationReason, int i) {
    }

    default void oplusEvaluateForWifiCelluarDualData(DataEvaluation dataEvaluation, DataNetwork dataNetwork, DataEvaluation.DataEvaluationReason dataEvaluationReason) {
    }

    default void oplusEvaluateNetworkRequest(@NonNull DataEvaluation dataEvaluation, @NonNull TelephonyNetworkRequest telephonyNetworkRequest, DataEvaluation.DataEvaluationReason dataEvaluationReason, int i) {
    }

    default void oplusNotifyServiceStateChanged(ServiceState serviceState) {
    }

    default void oplusRegisterEvenets() {
    }

    default void oplusRemoveNetworkRequests(TelephonyNetworkRequest telephonyNetworkRequest) {
    }

    default void recordNecInfo(int i) {
    }

    default void recordNecInfo(DataNetwork dataNetwork, boolean z) {
    }

    default void recordNecInfo(@NonNull TelephonyNetworkRequest telephonyNetworkRequest) {
    }

    default void recordViceCallError(int i) {
    }

    default void registerOnImsCallStateChange() {
    }

    default void registerWindtreRoamingStatusObserver() {
    }

    default void resetMdDataRetryCount(ApnSetting apnSetting) {
    }

    default void resetPcoState(int i) {
    }

    default void setDataAndDataRoamingEnableForOperators() {
    }

    default void setDataRoamingEnabledForOperator(int i) {
    }

    default void setEssentialRecordsLoaded(boolean z) {
    }

    default void setNeedDataStallFlag(ApnSetting apnSetting) {
    }

    default void setupDataComplete(DataNetwork dataNetwork, boolean z, int i, boolean z2) {
    }

    default boolean shouldDisconnectDataWhenRoaming() {
        return false;
    }

    default void startTimerForSetupData(int i) {
    }

    default void syncCapabilityReleaseRequest(int i) {
    }

    default void unregisterForOplusAllEvents() {
    }

    default boolean updateDataRoamingSettings() {
        return true;
    }

    default void updateMapValue(int i, int i2) {
    }

    default void updateWaitloadSimMapValue(int i, int i2) {
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusDataNetworkController;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default IOplusCommonFeature getDefault() {
        return DEFAULT;
    }

    default String getOperatorNumeric() {
        return PhoneConfigurationManager.SSSS;
    }

    default IOplusDataServiceManager getOplusDataServiceManager(int i) {
        return IOplusDataServiceManager.DEFAULT;
    }
}
