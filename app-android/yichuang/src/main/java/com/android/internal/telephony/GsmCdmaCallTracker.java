package com.android.internal.telephony;

import android.compat.annotation.UnsupportedAppUsage;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.internal.telephony.sysprop.TelephonyProperties;
import android.os.AsyncResult;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.PersistableBundle;
import android.telephony.CarrierConfigManager;
import android.telephony.CellLocation;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.emergency.EmergencyNumber;
import android.telephony.gsm.GsmCellLocation;
import android.util.EventLog;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.Call;
import com.android.internal.telephony.CommandException;
import com.android.internal.telephony.DriverCall;
import com.android.internal.telephony.PhoneConstants;
import com.android.internal.telephony.PhoneInternalInterface;
import com.android.internal.telephony.cdma.CdmaCallWaitingNotification;
import com.android.internal.telephony.domainselection.DomainSelectionResolver;
import com.android.internal.telephony.flags.FeatureFlags;
import com.android.internal.telephony.metrics.TelephonyMetrics;
import com.android.telephony.Rlog;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class GsmCdmaCallTracker extends CallTracker {
    private static String FROM_DESC = "TELE_FWK_GsmCdmaCallTracker,";
    public static final int MAX_CONNECTIONS_GSM = 19;
    private int m3WayCallFlashDelay;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public GsmCdmaCall mBackgroundCall;
    private RegistrantList mCallWaitingRegistrants;

    @VisibleForTesting
    public GsmCdmaConnection[] mConnections;
    private boolean mDesiredMute;
    private ArrayList<GsmCdmaConnection> mDroppedDuringPoll;
    private BroadcastReceiver mEcmExitReceiver;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public GsmCdmaCall mForegroundCall;
    private boolean mHangupPendingMO;
    protected IOplusGsmCdmaCallTracker mInterfaceImpl;
    private boolean mIsInEmergencyCall;
    private TelephonyMetrics mMetrics;
    private int mPendingCallClirMode;
    private boolean mPendingCallInEcm;
    private UUSInfo mPendingCallUusInfo;
    private boolean mPendingExitEcbmReq;
    private boolean mPendingExitScbmReq;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private GsmCdmaConnection mPendingMO;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public GsmCdmaPhone mPhone;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public GsmCdmaCall mRingingCall;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public PhoneConstants.State mState;
    private RegistrantList mVoiceCallEndedRegistrants;
    private RegistrantList mVoiceCallStartedRegistrants;
    private IGsmCdmaCallTrackerWrapper mWrapper;

    protected void onBeforeDisconnectPendingHandOverConnection() {
    }

    protected void onCallStateIdle(Phone phone) {
    }

    protected void onCallStateOffhook() {
    }

    protected boolean onCheckHoConnection(Connection connection, int i) {
        return false;
    }

    protected boolean onCheckIfIgnoreInternalClearDisconnected() {
        return false;
    }

    protected void onDoHandupPendingMoException() {
    }

    protected void onDoHangupPendingMo() {
    }

    protected boolean onGetCallListDone(List list) {
        return false;
    }

    protected void onGsmDialBeforeHoldActiveCall() {
    }

    protected void onGsmDialInvalidNumber() {
    }

    protected boolean onHandleDroppedConnectionDuringPoll(Throwable th, int i) {
        return false;
    }

    protected void onHandlePollCallsStart() {
    }

    protected void onHangupPendingMo() {
    }

    protected boolean onSetHasAnyCallDisconnected(Throwable th, GsmCdmaConnection gsmCdmaConnection, boolean z) {
        return z;
    }

    protected boolean onSetWasDisconnected(Throwable th, boolean z) {
        return z;
    }

    public GsmCdmaCallTracker(GsmCdmaPhone gsmCdmaPhone, FeatureFlags featureFlags) {
        super(featureFlags);
        this.mVoiceCallEndedRegistrants = new RegistrantList();
        this.mVoiceCallStartedRegistrants = new RegistrantList();
        this.mDroppedDuringPoll = new ArrayList<>(19);
        this.mRingingCall = new GsmCdmaCall(this);
        this.mForegroundCall = new GsmCdmaCall(this);
        this.mBackgroundCall = new GsmCdmaCall(this);
        this.mDesiredMute = false;
        this.mState = PhoneConstants.State.IDLE;
        this.mMetrics = TelephonyMetrics.getInstance();
        this.mCallWaitingRegistrants = new RegistrantList();
        this.mEcmExitReceiver = new BroadcastReceiver() { // from class: com.android.internal.telephony.GsmCdmaCallTracker.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                if (intent.getAction().equals("android.intent.action.EMERGENCY_CALLBACK_MODE_CHANGED")) {
                    boolean booleanExtra = intent.getBooleanExtra("android.telephony.extra.PHONE_IN_ECM_STATE", false);
                    GsmCdmaCallTracker.this.log("Received ACTION_EMERGENCY_CALLBACK_MODE_CHANGED isInEcm = " + booleanExtra);
                    if (booleanExtra) {
                        return;
                    }
                    ArrayList<Connection> arrayList = new ArrayList();
                    arrayList.addAll(GsmCdmaCallTracker.this.mRingingCall.getConnections());
                    arrayList.addAll(GsmCdmaCallTracker.this.mForegroundCall.getConnections());
                    arrayList.addAll(GsmCdmaCallTracker.this.mBackgroundCall.getConnections());
                    if (GsmCdmaCallTracker.this.mPendingMO != null) {
                        arrayList.add(GsmCdmaCallTracker.this.mPendingMO);
                    }
                    for (Connection connection : arrayList) {
                        if (connection != null) {
                            connection.onExitedEcmMode();
                        }
                    }
                }
            }
        };
        this.mWrapper = new GsmCdmaCallTrackerWrapper();
        if (TelephonyCapabilities.minimalTelephonyCdmCheck(this.mFeatureFlags) && !gsmCdmaPhone.getContext().getPackageManager().hasSystemFeature("android.hardware.telephony.calling")) {
            throw new UnsupportedOperationException("GsmCdmaCallTracker requires calling");
        }
        this.mPhone = gsmCdmaPhone;
        CommandsInterface commandsInterface = gsmCdmaPhone.mCi;
        this.mCi = commandsInterface;
        commandsInterface.registerForCallStateChanged(this, 2, null);
        this.mCi.registerForOn(this, 9, null);
        this.mCi.registerForNotAvailable(this, 10, null);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.EMERGENCY_CALLBACK_MODE_CHANGED");
        this.mPhone.getContext().registerReceiver(this.mEcmExitReceiver, intentFilter);
        updatePhoneType(true);
        this.mInterfaceImpl = (IOplusGsmCdmaCallTracker) OplusTelephonyFactory.getInstance().getFeature(IOplusGsmCdmaCallTracker.DEFAULT, this);
    }

    public void updatePhoneType() {
        if (this.mInterfaceImpl.isNeedUpdatePhoneType()) {
            updatePhoneType(false);
        }
    }

    private void updatePhoneType(boolean z) {
        if (!z) {
            reset();
            if (!this.mInterfaceImpl.onCheckIfDisablePollCallAfterReset()) {
                pollCallsWhenSafe();
            }
        }
        if (this.mPhone.isPhoneTypeGsm()) {
            this.mConnections = new GsmCdmaConnection[19];
            this.mCi.unregisterForCallWaitingInfo(this);
            return;
        }
        this.mConnections = new GsmCdmaConnection[8];
        this.mPendingCallInEcm = false;
        this.mIsInEmergencyCall = false;
        this.mPendingCallClirMode = 0;
        this.mPendingCallUusInfo = null;
        this.mPhone.setEcmCanceledForEmergency(false);
        this.m3WayCallFlashDelay = 0;
        this.mCi.registerForCallWaitingInfo(this, 15, null);
    }

    private void reset() {
        Rlog.d("GsmCdmaCallTracker", "reset");
        for (GsmCdmaConnection gsmCdmaConnection : this.mConnections) {
            if (gsmCdmaConnection != null) {
                if (this.mInterfaceImpl.onCheckIfSendDisconnected()) {
                    gsmCdmaConnection.onDisconnect(36);
                }
                gsmCdmaConnection.dispose();
            }
        }
        if (this.mPendingMO != null) {
            if (this.mInterfaceImpl.onCheckIfSendDisconnected()) {
                this.mPendingMO.onDisconnect(36);
            }
            this.mPendingMO.dispose();
        }
        this.mConnections = null;
        this.mPendingMO = null;
        clearDisconnected();
        this.mInterfaceImpl.resetGwsdCall();
    }

    private boolean isPhoneInEcbm() {
        return EcbmHandler.getInstance() != null && EcbmHandler.getInstance().isInEcm();
    }

    private boolean canExitScbm() {
        return this.mPhone.isInScbm() && this.mPhone.isExitScbmFeatureSupported();
    }

    private boolean isPhoneInEmergencyMode() {
        return isPhoneInEcbm() || canExitScbm();
    }

    protected void finalize() {
        Rlog.d("GsmCdmaCallTracker", "GsmCdmaCallTracker finalized");
    }

    @Override // com.android.internal.telephony.CallTracker
    public void registerForVoiceCallStarted(Handler handler, int i, Object obj) {
        Registrant registrant = new Registrant(handler, i, obj);
        this.mVoiceCallStartedRegistrants.add(registrant);
        if (this.mState != PhoneConstants.State.IDLE) {
            registrant.notifyRegistrant(new AsyncResult((Object) null, (Object) null, (Throwable) null));
        }
    }

    @Override // com.android.internal.telephony.CallTracker
    public void unregisterForVoiceCallStarted(Handler handler) {
        this.mVoiceCallStartedRegistrants.remove(handler);
    }

    @Override // com.android.internal.telephony.CallTracker
    public void registerForVoiceCallEnded(Handler handler, int i, Object obj) {
        this.mVoiceCallEndedRegistrants.add(new Registrant(handler, i, obj));
    }

    @Override // com.android.internal.telephony.CallTracker
    public void unregisterForVoiceCallEnded(Handler handler) {
        this.mVoiceCallEndedRegistrants.remove(handler);
    }

    public void registerForCallWaiting(Handler handler, int i, Object obj) {
        this.mCallWaitingRegistrants.add(new Registrant(handler, i, obj));
    }

    public void unregisterForCallWaiting(Handler handler) {
        this.mCallWaitingRegistrants.remove(handler);
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private void fakeHoldForegroundBeforeDial() {
        Iterator<Connection> it = this.mForegroundCall.getConnections().iterator();
        while (it.hasNext()) {
            ((GsmCdmaConnection) it.next()).fakeHoldBeforeDial();
        }
    }

    private void exitEmergencyMode() {
        boolean isPhoneInEcbm = isPhoneInEcbm();
        boolean canExitScbm = canExitScbm();
        if (isPhoneInEcbm) {
            EcbmHandler ecbmHandler = EcbmHandler.getInstance();
            try {
                ecbmHandler.exitEmergencyCallbackMode();
            } catch (Exception e) {
                e.printStackTrace();
            }
            ecbmHandler.setOnEcbModeExitResponse(this, 14, null);
            this.mPendingExitEcbmReq = true;
        }
        if (canExitScbm) {
            try {
                this.mPhone.exitScbm();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            this.mPhone.setOnScbmExitResponse(this, 46, null);
            this.mPendingExitScbmReq = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0130 A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:3:0x0001, B:5:0x000b, B:6:0x0026, B:8:0x003d, B:11:0x004a, B:12:0x004d, B:15:0x0050, B:17:0x005a, B:19:0x0086, B:20:0x00ad, B:22:0x00d0, B:24:0x00dc, B:27:0x00eb, B:32:0x00f9, B:33:0x012c, B:35:0x0130, B:36:0x0137, B:40:0x0103, B:41:0x0121, B:42:0x0143, B:43:0x016f), top: B:2:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized com.android.internal.telephony.Connection dialGsm(java.lang.String r13, com.android.internal.telephony.PhoneInternalInterface.DialArgs r14) throws com.android.internal.telephony.CallStateException {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.GsmCdmaCallTracker.dialGsm(java.lang.String, com.android.internal.telephony.PhoneInternalInterface$DialArgs):com.android.internal.telephony.Connection");
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private void handleEcmTimer(int i) {
        this.mPhone.handleTimerInEmergencyCallbackMode(i);
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private void disableDataCallInEmergencyCall(String str) {
        if (((TelephonyManager) this.mPhone.getContext().getSystemService("phone")).isEmergencyNumber(str)) {
            log("disableDataCallInEmergencyCall");
            setIsInEmergencyCall();
        }
    }

    public void setIsInEmergencyCall() {
        this.mIsInEmergencyCall = true;
        this.mPhone.notifyEmergencyCallRegistrants(true);
        this.mPhone.sendEmergencyCallStateChange(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0077, code lost:
    
        if ("vi".equals(r0) == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0079, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0089, code lost:
    
        if ("us".equals(r0) == false) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.android.internal.telephony.Connection dialCdma(java.lang.String r18, com.android.internal.telephony.PhoneInternalInterface.DialArgs r19) throws com.android.internal.telephony.CallStateException {
        /*
            Method dump skipped, instructions count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.GsmCdmaCallTracker.dialCdma(java.lang.String, com.android.internal.telephony.PhoneInternalInterface$DialArgs):com.android.internal.telephony.Connection");
    }

    private Connection dialThreeWay(String str, PhoneInternalInterface.DialArgs dialArgs) {
        Bundle bundle = dialArgs.intentExtras;
        if (this.mForegroundCall.isIdle()) {
            return null;
        }
        disableDataCallInEmergencyCall(str);
        this.mPendingMO = onCreateGsmCdmaConnection(this.mPhone, str, this, this.mForegroundCall, dialArgs);
        if (bundle != null) {
            Rlog.d("GsmCdmaCallTracker", "dialThreeWay - emergency dialer " + bundle.getBoolean("android.telecom.extra.IS_USER_INTENT_EMERGENCY_CALL"));
            this.mPendingMO.setHasKnownUserIntentEmergency(bundle.getBoolean("android.telecom.extra.IS_USER_INTENT_EMERGENCY_CALL"));
        }
        PersistableBundle configForSubId = ((CarrierConfigManager) this.mPhone.getContext().getSystemService("carrier_config")).getConfigForSubId(this.mPhone.getSubId());
        if (configForSubId != null) {
            this.m3WayCallFlashDelay = configForSubId.getInt("cdma_3waycall_flash_delay_int");
        } else {
            this.m3WayCallFlashDelay = 0;
        }
        if (this.m3WayCallFlashDelay > 0) {
            this.mCi.sendCDMAFeatureCode(PhoneConfigurationManager.SSSS, obtainMessage(20));
        } else {
            this.mCi.sendCDMAFeatureCode(this.mPendingMO.getAddress(), obtainMessage(16));
        }
        return this.mPendingMO;
    }

    public Connection dial(String str, PhoneInternalInterface.DialArgs dialArgs) throws CallStateException {
        if (isPhoneTypeGsm()) {
            return dialGsm(str, dialArgs);
        }
        return dialCdma(str, dialArgs);
    }

    public Connection dialGsm(String str, UUSInfo uUSInfo, Bundle bundle) throws CallStateException {
        return dialGsm(str, new PhoneInternalInterface.DialArgs.Builder().setUusInfo(uUSInfo).setClirMode(0).setIntentExtras(bundle).build());
    }

    public Connection dialGsm(String str, int i, UUSInfo uUSInfo, Bundle bundle) throws CallStateException {
        return dialGsm(str, new PhoneInternalInterface.DialArgs.Builder().setClirMode(i).setUusInfo(uUSInfo).setIntentExtras(bundle).build());
    }

    public void acceptCall() throws CallStateException {
        if (this.mRingingCall.getState() == Call.State.INCOMING) {
            Rlog.i("phone", "acceptCall: incoming...");
            setMute(false);
            this.mPhone.getVoiceCallSessionStats().onRilAcceptCall(this.mRingingCall.getConnections());
            this.mInterfaceImpl.setPendingAccept(true);
            this.mCi.acceptCall(obtainCompleteMessage(IOplusGsmCdmaCallTracker.EVENT_ACCEPT_COMPLETE));
            return;
        }
        if (this.mRingingCall.getState() == Call.State.WAITING) {
            if (!this.mInterfaceImpl.checkIfHangupOngoing()) {
                this.mInterfaceImpl.setSwitchAccpet(true);
                if (isPhoneTypeGsm()) {
                    setMute(false);
                } else {
                    GsmCdmaConnection gsmCdmaConnection = (GsmCdmaConnection) this.mRingingCall.getLatestConnection();
                    gsmCdmaConnection.updateParent(this.mRingingCall, this.mForegroundCall);
                    gsmCdmaConnection.onConnectedInOrOut();
                    updatePhoneState();
                }
                switchWaitingOrHoldingAndActive();
                return;
            }
            this.mInterfaceImpl.setPendingSwitch(true);
            return;
        }
        throw new CallStateException("phone not ringing");
    }

    public void rejectCall() throws CallStateException {
        if (this.mRingingCall.getState().isRinging()) {
            this.mCi.rejectCall(obtainCompleteMessage());
            return;
        }
        throw new CallStateException("phone not ringing");
    }

    private void flashAndSetGenericTrue() {
        this.mCi.sendCDMAFeatureCode(PhoneConfigurationManager.SSSS, obtainMessage(8));
        this.mPhone.notifyPreciseCallStateChanged();
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public void switchWaitingOrHoldingAndActive() throws CallStateException {
        if (this.mRingingCall.getState() == Call.State.INCOMING) {
            throw new CallStateException("cannot be in the incoming state");
        }
        if (isPhoneTypeGsm()) {
            onSwitchWaitingOrHoldingAndActive();
        } else if (this.mForegroundCall.getConnectionsCount() > 1) {
            flashAndSetGenericTrue();
        } else {
            this.mCi.sendCDMAFeatureCode(PhoneConfigurationManager.SSSS, obtainMessage(8));
        }
    }

    public void conference() {
        if (isPhoneTypeGsm()) {
            this.mCi.conference(obtainCompleteMessage(11));
        } else {
            flashAndSetGenericTrue();
        }
    }

    public void explicitCallTransfer() {
        this.mCi.explicitCallTransfer(obtainCompleteMessage(13));
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public void clearDisconnected() {
        internalClearDisconnected();
        updatePhoneState();
        this.mPhone.notifyPreciseCallStateChanged();
    }

    public boolean canConference() {
        return this.mForegroundCall.getState() == Call.State.ACTIVE && this.mBackgroundCall.getState() == Call.State.HOLDING && !this.mBackgroundCall.isFull() && !this.mForegroundCall.isFull();
    }

    public void checkForDialIssues(boolean z) throws CallStateException {
        boolean booleanValue = TelephonyProperties.disable_call().orElse(Boolean.FALSE).booleanValue();
        if (this.mCi.getRadioState() != 1) {
            this.mInterfaceImpl.broadcastMoMtFailureEvent(this.mPhone.getPhoneId(), "MoFailureEvent", FROM_DESC + "checkForDialIssues," + OemConstant.MO_FAIL_GCCT_RADIO_POWER_OFF);
            throw new CallStateException(2, "Modem not powered");
        }
        if (booleanValue) {
            this.mInterfaceImpl.broadcastMoMtFailureEvent(this.mPhone.getPhoneId(), "MoFailureEvent", FROM_DESC + "checkForDialIssues," + OemConstant.MO_FAIL_GCCT_PROP_DISABLE_CALL);
            throw new CallStateException(5, "Calling disabled via ro.telephony.disable-call property");
        }
        if (this.mPendingMO != null) {
            this.mInterfaceImpl.broadcastMoMtFailureEvent(this.mPhone.getPhoneId(), "MoFailureEvent", FROM_DESC + "checkForDialIssues," + OemConstant.MO_FAIL_GCCT_ALREADY_DIALING);
            throw new CallStateException(3, "A call is already dialing.");
        }
        if (this.mRingingCall.isRinging()) {
            this.mInterfaceImpl.broadcastMoMtFailureEvent(this.mPhone.getPhoneId(), "MoFailureEvent", FROM_DESC + "checkForDialIssues," + OemConstant.MO_FAIL_GCCT_ALREADY_RINGING);
            throw new CallStateException(4, "Can't call while a call is ringing.");
        }
        if (isPhoneTypeGsm() && this.mForegroundCall.getState().isAlive() && this.mBackgroundCall.getState().isAlive()) {
            this.mInterfaceImpl.broadcastMoMtFailureEvent(this.mPhone.getPhoneId(), "MoFailureEvent", FROM_DESC + "checkForDialIssues," + OemConstant.MO_FAIL_GCCT_GSM_TOO_MANY_CALLS);
            throw new CallStateException(6, "There is already a foreground and background call.");
        }
        if (!isPhoneTypeGsm() && this.mForegroundCall.getState().isAlive() && this.mForegroundCall.getState() != Call.State.ACTIVE && this.mBackgroundCall.getState().isAlive()) {
            this.mInterfaceImpl.broadcastMoMtFailureEvent(this.mPhone.getPhoneId(), "MoFailureEvent", FROM_DESC + "checkForDialIssues," + OemConstant.MO_FAIL_GCCT_CDMA_TOO_MANY_CALLS);
            throw new CallStateException(6, "There is already a foreground and background call.");
        }
        if (!z && isInOtaspCall()) {
            this.mInterfaceImpl.broadcastMoMtFailureEvent(this.mPhone.getPhoneId(), "MoFailureEvent", FROM_DESC + "checkForDialIssues," + OemConstant.MO_FAIL_GCCT_OTASP_PROVISIONING_IN_PROCESS);
            throw new CallStateException(7, "OTASP provisioning is in process.");
        }
        if (this.mInterfaceImpl.checkIfHangupOngoing()) {
            this.mInterfaceImpl.broadcastMoMtFailureEvent(this.mPhone.getPhoneId(), "MoFailureEvent", FROM_DESC + "checkForDialIssues," + OemConstant.MO_FAIL_GCCT_HANGUP_CONN);
            throw new CallStateException("There is a mHangupConn call");
        }
        if (((IOplusPhone) OplusTelephonyFactory.getFeatureFromCache(getPhone().getPhoneId(), IOplusPhone.DEFAULT)).isSRVCC()) {
            this.mInterfaceImpl.broadcastMoMtFailureEvent(this.mPhone.getPhoneId(), "MoFailureEvent", FROM_DESC + "checkForDialIssues," + OemConstant.MO_FAIL_GCCT_SRVCC_ONGOING);
            throw new CallStateException("SRVCC was ongoing");
        }
    }

    public boolean canTransfer() {
        if (isPhoneTypeGsm()) {
            return (this.mForegroundCall.getState() == Call.State.ACTIVE || this.mForegroundCall.getState() == Call.State.ALERTING || this.mForegroundCall.getState() == Call.State.DIALING) && this.mBackgroundCall.getState() == Call.State.HOLDING;
        }
        Rlog.e("GsmCdmaCallTracker", "canTransfer: not possible in CDMA");
        return false;
    }

    private void internalClearDisconnected() {
        this.mRingingCall.clearDisconnected();
        this.mForegroundCall.clearDisconnected();
        this.mBackgroundCall.clearDisconnected();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public Message obtainCompleteMessage() {
        return obtainCompleteMessage(4);
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private Message obtainCompleteMessage(int i) {
        this.mPendingOperations++;
        this.mLastRelevantPoll = null;
        this.mNeedsPoll = true;
        return obtainMessage(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void operationComplete() {
        int i = this.mPendingOperations - 1;
        this.mPendingOperations = i;
        if (i == 0 && this.mNeedsPoll) {
            Message obtainMessage = obtainMessage(1);
            this.mLastRelevantPoll = obtainMessage;
            this.mCi.getCurrentCalls(obtainMessage);
        } else if (i < 0) {
            Rlog.e("GsmCdmaCallTracker", "GsmCdmaCallTracker.pendingOperations < 0");
            this.mPendingOperations = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public void updatePhoneState() {
        PhoneConstants.State state = this.mState;
        if (this.mRingingCall.isRinging()) {
            this.mState = PhoneConstants.State.RINGING;
        } else if (this.mPendingMO != null || !this.mForegroundCall.isIdle() || !this.mBackgroundCall.isIdle()) {
            this.mInterfaceImpl.onCallStateOffhook();
            this.mState = PhoneConstants.State.OFFHOOK;
        } else {
            Phone imsPhone = this.mPhone.getImsPhone();
            if (this.mState == PhoneConstants.State.OFFHOOK && imsPhone != null) {
                imsPhone.callEndCleanupHandOverCallIfAny();
            }
            this.mInterfaceImpl.onCallStateIdle(imsPhone);
            this.mState = PhoneConstants.State.IDLE;
        }
        PhoneConstants.State state2 = this.mState;
        PhoneConstants.State state3 = PhoneConstants.State.IDLE;
        if (state2 == state3 && state != state2) {
            this.mVoiceCallEndedRegistrants.notifyRegistrants(new AsyncResult((Object) null, (Object) null, (Throwable) null));
            Rlog.d("GsmCdmaCallTracker", "setHangupByMaster false, when Phone state is IDLE");
            this.mInterfaceImpl.setHangupByMaster(false);
        } else if (state == state3 && state != state2) {
            this.mVoiceCallStartedRegistrants.notifyRegistrants(new AsyncResult((Object) null, (Object) null, (Throwable) null));
        }
        log("update phone state, old=" + state + " new=" + this.mState);
        if (this.mState != state) {
            this.mPhone.notifyPhoneStateChanged();
            this.mMetrics.writePhoneState(this.mPhone.getPhoneId(), this.mState);
        }
        this.mInterfaceImpl.handlePhoneStateChanged(this, state, this.mState);
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ed, code lost:
    
        r22.mHangupPendingMO = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f4, code lost:
    
        if (isPhoneTypeGsm() != false) goto L274;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00fc, code lost:
    
        if (r22.mPhone.isEcmCanceledForEmergency() == false) goto L274;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00fe, code lost:
    
        r22.mPhone.handleTimerInEmergencyCallbackMode(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0104, code lost:
    
        log("poll: hangupPendingMO, hangup conn " + r10);
        onDoHangupPendingMo();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0121, code lost:
    
        if (r22.mInterfaceImpl.checkIfHangupOngoing() == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x012f, code lost:
    
        if (r22.mInterfaceImpl.getHangupConnIndex() == r22.mConnections[r10].mIndex) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0131, code lost:
    
        hangup(r22.mConnections[r10]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0139, code lost:
    
        com.android.telephony.Rlog.e("GsmCdmaCallTracker", "unexpected error on hangup");
        r22.mInterfaceImpl.broadcastMoMtFailureEvent(r22.mPhone.getPhoneId(), "MtFailureEvent", com.android.internal.telephony.GsmCdmaCallTracker.FROM_DESC + "handlePollCalls," + com.android.internal.telephony.OemConstant.MT_FAIL_HANGUP_UNEXPECTED_ERROR);
        onDoHandupPendingMoException();
     */
    /* JADX WARN: Removed duplicated region for block: B:149:0x044a A[Catch: all -> 0x0011, TryCatch #0 {all -> 0x0011, blocks: (B:4:0x0005, B:6:0x000c, B:7:0x0045, B:9:0x004d, B:13:0x0074, B:14:0x008d, B:16:0x0092, B:18:0x0096, B:20:0x00a4, B:25:0x00b5, B:27:0x00b9, B:29:0x00bf, B:31:0x00e2, B:32:0x00e9, B:39:0x00ed, B:41:0x00f6, B:43:0x00fe, B:45:0x0104, B:47:0x0123, B:51:0x0131, B:53:0x0139, B:37:0x048e, B:54:0x016a, B:57:0x01dd, B:59:0x01ef, B:61:0x01f3, B:63:0x01f9, B:64:0x0208, B:66:0x0233, B:67:0x023a, B:69:0x0240, B:70:0x0246, B:72:0x024c, B:74:0x0278, B:79:0x0299, B:81:0x02ac, B:83:0x02b6, B:84:0x02d9, B:85:0x02c2, B:87:0x02c8, B:89:0x02d4, B:90:0x0201, B:91:0x02df, B:93:0x02f1, B:95:0x02f7, B:97:0x0301, B:98:0x0306, B:106:0x0317, B:108:0x031d, B:109:0x03de, B:111:0x0329, B:112:0x0333, B:114:0x0339, B:116:0x0360, B:117:0x036a, B:119:0x0370, B:121:0x0397, B:123:0x03a2, B:125:0x03cd, B:127:0x03d5, B:128:0x03db, B:131:0x03e9, B:133:0x03ef, B:135:0x03f5, B:137:0x03fb, B:139:0x040f, B:142:0x0419, B:147:0x0444, B:149:0x044a, B:153:0x0455, B:156:0x0463, B:158:0x0467, B:160:0x047e, B:172:0x0496, B:175:0x049e, B:176:0x04a1, B:178:0x04a5, B:180:0x04ad, B:182:0x04e1, B:184:0x04e5, B:185:0x04e8, B:187:0x0504, B:189:0x0528, B:190:0x0534, B:191:0x0544, B:193:0x0554, B:197:0x05df, B:204:0x05fa, B:209:0x0565, B:211:0x056c, B:213:0x0576, B:216:0x057e, B:219:0x05b9, B:222:0x05be, B:227:0x05c8, B:230:0x05db, B:232:0x05fe, B:234:0x0604, B:236:0x0626, B:237:0x0632, B:238:0x0640, B:240:0x0646, B:242:0x0676, B:244:0x0680, B:245:0x067b, B:248:0x0684, B:250:0x068c, B:254:0x06a5, B:256:0x06aa, B:259:0x06b2, B:261:0x06bd, B:262:0x06ce, B:263:0x06d2, B:265:0x06d8, B:268:0x06e4, B:271:0x0708, B:277:0x070e, B:279:0x071e, B:284:0x0735, B:286:0x073d, B:288:0x0745, B:291:0x0729, B:292:0x069c, B:294:0x06a2, B:295:0x04ec, B:297:0x04f5, B:298:0x0015, B:300:0x001b, B:301:0x074a), top: B:3:0x0005, inners: #1 }] */
    @Override // com.android.internal.telephony.CallTracker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected synchronized void handlePollCalls(android.os.AsyncResult r23) {
        /*
            Method dump skipped, instructions count: 1910
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.GsmCdmaCallTracker.handlePollCalls(android.os.AsyncResult):void");
    }

    private void updateMetrics(GsmCdmaConnection[] gsmCdmaConnectionArr) {
        ArrayList<GsmCdmaConnection> arrayList = new ArrayList<>();
        for (GsmCdmaConnection gsmCdmaConnection : gsmCdmaConnectionArr) {
            if (gsmCdmaConnection != null) {
                arrayList.add(gsmCdmaConnection);
            }
        }
        this.mMetrics.writeRilCallList(this.mPhone.getPhoneId(), arrayList, getNetworkCountryIso());
        this.mPhone.getVoiceCallSessionStats().onRilCallListChanged(arrayList);
    }

    private void handleRadioNotAvailable() {
        pollCallsWhenSafe();
    }

    public void hangup(GsmCdmaConnection gsmCdmaConnection) throws CallStateException {
        if (gsmCdmaConnection.mOwner != this) {
            throw new CallStateException("GsmCdmaConnection " + gsmCdmaConnection + "does not belong to GsmCdmaCallTracker " + this);
        }
        if (gsmCdmaConnection == this.mPendingMO) {
            if (this.mPhone.isEcmCanceledForEmergency()) {
                EcbmHandler.getInstance().handleTimerInEmergencyCallbackMode(0);
            }
            if (isPhoneTypeGsm()) {
                log("oppo.leon.hangup: set hangupPendingMO to true");
                this.mHangupPendingMO = true;
            } else {
                log("hangup conn with callId '-1' as there is no DIAL response yet ");
                this.mCi.hangupConnection(-1, obtainCompleteMessage());
                this.mPendingMO.onDisconnect(3);
                this.mPendingMO = null;
            }
            log("hangup: set hangupPendingMO to true");
            this.mHangupPendingMO = true;
            onHangupPendingMo();
        } else {
            if (!isPhoneTypeGsm()) {
                GsmCdmaCall call = gsmCdmaConnection.getCall();
                GsmCdmaCall gsmCdmaCall = this.mRingingCall;
                if (call == gsmCdmaCall && gsmCdmaCall.getState() == Call.State.WAITING) {
                    gsmCdmaConnection.onDisconnect(16);
                    updatePhoneState();
                    this.mPhone.notifyPreciseCallStateChanged();
                    return;
                }
            }
            try {
                this.mMetrics.writeRilHangup(this.mPhone.getPhoneId(), gsmCdmaConnection, gsmCdmaConnection.getGsmCdmaIndex(), getNetworkCountryIso());
                if (this.mInterfaceImpl.checkIfHangupOngoing() && this.mInterfaceImpl.getHangupConnIndex() == gsmCdmaConnection.mIndex) {
                    return;
                }
                this.mInterfaceImpl.setHangupConn(gsmCdmaConnection, gsmCdmaConnection.mIndex);
                this.mCi.hangupConnection(gsmCdmaConnection.getGsmCdmaIndex(), obtainCompleteMessage(102));
            } catch (CallStateException unused) {
                Rlog.w("GsmCdmaCallTracker", "GsmCdmaCallTracker WARN: hangup() on absent connection " + gsmCdmaConnection);
                this.mInterfaceImpl.resetHangupConn();
            }
        }
        Rlog.d("GsmCdmaCallTracker", "setHangupByMaster true, mInterfaceImpl=" + this.mInterfaceImpl);
        this.mInterfaceImpl.setHangupByMaster(true);
        gsmCdmaConnection.onHangupLocal();
    }

    public void separate(GsmCdmaConnection gsmCdmaConnection) throws CallStateException {
        if (gsmCdmaConnection.mOwner != this) {
            throw new CallStateException("GsmCdmaConnection " + gsmCdmaConnection + "does not belong to GsmCdmaCallTracker " + this);
        }
        try {
            this.mCi.separateConnection(gsmCdmaConnection.getGsmCdmaIndex(), obtainCompleteMessage(12));
        } catch (CallStateException unused) {
            Rlog.w("GsmCdmaCallTracker", "GsmCdmaCallTracker WARN: separate() on absent connection " + gsmCdmaConnection);
        }
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public void setMute(boolean z) {
        this.mDesiredMute = z;
        this.mCi.setMute(z, null);
    }

    public boolean getMute() {
        return this.mDesiredMute;
    }

    public void hangup(GsmCdmaCall gsmCdmaCall) throws CallStateException {
        if (gsmCdmaCall.getConnectionsCount() == 0) {
            throw new CallStateException("no connections in call");
        }
        GsmCdmaCall gsmCdmaCall2 = this.mRingingCall;
        if (gsmCdmaCall == gsmCdmaCall2) {
            if (this.mInterfaceImpl.isPeningAccept()) {
                this.mInterfaceImpl.setHangupCall(gsmCdmaCall);
                return;
            }
            log("(ringing) hangup waiting or background");
            logHangupEvent(gsmCdmaCall);
            Rlog.d("GsmCdmaCallTracker", "hangup ring call, setHangupByMaster true, mInterfaceImpl=" + this.mInterfaceImpl);
            this.mInterfaceImpl.setHangupByMaster(true);
            onHangupRingCall(gsmCdmaCall);
        } else if (gsmCdmaCall == this.mForegroundCall) {
            if (gsmCdmaCall.isDialingOrAlerting()) {
                log("(foregnd) hangup dialing or alerting...");
                hangup((GsmCdmaConnection) gsmCdmaCall.getConnections().get(0));
            } else if (isPhoneTypeGsm() && this.mRingingCall.isRinging()) {
                log("hangup all conns in active/background call, without affecting ringing call");
                this.mInterfaceImpl.onHangupGsmForegroundWithRingCall(gsmCdmaCall);
            } else if (!this.mForegroundCall.isMultiparty() && this.mBackgroundCall.isIdle() && ((this.mRingingCall.getState() == Call.State.IDLE || this.mRingingCall.getState() == Call.State.WAITING) && gsmCdmaCall.getConnections().size() == 1)) {
                log("(foregnd) leon hangup waiting/idle call");
                hangup((GsmCdmaConnection) gsmCdmaCall.getConnections().get(0));
            } else {
                logHangupEvent(gsmCdmaCall);
                this.mInterfaceImpl.onHangupForegroundActiveCall(gsmCdmaCall);
            }
        } else if (gsmCdmaCall == this.mBackgroundCall) {
            if (gsmCdmaCall2.isRinging()) {
                log("hangup all conns in background call");
                hangupAllConnections(gsmCdmaCall);
            } else {
                onHangupBackground(gsmCdmaCall);
            }
        } else {
            throw new RuntimeException("GsmCdmaCall " + gsmCdmaCall + "does not belong to GsmCdmaCallTracker " + this);
        }
        gsmCdmaCall.onHangupLocal();
        this.mPhone.notifyPreciseCallStateChanged();
    }

    private void logHangupEvent(GsmCdmaCall gsmCdmaCall) {
        int i;
        Iterator<Connection> it = gsmCdmaCall.getConnections().iterator();
        while (it.hasNext()) {
            GsmCdmaConnection gsmCdmaConnection = (GsmCdmaConnection) it.next();
            try {
                i = gsmCdmaConnection.getGsmCdmaIndex();
            } catch (CallStateException unused) {
                i = -1;
            }
            this.mMetrics.writeRilHangup(this.mPhone.getPhoneId(), gsmCdmaConnection, i, getNetworkCountryIso());
        }
    }

    public void hangupWaitingOrBackground() {
        log("hangupWaitingOrBackground");
        logHangupEvent(this.mBackgroundCall);
        this.mCi.hangupWaitingOrBackground(obtainCompleteMessage());
    }

    public void hangupForegroundResumeBackground() {
        log("hangupForegroundResumeBackground");
        this.mCi.hangupForegroundResumeBackground(obtainCompleteMessage());
    }

    public void hangupConnectionByIndex(GsmCdmaCall gsmCdmaCall, int i) throws CallStateException {
        Iterator<Connection> it = gsmCdmaCall.getConnections().iterator();
        while (it.hasNext()) {
            GsmCdmaConnection gsmCdmaConnection = (GsmCdmaConnection) it.next();
            if (!gsmCdmaConnection.mDisconnected && gsmCdmaConnection.getGsmCdmaIndex() == i) {
                this.mMetrics.writeRilHangup(this.mPhone.getPhoneId(), gsmCdmaConnection, gsmCdmaConnection.getGsmCdmaIndex(), getNetworkCountryIso());
                this.mCi.hangupConnection(i, obtainCompleteMessage());
                return;
            }
        }
        throw new CallStateException("no GsmCdma index found");
    }

    public void hangupAllConnections(GsmCdmaCall gsmCdmaCall) {
        try {
            Iterator<Connection> it = gsmCdmaCall.getConnections().iterator();
            while (it.hasNext()) {
                GsmCdmaConnection gsmCdmaConnection = (GsmCdmaConnection) it.next();
                if (!gsmCdmaConnection.mDisconnected) {
                    this.mMetrics.writeRilHangup(this.mPhone.getPhoneId(), gsmCdmaConnection, gsmCdmaConnection.getGsmCdmaIndex(), getNetworkCountryIso());
                    this.mCi.hangupConnection(gsmCdmaConnection.getGsmCdmaIndex(), obtainCompleteMessage());
                }
            }
        } catch (CallStateException e) {
            Rlog.e("GsmCdmaCallTracker", "hangupConnectionByIndex caught " + e);
        }
    }

    public GsmCdmaConnection getConnectionByIndex(GsmCdmaCall gsmCdmaCall, int i) throws CallStateException {
        Iterator<Connection> it = gsmCdmaCall.getConnections().iterator();
        while (it.hasNext()) {
            GsmCdmaConnection gsmCdmaConnection = (GsmCdmaConnection) it.next();
            if (!gsmCdmaConnection.mDisconnected && gsmCdmaConnection.getGsmCdmaIndex() == i) {
                return gsmCdmaConnection;
            }
        }
        return null;
    }

    private void handlePendingMoCall() {
        if (!this.mPendingCallInEcm || this.mPendingExitEcbmReq || this.mPendingExitScbmReq) {
            return;
        }
        if (isPhoneTypeGsm()) {
            this.mCi.dial(this.mPendingMO.getAddress(), this.mPendingMO.isEmergencyCall(), this.mPendingMO.getEmergencyNumberInfo(), this.mPendingMO.hasKnownUserIntentEmergency(), this.mPendingCallClirMode, this.mPendingCallUusInfo, obtainCompleteMessage());
        } else {
            this.mCi.dial(this.mPendingMO.getAddress(), this.mPendingMO.isEmergencyCall(), this.mPendingMO.getEmergencyNumberInfo(), this.mPendingMO.hasKnownUserIntentEmergency(), this.mPendingCallClirMode, obtainCompleteMessage());
        }
        this.mPendingCallInEcm = false;
    }

    private void notifyCallWaitingInfo(CdmaCallWaitingNotification cdmaCallWaitingNotification) {
        RegistrantList registrantList = this.mCallWaitingRegistrants;
        if (registrantList != null) {
            registrantList.notifyRegistrants(new AsyncResult((Object) null, cdmaCallWaitingNotification, (Throwable) null));
        }
    }

    private void handleCallWaitingInfo(CdmaCallWaitingNotification cdmaCallWaitingNotification) {
        if (this.mInterfaceImpl.handleCallWaitingInfo(cdmaCallWaitingNotification)) {
            return;
        }
        onCreateGsmCdmaConnection(this.mPhone.getContext(), cdmaCallWaitingNotification, this, this.mRingingCall);
        updatePhoneState();
        notifyCallWaitingInfo(cdmaCallWaitingNotification);
    }

    private PhoneInternalInterface.SuppService getFailedService(int i) {
        if (i == 8) {
            return PhoneInternalInterface.SuppService.SWITCH;
        }
        switch (i) {
            case 11:
                return PhoneInternalInterface.SuppService.CONFERENCE;
            case 12:
                return PhoneInternalInterface.SuppService.SEPARATE;
            case 13:
                return PhoneInternalInterface.SuppService.TRANSFER;
            default:
                return PhoneInternalInterface.SuppService.UNKNOWN;
        }
    }

    @Override // com.android.internal.telephony.CallTracker, android.os.Handler
    public void handleMessage(Message message) {
        int i;
        int i2;
        int i3;
        Connection latestConnection;
        Connection latestConnection2;
        GsmCdmaConnection gsmCdmaConnection;
        int i4 = message.what;
        String str = null;
        if (i4 == 1) {
            if (message == this.mLastRelevantPoll) {
                this.mNeedsPoll = false;
                this.mLastRelevantPoll = null;
                if (this.mInterfaceImpl.updatePhoneTypeBeforePollCall((AsyncResult) message.obj)) {
                    updatePhoneType(false);
                }
                handlePollCalls((AsyncResult) message.obj);
                if (this.mInterfaceImpl.updatePhoneTypeAfterPollCall((AsyncResult) message.obj)) {
                    updatePhoneType(false);
                    return;
                }
                return;
            }
            return;
        }
        if (i4 == 2 || i4 == 3) {
            if ((this.mHangupPendingMO || this.mInterfaceImpl.checkIfHangupOngoing()) && (i = this.mPendingOperations) > 0) {
                this.mPendingOperations = i - 1;
            }
            IOplusPhone iOplusPhone = (IOplusPhone) OplusTelephonyFactory.getFeatureFromCache(getPhone().getPhoneId(), IOplusPhone.DEFAULT);
            if (iOplusPhone.isSRVCC()) {
                iOplusPhone.setPeningSRVCC(true);
                return;
            } else {
                pollCallsWhenSafe();
                return;
            }
        }
        if (i4 == 4) {
            operationComplete();
            return;
        }
        if (i4 == 5) {
            AsyncResult asyncResult = (AsyncResult) message.obj;
            operationComplete();
            Throwable th = asyncResult.exception;
            if (th != null) {
                i2 = 16;
                if (th instanceof CommandException) {
                    CommandException commandException = (CommandException) th;
                    int i5 = AnonymousClass4.$SwitchMap$com$android$internal$telephony$CommandException$Error[commandException.getCommandError().ordinal()];
                    if (i5 == 1 || i5 == 2 || i5 == 3 || i5 == 4) {
                        str = commandException.getCommandError().toString();
                        i2 = 65535;
                    }
                } else {
                    Rlog.i("GsmCdmaCallTracker", "Exception during getLastCallFailCause, assuming normal disconnect");
                }
            } else {
                LastCallFailCause lastCallFailCause = (LastCallFailCause) asyncResult.result;
                i2 = lastCallFailCause.causeCode;
                str = lastCallFailCause.vendorCause;
            }
            if (i2 == 34 || i2 == 41 || i2 == 42 || i2 == 44 || i2 == 49 || i2 == 58 || i2 == 65535) {
                CellLocation asCellLocation = this.mPhone.getCurrentCellIdentity().asCellLocation();
                if (asCellLocation != null) {
                    if (asCellLocation instanceof GsmCellLocation) {
                        i3 = ((GsmCellLocation) asCellLocation).getCid();
                    } else if (asCellLocation instanceof CdmaCellLocation) {
                        i3 = ((CdmaCellLocation) asCellLocation).getBaseStationId();
                    }
                    EventLog.writeEvent(EventLogTags.CALL_DROP, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(TelephonyManager.getDefault().getNetworkType()));
                    this.mInterfaceImpl.notifyCallDropEvent(Integer.toString(i2));
                }
                i3 = -1;
                EventLog.writeEvent(EventLogTags.CALL_DROP, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(TelephonyManager.getDefault().getNetworkType()));
                this.mInterfaceImpl.notifyCallDropEvent(Integer.toString(i2));
            }
            if (isEmcRetryCause(i2) && this.mPhone.useImsForEmergency()) {
                Iterator<Connection> it = this.mForegroundCall.mConnections.iterator();
                String str2 = PhoneConfigurationManager.SSSS;
                while (it.hasNext()) {
                    GsmCdmaConnection gsmCdmaConnection2 = (GsmCdmaConnection) it.next();
                    String origDialString = gsmCdmaConnection2.getOrigDialString();
                    gsmCdmaConnection2.getCall().detach(gsmCdmaConnection2);
                    this.mDroppedDuringPoll.remove(gsmCdmaConnection2);
                    str2 = origDialString;
                }
                this.mPhone.notifyVolteSilentRedial(str2, i2);
                updatePhoneState();
                if (this.mDroppedDuringPoll.isEmpty()) {
                    log("LAST_CALL_FAIL_CAUSE - no Dropped normal Call");
                    return;
                }
            }
            int size = this.mDroppedDuringPoll.size();
            for (int i6 = 0; i6 < size; i6++) {
                this.mDroppedDuringPoll.get(i6).onRemoteDisconnect(i2, str);
            }
            updatePhoneState();
            this.mPhone.notifyPreciseCallStateChanged();
            this.mMetrics.writeRilCallList(this.mPhone.getPhoneId(), this.mDroppedDuringPoll, getNetworkCountryIso());
            this.mPhone.getVoiceCallSessionStats().onRilCallListChanged(this.mDroppedDuringPoll);
            this.mDroppedDuringPoll.clear();
            return;
        }
        if (i4 == 20) {
            if (!isPhoneTypeGsm()) {
                if (((AsyncResult) message.obj).exception == null) {
                    postDelayed(new Runnable() { // from class: com.android.internal.telephony.GsmCdmaCallTracker.3
                        @Override // java.lang.Runnable
                        public void run() {
                            if (GsmCdmaCallTracker.this.mPendingMO != null) {
                                GsmCdmaCallTracker gsmCdmaCallTracker = GsmCdmaCallTracker.this;
                                gsmCdmaCallTracker.mCi.sendCDMAFeatureCode(gsmCdmaCallTracker.mPendingMO.getAddress(), GsmCdmaCallTracker.this.obtainMessage(16));
                            }
                        }
                    }, this.m3WayCallFlashDelay);
                    return;
                } else {
                    this.mPendingMO = null;
                    Rlog.w("GsmCdmaCallTracker", "exception happened on Blank Flash for 3-way call");
                    return;
                }
            }
            throw new RuntimeException("unexpected event " + message.what + " not handled by phone type " + this.mPhone.getPhoneType());
        }
        if (i4 != 46) {
            switch (i4) {
                case 8:
                    if (isPhoneTypeGsm()) {
                        if (((AsyncResult) message.obj).exception != null) {
                            if (message.what == 8 && (latestConnection = this.mForegroundCall.getLatestConnection()) != null) {
                                if (this.mBackgroundCall.getState() != Call.State.HOLDING) {
                                    latestConnection.onConnectionEvent("android.telecom.event.CALL_HOLD_FAILED", null);
                                } else {
                                    latestConnection.onConnectionEvent("android.telecom.event.CALL_SWITCH_FAILED", null);
                                }
                            }
                            this.mPhone.notifySuppServiceFailed(getFailedService(message.what));
                        }
                        this.mInterfaceImpl.handleSwitchResult(this.mPendingMO, message);
                        operationComplete();
                        return;
                    }
                    if (message.what == 8) {
                        return;
                    }
                    throw new RuntimeException("unexpected event " + message.what + " not handled by phone type " + this.mPhone.getPhoneType());
                case 9:
                    handleRadioAvailable();
                    return;
                case 10:
                    handleRadioNotAvailable();
                    return;
                case 11:
                    if (isPhoneTypeGsm() && ((AsyncResult) message.obj).exception != null && (latestConnection2 = this.mForegroundCall.getLatestConnection()) != null) {
                        latestConnection2.onConferenceMergeFailed();
                        break;
                    }
                    break;
                case 12:
                case 13:
                    break;
                case 14:
                    if (this.mInterfaceImpl.handleExitEcmResponseCdma((AsyncResult) message.obj)) {
                        this.mPendingExitEcbmReq = false;
                        handlePendingMoCall();
                    }
                    EcbmHandler.getInstance().unsetOnEcbModeExitResponse(this);
                    return;
                case 15:
                    if (!isPhoneTypeGsm()) {
                        AsyncResult asyncResult2 = (AsyncResult) message.obj;
                        if (asyncResult2.exception == null) {
                            handleCallWaitingInfo((CdmaCallWaitingNotification) asyncResult2.result);
                            Rlog.d("GsmCdmaCallTracker", "Event EVENT_CALL_WAITING_INFO_CDMA Received");
                            return;
                        }
                        return;
                    }
                    throw new RuntimeException("unexpected event " + message.what + " not handled by phone type " + this.mPhone.getPhoneType());
                case 16:
                    if (!isPhoneTypeGsm()) {
                        if (((AsyncResult) message.obj).exception != null || (gsmCdmaConnection = this.mPendingMO) == null) {
                            return;
                        }
                        gsmCdmaConnection.onConnectedInOrOut();
                        this.mPendingMO = null;
                        return;
                    }
                    throw new RuntimeException("unexpected event " + message.what + " not handled by phone type " + this.mPhone.getPhoneType());
                default:
                    switch (i4) {
                        case 100:
                            this.mInterfaceImpl.hanleEndIncomingCall();
                            return;
                        case 101:
                            this.mInterfaceImpl.handleDialComplete(this.mPendingMO, (AsyncResult) message.obj, message);
                            return;
                        case 102:
                            this.mInterfaceImpl.handleHangupComplete(message);
                            return;
                        case IOplusGsmCdmaCallTracker.EVENT_ACCEPT_COMPLETE /* 103 */:
                            this.mInterfaceImpl.handleAcceptComplete(message);
                            return;
                        default:
                            throw new RuntimeException("unexpected event " + message.what + " not handled by phone type " + this.mPhone.getPhoneType());
                    }
            }
            if (((AsyncResult) message.obj).exception != null) {
                getPhone().notifySuppServiceFailed(getFailedService(message.what));
            }
            operationComplete();
            return;
        }
        this.mPendingExitScbmReq = false;
        handlePendingMoCall();
        this.mPhone.unsetOnScbmExitResponse(this);
    }

    /* renamed from: com.android.internal.telephony.GsmCdmaCallTracker$4, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$android$internal$telephony$CommandException$Error;

        static {
            int[] iArr = new int[CommandException.Error.values().length];
            $SwitchMap$com$android$internal$telephony$CommandException$Error = iArr;
            try {
                iArr[CommandException.Error.RADIO_NOT_AVAILABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$CommandException$Error[CommandException.Error.NO_MEMORY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$CommandException$Error[CommandException.Error.INTERNAL_ERR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$CommandException$Error[CommandException.Error.NO_RESOURCES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public void dispatchCsCallRadioTech(int i) {
        GsmCdmaConnection[] gsmCdmaConnectionArr = this.mConnections;
        if (gsmCdmaConnectionArr == null) {
            log("dispatchCsCallRadioTech: mConnections is null");
            return;
        }
        for (GsmCdmaConnection gsmCdmaConnection : gsmCdmaConnectionArr) {
            if (gsmCdmaConnection != null) {
                gsmCdmaConnection.setCallRadioTech(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkAndEnableDataCallAfterEmergencyCallDropped() {
        if (this.mIsInEmergencyCall) {
            this.mIsInEmergencyCall = false;
            boolean isInEcm = this.mPhone.isInEcm();
            log("checkAndEnableDataCallAfterEmergencyCallDropped,inEcm=" + isInEcm);
            if (!isInEcm) {
                this.mPhone.notifyEmergencyCallRegistrants(false);
            }
            this.mPhone.sendEmergencyCallStateChange(false);
        }
    }

    private Connection checkMtFindNewRinging(DriverCall driverCall, int i) {
        if (this.mConnections[i].getCall() == this.mRingingCall) {
            GsmCdmaConnection gsmCdmaConnection = this.mConnections[i];
            log("Notify new ring " + driverCall);
            return gsmCdmaConnection;
        }
        Rlog.e("GsmCdmaCallTracker", "Phantom call appeared " + driverCall);
        DriverCall.State state = driverCall.state;
        if (state != DriverCall.State.ALERTING && state != DriverCall.State.DIALING) {
            this.mConnections[i].onConnectedInOrOut();
            if (driverCall.state == DriverCall.State.HOLDING) {
                this.mConnections[i].onStartedHolding();
            }
        }
        return null;
    }

    public boolean isInEmergencyCall() {
        return this.mIsInEmergencyCall;
    }

    public boolean isInOtaspCall() {
        GsmCdmaConnection gsmCdmaConnection = this.mPendingMO;
        return (gsmCdmaConnection != null && gsmCdmaConnection.isOtaspCall()) || this.mForegroundCall.getConnections().stream().filter(new Predicate() { // from class: com.android.internal.telephony.GsmCdmaCallTracker$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$isInOtaspCall$0;
                lambda$isInOtaspCall$0 = GsmCdmaCallTracker.lambda$isInOtaspCall$0((Connection) obj);
                return lambda$isInOtaspCall$0;
            }
        }).count() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$isInOtaspCall$0(Connection connection) {
        return (connection instanceof GsmCdmaConnection) && ((GsmCdmaConnection) connection).isOtaspCall();
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private boolean isPhoneTypeGsm() {
        return this.mPhone.getPhoneType() == 1;
    }

    @Override // com.android.internal.telephony.CallTracker
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public GsmCdmaPhone getPhone() {
        return this.mPhone;
    }

    private boolean isEmcRetryCause(int i) {
        if (!DomainSelectionResolver.getInstance().isDomainSelectionSupported()) {
            return i == 3001 || i == 3002;
        }
        log("isEmcRetryCause AP based domain selection ignores the cause");
        return false;
    }

    @Override // com.android.internal.telephony.CallTracker
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    protected void log(String str) {
        Rlog.d("GsmCdmaCallTracker", "[" + this.mPhone.getPhoneId() + "] " + str);
    }

    @Override // com.android.internal.telephony.CallTracker
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.println("GsmCdmaCallTracker extends:");
        super.dump(fileDescriptor, printWriter, strArr);
        printWriter.println("mConnections: length=" + this.mConnections.length);
        for (int i = 0; i < this.mConnections.length; i++) {
            printWriter.printf("  mConnections[%d]=%s\n", Integer.valueOf(i), this.mConnections[i]);
        }
        printWriter.println(" mVoiceCallEndedRegistrants=" + this.mVoiceCallEndedRegistrants);
        printWriter.println(" mVoiceCallStartedRegistrants=" + this.mVoiceCallStartedRegistrants);
        if (!isPhoneTypeGsm()) {
            printWriter.println(" mCallWaitingRegistrants=" + this.mCallWaitingRegistrants);
        }
        printWriter.println(" mDroppedDuringPoll: size=" + this.mDroppedDuringPoll.size());
        for (int i2 = 0; i2 < this.mDroppedDuringPoll.size(); i2++) {
            printWriter.printf("  mDroppedDuringPoll[%d]=%s\n", Integer.valueOf(i2), this.mDroppedDuringPoll.get(i2));
        }
        printWriter.println(" mRingingCall=" + this.mRingingCall);
        printWriter.println(" mForegroundCall=" + this.mForegroundCall);
        printWriter.println(" mBackgroundCall=" + this.mBackgroundCall);
        printWriter.println(" mPendingMO=" + this.mPendingMO);
        printWriter.println(" mHangupPendingMO=" + this.mHangupPendingMO);
        printWriter.println(" mPhone=" + this.mPhone);
        printWriter.println(" mDesiredMute=" + this.mDesiredMute);
        printWriter.println(" mState=" + this.mState);
        if (isPhoneTypeGsm()) {
            return;
        }
        printWriter.println(" mPendingCallInEcm=" + this.mPendingCallInEcm);
        printWriter.println(" mIsInEmergencyCall=" + this.mIsInEmergencyCall);
        printWriter.println(" mPendingCallClirMode=" + this.mPendingCallClirMode);
    }

    @Override // com.android.internal.telephony.CallTracker
    public PhoneConstants.State getState() {
        return this.mState;
    }

    public int getMaxConnectionsPerCall() {
        return this.mPhone.isPhoneTypeGsm() ? 5 : 1;
    }

    private String getNetworkCountryIso() {
        ServiceStateTracker serviceStateTracker;
        LocaleTracker localeTracker;
        GsmCdmaPhone gsmCdmaPhone = this.mPhone;
        if (gsmCdmaPhone != null && (serviceStateTracker = gsmCdmaPhone.getServiceStateTracker()) != null && (localeTracker = serviceStateTracker.getLocaleTracker()) != null) {
            return localeTracker.getCurrentCountry();
        }
        return PhoneConfigurationManager.SSSS;
    }

    @Override // com.android.internal.telephony.CallTracker
    public void cleanupCalls() {
        pollCallsWhenSafe();
    }

    private boolean hangupWaitingCallSilently(int i) {
        GsmCdmaConnection gsmCdmaConnection;
        if (i >= 0) {
            GsmCdmaConnection[] gsmCdmaConnectionArr = this.mConnections;
            if (i < gsmCdmaConnectionArr.length && (gsmCdmaConnection = gsmCdmaConnectionArr[i]) != null && this.mPhone.getTerminalBasedCallWaitingState(true) == 0 && gsmCdmaConnection.getState() == Call.State.WAITING) {
                Rlog.d("GsmCdmaCallTracker", "hangupWaitingCallSilently");
                gsmCdmaConnection.dispose();
                this.mConnections[i] = null;
                this.mCi.hangupWaitingOrBackground(obtainCompleteMessage());
                return true;
            }
        }
        return false;
    }

    protected GsmCdmaConnection onCreateGsmCdmaConnection(GsmCdmaPhone gsmCdmaPhone, String str, GsmCdmaCallTracker gsmCdmaCallTracker, GsmCdmaCall gsmCdmaCall, PhoneInternalInterface.DialArgs dialArgs) {
        return new GsmCdmaConnection(gsmCdmaPhone, str, gsmCdmaCallTracker, gsmCdmaCall, dialArgs);
    }

    protected GsmCdmaConnection onCreateGsmCdmaConnection(Context context, CdmaCallWaitingNotification cdmaCallWaitingNotification, GsmCdmaCallTracker gsmCdmaCallTracker, GsmCdmaCall gsmCdmaCall) {
        return new GsmCdmaConnection(context, cdmaCallWaitingNotification, gsmCdmaCallTracker, gsmCdmaCall);
    }

    protected GsmCdmaConnection onCreateGsmCdmaConnection(GsmCdmaPhone gsmCdmaPhone, DriverCall driverCall, GsmCdmaCallTracker gsmCdmaCallTracker, int i) {
        return new GsmCdmaConnection(gsmCdmaPhone, driverCall, gsmCdmaCallTracker, i);
    }

    protected void onGsmDial(String str, boolean z, EmergencyNumber emergencyNumber, boolean z2, int i, UUSInfo uUSInfo) {
        this.mCi.dial(str, z, emergencyNumber, z2, i, uUSInfo, obtainCompleteMessage(101));
    }

    protected void onSwitchWaitingOrHoldingAndActive() {
        this.mCi.switchWaitingOrHoldingAndActive(obtainCompleteMessage(8));
    }

    protected void onHangupRingCall(GsmCdmaCall gsmCdmaCall) throws CallStateException {
        this.mCi.hangupWaitingOrBackground(obtainCompleteMessage());
    }

    protected void onHangupBackground(GsmCdmaCall gsmCdmaCall) {
        hangupWaitingOrBackground();
    }

    protected void onCreateGsmCdmaConnectionForMismatch(DriverCall driverCall, GsmCdmaCallTracker gsmCdmaCallTracker, int i) {
        this.mConnections[i] = new GsmCdmaConnection(this.mPhone, driverCall, this, i);
    }

    public IGsmCdmaCallTrackerWrapper getWrapper() {
        return this.mWrapper;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    private class GsmCdmaCallTrackerWrapper implements IGsmCdmaCallTrackerWrapper {
        private GsmCdmaCallTrackerWrapper() {
        }

        @Override // com.android.internal.telephony.IGsmCdmaCallTrackerWrapper
        public void setHangupPendingMO(boolean z) {
            GsmCdmaCallTracker.this.mHangupPendingMO = z;
        }

        @Override // com.android.internal.telephony.IGsmCdmaCallTrackerWrapper
        public boolean isHangupPendingMO() {
            return GsmCdmaCallTracker.this.mHangupPendingMO;
        }

        @Override // com.android.internal.telephony.IGsmCdmaCallTrackerWrapper
        public void checkAndEnableDataCallAfterEmergencyCallDropped() {
            GsmCdmaCallTracker.this.checkAndEnableDataCallAfterEmergencyCallDropped();
        }

        @Override // com.android.internal.telephony.IGsmCdmaCallTrackerWrapper
        public GsmCdmaConnection getPendingMO() {
            return GsmCdmaCallTracker.this.mPendingMO;
        }

        @Override // com.android.internal.telephony.IGsmCdmaCallTrackerWrapper
        public void setPendingMO(GsmCdmaConnection gsmCdmaConnection) {
            GsmCdmaCallTracker.this.mPendingMO = gsmCdmaConnection;
        }

        @Override // com.android.internal.telephony.IGsmCdmaCallTrackerWrapper
        public int getPendingOperations() {
            return GsmCdmaCallTracker.this.mPendingOperations;
        }

        @Override // com.android.internal.telephony.IGsmCdmaCallTrackerWrapper
        public void setPendingOperations(int i) {
            GsmCdmaCallTracker.this.mPendingOperations = i;
        }

        @Override // com.android.internal.telephony.IGsmCdmaCallTrackerWrapper
        public void operationComplete() {
            GsmCdmaCallTracker.this.operationComplete();
        }

        @Override // com.android.internal.telephony.IGsmCdmaCallTrackerWrapper
        public Message getLastRelevantPoll() {
            return GsmCdmaCallTracker.this.mLastRelevantPoll;
        }

        @Override // com.android.internal.telephony.IGsmCdmaCallTrackerWrapper
        public void pollCallsWhenSafe() {
            GsmCdmaCallTracker.this.pollCallsWhenSafe();
        }

        @Override // com.android.internal.telephony.IGsmCdmaCallTrackerWrapper
        public boolean getPendingCallInEcm() {
            return GsmCdmaCallTracker.this.mPendingCallInEcm;
        }

        @Override // com.android.internal.telephony.IGsmCdmaCallTrackerWrapper
        public void setPendingCallInEcm(boolean z) {
            GsmCdmaCallTracker.this.mPendingCallInEcm = z;
        }

        @Override // com.android.internal.telephony.IGsmCdmaCallTrackerWrapper
        public int getPendingCallClirMode() {
            return GsmCdmaCallTracker.this.mPendingCallClirMode;
        }

        @Override // com.android.internal.telephony.IGsmCdmaCallTrackerWrapper
        public boolean getIsInEmergencyCall() {
            return GsmCdmaCallTracker.this.mIsInEmergencyCall;
        }

        @Override // com.android.internal.telephony.IGsmCdmaCallTrackerWrapper
        public void updatePhoneState() {
            GsmCdmaCallTracker.this.updatePhoneState();
        }

        @Override // com.android.internal.telephony.IGsmCdmaCallTrackerWrapper
        public Message obtainCompleteMessage() {
            return GsmCdmaCallTracker.this.obtainCompleteMessage();
        }
    }
}
