package com.oplus.nec;

import android.content.Context;
import android.os.Bundle;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public final class OplusNecManager {
    public static final String EVENT_ID = "evt_id";
    public static final String NEC_ACTION = "com.oplus.telephony.action.ACTION_REPORT_NEC";
    public static final String NEC_BROADCAST_PERMISSION = "oplus.permission.OPLUS_COMPONENT_SAFE";
    public static final String NEC_DATA = "nec_data";
    public static final String SLOT_ID = "slot_id";
    private static OplusNecManager sInstance;
    private Context mContext;
    private OplusNecInternalManager mInternalManager;

    public static OplusNecManager getInstance(Context c) {
        OplusNecManager oplusNecManager;
        synchronized (OplusNecManager.class) {
            if (sInstance == null) {
                sInstance = new OplusNecManager(c);
            }
            oplusNecManager = sInstance;
        }
        return oplusNecManager;
    }

    private OplusNecManager(Context context) {
        this.mContext = context;
        this.mInternalManager = OplusNecInternalManager.getInstance(this.mContext);
    }

    public void notifyNwDiagnoseInitComplete() {
        this.mInternalManager.notifyNwDiagnoseInitComplete();
    }

    public void broadcastNecEvent(int slotId, int eventId, Bundle data) {
        this.mInternalManager.broadcastNecEvent(slotId, eventId, data);
    }

    public void broadcastDataConnect(int slotId, String type) {
        this.mInternalManager.broadcastDataConnect(slotId, type);
    }

    public void broadcastOlkKeylog(int slotId, Bundle data) {
        this.mInternalManager.broadcastOlkKeylog(slotId, data);
    }

    public void broadcastDataConnectResult(int slotId, String type, boolean success) {
        this.mInternalManager.broadcastDataConnectResult(slotId, type, success);
    }

    public void broadcastDataDisconnect(int slotId, String type) {
        this.mInternalManager.broadcastDataDisconnect(slotId, type);
    }

    public void broadcastDataDisconnectComplete(int slotId, String type) {
        this.mInternalManager.broadcastDataDisconnectComplete(slotId, type);
    }

    public void broadcastDataCallInternetProtocolType(int slotId, int protocol) {
        this.mInternalManager.broadcastDataCallInternetProtocolType(slotId, protocol);
    }

    public void broadcastNoDataIconError(int slotId, int errorcode, int protocol, String cause) {
        this.mInternalManager.broadcastNoDataIconError(slotId, errorcode, protocol, cause);
    }

    public void broadcastNoDataFlowError(int slotId, int errorcode, String mNoDataFlowReason) {
        this.mInternalManager.broadcastNoDataFlowError(slotId, errorcode, mNoDataFlowReason);
    }

    public void broadcastNoDataFlowRecoveryError(int slotId, int errorcode, String recovery) {
        this.mInternalManager.broadcastNoDataFlowRecoveryError(slotId, errorcode, recovery);
    }

    public void broadcastFastRecoveryEvent(int slotId, int errorcode, String event) {
        this.mInternalManager.broadcastFastRecoveryEvent(slotId, errorcode, event);
    }

    public void broadcastSlowDataFlowError(int slotId, int errorcode, String score) {
        this.mInternalManager.broadcastSlowDataFlowError(slotId, errorcode, score);
    }

    public void broadcastSlowDataFlowRecovery(int slotId, int errorcode, String score) {
        this.mInternalManager.broadcastSlowDataFlowRecovery(slotId, errorcode, score);
    }

    public void broadcastGameLargeDelayError(int slotId, int errorcode, String gameError) {
        this.mInternalManager.broadcastGameLargeDelayError(slotId, errorcode, gameError);
    }

    public void broadcastLimitState(int slotId, boolean limitState) {
        this.mInternalManager.broadcastLimitState(slotId, limitState);
    }

    public void broadcastScanQrCodeStats(int slotId, int errorcode, String QrSuccess) {
        this.mInternalManager.broadcastScanQrCodeStats(slotId, errorcode, QrSuccess);
    }

    public void broadcastPreferredNetworkMode(int slotId, int preferredMode) {
        this.mInternalManager.broadcastPreferredNetworkMode(slotId, preferredMode);
    }

    public void broadcastDataEnabledChanged(int slotId, boolean enabled) {
        this.mInternalManager.broadcastDataEnabledChanged(slotId, enabled);
    }

    public void broadcastLostConnectionReason(int slotId, int errorcode, int lostReason) {
        this.mInternalManager.broadcastLostConnectionReason(slotId, errorcode, lostReason);
    }

    public void broadcastAnrEventStat(int slotId, int errorcode, String anrEventStat) {
        this.mInternalManager.broadcastAnrEventStat(slotId, errorcode, anrEventStat);
    }

    public void broadcastHangUpDelayTimer(int slotId, long millis, int csOrIms) {
        this.mInternalManager.broadcastHangUpDelayTimer(slotId, millis, csOrIms);
    }

    public void broadcastCdmaResetActiveTimer(int slotId, int networkType) {
        this.mInternalManager.broadcastCdmaResetActiveTimer(slotId, networkType);
    }

    public void broadcastPreciseCallStateChanged(int slotId, int ring, int foreground, int background, int cause, int preciseCause, int disconnectState) {
        this.mInternalManager.broadcastPreciseCallStateChanged(slotId, ring, foreground, background, cause, preciseCause, disconnectState);
    }

    public void broadcastSrvccStateChanged(int slotId, int srvccState) {
        this.mInternalManager.broadcastSrvccStateChanged(slotId, srvccState);
    }

    public void broadcastCallError(int slotId, int event, int cause, int preciseCause, String desc, boolean isImsCall, boolean isIncoming) {
        this.mInternalManager.broadcastCallError(slotId, event, cause, preciseCause, desc, isImsCall, isIncoming);
    }

    public void broadcastVolteCallKeylog(int slotId, int event, String desc) {
        this.mInternalManager.broadcastVolteCallKeylog(slotId, event, desc);
    }

    public void broadcastImsRegisterState(int slotId, boolean imsRegisterState) {
        this.mInternalManager.broadcastImsRegisterState(slotId, imsRegisterState);
    }

    public void broadcastVolteVopsOrSettingChanged(int slotId, int event, boolean isVolteEnabled) {
        this.mInternalManager.broadcastVolteVopsOrSettingChanged(slotId, event, isVolteEnabled);
    }

    public void broadcastRegInfoChanged(int voiceRegState, int voiceNetworkType, int dataRegState, int dataNetworkType, int slotId) {
        this.mInternalManager.broadcastRegInfoChanged(voiceRegState, voiceNetworkType, dataRegState, dataNetworkType, slotId);
    }

    public void broadcastImsNetworkStateChanged(int phoneId, int errorCode, String errorMessage, int regState, int imsRat) {
        this.mInternalManager.broadcastImsNetworkStateChanged(phoneId, errorCode, errorMessage, regState, imsRat);
    }

    public void broadcastOnlineMeeting(int slotId, int errorcode, String record) {
        this.mInternalManager.broadcastOnlineMeeting(slotId, errorcode, record);
    }

    public void broadcastScreenShare(int phoneId) {
        this.mInternalManager.broadcastScreenShare(phoneId);
    }

    public void broadcastScreenTouch(int phoneId, int screenTouchCount, int screenTouchSuccCount) {
        this.mInternalManager.broadcastScreenTouch(phoneId, screenTouchCount, screenTouchSuccCount);
    }

    public void broadcastNetworkDiagnosis(int slotId, Bundle data) {
        this.mInternalManager.broadcastNetworkDiagnosis(slotId, data);
    }

    public void broadcastDispatchedSmsId(int slotId, int errorCode, long messageId, boolean isWapPush, boolean isClass0, String packageName) {
        this.mInternalManager.broadcastDispatchedSmsId(slotId, errorCode, messageId, isWapPush, isClass0, packageName);
    }

    public void broadcastDispatchedMoSmsId(int slotId, int eventId, String networkType, int rat, int errorType, int errorCode, String success) {
        this.mInternalManager.broadcastDispatchedMoSmsId(slotId, eventId, networkType, rat, errorType, errorCode, success);
    }
}
