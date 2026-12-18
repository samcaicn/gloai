package com.android.internal.telephony.data;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.MatchAllNetworkSpecifier;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.net.NetworkSpecifier;
import android.net.TelephonyNetworkSpecifier;
import android.os.AsyncResult;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.PersistableBundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.telephony.CarrierConfigManager;
import android.telephony.ServiceState;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.telephony.TelephonyRegistryManager;
import android.telephony.ims.ImsReasonInfo;
import android.telephony.ims.ImsRegistrationAttributes;
import android.telephony.ims.RegistrationManager;
import android.util.ArrayMap;
import android.util.SparseIntArray;
import com.android.ims.ImsException;
import com.android.ims.ImsManager;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.AsyncService;
import com.android.internal.telephony.Call;
import com.android.internal.telephony.CommandException;
import com.android.internal.telephony.IOplusDataManager;
import com.android.internal.telephony.IOplusGsmCdmaCallTracker;
import com.android.internal.telephony.IOplusSubscriptionManagerService;
import com.android.internal.telephony.ISetOpportunisticDataCallback;
import com.android.internal.telephony.IndentingPrintWriter;
import com.android.internal.telephony.LocalLog;
import com.android.internal.telephony.NetworkFactory;
import com.android.internal.telephony.OplusTelephonyFactory;
import com.android.internal.telephony.Phone;
import com.android.internal.telephony.PhoneConfigurationManager;
import com.android.internal.telephony.PhoneConstants;
import com.android.internal.telephony.PhoneFactory;
import com.android.internal.telephony.RadioConfig;
import com.android.internal.telephony.Registrant;
import com.android.internal.telephony.RegistrantList;
import com.android.internal.telephony.data.AutoDataSwitchController;
import com.android.internal.telephony.data.CellularNetworkValidator;
import com.android.internal.telephony.data.DataNetworkController;
import com.android.internal.telephony.data.DataSettingsManager;
import com.android.internal.telephony.data.PhoneSwitcher;
import com.android.internal.telephony.flags.FeatureFlags;
import com.android.internal.telephony.imsphone.ImsPhone;
import com.android.internal.telephony.metrics.TelephonyMetrics;
import com.android.internal.telephony.nano.TelephonyProto;
import com.android.internal.telephony.subscription.SubscriptionInfoInternal;
import com.android.internal.telephony.subscription.SubscriptionManagerService;
import com.android.telephony.Rlog;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Function;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class PhoneSwitcher extends Handler {
    protected static final int EVENT_DUAL_PS_AVAILABLE_CHECK = 126;
    protected static final int EVENT_IMS_RADIO_TECH_CHANGED = 120;
    protected static final int EVENT_SUBSCRIPTION_CHANGED = 102;
    protected static final int HAL_COMMAND_ALLOW_DATA = 1;
    protected static final int HAL_COMMAND_PREFERRED_DATA = 2;
    protected static final int HAL_COMMAND_UNKNOWN = 0;
    protected static final boolean REQUESTS_CHANGED = true;
    protected static final boolean REQUESTS_UNCHANGED = false;
    private boolean dualPsAvailable;
    private boolean dualPsTag;
    protected int mActiveModemCount;
    protected final RegistrantList mActivePhoneRegistrants;

    @NonNull
    private final AutoDataSwitchController.AutoDataSwitchControllerCallback mAutoDataSwitchCallback;

    @NonNull
    private final AutoDataSwitchController mAutoDataSwitchController;
    private int mAutoSelectedDataSubId;
    private final ConnectivityManager mConnectivityManager;
    protected final Context mContext;

    @NonNull
    private final List<Set<CommandException.Error>> mCurrentDdsSwitchFailure;

    @NonNull
    private final Map<Integer, DataSettingsManager.DataSettingsManagerCallback> mDataSettingsManagerCallbacks;
    private final BroadcastReceiver mDefaultDataChangedReceiver;
    private final DefaultNetworkCallback mDefaultNetworkCallback;
    private EmergencyOverrideRequest mEmergencyOverride;

    @NonNull
    private final FeatureFlags mFlags;
    protected int mHalCommandToUse;

    @VisibleForTesting
    public ImsRegTechProvider mImsRegTechProvider;

    @VisibleForTesting
    public ImsRegisterCallback mImsRegisterCallback;

    @VisibleForTesting
    public final SparseIntArray mImsRegistrationRadioTechMap;
    private int mImsRegistrationTech;
    private boolean mIsRegisteredForImsRadioTechChange;
    private boolean mIsSubInfoReady;
    private long mLastHandleDdsSwitchTime;
    protected int mLastSwitchPreferredDataReason;
    private final LocalLog mLocalLog;
    protected int mMaxDataAttachModemCount;

    @NonNull
    private final DataNetworkController.NetworkRequestList mNetworkRequestList;
    private IOplusPhoneSwitcher mOplusPhoneSwitcher;
    private boolean mPendingSwitchNeedValidation;
    private int mPendingSwitchSubId;
    protected int mPhoneIdInVoiceCall;
    protected PhoneState[] mPhoneStates;
    protected int[] mPhoneSubscriptions;

    @VisibleForTesting
    protected int mPreferredDataPhoneId;
    protected SubscriptionManagerService.WatchedInt mPreferredDataSubId;
    protected int mPrimaryDataSubId;
    protected RadioConfig mRadioConfig;
    private final RegistrationManager.RegistrationCallback mRegistrationCallback;
    private ISetOpportunisticDataCallback mSetOpptSubCallback;
    private final BroadcastReceiver mSimStateIntentReceiver;
    private final SubscriptionManagerService mSubscriptionManagerService;
    private final SubscriptionManager.OnSubscriptionsChangedListener mSubscriptionsChangedListener;

    @VisibleForTesting
    public final CellularNetworkValidator.ValidationCallback mValidationCallback;

    @VisibleForTesting
    protected final CellularNetworkValidator mValidator;
    private IPhoneSwitcherWrapper mWrapper;
    private long sDdsSwitchInitalTimeAt;
    protected static final boolean VDBG = Rlog.isLoggable("PhoneSwitcher", 2);

    @VisibleForTesting
    public static int ECBM_DEFAULT_DATA_SWITCH_BASE_TIME_MS = 5000;

    @VisibleForTesting
    public static int DEFAULT_DATA_OVERRIDE_TIMEOUT_MS = 5000;
    private static long DDS_SWITCH_FIRST_CHECK_SINCE_REBOOT = 60000;
    protected static PhoneSwitcher sPhoneSwitcher = null;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public interface ImsRegTechProvider {
        int get(Context context, int i);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public interface ImsRegisterCallback {
        void setCallback(Context context, int i, RegistrationManager.RegistrationCallback registrationCallback, Executor executor) throws ImsException;
    }

    protected boolean ignorePreciseCallDialingState() {
        return false;
    }

    protected void registerForCallInitiatingIfNeeded(Phone phone) {
    }

    protected void suggestDefaultActivePhone(List<Integer> list) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class EmergencyOverrideRequest {
        int mGnssOverrideTimeMs;
        CompletableFuture<Boolean> mOverrideCompleteFuture;
        boolean mPendingOriginatingCall;
        int mPhoneId;
        boolean mRequiresEcmFinish;

        private EmergencyOverrideRequest() {
            this.mPhoneId = -1;
            this.mGnssOverrideTimeMs = -1;
            this.mRequiresEcmFinish = false;
            this.mPendingOriginatingCall = true;
        }

        boolean isCallbackAvailable() {
            return this.mOverrideCompleteFuture != null;
        }

        void sendOverrideCompleteCallbackResultAndClear(boolean z) {
            if (isCallbackAvailable()) {
                this.mOverrideCompleteFuture.complete(Boolean.valueOf(z));
                this.mOverrideCompleteFuture = null;
            }
        }

        public String toString() {
            return String.format("EmergencyOverrideRequest: [phoneId= %d, overrideMs= %d, hasCallback= %b, ecmFinishStatus= %b]", Integer.valueOf(this.mPhoneId), Integer.valueOf(this.mGnssOverrideTimeMs), Boolean.valueOf(isCallbackAvailable()), Boolean.valueOf(this.mRequiresEcmFinish));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class DefaultNetworkCallback extends ConnectivityManager.NetworkCallback {
        public int mExpectedSubId;
        public int mSwitchReason;

        private DefaultNetworkCallback() {
            this.mExpectedSubId = -1;
            this.mSwitchReason = 0;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(@NonNull Network network, NetworkCapabilities networkCapabilities) {
            if (networkCapabilities.hasTransport(0) && SubscriptionManager.isValidSubscriptionId(this.mExpectedSubId) && this.mExpectedSubId == PhoneSwitcher.this.getSubIdFromNetworkSpecifier(networkCapabilities.getNetworkSpecifier())) {
                PhoneSwitcher.this.logDataSwitchEvent(this.mExpectedSubId, 2, this.mSwitchReason);
                this.mExpectedSubId = -1;
                this.mSwitchReason = 0;
            }
            PhoneSwitcher.this.mAutoDataSwitchController.updateDefaultNetworkCapabilities(networkCapabilities);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(@NonNull Network network) {
            PhoneSwitcher.this.mAutoDataSwitchController.updateDefaultNetworkCapabilities(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$new$0(Context context, int i) {
        return ImsManager.getInstance(context, i).getRegistrationTech();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$new$1(Context context, int i, RegistrationManager.RegistrationCallback registrationCallback, Executor executor) throws ImsException {
        ImsManager.getInstance(context, i).addRegistrationCallback(registrationCallback, executor);
    }

    public static PhoneSwitcher getInstance() {
        return sPhoneSwitcher;
    }

    public static PhoneSwitcher make(int i, Context context, Looper looper, @NonNull FeatureFlags featureFlags) {
        if (sPhoneSwitcher == null) {
            sPhoneSwitcher = new PhoneSwitcher(i, context, looper, featureFlags);
        }
        return sPhoneSwitcher;
    }

    protected boolean isImsOnOriginalNetwork(Phone phone) {
        boolean z = false;
        if (phone == null) {
            return false;
        }
        int phoneId = phone.getPhoneId();
        if (!SubscriptionManager.isValidPhoneId(phoneId)) {
            return false;
        }
        int i = this.mImsRegTechProvider.get(this.mContext, phoneId);
        if (i != 1 && i != 2) {
            z = true;
        }
        if (!z) {
            log("IMS call on IWLAN or cross SIM. Call will be ignored for DDS switch");
        }
        return z;
    }

    private boolean updatesIfPhoneInVoiceCallChanged() {
        int i = this.mPhoneIdInVoiceCall;
        int oplusGetPhoneIdInVoiceCall = this.mOplusPhoneSwitcher.oplusGetPhoneIdInVoiceCall();
        this.mPhoneIdInVoiceCall = oplusGetPhoneIdInVoiceCall;
        if (oplusGetPhoneIdInVoiceCall == i) {
            return false;
        }
        logl("isPhoneInVoiceCallChanged from phoneId " + i + " to phoneId " + this.mPhoneIdInVoiceCall);
        return true;
    }

    public void registerForImsRadioTechChange(Context context, int i) {
        try {
            this.mImsRegisterCallback.setCallback(context, i, this.mRegistrationCallback, new PhoneSwitcher$$ExternalSyntheticLambda3(this));
            this.mIsRegisteredForImsRadioTechChange = true;
        } catch (ImsException unused) {
            this.mIsRegisteredForImsRadioTechChange = false;
        }
    }

    private void registerForImsRadioTechChange() {
        if (this.mIsRegisteredForImsRadioTechChange) {
            return;
        }
        for (int i = 0; i < this.mActiveModemCount; i++) {
            registerForImsRadioTechChange(this.mContext, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void evaluateIfImmediateDataSwitchIsNeeded(String str, int i) {
        if (onEvaluate(false, str)) {
            logDataSwitchEvent(this.mPreferredDataSubId.get(), 1, i);
            registerDefaultNetworkChangeCallback(this.mPreferredDataSubId.get(), i);
        }
    }

    @VisibleForTesting
    public PhoneSwitcher(int i, Context context, Looper looper, @NonNull FeatureFlags featureFlags) {
        super(looper);
        int i2;
        this.sDdsSwitchInitalTimeAt = 0L;
        this.dualPsTag = false;
        this.dualPsAvailable = false;
        this.mNetworkRequestList = new DataNetworkController.NetworkRequestList();
        this.mPendingSwitchSubId = -1;
        this.mLastSwitchPreferredDataReason = -1;
        this.mValidationCallback = new CellularNetworkValidator.ValidationCallback() { // from class: com.android.internal.telephony.data.PhoneSwitcher.1
            @Override // com.android.internal.telephony.data.CellularNetworkValidator.ValidationCallback
            public void onValidationDone(boolean z, int i3) {
                Message.obtain(PhoneSwitcher.this, 110, i3, z ? 1 : 0).sendToTarget();
            }

            @Override // com.android.internal.telephony.data.CellularNetworkValidator.ValidationCallback
            public void onNetworkAvailable(Network network, int i3) {
                Message.obtain(PhoneSwitcher.this, TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_COMPANION_IFACE_IN_USE, i3, 0, network).sendToTarget();
            }
        };
        this.mPrimaryDataSubId = -1;
        this.mAutoSelectedDataSubId = KeepaliveStatus.INVALID_HANDLE;
        this.mPhoneIdInVoiceCall = -1;
        this.mPreferredDataPhoneId = -1;
        this.mPreferredDataSubId = new SubscriptionManagerService.WatchedInt(-1);
        this.mIsSubInfoReady = false;
        this.mLastHandleDdsSwitchTime = SystemClock.elapsedRealtime();
        this.mHalCommandToUse = 0;
        this.mImsRegistrationTech = -1;
        this.mImsRegistrationRadioTechMap = new SparseIntArray();
        this.mDataSettingsManagerCallbacks = new ArrayMap();
        this.mRegistrationCallback = new RegistrationManager.RegistrationCallback() { // from class: com.android.internal.telephony.data.PhoneSwitcher.2
            @Override // android.telephony.ims.RegistrationManager.RegistrationCallback
            public void onRegistered(@NonNull ImsRegistrationAttributes imsRegistrationAttributes) {
                int registrationTechnology = imsRegistrationAttributes.getRegistrationTechnology();
                if (registrationTechnology != PhoneSwitcher.this.mImsRegistrationTech) {
                    PhoneSwitcher.this.mImsRegistrationTech = registrationTechnology;
                    PhoneSwitcher phoneSwitcher = PhoneSwitcher.this;
                    phoneSwitcher.sendMessage(phoneSwitcher.obtainMessage(120));
                }
            }

            @Override // android.telephony.ims.RegistrationManager.RegistrationCallback
            public void onUnregistered(@NonNull ImsReasonInfo imsReasonInfo) {
                if (PhoneSwitcher.this.mImsRegistrationTech != -1) {
                    PhoneSwitcher.this.mImsRegistrationTech = -1;
                    PhoneSwitcher phoneSwitcher = PhoneSwitcher.this;
                    phoneSwitcher.sendMessage(phoneSwitcher.obtainMessage(120));
                }
            }
        };
        this.mDefaultNetworkCallback = new DefaultNetworkCallback();
        this.mImsRegTechProvider = new ImsRegTechProvider() { // from class: com.android.internal.telephony.data.PhoneSwitcher$$ExternalSyntheticLambda0
            @Override // com.android.internal.telephony.data.PhoneSwitcher.ImsRegTechProvider
            public final int get(Context context2, int i3) {
                int lambda$new$0;
                lambda$new$0 = PhoneSwitcher.lambda$new$0(context2, i3);
                return lambda$new$0;
            }
        };
        this.mImsRegisterCallback = new ImsRegisterCallback() { // from class: com.android.internal.telephony.data.PhoneSwitcher$$ExternalSyntheticLambda1
            @Override // com.android.internal.telephony.data.PhoneSwitcher.ImsRegisterCallback
            public final void setCallback(Context context2, int i3, RegistrationManager.RegistrationCallback registrationCallback, Executor executor) {
                PhoneSwitcher.lambda$new$1(context2, i3, registrationCallback, executor);
            }
        };
        this.mDefaultDataChangedReceiver = new BroadcastReceiver() { // from class: com.android.internal.telephony.data.PhoneSwitcher.5
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if (!SubscriptionManager.isValidSubscriptionId(intent.getIntExtra("android.telephony.extra.SUBSCRIPTION_INDEX", -1))) {
                    PhoneSwitcher.this.log("mDefaultDataChangedReceiver, subId is invalid");
                    return;
                }
                if (PhoneSwitcher.this.hasMessages(127)) {
                    PhoneSwitcher.this.removeMessages(127);
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                PhoneSwitcher.this.log("mDefaultDataChangedReceiver, mLastHandleDdsSwitchTime = " + PhoneSwitcher.this.mLastHandleDdsSwitchTime + ", currentTime = " + elapsedRealtime);
                if (elapsedRealtime - PhoneSwitcher.this.mLastHandleDdsSwitchTime < 1000) {
                    PhoneSwitcher.this.log("send EVENT_PRIMARY_DATA_SUB_CHANGED_DELAY");
                    PhoneSwitcher.this.sendMessageDelayed(PhoneSwitcher.this.obtainMessage(127), 1000L);
                } else {
                    PhoneSwitcher.this.mLastHandleDdsSwitchTime = elapsedRealtime;
                    PhoneSwitcher.this.log("send EVENT_PRIMARY_DATA_SUB_CHANGED");
                    PhoneSwitcher.this.obtainMessage(101).sendToTarget();
                }
            }
        };
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.android.internal.telephony.data.PhoneSwitcher.6
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if (intent.getAction().equals("android.telephony.action.SIM_APPLICATION_STATE_CHANGED")) {
                    int intExtra = intent.getIntExtra("android.telephony.extra.SIM_STATE", 0);
                    int intExtra2 = intent.getIntExtra("android.telephony.extra.SLOT_INDEX", -1);
                    PhoneSwitcher.this.logl("mSimStateIntentReceiver: slotIndex = " + intExtra2 + " state = " + intExtra);
                    PhoneSwitcher.this.obtainMessage(TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_IP_ADDRESS_MISMATCH, intExtra2, intExtra).sendToTarget();
                }
            }
        };
        this.mSimStateIntentReceiver = broadcastReceiver;
        this.mSubscriptionsChangedListener = new SubscriptionManager.OnSubscriptionsChangedListener() { // from class: com.android.internal.telephony.data.PhoneSwitcher.7
            @Override // android.telephony.SubscriptionManager.OnSubscriptionsChangedListener
            public void onSubscriptionsChanged() {
                PhoneSwitcher.this.obtainMessage(102).sendToTarget();
            }
        };
        this.mWrapper = new PhoneSwitcherWrapper();
        this.mContext = context;
        this.mFlags = featureFlags;
        this.mOplusPhoneSwitcher = (IOplusPhoneSwitcher) OplusTelephonyFactory.getInstance().getFeature(IOplusPhoneSwitcher.DEFAULT, context);
        int activeModemCount = getTm().getActiveModemCount();
        this.mActiveModemCount = activeModemCount;
        this.mPhoneSubscriptions = new int[activeModemCount];
        this.mPhoneStates = new PhoneState[activeModemCount];
        this.mMaxDataAttachModemCount = i;
        this.mLocalLog = new LocalLog(256);
        this.mSubscriptionManagerService = SubscriptionManagerService.getInstance();
        this.mRadioConfig = RadioConfig.getInstance();
        this.mValidator = CellularNetworkValidator.getInstance();
        this.mCurrentDdsSwitchFailure = new ArrayList();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.telephony.action.SIM_APPLICATION_STATE_CHANGED");
        context.registerReceiver(broadcastReceiver, intentFilter);
        this.mActivePhoneRegistrants = new RegistrantList();
        int i3 = 0;
        while (true) {
            i2 = this.mActiveModemCount;
            if (i3 >= i2) {
                break;
            }
            this.mPhoneStates[i3] = new PhoneState();
            Phone phone = PhoneFactory.getPhone(i3);
            if (phone != null) {
                phone.registerForEmergencyCallToggle(this, 105, null);
                phone.registerForPreciseCallStateChanged(this, 109, null);
                if (phone.getImsPhone() != null) {
                    phone.getImsPhone().registerForPreciseCallStateChanged(this, 109, null);
                    if (this.mFlags.changeMethodOfObtainingImsRegistrationRadioTech()) {
                        this.mImsRegistrationRadioTechMap.put(i3, -1);
                        ((ImsPhone) phone.getImsPhone()).registerForImsRegistrationChanges(this, 120, null);
                        log("register handler to receive IMS registration : " + i3);
                    }
                }
                this.mDataSettingsManagerCallbacks.computeIfAbsent(Integer.valueOf(i3), new Function() { // from class: com.android.internal.telephony.data.PhoneSwitcher$$ExternalSyntheticLambda2
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        DataSettingsManager.DataSettingsManagerCallback lambda$new$2;
                        lambda$new$2 = PhoneSwitcher.this.lambda$new$2((Integer) obj);
                        return lambda$new$2;
                    }
                });
                phone.getDataSettingsManager().registerCallback(this.mDataSettingsManagerCallbacks.get(Integer.valueOf(i3)));
                if (!this.mFlags.changeMethodOfObtainingImsRegistrationRadioTech()) {
                    registerForImsRadioTechChange(context, i3);
                }
            }
            this.mCurrentDdsSwitchFailure.add(new HashSet());
            i3++;
        }
        if (i2 > 0) {
            PhoneFactory.getPhone(0).mCi.registerForOn(this, 108, null);
        }
        ((TelephonyRegistryManager) context.getSystemService("telephony_registry")).addOnSubscriptionsChangedListener(this.mSubscriptionsChangedListener, new PhoneSwitcher$$ExternalSyntheticLambda3(this));
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        this.mConnectivityManager = connectivityManager;
        AutoDataSwitchController.AutoDataSwitchControllerCallback autoDataSwitchControllerCallback = new AutoDataSwitchController.AutoDataSwitchControllerCallback() { // from class: com.android.internal.telephony.data.PhoneSwitcher.4
            @Override // com.android.internal.telephony.data.AutoDataSwitchController.AutoDataSwitchControllerCallback
            public void onRequireValidation(int i4, boolean z) {
                int i5 = KeepaliveStatus.INVALID_HANDLE;
                if (i4 != Integer.MAX_VALUE) {
                    i5 = PhoneSwitcher.this.mSubscriptionManagerService.getSubId(i4);
                }
                PhoneSwitcher.this.validate(i5, z, 4, null);
            }

            @Override // com.android.internal.telephony.data.AutoDataSwitchController.AutoDataSwitchControllerCallback
            public void onRequireImmediatelySwitchToPhone(int i4, int i5) {
                PhoneSwitcher phoneSwitcher = PhoneSwitcher.this;
                int i6 = KeepaliveStatus.INVALID_HANDLE;
                if (i4 != Integer.MAX_VALUE) {
                    i6 = phoneSwitcher.mSubscriptionManagerService.getSubId(i4);
                }
                phoneSwitcher.mAutoSelectedDataSubId = i6;
                PhoneSwitcher.this.evaluateIfImmediateDataSwitchIsNeeded(AutoDataSwitchController.evaluationReasonToString(i5), 1);
            }

            @Override // com.android.internal.telephony.data.AutoDataSwitchController.AutoDataSwitchControllerCallback
            public void onRequireCancelAnyPendingAutoSwitchValidation() {
                PhoneSwitcher.this.cancelPendingAutoDataSwitchValidation();
            }
        };
        this.mAutoDataSwitchCallback = autoDataSwitchControllerCallback;
        this.mAutoDataSwitchController = new AutoDataSwitchController(context, looper, this, this.mFlags, autoDataSwitchControllerCallback);
        this.mContext.registerReceiver(this.mDefaultDataChangedReceiver, new IntentFilter("android.intent.action.ACTION_DEFAULT_DATA_SUBSCRIPTION_CHANGED"));
        PhoneConfigurationManager.registerForMultiSimConfigChange(this, TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_IFACE_MISMATCH, null);
        connectivityManager.registerDefaultNetworkCallback(this.mDefaultNetworkCallback, this);
        NetworkCapabilities.Builder networkSpecifier = new NetworkCapabilities.Builder().addTransportType(0).addCapability(0).addCapability(1).addCapability(2).addCapability(3).addCapability(4).addCapability(5).addCapability(7).addCapability(8).addCapability(33).addCapability(9).addCapability(29).addCapability(10).addCapability(13).addCapability(12).addCapability(23).addCapability(34).addCapability(35).addEnterpriseId(1).addEnterpriseId(2).addEnterpriseId(3).addEnterpriseId(4).addEnterpriseId(5).setNetworkSpecifier(new MatchAllNetworkSpecifier());
        if (this.mFlags.satelliteInternet()) {
            try {
                networkSpecifier.addTransportType(10);
            } catch (IllegalArgumentException unused) {
                loge("TRANSPORT_SATELLITE is not supported.");
            }
        }
        new PhoneSwitcherNetworkRequestListener(looper, context, networkSpecifier.build(), this).registerIgnoringScore();
        updateHalCommandToUse();
        registerDualPsNetworkCallback();
        this.sDdsSwitchInitalTimeAt = SystemClock.elapsedRealtime();
        logl("PhoneSwitcher started");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ DataSettingsManager.DataSettingsManagerCallback lambda$new$2(Integer num) {
        return new DataSettingsManager.DataSettingsManagerCallback(new PhoneSwitcher$$ExternalSyntheticLambda3(this)) { // from class: com.android.internal.telephony.data.PhoneSwitcher.3
            @Override // com.android.internal.telephony.data.DataSettingsManager.DataSettingsManagerCallback
            public void onDataEnabledOverrideChanged(boolean z, int i) {
                if (i == 1) {
                    PhoneSwitcher.this.evaluateIfImmediateDataSwitchIsNeeded("EVENT_DATA_DURING_CALL_ENABLED_CHANGED", 2);
                }
                if (i == 3) {
                    PhoneSwitcher.this.onDataEnabledChanged();
                }
            }

            @Override // com.android.internal.telephony.data.DataSettingsManager.DataSettingsManagerCallback
            public void onDataEnabledChanged(boolean z, int i, @NonNull String str) {
                PhoneSwitcher.this.onDataEnabledChanged();
            }

            @Override // com.android.internal.telephony.data.DataSettingsManager.DataSettingsManagerCallback
            public void onDataRoamingEnabledChanged(boolean z) {
                PhoneSwitcher.this.mAutoDataSwitchController.evaluateAutoDataSwitch(5);
            }
        };
    }

    private boolean isSimApplicationReady(int i) {
        if (!SubscriptionManager.isValidSlotIndex(i)) {
            return false;
        }
        SubscriptionInfo activeSubscriptionInfoForSimSlotIndex = this.mSubscriptionManagerService.getActiveSubscriptionInfoForSimSlotIndex(i, this.mContext.getOpPackageName(), this.mContext.getAttributionTag());
        boolean z = activeSubscriptionInfoForSimSlotIndex != null && activeSubscriptionInfoForSimSlotIndex.areUiccApplicationsEnabled();
        if (PhoneFactory.getPhone(i).getIccCard().isEmptyProfile() || !z) {
            return false;
        }
        logl("isSimApplicationReady: SIM is ready for slotIndex: " + i);
        return true;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        boolean z = true;
        switch (message.what) {
            case 101:
                IOplusDataManager iOplusDataManager = (IOplusDataManager) OplusTelephonyFactory.getInstance().getFeature(IOplusDataManager.DEFAULT, new Object[0]);
                if (iOplusDataManager.getDualPsEnableState() == 2) {
                    int defaultDataSubId = this.mSubscriptionManagerService.getDefaultDataSubId();
                    if (SubscriptionManager.isValidSubscriptionId(defaultDataSubId) && defaultDataSubId == this.mPreferredDataSubId.get()) {
                        logl("dualps: new dds have actived data, skip");
                    } else {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        boolean dataRatHasLteRadioOnNewPrimaryCard = dataRatHasLteRadioOnNewPrimaryCard();
                        if (elapsedRealtime >= this.sDdsSwitchInitalTimeAt + DDS_SWITCH_FIRST_CHECK_SINCE_REBOOT && !this.dualPsTag && !dataRatHasLteRadioOnNewPrimaryCard && SubscriptionManager.isValidSubscriptionId(defaultDataSubId)) {
                            iOplusDataManager.requestDualPsNetwork("system_phoneswitcher", defaultDataSubId);
                            dualPsIssueHandle();
                            return;
                        }
                    }
                }
                this.dualPsTag = false;
                evaluateIfImmediateDataSwitchIsNeeded("primary data sub changed", 1);
                return;
            case 102:
                onEvaluate(false, "subscription changed");
                return;
            case IOplusGsmCdmaCallTracker.EVENT_ACCEPT_COMPLETE /* 103 */:
                onRequestNetwork((NetworkRequest) message.obj);
                return;
            case 104:
                onReleaseNetwork((NetworkRequest) message.obj);
                return;
            case 105:
                boolean isInEmergencyCallbackMode = isInEmergencyCallbackMode();
                if (this.mEmergencyOverride != null) {
                    logl("Emergency override - ecbm status = " + isInEmergencyCallbackMode);
                    if (isInEmergencyCallbackMode) {
                        removeMessages(TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_EMERGENCY_IFACE_ONLY);
                        this.mEmergencyOverride.mRequiresEcmFinish = true;
                    } else if (this.mEmergencyOverride.mRequiresEcmFinish) {
                        sendMessageDelayed(obtainMessage(TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_EMERGENCY_IFACE_ONLY), this.mEmergencyOverride.mGnssOverrideTimeMs);
                    }
                }
                onEvaluate(true, "emergencyToggle");
                return;
            case 106:
                sendRilCommands(message.arg1);
                return;
            case 107:
                setOpportunisticDataSubscription(message.arg1, message.arg2 == 1, (ISetOpportunisticDataCallback) message.obj);
                return;
            case 108:
                updateHalCommandToUse();
                onEvaluate(false, "EVENT_RADIO_ON");
                return;
            case 109:
                if (!this.mFlags.changeMethodOfObtainingImsRegistrationRadioTech()) {
                    registerForImsRadioTechChange();
                }
                boolean isTelephonyTempDdsSwitchEnabled = this.mOplusPhoneSwitcher.isTelephonyTempDdsSwitchEnabled();
                if (Build.isQcomPlatform()) {
                    boolean updatesIfPhoneInVoiceCallChanged = updatesIfPhoneInVoiceCallChanged();
                    if (isTelephonyTempDdsSwitchEnabled && !updatesIfPhoneInVoiceCallChanged) {
                        return;
                    }
                    if (isNddsPhoneIdle() && updatesIfPhoneInVoiceCallChanged) {
                        log("EVENT_PRECISE_CALL_STATE_CHANGED: Enforce evaluating once");
                    } else {
                        z = isTelephonyTempDdsSwitchEnabled;
                    }
                    isTelephonyTempDdsSwitchEnabled = z;
                } else if (!updatesIfPhoneInVoiceCallChanged()) {
                    return;
                }
                if (!isAnyVoiceCallActiveOnDevice()) {
                    for (int i = 0; i < this.mActiveModemCount; i++) {
                        if (this.mCurrentDdsSwitchFailure.get(i).contains(CommandException.Error.OP_NOT_ALLOWED_DURING_VOICE_CALL) && isPhoneIdValidForRetry(i)) {
                            sendRilCommands(i);
                        }
                    }
                }
                EmergencyOverrideRequest emergencyOverrideRequest = this.mEmergencyOverride;
                if (emergencyOverrideRequest != null && emergencyOverrideRequest.mPendingOriginatingCall) {
                    removeMessages(TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_EMERGENCY_IFACE_ONLY);
                    if (this.mPhoneIdInVoiceCall == -1) {
                        sendMessageDelayed(obtainMessage(TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_EMERGENCY_IFACE_ONLY), this.mEmergencyOverride.mGnssOverrideTimeMs + ECBM_DEFAULT_DATA_SWITCH_BASE_TIME_MS);
                        this.mEmergencyOverride.mPendingOriginatingCall = false;
                    }
                }
                IOplusPhoneSwitcher iOplusPhoneSwitcher = this.mOplusPhoneSwitcher;
                if (iOplusPhoneSwitcher == null || !iOplusPhoneSwitcher.ignorePreciseCallDialingState()) {
                    if (!(Build.isQcomPlatform() && isTelephonyTempDdsSwitchEnabled) && (Build.isQcomPlatform() || !this.mOplusPhoneSwitcher.isTelephonyTempDdsSwitchEnabled())) {
                        return;
                    }
                    evaluateIfImmediateDataSwitchIsNeeded("precise call state changed", 2);
                    if (isAnyVoiceCallActiveOnDevice()) {
                        return;
                    }
                    this.mAutoDataSwitchController.evaluateAutoDataSwitch(8);
                    return;
                }
                return;
            case 110:
                onValidationDone(message.arg1, message.arg2 == 1);
                return;
            case 111:
            case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_INTERNAL_CALL_PREEMPT_BY_HIGH_PRIO_APN /* 114 */:
            case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_EMM_ACCESS_BARRED_INFINITE_RETRY /* 121 */:
            case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_AUTH_FAILURE_ON_EMERGENCY_CALL /* 122 */:
            case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_INVALID_DNS_ADDR /* 123 */:
            case 125:
            default:
                return;
            case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_APN_TYPE_CONFLICT /* 112 */:
                onDdsSwitchResponse((AsyncResult) message.obj);
                return;
            case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_INVALID_PCSCF_ADDR /* 113 */:
                int intValue = ((Integer) message.obj).intValue();
                if (this.mActiveModemCount <= intValue) {
                    return;
                }
                if (isPhoneIdValidForRetry(intValue)) {
                    logl("EVENT_MODEM_COMMAND_RETRY: resend modem command on phone " + intValue);
                    sendRilCommands(intValue);
                    return;
                }
                logl("EVENT_MODEM_COMMAND_RETRY: skip retry as DDS sub changed");
                this.mCurrentDdsSwitchFailure.get(intValue).clear();
                return;
            case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_EMM_ACCESS_BARRED /* 115 */:
                EmergencyOverrideRequest emergencyOverrideRequest2 = (EmergencyOverrideRequest) message.obj;
                EmergencyOverrideRequest emergencyOverrideRequest3 = this.mEmergencyOverride;
                if (emergencyOverrideRequest3 != null) {
                    if (emergencyOverrideRequest3.mPhoneId != emergencyOverrideRequest2.mPhoneId) {
                        logl("emergency override requested for phone id " + emergencyOverrideRequest2.mPhoneId + " when there is already an override in place for phone id " + this.mEmergencyOverride.mPhoneId + ". Ignoring.");
                        if (emergencyOverrideRequest2.isCallbackAvailable()) {
                            emergencyOverrideRequest2.mOverrideCompleteFuture.complete(Boolean.FALSE);
                            return;
                        }
                        return;
                    }
                    if (emergencyOverrideRequest3.isCallbackAvailable()) {
                        this.mEmergencyOverride.mOverrideCompleteFuture.complete(Boolean.FALSE);
                    }
                }
                this.mEmergencyOverride = emergencyOverrideRequest2;
                logl("new emergency override - " + this.mEmergencyOverride);
                removeMessages(TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_EMERGENCY_IFACE_ONLY);
                sendMessageDelayed(obtainMessage(TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_EMERGENCY_IFACE_ONLY), (long) DEFAULT_DATA_OVERRIDE_TIMEOUT_MS);
                if (onEvaluate(false, "emer_override_dds")) {
                    return;
                }
                this.mEmergencyOverride.sendOverrideCompleteCallbackResultAndClear(true);
                return;
            case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_EMERGENCY_IFACE_ONLY /* 116 */:
                logl("Emergency override removed - " + this.mEmergencyOverride);
                this.mEmergencyOverride = null;
                onEvaluate(false, "emer_rm_override_dds");
                return;
            case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_IFACE_MISMATCH /* 117 */:
                onMultiSimConfigChanged(((Integer) ((AsyncResult) message.obj).result).intValue());
                return;
            case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_COMPANION_IFACE_IN_USE /* 118 */:
                onNetworkAvailable(message.arg1, (Network) message.obj);
                return;
            case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_IP_ADDRESS_MISMATCH /* 119 */:
                int i2 = message.arg1;
                int i3 = message.arg2;
                if (!SubscriptionManager.isValidSlotIndex(i2)) {
                    logl("EVENT_PROCESS_SIM_STATE_CHANGE: skip processing due to invalid slotId: " + i2);
                } else if (10 == i3) {
                    if (this.mCurrentDdsSwitchFailure.get(i2).contains(CommandException.Error.INVALID_SIM_STATE) && isSimApplicationReady(i2)) {
                        sendRilCommands(i2);
                    }
                    this.mAutoDataSwitchController.evaluateAutoDataSwitch(7);
                }
                if (10 == i3) {
                    this.mIsRegisteredForImsRadioTechChange = false;
                    registerForImsRadioTechChange();
                    return;
                }
                return;
            case 120:
                if (!this.mFlags.changeMethodOfObtainingImsRegistrationRadioTech()) {
                    registerForImsRadioTechChange();
                } else {
                    Object obj = message.obj;
                    if (obj == null) {
                        log("EVENT_IMS_RADIO_TECH_CHANGED but parameter is not available");
                        return;
                    } else if (!onImsRadioTechChanged((AsyncResult) obj)) {
                        return;
                    }
                }
                if (Build.isQcomPlatform() && !this.mOplusPhoneSwitcher.isTelephonyTempDdsSwitchEnabled()) {
                    logl("Ignore EVENT_IMS_RADIO_TECH_CHANGED");
                    return;
                } else {
                    if (updatesIfPhoneInVoiceCallChanged() || isAnyVoiceCallActiveOnDevice()) {
                        evaluateIfImmediateDataSwitchIsNeeded("Ims radio tech changed", 2);
                        return;
                    }
                    return;
                }
            case TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_INVALID_PCSCF_OR_DNS_ADDRESS /* 124 */:
                log("Sub info is ready");
                if (this.mIsSubInfoReady) {
                    log("Ignore SUB ready event when already ready");
                    return;
                } else {
                    this.mIsSubInfoReady = true;
                    onEvaluate(false, "sub_info_ready");
                    return;
                }
            case EVENT_DUAL_PS_AVAILABLE_CHECK /* 126 */:
                log("EVENT_DUAL_PS_AVAILABLE_CHECK");
                if (this.dualPsAvailable) {
                    return;
                }
                this.dualPsTag = true;
                obtainMessage(101).sendToTarget();
                return;
            case 127:
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                log("EVENT_PRIMARY_DATA_SUB_CHANGED_DELAY timeout, send EVENT_PRIMARY_DATA_SUB_CHANGED");
                this.mLastHandleDdsSwitchTime = elapsedRealtime2;
                obtainMessage(101).sendToTarget();
                return;
        }
    }

    private boolean onImsRadioTechChanged(@NonNull AsyncResult asyncResult) {
        ImsPhone.ImsRegistrationRadioTechInfo imsRegistrationRadioTechInfo = (ImsPhone.ImsRegistrationRadioTechInfo) asyncResult.result;
        if (imsRegistrationRadioTechInfo == null || imsRegistrationRadioTechInfo.phoneId() == -1 || imsRegistrationRadioTechInfo.imsRegistrationState() == 1) {
            log("onImsRadioTechChanged : result is not available");
            return false;
        }
        int phoneId = imsRegistrationRadioTechInfo.phoneId();
        int subscriptionId = SubscriptionManager.getSubscriptionId(phoneId);
        int imsRegistrationTech = imsRegistrationRadioTechInfo.imsRegistrationTech();
        log("onImsRadioTechChanged phoneId : " + phoneId + " subId : " + subscriptionId + " old tech : " + this.mImsRegistrationRadioTechMap.get(phoneId, -1) + " new tech : " + imsRegistrationTech);
        if (this.mImsRegistrationRadioTechMap.get(phoneId, -1) == imsRegistrationTech) {
            return false;
        }
        this.mImsRegistrationRadioTechMap.put(phoneId, imsRegistrationTech);
        return subscriptionId != -1;
    }

    private synchronized void onMultiSimConfigChanged(int i) {
        try {
            int i2 = this.mActiveModemCount;
            if (i2 == i) {
                return;
            }
            this.mActiveModemCount = i;
            this.mPhoneSubscriptions = Arrays.copyOf(this.mPhoneSubscriptions, i);
            this.mPhoneStates = (PhoneState[]) Arrays.copyOf(this.mPhoneStates, this.mActiveModemCount);
            for (int i3 = i2 - 1; i3 >= this.mActiveModemCount; i3--) {
                this.mCurrentDdsSwitchFailure.remove(i3);
            }
            while (i2 < this.mActiveModemCount) {
                this.mPhoneStates[i2] = new PhoneState();
                Phone phone = PhoneFactory.getPhone(i2);
                if (phone != null) {
                    phone.registerForEmergencyCallToggle(this, 105, null);
                    phone.registerForPreciseCallStateChanged(this, 109, null);
                    if (phone.getImsPhone() != null) {
                        phone.getImsPhone().registerForPreciseCallStateChanged(this, 109, null);
                        if (this.mFlags.changeMethodOfObtainingImsRegistrationRadioTech()) {
                            this.mImsRegistrationRadioTechMap.put(i2, -1);
                            ((ImsPhone) phone.getImsPhone()).registerForImsRegistrationChanges(this, 120, null);
                            log("register handler to receive IMS registration : " + i2);
                        }
                    }
                    this.mDataSettingsManagerCallbacks.computeIfAbsent(Integer.valueOf(phone.getPhoneId()), new Function() { // from class: com.android.internal.telephony.data.PhoneSwitcher$$ExternalSyntheticLambda4
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            DataSettingsManager.DataSettingsManagerCallback lambda$onMultiSimConfigChanged$3;
                            lambda$onMultiSimConfigChanged$3 = PhoneSwitcher.this.lambda$onMultiSimConfigChanged$3((Integer) obj);
                            return lambda$onMultiSimConfigChanged$3;
                        }
                    });
                    phone.getDataSettingsManager().registerCallback(this.mDataSettingsManagerCallbacks.get(Integer.valueOf(phone.getPhoneId())));
                    this.mCurrentDdsSwitchFailure.add(new HashSet());
                    if (!this.mFlags.changeMethodOfObtainingImsRegistrationRadioTech()) {
                        registerForImsRadioTechChange(this.mContext, i2);
                    }
                }
                i2++;
            }
            this.mAutoDataSwitchController.onMultiSimConfigChanged(i);
            this.mOplusPhoneSwitcher.onMultiSimConfigChanged(PhoneFactory.getPhones());
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ DataSettingsManager.DataSettingsManagerCallback lambda$onMultiSimConfigChanged$3(Integer num) {
        return new DataSettingsManager.DataSettingsManagerCallback(new PhoneSwitcher$$ExternalSyntheticLambda3(this)) { // from class: com.android.internal.telephony.data.PhoneSwitcher.8
            @Override // com.android.internal.telephony.data.DataSettingsManager.DataSettingsManagerCallback
            public void onDataEnabledChanged(boolean z, int i, @NonNull String str) {
                PhoneSwitcher.this.onDataEnabledChanged();
            }

            @Override // com.android.internal.telephony.data.DataSettingsManager.DataSettingsManagerCallback
            public void onDataRoamingEnabledChanged(boolean z) {
                PhoneSwitcher.this.mAutoDataSwitchController.evaluateAutoDataSwitch(5);
            }

            @Override // com.android.internal.telephony.data.DataSettingsManager.DataSettingsManagerCallback
            public void onDataEnabledOverrideChanged(boolean z, int i) {
                if (i == 1) {
                    PhoneSwitcher.this.evaluateIfImmediateDataSwitchIsNeeded("EVENT_DATA_DURING_CALL_ENABLED_CHANGED", 2);
                }
                if (i == 3) {
                    PhoneSwitcher.this.onDataEnabledChanged();
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDataEnabledChanged() {
        if (isAnyVoiceCallActiveOnDevice()) {
            evaluateIfImmediateDataSwitchIsNeeded("user changed data settings during call", 2);
        } else {
            this.mAutoDataSwitchController.evaluateAutoDataSwitch(5);
        }
    }

    private boolean isInEmergencyCallbackMode() {
        for (Phone phone : PhoneFactory.getPhones()) {
            if (phone != null) {
                if (phone.isInEcm()) {
                    return true;
                }
                Phone imsPhone = phone.getImsPhone();
                if (imsPhone != null && imsPhone.isInEcm()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    private static class PhoneSwitcherNetworkRequestListener extends NetworkFactory {
        private final PhoneSwitcher mPhoneSwitcher;

        public PhoneSwitcherNetworkRequestListener(Looper looper, Context context, NetworkCapabilities networkCapabilities, PhoneSwitcher phoneSwitcher) {
            super(looper, context, "PhoneSwitcherNetworkRequstListener", networkCapabilities);
            this.mPhoneSwitcher = phoneSwitcher;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.android.internal.telephony.NetworkFactory
        public void needNetworkFor(@NonNull NetworkRequest networkRequest) {
            if (PhoneSwitcher.VDBG) {
                log("needNetworkFor " + networkRequest);
            }
            Message obtainMessage = this.mPhoneSwitcher.obtainMessage(IOplusGsmCdmaCallTracker.EVENT_ACCEPT_COMPLETE);
            obtainMessage.obj = networkRequest;
            obtainMessage.sendToTarget();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.android.internal.telephony.NetworkFactory
        public void releaseNetworkFor(@NonNull NetworkRequest networkRequest) {
            if (PhoneSwitcher.VDBG) {
                log("releaseNetworkFor " + networkRequest);
            }
            Message obtainMessage = this.mPhoneSwitcher.obtainMessage(104);
            obtainMessage.obj = networkRequest;
            obtainMessage.sendToTarget();
        }
    }

    private void onRequestNetwork(NetworkRequest networkRequest) {
        TelephonyNetworkRequest telephonyNetworkRequest = new TelephonyNetworkRequest(networkRequest, PhoneFactory.getDefaultPhone(), this.mFlags);
        if (!this.mNetworkRequestList.contains(telephonyNetworkRequest)) {
            this.mNetworkRequestList.add(telephonyNetworkRequest);
            onEvaluate(true, "netRequest");
        }
        ((IOplusDataManager) OplusTelephonyFactory.getInstance().getFeature(IOplusDataManager.DEFAULT, new Object[0])).onRequestNetwork(telephonyNetworkRequest);
    }

    private void onReleaseNetwork(NetworkRequest networkRequest) {
        TelephonyNetworkRequest telephonyNetworkRequest = new TelephonyNetworkRequest(networkRequest, PhoneFactory.getDefaultPhone(), this.mFlags);
        if (this.mNetworkRequestList.remove(telephonyNetworkRequest)) {
            onEvaluate(true, "netReleased");
            collectReleaseNetworkMetrics(networkRequest);
        }
        ((IOplusDataManager) OplusTelephonyFactory.getInstance().getFeature(IOplusDataManager.DEFAULT, new Object[0])).onReleaseNetwork(telephonyNetworkRequest);
    }

    private void registerDefaultNetworkChangeCallback(int i, int i2) {
        DefaultNetworkCallback defaultNetworkCallback = this.mDefaultNetworkCallback;
        defaultNetworkCallback.mExpectedSubId = i;
        defaultNetworkCallback.mSwitchReason = i2;
    }

    private void collectReleaseNetworkMetrics(NetworkRequest networkRequest) {
        if (this.mActiveModemCount <= 1 || !networkRequest.hasCapability(0)) {
            return;
        }
        TelephonyProto.TelephonyEvent.OnDemandDataSwitch onDemandDataSwitch = new TelephonyProto.TelephonyEvent.OnDemandDataSwitch();
        onDemandDataSwitch.apn = 2;
        onDemandDataSwitch.state = 2;
        TelephonyMetrics.getInstance().writeOnDemandDataSwitch(onDemandDataSwitch);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelPendingAutoDataSwitchValidation() {
        if (this.mValidator.isValidating()) {
            this.mValidator.stopValidation();
            removeMessages(110);
            removeMessages(TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_COMPANION_IFACE_IN_USE);
            this.mPendingSwitchSubId = -1;
            this.mPendingSwitchNeedValidation = false;
        }
    }

    private TelephonyManager getTm() {
        return (TelephonyManager) this.mContext.getSystemService("phone");
    }

    protected boolean onEvaluate(boolean z, String str) {
        int i = 0;
        if (!this.mIsSubInfoReady) {
            log("subscription info isn't initialized yet");
            return false;
        }
        IOplusPhoneSwitcher iOplusPhoneSwitcher = this.mOplusPhoneSwitcher;
        if (iOplusPhoneSwitcher == null || !iOplusPhoneSwitcher.canEvaluate()) {
            log("Not ready to evaluate");
            return false;
        }
        StringBuilder sb = new StringBuilder(str);
        boolean z2 = this.mHalCommandToUse != 2 && z;
        int defaultDataSubId = this.mSubscriptionManagerService.getDefaultDataSubId();
        if (defaultDataSubId != this.mPrimaryDataSubId) {
            sb.append(" mPrimaryDataSubId ");
            sb.append(this.mPrimaryDataSubId);
            sb.append("->");
            sb.append(defaultDataSubId);
            this.mPrimaryDataSubId = defaultDataSubId;
            this.mLastSwitchPreferredDataReason = 1;
            this.mOplusPhoneSwitcher.handlePrimaryDataSubChanged(defaultDataSubId);
        }
        boolean z3 = false;
        for (int i2 = 0; i2 < this.mActiveModemCount; i2++) {
            int subscriptionId = SubscriptionManager.getSubscriptionId(i2);
            if (SubscriptionManager.isValidSubscriptionId(subscriptionId)) {
                z3 = true;
            }
            if (subscriptionId != this.mPhoneSubscriptions[i2]) {
                sb.append(" phone[");
                sb.append(i2);
                sb.append("] ");
                sb.append(this.mPhoneSubscriptions[i2]);
                sb.append("->");
                sb.append(subscriptionId);
                int i3 = this.mAutoSelectedDataSubId;
                int[] iArr = this.mPhoneSubscriptions;
                if (i3 == iArr[i2]) {
                    this.mAutoSelectedDataSubId = KeepaliveStatus.INVALID_HANDLE;
                }
                iArr[i2] = subscriptionId;
                if (!this.mFlags.changeMethodOfObtainingImsRegistrationRadioTech() && SubscriptionManager.isValidSubscriptionId(subscriptionId)) {
                    registerForImsRadioTechChange(this.mContext, i2);
                }
                this.mAutoDataSwitchController.notifySubscriptionsMappingChanged();
                z2 = true;
            }
        }
        if (!z3) {
            transitionToEmergencyPhone();
        } else if (VDBG) {
            log("Found an active subscription");
        }
        int i4 = this.mPreferredDataPhoneId;
        int i5 = this.mPreferredDataSubId.get();
        if (z3) {
            updatePreferredDataPhoneId();
        }
        if (i4 != this.mPreferredDataPhoneId) {
            sb.append(" preferred data phoneId ");
            sb.append(i4);
            sb.append("->");
            sb.append(this.mPreferredDataPhoneId);
            z2 = true;
        } else if (i5 != this.mPreferredDataSubId.get()) {
            logl("SIM refresh, notify dds change");
            notifyPreferredDataSubIdChanged();
        }
        if (z2 || "EVENT_RADIO_ON".equals(str)) {
            log("evaluating due to " + sb.toString());
            OplusTelephonyFactory.getInstance();
            IOplusDataNetworkController iOplusDataNetworkController = (IOplusDataNetworkController) OplusTelephonyFactory.getFeatureFromCache(0, IOplusDataNetworkController.DEFAULT);
            if (this.mHalCommandToUse == 2 || iOplusDataNetworkController.isShareSlaveDevice()) {
                while (i < this.mActiveModemCount) {
                    this.mPhoneStates[i].active = true;
                    i++;
                }
                sendRilCommands(this.mPreferredDataPhoneId);
            } else {
                ArrayList arrayList = new ArrayList();
                if (this.mMaxDataAttachModemCount == this.mActiveModemCount) {
                    for (int i6 = 0; i6 < this.mMaxDataAttachModemCount; i6++) {
                        arrayList.add(Integer.valueOf(i6));
                    }
                } else {
                    int i7 = this.mPhoneIdInVoiceCall;
                    if (i7 != -1) {
                        arrayList.add(Integer.valueOf(i7));
                    }
                    if (arrayList.size() < this.mMaxDataAttachModemCount) {
                        Iterator<TelephonyNetworkRequest> it = this.mNetworkRequestList.iterator();
                        while (it.hasNext()) {
                            int phoneIdForRequest = phoneIdForRequest(it.next());
                            if (phoneIdForRequest != -1 && !arrayList.contains(Integer.valueOf(phoneIdForRequest))) {
                                arrayList.add(Integer.valueOf(phoneIdForRequest));
                                if (arrayList.size() >= this.mMaxDataAttachModemCount) {
                                    break;
                                }
                            }
                        }
                    }
                    if (arrayList.size() < this.mMaxDataAttachModemCount && !arrayList.contains(Integer.valueOf(this.mPreferredDataPhoneId)) && SubscriptionManager.isUsableSubIdValue(this.mPreferredDataPhoneId)) {
                        arrayList.add(Integer.valueOf(this.mPreferredDataPhoneId));
                    }
                }
                if (VDBG) {
                    log("mPrimaryDataSubId = " + this.mPrimaryDataSubId);
                    log("mAutoSelectedDataSubId = " + this.mAutoSelectedDataSubId);
                    for (int i8 = 0; i8 < this.mActiveModemCount; i8++) {
                        log(" phone[" + i8 + "] using sub[" + this.mPhoneSubscriptions[i8] + "]");
                    }
                    log(" newActivePhones:");
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        log("  " + ((Integer) it2.next()));
                    }
                }
                while (i < this.mActiveModemCount) {
                    if (!arrayList.contains(Integer.valueOf(i))) {
                        deactivate(i);
                    }
                    i++;
                }
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    activate(((Integer) it3.next()).intValue());
                }
            }
        }
        return z2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static class PhoneState {
        public volatile boolean active = false;
        public long lastRequested = 0;

        protected PhoneState() {
        }
    }

    protected void activate(int i) {
        switchPhone(i, true);
    }

    protected void deactivate(int i) {
        switchPhone(i, false);
    }

    private void switchPhone(int i, boolean z) {
        PhoneState phoneState = this.mPhoneStates[i];
        if (phoneState.active == z) {
            return;
        }
        phoneState.active = z;
        StringBuilder sb = new StringBuilder();
        sb.append(z ? "activate " : "deactivate ");
        sb.append(i);
        logl(sb.toString());
        phoneState.lastRequested = System.currentTimeMillis();
        sendRilCommands(i);
    }

    public void onRadioCapChanged(int i) {
        if (SubscriptionManager.isValidPhoneId(i)) {
            Message obtainMessage = obtainMessage(106);
            obtainMessage.arg1 = i;
            obtainMessage.sendToTarget();
        }
    }

    public void overrideDefaultDataForEmergency(int i, int i2, CompletableFuture<Boolean> completableFuture) {
        if (SubscriptionManager.isValidPhoneId(i)) {
            Message obtainMessage = obtainMessage(TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_EMM_ACCESS_BARRED);
            EmergencyOverrideRequest emergencyOverrideRequest = new EmergencyOverrideRequest();
            emergencyOverrideRequest.mPhoneId = i;
            emergencyOverrideRequest.mGnssOverrideTimeMs = i2 * 1000;
            emergencyOverrideRequest.mOverrideCompleteFuture = completableFuture;
            obtainMessage.obj = emergencyOverrideRequest;
            obtainMessage.sendToTarget();
        }
    }

    protected void sendRilCommands(int i) {
        if (!SubscriptionManager.isValidPhoneId(i)) {
            logl("sendRilCommands: skip dds switch due to invalid phoneId=" + i);
            return;
        }
        IOplusPhoneSwitcher iOplusPhoneSwitcher = this.mOplusPhoneSwitcher;
        if (iOplusPhoneSwitcher == null || !iOplusPhoneSwitcher.canSendRilCommands()) {
            log("Not ready to sendRilCommands");
            return;
        }
        Message obtain = Message.obtain(this, TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_APN_TYPE_CONFLICT, Integer.valueOf(i));
        OplusTelephonyFactory.getInstance();
        if (((IOplusDataNetworkController) OplusTelephonyFactory.getFeatureFromCache(0, IOplusDataNetworkController.DEFAULT)).isShareSlaveDevice()) {
            obtain.obj = new AsyncResult(Integer.valueOf(i), (Object) null, (Throwable) null);
            obtain.sendToTarget();
            log("virtual device ignore set preferred data modem");
            return;
        }
        int i2 = this.mHalCommandToUse;
        if (i2 == 1 || i2 == 0) {
            if (this.mActiveModemCount > 1) {
                PhoneFactory.getPhone(i).mCi.setDataAllowed(isPhoneActive(i), obtain);
            }
        } else if (i == this.mPreferredDataPhoneId) {
            logl("sendRilCommands: setPreferredDataModem - phoneId: " + i);
            this.mRadioConfig.setPreferredDataModem(this.mPreferredDataPhoneId, obtain);
        }
        this.mOplusPhoneSwitcher.sendRilCommandsExt(i, this.mHalCommandToUse == 2);
    }

    private int phoneIdForRequest(TelephonyNetworkRequest telephonyNetworkRequest) {
        NetworkRequest nativeNetworkRequest = telephonyNetworkRequest.getNativeNetworkRequest();
        int subIdFromNetworkSpecifier = getSubIdFromNetworkSpecifier(nativeNetworkRequest.getNetworkSpecifier());
        if (subIdFromNetworkSpecifier == Integer.MAX_VALUE) {
            return this.mPreferredDataPhoneId;
        }
        if (subIdFromNetworkSpecifier == -1) {
            return -1;
        }
        int i = this.mPreferredDataPhoneId;
        int i2 = (i < 0 || i >= this.mActiveModemCount) ? -1 : this.mPhoneSubscriptions[i];
        if (nativeNetworkRequest.hasCapability(12) && nativeNetworkRequest.hasCapability(13) && subIdFromNetworkSpecifier != i2 && subIdFromNetworkSpecifier != this.mValidator.getSubIdInValidation() && this.mOplusPhoneSwitcher.isNonDdsInternetNotAllowed(nativeNetworkRequest)) {
            return -1;
        }
        for (int i3 = 0; i3 < this.mActiveModemCount; i3++) {
            if (this.mPhoneSubscriptions[i3] == subIdFromNetworkSpecifier) {
                return i3;
            }
        }
        return -1;
    }

    protected int getSubIdFromNetworkSpecifier(NetworkSpecifier networkSpecifier) {
        if (networkSpecifier == null) {
            return KeepaliveStatus.INVALID_HANDLE;
        }
        if (networkSpecifier instanceof TelephonyNetworkSpecifier) {
            return ((TelephonyNetworkSpecifier) networkSpecifier).getSubscriptionId();
        }
        return -1;
    }

    private boolean isActiveSubId(int i) {
        SubscriptionInfoInternal subscriptionInfoInternal = this.mSubscriptionManagerService.getSubscriptionInfoInternal(i);
        return subscriptionInfoInternal != null && subscriptionInfoInternal.isActive();
    }

    protected void updatePreferredDataPhoneId() {
        EmergencyOverrideRequest emergencyOverrideRequest = this.mEmergencyOverride;
        if (emergencyOverrideRequest != null && findPhoneById(emergencyOverrideRequest.mPhoneId) != null) {
            logl("updatePreferredDataPhoneId: preferred data overridden for emergency. phoneId = " + this.mEmergencyOverride.mPhoneId);
            this.mPreferredDataPhoneId = this.mEmergencyOverride.mPhoneId;
            this.mLastSwitchPreferredDataReason = 0;
        } else if (isAnyVoiceCallActiveOnDevice()) {
            int i = this.mImsRegTechProvider.get(this.mContext, this.mPhoneIdInVoiceCall);
            if (i != 1 && i != 2) {
                if (this.mOplusPhoneSwitcher.hasSmartDdsSwitchInCallFeature() && this.mOplusPhoneSwitcher.isSmartDdsSwitchInCallStrategyActive()) {
                    int preferDdsSwitchPhoneId = ((IOplusDataManager) OplusTelephonyFactory.getInstance().getFeature(IOplusDataManager.DEFAULT, new Object[0])).getPreferDdsSwitchPhoneId();
                    if (preferDdsSwitchPhoneId != -1) {
                        this.mPreferredDataPhoneId = preferDdsSwitchPhoneId;
                    }
                } else {
                    this.mPreferredDataPhoneId = shouldSwitchDataDueToInCall() ? this.mPhoneIdInVoiceCall : getFallbackDataPhoneIdForInternetRequests();
                    if (this.mOplusPhoneSwitcher.hasSmartDdsSwitchInCallFeature()) {
                        int i2 = this.mPreferredDataPhoneId;
                        if (i2 == this.mPhoneIdInVoiceCall && i2 != this.mSubscriptionManagerService.getPhoneId(this.mPrimaryDataSubId)) {
                            this.mOplusPhoneSwitcher.setTempDdsSwitchStrategy();
                        } else {
                            this.mOplusPhoneSwitcher.releaseTempDdsSwitchStrategy();
                        }
                    }
                }
            } else {
                OplusTelephonyFactory.getInstance();
                IOplusDataNetworkController iOplusDataNetworkController = (IOplusDataNetworkController) OplusTelephonyFactory.getFeatureFromCache(0, IOplusDataNetworkController.DEFAULT);
                if (iOplusDataNetworkController != null) {
                    iOplusDataNetworkController.recordViceCallError(2);
                }
                logl("IMS call on cross-SIM, skip switching data to phone " + this.mPhoneIdInVoiceCall);
            }
        } else {
            if (this.mOplusPhoneSwitcher.hasSmartDdsSwitchInCallFeature()) {
                this.mOplusPhoneSwitcher.releaseTempDdsSwitchStrategy();
            }
            IOplusDataManager iOplusDataManager = (IOplusDataManager) OplusTelephonyFactory.getInstance().getFeature(IOplusDataManager.DEFAULT, new Object[0]);
            if (iOplusDataManager != null) {
                int preferDdsSwitchPhoneId2 = iOplusDataManager.getPreferDdsSwitchPhoneId();
                this.mPreferredDataPhoneId = preferDdsSwitchPhoneId2;
                if (SubscriptionManager.isValidPhoneId(preferDdsSwitchPhoneId2)) {
                    this.mPreferredDataSubId.set(this.mSubscriptionManagerService.getSubId(this.mPreferredDataPhoneId));
                    return;
                }
            }
            this.mPreferredDataPhoneId = getFallbackDataPhoneIdForInternetRequests();
        }
        this.mPreferredDataSubId.set(SubscriptionManager.getSubscriptionId(this.mPreferredDataPhoneId));
    }

    private int getFallbackDataPhoneIdForInternetRequests() {
        int preferDdsSwitchPhoneId = ((IOplusDataManager) OplusTelephonyFactory.getInstance().getFeature(IOplusDataManager.DEFAULT, new Object[0])).getPreferDdsSwitchPhoneId();
        if (SubscriptionManager.isValidPhoneId(preferDdsSwitchPhoneId)) {
            return preferDdsSwitchPhoneId;
        }
        int i = isActiveSubId(this.mAutoSelectedDataSubId) ? this.mAutoSelectedDataSubId : this.mPrimaryDataSubId;
        if (!SubscriptionManager.isUsableSubIdValue(i)) {
            return -1;
        }
        for (int i2 = 0; i2 < this.mActiveModemCount; i2++) {
            if (this.mPhoneSubscriptions[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    private boolean shouldSwitchDataDueToInCall() {
        Phone findPhoneById = findPhoneById(this.mPhoneIdInVoiceCall);
        Phone phoneBySubId = getPhoneBySubId(this.mPrimaryDataSubId);
        IOplusPhoneSwitcher iOplusPhoneSwitcher = this.mOplusPhoneSwitcher;
        return phoneBySubId != null && phoneBySubId.isUserDataEnabled() && findPhoneById != null && findPhoneById.getDataSettingsManager().isDataEnabled() && (iOplusPhoneSwitcher != null ? iOplusPhoneSwitcher.oplusCheckIsSwitchAvailable(this.mPhoneIdInVoiceCall) : true);
    }

    protected void transitionToEmergencyPhone() {
        if (this.mActiveModemCount <= 0) {
            logl("No phones: unable to reset preferred phone for emergency");
            return;
        }
        if (this.mPreferredDataPhoneId != 0) {
            logl("No active subscriptions: resetting preferred phone to 0 for emergency");
            this.mPreferredDataPhoneId = 0;
        }
        if (this.mPreferredDataSubId.get() != -1) {
            this.mPreferredDataSubId.set(-1);
            notifyPreferredDataSubIdChanged();
        }
    }

    private Phone getPhoneBySubId(int i) {
        return findPhoneById(this.mSubscriptionManagerService.getPhoneId(i));
    }

    private Phone findPhoneById(int i) {
        if (SubscriptionManager.isValidPhoneId(i)) {
            return PhoneFactory.getPhone(i);
        }
        return null;
    }

    public synchronized boolean shouldApplyNetworkRequest(TelephonyNetworkRequest telephonyNetworkRequest, int i) {
        try {
            if (!SubscriptionManager.isValidPhoneId(i)) {
                return false;
            }
            int subscriptionId = SubscriptionManager.getSubscriptionId(i);
            if (isPhoneActive(i) && (subscriptionId != -1 || isEmergencyNetworkRequest(telephonyNetworkRequest))) {
                int subIdFromNetworkSpecifier = getSubIdFromNetworkSpecifier(telephonyNetworkRequest.getNativeNetworkRequest().getNetworkSpecifier());
                if (isAnyVoiceCallActiveOnDevice() && isEmergencyNetworkRequest(telephonyNetworkRequest) && (subIdFromNetworkSpecifier == Integer.MAX_VALUE || subIdFromNetworkSpecifier == -1)) {
                    return i == this.mPhoneIdInVoiceCall;
                }
                return i == phoneIdForRequest(telephonyNetworkRequest);
            }
            return false;
        } finally {
        }
    }

    boolean isEmergencyNetworkRequest(TelephonyNetworkRequest telephonyNetworkRequest) {
        return telephonyNetworkRequest.hasCapability(10);
    }

    @VisibleForTesting
    protected boolean isPhoneActive(int i) {
        if (i >= this.mActiveModemCount) {
            return false;
        }
        return this.mPhoneStates[i].active;
    }

    public void registerForActivePhoneSwitch(Handler handler, int i, Object obj) {
        Registrant registrant = new Registrant(handler, i, obj);
        this.mActivePhoneRegistrants.add(registrant);
        registrant.notifyRegistrant();
    }

    public void unregisterForActivePhoneSwitch(Handler handler) {
        this.mActivePhoneRegistrants.remove(handler);
    }

    private void setOpportunisticDataSubscription(int i, boolean z, ISetOpportunisticDataCallback iSetOpportunisticDataCallback) {
        validate(i, z, 3, iSetOpportunisticDataCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void validate(int i, boolean z, int i2, @Nullable ISetOpportunisticDataCallback iSetOpportunisticDataCallback) {
        int i3 = i == Integer.MAX_VALUE ? this.mPrimaryDataSubId : i;
        logl("Validate subId " + i + " due to " + switchReasonToString(i2) + " needValidation=" + z + " subIdToValidate=" + i3 + " mAutoSelectedDataSubId=" + this.mAutoSelectedDataSubId + " mPreferredDataSubId=" + this.mPreferredDataSubId.get());
        if (!isActiveSubId(i3)) {
            logl("Can't switch data to inactive subId " + i3);
            if (i == Integer.MAX_VALUE) {
                this.mAutoSelectedDataSubId = KeepaliveStatus.INVALID_HANDLE;
                sendSetOpptCallbackHelper(iSetOpportunisticDataCallback, 0);
                return;
            } else {
                sendSetOpptCallbackHelper(iSetOpportunisticDataCallback, 2);
                return;
            }
        }
        if (this.mValidator.isValidating()) {
            this.mValidator.stopValidation();
            sendSetOpptCallbackHelper(this.mSetOpptSubCallback, 1);
            this.mSetOpptSubCallback = null;
        }
        removeMessages(110);
        removeMessages(TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_COMPANION_IFACE_IN_USE);
        this.mPendingSwitchSubId = -1;
        if (i3 == this.mPreferredDataSubId.get()) {
            if (i == Integer.MAX_VALUE) {
                this.mAutoSelectedDataSubId = KeepaliveStatus.INVALID_HANDLE;
            }
            sendSetOpptCallbackHelper(iSetOpportunisticDataCallback, 0);
            return;
        }
        this.mLastSwitchPreferredDataReason = i2;
        logDataSwitchEvent(i3, 1, i2);
        registerDefaultNetworkChangeCallback(i3, i2);
        if (!this.mValidator.isValidationFeatureSupported()) {
            setAutoSelectedDataSubIdInternal(i);
            sendSetOpptCallbackHelper(iSetOpportunisticDataCallback, 0);
        } else {
            this.mPendingSwitchSubId = i3;
            this.mPendingSwitchNeedValidation = z;
            this.mSetOpptSubCallback = iSetOpportunisticDataCallback;
            this.mValidator.validate(i3, getValidationTimeout(i3, z), false, this.mValidationCallback);
        }
    }

    private long getValidationTimeout(int i, boolean z) {
        CarrierConfigManager carrierConfigManager;
        PersistableBundle configForSubId;
        if (!z || (carrierConfigManager = (CarrierConfigManager) this.mContext.getSystemService("carrier_config")) == null || (configForSubId = carrierConfigManager.getConfigForSubId(i)) == null) {
            return 2000L;
        }
        return configForSubId.getLong("data_switch_validation_timeout_long");
    }

    private void sendSetOpptCallbackHelper(ISetOpportunisticDataCallback iSetOpportunisticDataCallback, int i) {
        if (iSetOpportunisticDataCallback == null) {
            return;
        }
        try {
            iSetOpportunisticDataCallback.onComplete(i);
        } catch (RemoteException e) {
            logl("RemoteException " + e);
        }
    }

    private void setAutoSelectedDataSubIdInternal(int i) {
        if (this.mAutoSelectedDataSubId != i) {
            this.mAutoSelectedDataSubId = i;
            onEvaluate(false, switchReasonToString(this.mLastSwitchPreferredDataReason));
        }
    }

    private void confirmSwitch(int i, boolean z) {
        int i2;
        StringBuilder sb = new StringBuilder();
        sb.append("confirmSwitch: subId ");
        sb.append(i);
        sb.append(z ? " confirmed." : " cancelled.");
        logl(sb.toString());
        if (!isActiveSubId(i)) {
            logl("confirmSwitch: subId " + i + " is no longer active");
            i2 = 2;
        } else if (!z) {
            if (this.mLastSwitchPreferredDataReason == 4) {
                this.mAutoDataSwitchController.evaluateRetryOnValidationFailed();
            }
            i2 = 1;
        } else {
            if (i == this.mPrimaryDataSubId) {
                setAutoSelectedDataSubIdInternal(KeepaliveStatus.INVALID_HANDLE);
            } else {
                setAutoSelectedDataSubIdInternal(i);
            }
            this.mAutoDataSwitchController.resetFailedCount();
            i2 = 0;
        }
        sendSetOpptCallbackHelper(this.mSetOpptSubCallback, i2);
        this.mSetOpptSubCallback = null;
        this.mPendingSwitchSubId = -1;
    }

    private void onNetworkAvailable(int i, Network network) {
        log("onNetworkAvailable: on subId " + i);
        int i2 = this.mPendingSwitchSubId;
        if (i2 == -1 || i2 != i || this.mPendingSwitchNeedValidation) {
            return;
        }
        confirmSwitch(i, true);
    }

    private void onValidationDone(int i, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("onValidationDone: ");
        sb.append(z ? "passed" : "failed");
        sb.append(" on subId ");
        sb.append(i);
        logl(sb.toString());
        int i2 = this.mPendingSwitchSubId;
        if (i2 == -1 || i2 != i) {
            return;
        }
        confirmSwitch(i, z || !this.mPendingSwitchNeedValidation);
    }

    public void trySetOpportunisticDataSubscription(int i, boolean z, ISetOpportunisticDataCallback iSetOpportunisticDataCallback) {
        StringBuilder sb = new StringBuilder();
        sb.append("Try set opportunistic data subscription to subId ");
        sb.append(i);
        sb.append(z ? " with " : " without ");
        sb.append("validation");
        logl(sb.toString());
        obtainMessage(107, i, z ? 1 : 0, iSetOpportunisticDataCallback).sendToTarget();
    }

    public void notifySubInfoReady() {
        obtainMessage(TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_INVALID_PCSCF_OR_DNS_ADDRESS).sendToTarget();
    }

    protected boolean isPhoneInVoiceCall(Phone phone) {
        if (phone == null) {
            return false;
        }
        return ((phone.getBackgroundCall().isIdle() || phone.getBackgroundCall().getState() == Call.State.DIALING) && (phone.getForegroundCall().isIdle() || phone.getForegroundCall().getState() == Call.State.DIALING)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateHalCommandToUse() {
        this.mHalCommandToUse = this.mRadioConfig.isSetPreferredDataCommandSupported() ? 2 : 1;
        if (Build.isMtkPlatform()) {
            this.mHalCommandToUse = 2;
        }
    }

    public int getPreferredDataPhoneId() {
        return this.mPreferredDataPhoneId;
    }

    protected void logl(String str) {
        log(str);
        this.mLocalLog.log(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void log(@NonNull String str) {
        Rlog.d("PhoneSwitcher", str);
    }

    private void loge(@NonNull String str) {
        Rlog.e("PhoneSwitcher", str);
    }

    @NonNull
    private static String switchReasonToString(int i) {
        if (i == 0) {
            return "UNKNOWN";
        }
        if (i == 1) {
            return "MANUAL";
        }
        if (i == 2) {
            return "IN_CALL";
        }
        if (i == 3) {
            return "CBRS";
        }
        if (i == 4) {
            return "AUTO";
        }
        return "UNKNOWN(" + i + ")";
    }

    @NonNull
    private static String switchStateToString(int i) {
        if (i == 0) {
            return "UNKNOWN";
        }
        if (i == 1) {
            return "START";
        }
        if (i == 2) {
            return "END";
        }
        return "UNKNOWN(" + i + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logDataSwitchEvent(int i, int i2, int i3) {
        logl("Data switch state=" + switchStateToString(i2) + " due to reason=" + switchReasonToString(i3) + " on subId " + i);
        TelephonyProto.TelephonyEvent.DataSwitch dataSwitch = new TelephonyProto.TelephonyEvent.DataSwitch();
        dataSwitch.state = i2;
        dataSwitch.reason = i3;
        TelephonyMetrics.getInstance().writeDataSwitch(i, dataSwitch);
    }

    protected void notifyPreferredDataSubIdChanged() {
        IOplusSubscriptionManagerService iOplusSubscriptionManagerService = (IOplusSubscriptionManagerService) OplusTelephonyFactory.getInstance().getFeature(IOplusSubscriptionManagerService.DEFAULT, new Object[0]);
        if (iOplusSubscriptionManagerService != null && iOplusSubscriptionManagerService.isNeedIgnoreReEnableSubinfo()) {
            logl("notifyPreferredDataSubIdChanged, ignore");
            return;
        }
        TelephonyRegistryManager telephonyRegistryManager = (TelephonyRegistryManager) this.mContext.getSystemService("telephony_registry");
        logl("notifyPreferredDataSubIdChanged to " + this.mPreferredDataSubId.get());
        telephonyRegistryManager.notifyActiveDataSubIdChanged(this.mPreferredDataSubId.get());
        Intent intent = new Intent("org.codeaurora.intent.action.ACTION_DDS_SWITCH_DONE");
        intent.putExtra("subscription", this.mPreferredDataSubId.get());
        intent.addFlags(AsyncService.CMD_ASYNC_SERVICE_DESTROY);
        log("Broadcast dds switch done intent on " + this.mPreferredDataSubId.get());
        this.mContext.sendBroadcast(intent);
    }

    public int getActiveDataSubId() {
        return this.mPreferredDataSubId.get();
    }

    public int getAutoSelectedDataSubId() {
        return this.mAutoSelectedDataSubId;
    }

    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter, "  ");
        indentingPrintWriter.println("PhoneSwitcher:");
        indentingPrintWriter.increaseIndent();
        Calendar calendar = Calendar.getInstance();
        for (int i = 0; i < this.mActiveModemCount; i++) {
            PhoneState phoneState = this.mPhoneStates[i];
            calendar.setTimeInMillis(phoneState.lastRequested);
            StringBuilder sb = new StringBuilder();
            sb.append("PhoneId(");
            sb.append(i);
            sb.append(") active=");
            sb.append(phoneState.active);
            sb.append(", lastRequest=");
            sb.append(phoneState.lastRequested == 0 ? "never" : String.format("%tm-%td %tH:%tM:%tS.%tL", calendar, calendar, calendar, calendar, calendar, calendar));
            indentingPrintWriter.println(sb.toString());
        }
        indentingPrintWriter.println("mPreferredDataPhoneId=" + this.mPreferredDataPhoneId);
        indentingPrintWriter.println("mPreferredDataSubId=" + this.mPreferredDataSubId.get());
        indentingPrintWriter.println("DefaultDataSubId=" + this.mSubscriptionManagerService.getDefaultDataSubId());
        StringBuilder sb2 = new StringBuilder();
        sb2.append("DefaultDataPhoneId=");
        SubscriptionManagerService subscriptionManagerService = this.mSubscriptionManagerService;
        sb2.append(subscriptionManagerService.getPhoneId(subscriptionManagerService.getDefaultDataSubId()));
        indentingPrintWriter.println(sb2.toString());
        indentingPrintWriter.println("mPrimaryDataSubId=" + this.mPrimaryDataSubId);
        indentingPrintWriter.println("mAutoSelectedDataSubId=" + this.mAutoSelectedDataSubId);
        indentingPrintWriter.println("mIsRegisteredForImsRadioTechChange=" + this.mIsRegisteredForImsRadioTechChange);
        indentingPrintWriter.println("mPendingSwitchNeedValidation=" + this.mPendingSwitchNeedValidation);
        indentingPrintWriter.println("mMaxDataAttachModemCount=" + this.mMaxDataAttachModemCount);
        indentingPrintWriter.println("mActiveModemCount=" + this.mActiveModemCount);
        indentingPrintWriter.println("mPhoneIdInVoiceCall=" + this.mPhoneIdInVoiceCall);
        indentingPrintWriter.println("mCurrentDdsSwitchFailure=" + this.mCurrentDdsSwitchFailure);
        indentingPrintWriter.println("mLastSwitchPreferredDataReason=" + switchReasonToString(this.mLastSwitchPreferredDataReason));
        indentingPrintWriter.println("Local logs:");
        indentingPrintWriter.increaseIndent();
        this.mLocalLog.dump(fileDescriptor, indentingPrintWriter, strArr);
        indentingPrintWriter.decreaseIndent();
        this.mAutoDataSwitchController.dump(fileDescriptor, indentingPrintWriter, strArr);
        indentingPrintWriter.decreaseIndent();
    }

    private boolean isAnyVoiceCallActiveOnDevice() {
        boolean z = this.mPhoneIdInVoiceCall != -1;
        if (VDBG) {
            log("isAnyVoiceCallActiveOnDevice: " + z);
        }
        return z;
    }

    private void onDdsSwitchResponse(AsyncResult asyncResult) {
        boolean z = asyncResult != null && asyncResult.exception == null;
        int intValue = asyncResult != null ? ((Integer) asyncResult.userObj).intValue() : -1;
        boolean isValidPhoneId = SubscriptionManager.isValidPhoneId(intValue);
        if (!isValidPhoneId) {
            log("onDdsSwitchResponse: invalid phoneid=" + intValue);
        }
        if (this.mEmergencyOverride != null) {
            logl("Emergency override result sent = " + z);
            this.mEmergencyOverride.sendOverrideCompleteCallbackResultAndClear(z);
        } else if (!z) {
            logl("onDdsSwitchResponse: DDS switch failed. with exception " + asyncResult.exception);
            if (isAnyVoiceCallActiveOnDevice()) {
                logl("isAnyVoiceCallActiveOnDevice");
                OplusTelephonyFactory.getInstance();
                IOplusDataNetworkController iOplusDataNetworkController = (IOplusDataNetworkController) OplusTelephonyFactory.getFeatureFromCache(0, IOplusDataNetworkController.DEFAULT);
                if (iOplusDataNetworkController != null) {
                    iOplusDataNetworkController.recordViceCallError(3);
                }
            }
            Throwable th = asyncResult.exception;
            if (th instanceof CommandException) {
                CommandException.Error commandError = ((CommandException) th).getCommandError();
                if (isValidPhoneId) {
                    this.mCurrentDdsSwitchFailure.get(intValue).add(commandError);
                }
                if (commandError == CommandException.Error.OP_NOT_ALLOWED_DURING_VOICE_CALL) {
                    logl("onDdsSwitchResponse: Wait for call end indication");
                    return;
                } else if (commandError == CommandException.Error.INVALID_SIM_STATE) {
                    logl("onDdsSwitchResponse: Wait for SIM to get READY");
                    return;
                }
            }
            if (!isMockModemServiceConnected()) {
                if (isValidPhoneId) {
                    logl("onDdsSwitchResponse: Scheduling DDS switch retry");
                    sendMessageDelayed(Message.obtain(this, TelephonyProto.TelephonyEvent.RilSetupDataCallResponse.RilDataCallFailCause.PDP_FAIL_INVALID_PCSCF_ADDR, Integer.valueOf(intValue)), 5000L);
                    return;
                }
                return;
            }
            log("MockModem used, consider as success!!");
        }
        if (z) {
            logl("onDdsSwitchResponse: DDS switch success on phoneId = " + intValue);
            this.mAutoDataSwitchController.displayAutoDataSwitchNotification(intValue, this.mLastSwitchPreferredDataReason == 4);
        }
        if (isValidPhoneId) {
            this.mCurrentDdsSwitchFailure.get(intValue).clear();
        }
        this.mActivePhoneRegistrants.notifyRegistrants();
        notifyPreferredDataSubIdChanged();
        ((IOplusDataManager) OplusTelephonyFactory.getInstance().getFeature(IOplusDataManager.DEFAULT, new Object[0])).updateImsDataCallState();
        this.mOplusPhoneSwitcher.onDdsSwitchResponseExt();
    }

    private boolean isPhoneIdValidForRetry(int i) {
        SubscriptionManagerService subscriptionManagerService = this.mSubscriptionManagerService;
        int phoneId = subscriptionManagerService.getPhoneId(subscriptionManagerService.getDefaultDataSubId());
        if (phoneId != -1 && phoneId == i) {
            return true;
        }
        if (this.mNetworkRequestList.isEmpty()) {
            return false;
        }
        Iterator<TelephonyNetworkRequest> it = this.mNetworkRequestList.iterator();
        while (it.hasNext()) {
            if (phoneIdForRequest(it.next()) == i) {
                return true;
            }
        }
        return false;
    }

    private boolean isInCall(Phone phone) {
        return (phone == null || phone.getState() == PhoneConstants.State.IDLE) ? false : true;
    }

    private boolean isNddsPhoneIdle() {
        for (Phone phone : PhoneFactory.getPhones()) {
            if (phone != null && phone.getSubId() != this.mPrimaryDataSubId && (!isInCall(phone) || !isInCall(phone.getImsPhone()))) {
                return true;
            }
        }
        return false;
    }

    public IPhoneSwitcherWrapper getWrapper() {
        return this.mWrapper;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class PhoneSwitcherWrapper implements IPhoneSwitcherWrapper {
        public PhoneSwitcherWrapper() {
        }

        @Override // com.android.internal.telephony.data.IPhoneSwitcherWrapper
        public DataNetworkController.NetworkRequestList getNetworkRequestList() {
            return PhoneSwitcher.this.mNetworkRequestList;
        }

        @Override // com.android.internal.telephony.data.IPhoneSwitcherWrapper
        public boolean isImsOnOriginalNetwork(Phone phone) {
            return PhoneSwitcher.this.isImsOnOriginalNetwork(phone);
        }

        @Override // com.android.internal.telephony.data.IPhoneSwitcherWrapper
        public void evaluateIfDataSwitchIsNeeded(final String str) {
            PhoneSwitcher.this.post(new Runnable() { // from class: com.android.internal.telephony.data.PhoneSwitcher.PhoneSwitcherWrapper.1
                @Override // java.lang.Runnable
                public void run() {
                    PhoneSwitcher.this.log("EVENT_CALL_EVALUATE: " + str);
                    PhoneSwitcher.this.onEvaluate(false, str);
                }
            });
        }

        @Override // com.android.internal.telephony.data.IPhoneSwitcherWrapper
        public int getPhoneIdInVoiceCall() {
            return PhoneSwitcher.this.mPhoneIdInVoiceCall;
        }

        @Override // com.android.internal.telephony.data.IPhoneSwitcherWrapper
        public void updateMaxDataAllowed(int i) {
            PhoneSwitcher.this.mMaxDataAttachModemCount = i;
        }

        @Override // com.android.internal.telephony.data.IPhoneSwitcherWrapper
        public int getPrimaryDataPhoneId() {
            if (SubscriptionManager.isValidSubscriptionId(PhoneSwitcher.this.mPrimaryDataSubId)) {
                return PhoneSwitcher.this.mSubscriptionManagerService.getPhoneId(PhoneSwitcher.this.mPrimaryDataSubId);
            }
            return -1;
        }

        @Override // com.android.internal.telephony.data.IPhoneSwitcherWrapper
        public boolean isHalCommandReady() {
            return PhoneSwitcher.this.mHalCommandToUse != 0;
        }

        @Override // com.android.internal.telephony.data.IPhoneSwitcherWrapper
        public void updateHalCommandWhenNotReady() {
            PhoneSwitcher.this.updateHalCommandToUse();
        }

        @Override // com.android.internal.telephony.data.IPhoneSwitcherWrapper
        public boolean hasEmergencyOverrideReq() {
            return PhoneSwitcher.this.mEmergencyOverride != null;
        }

        @Override // com.android.internal.telephony.data.IPhoneSwitcherWrapper
        public int getPrimaryDataSubId() {
            return PhoneSwitcher.this.mPrimaryDataSubId;
        }

        @Override // com.android.internal.telephony.data.IPhoneSwitcherWrapper
        public void onDdsSwitchRecommendation(final int i) {
            PhoneSwitcher.this.post(new Runnable() { // from class: com.android.internal.telephony.data.PhoneSwitcher$PhoneSwitcherWrapper$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    PhoneSwitcher.PhoneSwitcherWrapper.this.lambda$onDdsSwitchRecommendation$0(i);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDdsSwitchRecommendation$0(int i) {
            if (getPrimaryDataPhoneId() == i) {
                PhoneSwitcher phoneSwitcher = PhoneSwitcher.this;
                phoneSwitcher.mPhoneIdInVoiceCall = -1;
                if (phoneSwitcher.mEmergencyOverride != null) {
                    PhoneSwitcher.this.log("Precise call state simulates");
                    PhoneSwitcher phoneSwitcher2 = PhoneSwitcher.this;
                    phoneSwitcher2.sendMessage(phoneSwitcher2.obtainMessage(109));
                }
            } else {
                PhoneSwitcher.this.mPhoneIdInVoiceCall = i;
            }
            PhoneSwitcher.this.onEvaluate(false, "recommendation");
        }

        @Override // com.android.internal.telephony.data.IPhoneSwitcherWrapper
        public void onDdsSwitchCriteriaChange(final int i, final boolean z) {
            PhoneSwitcher.this.post(new Runnable() { // from class: com.android.internal.telephony.data.PhoneSwitcher$PhoneSwitcherWrapper$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    PhoneSwitcher.PhoneSwitcherWrapper.this.lambda$onDdsSwitchCriteriaChange$1(i, z);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDdsSwitchCriteriaChange$1(int i, boolean z) {
            if (PhoneFactory.getPhone(i) != null) {
                PhoneSwitcher.this.log("Enable telephony temp DDS " + z + " on slot " + i);
                if (PhoneSwitcher.this.mOplusPhoneSwitcher != null) {
                    PhoneSwitcher.this.mOplusPhoneSwitcher.setTelephonyTempDdsSwitch(z, i);
                }
            }
        }

        @Override // com.android.internal.telephony.data.IPhoneSwitcherWrapper
        public void preciseCallStateChanged() {
            PhoneSwitcher.this.sendEmptyMessage(109);
        }

        @Override // com.android.internal.telephony.data.IPhoneSwitcherWrapper
        public void cancelPendingAutoDataSwitch() {
            PhoneSwitcher.this.cancelPendingAutoDataSwitchValidation();
        }

        @Override // com.android.internal.telephony.data.IPhoneSwitcherWrapper
        public void resetAndEvaluateAutoDataSwitch() {
            PhoneSwitcher.this.mAutoSelectedDataSubId = KeepaliveStatus.INVALID_HANDLE;
            PhoneSwitcher.this.mAutoDataSwitchController.evaluateAutoDataSwitch(5);
        }
    }

    private void registerDualPsNetworkCallback() {
        if (((IOplusDataManager) OplusTelephonyFactory.getInstance().getFeature(IOplusDataManager.DEFAULT, new Object[0])).hasDualPsFeature()) {
            this.mConnectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(0).addCapability(12).build(), new DualPsCallback());
        }
    }

    private void dualPsIssueHandle() {
        log("dualPsIssueHandle");
        this.dualPsAvailable = false;
        sendMessageDelayed(obtainMessage(EVENT_DUAL_PS_AVAILABLE_CHECK), 2000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class DualPsCallback extends ConnectivityManager.NetworkCallback {
        IOplusDataManager manager;

        private DualPsCallback() {
            this.manager = (IOplusDataManager) OplusTelephonyFactory.getInstance().getFeature(IOplusDataManager.DEFAULT, new Object[0]);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            PhoneSwitcher.this.log("DualPsCallback onLost..networkId=");
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onUnavailable() {
            super.onUnavailable();
            PhoneSwitcher.this.log("DualPsCallback onUnavailable..");
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            PhoneSwitcher.this.log("DualPsCallback onAvailable");
            if (this.manager.isPrimaryCellularNetwork(network) == 1) {
                PhoneSwitcher.this.log("DualPsCallback isPrimaryCellular");
                PhoneSwitcher.this.dualPsAvailable = true;
                PhoneSwitcher.this.dualPsTag = true;
                PhoneSwitcher.this.obtainMessage(101).sendToTarget();
            }
        }
    }

    private boolean dataRatHasLteRadioOnNewPrimaryCard() {
        if (this.mSubscriptionManagerService == null) {
            return true;
        }
        for (int i = 0; i < this.mActiveModemCount; i++) {
            try {
                int subId = this.mSubscriptionManagerService.getSubId(i);
                if (subId == this.mSubscriptionManagerService.getDefaultDataSubId() && getRilDataRadioTechnology(this.mContext, subId) == 14) {
                    return true;
                }
            } catch (Exception e) {
                log("getRilDataRadioTechnology failed!" + e.getMessage());
                return true;
            }
        }
        return false;
    }

    private int getRilDataRadioTechnology(Context context, int i) {
        try {
            ServiceState serviceStateForSubscriber = ((TelephonyManager) context.getSystemService("phone")).getServiceStateForSubscriber(i);
            if (serviceStateForSubscriber == null) {
                log("getRilDataRadioTechnology ServiceState is null");
                return -1;
            }
            return serviceStateForSubscriber.getRilDataRadioTechnology();
        } catch (Exception e) {
            log("getRilDataRadioTechnology failed!" + e.getMessage());
            return -1;
        }
    }

    private boolean isMockModemServiceConnected() {
        String modemService;
        Phone defaultPhone = PhoneFactory.getDefaultPhone();
        return (defaultPhone == null || (modemService = defaultPhone.mCi.getModemService()) == null || modemService.equals("default")) ? false : true;
    }
}
