package com.android.internal.telephony;

import android.app.PendingIntent;
import android.os.AsyncResult;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.WorkSource;
import android.telephony.ModemActivityInfo;
import android.telephony.PreciseDataConnectionState;
import android.telephony.ServiceState;
import com.android.internal.telephony.Call;
import com.android.internal.telephony.CommandException;
import com.android.internal.telephony.common.IOplusCommonFeature;
import com.android.internal.telephony.common.OplusFeatureList;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IOplusPhone extends IOplusCommonFeature {
    public static final IOplusPhone DEFAULT = new IOplusPhone() { // from class: com.android.internal.telephony.IOplusPhone.1
    };
    public static final String TAG = "IOplusPhone";

    default void broadcastMoMtFailureEvent(int i, String str, String str2) {
    }

    default void clearSRVCC() {
    }

    default void connectLaterWhenOos(AsyncResult asyncResult, ServiceState serviceState) {
    }

    default boolean disabledCachedUid() {
        return false;
    }

    default void exitScbm() {
    }

    default int factoryResetCloseEsim(PendingIntent pendingIntent) {
        return -1;
    }

    default int getEsimGpio() {
        return -1;
    }

    default String getFullIccId() {
        return null;
    }

    default Connection getHoConnection(DriverCall driverCall) {
        return null;
    }

    default boolean getHybridVolteType() {
        return false;
    }

    default String[] getLteCdmaImsi(int i) {
        return null;
    }

    default Looper getOffloadLooper(Looper looper) {
        return looper;
    }

    default boolean getVideoCallForwardingFlag() {
        return false;
    }

    default void handleCustomizedMMICodes(String str) {
    }

    default void handleModemReset() {
    }

    default void handleSrvccStateChanged(Call.SrvccState srvccState) {
    }

    default boolean invokeOemRilRequestRaw(byte[] bArr, Message message) {
        return false;
    }

    default boolean invokeOemRilRequestStrings(String[] strArr, Message message) {
        return false;
    }

    default boolean isExitScbmFeatureSupported() {
        return false;
    }

    default boolean isInScbm() {
        return false;
    }

    default boolean isInScbm(int i) {
        return false;
    }

    default boolean isNeedToDelayNotifyDataDisconnectState(int i, PreciseDataConnectionState preciseDataConnectionState) {
        return false;
    }

    default boolean isSRVCC() {
        return false;
    }

    default boolean isScbmTimerCanceledForEmergency() {
        return false;
    }

    default boolean isTestCard() {
        return false;
    }

    default boolean isVirtualConsumerDevice() {
        return false;
    }

    default void keyLogSrvcc(int i) {
    }

    default void notifyForShutDownChanged() {
    }

    default boolean notifyPhoneState() {
        return false;
    }

    default boolean notifyServiceState(ServiceState serviceState) {
        return false;
    }

    default boolean notifySignalStrength() {
        return false;
    }

    default void notifySrvccState(Call.SrvccState srvccState, ArrayList<Connection> arrayList) {
    }

    default void oemCommonReq(int i, byte[] bArr, int i2, Message message) {
    }

    default boolean oemGetModemActivityInfo(Message message, WorkSource workSource) {
        return false;
    }

    default void oemMigrate(RegistrantList registrantList, RegistrantList registrantList2) {
    }

    default void oplusResetChargePumpFreqMode() {
    }

    default void registerForNetworkTypeChanged(Handler handler, int i, Object obj) {
    }

    default void registerForQualifiedNetworkTypesChanged(Handler handler, int i, Object obj) {
    }

    default void registerForScbmTimerReset(Handler handler, int i, Object obj) {
    }

    default void registerForShutDownChanged(Handler handler, int i, Object obj) {
    }

    default String restoreResultFromPhoneSettings(String str) {
        return str;
    }

    default int setEsimGpio(int i) {
        return -1;
    }

    default int setHotswap() {
        return -1;
    }

    default void setHybridVolteType(boolean z) {
    }

    default void setModemCrash(Message message) {
    }

    default void setMtkRrcLocalRelease(boolean z, int i, int i2) {
    }

    default void setOemAutoAnswer(boolean z) {
    }

    default void setPeningSRVCC(boolean z) {
    }

    default void setTestCard(boolean z) {
    }

    default int setUimPower(int i) {
        return -1;
    }

    default void setVideoCallForwardingFlag(boolean z) {
    }

    default int specifyServiceClassForOperator(int i) {
        return i;
    }

    default void unregisterForNetworkTypeChanged(Handler handler) {
    }

    default void unregisterForQualifiedNetworkTypesChanged(Handler handler) {
    }

    default void unregisterForScbmTimerReset(Handler handler) {
    }

    default void unregisterForShutDownChanged(Handler handler) {
    }

    default void unsetOnScbmExitResponse(Handler handler) {
    }

    default void updateFreqHopEnable(boolean z) {
    }

    default void updateSrvccState(Call.SrvccState srvccState) {
    }

    default void videoScreenOperation(int i, int i2, String str, String str2) {
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default OplusFeatureList.OplusIndex index() {
        return OplusFeatureList.OplusIndex.IOplusPhone;
    }

    @Override // com.android.internal.telephony.common.IOplusCommonFeature
    default IOplusCommonFeature getDefault() {
        return DEFAULT;
    }

    default String getModemVersion() {
        return PhoneConfigurationManager.SSSS;
    }

    default ModemActivityInfo oemUpdateModemActivityInfo(int i, ModemActivityInfo modemActivityInfo) {
        return new ModemActivityInfo(0L, 0, 0, new int[ModemActivityInfo.getNumTxPowerLevels()], 0);
    }

    default Call.SrvccState getSrvccState() {
        return Call.SrvccState.NONE;
    }

    default void setVoNrEnabled(boolean z, Message message) {
        AsyncResult.forMessage(message, (Object) null, new CommandException(CommandException.Error.GENERIC_FAILURE, "Error when setVoNrEnabled"));
        message.sendToTarget();
    }

    default void isVoNrEnabled(Message message) {
        AsyncResult.forMessage(message, Boolean.FALSE, new CommandException(CommandException.Error.GENERIC_FAILURE, "Error when getVoNrEnabled"));
        message.sendToTarget();
    }

    default void setOnScbmExitResponse(Handler handler, int i, Object obj) {
        new Registrant(handler, i, obj).notifyRegistrant();
    }
}
