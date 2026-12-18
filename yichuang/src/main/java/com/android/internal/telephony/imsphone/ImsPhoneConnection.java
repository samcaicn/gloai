package com.android.internal.telephony.imsphone;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.compat.annotation.UnsupportedAppUsage;
import android.content.Context;
import android.net.Uri;
import android.os.AsyncResult;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.PersistableBundle;
import android.os.PowerManager;
import android.os.SystemClock;
import android.telecom.Connection;
import android.telecom.VideoProfile;
import android.telephony.CarrierConfigManager;
import android.telephony.PhoneNumberUtils;
import android.telephony.ServiceState;
import android.telephony.TelephonyManager;
import android.telephony.ims.AudioCodecAttributes;
import android.telephony.ims.ImsCallProfile;
import android.telephony.ims.ImsReasonInfo;
import android.telephony.ims.ImsStreamMediaProfile;
import android.telephony.ims.RtpHeaderExtension;
import android.telephony.ims.RtpHeaderExtensionType;
import com.android.ims.ImsCall;
import com.android.ims.ImsException;
import com.android.ims.internal.ConferenceParticipant;
import com.android.ims.internal.ImsVideoCallProviderWrapper;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.Call;
import com.android.internal.telephony.CallStateException;
import com.android.internal.telephony.Connection;
import com.android.internal.telephony.IOplusCallManager;
import com.android.internal.telephony.IOplusNhsCallTracker;
import com.android.internal.telephony.OplusTelephonyFactory;
import com.android.internal.telephony.Phone;
import com.android.internal.telephony.PhoneConfigurationManager;
import com.android.internal.telephony.Registrant;
import com.android.internal.telephony.UUSInfo;
import com.android.internal.telephony.emergency.EmergencyNumberTracker;
import com.android.internal.telephony.imsphone.ImsPhone;
import com.android.internal.telephony.imsphone.ImsRttTextHandler;
import com.android.internal.telephony.metrics.TelephonyMetrics;
import com.android.internal.telephony.satellite.SatelliteSessionController;
import com.android.server.telecom.flags.Flags;
import com.android.telephony.Rlog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class ImsPhoneConnection extends Connection implements ImsVideoCallProviderWrapper.ImsVideoProviderWrapperCallback {

    @VisibleForTesting
    static final int PAUSE_DELAY_MILLIS = 3000;
    IOplusCallManager mCallManagerImpl;
    private long mConferenceConnectTime;
    private List<ConferenceParticipant> mConferenceParticipants;
    private ImsPhone.ImsDialArgs.DeferDial mDeferDial;
    private long mDisconnectTime;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private boolean mDisconnected;
    private int mDtmfToneDelay;
    private final Bundle mExtras;
    private Handler mHandler;
    private final Messenger mHandlerMessenger;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private ImsCall mImsCall;
    private ImsReasonInfo mImsReasonInfo;
    private ImsVideoCallProviderWrapper mImsVideoCallProviderWrapper;
    private boolean mIsBusinessComposerFeatureEnabled;
    private boolean mIsConferenceHostBackup;
    private boolean mIsEmergency;
    private boolean mIsHeldByRemote;
    private boolean mIsLocalVideoCapable;
    private boolean mIsMergeInProcess;
    private boolean mIsRttEnabledForCall;
    private boolean mIsWpsCall;
    private TelephonyMetrics mMetrics;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private ImsPhoneCallTracker mOwner;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private ImsPhoneCall mParent;
    private PowerManager.WakeLock mPartialWakeLock;
    private int mPreciseDisconnectCause;
    private ImsRttTextHandler mRttTextHandler;
    private Connection.RttTextStream mRttTextStream;
    private boolean mShouldIgnoreVideoStateChanges;
    private UUSInfo mUusInfo;
    public boolean mWasMultiparty;
    public boolean mWasPreMultipartyHost;
    private IImsPhoneConnectionWrapper mWrapper;

    public static int toTelecomVerificationStatus(int i) {
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                return 0;
            }
        }
        return i2;
    }

    public void dispose() {
    }

    @Override // com.android.internal.telephony.Connection
    public com.android.internal.telephony.Connection getOrigConnection() {
        return null;
    }

    @Override // com.android.internal.telephony.Connection
    public String getVendorDisconnectCause() {
        return null;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    class MyHandler extends Handler {
        MyHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i != 1) {
                if (i != 2 && i != 3) {
                    if (i == 4) {
                        ImsPhoneConnection.this.releaseWakeLock();
                        return;
                    } else if (i != 5) {
                        return;
                    }
                }
                ImsPhoneConnection.this.processNextPostDialChar();
                return;
            }
            ImsPhoneConnection.this.mHandler.sendMessageDelayed(ImsPhoneConnection.this.mHandler.obtainMessage(5), ImsPhoneConnection.this.mDtmfToneDelay);
        }
    }

    public ImsPhoneConnection(Phone phone, ImsCall imsCall, ImsPhoneCallTracker imsPhoneCallTracker, ImsPhoneCall imsPhoneCall, boolean z) {
        super(5);
        this.mExtras = new Bundle();
        this.mMetrics = TelephonyMetrics.getInstance();
        this.mConferenceConnectTime = 0L;
        this.mDtmfToneDelay = 0;
        this.mIsEmergency = false;
        this.mIsWpsCall = false;
        this.mShouldIgnoreVideoStateChanges = false;
        this.mPreciseDisconnectCause = 0;
        this.mIsRttEnabledForCall = false;
        this.mIsMergeInProcess = false;
        this.mIsLocalVideoCapable = true;
        this.mDeferDial = ImsPhone.ImsDialArgs.DeferDial.INVALID;
        this.mIsConferenceHostBackup = false;
        this.mConferenceParticipants = null;
        this.mWasMultiparty = false;
        this.mWasPreMultipartyHost = false;
        this.mIsHeldByRemote = false;
        this.mIsBusinessComposerFeatureEnabled = false;
        this.mWrapper = new ImsPhoneConnectionWrapper();
        createWakeLock(phone.getContext());
        acquireWakeLock();
        this.mOwner = imsPhoneCallTracker;
        this.mHandler = new MyHandler(this.mOwner.getLooper());
        this.mHandlerMessenger = new Messenger(this.mHandler);
        this.mImsCall = imsCall;
        this.mIsAdhocConference = isMultiparty();
        if (imsCall != null && imsCall.getCallProfile() != null) {
            this.mAddress = imsCall.getCallProfile().getCallExtra("oi");
            OplusTelephonyFactory.getInstance();
            this.mAddress = ((IOplusImsPhoneCallTracker) OplusTelephonyFactory.getFeatureFromCache(this.mOwner.getPhone().getPhoneId(), IOplusImsPhoneCallTracker.DEFAULT)).changeAddrIfNeed(this.mAddress);
            this.mCnapName = imsCall.getCallProfile().getCallExtra("cna");
            this.mNumberPresentation = ImsCallProfile.OIRToPresentation(imsCall.getCallProfile().getCallExtraInt("oir"));
            this.mCnapNamePresentation = ImsCallProfile.OIRToPresentation(imsCall.getCallProfile().getCallExtraInt("cnap"));
            setNumberVerificationStatus(toTelecomVerificationStatus(imsCall.getCallProfile().getCallerNumberVerificationStatus()));
            updateMediaCapabilities(imsCall);
        } else {
            this.mNumberPresentation = 3;
            this.mCnapNamePresentation = 3;
        }
        this.mIsIncoming = !z;
        this.mCreateTime = System.currentTimeMillis();
        this.mUusInfo = null;
        if (Flags.businessCallComposer()) {
            setIsBusinessComposerFeatureEnabled(phone);
        }
        updateExtras(imsCall);
        this.mParent = imsPhoneCall;
        imsPhoneCall.attach(this, this.mIsIncoming ? Call.State.INCOMING : Call.State.DIALING);
        fetchDtmfToneDelay(phone);
        if (phone.getContext().getResources().getBoolean(17891962)) {
            setAudioModeIsVoip(true);
        }
        this.mCallManagerImpl = (IOplusCallManager) OplusTelephonyFactory.getInstance().getFeature(IOplusCallManager.DEFAULT, new Object[0]);
    }

    public ImsPhoneConnection(Phone phone, String str, ImsPhoneCallTracker imsPhoneCallTracker, ImsPhoneCall imsPhoneCall, boolean z, boolean z2, ImsPhone.ImsDialArgs imsDialArgs) {
        super(5);
        this.mExtras = new Bundle();
        this.mMetrics = TelephonyMetrics.getInstance();
        this.mConferenceConnectTime = 0L;
        this.mDtmfToneDelay = 0;
        this.mIsEmergency = false;
        this.mIsWpsCall = false;
        this.mShouldIgnoreVideoStateChanges = false;
        this.mPreciseDisconnectCause = 0;
        this.mIsRttEnabledForCall = false;
        this.mIsMergeInProcess = false;
        this.mIsLocalVideoCapable = true;
        this.mDeferDial = ImsPhone.ImsDialArgs.DeferDial.INVALID;
        this.mIsConferenceHostBackup = false;
        this.mConferenceParticipants = null;
        this.mWasMultiparty = false;
        this.mWasPreMultipartyHost = false;
        this.mIsHeldByRemote = false;
        this.mIsBusinessComposerFeatureEnabled = false;
        this.mWrapper = new ImsPhoneConnectionWrapper();
        createWakeLock(phone.getContext());
        acquireWakeLock();
        this.mOwner = imsPhoneCallTracker;
        this.mHandler = new MyHandler(this.mOwner.getLooper());
        this.mHandlerMessenger = new Messenger(this.mHandler);
        this.mDialString = str;
        this.mAddress = PhoneNumberUtils.extractNetworkPortionAlt(str);
        this.mPostDialString = PhoneNumberUtils.extractPostDialPortion(str);
        this.mIsIncoming = false;
        this.mCnapName = null;
        this.mCnapNamePresentation = 1;
        this.mNumberPresentation = 1;
        this.mCreateTime = System.currentTimeMillis();
        this.mParent = imsPhoneCall;
        imsPhoneCall.attachFake(this, Call.State.DIALING);
        this.mIsEmergency = z;
        if (z) {
            setEmergencyCallInfo(this.mOwner, imsDialArgs);
            if (getEmergencyNumberInfo() == null) {
                setNonDetectableEmergencyCallInfo(imsDialArgs.eccCategory, new ArrayList());
            }
        }
        this.mIsWpsCall = z2;
        fetchDtmfToneDelay(phone);
        if (phone.getContext().getResources().getBoolean(17891962)) {
            setAudioModeIsVoip(true);
        }
        this.mCallManagerImpl = (IOplusCallManager) OplusTelephonyFactory.getInstance().getFeature(IOplusCallManager.DEFAULT, new Object[0]);
    }

    public ImsPhoneConnection(Phone phone, String[] strArr, ImsPhoneCallTracker imsPhoneCallTracker, ImsPhoneCall imsPhoneCall, boolean z) {
        super(5);
        this.mExtras = new Bundle();
        this.mMetrics = TelephonyMetrics.getInstance();
        this.mConferenceConnectTime = 0L;
        this.mDtmfToneDelay = 0;
        this.mIsEmergency = false;
        this.mIsWpsCall = false;
        this.mShouldIgnoreVideoStateChanges = false;
        this.mPreciseDisconnectCause = 0;
        this.mIsRttEnabledForCall = false;
        this.mIsMergeInProcess = false;
        this.mIsLocalVideoCapable = true;
        this.mDeferDial = ImsPhone.ImsDialArgs.DeferDial.INVALID;
        this.mIsConferenceHostBackup = false;
        this.mConferenceParticipants = null;
        this.mWasMultiparty = false;
        this.mWasPreMultipartyHost = false;
        this.mIsHeldByRemote = false;
        this.mIsBusinessComposerFeatureEnabled = false;
        this.mWrapper = new ImsPhoneConnectionWrapper();
        createWakeLock(phone.getContext());
        acquireWakeLock();
        this.mOwner = imsPhoneCallTracker;
        this.mHandler = new MyHandler(this.mOwner.getLooper());
        this.mHandlerMessenger = new Messenger(this.mHandler);
        this.mAddress = com.android.internal.telephony.Connection.ADHOC_CONFERENCE_ADDRESS;
        this.mDialString = com.android.internal.telephony.Connection.ADHOC_CONFERENCE_ADDRESS;
        this.mParticipantsToDial = strArr;
        this.mIsAdhocConference = true;
        this.mIsIncoming = false;
        this.mCnapName = null;
        this.mCnapNamePresentation = 1;
        this.mNumberPresentation = 1;
        this.mCreateTime = System.currentTimeMillis();
        this.mParent = imsPhoneCall;
        imsPhoneCall.attachFake(this, Call.State.DIALING);
        if (phone.getContext().getResources().getBoolean(17891962)) {
            setAudioModeIsVoip(true);
        }
        this.mCallManagerImpl = (IOplusCallManager) OplusTelephonyFactory.getInstance().getFeature(IOplusCallManager.DEFAULT, new Object[0]);
    }

    @VisibleForTesting
    public void setTelephonyMetrics(TelephonyMetrics telephonyMetrics) {
        this.mMetrics = telephonyMetrics;
    }

    static boolean equalsBaseDialString(String str, String str2) {
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (str2 == null || !str.startsWith(str2)) {
            return false;
        }
        return true;
    }

    private int applyLocalCallCapabilities(ImsCallProfile imsCallProfile, int i) {
        Rlog.i("ImsPhoneConnection", "applyLocalCallCapabilities - localProfile = " + imsCallProfile);
        int removeCapability = com.android.internal.telephony.Connection.removeCapability(i, 4);
        if (!this.mIsLocalVideoCapable) {
            Rlog.i("ImsPhoneConnection", "applyLocalCallCapabilities - disabling video (overidden)");
            return removeCapability;
        }
        if (isMultiparty() && isConferenceHost()) {
            Rlog.i("ImsPhoneConnection", "Only one participant,do not add VT ....");
            return removeCapability;
        }
        int i2 = imsCallProfile.mCallType;
        if (i2 == 3 || i2 == 4) {
            removeCapability = com.android.internal.telephony.Connection.addCapability(removeCapability, 4);
        } else if (i2 == 7) {
            removeCapability = com.android.internal.telephony.Connection.removeCapability(removeCapability, 1);
        }
        return ((IOplusCallManager) OplusTelephonyFactory.getInstance().getFeature(IOplusCallManager.DEFAULT, new Object[0])).applyLocalCallCapabilities(this, imsCallProfile, removeCapability);
    }

    private static int applyRemoteCallCapabilities(ImsCallProfile imsCallProfile, int i) {
        Rlog.w("ImsPhoneConnection", "applyRemoteCallCapabilities - remoteProfile = " + imsCallProfile);
        int removeCapability = com.android.internal.telephony.Connection.removeCapability(com.android.internal.telephony.Connection.removeCapability(i, 8), 64);
        int i2 = imsCallProfile.mCallType;
        if (i2 == 3 || i2 == 4) {
            removeCapability = com.android.internal.telephony.Connection.addCapability(removeCapability, 8);
        } else if (i2 == 7) {
            removeCapability = com.android.internal.telephony.Connection.removeCapability(removeCapability, 2);
        }
        if (imsCallProfile.getMediaProfile().getRttMode() == 1) {
            removeCapability = com.android.internal.telephony.Connection.addCapability(removeCapability, 64);
        }
        return imsCallProfile.getMediaProfile().getRttMode() == 1 ? com.android.internal.telephony.Connection.addCapability(removeCapability, 64) : removeCapability;
    }

    @Override // com.android.internal.telephony.Connection
    public String getOrigDialString() {
        return this.mDialString;
    }

    @Override // com.android.internal.telephony.Connection
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public ImsPhoneCall getCall() {
        return this.mParent;
    }

    @Override // com.android.internal.telephony.Connection
    public long getDisconnectTime() {
        return this.mDisconnectTime;
    }

    @Override // com.android.internal.telephony.Connection
    public long getHoldingStartTime() {
        return this.mHoldingStartTime;
    }

    @Override // com.android.internal.telephony.Connection
    public long getHoldDurationMillis() {
        if (getState() != Call.State.HOLDING) {
            return 0L;
        }
        return SystemClock.elapsedRealtime() - this.mHoldingStartTime;
    }

    public void setDisconnectCause(int i) {
        Rlog.d("ImsPhoneConnection", "setDisconnectCause: cause=" + i);
        this.mCause = i;
    }

    @Override // com.android.internal.telephony.Connection
    public int getDisconnectCause() {
        Rlog.d("ImsPhoneConnection", "getDisconnectCause: cause=" + this.mCause);
        return this.mCause;
    }

    public boolean isIncomingCallAutoRejected() {
        return this.mCause == 81;
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public ImsPhoneCallTracker getOwner() {
        return this.mOwner;
    }

    @Override // com.android.internal.telephony.Connection
    public Call.State getState() {
        if (this.mDisconnected) {
            return Call.State.DISCONNECTED;
        }
        return super.getState();
    }

    @Override // com.android.internal.telephony.Connection
    public void deflect(String str) throws CallStateException {
        if (this.mParent.getState().isRinging()) {
            try {
                ImsCall imsCall = this.mImsCall;
                if (imsCall != null) {
                    imsCall.deflect(str);
                    return;
                }
                throw new CallStateException("no valid ims call to deflect");
            } catch (ImsException unused) {
                throw new CallStateException("cannot deflect call");
            }
        }
        throw new CallStateException("phone not ringing");
    }

    @Override // com.android.internal.telephony.Connection
    public void transfer(String str, boolean z) throws CallStateException {
        try {
            ImsCall imsCall = this.mImsCall;
            if (imsCall != null) {
                imsCall.transfer(str, z);
                return;
            }
            throw new CallStateException("no valid ims call to transfer");
        } catch (ImsException unused) {
            throw new CallStateException("cannot transfer call");
        }
    }

    private boolean canTransfer(ImsPhoneConnection imsPhoneConnection) {
        ImsPhoneCall imsPhoneCall;
        ImsPhoneCall imsPhoneCall2;
        return (this.mImsCall == null || (imsPhoneCall = this.mParent) == null || imsPhoneCall.getState() != Call.State.ACTIVE || (imsPhoneConnection != null ? imsPhoneConnection.getImsCall() : null) == null || (imsPhoneCall2 = imsPhoneConnection.mParent) == null || imsPhoneCall2.getState() != Call.State.HOLDING) ? false : true;
    }

    @Override // com.android.internal.telephony.Connection
    public void consultativeTransfer(com.android.internal.telephony.Connection connection) throws CallStateException {
        ImsPhoneConnection imsPhoneConnection = (ImsPhoneConnection) connection;
        if (imsPhoneConnection != null) {
            imsPhoneConnection.getImsCall();
        }
        if (!canTransfer(imsPhoneConnection)) {
            throw new CallStateException("no valid ims call to transfer");
        }
        if (this.mOwner.mPhone.getDefaultPhone().getCarrierId() == 34 || this.mOwner.mPhone.getDefaultPhone().getCarrierId() == 1670) {
            this.mOwner.explicitCallTransfer();
            return;
        }
        try {
            ImsCall imsCall = this.mImsCall;
            if (imsCall != null) {
                imsCall.consultativeTransfer(((ImsPhoneConnection) connection).getImsCall());
                return;
            }
            throw new CallStateException("no valid ims call to transfer");
        } catch (ImsException unused) {
            throw new CallStateException("cannot transfer call");
        }
    }

    @Override // com.android.internal.telephony.Connection
    public void hangup() throws CallStateException {
        if (!this.mDisconnected) {
            this.mOwner.hangup(this);
            return;
        }
        throw new CallStateException("disconnected");
    }

    @Override // com.android.internal.telephony.Connection
    public void separate() throws CallStateException {
        throw new CallStateException("not supported");
    }

    @Override // com.android.internal.telephony.Connection
    public void proceedAfterWaitChar() {
        if (this.mPostDialState != Connection.PostDialState.WAIT) {
            Rlog.w("ImsPhoneConnection", "ImsPhoneConnection.proceedAfterWaitChar(): Expected getPostDialState() to be WAIT but was " + this.mPostDialState);
            return;
        }
        setPostDialState(Connection.PostDialState.STARTED);
        processNextPostDialChar();
    }

    @Override // com.android.internal.telephony.Connection
    public void proceedAfterWildChar(String str) {
        if (this.mPostDialState != Connection.PostDialState.WILD) {
            Rlog.w("ImsPhoneConnection", "ImsPhoneConnection.proceedAfterWaitChar(): Expected getPostDialState() to be WILD but was " + this.mPostDialState);
            return;
        }
        setPostDialState(Connection.PostDialState.STARTED);
        this.mPostDialString = str + this.mPostDialString.substring(this.mNextPostDialChar);
        this.mNextPostDialChar = 0;
        Rlog.d("ImsPhoneConnection", "proceedAfterWildChar: new postDialString is " + this.mPostDialString);
        processNextPostDialChar();
    }

    @Override // com.android.internal.telephony.Connection
    public void cancelPostDial() {
        setPostDialState(Connection.PostDialState.CANCELLED);
    }

    public void onHangupLocal() {
        this.mCause = 3;
    }

    @Override // com.android.internal.telephony.Connection
    public boolean onDisconnect(int i) {
        Rlog.d("ImsPhoneConnection", "onDisconnect: cause=" + i);
        if (this.mCause != 3 || i == 16) {
            this.mCause = i;
        }
        return onDisconnect();
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public boolean onDisconnect() {
        boolean z = false;
        if (!this.mDisconnected) {
            this.mDisconnectTime = System.currentTimeMillis();
            this.mDuration = SystemClock.elapsedRealtime() - this.mConnectTimeReal;
            this.mDisconnected = true;
            this.mOwner.mPhone.notifyDisconnect(this);
            notifyDisconnect(this.mCause);
            ImsPhoneCall imsPhoneCall = this.mParent;
            if (imsPhoneCall != null) {
                z = imsPhoneCall.connectionDisconnected(this);
            } else {
                Rlog.d("ImsPhoneConnection", "onDisconnect: no parent");
            }
            synchronized (this) {
                try {
                    ImsRttTextHandler imsRttTextHandler = this.mRttTextHandler;
                    if (imsRttTextHandler != null) {
                        imsRttTextHandler.tearDown();
                    }
                    ImsCall imsCall = this.mImsCall;
                    if (imsCall != null) {
                        imsCall.close();
                    }
                    this.mImsCall = null;
                    ImsVideoCallProviderWrapper imsVideoCallProviderWrapper = this.mImsVideoCallProviderWrapper;
                    if (imsVideoCallProviderWrapper != null) {
                        imsVideoCallProviderWrapper.tearDown();
                    }
                } finally {
                }
            }
        }
        releaseWakeLock();
        return z;
    }

    void onConnectedInOrOut() {
        this.mConnectTime = System.currentTimeMillis();
        this.mConnectTimeReal = SystemClock.elapsedRealtime();
        this.mDuration = 0L;
        Rlog.d("ImsPhoneConnection", "onConnectedInOrOut: connectTime=" + this.mConnectTime);
        if (!this.mIsIncoming) {
            processNextPostDialChar();
        }
        releaseWakeLock();
    }

    void onStartedHolding() {
        this.mHoldingStartTime = SystemClock.elapsedRealtime();
    }

    private boolean processPostDialChar(char c) {
        if (PhoneNumberUtils.is12Key(c)) {
            Message obtainMessage = this.mHandler.obtainMessage(1);
            obtainMessage.replyTo = this.mHandlerMessenger;
            this.mOwner.sendDtmf(c, obtainMessage);
        } else if (c == ',') {
            Handler handler = this.mHandler;
            handler.sendMessageDelayed(handler.obtainMessage(2), SatelliteSessionController.DEMO_MODE_SATELLITE_STAY_AT_LISTENING_MILLIS);
        } else if (c == ';') {
            setPostDialState(Connection.PostDialState.WAIT);
        } else {
            if (c != 'N') {
                return false;
            }
            setPostDialState(Connection.PostDialState.WILD);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void finalize() {
        releaseWakeLock();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processNextPostDialChar() {
        char c;
        Message messageForRegistrant;
        if (this.mPostDialState == Connection.PostDialState.CANCELLED) {
            return;
        }
        String str = this.mPostDialString;
        if (str == null || str.length() <= this.mNextPostDialChar) {
            setPostDialState(Connection.PostDialState.COMPLETE);
            c = 0;
        } else {
            setPostDialState(Connection.PostDialState.STARTED);
            String str2 = this.mPostDialString;
            int i = this.mNextPostDialChar;
            this.mNextPostDialChar = i + 1;
            c = str2.charAt(i);
            if (!processPostDialChar(c)) {
                this.mHandler.obtainMessage(3).sendToTarget();
                Rlog.e("ImsPhoneConnection", "processNextPostDialChar: c=" + c + " isn't valid!");
                return;
            }
        }
        notifyPostDialListenersNextChar(c);
        Registrant postDialHandler = this.mOwner.mPhone.getPostDialHandler();
        if (postDialHandler == null || (messageForRegistrant = postDialHandler.messageForRegistrant()) == null) {
            return;
        }
        Connection.PostDialState postDialState = this.mPostDialState;
        AsyncResult forMessage = AsyncResult.forMessage(messageForRegistrant);
        forMessage.result = this;
        forMessage.userObj = postDialState;
        messageForRegistrant.arg1 = c;
        messageForRegistrant.sendToTarget();
    }

    private void setPostDialState(Connection.PostDialState postDialState) {
        Connection.PostDialState postDialState2 = this.mPostDialState;
        Connection.PostDialState postDialState3 = Connection.PostDialState.STARTED;
        if (postDialState2 != postDialState3 && postDialState == postDialState3) {
            acquireWakeLock();
            this.mHandler.sendMessageDelayed(this.mHandler.obtainMessage(4), 60000L);
        } else if (postDialState2 == postDialState3 && postDialState != postDialState3) {
            this.mHandler.removeMessages(4);
            releaseWakeLock();
        }
        this.mPostDialState = postDialState;
        notifyPostDialListeners();
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private void createWakeLock(Context context) {
        this.mPartialWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "ImsPhoneConnection");
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private void acquireWakeLock() {
        Rlog.d("ImsPhoneConnection", "acquireWakeLock");
        this.mPartialWakeLock.acquire();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void releaseWakeLock() {
        PowerManager.WakeLock wakeLock = this.mPartialWakeLock;
        if (wakeLock != null) {
            synchronized (wakeLock) {
                try {
                    if (this.mPartialWakeLock.isHeld()) {
                        Rlog.d("ImsPhoneConnection", "releaseWakeLock");
                        this.mPartialWakeLock.release();
                    }
                } finally {
                }
            }
        }
    }

    private void fetchDtmfToneDelay(Phone phone) {
        PersistableBundle configForSubId = ((CarrierConfigManager) phone.getContext().getSystemService("carrier_config")).getConfigForSubId(phone.getSubId());
        if (configForSubId != null) {
            this.mDtmfToneDelay = configForSubId.getInt("ims_dtmf_tone_delay_int");
        }
    }

    @Override // com.android.internal.telephony.Connection
    public int getNumberPresentation() {
        OplusTelephonyFactory.getInstance();
        int mapCallPresentation = ((IOplusImsPhoneCallTracker) OplusTelephonyFactory.getFeatureFromCache(this.mOwner.getPhone().getPhoneId(), IOplusImsPhoneCallTracker.DEFAULT)).mapCallPresentation(this.mAddress, this.mNumberPresentation);
        this.mNumberPresentation = mapCallPresentation;
        return mapCallPresentation;
    }

    @Override // com.android.internal.telephony.Connection
    public UUSInfo getUUSInfo() {
        return this.mUusInfo;
    }

    @Override // com.android.internal.telephony.Connection
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public synchronized boolean isMultiparty() {
        if (this.mIsConferenceHostBackup && this.mDisconnected && this.mCause == 14) {
            Rlog.w("ImsPhoneConnection", "isMultiparty : mIsConferenceHostBackup = true");
            return true;
        }
        ImsCall imsCall = this.mImsCall;
        return imsCall != null && imsCall.isMultiparty();
    }

    @Override // com.android.internal.telephony.Connection
    public synchronized boolean isConferenceHost() {
        if (this.mIsConferenceHostBackup && this.mDisconnected && this.mCause == 14) {
            Rlog.w("ImsPhoneConnection", "isConferenceHost : mIsConferenceHostBackup = true");
            return true;
        }
        ImsCall imsCall = this.mImsCall;
        return imsCall != null && imsCall.isConferenceHost();
    }

    @Override // com.android.internal.telephony.Connection
    public boolean isMemberOfPeerConference() {
        return !isConferenceHost();
    }

    public synchronized ImsCall getImsCall() {
        return this.mImsCall;
    }

    public synchronized void setImsCall(ImsCall imsCall) {
        this.mImsCall = imsCall;
    }

    public void changeParent(ImsPhoneCall imsPhoneCall) {
        this.mParent = imsPhoneCall;
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public boolean update(ImsCall imsCall, Call.State state) {
        if (state == Call.State.ACTIVE) {
            if (imsCall.isPendingHold()) {
                Rlog.w("ImsPhoneConnection", "update : state is ACTIVE, but call is pending hold, skipping");
                return false;
            }
            if (this.mParent.getState().isRinging() || this.mParent.getState().isDialing()) {
                onConnectedInOrOut();
            }
            if ((this.mParent.getState().isRinging() || this.mParent == this.mOwner.mBackgroundCall) && !this.mCallManagerImpl.skipSwitchingCallToForeground(this)) {
                this.mParent.detach(this);
                ImsPhoneCall imsPhoneCall = this.mOwner.mForegroundCall;
                this.mParent = imsPhoneCall;
                imsPhoneCall.attach(this);
            }
        } else if (state == Call.State.HOLDING) {
            this.mCallManagerImpl.switchCallToBackgroundIfNecessary(this);
            OplusTelephonyFactory.getInstance();
            ((IOplusImsPhoneCallTracker) OplusTelephonyFactory.getFeatureFromCache(this.mOwner.getPhone().getPhoneId(), IOplusImsPhoneCallTracker.DEFAULT)).updateConnectedInOrOutIfNecessary(this);
            onStartedHolding();
        }
        boolean update = this.mParent.update(this, imsCall, state);
        boolean updateAddressDisplay = updateAddressDisplay(imsCall);
        boolean updateMediaCapabilities = updateMediaCapabilities(imsCall);
        boolean updateExtras = updateExtras(imsCall);
        synchronized (this) {
            try {
                ImsCall imsCall2 = this.mImsCall;
                if (imsCall2 != null && imsCall2.isMultiparty() && this.mImsCall.isConferenceHost()) {
                    Rlog.i("ImsPhoneConnection", "set mIsConferenceHostBackup true");
                    this.mIsConferenceHostBackup = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return update || updateAddressDisplay || updateMediaCapabilities || updateExtras;
    }

    public void maybeChangeRingbackState() {
        Rlog.i("ImsPhoneConnection", "maybeChangeRingbackState");
        this.mParent.maybeChangeRingbackState(this.mImsCall);
    }

    @Override // com.android.internal.telephony.Connection
    public int getPreciseDisconnectCause() {
        return this.mPreciseDisconnectCause;
    }

    public void setPreciseDisconnectCause(int i) {
        this.mPreciseDisconnectCause = i;
    }

    @Override // com.android.internal.telephony.Connection
    public void onDisconnectConferenceParticipant(Uri uri) {
        ImsCall imsCall = getImsCall();
        if (imsCall == null) {
            return;
        }
        try {
            imsCall.removeParticipants(new String[]{uri.toString()});
        } catch (ImsException unused) {
            Rlog.e("ImsPhoneConnection", "onDisconnectConferenceParticipant: no session in place. Failed to disconnect endpoint = " + uri);
        }
    }

    public void setConferenceConnectTime(long j) {
        this.mConferenceConnectTime = j;
    }

    public long getConferenceConnectTime() {
        return this.mConferenceConnectTime;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean updateAddressDisplay(com.android.ims.ImsCall r9) {
        /*
            r8 = this;
            r0 = 0
            if (r9 != 0) goto L4
            return r0
        L4:
            android.telephony.ims.ImsCallProfile r9 = r9.getCallProfile()
            if (r9 == 0) goto Lda
            boolean r1 = r8.isIncoming()
            if (r1 != 0) goto L18
            com.android.internal.telephony.IOplusCallManager r1 = r8.mCallManagerImpl
            boolean r1 = r1.allowedUpdateMOAddress()
            if (r1 == 0) goto Lda
        L18:
            com.android.internal.telephony.OplusTelephonyFactory.getInstance()
            com.android.internal.telephony.imsphone.ImsPhoneCallTracker r1 = r8.mOwner
            com.android.internal.telephony.imsphone.ImsPhone r1 = r1.getPhone()
            int r1 = r1.getPhoneId()
            com.android.internal.telephony.imsphone.IOplusImsPhoneCallTracker r2 = com.android.internal.telephony.imsphone.IOplusImsPhoneCallTracker.DEFAULT
            com.android.internal.telephony.common.IOplusCommonFeature r1 = com.android.internal.telephony.OplusTelephonyFactory.getFeatureFromCache(r1, r2)
            com.android.internal.telephony.imsphone.IOplusImsPhoneCallTracker r1 = (com.android.internal.telephony.imsphone.IOplusImsPhoneCallTracker) r1
            java.lang.String r2 = "oi"
            java.lang.String r2 = r9.getCallExtra(r2)
            java.lang.String r3 = "cna"
            java.lang.String r3 = r9.getCallExtra(r3)
            java.lang.String r4 = "oir"
            int r4 = r9.getCallExtraInt(r4)
            int r4 = android.telephony.ims.ImsCallProfile.OIRToPresentation(r4)
            int r4 = r1.callNumberPresentation(r8, r4)
            java.lang.String r5 = "cnap"
            int r9 = r9.getCallExtraInt(r5)
            int r9 = android.telephony.ims.ImsCallProfile.OIRToPresentation(r9)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "updateAddressDisplay: callId = "
            r5.append(r6)
            java.lang.String r6 = r8.getTelecomCallId()
            r5.append(r6)
            java.lang.String r6 = " address = "
            r5.append(r6)
            java.lang.String r6 = "ImsPhoneConnection"
            java.lang.String r7 = com.android.telephony.Rlog.pii(r6, r2)
            r5.append(r7)
            java.lang.String r7 = " name = "
            r5.append(r7)
            java.lang.String r7 = com.android.telephony.Rlog.pii(r6, r3)
            r5.append(r7)
            java.lang.String r7 = " nump = "
            r5.append(r7)
            r5.append(r4)
            java.lang.String r7 = " namep = "
            r5.append(r7)
            r5.append(r9)
            java.lang.String r5 = r5.toString()
            com.android.telephony.Rlog.d(r6, r5)
            boolean r5 = r8.mIsMergeInProcess
            if (r5 != 0) goto Lda
            java.lang.String r1 = r1.changeAddrIfNeed(r2)
            java.lang.String r2 = r8.mAddress
            boolean r2 = equalsBaseDialString(r2, r1)
            r5 = 1
            if (r2 != 0) goto Lad
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto Lad
            r8.mAddress = r1
            r0 = r5
        Lad:
            boolean r1 = android.text.TextUtils.isEmpty(r3)
            if (r1 == 0) goto Lc1
            java.lang.String r1 = r8.mCnapName
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto Lcc
            java.lang.String r0 = ""
            r8.mCnapName = r0
        Lbf:
            r0 = r5
            goto Lcc
        Lc1:
            java.lang.String r1 = r8.mCnapName
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto Lcc
            r8.mCnapName = r3
            goto Lbf
        Lcc:
            int r1 = r8.mNumberPresentation
            if (r1 == r4) goto Ld3
            r8.mNumberPresentation = r4
            r0 = r5
        Ld3:
            int r1 = r8.mCnapNamePresentation
            if (r1 == r9) goto Lda
            r8.mCnapNamePresentation = r9
            r0 = r5
        Lda:
            if (r0 == 0) goto Le1
            com.android.internal.telephony.IOplusCallManager r9 = r8.mCallManagerImpl
            r9.setConnectionAddressDisplay(r8)
        Le1:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.imsphone.ImsPhoneConnection.updateAddressDisplay(com.android.ims.ImsCall):boolean");
    }

    public boolean updateMediaCapabilities(ImsCall imsCall) {
        boolean z;
        int removeCapability;
        boolean z2;
        int i;
        boolean z3 = false;
        if (imsCall == null) {
            return false;
        }
        try {
            ImsCallProfile callProfile = imsCall.getCallProfile();
            if (callProfile != null) {
                int videoState = getVideoState();
                int videoStateFromImsCallProfile = ImsCallProfile.getVideoStateFromImsCallProfile(callProfile);
                if (videoState != videoStateFromImsCallProfile) {
                    if (VideoProfile.isPaused(videoState) && !VideoProfile.isPaused(videoStateFromImsCallProfile)) {
                        this.mShouldIgnoreVideoStateChanges = false;
                    }
                    if (this.mShouldIgnoreVideoStateChanges) {
                        Rlog.d("ImsPhoneConnection", "updateMediaCapabilities - ignoring video state change due to paused state.");
                        z = false;
                    } else {
                        updateVideoState(videoStateFromImsCallProfile);
                        z = true;
                    }
                    try {
                        if (!VideoProfile.isPaused(videoState) && VideoProfile.isPaused(videoStateFromImsCallProfile)) {
                            this.mShouldIgnoreVideoStateChanges = true;
                        }
                    } catch (ImsException unused) {
                        z3 = z;
                    }
                } else {
                    z = false;
                }
                ImsStreamMediaProfile imsStreamMediaProfile = callProfile.mMediaProfile;
                if (imsStreamMediaProfile != null) {
                    boolean isRttCall = imsStreamMediaProfile.isRttCall();
                    this.mIsRttEnabledForCall = isRttCall;
                    if (isRttCall && this.mRttTextHandler == null) {
                        Rlog.d("ImsPhoneConnection", "updateMediaCapabilities -- turning RTT on, profile=" + callProfile);
                        startRttTextProcessing();
                        onRttInitiated();
                        try {
                            this.mOwner.getPhone().getVoiceCallSessionStats().onRttStarted(this);
                        } catch (ImsException unused2) {
                            z3 = true;
                        }
                    } else {
                        if (!isRttCall && this.mRttTextHandler != null) {
                            Rlog.d("ImsPhoneConnection", "updateMediaCapabilities -- turning RTT off, profile=" + callProfile);
                            this.mRttTextHandler.tearDown();
                            this.mRttTextHandler = null;
                            this.mRttTextStream = null;
                            onRttTerminated();
                        }
                        IOplusNhsCallTracker iOplusNhsCallTracker = (IOplusNhsCallTracker) OplusTelephonyFactory.getInstance().getFeature(IOplusNhsCallTracker.DEFAULT, this.mOwner.getPhone().getContext());
                        Rlog.d("ImsPhoneConnection", "updateImsCallMediaCapabilities.");
                        iOplusNhsCallTracker.updateImsCallMediaCapabilities(this.mOwner.getPhone(), this.mIsRttEnabledForCall);
                    }
                    z = true;
                    IOplusNhsCallTracker iOplusNhsCallTracker2 = (IOplusNhsCallTracker) OplusTelephonyFactory.getInstance().getFeature(IOplusNhsCallTracker.DEFAULT, this.mOwner.getPhone().getContext());
                    Rlog.d("ImsPhoneConnection", "updateImsCallMediaCapabilities.");
                    iOplusNhsCallTracker2.updateImsCallMediaCapabilities(this.mOwner.getPhone(), this.mIsRttEnabledForCall);
                }
            } else {
                z = false;
            }
            int connectionCapabilities = getConnectionCapabilities();
            if (this.mOwner.isCarrierDowngradeOfVtCallSupported()) {
                removeCapability = com.android.internal.telephony.Connection.addCapability(connectionCapabilities, 3);
            } else {
                removeCapability = com.android.internal.telephony.Connection.removeCapability(connectionCapabilities, 3);
            }
            ImsCallProfile localCallProfile = imsCall.getLocalCallProfile();
            Rlog.v("ImsPhoneConnection", "update localCallProfile=" + localCallProfile);
            if (localCallProfile != null) {
                removeCapability = applyLocalCallCapabilities(localCallProfile, removeCapability);
            }
            ImsCallProfile remoteCallProfile = imsCall.getRemoteCallProfile();
            Rlog.v("ImsPhoneConnection", "update remoteCallProfile=" + remoteCallProfile);
            if (remoteCallProfile != null) {
                removeCapability = ((IOplusCallManager) OplusTelephonyFactory.getInstance().getFeature(IOplusCallManager.DEFAULT, new Object[0])).applyVideoRingtoneCapabilities(remoteCallProfile, applyRemoteCallCapabilities(remoteCallProfile, removeCapability));
            }
            if (getConnectionCapabilities() != removeCapability) {
                setConnectionCapabilities(removeCapability);
                z = true;
            }
            if (!this.mOwner.isViLteDataMetered()) {
                Rlog.v("ImsPhoneConnection", "data is not metered");
            } else {
                ImsVideoCallProviderWrapper imsVideoCallProviderWrapper = this.mImsVideoCallProviderWrapper;
                if (imsVideoCallProviderWrapper != null) {
                    imsVideoCallProviderWrapper.setIsVideoEnabled(hasCapabilities(4));
                }
            }
            if (localCallProfile == null || (i = localCallProfile.mMediaProfile.mAudioQuality) == this.mAudioCodec) {
                z2 = false;
                z3 = z;
            } else {
                this.mAudioCodec = i;
                this.mMetrics.writeAudioCodecIms(this.mOwner.mPhone.getPhoneId(), imsCall.getCallSession());
                this.mOwner.getPhone().getVoiceCallSessionStats().onAudioCodecChanged(this, this.mAudioCodec);
                z2 = true;
                z3 = true;
            }
            if (localCallProfile != null && localCallProfile.mMediaProfile.getAudioCodecAttributes() != null) {
                AudioCodecAttributes audioCodecAttributes = localCallProfile.mMediaProfile.getAudioCodecAttributes();
                if (Math.abs(this.mAudioCodecBitrateKbps - ((Float) audioCodecAttributes.getBitrateRangeKbps().getUpper()).floatValue()) > 0.01f) {
                    this.mAudioCodecBitrateKbps = ((Float) audioCodecAttributes.getBitrateRangeKbps().getUpper()).floatValue();
                    z2 = true;
                    z3 = true;
                }
                if (Math.abs(this.mAudioCodecBandwidthKhz - ((Float) audioCodecAttributes.getBandwidthRangeKhz().getUpper()).floatValue()) > 0.01f) {
                    this.mAudioCodecBandwidthKhz = ((Float) audioCodecAttributes.getBandwidthRangeKhz().getUpper()).floatValue();
                    z2 = true;
                    z3 = true;
                }
            }
            if (z2) {
                Rlog.i("ImsPhoneConnection", "updateMediaCapabilities: mediate attributes changed: codec = " + this.mAudioCodec + ", bitRate=" + this.mAudioCodecBitrateKbps + ", bandwidth=" + this.mAudioCodecBandwidthKhz);
                notifyMediaAttributesChanged();
            }
            int audioQualityFromCallProfile = getAudioQualityFromCallProfile(localCallProfile, remoteCallProfile);
            if (getAudioQuality() != audioQualityFromCallProfile) {
                setAudioQuality(audioQualityFromCallProfile);
                return true;
            }
        } catch (ImsException unused3) {
        }
        return z3;
    }

    private void updateVideoState(int i) {
        ImsVideoCallProviderWrapper imsVideoCallProviderWrapper = this.mImsVideoCallProviderWrapper;
        if (imsVideoCallProviderWrapper != null) {
            imsVideoCallProviderWrapper.onVideoStateChanged(i);
        }
        setVideoState(i);
        this.mOwner.getPhone().getVoiceCallSessionStats().onVideoStateChange(this, i);
    }

    public void startRtt(Connection.RttTextStream rttTextStream) {
        ImsCall imsCall = getImsCall();
        if (imsCall == null) {
            Rlog.w("ImsPhoneConnection", "startRtt failed, imsCall is null");
        } else {
            imsCall.sendRttModifyRequest(true);
            setCurrentRttTextStream(rttTextStream);
        }
    }

    public void stopRtt() {
        ImsCall imsCall = getImsCall();
        if (imsCall == null) {
            Rlog.w("ImsPhoneConnection", "stopRtt failed, imsCall is null");
        } else {
            imsCall.sendRttModifyRequest(false);
        }
    }

    public void sendRttModifyResponse(Connection.RttTextStream rttTextStream) {
        boolean z = rttTextStream != null;
        ImsCall imsCall = getImsCall();
        if (imsCall == null) {
            Rlog.w("ImsPhoneConnection", "sendRttModifyResponse failed, imsCall is null");
            return;
        }
        imsCall.sendRttModifyResponse(z);
        if (!z) {
            Rlog.e("ImsPhoneConnection", "sendRttModifyResponse: foreground call has no connections");
        } else {
            setCurrentRttTextStream(rttTextStream);
        }
    }

    public void onRttMessageReceived(String str) {
        synchronized (this) {
            try {
                if (this.mRttTextHandler == null) {
                    Rlog.w("ImsPhoneConnection", "onRttMessageReceived: RTT text handler not available. Attempting to create one.");
                    if (this.mRttTextStream == null) {
                        Rlog.e("ImsPhoneConnection", "onRttMessageReceived: Unable to process incoming message. No textstream available");
                        return;
                    }
                    createRttTextHandler();
                }
                this.mRttTextHandler.sendToInCall(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onRttAudioIndicatorChanged(ImsStreamMediaProfile imsStreamMediaProfile) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("android.telecom.extra.IS_RTT_AUDIO_PRESENT", imsStreamMediaProfile.isReceivingRttAudio());
        onConnectionEvent("android.telecom.event.RTT_AUDIO_INDICATION_CHANGED", bundle);
    }

    public void setCurrentRttTextStream(Connection.RttTextStream rttTextStream) {
        synchronized (this) {
            try {
                this.mRttTextStream = rttTextStream;
                if (this.mRttTextHandler == null && this.mIsRttEnabledForCall) {
                    Rlog.i("ImsPhoneConnection", "setCurrentRttTextStream: Creating a text handler");
                    createRttTextHandler();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public EmergencyNumberTracker getEmergencyNumberTracker() {
        ImsPhone phone;
        ImsPhoneCallTracker imsPhoneCallTracker = this.mOwner;
        if (imsPhoneCallTracker == null || (phone = imsPhoneCallTracker.getPhone()) == null) {
            return null;
        }
        return phone.getEmergencyNumberTracker();
    }

    public boolean hasRttTextStream() {
        return this.mRttTextStream != null;
    }

    public boolean isRttEnabledForCall() {
        return this.mIsRttEnabledForCall;
    }

    public void startRttTextProcessing() {
        synchronized (this) {
            try {
                if (this.mRttTextStream == null) {
                    Rlog.w("ImsPhoneConnection", "startRttTextProcessing: no RTT text stream. Ignoring.");
                } else if (this.mRttTextHandler != null) {
                    Rlog.w("ImsPhoneConnection", "startRttTextProcessing: RTT text handler already exists");
                } else {
                    createRttTextHandler();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void createRttTextHandler() {
        ImsRttTextHandler imsRttTextHandler = new ImsRttTextHandler(Looper.getMainLooper(), new ImsRttTextHandler.NetworkWriter() { // from class: com.android.internal.telephony.imsphone.ImsPhoneConnection$$ExternalSyntheticLambda0
            @Override // com.android.internal.telephony.imsphone.ImsRttTextHandler.NetworkWriter
            public final void write(String str) {
                ImsPhoneConnection.this.lambda$createRttTextHandler$0(str);
            }
        });
        this.mRttTextHandler = imsRttTextHandler;
        imsRttTextHandler.initialize(this.mRttTextStream);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createRttTextHandler$0(String str) {
        ImsCall imsCall = getImsCall();
        if (imsCall != null) {
            imsCall.sendRttMessage(str);
        } else {
            Rlog.w("ImsPhoneConnection", "createRttTextHandler: imsCall is null");
        }
    }

    private void updateImsCallRatFromExtras(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        if (bundle.containsKey("android.telephony.ims.extra.CALL_NETWORK_TYPE") || bundle.containsKey("CallRadioTech") || bundle.containsKey("callRadioTech")) {
            ImsCall imsCall = getImsCall();
            setCallRadioTech(ServiceState.networkTypeToRilRadioTechnology(imsCall != null ? imsCall.getNetworkType() : 0));
        }
    }

    private void updateEmergencyCallFromExtras(Bundle bundle) {
        if (bundle != null && bundle.getBoolean("e_call")) {
            setIsNetworkIdentifiedEmergencyCall(true);
        }
    }

    private void updateForwardedNumberFromExtras(Bundle bundle) {
        String[] stringArray;
        if (bundle == null || !bundle.containsKey("android.telephony.ims.extra.FORWARDED_NUMBER") || (stringArray = bundle.getStringArray("android.telephony.ims.extra.FORWARDED_NUMBER")) == null) {
            return;
        }
        this.mForwardedNumber = new ArrayList<>(Arrays.asList(stringArray));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean updateExtras(ImsCall imsCall) {
        if (imsCall == null) {
            return false;
        }
        ImsCallProfile callProfile = imsCall.getCallProfile();
        Bundle bundle = callProfile != null ? callProfile.mCallExtras : null;
        if (bundle == null) {
            Rlog.d("ImsPhoneConnection", "Call profile extras are null.");
        }
        boolean z = !areBundlesEqual(bundle, this.mExtras);
        if (z) {
            updateImsCallRatFromExtras(bundle);
            updateEmergencyCallFromExtras(bundle);
            updateForwardedNumberFromExtras(bundle);
            synchronized (this.mExtras) {
                try {
                    this.mExtras.clear();
                    if (bundle != null) {
                        this.mExtras.putAll(bundle);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (Flags.businessCallComposer()) {
                maybeInjectBusinessComposerExtras(this.mExtras);
            }
            setConnectionExtras(this.mExtras);
        }
        return z;
    }

    @VisibleForTesting
    public void maybeInjectBusinessComposerExtras(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        if (!this.mIsBusinessComposerFeatureEnabled) {
            Rlog.i("ImsPhoneConnection", "mIBCE: business composer feature is NOT enabled");
            return;
        }
        try {
            if (bundle.containsKey("android.telephony.ims.extra.IS_BUSINESS_CALL") && !bundle.containsKey("android.telecom.extra.IS_BUSINESS_CALL")) {
                boolean z = bundle.getBoolean("android.telephony.ims.extra.IS_BUSINESS_CALL");
                Rlog.i("ImsPhoneConnection", String.format("mIBCE: EXTRA_IS_BUSINESS_CALL=[%s]", Boolean.valueOf(z)));
                bundle.putBoolean("android.telecom.extra.IS_BUSINESS_CALL", z);
            }
            if (!bundle.containsKey("android.telephony.ims.extra.ASSERTED_DISPLAY_NAME") || bundle.containsKey("android.telecom.extra.ASSERTED_DISPLAY_NAME")) {
                return;
            }
            String string = bundle.getString("android.telephony.ims.extra.ASSERTED_DISPLAY_NAME");
            Rlog.i("ImsPhoneConnection", String.format("mIBCE: ASSERTED_DISPLAY_NAME=[%s]", string));
            bundle.putString("android.telecom.extra.ASSERTED_DISPLAY_NAME", string);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @VisibleForTesting
    public boolean getIsBusinessComposerFeatureEnabled() {
        return this.mIsBusinessComposerFeatureEnabled;
    }

    @VisibleForTesting
    public void setIsBusinessComposerFeatureEnabled(Phone phone) {
        boolean z = isBusinessComposerEnabledByConfig(phone) && isBusinessOnlyCallComposerEnabledByUser(phone);
        this.mIsBusinessComposerFeatureEnabled = z;
        Rlog.i("ImsPhoneConnection", String.format("setIsBusinessComposerFeatureEnabled:  mIsBusinessComposerFeatureEnabled=[%b], phone=[%s]", Boolean.valueOf(z), phone));
    }

    @VisibleForTesting
    public boolean isBusinessComposerEnabledByConfig(Phone phone) {
        CarrierConfigManager carrierConfigManager = (CarrierConfigManager) phone.getContext().getSystemService(CarrierConfigManager.class);
        PersistableBundle configForSubId = carrierConfigManager != null ? carrierConfigManager.getConfigForSubId(phone.getSubId()) : null;
        if (configForSubId != null) {
            return configForSubId.getBoolean("supports_business_call_composer_bool");
        }
        return CarrierConfigManager.getDefaultConfig().getBoolean("supports_business_call_composer_bool");
    }

    @VisibleForTesting
    public boolean isBusinessOnlyCallComposerEnabledByUser(Phone phone) {
        if (phone == null || phone.getContext() == null) {
            return false;
        }
        TelephonyManager telephonyManager = (TelephonyManager) phone.getContext().getSystemService("phone");
        if (telephonyManager != null) {
            return telephonyManager.getCallComposerStatus() == 2 || telephonyManager.getCallComposerStatus() == 1;
        }
        Rlog.e("ImsPhoneConnection", "isBusinessOnlyCallComposerEnabledByUser: TelephonyManager is null");
        return false;
    }

    private static boolean areBundlesEqual(Bundle bundle, Bundle bundle2) {
        if (bundle == null || bundle2 == null) {
            return bundle == bundle2;
        }
        if (bundle.size() != bundle2.size()) {
            return false;
        }
        for (String str : bundle.keySet()) {
            if (str != null && !Objects.equals(bundle.get(str), bundle2.get(str))) {
                return false;
            }
        }
        return true;
    }

    private int getAudioQualityFromCallProfile(ImsCallProfile imsCallProfile, ImsCallProfile imsCallProfile2) {
        ImsStreamMediaProfile imsStreamMediaProfile;
        if (imsCallProfile == null || imsCallProfile2 == null || (imsStreamMediaProfile = imsCallProfile.mMediaProfile) == null) {
            return 1;
        }
        int i = imsStreamMediaProfile.mAudioQuality;
        boolean z = false;
        boolean z2 = i == 18 || i == 19 || i == 20;
        if ((i == 2 || i == 6 || z2) && imsCallProfile2.getRestrictCause() == 0) {
            z = true;
        }
        OplusTelephonyFactory.getInstance();
        if (((IOplusImsPhoneCallTracker) OplusTelephonyFactory.getFeatureFromCache(this.mOwner.getPhone().getPhoneId(), IOplusImsPhoneCallTracker.DEFAULT)).showHdPlusIfNeed(imsCallProfile)) {
            return 100;
        }
        return z ? 2 : 1;
    }

    @Override // com.android.internal.telephony.Connection
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[ImsPhoneConnection objId: ");
        sb.append(System.identityHashCode(this));
        sb.append(" telecomCallID: ");
        sb.append(getTelecomCallId());
        sb.append(" address: ");
        sb.append(Rlog.pii("ImsPhoneConnection", getAddress()));
        sb.append(" isAdhocConf: ");
        sb.append(isAdhocConference() ? "Y" : "N");
        sb.append(" ImsCall: ");
        synchronized (this) {
            try {
                ImsCall imsCall = this.mImsCall;
                if (imsCall == null) {
                    sb.append("null");
                } else {
                    sb.append(imsCall);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // com.android.internal.telephony.Connection
    public void setVideoProvider(Connection.VideoProvider videoProvider) {
        super.setVideoProvider(videoProvider);
        if (videoProvider instanceof ImsVideoCallProviderWrapper) {
            this.mImsVideoCallProviderWrapper = (ImsVideoCallProviderWrapper) videoProvider;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isEmergency() {
        return this.mIsEmergency;
    }

    protected boolean isWpsCall() {
        return this.mIsWpsCall;
    }

    public boolean isCrossSimCall() {
        ImsCall imsCall = this.mImsCall;
        if (imsCall == null) {
            return this.mExtras.getBoolean("android.telephony.ims.extra.IS_CROSS_SIM_CALL");
        }
        return imsCall.isCrossSimCall();
    }

    public void onReceiveSessionModifyResponse(int i, VideoProfile videoProfile, VideoProfile videoProfile2) {
        if (i == 1 && this.mShouldIgnoreVideoStateChanges) {
            int videoState = getVideoState();
            int videoState2 = videoProfile2.getVideoState();
            int i2 = (videoState ^ videoState2) & 3;
            if (i2 == 0) {
                return;
            }
            int i3 = (videoState & (~(i2 & videoState))) | (videoState2 & i2);
            Rlog.d("ImsPhoneConnection", "onReceiveSessionModifyResponse : received " + VideoProfile.videoStateToString(videoProfile.getVideoState()) + " / " + VideoProfile.videoStateToString(videoProfile2.getVideoState()) + " while paused ; sending new videoState = " + VideoProfile.videoStateToString(i3));
            setVideoState(i3);
        }
    }

    public void pauseVideo(int i) {
        ImsVideoCallProviderWrapper imsVideoCallProviderWrapper = this.mImsVideoCallProviderWrapper;
        if (imsVideoCallProviderWrapper == null) {
            return;
        }
        imsVideoCallProviderWrapper.pauseVideo(getVideoState(), i);
    }

    public void resumeVideo(int i) {
        ImsVideoCallProviderWrapper imsVideoCallProviderWrapper = this.mImsVideoCallProviderWrapper;
        if (imsVideoCallProviderWrapper == null) {
            return;
        }
        imsVideoCallProviderWrapper.resumeVideo(getVideoState(), i);
    }

    public boolean wasVideoPausedFromSource(int i) {
        ImsVideoCallProviderWrapper imsVideoCallProviderWrapper = this.mImsVideoCallProviderWrapper;
        if (imsVideoCallProviderWrapper == null) {
            return false;
        }
        return imsVideoCallProviderWrapper.wasVideoPausedFromSource(i);
    }

    public void handleMergeStart() {
        this.mIsMergeInProcess = true;
        onConnectionEvent("android.telecom.event.MERGE_START", null);
    }

    public void handleMergeComplete() {
        this.mIsMergeInProcess = false;
    }

    public void setRemotelyHeld() {
        this.mIsHeldByRemote = true;
        onConnectionEvent("android.telecom.event.CALL_REMOTELY_HELD", null);
    }

    public void setRemotelyUnheld() {
        this.mIsHeldByRemote = false;
        onConnectionEvent("android.telecom.event.CALL_REMOTELY_UNHELD", null);
    }

    public boolean isHeldByRemote() {
        Rlog.i("ImsPhoneConnection", "isHeldByRemote=" + this.mIsHeldByRemote);
        return this.mIsHeldByRemote;
    }

    public void changeToPausedState() {
        int videoState = getVideoState() | 4;
        Rlog.i("ImsPhoneConnection", "ImsPhoneConnection: changeToPausedState - setting paused bit; newVideoState=" + VideoProfile.videoStateToString(videoState));
        updateVideoState(videoState);
        this.mShouldIgnoreVideoStateChanges = true;
    }

    public void changeToUnPausedState() {
        int videoState = getVideoState() & (-5);
        Rlog.i("ImsPhoneConnection", "ImsPhoneConnection: changeToUnPausedState - unsetting paused bit; newVideoState=" + VideoProfile.videoStateToString(videoState));
        updateVideoState(videoState);
        this.mShouldIgnoreVideoStateChanges = false;
    }

    public void setLocalVideoCapable(boolean z) {
        this.mIsLocalVideoCapable = z;
        Rlog.i("ImsPhoneConnection", "setLocalVideoCapable: mIsLocalVideoCapable = " + this.mIsLocalVideoCapable + "; updating local video availability.");
        updateMediaCapabilities(getImsCall());
    }

    public void sendRtpHeaderExtensions(@NonNull Set<RtpHeaderExtension> set) {
        if (this.mImsCall == null) {
            Rlog.w("ImsPhoneConnection", "sendRtpHeaderExtensions: Not an IMS call");
            return;
        }
        Rlog.i("ImsPhoneConnection", "sendRtpHeaderExtensions: numExtensions = " + set.size());
        this.mImsCall.sendRtpHeaderExtensions(set);
    }

    public Set<RtpHeaderExtensionType> getAcceptedRtpHeaderExtensions() {
        ImsCall imsCall = this.mImsCall;
        if (imsCall == null || imsCall.getCallProfile() == null) {
            return Collections.EMPTY_SET;
        }
        return this.mImsCall.getCallProfile().getAcceptedRtpHeaderExtensionTypes();
    }

    public void setImsReasonInfo(@Nullable ImsReasonInfo imsReasonInfo) {
        this.mImsReasonInfo = imsReasonInfo;
    }

    @Nullable
    public ImsReasonInfo getImsReasonInfo() {
        return this.mImsReasonInfo;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getCallPriority() {
        if (isEmergency()) {
            return 2;
        }
        return isWpsCall() ? 1 : 0;
    }

    @Override // com.android.internal.telephony.Connection
    public synchronized Bundle getConnectionExtras() {
        return this.mExtras == null ? null : new Bundle(this.mExtras);
    }

    public void setDeferDialStatus(ImsPhone.ImsDialArgs.DeferDial deferDial) {
        this.mDeferDial = deferDial;
    }

    public ImsPhone.ImsDialArgs.DeferDial getDeferDialStatus() {
        return this.mDeferDial;
    }

    @Override // com.android.internal.telephony.Connection
    public void updateConferenceParticipants(List<ConferenceParticipant> list) {
        this.mConferenceParticipants = list;
        removeHostAddress();
        super.updateConferenceParticipants(list);
    }

    public String getConferenceParticipantAddress(int i) {
        List<ConferenceParticipant> list = this.mConferenceParticipants;
        if (list == null) {
            Rlog.d("ImsPhoneConnection", "getConferenceParticipantAddress(): no XML information");
            return PhoneConfigurationManager.SSSS;
        }
        if (i < 0 || i >= list.size()) {
            Rlog.d("ImsPhoneConnection", "getConferenceParticipantAddress(): invalid index: " + i);
            return PhoneConfigurationManager.SSSS;
        }
        ConferenceParticipant conferenceParticipant = this.mConferenceParticipants.get(i);
        if (conferenceParticipant == null) {
            Rlog.d("ImsPhoneConnection", "getConferenceParticipantAddress(): empty participant info");
            return PhoneConfigurationManager.SSSS;
        }
        return conferenceParticipant.getHandle().toString();
    }

    private void removeHostAddress() {
        ConferenceParticipant conferenceParticipant;
        ArrayList arrayList = new ArrayList();
        ImsPhone imsPhone = this.mOwner.mPhone;
        if (imsPhone.getCurrentSubscriberUris() != null) {
            arrayList.addAll(new ArrayList(Arrays.asList(imsPhone.getCurrentSubscriberUris())));
            Uri[] uriArr = (Uri[]) arrayList.toArray(new Uri[arrayList.size()]);
            Iterator<ConferenceParticipant> it = this.mConferenceParticipants.iterator();
            while (true) {
                if (!it.hasNext()) {
                    conferenceParticipant = null;
                    break;
                } else {
                    conferenceParticipant = it.next();
                    if (isParticipantHost(uriArr, conferenceParticipant.getHandle())) {
                        break;
                    }
                }
            }
            if (conferenceParticipant != null) {
                this.mConferenceParticipants.remove(conferenceParticipant);
            }
            Rlog.d("ImsPhoneConnection", "remove host participant: " + conferenceParticipant);
            return;
        }
        Rlog.d("ImsPhoneConnection", "remove host participant failed ");
    }

    private boolean isParticipantHost(Uri[] uriArr, Uri uri) {
        if (uriArr == null || uriArr.length == 0 || uri == null) {
            Rlog.d("ImsPhoneConnection", "isParticipantHost(N) : host or participant uri null");
            return false;
        }
        String[] split = uri.getSchemeSpecificPart().split("[@;:]");
        if (split.length == 0) {
            return false;
        }
        String str = split[0];
        for (Uri uri2 : uriArr) {
            if (uri2 != null && PhoneNumberUtils.compare(uri2.getSchemeSpecificPart(), str)) {
                return true;
            }
        }
        return false;
    }

    public IImsPhoneConnectionWrapper getImsWrapper() {
        return this.mWrapper;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    private class ImsPhoneConnectionWrapper implements IImsPhoneConnectionWrapper {
        private ImsPhoneConnectionWrapper() {
        }

        @Override // com.android.internal.telephony.imsphone.IImsPhoneConnectionWrapper
        public ImsVideoCallProviderWrapper getImsVideoCallProviderWrapper() {
            return ImsPhoneConnection.this.mImsVideoCallProviderWrapper;
        }

        @Override // com.android.internal.telephony.imsphone.IImsPhoneConnectionWrapper
        public ImsRttTextHandler getImsRttTextHandler() {
            return ImsPhoneConnection.this.mRttTextHandler;
        }

        @Override // com.android.internal.telephony.imsphone.IImsPhoneConnectionWrapper
        public void releaseWakeLock() {
            ImsPhoneConnection.this.releaseWakeLock();
        }
    }
}
