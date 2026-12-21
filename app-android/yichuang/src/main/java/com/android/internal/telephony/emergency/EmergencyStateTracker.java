package com.android.internal.telephony.emergency;

import androidx.annotation.NonNull;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.internal.telephony.sysprop.TelephonyProperties;
import android.os.AsyncResult;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.PersistableBundle;
import android.os.PowerManager;
import android.os.SystemClock;
import android.os.UserHandle;
import android.preference.PreferenceManager;
import android.provider.Settings;
import android.telecom.Connection;
import android.telephony.CarrierConfigManager;
import android.telephony.EmergencyRegistrationResult;
import android.telephony.NetworkRegistrationInfo;
import android.telephony.ServiceState;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.util.ArrayMap;
import android.util.ArraySet;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.Call;
import com.android.internal.telephony.CallStateException;
import com.android.internal.telephony.Connection;
import com.android.internal.telephony.GsmCdmaPhone;
import com.android.internal.telephony.NetworkTypeController$$ExternalSyntheticLambda0;
import com.android.internal.telephony.Phone;
import com.android.internal.telephony.PhoneConfigurationManager;
import com.android.internal.telephony.PhoneFactory;
import com.android.internal.telephony.data.PhoneSwitcher;
import com.android.internal.telephony.emergency.RadioOnStateListener;
import com.android.internal.telephony.imsphone.ImsPhoneConnection;
import com.android.internal.telephony.satellite.SatelliteController;
import com.android.internal.telephony.satellite.SatelliteSessionController;
import com.android.internal.telephony.util.NetworkStackConstants;
import com.android.telephony.Rlog;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.function.Function;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class EmergencyStateTracker {

    @VisibleForTesting
    public static final int DEFAULT_WAIT_FOR_IN_SERVICE_TIMEOUT_MS = 3000;
    public static final int EMERGENCY_TYPE_CALL = 1;
    public static final int EMERGENCY_TYPE_SMS = 2;
    private static EmergencyStateTracker INSTANCE = null;

    @VisibleForTesting
    public static final int MSG_EXIT_EMERGENCY_MODE_DONE = 2;

    @VisibleForTesting
    public static final int MSG_NEW_RINGING_CONNECTION = 5;

    @VisibleForTesting
    public static final int MSG_SET_EMERGENCY_CALLBACK_MODE_DONE = 3;

    @VisibleForTesting
    public static final int MSG_SET_EMERGENCY_MODE_DONE = 1;

    @VisibleForTesting
    public static final int MSG_VOICE_REG_STATE_CHANGED = 6;
    private CompletableFuture<Integer> mCallEmergencyModeFuture;
    private final CarrierConfigManager.CarrierConfigChangeListener mCarrierConfigChangeListener;
    private final CarrierConfigManager mConfigManager;
    private final Context mContext;
    private final BroadcastReceiver mEcmExitReceiver;
    private final long mEcmExitTimeoutMs;
    private CompletableFuture<Boolean> mEmergencyTransportChangedFuture;
    private final Handler mHandler;
    private boolean mIsEmergencyCallStartedDuringEmergencySms;
    private boolean mIsEmergencyModeInProgress;
    private boolean mIsEmergencySmsStartedDuringScbm;
    private boolean mIsInEcm;
    private boolean mIsInEmergencyCall;
    private boolean mIsInScbm;
    private final boolean mIsSuplDdsSwitchRequiredForEmergencyCall;
    private boolean mIsTestEmergencyNumber;
    private boolean mIsTestEmergencyNumberForSms;
    private boolean mIsWaitingForRadioOff;
    private EmergencyRegistrationResult mLastEmergencyRegistrationResult;
    private Connection mNormalRoutingEmergencyConnection;
    private Runnable mOnEcmExitCompleteRunnable;
    private int mOngoingCallProperties;
    private Connection mOngoingConnection;
    private Phone mPhone;
    private PhoneFactoryProxy mPhoneFactoryProxy;
    private PhoneSwitcherProxy mPhoneSwitcherProxy;
    private RadioOnHelper mRadioOnHelper;
    private boolean mSentEmergencyCallState;
    private CompletableFuture<Integer> mSmsEmergencyModeFuture;
    private Phone mSmsPhone;
    private final TelephonyManagerProxy mTelephonyManagerProxy;
    private final PowerManager.WakeLock mWakeLock;
    private boolean mWasEmergencyModeSetOnModem;
    private int mEmergencyMode = 0;
    private final Runnable mExitEcmRunnable = new Runnable() { // from class: com.android.internal.telephony.emergency.EmergencyStateTracker$$ExternalSyntheticLambda4
        @Override // java.lang.Runnable
        public final void run() {
            EmergencyStateTracker.this.exitEmergencyCallbackMode();
        }
    };
    private final Set<Connection> mActiveEmergencyCalls = new ArraySet();
    private int mEmergencyCallDomain = 0;
    private final Set<String> mOngoingEmergencySmsIds = new ArraySet();
    private final Object mRegistrantidentifier = new Object();
    private final ArrayMap<Integer, Boolean> mNoSimEcbmSupported = new ArrayMap<>();
    private final ArrayMap<Integer, Boolean> mBroadcastEmergencyCallStateChanges = new ArrayMap<>();

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public @interface EmergencyType {
    }

    @VisibleForTesting
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public interface PhoneFactoryProxy {
        Phone[] getPhones();
    }

    @VisibleForTesting
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public interface PhoneSwitcherProxy {
        PhoneSwitcher getPhoneSwitcher();
    }

    @VisibleForTesting
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public interface TelephonyManagerProxy {
        int getPhoneCount();

        int getSimState(int i);
    }

    private static boolean isVoWiFi(int i) {
        return (i & 8) > 0 || (i & NetworkStackConstants.IPV4_FLAG_MF) > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static class OnDisconnectListener extends Connection.ListenerBase {
        private final CompletableFuture<Boolean> mFuture;

        OnDisconnectListener(CompletableFuture<Boolean> completableFuture) {
            this.mFuture = completableFuture;
        }

        @Override // com.android.internal.telephony.Connection.ListenerBase, com.android.internal.telephony.Connection.Listener
        public void onDisconnect(int i) {
            this.mFuture.complete(Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(int i, int i2, int i3, int i4) {
        onCarrierConfigurationChanged(i, i2);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    private static class TelephonyManagerProxyImpl implements TelephonyManagerProxy {
        private final TelephonyManager mTelephonyManager;

        TelephonyManagerProxyImpl(Context context) {
            this.mTelephonyManager = new TelephonyManager(context);
        }

        @Override // com.android.internal.telephony.emergency.EmergencyStateTracker.TelephonyManagerProxy
        public int getPhoneCount() {
            return this.mTelephonyManager.getActiveModemCount();
        }

        @Override // com.android.internal.telephony.emergency.EmergencyStateTracker.TelephonyManagerProxy
        public int getSimState(int i) {
            return this.mTelephonyManager.getSimState(i);
        }
    }

    @VisibleForTesting
    public Handler getHandler() {
        return this.mHandler;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    private class MyHandler extends Handler {
        MyHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    AsyncResult asyncResult = (AsyncResult) message.obj;
                    Integer num = (Integer) asyncResult.userObj;
                    Rlog.v("EmergencyStateTracker", "MSG_SET_EMERGENCY_MODE_DONE for " + EmergencyStateTracker.emergencyTypeToString(num.intValue()));
                    if (asyncResult.exception == null) {
                        EmergencyStateTracker.this.mLastEmergencyRegistrationResult = (EmergencyRegistrationResult) asyncResult.result;
                    } else {
                        EmergencyStateTracker.this.mLastEmergencyRegistrationResult = null;
                        Rlog.w("EmergencyStateTracker", "LastEmergencyRegistrationResult not set. AsyncResult.exception: " + asyncResult.exception);
                    }
                    EmergencyStateTracker.this.setEmergencyModeInProgress(false);
                    EmergencyStateTracker.this.maybeNotifyTransportChangeCompleted(num.intValue(), false);
                    if (num.intValue() == 1) {
                        EmergencyStateTracker.this.setIsInEmergencyCall(true);
                        EmergencyStateTracker.this.completeEmergencyMode(num.intValue());
                        if (EmergencyStateTracker.this.mSmsPhone != null) {
                            EmergencyStateTracker.this.completeEmergencyMode(2);
                            return;
                        }
                        return;
                    }
                    if (num.intValue() == 2) {
                        if (EmergencyStateTracker.this.mPhone != null && EmergencyStateTracker.this.mSmsPhone != null) {
                            if (EmergencyStateTracker.this.mIsEmergencyCallStartedDuringEmergencySms) {
                                if (!EmergencyStateTracker.isSamePhone(EmergencyStateTracker.this.mPhone, EmergencyStateTracker.this.mSmsPhone) || !EmergencyStateTracker.this.isInScbm()) {
                                    Phone phone = EmergencyStateTracker.this.mPhone;
                                    EmergencyStateTracker.this.mPhone = null;
                                    EmergencyStateTracker emergencyStateTracker = EmergencyStateTracker.this;
                                    emergencyStateTracker.exitEmergencyMode(emergencyStateTracker.mSmsPhone, num.intValue());
                                    EmergencyStateTracker.this.mPhone = phone;
                                    if (EmergencyStateTracker.isSamePhone(EmergencyStateTracker.this.mPhone, EmergencyStateTracker.this.mSmsPhone)) {
                                        return;
                                    }
                                    EmergencyStateTracker.this.completeEmergencyMode(num.intValue(), 80);
                                    EmergencyStateTracker.this.exitEmergencySmsCallbackMode();
                                    return;
                                }
                                EmergencyStateTracker.this.completeEmergencyMode(num.intValue());
                                EmergencyStateTracker.this.mIsEmergencyCallStartedDuringEmergencySms = false;
                                EmergencyStateTracker.this.exitEmergencySmsCallbackMode();
                                EmergencyStateTracker emergencyStateTracker2 = EmergencyStateTracker.this;
                                emergencyStateTracker2.turnOnRadioAndSwitchDds(emergencyStateTracker2.mPhone, 1, EmergencyStateTracker.this.mIsTestEmergencyNumber);
                                return;
                            }
                            EmergencyStateTracker.this.completeEmergencyMode(num.intValue());
                            return;
                        }
                        EmergencyStateTracker.this.completeEmergencyMode(num.intValue());
                        if (EmergencyStateTracker.this.mIsEmergencyCallStartedDuringEmergencySms) {
                            EmergencyStateTracker.this.mIsEmergencyCallStartedDuringEmergencySms = false;
                            EmergencyStateTracker.this.exitEmergencySmsCallbackMode();
                            EmergencyStateTracker emergencyStateTracker3 = EmergencyStateTracker.this;
                            emergencyStateTracker3.turnOnRadioAndSwitchDds(emergencyStateTracker3.mPhone, 1, EmergencyStateTracker.this.mIsTestEmergencyNumber);
                            return;
                        }
                        return;
                    }
                    return;
                case 2:
                    Integer num2 = (Integer) ((AsyncResult) message.obj).userObj;
                    Rlog.v("EmergencyStateTracker", "MSG_EXIT_EMERGENCY_MODE_DONE for " + EmergencyStateTracker.emergencyTypeToString(num2.intValue()));
                    EmergencyStateTracker.this.setEmergencyModeInProgress(false);
                    if (num2.intValue() == 1) {
                        EmergencyStateTracker.this.setIsInEmergencyCall(false);
                        if (EmergencyStateTracker.this.mOnEcmExitCompleteRunnable != null) {
                            EmergencyStateTracker.this.mOnEcmExitCompleteRunnable.run();
                            EmergencyStateTracker.this.mOnEcmExitCompleteRunnable = null;
                        }
                        if (EmergencyStateTracker.this.mPhone == null || EmergencyStateTracker.this.mEmergencyMode != 1) {
                            return;
                        }
                        EmergencyStateTracker.this.setEmergencyModeInProgress(true);
                        EmergencyStateTracker.this.mWasEmergencyModeSetOnModem = true;
                        EmergencyStateTracker.this.mPhone.setEmergencyMode(1, EmergencyStateTracker.this.mHandler.obtainMessage(1, 1));
                        return;
                    }
                    if (num2.intValue() == 2) {
                        if (EmergencyStateTracker.this.mIsEmergencyCallStartedDuringEmergencySms) {
                            EmergencyStateTracker.this.mIsEmergencyCallStartedDuringEmergencySms = false;
                            EmergencyStateTracker emergencyStateTracker4 = EmergencyStateTracker.this;
                            emergencyStateTracker4.turnOnRadioAndSwitchDds(emergencyStateTracker4.mPhone, 1, EmergencyStateTracker.this.mIsTestEmergencyNumber);
                            return;
                        } else if (EmergencyStateTracker.this.mPhone != null && EmergencyStateTracker.this.mEmergencyMode == 1) {
                            EmergencyStateTracker.this.setEmergencyModeInProgress(true);
                            EmergencyStateTracker.this.mWasEmergencyModeSetOnModem = true;
                            EmergencyStateTracker.this.mPhone.setEmergencyMode(1, EmergencyStateTracker.this.mHandler.obtainMessage(1, 1));
                            return;
                        } else {
                            if (EmergencyStateTracker.this.mIsEmergencySmsStartedDuringScbm) {
                                EmergencyStateTracker.this.mIsEmergencySmsStartedDuringScbm = false;
                                EmergencyStateTracker emergencyStateTracker5 = EmergencyStateTracker.this;
                                emergencyStateTracker5.setEmergencyMode(emergencyStateTracker5.mSmsPhone, num2.intValue(), 1, 1);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                case 3:
                    Integer num3 = (Integer) ((AsyncResult) message.obj).userObj;
                    Rlog.v("EmergencyStateTracker", "MSG_SET_EMERGENCY_CALLBACK_MODE_DONE for " + EmergencyStateTracker.emergencyTypeToString(num3.intValue()));
                    EmergencyStateTracker.this.setEmergencyModeInProgress(false);
                    if (num3.intValue() == 1) {
                        if (EmergencyStateTracker.this.mSmsPhone != null) {
                            EmergencyStateTracker.this.completeEmergencyMode(2);
                            return;
                        }
                        return;
                    }
                    if (num3.intValue() == 2 && EmergencyStateTracker.this.mIsEmergencyCallStartedDuringEmergencySms) {
                        Phone phone2 = EmergencyStateTracker.this.mSmsPhone;
                        EmergencyStateTracker.this.exitEmergencySmsCallbackMode();
                        if (EmergencyStateTracker.this.mPhone != null && phone2 != null && !EmergencyStateTracker.isSamePhone(EmergencyStateTracker.this.mPhone, phone2)) {
                            Phone phone3 = EmergencyStateTracker.this.mPhone;
                            EmergencyStateTracker.this.mPhone = null;
                            EmergencyStateTracker.this.exitEmergencyMode(phone2, num3.intValue());
                            EmergencyStateTracker.this.mPhone = phone3;
                            return;
                        }
                        EmergencyStateTracker.this.mIsEmergencyCallStartedDuringEmergencySms = false;
                        EmergencyStateTracker emergencyStateTracker6 = EmergencyStateTracker.this;
                        emergencyStateTracker6.turnOnRadioAndSwitchDds(emergencyStateTracker6.mPhone, 1, EmergencyStateTracker.this.mIsTestEmergencyNumber);
                        return;
                    }
                    return;
                case 4:
                    EmergencyStateTracker.this.exitEmergencySmsCallbackModeAndEmergencyMode();
                    return;
                case 5:
                    EmergencyStateTracker.this.handleNewRingingConnection(message);
                    return;
                case 6:
                    if (EmergencyStateTracker.this.mIsWaitingForRadioOff && EmergencyStateTracker.this.isPowerOff()) {
                        EmergencyStateTracker.this.unregisterForVoiceRegStateOrRatChanged();
                        if (EmergencyStateTracker.this.mPhone != null) {
                            EmergencyStateTracker emergencyStateTracker7 = EmergencyStateTracker.this;
                            emergencyStateTracker7.turnOnRadioAndSwitchDds(emergencyStateTracker7.mPhone, 1, EmergencyStateTracker.this.mIsTestEmergencyNumber);
                            return;
                        }
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    public static void make(Context context, boolean z) {
        if (INSTANCE == null) {
            INSTANCE = new EmergencyStateTracker(context, Looper.myLooper(), z);
        }
    }

    public static EmergencyStateTracker getInstance() {
        EmergencyStateTracker emergencyStateTracker = INSTANCE;
        if (emergencyStateTracker != null) {
            return emergencyStateTracker;
        }
        throw new IllegalStateException("EmergencyStateTracker is not ready!");
    }

    private EmergencyStateTracker(Context context, Looper looper, boolean z) {
        CarrierConfigManager.CarrierConfigChangeListener carrierConfigChangeListener = new CarrierConfigManager.CarrierConfigChangeListener() { // from class: com.android.internal.telephony.emergency.EmergencyStateTracker$$ExternalSyntheticLambda5
            @Override // android.telephony.CarrierConfigManager.CarrierConfigChangeListener
            public final void onCarrierConfigChanged(int i, int i2, int i3, int i4) {
                EmergencyStateTracker.this.lambda$new$0(i, i2, i3, i4);
            }
        };
        this.mCarrierConfigChangeListener = carrierConfigChangeListener;
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.android.internal.telephony.emergency.EmergencyStateTracker.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if (intent.getAction().equals("android.intent.action.EMERGENCY_CALLBACK_MODE_CHANGED")) {
                    boolean booleanExtra = intent.getBooleanExtra("android.telephony.extra.PHONE_IN_ECM_STATE", false);
                    Rlog.d("EmergencyStateTracker", "Received ACTION_EMERGENCY_CALLBACK_MODE_CHANGED isInEcm = " + booleanExtra);
                    if (booleanExtra) {
                        return;
                    }
                    EmergencyStateTracker.this.exitEmergencyCallbackMode();
                }
            }
        };
        this.mEcmExitReceiver = broadcastReceiver;
        this.mPhoneFactoryProxy = new PhoneFactoryProxy() { // from class: com.android.internal.telephony.emergency.EmergencyStateTracker$$ExternalSyntheticLambda6
            @Override // com.android.internal.telephony.emergency.EmergencyStateTracker.PhoneFactoryProxy
            public final Phone[] getPhones() {
                return PhoneFactory.getPhones();
            }
        };
        this.mPhoneSwitcherProxy = new PhoneSwitcherProxy() { // from class: com.android.internal.telephony.emergency.EmergencyStateTracker$$ExternalSyntheticLambda7
            @Override // com.android.internal.telephony.emergency.EmergencyStateTracker.PhoneSwitcherProxy
            public final PhoneSwitcher getPhoneSwitcher() {
                return PhoneSwitcher.getInstance();
            }
        };
        this.mEcmExitTimeoutMs = 300000L;
        this.mContext = context;
        MyHandler myHandler = new MyHandler(looper);
        this.mHandler = myHandler;
        this.mIsSuplDdsSwitchRequiredForEmergencyCall = z;
        PowerManager powerManager = (PowerManager) context.getSystemService(PowerManager.class);
        this.mWakeLock = powerManager != null ? powerManager.newWakeLock(1, "telephony:EmergencyStateTracker") : null;
        CarrierConfigManager carrierConfigManager = (CarrierConfigManager) context.getSystemService(CarrierConfigManager.class);
        this.mConfigManager = carrierConfigManager;
        if (carrierConfigManager != null) {
            Objects.requireNonNull(myHandler);
            carrierConfigManager.registerCarrierConfigChangeListener(new NetworkTypeController$$ExternalSyntheticLambda0(myHandler), carrierConfigChangeListener);
        } else {
            Rlog.e("EmergencyStateTracker", "CarrierConfigLoader is not available.");
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.EMERGENCY_CALLBACK_MODE_CHANGED");
        context.registerReceiver(broadcastReceiver, intentFilter, null, myHandler);
        this.mTelephonyManagerProxy = new TelephonyManagerProxyImpl(context);
        registerForNewRingingConnection();
        maybeResetEmergencyCallStateChangedIntent();
    }

    @VisibleForTesting
    public EmergencyStateTracker(Context context, Looper looper, boolean z, PhoneFactoryProxy phoneFactoryProxy, PhoneSwitcherProxy phoneSwitcherProxy, TelephonyManagerProxy telephonyManagerProxy, RadioOnHelper radioOnHelper, long j) {
        CarrierConfigManager.CarrierConfigChangeListener carrierConfigChangeListener = new CarrierConfigManager.CarrierConfigChangeListener() { // from class: com.android.internal.telephony.emergency.EmergencyStateTracker$$ExternalSyntheticLambda5
            @Override // android.telephony.CarrierConfigManager.CarrierConfigChangeListener
            public final void onCarrierConfigChanged(int i, int i2, int i3, int i4) {
                EmergencyStateTracker.this.lambda$new$0(i, i2, i3, i4);
            }
        };
        this.mCarrierConfigChangeListener = carrierConfigChangeListener;
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.android.internal.telephony.emergency.EmergencyStateTracker.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if (intent.getAction().equals("android.intent.action.EMERGENCY_CALLBACK_MODE_CHANGED")) {
                    boolean booleanExtra = intent.getBooleanExtra("android.telephony.extra.PHONE_IN_ECM_STATE", false);
                    Rlog.d("EmergencyStateTracker", "Received ACTION_EMERGENCY_CALLBACK_MODE_CHANGED isInEcm = " + booleanExtra);
                    if (booleanExtra) {
                        return;
                    }
                    EmergencyStateTracker.this.exitEmergencyCallbackMode();
                }
            }
        };
        this.mEcmExitReceiver = broadcastReceiver;
        this.mPhoneFactoryProxy = new PhoneFactoryProxy() { // from class: com.android.internal.telephony.emergency.EmergencyStateTracker$$ExternalSyntheticLambda6
            @Override // com.android.internal.telephony.emergency.EmergencyStateTracker.PhoneFactoryProxy
            public final Phone[] getPhones() {
                return PhoneFactory.getPhones();
            }
        };
        this.mPhoneSwitcherProxy = new PhoneSwitcherProxy() { // from class: com.android.internal.telephony.emergency.EmergencyStateTracker$$ExternalSyntheticLambda7
            @Override // com.android.internal.telephony.emergency.EmergencyStateTracker.PhoneSwitcherProxy
            public final PhoneSwitcher getPhoneSwitcher() {
                return PhoneSwitcher.getInstance();
            }
        };
        this.mContext = context;
        MyHandler myHandler = new MyHandler(looper);
        this.mHandler = myHandler;
        this.mIsSuplDdsSwitchRequiredForEmergencyCall = z;
        this.mPhoneFactoryProxy = phoneFactoryProxy;
        this.mPhoneSwitcherProxy = phoneSwitcherProxy;
        this.mTelephonyManagerProxy = telephonyManagerProxy;
        this.mRadioOnHelper = radioOnHelper;
        this.mEcmExitTimeoutMs = j;
        this.mWakeLock = null;
        CarrierConfigManager carrierConfigManager = (CarrierConfigManager) context.getSystemService(CarrierConfigManager.class);
        this.mConfigManager = carrierConfigManager;
        Objects.requireNonNull(myHandler);
        carrierConfigManager.registerCarrierConfigChangeListener(new NetworkTypeController$$ExternalSyntheticLambda0(myHandler), carrierConfigChangeListener);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.EMERGENCY_CALLBACK_MODE_CHANGED");
        context.registerReceiver(broadcastReceiver, intentFilter, null, myHandler);
        registerForNewRingingConnection();
    }

    public CompletableFuture<Integer> startEmergencyCall(@NonNull Phone phone, @NonNull android.telecom.Connection connection, boolean z) {
        Rlog.i("EmergencyStateTracker", "startEmergencyCall: phoneId=" + phone.getPhoneId() + ", callId=" + connection.getTelecomCallId());
        if (needToSwitchPhone(phone)) {
            Rlog.e("EmergencyStateTracker", "startEmergencyCall failed. need to switch stacks.");
            return CompletableFuture.completedFuture(64);
        }
        Phone phone2 = this.mPhone;
        if (phone2 != null) {
            if (!isSamePhone(phone2, phone) || (this.mActiveEmergencyCalls.isEmpty() && !isInEcm())) {
                Rlog.e("EmergencyStateTracker", "startEmergencyCall failed. Existing emergency call in progress.");
                return CompletableFuture.completedFuture(36);
            }
            exitEmergencySmsCallbackMode();
            this.mOngoingConnection = connection;
            this.mIsTestEmergencyNumber = z;
            if (isInEcm()) {
                this.mHandler.removeCallbacks(this.mExitEcmRunnable);
                releaseWakeLock();
                ((GsmCdmaPhone) this.mPhone).notifyEcbmTimerReset(Boolean.TRUE);
                this.mOngoingCallProperties = 0;
                this.mCallEmergencyModeFuture = new CompletableFuture<>();
                setEmergencyMode(this.mPhone, 1, 1, 1);
                return this.mCallEmergencyModeFuture;
            }
            this.mLastEmergencyRegistrationResult = new EmergencyRegistrationResult(0, 4, 0, false, false, 0, 0, PhoneConfigurationManager.SSSS, PhoneConfigurationManager.SSSS, PhoneConfigurationManager.SSSS);
            return CompletableFuture.completedFuture(0);
        }
        this.mOngoingCallProperties = 0;
        this.mCallEmergencyModeFuture = new CompletableFuture<>();
        if (this.mSmsPhone != null) {
            this.mIsEmergencyCallStartedDuringEmergencySms = true;
            if (isInEmergencyMode() && !isEmergencyModeInProgress()) {
                if (!isSamePhone(this.mSmsPhone, phone)) {
                    exitEmergencyMode(this.mSmsPhone, 2);
                } else {
                    this.mIsEmergencyCallStartedDuringEmergencySms = false;
                }
                exitEmergencySmsCallbackMode();
            }
            if (this.mIsEmergencyCallStartedDuringEmergencySms) {
                this.mPhone = phone;
                this.mOngoingConnection = connection;
                this.mIsTestEmergencyNumber = z;
                sendEmergencyCallStateChange(phone, true);
                maybeRejectIncomingCall(null);
                return this.mCallEmergencyModeFuture;
            }
        }
        this.mPhone = phone;
        this.mOngoingConnection = connection;
        this.mIsTestEmergencyNumber = z;
        sendEmergencyCallStateChange(phone, true);
        final android.telecom.Connection connection2 = this.mOngoingConnection;
        maybeRejectIncomingCall(new Consumer() { // from class: com.android.internal.telephony.emergency.EmergencyStateTracker$$ExternalSyntheticLambda1
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                EmergencyStateTracker.this.lambda$startEmergencyCall$1(connection2, (Boolean) obj);
            }
        });
        return this.mCallEmergencyModeFuture;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startEmergencyCall$1(android.telecom.Connection connection, Boolean bool) {
        Rlog.i("EmergencyStateTracker", "maybeRejectIncomingCall : result = " + bool);
        if (!Objects.equals(this.mOngoingConnection, connection)) {
            Rlog.i("EmergencyStateTracker", "maybeRejectIncomingCall " + connection.getTelecomCallId() + " canceled.");
            return;
        }
        turnOnRadioAndSwitchDds(this.mPhone, 1, this.mIsTestEmergencyNumber);
    }

    public void endCall(@NonNull android.telecom.Connection connection) {
        boolean remove = this.mActiveEmergencyCalls.remove(connection);
        if (Objects.equals(this.mOngoingConnection, connection)) {
            this.mOngoingConnection = null;
            this.mOngoingCallProperties = 0;
            sendEmergencyCallStateChange(this.mPhone, false);
            unregisterForVoiceRegStateOrRatChanged();
        }
        if (remove && this.mActiveEmergencyCalls.isEmpty() && isEmergencyCallbackModeSupported(this.mPhone)) {
            enterEmergencyCallbackMode();
            if (this.mOngoingConnection == null) {
                this.mIsEmergencyCallStartedDuringEmergencySms = false;
                this.mCallEmergencyModeFuture = null;
            }
        } else if (this.mOngoingConnection == null) {
            if (isInEcm()) {
                this.mIsEmergencyCallStartedDuringEmergencySms = false;
                this.mCallEmergencyModeFuture = null;
                if (this.mActiveEmergencyCalls.isEmpty()) {
                    enterEmergencyCallbackMode();
                }
            } else {
                if (isInScbm()) {
                    setIsInEmergencyCall(false);
                    setEmergencyCallbackMode(this.mSmsPhone, 2);
                } else {
                    exitEmergencyMode(this.mPhone, 1);
                }
                clearEmergencyCallInfo();
            }
        }
        maybeNotifyTransportChangeCompleted(1, true);
    }

    private void clearEmergencyCallInfo() {
        this.mEmergencyCallDomain = 0;
        this.mIsTestEmergencyNumber = false;
        this.mIsEmergencyCallStartedDuringEmergencySms = false;
        this.mCallEmergencyModeFuture = null;
        this.mOngoingConnection = null;
        this.mOngoingCallProperties = 0;
        this.mPhone = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void switchDdsAndSetEmergencyMode(final Phone phone, final int i) {
        switchDdsDelayed(phone, new Consumer() { // from class: com.android.internal.telephony.emergency.EmergencyStateTracker$$ExternalSyntheticLambda9
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                EmergencyStateTracker.this.lambda$switchDdsAndSetEmergencyMode$2(phone, i, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$switchDdsAndSetEmergencyMode$2(Phone phone, int i, Boolean bool) {
        Rlog.i("EmergencyStateTracker", "switchDdsDelayed: result = " + bool);
        if (!bool.booleanValue()) {
            Rlog.e("EmergencyStateTracker", "DDS Switch failed.");
        }
        if (this.mEmergencyMode != 1) {
            setEmergencyMode(phone, i, 1, 1);
            return;
        }
        this.mLastEmergencyRegistrationResult = new EmergencyRegistrationResult(0, 4, 0, false, false, 0, 0, PhoneConfigurationManager.SSSS, PhoneConfigurationManager.SSSS, PhoneConfigurationManager.SSSS);
        if (i == 1) {
            setIsInEmergencyCall(true);
        }
        completeEmergencyMode(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEmergencyMode(Phone phone, int i, int i2, int i3) {
        Rlog.i("EmergencyStateTracker", "setEmergencyMode from " + this.mEmergencyMode + " to " + i2 + " for " + emergencyTypeToString(i));
        if (this.mEmergencyMode == i2) {
            maybeNotifyTransportChangeCompleted(i, false);
            return;
        }
        if (i == 1 && i2 == 1 && isEmergencyModeInProgress() && !isInEmergencyMode()) {
            this.mEmergencyMode = i2;
            Rlog.i("EmergencyStateTracker", "setEmergencyMode wait for the completion of exitEmergencyMode");
            return;
        }
        this.mEmergencyMode = i2;
        setEmergencyModeInProgress(true);
        Message obtainMessage = this.mHandler.obtainMessage(i3, Integer.valueOf(i));
        if (this.mIsTestEmergencyNumberForSms && i == 2) {
            Rlog.d("EmergencyStateTracker", "TestEmergencyNumber for " + emergencyTypeToString(i) + ": Skipping setting emergency mode on modem.");
            AsyncResult.forMessage(obtainMessage, (Object) null, (Throwable) null);
            obtainMessage.sendToTarget();
            return;
        }
        this.mWasEmergencyModeSetOnModem = true;
        phone.setEmergencyMode(i2, obtainMessage);
    }

    private void setEmergencyCallbackMode(Phone phone, int i) {
        if (i == 1 || (i == 2 && this.mActiveEmergencyCalls.isEmpty() && this.mOngoingConnection == null && this.mOngoingEmergencySmsIds.isEmpty())) {
            setEmergencyMode(phone, i, 3, 3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void completeEmergencyMode(int i) {
        completeEmergencyMode(i, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void completeEmergencyMode(int i, int i2) {
        if (i == 1) {
            CompletableFuture<Integer> completableFuture = this.mCallEmergencyModeFuture;
            if (completableFuture != null && !completableFuture.isDone()) {
                this.mCallEmergencyModeFuture.complete(Integer.valueOf(i2));
            }
            if (i2 != 0) {
                clearEmergencyCallInfo();
                return;
            }
            return;
        }
        if (i == 2) {
            CompletableFuture<Integer> completableFuture2 = this.mSmsEmergencyModeFuture;
            if (completableFuture2 != null && !completableFuture2.isDone()) {
                this.mSmsEmergencyModeFuture.complete(Integer.valueOf(i2));
            }
            if (i2 != 0) {
                clearEmergencySmsInfo();
            }
        }
    }

    @VisibleForTesting
    public boolean isInEmergencyMode() {
        return this.mEmergencyMode != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEmergencyModeInProgress(boolean z) {
        this.mIsEmergencyModeInProgress = z;
    }

    private boolean isEmergencyModeInProgress() {
        return this.mIsEmergencyModeInProgress;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIsInEmergencyCall(boolean z) {
        this.mIsInEmergencyCall = z;
    }

    public boolean isInEmergencyCall() {
        return this.mIsInEmergencyCall;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void exitEmergencyMode(Phone phone, int i) {
        Phone phone2;
        Rlog.i("EmergencyStateTracker", "exitEmergencyMode for " + emergencyTypeToString(i));
        if (i == 1) {
            Phone phone3 = this.mSmsPhone;
            if (phone3 != null && isSamePhone(phone, phone3)) {
                Rlog.i("EmergencyStateTracker", "exitEmergencyMode: waits for emergency SMS end.");
                setIsInEmergencyCall(false);
                return;
            }
        } else if (i == 2 && (phone2 = this.mPhone) != null && isSamePhone(phone, phone2)) {
            Rlog.i("EmergencyStateTracker", "exitEmergencyMode: waits for emergency call end.");
            return;
        }
        if (this.mEmergencyMode == 0) {
            return;
        }
        this.mEmergencyMode = 0;
        setEmergencyModeInProgress(true);
        Message obtainMessage = this.mHandler.obtainMessage(2, Integer.valueOf(i));
        if (!this.mWasEmergencyModeSetOnModem) {
            Rlog.d("EmergencyStateTracker", "Emergency mode was not set on modem: Skipping exiting emergency mode.");
            AsyncResult.forMessage(obtainMessage, (Object) null, (Throwable) null);
            obtainMessage.sendToTarget();
        } else {
            this.mWasEmergencyModeSetOnModem = false;
            phone.exitEmergencyMode(obtainMessage);
        }
    }

    public EmergencyRegistrationResult getEmergencyRegistrationResult() {
        return this.mLastEmergencyRegistrationResult;
    }

    private void waitForTransportChangeCompleted(CompletableFuture<Boolean> completableFuture) {
        if (completableFuture != null) {
            synchronized (completableFuture) {
                if (this.mEmergencyMode != 0 && !this.mHandler.getLooper().isCurrentThread()) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    long j = 1000 + elapsedRealtime;
                    while (!completableFuture.isDone() && elapsedRealtime < j) {
                        try {
                            completableFuture.wait(j - elapsedRealtime);
                        } catch (Exception e) {
                            Rlog.e("EmergencyStateTracker", "waitForTransportChangeCompleted wait e=" + e);
                        }
                        elapsedRealtime = SystemClock.elapsedRealtime();
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x001c, code lost:
    
        if (r4 != false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void maybeNotifyTransportChangeCompleted(int r3, boolean r4) {
        /*
            r2 = this;
            r0 = 1
            if (r3 == r0) goto L4
            return
        L4:
            java.util.concurrent.CompletableFuture<java.lang.Boolean> r3 = r2.mEmergencyTransportChangedFuture
            if (r3 == 0) goto L2a
            monitor-enter(r3)
            boolean r1 = r3.isDone()     // Catch: java.lang.Throwable -> L1a
            if (r1 != 0) goto L26
            boolean r1 = r2.isEmergencyModeInProgress()     // Catch: java.lang.Throwable -> L1a
            if (r1 != 0) goto L1c
            int r2 = r2.mEmergencyMode     // Catch: java.lang.Throwable -> L1a
            if (r2 == r0) goto L1e
            goto L1c
        L1a:
            r2 = move-exception
            goto L28
        L1c:
            if (r4 == 0) goto L26
        L1e:
            java.lang.Boolean r2 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L1a
            r3.complete(r2)     // Catch: java.lang.Throwable -> L1a
            r3.notifyAll()     // Catch: java.lang.Throwable -> L1a
        L26:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1a
            goto L2a
        L28:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1a
            throw r2
        L2a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.emergency.EmergencyStateTracker.maybeNotifyTransportChangeCompleted(int, boolean):void");
    }

    public void onEmergencyTransportChangedAndWait(int i, int i2) {
        if (i == 1 && i2 == 1) {
            CompletableFuture<Boolean> completableFuture = new CompletableFuture<>();
            synchronized (completableFuture) {
                this.mEmergencyTransportChangedFuture = completableFuture;
                lambda$onEmergencyTransportChanged$3(i, i2);
                waitForTransportChangeCompleted(completableFuture);
            }
            return;
        }
        lambda$onEmergencyTransportChanged$3(i, i2);
    }

    /* renamed from: onEmergencyTransportChanged, reason: merged with bridge method [inline-methods] */
    public void lambda$onEmergencyTransportChanged$3(final int i, final int i2) {
        Phone phone;
        if (!this.mHandler.getLooper().isCurrentThread()) {
            this.mHandler.post(new Runnable() { // from class: com.android.internal.telephony.emergency.EmergencyStateTracker$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    EmergencyStateTracker.this.lambda$onEmergencyTransportChanged$3(i, i2);
                }
            });
            return;
        }
        if (i == 1) {
            phone = this.mPhone;
        } else {
            phone = i == 2 ? this.mSmsPhone : null;
        }
        if (phone != null) {
            setEmergencyMode(phone, i, i2, 1);
        }
    }

    public void onEmergencyCallDomainUpdated(int i, android.telecom.Connection connection) {
        Rlog.d("EmergencyStateTracker", "domain update for callId: " + connection.getTelecomCallId());
        int i2 = 1;
        if (i != 1 && i != 2) {
            if (i == 5) {
                i2 = 2;
            } else if (i != 6) {
                Rlog.w("EmergencyStateTracker", "domain updated: Unexpected phoneType:" + i);
                i2 = -1;
            }
        }
        if (this.mEmergencyCallDomain == i2) {
            return;
        }
        Rlog.i("EmergencyStateTracker", "domain updated: from " + this.mEmergencyCallDomain + " to " + i2);
        this.mEmergencyCallDomain = i2;
    }

    public void onEmergencyCallStateChanged(Call.State state, android.telecom.Connection connection) {
        if (state == Call.State.ACTIVE) {
            this.mActiveEmergencyCalls.add(connection);
            if (Objects.equals(this.mOngoingConnection, connection)) {
                Rlog.i("EmergencyStateTracker", "call connected " + connection.getTelecomCallId());
                if (this.mPhone != null && isVoWiFi(this.mOngoingCallProperties) && this.mEmergencyMode == 2) {
                    this.mPhone.cancelEmergencyNetworkScan(true, null);
                }
            }
        }
    }

    public void onEmergencyCallPropertiesChanged(int i, android.telecom.Connection connection) {
        if (Objects.equals(this.mOngoingConnection, connection)) {
            this.mOngoingCallProperties = i;
        }
    }

    public void onCellularRadioPowerOffRequested() {
        exitEmergencySmsCallbackModeAndEmergencyMode();
        exitEmergencyCallbackMode();
    }

    @VisibleForTesting
    public boolean isEmergencyCallbackModeSupported(Phone phone) {
        if (phone == null) {
            return false;
        }
        int subId = phone.getSubId();
        int phoneId = phone.getPhoneId();
        if (!isSimReady(phoneId, subId)) {
            Boolean bool = this.mNoSimEcbmSupported.get(Integer.valueOf(phoneId));
            if (bool == null) {
                bool = Boolean.valueOf(PreferenceManager.getDefaultSharedPreferences(this.mContext).getBoolean("no_sim_ecbm_support" + phoneId, false));
                Rlog.i("EmergencyStateTracker", "ECBM value not cached, load from preference");
                this.mNoSimEcbmSupported.put(Integer.valueOf(phoneId), bool);
            }
            Rlog.i("EmergencyStateTracker", "isEmergencyCallbackModeSupported savedConfig=" + bool);
            return bool.booleanValue();
        }
        return getConfig(subId, "imsemergency.emergency_callback_mode_supported_bool", true);
    }

    private void enterEmergencyCallbackMode() {
        Rlog.d("EmergencyStateTracker", "enter ECBM");
        setIsInEmergencyCall(false);
        if (!isInEcm()) {
            setIsInEcm(true);
            if (!this.mPhone.getUnitTestMode()) {
                TelephonyProperties.in_ecm_mode(Boolean.TRUE);
            }
            sendEmergencyCallbackModeChange();
            if (isInImsEcm()) {
                ((GsmCdmaPhone) this.mPhone).notifyEmergencyCallRegistrants(true);
            }
        } else {
            ((GsmCdmaPhone) this.mPhone).notifyEcbmTimerReset(Boolean.FALSE);
        }
        setEmergencyCallbackMode(this.mPhone, 1);
        long longValue = TelephonyProperties.ecm_exit_timer().orElse(Long.valueOf(this.mEcmExitTimeoutMs)).longValue();
        this.mHandler.postDelayed(this.mExitEcmRunnable, longValue);
        PowerManager.WakeLock wakeLock = this.mWakeLock;
        if (wakeLock != null) {
            wakeLock.acquire(longValue);
        }
    }

    public void exitEmergencyCallbackMode() {
        Rlog.d("EmergencyStateTracker", "exit ECBM");
        this.mHandler.removeCallbacks(this.mExitEcmRunnable);
        if (isInEcm()) {
            setIsInEcm(false);
            if (!this.mPhone.getUnitTestMode()) {
                TelephonyProperties.in_ecm_mode(Boolean.FALSE);
            }
            releaseWakeLock();
            GsmCdmaPhone gsmCdmaPhone = (GsmCdmaPhone) this.mPhone;
            sendEmergencyCallbackModeChange();
            gsmCdmaPhone.notifyEmergencyCallRegistrants(false);
            exitEmergencyMode(gsmCdmaPhone, 1);
        }
        this.mEmergencyCallDomain = 0;
        this.mIsTestEmergencyNumber = false;
        this.mPhone = null;
    }

    private void releaseWakeLock() {
        PowerManager.WakeLock wakeLock = this.mWakeLock;
        if (wakeLock == null || !wakeLock.isHeld()) {
            return;
        }
        try {
            this.mWakeLock.release();
        } catch (Exception e) {
            Rlog.d("EmergencyStateTracker", "WakeLock already released: " + e.toString());
        }
    }

    public void exitEmergencyCallbackMode(Runnable runnable) {
        this.mOnEcmExitCompleteRunnable = runnable;
        exitEmergencyCallbackMode();
    }

    private void sendEmergencyCallbackModeChange() {
        Rlog.d("EmergencyStateTracker", "sendEmergencyCallbackModeChange: isInEcm=" + isInEcm());
        Intent intent = new Intent("android.intent.action.EMERGENCY_CALLBACK_MODE_CHANGED");
        intent.putExtra("android.telephony.extra.PHONE_IN_ECM_STATE", isInEcm());
        SubscriptionManager.putPhoneIdAndSubIdExtra(intent, this.mPhone.getPhoneId());
        this.mContext.sendStickyBroadcastAsUser(intent, UserHandle.ALL);
    }

    public boolean isInEcm() {
        return this.mIsInEcm;
    }

    private void setIsInEcm(boolean z) {
        this.mIsInEcm = z;
    }

    public boolean isInImsEcm() {
        return this.mEmergencyCallDomain == 2 && isInEcm();
    }

    public boolean isInCdmaEcm() {
        Phone phone = this.mPhone;
        return phone != null && phone.getPhoneType() == 2 && this.mEmergencyCallDomain == 1 && isInEcm();
    }

    public boolean isInEcm(Phone phone) {
        return isInEcm() && isSamePhone(this.mPhone, phone);
    }

    private void sendEmergencyCallStateChange(Phone phone, boolean z) {
        if (!(z && !this.mSentEmergencyCallState && getBroadcastEmergencyCallStateChanges(phone)) && (z || !this.mSentEmergencyCallState)) {
            return;
        }
        this.mSentEmergencyCallState = z;
        Rlog.i("EmergencyStateTracker", "sendEmergencyCallStateChange: " + z);
        Intent intent = new Intent("android.intent.action.EMERGENCY_CALL_STATE_CHANGED");
        intent.putExtra("android.telephony.extra.PHONE_IN_EMERGENCY_CALL", z);
        SubscriptionManager.putPhoneIdAndSubIdExtra(intent, phone.getPhoneId());
        this.mContext.sendStickyBroadcastAsUser(intent, UserHandle.ALL);
    }

    public CompletableFuture<Integer> startEmergencySms(@NonNull Phone phone, @NonNull String str, boolean z) {
        boolean z2;
        Rlog.i("EmergencyStateTracker", "startEmergencySms: phoneId=" + phone.getPhoneId() + ", smsId=" + str + ", scbm=" + isInScbm());
        Phone phone2 = this.mPhone;
        if (phone2 != null && !isSamePhone(phone2, phone)) {
            Rlog.e("EmergencyStateTracker", "Emergency call is in progress on the other slot.");
            return CompletableFuture.completedFuture(36);
        }
        boolean isInScbm = isInScbm();
        Phone phone3 = this.mSmsPhone;
        if (phone3 == null || isSamePhone(phone3, phone)) {
            z2 = false;
        } else {
            if (!isInScbm) {
                Rlog.e("EmergencyStateTracker", "Emergency SMS is in progress on the other slot.");
                return CompletableFuture.completedFuture(36);
            }
            this.mIsEmergencySmsStartedDuringScbm = true;
            exitEmergencySmsCallbackModeAndEmergencyMode();
            z2 = true;
        }
        if (this.mSmsPhone != null && isInEmergencyMode() && isEmergencyModeInProgress() && !isInScbm) {
            Rlog.e("EmergencyStateTracker", "Existing emergency SMS is in progress and not in SCBM.");
            return CompletableFuture.completedFuture(36);
        }
        this.mSmsPhone = phone;
        this.mIsTestEmergencyNumberForSms = z;
        this.mOngoingEmergencySmsIds.add(str);
        if (isInScbm) {
            if (!z2) {
                return CompletableFuture.completedFuture(0);
            }
            this.mSmsEmergencyModeFuture = new CompletableFuture<>();
        } else {
            if (isInEmergencyMode() && !isEmergencyModeInProgress()) {
                return CompletableFuture.completedFuture(0);
            }
            this.mSmsEmergencyModeFuture = new CompletableFuture<>();
            if (!isInEmergencyMode()) {
                setEmergencyMode(this.mSmsPhone, 2, 1, 1);
            }
        }
        return this.mSmsEmergencyModeFuture;
    }

    public void endSms(@NonNull String str, boolean z, int i, boolean z2) {
        if (z && !z2) {
            Rlog.i("EmergencyStateTracker", "endSms: wait for additional SMS parts to be sent.");
        } else {
            this.mOngoingEmergencySmsIds.remove(str);
        }
        if (this.mOngoingEmergencySmsIds.isEmpty()) {
            this.mSmsEmergencyModeFuture = null;
            this.mIsEmergencySmsStartedDuringScbm = false;
            if (isInEcm() && this.mActiveEmergencyCalls.isEmpty() && this.mOngoingConnection == null) {
                setEmergencyCallbackMode(this.mPhone, 1);
            }
            if (z && i == 2 && (isInScbm() || isEmergencyCallbackModeSupported(this.mSmsPhone))) {
                enterEmergencySmsCallbackMode();
                return;
            }
            if (isInScbm()) {
                setEmergencyCallbackMode(this.mSmsPhone, 2);
                return;
            }
            Phone phone = this.mSmsPhone;
            if (phone != null) {
                exitEmergencyMode(phone, 2);
            }
            clearEmergencySmsInfo();
        }
    }

    public void onEmergencySmsReceived() {
        if (isInScbm()) {
            Rlog.d("EmergencyStateTracker", "Emergency SMS received, re-initiate SCBM timer");
            enterEmergencySmsCallbackMode();
        }
    }

    private void clearEmergencySmsInfo() {
        this.mOngoingEmergencySmsIds.clear();
        this.mIsEmergencySmsStartedDuringScbm = false;
        this.mIsTestEmergencyNumberForSms = false;
        this.mSmsEmergencyModeFuture = null;
        this.mSmsPhone = null;
    }

    public boolean isInScbm() {
        return this.mIsInScbm;
    }

    private void setIsInScbm(boolean z) {
        this.mIsInScbm = z;
    }

    private void enterEmergencySmsCallbackMode() {
        StringBuilder sb = new StringBuilder();
        sb.append("enter SCBM while ");
        sb.append(isInScbm() ? "in" : "not in");
        sb.append(" SCBM");
        Rlog.d("EmergencyStateTracker", sb.toString());
        this.mHandler.removeMessages(4);
        if (!isInScbm()) {
            setIsInScbm(true);
        }
        setEmergencyCallbackMode(this.mSmsPhone, 2);
        int intValue = Long.valueOf(this.mEcmExitTimeoutMs).intValue();
        int subId = this.mSmsPhone.getSubId();
        if (SubscriptionManager.isValidSubscriptionId(subId) && (intValue = getConfig(subId, "emergency_sms_mode_timer_ms_int", intValue)) == 0) {
            intValue = Long.valueOf(this.mEcmExitTimeoutMs).intValue();
        }
        this.mHandler.sendEmptyMessageDelayed(4, intValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void exitEmergencySmsCallbackModeAndEmergencyMode() {
        Rlog.d("EmergencyStateTracker", "exit SCBM and emergency mode");
        Phone phone = this.mSmsPhone;
        boolean isInScbm = isInScbm();
        exitEmergencySmsCallbackMode();
        if (isInScbm && this.mOngoingEmergencySmsIds.isEmpty()) {
            exitEmergencyMode(phone, 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void exitEmergencySmsCallbackMode() {
        this.mHandler.removeMessages(4);
        if (isInScbm()) {
            Rlog.i("EmergencyStateTracker", "exit SCBM");
            setIsInScbm(false);
        }
        if (this.mOngoingEmergencySmsIds.isEmpty()) {
            this.mIsTestEmergencyNumberForSms = false;
            this.mSmsPhone = null;
        }
    }

    private boolean isRadioOn() {
        boolean z = false;
        for (Phone phone : this.mPhoneFactoryProxy.getPhones()) {
            z |= phone.isRadioOn();
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isPowerOff() {
        for (Phone phone : this.mPhoneFactoryProxy.getPhones()) {
            if (phone.getServiceStateTracker().getServiceState().getState() != 3) {
                return false;
            }
        }
        return true;
    }

    private void registerForVoiceRegStateOrRatChanged() {
        if (this.mIsWaitingForRadioOff) {
            return;
        }
        for (Phone phone : this.mPhoneFactoryProxy.getPhones()) {
            phone.getServiceStateTracker().registerForVoiceRegStateOrRatChanged(this.mHandler, 6, null);
        }
        this.mIsWaitingForRadioOff = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unregisterForVoiceRegStateOrRatChanged() {
        if (this.mIsWaitingForRadioOff) {
            for (Phone phone : this.mPhoneFactoryProxy.getPhones()) {
                phone.getServiceStateTracker().unregisterForVoiceRegStateOrRatChanged(this.mHandler);
            }
            this.mIsWaitingForRadioOff = false;
        }
    }

    private boolean isAirplaneModeOn(Context context) {
        return Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void turnOnRadioAndSwitchDds(final Phone phone, final int i, boolean z) {
        boolean isAirplaneModeOn = isAirplaneModeOn(this.mContext);
        boolean z2 = !isRadioOn() || isAirplaneModeOn;
        final SatelliteController satelliteController = SatelliteController.getInstance();
        boolean isSatelliteEnabled = satelliteController.isSatelliteEnabled();
        if (isAirplaneModeOn && !isPowerOff() && !phone.getServiceStateTracker().getDesiredPowerState()) {
            Rlog.i("EmergencyStateTracker", "turnOnRadioAndSwitchDds: wait for the delayed power off");
            registerForVoiceRegStateOrRatChanged();
            return;
        }
        if (z2 || isSatelliteEnabled) {
            Rlog.i("EmergencyStateTracker", "turnOnRadioAndSwitchDds: phoneId=" + phone.getPhoneId() + " for " + emergencyTypeToString(i));
            if (this.mRadioOnHelper == null) {
                this.mRadioOnHelper = new RadioOnHelper(this.mContext);
            }
            final android.telecom.Connection connection = this.mOngoingConnection;
            final int i2 = z2 ? 3000 : 0;
            Rlog.i("EmergencyStateTracker", "turnOnRadioAndSwitchDds: timeout=" + i2);
            this.mRadioOnHelper.triggerRadioOnAndListen(new RadioOnStateListener.Callback() { // from class: com.android.internal.telephony.emergency.EmergencyStateTracker.2
                @Override // com.android.internal.telephony.emergency.RadioOnStateListener.Callback
                public void onComplete(RadioOnStateListener radioOnStateListener, boolean z3) {
                    if (!z3) {
                        if (satelliteController.isSatelliteEnabled()) {
                            Rlog.e("EmergencyStateTracker", "Failed to turn off satellite modem.");
                            EmergencyStateTracker.this.completeEmergencyMode(i, 82);
                            return;
                        } else {
                            Rlog.e("EmergencyStateTracker", "Failed to turn on radio.");
                            EmergencyStateTracker.this.completeEmergencyMode(i, 17);
                            return;
                        }
                    }
                    if (!Objects.equals(EmergencyStateTracker.this.mOngoingConnection, connection)) {
                        Rlog.i("EmergencyStateTracker", "onComplete " + connection.getTelecomCallId() + " canceled.");
                        return;
                    }
                    EmergencyStateTracker.this.switchDdsAndSetEmergencyMode(phone, i);
                }

                @Override // com.android.internal.telephony.emergency.RadioOnStateListener.Callback
                public boolean isOkToCall(Phone phone2, int i3, boolean z3) {
                    if (!Objects.equals(EmergencyStateTracker.this.mOngoingConnection, connection)) {
                        Rlog.i("EmergencyStateTracker", "isOkToCall " + connection.getTelecomCallId() + " canceled.");
                        return true;
                    }
                    if (phone2 != phone || i2 <= 0 || EmergencyStateTracker.isNetworkRegistered(phone2)) {
                        return phone2.getServiceStateTracker().isRadioOn() && !satelliteController.isSatelliteEnabled();
                    }
                    return false;
                }

                @Override // com.android.internal.telephony.emergency.RadioOnStateListener.Callback
                public boolean onTimeout(Phone phone2, int i3, boolean z3) {
                    if (Objects.equals(EmergencyStateTracker.this.mOngoingConnection, connection)) {
                        return phone2.getServiceStateTracker().isRadioOn() && !satelliteController.isSatelliteEnabled();
                    }
                    Rlog.i("EmergencyStateTracker", "onTimeout " + connection.getTelecomCallId() + " canceled.");
                    return true;
                }
            }, z ^ true, phone, z, i2);
            return;
        }
        switchDdsAndSetEmergencyMode(phone, i);
    }

    @VisibleForTesting
    public void switchDdsDelayed(Phone phone, Consumer<Boolean> consumer) {
        if (phone == null) {
            consumer.accept(Boolean.FALSE);
        }
        try {
            CompletableFuture<Boolean> possiblyOverrideDefaultDataForEmergencyCall = possiblyOverrideDefaultDataForEmergencyCall(phone);
            final CompletableFuture completableFuture = new CompletableFuture();
            this.mHandler.postDelayed(new Runnable() { // from class: com.android.internal.telephony.emergency.EmergencyStateTracker$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    EmergencyStateTracker.lambda$switchDdsDelayed$4(completableFuture);
                }
            }, 1000L);
            Handler handler = this.mHandler;
            Objects.requireNonNull(handler);
            possiblyOverrideDefaultDataForEmergencyCall.acceptEitherAsync((CompletionStage<? extends Boolean>) completableFuture, (Consumer<? super Boolean>) consumer, (Executor) new NetworkTypeController$$ExternalSyntheticLambda0(handler));
        } catch (Exception e) {
            Rlog.w("EmergencyStateTracker", "switchDdsDelayed - exception= " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$switchDdsDelayed$4(CompletableFuture completableFuture) {
        completableFuture.complete(Boolean.FALSE);
    }

    private CompletableFuture<Boolean> possiblyOverrideDefaultDataForEmergencyCall(@NonNull Phone phone) {
        boolean z = true;
        if (this.mTelephonyManagerProxy.getPhoneCount() <= 1) {
            return CompletableFuture.completedFuture(Boolean.TRUE);
        }
        if (!this.mIsSuplDdsSwitchRequiredForEmergencyCall) {
            Rlog.d("EmergencyStateTracker", "possiblyOverrideDefaultDataForEmergencyCall: not switching DDS, does not require DDS switch.");
            return CompletableFuture.completedFuture(Boolean.TRUE);
        }
        if (!isAvailableForEmergencyCalls(phone)) {
            Rlog.d("EmergencyStateTracker", "possiblyOverrideDefaultDataForEmergencyCall: not switching DDS");
            return CompletableFuture.completedFuture(Boolean.TRUE);
        }
        boolean voiceRoaming = phone.getServiceState().getVoiceRoaming();
        String[] config = getConfig(phone.getSubId(), "gps.es_supl_data_plane_only_roaming_plmn_string_array");
        int i = 0;
        if (config != null && Arrays.asList(config).contains(phone.getServiceState().getOperatorNumeric())) {
            z = false;
        }
        if (voiceRoaming && z) {
            Rlog.d("EmergencyStateTracker", "possiblyOverrideDefaultDataForEmergencyCall: roaming network is assumed to support CP fallback, not switching DDS.");
            return CompletableFuture.completedFuture(Boolean.TRUE);
        }
        if (getConfig(phone.getSubId(), "gps.es_supl_control_plane_support_int", 0) != 2 && z) {
            Rlog.d("EmergencyStateTracker", "possiblyOverrideDefaultDataForEmergencyCall: not switching DDS, carrier supports CP fallback.");
            return CompletableFuture.completedFuture(Boolean.TRUE);
        }
        try {
            i = Integer.parseInt(getConfig(phone.getSubId(), "gps.es_extension_sec", "0"));
        } catch (NumberFormatException unused) {
        }
        CompletableFuture<Boolean> completableFuture = new CompletableFuture<>();
        try {
            Rlog.d("EmergencyStateTracker", "possiblyOverrideDefaultDataForEmergencyCall: overriding DDS for " + i + "seconds");
            this.mPhoneSwitcherProxy.getPhoneSwitcher().overrideDefaultDataForEmergency(phone.getPhoneId(), i, completableFuture);
            return completableFuture;
        } catch (Exception e) {
            Rlog.w("EmergencyStateTracker", "possiblyOverrideDefaultDataForEmergencyCall: exception = " + e.getMessage());
            return CompletableFuture.completedFuture(Boolean.FALSE);
        }
    }

    private String getConfig(int i, String str, String str2) {
        return getConfigBundle(i, str).getString(str, str2);
    }

    private int getConfig(int i, String str, int i2) {
        return getConfigBundle(i, str).getInt(str, i2);
    }

    private String[] getConfig(int i, String str) {
        return getConfigBundle(i, str).getStringArray(str);
    }

    private boolean getConfig(int i, String str, boolean z) {
        return getConfigBundle(i, str).getBoolean(str, z);
    }

    private PersistableBundle getConfigBundle(int i, String... strArr) {
        CarrierConfigManager carrierConfigManager = this.mConfigManager;
        return carrierConfigManager == null ? new PersistableBundle() : carrierConfigManager.getConfigForSubId(i, strArr);
    }

    private boolean isAvailableForEmergencyCalls(Phone phone) {
        return phone.getServiceState().getState() == 0 || phone.getServiceState().isEmergencyOnly();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isNetworkRegistered(Phone phone) {
        ServiceState serviceState = phone.getServiceStateTracker().getServiceState();
        if (serviceState == null) {
            return false;
        }
        NetworkRegistrationInfo networkRegistrationInfo = serviceState.getNetworkRegistrationInfo(2, 1);
        if (networkRegistrationInfo != null && networkRegistrationInfo.isNetworkRegistered()) {
            return true;
        }
        NetworkRegistrationInfo networkRegistrationInfo2 = serviceState.getNetworkRegistrationInfo(1, 1);
        return networkRegistrationInfo2 != null && networkRegistrationInfo2.isNetworkRegistered();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isSamePhone(Phone phone, Phone phone2) {
        return (phone == null || phone2 == null || phone.getPhoneId() != phone2.getPhoneId()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String emergencyTypeToString(int i) {
        if (i == 1) {
            return "CALL";
        }
        if (i == 2) {
            return "SMS";
        }
        return "UNKNOWN";
    }

    private void onCarrierConfigurationChanged(int i, int i2) {
        SharedPreferences sharedPreferences;
        Rlog.i("EmergencyStateTracker", "onCarrierConfigChanged slotIndex=" + i + ", subId=" + i2);
        if (i < 0) {
            return;
        }
        Boolean bool = this.mNoSimEcbmSupported.get(Integer.valueOf(i));
        if (bool == null) {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.mContext);
            Boolean valueOf = Boolean.valueOf(defaultSharedPreferences.getBoolean("no_sim_ecbm_support" + i, false));
            this.mNoSimEcbmSupported.put(Integer.valueOf(i), valueOf);
            Rlog.i("EmergencyStateTracker", "onCarrierConfigChanged load from preference slotIndex=" + i + ", ecbmSupported=" + valueOf);
            sharedPreferences = defaultSharedPreferences;
            bool = valueOf;
        } else {
            sharedPreferences = null;
        }
        if (!isSimReady(i, i2)) {
            Rlog.i("EmergencyStateTracker", "onCarrierConfigChanged SIM not ready");
            return;
        }
        PersistableBundle configBundle = getConfigBundle(i2, "imsemergency.emergency_callback_mode_supported_bool", "broadcast_emergency_call_state_changes_bool");
        if (configBundle.isEmpty()) {
            Rlog.e("EmergencyStateTracker", "onCarrierConfigChanged empty result");
            return;
        }
        if (!CarrierConfigManager.isConfigForIdentifiedCarrier(configBundle)) {
            Rlog.i("EmergencyStateTracker", "onCarrierConfigChanged not carrier specific configuration");
            return;
        }
        boolean z = configBundle.getBoolean("broadcast_emergency_call_state_changes_bool");
        this.mBroadcastEmergencyCallStateChanges.put(Integer.valueOf(i), Boolean.valueOf(z));
        Rlog.i("EmergencyStateTracker", "onCarrierConfigChanged slotIndex=" + i + ", broadcastEmergencyCallStateChanges=" + z);
        boolean z2 = configBundle.getBoolean("imsemergency.emergency_callback_mode_supported_bool");
        if (z2 == bool.booleanValue()) {
            return;
        }
        this.mNoSimEcbmSupported.put(Integer.valueOf(i), Boolean.valueOf(z2));
        if (sharedPreferences == null) {
            sharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.mContext);
        }
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("no_sim_ecbm_support" + i, z2);
        edit.apply();
        Rlog.i("EmergencyStateTracker", "onCarrierConfigChanged preference updated slotIndex=" + i + ", ecbmSupported=" + z2);
    }

    private boolean isSimReady(int i, int i2) {
        return SubscriptionManager.isValidSubscriptionId(i2) && this.mTelephonyManagerProxy.getSimState(i) == 5;
    }

    private boolean getBroadcastEmergencyCallStateChanges(Phone phone) {
        Boolean bool = this.mBroadcastEmergencyCallStateChanges.get(Integer.valueOf(phone.getPhoneId()));
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @VisibleForTesting
    public void maybeResetEmergencyCallStateChangedIntent() {
        Intent registerReceiver = this.mContext.registerReceiver(null, new IntentFilter("android.intent.action.EMERGENCY_CALL_STATE_CHANGED"), 4);
        if (registerReceiver == null || !"android.intent.action.EMERGENCY_CALL_STATE_CHANGED".equals(registerReceiver.getAction())) {
            return;
        }
        boolean booleanExtra = registerReceiver.getBooleanExtra("android.telephony.extra.PHONE_IN_EMERGENCY_CALL", false);
        Rlog.i("EmergencyStateTracker", "maybeResetEmergencyCallStateChangedIntent isAlive=" + booleanExtra);
        if (booleanExtra) {
            Intent intent = new Intent("android.intent.action.EMERGENCY_CALL_STATE_CHANGED");
            intent.putExtra("android.telephony.extra.PHONE_IN_EMERGENCY_CALL", false);
            this.mContext.sendStickyBroadcastAsUser(intent, UserHandle.ALL);
        }
    }

    private Call getRingingCall(Phone phone) {
        if (phone == null) {
            return null;
        }
        Call ringingCall = phone.getRingingCall();
        if (ringingCall != null && ringingCall.getState() != Call.State.IDLE && ringingCall.getState() != Call.State.DISCONNECTED) {
            return ringingCall;
        }
        Phone imsPhone = phone.getImsPhone();
        if (imsPhone != null) {
            ringingCall = imsPhone.getRingingCall();
        }
        if (imsPhone == null || ringingCall == null || ringingCall.getState() == Call.State.IDLE || ringingCall.getState() == Call.State.DISCONNECTED) {
            return null;
        }
        return ringingCall;
    }

    private void maybeRejectIncomingCall(Consumer<Boolean> consumer) {
        Phone[] phones = this.mPhoneFactoryProxy.getPhones();
        if (phones == null) {
            if (consumer != null) {
                consumer.accept(Boolean.TRUE);
                return;
            }
            return;
        }
        int length = phones.length;
        Call call = null;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            call = getRingingCall(phones[i]);
            if (call != null) {
                Rlog.i("EmergencyStateTracker", "maybeRejectIncomingCall found a ringing call");
                break;
            }
            i++;
        }
        if (call == null) {
            if (consumer != null) {
                consumer.accept(Boolean.TRUE);
                return;
            }
            return;
        }
        try {
            call.hangup();
            if (consumer == null) {
                return;
            }
            CompletableFuture completableFuture = new CompletableFuture();
            call.getLatestConnection().addListener(new OnDisconnectListener(completableFuture));
            final CompletableFuture completableFuture2 = new CompletableFuture();
            this.mHandler.postDelayed(new Runnable() { // from class: com.android.internal.telephony.emergency.EmergencyStateTracker$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    EmergencyStateTracker.lambda$maybeRejectIncomingCall$5(completableFuture2);
                }
            }, SatelliteSessionController.DEMO_MODE_SATELLITE_STAY_AT_LISTENING_MILLIS);
            Handler handler = this.mHandler;
            Objects.requireNonNull(handler);
            completableFuture.acceptEitherAsync((CompletionStage) completableFuture2, (Consumer) consumer, (Executor) new NetworkTypeController$$ExternalSyntheticLambda0(handler)).exceptionally(new Function() { // from class: com.android.internal.telephony.emergency.EmergencyStateTracker$$ExternalSyntheticLambda3
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    Void lambda$maybeRejectIncomingCall$6;
                    lambda$maybeRejectIncomingCall$6 = EmergencyStateTracker.lambda$maybeRejectIncomingCall$6((Throwable) obj);
                    return lambda$maybeRejectIncomingCall$6;
                }
            });
        } catch (Exception e) {
            Rlog.w("EmergencyStateTracker", "maybeRejectIncomingCall - exception= " + e.getMessage());
            if (consumer != null) {
                consumer.accept(Boolean.FALSE);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$maybeRejectIncomingCall$5(CompletableFuture completableFuture) {
        completableFuture.complete(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Void lambda$maybeRejectIncomingCall$6(Throwable th) {
        Rlog.w("EmergencyStateTracker", "maybeRejectIncomingCall - exceptionally= " + th);
        return null;
    }

    private void registerForNewRingingConnection() {
        Phone[] phones = this.mPhoneFactoryProxy.getPhones();
        if (phones == null) {
            return;
        }
        for (Phone phone : phones) {
            phone.registerForNewRingingConnection(this.mHandler, 5, this.mRegistrantidentifier);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleNewRingingConnection(Message message) {
        android.telecom.Connection connection;
        com.android.internal.telephony.Connection connection2 = (com.android.internal.telephony.Connection) ((AsyncResult) message.obj).result;
        if (connection2 == null) {
            return;
        }
        android.telecom.Connection connection3 = this.mNormalRoutingEmergencyConnection;
        if ((connection3 == null || connection3.getState() == 4 || this.mNormalRoutingEmergencyConnection.getState() == 6) && ((connection = this.mOngoingConnection) == null || connection.getState() == 4 || this.mOngoingConnection.getState() == 6)) {
            return;
        }
        if (connection2.getPhoneType() == 5 && ((ImsPhoneConnection) connection2).isIncomingCallAutoRejected()) {
            Rlog.i("EmergencyStateTracker", "handleNewRingingConnection auto rejected call");
            return;
        }
        try {
            Rlog.i("EmergencyStateTracker", "handleNewRingingConnection silently drop incoming call");
            connection2.getCall().hangup();
        } catch (CallStateException e) {
            Rlog.w("EmergencyStateTracker", "handleNewRingingConnection", e);
        }
    }

    public void startNormalRoutingEmergencyCall(@NonNull Phone phone, @NonNull android.telecom.Connection connection, @NonNull Consumer<Boolean> consumer) {
        Rlog.i("EmergencyStateTracker", "startNormalRoutingEmergencyCall: phoneId=" + phone.getPhoneId() + ", callId=" + connection.getTelecomCallId());
        this.mNormalRoutingEmergencyConnection = connection;
        maybeRejectIncomingCall(consumer);
    }

    public void endNormalRoutingEmergencyCall(@NonNull android.telecom.Connection connection) {
        if (connection != this.mNormalRoutingEmergencyConnection) {
            return;
        }
        Rlog.i("EmergencyStateTracker", "endNormalRoutingEmergencyCall: callId=" + connection.getTelecomCallId());
        this.mNormalRoutingEmergencyConnection = null;
    }

    public void onNormalRoutingEmergencyCallStateChanged(android.telecom.Connection connection, int i) {
        if (connection != this.mNormalRoutingEmergencyConnection) {
            return;
        }
        if (i == 4 || i == 6) {
            endNormalRoutingEmergencyCall(connection);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0024, code lost:
    
        if (isThereOtherPhone(r5, true) == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        if (isThereOtherPhone(r5, false) != false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003b, code lost:
    
        if (isThereOtherPhone(r5, true) != false) goto L11;
     */
    @com.android.internal.annotations.VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean needToSwitchPhone(com.android.internal.telephony.Phone r5) {
        /*
            r4 = this;
            int r0 = r5.getSubId()
            int r5 = r5.getPhoneId()
            boolean r1 = r4.isSimReady(r5, r0)
            r2 = 0
            if (r1 == 0) goto L10
            return r2
        L10:
            boolean r0 = android.telephony.SubscriptionManager.isValidSubscriptionId(r0)
            java.lang.String r1 = "EmergencyStateTracker"
            r3 = 1
            if (r0 != 0) goto L28
            java.lang.String r0 = "needToSwitchPhone SIM absent"
            com.android.telephony.Rlog.i(r1, r0)
            if (r5 != 0) goto L26
            boolean r4 = r4.isThereOtherPhone(r5, r3)
            if (r4 == 0) goto L3e
        L26:
            r2 = r3
            goto L3e
        L28:
            java.lang.String r0 = "needToSwitchPhone SIM not ready"
            com.android.telephony.Rlog.i(r1, r0)
            if (r5 != 0) goto L35
            boolean r0 = r4.isThereOtherPhone(r5, r2)
            if (r0 != 0) goto L26
        L35:
            if (r5 == 0) goto L3e
            boolean r4 = r4.isThereOtherPhone(r5, r3)
            if (r4 == 0) goto L3e
            goto L26
        L3e:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "needToSwitchPhone "
            r4.append(r5)
            r4.append(r2)
            java.lang.String r4 = r4.toString()
            com.android.telephony.Rlog.i(r1, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.emergency.EmergencyStateTracker.needToSwitchPhone(com.android.internal.telephony.Phone):boolean");
    }

    private boolean isThereOtherPhone(int i, boolean z) {
        for (Phone phone : this.mPhoneFactoryProxy.getPhones()) {
            int phoneId = phone.getPhoneId();
            if (phoneId != i) {
                int subId = phone.getSubId();
                if (SubscriptionManager.isValidSubscriptionId(subId)) {
                    int simState = this.mTelephonyManagerProxy.getSimState(phoneId);
                    if (simState == 5 || (z && simState != 1 && simState != 6)) {
                        Rlog.i("EmergencyStateTracker", "isThereOtherPhone found, ignoreLockState=" + z + ", phoneId=" + phoneId + ", simState=" + simState);
                        return true;
                    }
                    Rlog.i("EmergencyStateTracker", "isThereOtherPhone phoneId=" + phoneId + ", simState=" + simState);
                } else {
                    Rlog.i("EmergencyStateTracker", "isThereOtherPhone phoneId=" + phoneId + ", subId=" + subId);
                }
            }
        }
        return false;
    }
}
