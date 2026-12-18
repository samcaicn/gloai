package com.android.internal.telephony;

import android.R;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.app.ActivityManager;
import android.compat.annotation.UnsupportedAppUsage;
import android.content.BroadcastReceiver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.database.SQLException;
import android.hardware.radio.modem.ImeiInfo;
import android.internal.telephony.sysprop.TelephonyProperties;
import android.net.Uri;
import android.os.AsyncResult;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerExecutor;
import android.os.Looper;
import android.os.Message;
import android.os.PersistableBundle;
import android.os.PowerManager;
import android.os.ResultReceiver;
import android.os.SystemProperties;
import android.os.UserHandle;
import android.os.WorkSource;
import android.preference.PreferenceManager;
import android.provider.DeviceConfig;
import android.provider.Settings;
import android.provider.Telephony;
import android.service.carrier.CarrierIdentifier;
import android.telecom.PhoneAccountHandle;
import android.telecom.TelecomManager;
import android.telecom.VideoProfile;
import android.telephony.BarringInfo;
import android.telephony.CarrierConfigManager;
import android.telephony.CellBroadcastIdRange;
import android.telephony.CellIdentity;
import android.telephony.CellularIdentifierDisclosure;
import android.telephony.ImsiEncryptionInfo;
import android.telephony.LinkCapacityEstimate;
import android.telephony.NetworkRegistrationInfo;
import android.telephony.NetworkScanRequest;
import android.telephony.PhoneNumberUtils;
import android.telephony.RadioAccessFamily;
import android.telephony.SecurityAlgorithmUpdate;
import android.telephony.ServiceState;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.telephony.UiccAccessRule;
import android.telephony.UssdResponse;
import android.text.TextUtils;
import android.util.ArraySet;
import android.util.Log;
import android.util.Pair;
import com.android.ims.ImsManager;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.Call;
import com.android.internal.telephony.CommandException;
import com.android.internal.telephony.IccCardConstants;
import com.android.internal.telephony.MmiCode;
import com.android.internal.telephony.OperatorInfo;
import com.android.internal.telephony.Phone;
import com.android.internal.telephony.PhoneConstants;
import com.android.internal.telephony.PhoneInternalInterface;
import com.android.internal.telephony.cdma.CdmaMmiCode;
import com.android.internal.telephony.cdma.CdmaSubscriptionSourceManager;
import com.android.internal.telephony.data.AccessNetworksManager;
import com.android.internal.telephony.data.DataNetworkController;
import com.android.internal.telephony.data.IOplusDataNetworkController;
import com.android.internal.telephony.data.IOplusDataProfileManager;
import com.android.internal.telephony.data.LinkBandwidthEstimator;
import com.android.internal.telephony.domainselection.DomainSelectionResolver;
import com.android.internal.telephony.emergency.EmergencyNumberTracker;
import com.android.internal.telephony.flags.FeatureFlags;
import com.android.internal.telephony.gsm.GsmMmiCode;
import com.android.internal.telephony.gsm.SsData;
import com.android.internal.telephony.gsm.SuppServiceNotification;
import com.android.internal.telephony.imsphone.ImsPhone;
import com.android.internal.telephony.metrics.TelephonyMetrics;
import com.android.internal.telephony.metrics.VoiceCallSessionStats;
import com.android.internal.telephony.nano.TelephonyProto;
import com.android.internal.telephony.security.CellularIdentifierDisclosureNotifier;
import com.android.internal.telephony.security.CellularNetworkSecuritySafetySource;
import com.android.internal.telephony.security.NullCipherNotifier;
import com.android.internal.telephony.subscription.SubscriptionInfoInternal;
import com.android.internal.telephony.subscription.SubscriptionManagerService;
import com.android.internal.telephony.test.SimulatedRadioControl;
import com.android.internal.telephony.uicc.IccCardApplicationStatus;
import com.android.internal.telephony.uicc.IccCardStatus;
import com.android.internal.telephony.uicc.IccException;
import com.android.internal.telephony.uicc.IccRecords;
import com.android.internal.telephony.uicc.IccUtils;
import com.android.internal.telephony.uicc.IccVmNotSupportedException;
import com.android.internal.telephony.uicc.IsimRecords;
import com.android.internal.telephony.uicc.IsimUiccRecords;
import com.android.internal.telephony.uicc.RuimRecords;
import com.android.internal.telephony.uicc.SIMRecords;
import com.android.internal.telephony.uicc.UiccCardApplication;
import com.android.internal.telephony.uicc.UiccController;
import com.android.internal.telephony.uicc.UiccPort;
import com.android.internal.telephony.uicc.UiccProfile;
import com.android.internal.telephony.uicc.UiccSlot;
import com.android.internal.telephony.util.ArrayUtils;
import com.android.internal.telephony.util.QtiImsUtils;
import com.android.telephony.Rlog;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class GsmCdmaPhone extends Phone {
    public static final int CANCEL_ECM_TIMER = 1;
    public static final String CURR_SUBID = "curr_subid";

    @VisibleForTesting
    public static int ENABLE_UICC_APPS_MAX_RETRIES = 3;
    private static String FROM_DESC = "TELE_FWK_GsmCdmaPhone,";
    public static final String LOG_TAG = "GsmCdmaPhone";
    public static final String PROPERTY_CDMA_HOME_OPERATOR_NUMERIC = "ro.cdma.home.operator.numeric";
    public static final int RESTART_ECM_TIMER = 0;
    private boolean mBroadcastEmergencyCallStateChanges;
    private BroadcastReceiver mBroadcastReceiver;
    private CarrierKeyDownloadManager mCDM;
    private CarrierInfoManager mCIM;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public GsmCdmaCallTracker mCT;
    private final CallWaitingController mCallWaitingController;
    private String mCarrierOtaSpNumSchema;
    private final CarrierPrivilegesTracker mCarrierPrivilegesTracker;
    private CdmaSubscriptionSourceManager mCdmaSSM;
    public int mCdmaSubscriptionSource;

    @VisibleForTesting
    public CellBroadcastConfigTracker mCellBroadcastConfigTracker;
    private PhoneInternalInterface.DialArgs mDialArgs;

    @UnsupportedAppUsage
    private Registrant mEcmExitRespRegistrant;
    private final RegistrantList mEmergencyDomainSelectedRegistrants;
    public EmergencyNumberTracker mEmergencyNumberTracker;
    private boolean mEnable14DigitImei;
    private String mEsn;
    protected IOplusGsmCdmaPhone mGsmCdmaPhoneEx;
    private IccPhoneBookInterfaceManager mIccPhoneBookIntManager;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private IccSmsInterfaceManager mIccSmsInterfaceManager;
    private CellularIdentifierDisclosureNotifier mIdentifierDisclosureNotifier;
    private String mImei;
    private String mImeiSv;
    private int mImeiType;
    private final ImsManagerFactory mImsManagerFactory;
    private boolean mIsIdentifierDisclosureTransparencySupported;
    private boolean mIsNullCipherAndIntegritySupported;
    private boolean mIsNullCipherNotificationSupported;
    private boolean mIsTestingEmergencyCallbackMode;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private IsimUiccRecords mIsimUiccRecords;
    private String mManualNetworkSelectionPlmn;
    private String mMeid;
    private Boolean mModemN1Mode;
    private final Set<Integer> mN1ModeDisallowedReasons;
    private NullCipherNotifier mNullCipherNotifier;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private ArrayList<MmiCode> mPendingMMIs;
    private int mPrecisePhoneType;
    private boolean mResetModemOnRadioTechnologyChange;
    private int mRilVersion;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public ServiceStateTracker mSST;
    private CellularNetworkSecuritySafetySource mSafetySource;
    private SIMRecords mSimRecords;
    private int mSimState;
    private boolean mSsOverCdmaSupported;
    private RegistrantList mSsnRegistrants;
    private final SubscriptionManager.OnSubscriptionsChangedListener mSubscriptionsChangedListener;
    private int mTelecomVoiceServiceStateOverride;
    private Boolean mUiccApplicationsEnabled;
    private String mVmNumber;
    private final RegistrantList mVolteSilentRedialRegistrants;
    private PowerManager.WakeLock mWakeLock;
    private static final Integer N1_MODE_DISALLOWED_REASON_CARRIER = 1;
    private static final Integer N1_MODE_DISALLOWED_REASON_IMS = 2;
    private static Pattern pOtaSpNumSchema = Pattern.compile("[,\\s]+");
    private static final int[] VOICE_PS_CALL_RADIO_TECHNOLOGY = {14, 19, 18, 20};

    @VisibleForTesting
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public interface ImsManagerFactory {
        ImsManager create(Context context, int i);
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private boolean isCfEnable(int i) {
        return i == 1 || i == 3;
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private boolean isValidCommandInterfaceCFAction(int i) {
        return i == 0 || i == 1 || i == 3 || i == 4;
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private boolean isValidCommandInterfaceCFReason(int i) {
        return i == 0 || i == 1 || i == 2 || i == 3 || i == 4 || i == 5;
    }

    private static int telecomModeToPhoneMode(int i) {
        return (i == 1 || i == 2 || i == 3) ? 1 : 0;
    }

    protected void onCheckEmergencyCall(boolean z) {
    }

    protected boolean onCheckIfForceHandleInCallMmiByCS() {
        return false;
    }

    protected void onPendingMmiAdded(String str, GsmMmiCode gsmMmiCode) {
    }

    protected boolean onSetUseImsForCall(boolean z) {
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static class Cfu {
        final Message mOnComplete;
        final String mSetCfNumber;

        @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
        Cfu(String str, Message message) {
            this.mSetCfNumber = str;
            this.mOnComplete = message;
        }
    }

    public GsmCdmaPhone(Context context, CommandsInterface commandsInterface, PhoneNotifier phoneNotifier, int i, int i2, TelephonyComponentFactory telephonyComponentFactory, @NonNull FeatureFlags featureFlags) {
        this(context, commandsInterface, phoneNotifier, false, i, i2, telephonyComponentFactory, featureFlags);
    }

    public GsmCdmaPhone(Context context, CommandsInterface commandsInterface, PhoneNotifier phoneNotifier, boolean z, int i, int i2, TelephonyComponentFactory telephonyComponentFactory, @NonNull FeatureFlags featureFlags) {
        this(context, commandsInterface, phoneNotifier, z, i, i2, telephonyComponentFactory, new ImsManagerFactory() { // from class: com.android.internal.telephony.GsmCdmaPhone$$ExternalSyntheticLambda3
            @Override // com.android.internal.telephony.GsmCdmaPhone.ImsManagerFactory
            public final ImsManager create(Context context2, int i3) {
                return ImsManager.getInstance(context2, i3);
            }
        }, featureFlags);
    }

    public GsmCdmaPhone(Context context, CommandsInterface commandsInterface, PhoneNotifier phoneNotifier, boolean z, int i, int i2, TelephonyComponentFactory telephonyComponentFactory, ImsManagerFactory imsManagerFactory, @NonNull FeatureFlags featureFlags) {
        super(i2 == 1 ? "GSM" : "CDMA", phoneNotifier, context, commandsInterface, z, i, telephonyComponentFactory, featureFlags);
        this.mSsnRegistrants = new RegistrantList();
        this.mCdmaSubscriptionSource = -1;
        this.mUiccApplicationsEnabled = null;
        this.mIsTestingEmergencyCallbackMode = false;
        this.mPendingMMIs = new ArrayList<>();
        this.mVolteSilentRedialRegistrants = new RegistrantList();
        this.mDialArgs = null;
        this.mEmergencyDomainSelectedRegistrants = new RegistrantList();
        this.mImeiType = -1;
        this.mSimState = 0;
        this.mCellBroadcastConfigTracker = CellBroadcastConfigTracker.make(this, null, true);
        this.mIsNullCipherAndIntegritySupported = false;
        this.mIsIdentifierDisclosureTransparencySupported = false;
        this.mIsNullCipherNotificationSupported = false;
        this.mResetModemOnRadioTechnologyChange = false;
        this.mSsOverCdmaSupported = false;
        this.mBroadcastEmergencyCallStateChanges = false;
        this.mEnable14DigitImei = false;
        this.mTelecomVoiceServiceStateOverride = 1;
        this.mN1ModeDisallowedReasons = new ArraySet();
        this.mModemN1Mode = null;
        this.mBroadcastReceiver = new BroadcastReceiver() { // from class: com.android.internal.telephony.GsmCdmaPhone.3
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                Rlog.d(GsmCdmaPhone.LOG_TAG, "mBroadcastReceiver: action " + intent.getAction());
                String action = intent.getAction();
                if (("android.telephony.action.CARRIER_CONFIG_CHANGED".equals(action) || "org.codeaurora.intent.action.ESSENTIAL_RECORDS_LOADED".equals(action)) && intent.getExtras() != null) {
                    int i3 = intent.getExtras().getInt("android.telephony.extra.SLOT_INDEX", -1);
                    int i4 = GsmCdmaPhone.this.mPhoneId;
                    if (i3 == i4) {
                        if (i4 == intent.getIntExtra("android.telephony.extra.SLOT_INDEX", -1)) {
                            GsmCdmaPhone gsmCdmaPhone = GsmCdmaPhone.this;
                            gsmCdmaPhone.sendMessage(gsmCdmaPhone.obtainMessage(43));
                            return;
                        }
                        return;
                    }
                }
                if ("android.telecom.action.CURRENT_TTY_MODE_CHANGED".equals(action)) {
                    GsmCdmaPhone.this.updateTtyMode(intent.getIntExtra("android.telecom.extra.CURRENT_TTY_MODE", 0));
                    return;
                }
                if ("android.telecom.action.TTY_PREFERRED_MODE_CHANGED".equals(action)) {
                    GsmCdmaPhone.this.updateUiTtyMode(intent.getIntExtra("android.telecom.extra.TTY_PREFERRED_MODE", 0));
                } else if ("android.telephony.action.SIM_APPLICATION_STATE_CHANGED".equals(action) && GsmCdmaPhone.this.mPhoneId == intent.getIntExtra("android.telephony.extra.SLOT_INDEX", -1)) {
                    GsmCdmaPhone.this.mSimState = intent.getIntExtra("android.telephony.extra.SIM_STATE", 0);
                    if (GsmCdmaPhone.this.mSimState == 10 && GsmCdmaPhone.this.currentSlotSubIdChanged()) {
                        GsmCdmaPhone.this.setNetworkSelectionModeAutomatic(null);
                    }
                }
            }
        };
        this.mPrecisePhoneType = i2;
        this.mVoiceCallSessionStats = new VoiceCallSessionStats(this.mPhoneId, this, featureFlags);
        this.mImsManagerFactory = imsManagerFactory;
        initOnce(commandsInterface);
        initRatSpecific(i2);
        this.mCarrierActionAgent = this.mTelephonyComponentFactory.inject(CarrierActionAgent.class.getName()).makeCarrierActionAgent(this);
        this.mCarrierSignalAgent = this.mTelephonyComponentFactory.inject(CarrierSignalAgent.class.getName()).makeCarrierSignalAgent(this);
        this.mAccessNetworksManager = this.mTelephonyComponentFactory.inject(AccessNetworksManager.class.getName()).makeAccessNetworksManager(this, getLooper());
        this.mSignalStrengthController = this.mTelephonyComponentFactory.inject(SignalStrengthController.class.getName()).makeSignalStrengthController(this);
        this.mSST = this.mTelephonyComponentFactory.inject(ServiceStateTracker.class.getName()).makeServiceStateTracker(this, this.mCi, featureFlags);
        if (hasCalling()) {
            this.mEmergencyNumberTracker = this.mTelephonyComponentFactory.inject(EmergencyNumberTracker.class.getName()).makeEmergencyNumberTracker(this, this.mCi, this.mFeatureFlags);
        }
        this.mDeviceStateMonitor = this.mTelephonyComponentFactory.inject(DeviceStateMonitor.class.getName()).makeDeviceStateMonitor(this, this.mFeatureFlags);
        this.mDisplayInfoController = this.mTelephonyComponentFactory.inject(DisplayInfoController.class.getName()).makeDisplayInfoController(this, featureFlags);
        this.mDataNetworkController = this.mTelephonyComponentFactory.inject(DataNetworkController.class.getName()).makeDataNetworkController(this, getLooper(), featureFlags);
        this.mCarrierResolver = this.mTelephonyComponentFactory.inject(CarrierResolver.class.getName()).makeCarrierResolver(this);
        OplusTelephonyFactory.getInstance();
        this.mCarrierPrivilegesTracker = new CarrierPrivilegesTracker(((IOplusPhone) OplusTelephonyFactory.getFeatureFromCache(i, IOplusPhone.DEFAULT)).getOffloadLooper(Looper.myLooper()), this, context);
        getCarrierActionAgent().registerForCarrierAction(0, this, 48, null, false);
        this.mSST.registerForNetworkAttached(this, 19, null);
        this.mSST.registerForVoiceRegStateOrRatChanged(this, 46, null);
        this.mSST.getServiceStateStats().registerDataNetworkControllerCallback();
        this.mSubscriptionManagerService.registerCallback(new SubscriptionManagerService.SubscriptionManagerServiceCallback(new Executor() { // from class: com.android.internal.telephony.GsmCdmaPhone$$ExternalSyntheticLambda4
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                GsmCdmaPhone.this.post(runnable);
            }
        }) { // from class: com.android.internal.telephony.GsmCdmaPhone.1
            @Override // com.android.internal.telephony.subscription.SubscriptionManagerService.SubscriptionManagerServiceCallback
            public void onUiccApplicationsEnabledChanged(int i3) {
                GsmCdmaPhone.this.reapplyUiccAppsEnablementIfNeeded(GsmCdmaPhone.ENABLE_UICC_APPS_MAX_RETRIES);
            }
        });
        this.mLinkBandwidthEstimator = this.mTelephonyComponentFactory.inject(LinkBandwidthEstimator.class.getName()).makeLinkBandwidthEstimator(this, getLooper());
        this.mCallWaitingController = new CallWaitingController(this);
        if (hasCalling()) {
            loadTtyMode();
            CallManager.getInstance().registerPhone(this);
        }
        this.mGsmCdmaPhoneEx = (IOplusGsmCdmaPhone) OplusTelephonyFactory.getInstance().getFeature(IOplusGsmCdmaPhone.DEFAULT, this);
        SubscriptionManager.OnSubscriptionsChangedListener onSubscriptionsChangedListener = new SubscriptionManager.OnSubscriptionsChangedListener() { // from class: com.android.internal.telephony.GsmCdmaPhone.2
            @Override // android.telephony.SubscriptionManager.OnSubscriptionsChangedListener
            public void onSubscriptionsChanged() {
                GsmCdmaPhone.this.sendEmptyMessage(62);
            }
        };
        this.mSubscriptionsChangedListener = onSubscriptionsChangedListener;
        ((SubscriptionManager) context.getSystemService(SubscriptionManager.class)).addOnSubscriptionsChangedListener(new HandlerExecutor(this), onSubscriptionsChangedListener);
        logd("GsmCdmaPhone: constructor: sub = " + this.mPhoneId);
    }

    private boolean hasCalling() {
        if (TelephonyCapabilities.minimalTelephonyCdmCheck(this.mFeatureFlags)) {
            return this.mContext.getPackageManager().hasSystemFeature("android.hardware.telephony.calling");
        }
        return true;
    }

    private void initOnce(CommandsInterface commandsInterface) {
        if (commandsInterface instanceof SimulatedRadioControl) {
            this.mSimulatedRadioControl = (SimulatedRadioControl) commandsInterface;
        }
        this.mEcbmHandler = EcbmHandler.getInstance().initialize(this.mContext, this, this.mCi, this.mPhoneId);
        if (hasCalling()) {
            this.mCT = this.mTelephonyComponentFactory.inject(GsmCdmaCallTracker.class.getName()).makeGsmCdmaCallTracker(this, this.mFeatureFlags);
        }
        this.mIccPhoneBookIntManager = this.mTelephonyComponentFactory.inject(IccPhoneBookInterfaceManager.class.getName()).makeIccPhoneBookInterfaceManager(this);
        this.mWakeLock = ((PowerManager) this.mContext.getSystemService("power")).newWakeLock(1, LOG_TAG);
        this.mIccSmsInterfaceManager = this.mTelephonyComponentFactory.inject(IccSmsInterfaceManager.class.getName()).makeIccSmsInterfaceManager(this, this.mFeatureFlags);
        this.mCi.registerForAvailable(this, 1, null);
        this.mCi.registerForOffOrNotAvailable(this, 8, null);
        this.mCi.registerForOn(this, 5, null);
        this.mCi.registerForRadioStateChanged(this, 47, null);
        this.mCi.registerUiccApplicationEnablementChanged(this, 53, null);
        this.mCi.setOnSuppServiceNotification(this, 2, null);
        this.mCi.setOnRegistrationFailed(this, 57, null);
        this.mCi.registerForBarringInfoChanged(this, 58, null);
        this.mCi.setOnUSSD(this, 7, null);
        this.mCi.setOnSs(this, 36, null);
        this.mCdmaSSM = this.mTelephonyComponentFactory.inject(CdmaSubscriptionSourceManager.class.getName()).getCdmaSubscriptionSourceManagerInstance(this.mContext, this.mCi, this, 27, null);
        this.mCi.registerForModemReset(this, 45, null);
        this.mCarrierOtaSpNumSchema = TelephonyManager.from(this.mContext).getOtaSpNumberSchemaForPhone(getPhoneId(), PhoneConfigurationManager.SSSS);
        this.mResetModemOnRadioTechnologyChange = TelephonyProperties.reset_on_radio_tech_change().orElse(Boolean.FALSE).booleanValue();
        this.mCi.registerForRilConnected(this, 41, null);
        this.mCi.registerForVoiceRadioTechChanged(this, 39, null);
        this.mCi.registerForLceInfo(this, 59, null);
        this.mCi.registerForCarrierInfoForImsiEncryption(this, 60, null);
        this.mCi.registerForTriggerImsDeregistration(this, 65, null);
        this.mCi.registerForNotifyAnbr(this, 68, null);
        IntentFilter intentFilter = new IntentFilter("android.telephony.action.CARRIER_CONFIG_CHANGED");
        intentFilter.addAction("org.codeaurora.intent.action.ESSENTIAL_RECORDS_LOADED");
        intentFilter.addAction("android.telecom.action.CURRENT_TTY_MODE_CHANGED");
        intentFilter.addAction("android.telecom.action.TTY_PREFERRED_MODE_CHANGED");
        intentFilter.addAction("android.telephony.action.SIM_APPLICATION_STATE_CHANGED");
        this.mContext.registerReceiver(this.mBroadcastReceiver, intentFilter, "android.permission.MODIFY_PHONE_STATE", null, 2);
        this.mCDM = new CarrierKeyDownloadManager(this);
        this.mCIM = new CarrierInfoManager();
        this.mCi.registerForImeiMappingChanged(this, 71, null);
        if (this.mFeatureFlags.enableIdentifierDisclosureTransparencyUnsolEvents() || this.mFeatureFlags.enableModemCipherTransparencyUnsolEvents()) {
            this.mSafetySource = this.mTelephonyComponentFactory.makeCellularNetworkSecuritySafetySource(this.mContext);
        }
        if (this.mFeatureFlags.enableIdentifierDisclosureTransparencyUnsolEvents()) {
            logi("enable_identifier_disclosure_transparency_unsol_events is on. Registering for cellular identifier disclosures from phone " + getPhoneId());
            this.mIdentifierDisclosureNotifier = this.mTelephonyComponentFactory.inject(CellularIdentifierDisclosureNotifier.class.getName()).makeIdentifierDisclosureNotifier(this.mSafetySource);
            this.mCi.registerForCellularIdentifierDisclosures(this, 72, null);
        }
        if (this.mFeatureFlags.enableModemCipherTransparencyUnsolEvents()) {
            logi("enable_modem_cipher_transparency_unsol_events is on. Registering for security algorithm updates from phone " + getPhoneId());
            this.mNullCipherNotifier = this.mTelephonyComponentFactory.inject(NullCipherNotifier.class.getName()).makeNullCipherNotifier(this.mSafetySource);
            this.mCi.registerForSecurityAlgorithmUpdates(this, 74, null);
        }
        initializeCarrierApps();
    }

    private void initRatSpecific(int i) {
        String str;
        this.mPendingMMIs.clear();
        this.mPrecisePhoneType = i;
        logd("Precise phone type " + this.mPrecisePhoneType);
        TelephonyManager from = TelephonyManager.from(this.mContext);
        UiccProfile uiccProfile = getUiccProfile();
        if (isPhoneTypeGsm()) {
            this.mCi.setPhoneType(1);
            from.setPhoneType(getPhoneId(), 1);
            if (uiccProfile != null) {
                uiccProfile.setVoiceRadioTech(3);
            }
            if (OplusTelephonyUtils.isMTKPlatform() && Phone.getInEcmMode()) {
                try {
                    this.mEcbmHandler.exitEmergencyCallbackMode();
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
            return;
        }
        this.mCdmaSubscriptionSource = this.mCdmaSSM.getCdmaSubscriptionSource();
        if (Phone.getInEcmMode()) {
            try {
                this.mEcbmHandler.exitEmergencyCallbackMode();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        if (isInScbm() && isExitScbmFeatureSupported()) {
            try {
                exitScbm();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        this.mCi.setPhoneType(2);
        from.setPhoneType(getPhoneId(), 2);
        if (uiccProfile != null) {
            uiccProfile.setVoiceRadioTech(6);
        }
        String str2 = SystemProperties.get("ro.cdma.home.operator.alpha");
        String str3 = SystemProperties.get(PROPERTY_CDMA_HOME_OPERATOR_NUMERIC);
        logd("init: operatorAlpha='" + str2 + "' operatorNumeric='" + str3 + "'");
        if (!TextUtils.isEmpty(str2)) {
            logd("init: set 'gsm.sim.operator.alpha' to operator='" + str2 + "'");
            from.setSimOperatorNameForPhone(this.mPhoneId, str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            logd("init: set 'gsm.sim.operator.numeric' to operator='" + str3 + "'");
            StringBuilder sb = new StringBuilder();
            sb.append("update icc_operator_numeric=");
            sb.append(str3);
            logd(sb.toString());
            from.setSimOperatorNumericForPhone(this.mPhoneId, str3);
            this.mSubscriptionManagerService.setMccMnc(getSubId(), str3);
            try {
                str = MccTable.countryCodeForMcc(str3.substring(0, 3));
            } catch (StringIndexOutOfBoundsException e4) {
                Rlog.e(LOG_TAG, "init: countryCodeForMcc error", e4);
                str = PhoneConfigurationManager.SSSS;
            }
            logd("init: set 'gsm.sim.operator.iso-country' to iso=" + str);
            from.setSimCountryIsoForPhone(this.mPhoneId, str);
            this.mSubscriptionManagerService.setCountryIso(getSubId(), str);
            logd("update mccmnc=" + str3);
            MccTable.updateMccMncConfiguration(this.mContext, str3);
        }
        updateCurrentCarrierInProvider(str3);
    }

    private void initializeCarrierApps() {
        if (this.mPhoneId != 0) {
            return;
        }
        logd("initializeCarrierApps");
        this.mContext.registerReceiverForAllUsers(new BroadcastReceiver() { // from class: com.android.internal.telephony.GsmCdmaPhone.4
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                if ("android.intent.action.USER_FOREGROUND".equals(intent.getAction())) {
                    UserHandle userHandle = (UserHandle) intent.getParcelableExtra("android.intent.extra.USER");
                    CarrierAppUtils.disableCarrierAppsUntilPrivileged(GsmCdmaPhone.this.mContext.getOpPackageName(), TelephonyManager.getDefault(), userHandle != null ? userHandle.getIdentifier() : 0, GsmCdmaPhone.this.mContext);
                }
            }
        }, new IntentFilter("android.intent.action.USER_FOREGROUND"), null, null);
        CarrierAppUtils.disableCarrierAppsUntilPrivileged(this.mContext.getOpPackageName(), TelephonyManager.getDefault(), ActivityManager.getCurrentUser(), this.mContext);
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public boolean isPhoneTypeGsm() {
        return this.mPrecisePhoneType == 1;
    }

    public boolean isPhoneTypeCdma() {
        return this.mPrecisePhoneType == 2;
    }

    public boolean isPhoneTypeCdmaLte() {
        return this.mPrecisePhoneType == 6;
    }

    private void switchPhoneType(int i) {
        initRatSpecific(i);
        this.mSST.updatePhoneType();
        setPhoneName(i == 1 ? "GSM" : "CDMA");
        onUpdateIccAvailability();
        unregisterForIccRecordEvents();
        registerForIccRecordEvents();
        GsmCdmaCallTracker gsmCdmaCallTracker = this.mCT;
        if (gsmCdmaCallTracker != null) {
            gsmCdmaCallTracker.updatePhoneType();
        }
        int radioState = this.mCi.getRadioState();
        if (radioState != 2) {
            handleRadioAvailable();
            if (radioState == 1) {
                handleRadioOn();
            }
        }
        if (radioState != 1) {
            handleRadioOffOrNotAvailable();
        }
    }

    private void updateLinkCapacityEstimate(List<LinkCapacityEstimate> list) {
        logd("updateLinkCapacityEstimate: lce list=" + list);
        if (list == null) {
            return;
        }
        notifyLinkCapacityEstimateChanged(list);
    }

    protected void finalize() {
        logd("GsmCdmaPhone finalized");
        PowerManager.WakeLock wakeLock = this.mWakeLock;
        if (wakeLock == null || !wakeLock.isHeld()) {
            return;
        }
        Rlog.e(LOG_TAG, "UNEXPECTED; mWakeLock is held when finalizing.");
        this.mWakeLock.release();
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    @NonNull
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public ServiceState getServiceState() {
        ServiceStateTracker serviceStateTracker = this.mSST;
        ServiceState serviceState = serviceStateTracker != null ? serviceStateTracker.getServiceState() : new ServiceState();
        Phone phone = this.mImsPhone;
        return mergeVoiceServiceStates(serviceState, phone != null ? phone.getServiceState() : new ServiceState(), this.mTelecomVoiceServiceStateOverride);
    }

    @Override // com.android.internal.telephony.Phone
    public void setVoiceServiceStateOverride(boolean z) {
        ServiceStateTracker serviceStateTracker;
        int i = !z ? 1 : 0;
        boolean z2 = i != this.mTelecomVoiceServiceStateOverride;
        this.mTelecomVoiceServiceStateOverride = i;
        if (!z2 || (serviceStateTracker = this.mSST) == null) {
            return;
        }
        serviceStateTracker.onTelecomVoiceServiceStateOverrideChanged();
        this.mSST.getServiceStateStats().onVoiceServiceStateOverrideChanged(z);
    }

    @Override // com.android.internal.telephony.Phone
    public void getCellIdentity(WorkSource workSource, Message message) {
        this.mSST.requestCellIdentity(workSource, message);
    }

    @Override // com.android.internal.telephony.Phone
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public PhoneConstants.State getState() {
        PhoneConstants.State state;
        if (!hasCalling()) {
            return PhoneConstants.State.IDLE;
        }
        Phone phone = this.mImsPhone;
        if (phone != null && (state = phone.getState()) != PhoneConstants.State.IDLE) {
            IOplusGsmCdmaPhone iOplusGsmCdmaPhone = this.mGsmCdmaPhoneEx;
            return iOplusGsmCdmaPhone != null ? iOplusGsmCdmaPhone.getState(state) : state;
        }
        IOplusGsmCdmaPhone iOplusGsmCdmaPhone2 = this.mGsmCdmaPhoneEx;
        if (iOplusGsmCdmaPhone2 != null) {
            return iOplusGsmCdmaPhone2.getState(this.mCT.mState);
        }
        return this.mCT.mState;
    }

    @Override // com.android.internal.telephony.Phone
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public int getPhoneType() {
        return this.mPrecisePhoneType == 1 ? 1 : 2;
    }

    @Override // com.android.internal.telephony.Phone
    public ServiceStateTracker getServiceStateTracker() {
        return this.mSST;
    }

    @Override // com.android.internal.telephony.Phone
    public EmergencyNumberTracker getEmergencyNumberTracker() {
        return this.mEmergencyNumberTracker;
    }

    @Override // com.android.internal.telephony.Phone
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public CallTracker getCallTracker() {
        return this.mCT;
    }

    @Override // com.android.internal.telephony.Phone
    public AccessNetworksManager getAccessNetworksManager() {
        return this.mAccessNetworksManager;
    }

    @Override // com.android.internal.telephony.Phone
    public DeviceStateMonitor getDeviceStateMonitor() {
        return this.mDeviceStateMonitor;
    }

    @Override // com.android.internal.telephony.Phone
    public DisplayInfoController getDisplayInfoController() {
        return this.mDisplayInfoController;
    }

    @Override // com.android.internal.telephony.Phone
    public SignalStrengthController getSignalStrengthController() {
        return this.mSignalStrengthController;
    }

    @Override // com.android.internal.telephony.Phone
    public void updateVoiceMail() {
        if (isPhoneTypeGsm()) {
            IccRecords iccRecords = this.mIccRecords.get();
            int voiceMessageCount = iccRecords != null ? iccRecords.getVoiceMessageCount() : 0;
            if ((iccRecords == null && OplusTelephonyUtils.isMTKPlatform()) || voiceMessageCount == -2) {
                voiceMessageCount = getStoredVoiceMessageCount();
            }
            logd("updateVoiceMail countVoiceMessages = " + voiceMessageCount + " subId " + getSubId());
            setVoiceMessageCount(voiceMessageCount);
            return;
        }
        setVoiceMessageCount(getStoredVoiceMessageCount());
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public List<? extends MmiCode> getPendingMmiCodes() {
        return this.mPendingMMIs;
    }

    @Override // com.android.internal.telephony.Phone
    public boolean isDataSuspended() {
        IOplusDataStrategy iOplusDataStrategy;
        if (this.mCT == null) {
            return false;
        }
        if (!OplusTelephonyUtils.isMTKPlatform() || (iOplusDataStrategy = (IOplusDataStrategy) OplusTelephonyFactory.getInstance().getFeature(IOplusDataStrategy.DEFAULT, getContext())) == null) {
            return (this.mCT.mState == PhoneConstants.State.IDLE || this.mSST.isConcurrentVoiceAndDataAllowed()) ? false : true;
        }
        return !iOplusDataStrategy.isDataAllowedForConcurrent(getPhoneId());
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public int getDataActivityState() {
        return getDataNetworkController().getDataActivity();
    }

    public void notifyPhoneStateChanged() {
        this.mNotifier.notifyPhoneState(this);
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public void notifyPreciseCallStateChanged() {
        this.mPreciseCallStateRegistrants.notifyRegistrants(new AsyncResult((Object) null, this, (Throwable) null));
        this.mNotifier.notifyPreciseCallState(this, null, null, null);
        ((IOplusNhsCallTracker) OplusTelephonyFactory.getInstance().getFeature(IOplusNhsCallTracker.DEFAULT, this.mContext)).onCallStateChanged(this);
    }

    public void notifyNewRingingConnection(Connection connection) {
        super.notifyNewRingingConnectionP(connection);
    }

    public void notifyDisconnect(Connection connection) {
        this.mDisconnectRegistrants.notifyResult(connection);
        this.mNotifier.notifyDisconnectCause(this, connection.getDisconnectCause(), connection.getPreciseDisconnectCause());
    }

    public void notifyUnknownConnection(Connection connection) {
        super.notifyUnknownConnectionP(connection);
    }

    @Override // com.android.internal.telephony.Phone
    public boolean isInEmergencyCall() {
        if (!hasCalling() || isPhoneTypeGsm()) {
            return false;
        }
        return this.mCT.isInEmergencyCall();
    }

    @Override // com.android.internal.telephony.Phone
    protected void setIsInEmergencyCall() {
        if (hasCalling() || isPhoneTypeGsm()) {
            return;
        }
        this.mCT.setIsInEmergencyCall();
    }

    @Override // com.android.internal.telephony.Phone
    public boolean isInEmergencySmsMode() {
        Phone phone;
        return super.isInEmergencySmsMode() || ((phone = this.mImsPhone) != null && phone.isInEmergencySmsMode());
    }

    @Override // com.android.internal.telephony.Phone
    public void sendEmergencyCallStateChange(boolean z) {
        if (!isPhoneTypeCdma()) {
            logi("sendEmergencyCallStateChange - skip for non-cdma");
            return;
        }
        if (this.mBroadcastEmergencyCallStateChanges) {
            Intent intent = new Intent("android.intent.action.EMERGENCY_CALL_STATE_CHANGED");
            intent.putExtra("android.telephony.extra.PHONE_IN_EMERGENCY_CALL", z);
            SubscriptionManager.putPhoneIdAndSubIdExtra(intent, getPhoneId());
            this.mContext.sendStickyBroadcastAsUser(intent, UserHandle.ALL);
            Rlog.d(LOG_TAG, "sendEmergencyCallStateChange: callActive " + z);
        }
    }

    @Override // com.android.internal.telephony.Phone
    public void setBroadcastEmergencyCallStateChanges(boolean z) {
        this.mBroadcastEmergencyCallStateChanges = z;
    }

    public void notifySuppServiceFailed(PhoneInternalInterface.SuppService suppService) {
        this.mSuppServiceFailedRegistrants.notifyResult(suppService);
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public void notifyServiceStateChanged(ServiceState serviceState) {
        if (!((IOplusServiceStateTracker) OplusTelephonyFactory.getFeatureFromCache(this.mPhoneId, IOplusServiceStateTracker.DEFAULT)).isOncePollStateDone()) {
            logd("notifyServiceStateChanged, skip");
        } else {
            super.notifyServiceStateChangedP(serviceState);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void notifyServiceStateChangedForSubId(ServiceState serviceState, int i) {
        super.notifyServiceStateChangedPForSubId(serviceState, i);
    }

    public void notifyLocationChanged(CellIdentity cellIdentity) {
        this.mNotifier.notifyCellLocation(this, cellIdentity);
    }

    @Override // com.android.internal.telephony.Phone
    public void notifyCallForwardingIndicator() {
        if (OplusTelephonyUtils.isMTKPlatform()) {
            int simState = TelephonyManager.from(this.mContext).getSimState(this.mPhoneId);
            Rlog.d(LOG_TAG, "notifyCallForwardingIndicator: sim state = " + simState);
            if (simState == 5) {
                this.mNotifier.notifyCallForwardingChanged(this);
            }
        }
        this.mNotifier.notifyCallForwardingChanged(this);
    }

    @Override // com.android.internal.telephony.Phone
    public void notifyMigrateUssd(String str, ResultReceiver resultReceiver) throws UnsupportedOperationException {
        this.mPendingMMIs.add(GsmMmiCode.newFromDialString(str, this, this.mUiccApplication.get(), resultReceiver));
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void registerForSuppServiceNotification(Handler handler, int i, Object obj) {
        this.mSsnRegistrants.addUnique(handler, i, obj);
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void unregisterForSuppServiceNotification(Handler handler) {
        this.mSsnRegistrants.remove(handler);
    }

    @Override // com.android.internal.telephony.Phone
    public void registerForSimRecordsLoaded(Handler handler, int i, Object obj) {
        this.mSimRecordsLoadedRegistrants.addUnique(handler, i, obj);
    }

    @Override // com.android.internal.telephony.Phone
    public void unregisterForSimRecordsLoaded(Handler handler) {
        this.mSimRecordsLoadedRegistrants.remove(handler);
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void acceptCall(int i) throws CallStateException {
        if (!hasCalling()) {
            throw new CallStateException();
        }
        Phone phone = this.mImsPhone;
        if (phone != null && phone.getRingingCall().isRinging()) {
            phone.acceptCall(i);
        } else {
            this.mCT.acceptCall();
        }
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void rejectCall() throws CallStateException {
        if (!hasCalling()) {
            throw new CallStateException();
        }
        this.mCT.rejectCall();
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void switchHoldingAndActive() throws CallStateException {
        this.mCT.switchWaitingOrHoldingAndActive();
    }

    @Override // com.android.internal.telephony.Phone
    public String getIccSerialNumber() {
        IccRecords iccRecords = this.mIccRecords.get();
        if (!isPhoneTypeGsm() && iccRecords == null) {
            iccRecords = this.mUiccController.getIccRecords(this.mPhoneId, 1);
        }
        if (iccRecords != null) {
            return iccRecords.getIccId();
        }
        return null;
    }

    @Override // com.android.internal.telephony.Phone
    public String getFullIccSerialNumber() {
        String oemGetFullIccSerialNumber = this.mGsmCdmaPhoneEx.oemGetFullIccSerialNumber(this.mIccRecords.get(), this.mUiccController);
        if (!TextUtils.isEmpty(oemGetFullIccSerialNumber)) {
            return oemGetFullIccSerialNumber;
        }
        IccRecords iccRecords = this.mIccRecords.get();
        if (!isPhoneTypeGsm() && iccRecords == null) {
            iccRecords = this.mUiccController.getIccRecords(this.mPhoneId, 1);
        }
        if (iccRecords != null) {
            return iccRecords.getFullIccId();
        }
        return null;
    }

    public CarrierIdentifier getCarrierIdentifier() {
        IOplusGsmCdmaPhone iOplusGsmCdmaPhone = this.mGsmCdmaPhoneEx;
        if (iOplusGsmCdmaPhone != null) {
            return iOplusGsmCdmaPhone.getCarrierIdentifier();
        }
        return null;
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public boolean canConference() {
        if (!hasCalling()) {
            return false;
        }
        Phone phone = this.mImsPhone;
        if (phone != null && phone.canConference()) {
            return true;
        }
        if (isPhoneTypeGsm()) {
            return this.mCT.canConference();
        }
        loge("canConference: not possible in CDMA");
        return false;
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void conference() {
        Phone phone = this.mImsPhone;
        if (phone != null && phone.canConference()) {
            logd("conference() - delegated to IMS phone");
            try {
                this.mImsPhone.conference();
                return;
            } catch (CallStateException e) {
                loge(e.toString());
                return;
            }
        }
        if (isPhoneTypeGsm()) {
            this.mCT.conference();
        } else {
            loge("conference: not possible in CDMA");
        }
    }

    @Override // com.android.internal.telephony.Phone
    public void enableEnhancedVoicePrivacy(boolean z, Message message) {
        if (isPhoneTypeGsm()) {
            loge("enableEnhancedVoicePrivacy: not expected on GSM");
        } else {
            this.mCi.setPreferredVoicePrivacy(z, message);
        }
    }

    @Override // com.android.internal.telephony.Phone
    public void getEnhancedVoicePrivacy(Message message) {
        if (isPhoneTypeGsm()) {
            loge("getEnhancedVoicePrivacy: not expected on GSM");
        } else {
            this.mCi.getPreferredVoicePrivacy(message);
        }
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void clearDisconnected() {
        if (hasCalling()) {
            this.mCT.clearDisconnected();
        }
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public boolean canTransfer() {
        if (hasCalling() && isPhoneTypeGsm()) {
            return this.mCT.canTransfer();
        }
        loge("canTransfer: not possible in CDMA");
        return false;
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void explicitCallTransfer() {
        if (hasCalling() && isPhoneTypeGsm()) {
            this.mCT.explicitCallTransfer();
        } else {
            loge("explicitCallTransfer: not possible in CDMA");
        }
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public GsmCdmaCall getForegroundCall() {
        return this.mCT.mForegroundCall;
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public GsmCdmaCall getBackgroundCall() {
        if (hasCalling()) {
            return this.mCT.mBackgroundCall;
        }
        return null;
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public Call getRingingCall() {
        if (!hasCalling()) {
            return null;
        }
        Phone phone = this.mImsPhone;
        if (phone != null && phone.getRingingCall().isRinging()) {
            return phone.getRingingCall();
        }
        if (!this.mCT.mRingingCall.isRinging() && this.mCT.getRingingHandoverConnection() != null && this.mCT.getRingingHandoverConnection().getCall() != null && this.mCT.getRingingHandoverConnection().getCall().isRinging()) {
            return this.mCT.getRingingHandoverConnection().getCall();
        }
        return this.mCT.mRingingCall;
    }

    @Override // com.android.internal.telephony.Phone
    @NonNull
    public CarrierPrivilegesTracker getCarrierPrivilegesTracker() {
        return this.mCarrierPrivilegesTracker;
    }

    private static ServiceState mergeVoiceServiceStates(ServiceState serviceState, ServiceState serviceState2, int i) {
        if (serviceState.getState() == 0) {
            return serviceState;
        }
        if (i != 0) {
            i = serviceState2.getState() == 0 ? serviceState.getDataRegistrationState() : 1;
        }
        if (i != 0) {
            return serviceState;
        }
        ServiceState serviceState3 = new ServiceState(serviceState);
        serviceState3.setVoiceRegState(i);
        serviceState3.setEmergencyOnly(false);
        return serviceState3;
    }

    private boolean handleCallDeflectionIncallSupplementaryService(String str) {
        if (!hasCalling() || str.length() > 1) {
            return false;
        }
        Call.State state = getRingingCall().getState();
        Call.State state2 = Call.State.IDLE;
        if (state != state2) {
            logd("MmiCode 0: rejectCall");
            try {
                this.mCT.rejectCall();
            } catch (CallStateException e) {
                Rlog.d(LOG_TAG, "reject failed", e);
                notifySuppServiceFailed(PhoneInternalInterface.SuppService.REJECT);
            }
        } else if (getBackgroundCall().getState() != state2) {
            logd("MmiCode 0: hangupWaitingOrBackground");
            this.mCT.hangupWaitingOrBackground();
        }
        return true;
    }

    private boolean handleCallWaitingIncallSupplementaryService(String str) {
        int length = str.length();
        if (!hasCalling() || length > 2) {
            return false;
        }
        GsmCdmaCall foregroundCall = getForegroundCall();
        try {
            if (length > 1) {
                int charAt = str.charAt(1) - '0';
                if (charAt >= 1 && charAt <= 19) {
                    logd("MmiCode 1: hangupConnectionByIndex " + charAt);
                    this.mCT.hangupConnectionByIndex(foregroundCall, charAt);
                }
            } else if (foregroundCall.getState() != Call.State.IDLE) {
                logd("MmiCode 1: hangup foreground");
                this.mCT.hangup(foregroundCall);
            } else {
                logd("MmiCode 1: switchWaitingOrHoldingAndActive");
                this.mCT.switchWaitingOrHoldingAndActive();
            }
        } catch (CallStateException e) {
            Rlog.d(LOG_TAG, "hangup failed", e);
            notifySuppServiceFailed(PhoneInternalInterface.SuppService.HANGUP);
        }
        return true;
    }

    private boolean handleCallHoldIncallSupplementaryService(String str) {
        int length = str.length();
        if (length > 2) {
            return false;
        }
        GsmCdmaCall foregroundCall = getForegroundCall();
        if (length > 1) {
            try {
                int charAt = str.charAt(1) - '0';
                GsmCdmaConnection connectionByIndex = this.mCT.getConnectionByIndex(foregroundCall, charAt);
                if (connectionByIndex != null && charAt >= 1 && charAt <= 19) {
                    logd("MmiCode 2: separate call " + charAt);
                    this.mCT.separate(connectionByIndex);
                } else {
                    logd("separate: invalid call index " + charAt);
                    notifySuppServiceFailed(PhoneInternalInterface.SuppService.SEPARATE);
                }
            } catch (CallStateException e) {
                Rlog.d(LOG_TAG, "separate failed", e);
                notifySuppServiceFailed(PhoneInternalInterface.SuppService.SEPARATE);
            }
        } else {
            try {
                if (getRingingCall().getState() != Call.State.IDLE) {
                    logd("MmiCode 2: accept ringing call");
                    this.mCT.acceptCall();
                } else {
                    logd("MmiCode 2: switchWaitingOrHoldingAndActive");
                    this.mCT.switchWaitingOrHoldingAndActive();
                }
            } catch (CallStateException e2) {
                Rlog.d(LOG_TAG, "switch failed", e2);
                notifySuppServiceFailed(PhoneInternalInterface.SuppService.SWITCH);
            }
        }
        return true;
    }

    private boolean handleMultipartyIncallSupplementaryService(String str) {
        if (str.length() > 1) {
            return false;
        }
        logd("MmiCode 3: merge calls");
        conference();
        return true;
    }

    private boolean handleEctIncallSupplementaryService(String str) {
        if (str.length() != 1) {
            return false;
        }
        logd("MmiCode 4: explicit call transfer");
        explicitCallTransfer();
        return true;
    }

    private boolean handleCcbsIncallSupplementaryService(String str) {
        if (str.length() > 1) {
            return false;
        }
        Rlog.i(LOG_TAG, "MmiCode 5: CCBS not supported!");
        notifySuppServiceFailed(PhoneInternalInterface.SuppService.UNKNOWN);
        return true;
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public boolean handleInCallMmiCommands(String str) throws CallStateException {
        if (!isPhoneTypeGsm()) {
            loge("method handleInCallMmiCommands is NOT supported in CDMA!");
            return false;
        }
        if (!isInCall()) {
            Phone phone = this.mImsPhone;
            if (this.mGsmCdmaPhoneEx.onCheckIfForceHandleInCallMmiByCS() || phone == null || phone.getServiceState().getState() != 0) {
                return false;
            }
            return phone.handleInCallMmiCommands(str);
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        switch (str.charAt(0)) {
            case '0':
                return onHandleInCallMmi0(str);
            case '1':
                return handleCallWaitingIncallSupplementaryService(str);
            case '2':
                return handleCallHoldIncallSupplementaryService(str);
            case '3':
                return handleMultipartyIncallSupplementaryService(str);
            case '4':
                return handleEctIncallSupplementaryService(str);
            case '5':
                return handleCcbsIncallSupplementaryService(str);
            default:
                return false;
        }
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public boolean isInCall() {
        return getForegroundCall().getState().isAlive() || getBackgroundCall().getState().isAlive() || getRingingCall().getState().isAlive();
    }

    private boolean useImsForCall(PhoneInternalInterface.DialArgs dialArgs) {
        Phone phone;
        return isImsUseEnabled() && (phone = this.mImsPhone) != null && (phone.isVoiceOverCellularImsEnabled() || this.mImsPhone.isWifiCallingEnabled() || (this.mImsPhone.isVideoEnabled() && VideoProfile.isVideo(dialArgs.videoState))) && this.mImsPhone.getServiceState().getState() == 0;
    }

    public boolean useImsForEmergency() {
        return this.mImsPhone != null && ((CarrierConfigManager) this.mContext.getSystemService("carrier_config")).getConfigForSubId(getSubId()).getBoolean("carrier_use_ims_first_for_emergency_bool") && ImsManager.getInstance(this.mContext, this.mPhoneId).isNonTtyOrTtyOnVolteEnabled() && this.mImsPhone.isImsAvailable();
    }

    private boolean useImsForPsAttachedCall() {
        return isImsUseEnabled() && this.mImsPhone != null && isOutgoingImsVoiceAllowed() && Settings.Global.getInt(this.mContext.getContentResolver(), "enable_allow_PS_attached_dial", 1) == 1 && this.mImsPhone.getServiceState().getState() == 1;
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public Connection startConference(String[] strArr, PhoneInternalInterface.DialArgs dialArgs) throws CallStateException {
        Phone phone = this.mImsPhone;
        boolean useImsForCall = useImsForCall(dialArgs);
        logd("useImsForCall=" + useImsForCall);
        if (useImsForCall) {
            try {
                logd("Trying IMS PS Conference call");
                return phone.startConference(strArr, dialArgs);
            } catch (CallStateException e) {
                this.logd("IMS PS conference call exception " + e + "useImsForCall =" + useImsForCall + ", imsPhone =" + phone);
                CallStateException callStateException = new CallStateException(e.getError(), e.getMessage());
                callStateException.setStackTrace(e.getStackTrace());
                throw callStateException;
            }
        }
        throw new CallStateException(1, "cannot dial conference call in out of service");
    }

    protected boolean shallDialOnCircuitSwitch(Bundle bundle) {
        return bundle != null && bundle.getInt(QtiImsUtils.EXTRA_CALL_DOMAIN, 0) == 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:188:0x0418, code lost:
    
        if (android.telecom.VideoProfile.isVideo(r2.videoState) == false) goto L233;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x03da A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x03f8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0527  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x05c9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x040c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0370  */
    @Override // com.android.internal.telephony.PhoneInternalInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.android.internal.telephony.Connection dial(java.lang.String r24, @androidx.annotation.NonNull com.android.internal.telephony.PhoneInternalInterface.DialArgs r25, java.util.function.Consumer<com.android.internal.telephony.Phone> r26) throws com.android.internal.telephony.CallStateException {
        /*
            Method dump skipped, instructions count: 1556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.GsmCdmaPhone.dial(java.lang.String, com.android.internal.telephony.PhoneInternalInterface$DialArgs, java.util.function.Consumer):com.android.internal.telephony.Connection");
    }

    public boolean isNotificationOfWfcCallRequired(String str) {
        PersistableBundle configForSubId = ((CarrierConfigManager) this.mContext.getSystemService("carrier_config")).getConfigForSubId(getSubId());
        if (configForSubId == null || !configForSubId.getBoolean("notify_international_call_on_wfc_bool")) {
            return false;
        }
        Phone phone = this.mImsPhone;
        return isImsUseEnabled() && phone != null && !phone.isVoiceOverCellularImsEnabled() && phone.isWifiCallingEnabled() && !((TelephonyManager) this.mContext.getSystemService(TelephonyManager.class)).isEmergencyNumber(str) && PhoneNumberUtils.isInternationalNumber(str, getCountryIso());
    }

    @Override // com.android.internal.telephony.Phone
    protected Connection dialInternal(String str, PhoneInternalInterface.DialArgs dialArgs) throws CallStateException {
        return dialInternal(str, dialArgs, null);
    }

    protected Connection dialInternal(String str, PhoneInternalInterface.DialArgs dialArgs, ResultReceiver resultReceiver) throws CallStateException {
        String stripSeparators = PhoneNumberUtils.stripSeparators(str);
        if (isPhoneTypeGsm()) {
            if (handleInCallMmiCommands(stripSeparators)) {
                this.mGsmCdmaPhoneEx.broadcastMoMtFailureEvent(this.mPhoneId, "MoFailureEvent", FROM_DESC + "dialInternal," + OemConstant.MO_FAIL_GCP_INCALL_MMI_CMD);
                return null;
            }
            GsmMmiCode onCreateGsmMmiCode = onCreateGsmMmiCode(PhoneNumberUtils.extractNetworkPortionAlt(stripSeparators), this.mUiccApplication.get(), resultReceiver);
            logd("dialInternal: dialing w/ mmi '" + onCreateGsmMmiCode + "'...");
            if (onCreateGsmMmiCode == null) {
                return this.mCT.dialGsm(stripSeparators, dialArgs);
            }
            if (onCreateGsmMmiCode.isTemporaryModeCLIR()) {
                return this.mCT.dialGsm(onCreateGsmMmiCode.mDialingNumber, onCreateGsmMmiCode.getCLIRMode(), dialArgs.uusInfo, dialArgs.intentExtras);
            }
            if (!UserHandle.of(ActivityManager.getCurrentUser()).isSystem()) {
                this.mGsmCdmaPhoneEx.broadcastMoMtFailureEvent(this.mPhoneId, "MoFailureEvent", FROM_DESC + "dialInternal," + OemConstant.MO_FAIL_GCP_NO_PRIMARY_USER);
                loge("dialInternal: Supplementary service not allowed in non-primary mode");
                throw new CallStateException("Supplementary service is not allowed for non-primary user");
            }
            this.mPendingMMIs.add(onCreateGsmMmiCode);
            onPendingMmiAdded(str, onCreateGsmMmiCode);
            this.mMmiRegistrants.notifyRegistrants(new AsyncResult((Object) null, onCreateGsmMmiCode, (Throwable) null));
            onCreateGsmMmiCode.processCode();
            this.mGsmCdmaPhoneEx.broadcastMoMtFailureEvent(this.mPhoneId, "MoFailureEvent", FROM_DESC + "dialInternal," + OemConstant.MO_FAIL_GCP_MMI_PROCESS);
            return null;
        }
        return this.mCT.dial(stripSeparators, dialArgs);
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public boolean handlePinMmi(String str) {
        MmiCode newFromDialString;
        if (isPhoneTypeGsm()) {
            newFromDialString = GsmMmiCode.newFromDialString(str, this, this.mUiccApplication.get());
        } else {
            newFromDialString = CdmaMmiCode.newFromDialString(str, this, this.mUiccApplication.get());
        }
        if (newFromDialString != null && newFromDialString.isPinPukCommand()) {
            this.mPendingMMIs.add(newFromDialString);
            this.mMmiRegistrants.notifyRegistrants(new AsyncResult((Object) null, newFromDialString, (Throwable) null));
            try {
                newFromDialString.processCode();
                return true;
            } catch (CallStateException unused) {
                return true;
            }
        }
        loge("Mmi is null or unrecognized!");
        return false;
    }

    private void sendUssdResponse(String str, CharSequence charSequence, int i, ResultReceiver resultReceiver) {
        UssdResponse ussdResponse = new UssdResponse(str, charSequence);
        Bundle bundle = new Bundle();
        bundle.putParcelable("USSD_RESPONSE", ussdResponse);
        resultReceiver.send(i, bundle);
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public boolean handleUssdRequest(String str, ResultReceiver resultReceiver) {
        if (!isPhoneTypeGsm() || this.mPendingMMIs.size() > 0) {
            sendUssdResponse(str, null, -1, resultReceiver);
            return true;
        }
        if (FdnUtils.isNumberBlockedByFDN(this.mPhoneId, str, getCountryIso())) {
            sendUssdResponse(str, null, -1, resultReceiver);
            return true;
        }
        Phone phone = this.mImsPhone;
        if (phone != null && (phone.getServiceState().getState() == 0 || phone.isUtEnabled())) {
            try {
                logd("handleUssdRequest: attempting over IMS");
                return phone.handleUssdRequest(str, resultReceiver);
            } catch (CallStateException e) {
                if (!Phone.CS_FALLBACK.equals(e.getMessage())) {
                    return false;
                }
                this.logd("handleUssdRequest: fallback to CS required");
            }
        }
        try {
            this.dialInternal(str, new PhoneInternalInterface.DialArgs.Builder().build(), resultReceiver);
            return true;
        } catch (Exception e2) {
            this.logd("handleUssdRequest: exception" + e2);
            return false;
        }
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void sendUssdResponse(String str) {
        if (isPhoneTypeGsm()) {
            GsmMmiCode newFromUssdUserInput = GsmMmiCode.newFromUssdUserInput(str, this, this.mUiccApplication.get());
            this.mPendingMMIs.add(newFromUssdUserInput);
            this.mMmiRegistrants.notifyRegistrants(new AsyncResult((Object) null, newFromUssdUserInput, (Throwable) null));
            newFromUssdUserInput.sendUssd(str);
            return;
        }
        loge("sendUssdResponse: not possible in CDMA");
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void sendDtmf(char c) {
        if (!PhoneNumberUtils.is12Key(c)) {
            loge("sendDtmf called with invalid character '" + c + "'");
            return;
        }
        if (this.mCT.mState == PhoneConstants.State.OFFHOOK) {
            this.mCi.sendDtmf(c, null);
        }
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void startDtmf(char c) {
        if (!PhoneNumberUtils.is12Key(c)) {
            loge("startDtmf called with invalid character '" + c + "'");
            return;
        }
        this.mCi.startDtmf(c, null);
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void stopDtmf() {
        this.mCi.stopDtmf(null);
    }

    @Override // com.android.internal.telephony.Phone
    public void sendBurstDtmf(String str, int i, int i2, Message message) {
        if (isPhoneTypeGsm()) {
            loge("[GsmCdmaPhone] sendBurstDtmf() is a CDMA method");
            return;
        }
        boolean z = false;
        int i3 = 0;
        while (true) {
            if (i3 >= str.length()) {
                z = true;
                break;
            }
            if (!PhoneNumberUtils.is12Key(str.charAt(i3))) {
                Rlog.e(LOG_TAG, "sendDtmf called with invalid character '" + str.charAt(i3) + "'");
                break;
            }
            i3++;
        }
        if (this.mCT.mState == PhoneConstants.State.OFFHOOK && z) {
            this.mCi.sendBurstDtmf(str, i, i2, message);
        }
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void setRadioPowerOnForTestEmergencyCall(boolean z) {
        this.mSST.clearAllRadioOffReasons();
        setRadioPower(true, false, z, false);
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void setRadioPower(boolean z, boolean z2, boolean z3, boolean z4) {
        setRadioPowerForReason(z, z2, z3, z4, 0);
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void setRadioPowerForReason(boolean z, boolean z2, boolean z3, boolean z4, int i) {
        this.mSST.setRadioPowerForReason(z, z2, z3, z4, i);
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public Set<Integer> getRadioPowerOffReasons() {
        return this.mSST.getRadioPowerOffReasons();
    }

    private void storeVoiceMailNumber(String str) {
        SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(getContext()).edit();
        setVmSimImsi(getSubscriberId());
        logd("storeVoiceMailNumber: mPrecisePhoneType=" + this.mPrecisePhoneType + " vmNumber=" + Rlog.pii(LOG_TAG, str));
        if (isPhoneTypeGsm()) {
            edit.putString("vm_number_key" + getPhoneId(), str);
            edit.apply();
            return;
        }
        edit.putString("vm_number_key_cdma" + getPhoneId(), str);
        edit.apply();
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public String getVoiceMailNumber() {
        String ignoreSimVmNumberIfNeed;
        PersistableBundle configForSubId;
        PersistableBundle configForSubId2;
        if (isPhoneTypeGsm() || this.mSimRecords != null) {
            IccRecords iccRecords = isPhoneTypeGsm() ? this.mIccRecords.get() : this.mSimRecords;
            String voiceMailNumber = iccRecords != null ? iccRecords.getVoiceMailNumber() : PhoneConfigurationManager.SSSS;
            if (TextUtils.isEmpty(voiceMailNumber)) {
                SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(getContext());
                String str = isPhoneTypeGsm() ? "vm_number_key" : "vm_number_key_cdma";
                ignoreSimVmNumberIfNeed = defaultSharedPreferences.getString(str + getPhoneId(), null);
                logd("getVoiceMailNumber: from " + str + " number=" + Rlog.piiHandle(ignoreSimVmNumberIfNeed));
            } else {
                logd("getVoiceMailNumber: from IccRecords number=" + Rlog.piiHandle(voiceMailNumber));
                ignoreSimVmNumberIfNeed = this.mGsmCdmaPhoneEx.ignoreSimVmNumberIfNeed(voiceMailNumber);
                logd("getVoiceMailNumber: from IccRecords number=" + Rlog.pii(LOG_TAG, ignoreSimVmNumberIfNeed));
            }
        } else {
            ignoreSimVmNumberIfNeed = null;
        }
        if (!isPhoneTypeGsm() && TextUtils.isEmpty(ignoreSimVmNumberIfNeed)) {
            ignoreSimVmNumberIfNeed = PreferenceManager.getDefaultSharedPreferences(getContext()).getString("vm_number_key_cdma" + getPhoneId(), null);
            logd("getVoiceMailNumber: from VM_NUMBER_CDMA number=" + Rlog.piiHandle(ignoreSimVmNumberIfNeed));
        }
        if (TextUtils.isEmpty(ignoreSimVmNumberIfNeed) && (configForSubId2 = ((CarrierConfigManager) getContext().getSystemService("carrier_config")).getConfigForSubId(getSubId())) != null) {
            String string = configForSubId2.getString("default_vm_number_string");
            String string2 = configForSubId2.getString("default_vm_number_roaming_string");
            String string3 = configForSubId2.getString("default_vm_number_roaming_and_ims_unregistered_string");
            if (!TextUtils.isEmpty(string)) {
                ignoreSimVmNumberIfNeed = string;
            }
            if (this.mSST.mSS.getRoaming()) {
                if (!TextUtils.isEmpty(string3) && !this.mSST.isImsRegistered()) {
                    logd("getVoiceMailNumber: from defaultVmNumberRoamingAndImsUnregistered number=" + Rlog.piiHandle(string3));
                    ignoreSimVmNumberIfNeed = string3;
                } else if (!TextUtils.isEmpty(string2)) {
                    logd("getVoiceMailNumber: from defaultVmNumberRoaming number=" + Rlog.piiHandle(string2));
                    ignoreSimVmNumberIfNeed = string2;
                }
            }
        }
        if (!TextUtils.isEmpty(ignoreSimVmNumberIfNeed) || (configForSubId = ((CarrierConfigManager) getContext().getSystemService("carrier_config")).getConfigForSubId(getSubId())) == null || !configForSubId.getBoolean("config_telephony_use_own_number_for_voicemail_bool")) {
            return ignoreSimVmNumberIfNeed;
        }
        String line1Number = getLine1Number();
        logd("getVoiceMailNumber: from MSISDN number=" + Rlog.piiHandle(line1Number));
        return line1Number;
    }

    private String getVmSimImsi() {
        return PreferenceManager.getDefaultSharedPreferences(getContext()).getString("vm_sim_imsi_key" + getPhoneId(), null);
    }

    private void setVmSimImsi(String str) {
        SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(getContext()).edit();
        edit.putString("vm_sim_imsi_key" + getPhoneId(), str);
        edit.apply();
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public String getVoiceMailAlphaTag() {
        boolean isPhoneTypeGsm = isPhoneTypeGsm();
        String str = PhoneConfigurationManager.SSSS;
        if (isPhoneTypeGsm || this.mSimRecords != null) {
            IccRecords iccRecords = isPhoneTypeGsm() ? this.mIccRecords.get() : this.mSimRecords;
            if (iccRecords != null) {
                str = iccRecords.getVoiceMailAlphaTag();
            }
        }
        return (str == null || str.length() == 0) ? this.mContext.getText(R.string.defaultVoiceMailAlphaTag).toString() : str;
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public String getDeviceId() {
        if (isPhoneTypeGsm()) {
            return getImei();
        }
        if (((CarrierConfigManager) this.mContext.getSystemService("carrier_config")).getConfigForSubId(getSubId()).getBoolean("force_imei_bool")) {
            return getImei();
        }
        String meid = getMeid();
        if (meid != null && !meid.matches("^0*$")) {
            return meid;
        }
        loge("getDeviceId(): MEID is not initialized use ESN");
        return getEsn();
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public String getDeviceSvn() {
        if (isPhoneTypeGsm() || isPhoneTypeCdmaLte() || isPhoneTypeCdma()) {
            return this.mImeiSv;
        }
        loge("getDeviceSvn(): return 0");
        return "0";
    }

    @Override // com.android.internal.telephony.Phone
    public IsimRecords getIsimRecords() {
        return this.mIsimUiccRecords;
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public String getImei() {
        if (this.mEnable14DigitImei && !TextUtils.isEmpty(this.mImei) && this.mImei.length() > 14) {
            return this.mImei.substring(0, 14);
        }
        return this.mImei;
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public int getImeiType() {
        return this.mImeiType;
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public String getEsn() {
        if (isPhoneTypeGsm()) {
            loge("[GsmCdmaPhone] getEsn() is a CDMA method");
            return "0";
        }
        return this.mEsn;
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public String getMeid() {
        return this.mMeid;
    }

    @Override // com.android.internal.telephony.Phone
    public String getNai() {
        IccRecords iccRecords = this.mUiccController.getIccRecords(this.mPhoneId, 2);
        if (Log.isLoggable(LOG_TAG, 2)) {
            Rlog.v(LOG_TAG, "IccRecords is " + iccRecords);
        }
        if (iccRecords != null) {
            return iccRecords.getNAI();
        }
        return null;
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    @Nullable
    public String getSubscriberId() {
        IOplusDataProfileManager iOplusDataProfileManager = (IOplusDataProfileManager) OplusTelephonyFactory.getFeatureFromCache(getPhoneId(), IOplusDataProfileManager.DEFAULT);
        String imsi = iOplusDataProfileManager != null ? iOplusDataProfileManager.getImsi() : null;
        if (!TextUtils.isEmpty(imsi)) {
            return imsi;
        }
        if (isPhoneTypeCdma()) {
            return this.mSST.getImsi();
        }
        IccRecords iccRecords = this.mUiccController.getIccRecords(this.mPhoneId, 1);
        return iccRecords != null ? iccRecords.getIMSI() : imsi;
    }

    @Override // com.android.internal.telephony.Phone, com.android.internal.telephony.PhoneInternalInterface
    public ImsiEncryptionInfo getCarrierInfoForImsiEncryption(int i, boolean z) {
        TelephonyManager createForSubscriptionId = ((TelephonyManager) this.mContext.getSystemService(TelephonyManager.class)).createForSubscriptionId(getSubId());
        return CarrierInfoManager.getCarrierInfoForImsiEncryption(i, this.mContext, createForSubscriptionId.getSimOperator(), createForSubscriptionId.getSimCarrierId(), z, getSubId());
    }

    @Override // com.android.internal.telephony.Phone, com.android.internal.telephony.PhoneInternalInterface
    public void setCarrierInfoForImsiEncryption(ImsiEncryptionInfo imsiEncryptionInfo) {
        CarrierInfoManager.setCarrierInfoForImsiEncryption(imsiEncryptionInfo, this.mContext, this.mPhoneId);
        this.mCi.setCarrierInfoForImsiEncryption(imsiEncryptionInfo, null);
    }

    @Override // com.android.internal.telephony.Phone
    public void deleteCarrierInfoForImsiEncryption(int i) {
        CarrierInfoManager.deleteCarrierInfoForImsiEncryption(this.mContext, getSubId(), i);
    }

    @Override // com.android.internal.telephony.Phone
    public void deleteCarrierInfoForImsiEncryption(int i, String str) {
        CarrierInfoManager.deleteCarrierInfoForImsiEncryption(this.mContext, getSubId(), i, str);
    }

    @Override // com.android.internal.telephony.Phone
    public int getCarrierId() {
        CarrierResolver carrierResolver = this.mCarrierResolver;
        return carrierResolver != null ? carrierResolver.getCarrierId() : super.getCarrierId();
    }

    @Override // com.android.internal.telephony.Phone
    public String getCarrierName() {
        CarrierResolver carrierResolver = this.mCarrierResolver;
        return carrierResolver != null ? carrierResolver.getCarrierName() : super.getCarrierName();
    }

    @Override // com.android.internal.telephony.Phone
    public int getMNOCarrierId() {
        CarrierResolver carrierResolver = this.mCarrierResolver;
        return carrierResolver != null ? carrierResolver.getMnoCarrierId() : super.getMNOCarrierId();
    }

    @Override // com.android.internal.telephony.Phone
    public int getSpecificCarrierId() {
        CarrierResolver carrierResolver = this.mCarrierResolver;
        return carrierResolver != null ? carrierResolver.getSpecificCarrierId() : super.getSpecificCarrierId();
    }

    @Override // com.android.internal.telephony.Phone
    public String getSpecificCarrierName() {
        CarrierResolver carrierResolver = this.mCarrierResolver;
        return carrierResolver != null ? carrierResolver.getSpecificCarrierName() : super.getSpecificCarrierName();
    }

    @Override // com.android.internal.telephony.Phone
    public void resolveSubscriptionCarrierId(String str) {
        CarrierResolver carrierResolver = this.mCarrierResolver;
        if (carrierResolver != null) {
            carrierResolver.resolveSubscriptionCarrierId(str);
        }
    }

    @Override // com.android.internal.telephony.Phone
    public int getCarrierIdListVersion() {
        CarrierResolver carrierResolver = this.mCarrierResolver;
        return carrierResolver != null ? carrierResolver.getCarrierListVersion() : super.getCarrierIdListVersion();
    }

    @Override // com.android.internal.telephony.Phone
    public int getEmergencyNumberDbVersion() {
        EmergencyNumberTracker emergencyNumberTracker = getEmergencyNumberTracker();
        if (emergencyNumberTracker == null) {
            return -1;
        }
        return emergencyNumberTracker.getEmergencyNumberDbVersion();
    }

    @Override // com.android.internal.telephony.Phone, com.android.internal.telephony.PhoneInternalInterface
    public void resetCarrierKeysForImsiEncryption() {
        this.mCIM.resetCarrierKeysForImsiEncryption(this.mContext, this.mPhoneId);
    }

    @Override // com.android.internal.telephony.Phone
    public void setCarrierTestOverride(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        List<UiccAccessRule> singletonList;
        this.mCarrierResolver.setTestOverrideApn(str9);
        UiccProfile uiccProfileForPhone = this.mUiccController.getUiccProfileForPhone(getPhoneId());
        IccRecords iccRecords = null;
        if (uiccProfileForPhone != null) {
            if (str8 == null) {
                singletonList = null;
            } else if (str8.isEmpty()) {
                singletonList = Collections.emptyList();
            } else {
                singletonList = Collections.singletonList(new UiccAccessRule(IccUtils.hexStringToBytes(str8), (String) null, 0L));
            }
            uiccProfileForPhone.setTestOverrideCarrierPrivilegeRules(singletonList);
        } else {
            this.mCarrierResolver.setTestOverrideCarrierPriviledgeRule(str8);
        }
        if (isPhoneTypeGsm()) {
            iccRecords = this.mIccRecords.get();
        } else if (isPhoneTypeCdmaLte()) {
            iccRecords = this.mSimRecords;
        } else {
            loge("setCarrierTestOverride fails in CDMA only");
        }
        IccRecords iccRecords2 = iccRecords;
        if (iccRecords2 != null) {
            iccRecords2.setCarrierTestOverride(str, str2, str3, str4, str5, str6, str7);
        }
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public String getGroupIdLevel1() {
        if (isPhoneTypeGsm()) {
            IccRecords iccRecords = this.mIccRecords.get();
            if (iccRecords != null) {
                return iccRecords.getGid1();
            }
            return null;
        }
        if (isPhoneTypeCdma()) {
            loge("GID1 is not available in CDMA");
            return null;
        }
        SIMRecords sIMRecords = this.mSimRecords;
        return sIMRecords != null ? sIMRecords.getGid1() : PhoneConfigurationManager.SSSS;
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public String getGroupIdLevel2() {
        if (isPhoneTypeGsm()) {
            IccRecords iccRecords = this.mIccRecords.get();
            if (iccRecords != null) {
                return iccRecords.getGid2();
            }
            return null;
        }
        if (isPhoneTypeCdma()) {
            loge("GID2 is not available in CDMA");
            return null;
        }
        SIMRecords sIMRecords = this.mSimRecords;
        return sIMRecords != null ? sIMRecords.getGid2() : PhoneConfigurationManager.SSSS;
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public String getLine1Number() {
        String msisdnNumber = getMsisdnNumber();
        if (!TextUtils.isEmpty(msisdnNumber) || this.mGsmCdmaPhoneEx.onlyGetSimMsisdn()) {
            return msisdnNumber;
        }
        Phone phone = this.mImsPhone;
        if (phone != null) {
            return phone.getSubscriberUriNumber();
        }
        return null;
    }

    private String getMsisdnNumber() {
        if (isPhoneTypeGsm()) {
            IccRecords iccRecords = this.mIccRecords.get();
            if (iccRecords != null) {
                return iccRecords.getMsisdnNumber();
            }
            return null;
        }
        if (((CarrierConfigManager) this.mContext.getSystemService("carrier_config")).getConfigForSubId(getSubId()).getBoolean("use_usim_bool")) {
            SIMRecords sIMRecords = this.mSimRecords;
            if (sIMRecords != null) {
                return sIMRecords.getMsisdnNumber();
            }
            return null;
        }
        return this.mSST.getMdnNumber();
    }

    @Override // com.android.internal.telephony.Phone
    public String getPlmn() {
        if (isPhoneTypeGsm()) {
            IccRecords iccRecords = this.mIccRecords.get();
            if (iccRecords != null) {
                return iccRecords.getPnnHomeName();
            }
            return null;
        }
        if (isPhoneTypeCdma()) {
            loge("Plmn is not available in CDMA");
            return null;
        }
        SIMRecords sIMRecords = this.mSimRecords;
        if (sIMRecords != null) {
            return sIMRecords.getPnnHomeName();
        }
        return null;
    }

    @Override // com.android.internal.telephony.Phone
    protected void updateManualNetworkSelection(Phone.NetworkSelectMessage networkSelectMessage) {
        int subId = getSubId();
        if (SubscriptionManager.isValidSubscriptionId(subId)) {
            this.mManualNetworkSelectionPlmn = networkSelectMessage.operatorNumeric;
            return;
        }
        this.mManualNetworkSelectionPlmn = null;
        Rlog.e(LOG_TAG, "Cannot update network selection due to invalid subId " + subId);
    }

    @Override // com.android.internal.telephony.Phone
    public String getManualNetworkSelectionPlmn() {
        String str = this.mManualNetworkSelectionPlmn;
        return str == null ? PhoneConfigurationManager.SSSS : str;
    }

    @Override // com.android.internal.telephony.Phone
    protected void onSetNetworkSelectionModeCompleted() {
        this.mSST.pollState();
    }

    @Override // com.android.internal.telephony.Phone
    public String getCdmaPrlVersion() {
        return this.mSST.getPrlVersion();
    }

    @Override // com.android.internal.telephony.Phone
    public String getCdmaMin() {
        return this.mSST.getCdmaMin();
    }

    @Override // com.android.internal.telephony.Phone
    public boolean isMinInfoReady() {
        return this.mSST.isMinInfoReady();
    }

    @Override // com.android.internal.telephony.Phone
    public String getMsisdn() {
        if (isPhoneTypeGsm()) {
            IccRecords iccRecords = this.mIccRecords.get();
            if (iccRecords != null) {
                return iccRecords.getMsisdnNumber();
            }
            return null;
        }
        if (isPhoneTypeCdmaLte()) {
            SIMRecords sIMRecords = this.mSimRecords;
            if (sIMRecords != null) {
                return sIMRecords.getMsisdnNumber();
            }
            return null;
        }
        loge("getMsisdn: not expected on CDMA");
        return null;
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public String getLine1AlphaTag() {
        if (isPhoneTypeGsm()) {
            IccRecords iccRecords = this.mIccRecords.get();
            if (iccRecords != null) {
                return iccRecords.getMsisdnAlphaTag();
            }
            return null;
        }
        loge("getLine1AlphaTag: not possible in CDMA");
        return null;
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public boolean setLine1Number(String str, String str2, Message message) {
        if (isPhoneTypeGsm()) {
            IccRecords iccRecords = this.mIccRecords.get();
            if (iccRecords == null) {
                return false;
            }
            iccRecords.setMsisdnNumber(str, str2, message);
            return true;
        }
        loge("setLine1Number: not possible in CDMA");
        return false;
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void setVoiceMailNumber(String str, String str2, Message message) {
        SIMRecords sIMRecords;
        this.mVmNumber = str2;
        Message obtainMessage = obtainMessage(20, 0, 0, message);
        IccRecords iccRecords = this.mIccRecords.get();
        if (!isPhoneTypeGsm() && (sIMRecords = this.mSimRecords) != null) {
            iccRecords = sIMRecords;
        }
        if (iccRecords != null) {
            iccRecords.setVoiceMailNumber(str, this.mVmNumber, obtainMessage);
        }
    }

    @Override // com.android.internal.telephony.Phone
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public String getSystemProperty(String str, String str2) {
        if (getUnitTestMode()) {
            return null;
        }
        return TelephonyManager.getTelephonyProperty(this.mPhoneId, str, str2);
    }

    private boolean isCsRetry(Message message) {
        if (message != null) {
            return message.getData().getBoolean(Phone.CS_FALLBACK_SS, false);
        }
        return false;
    }

    private void updateSsOverCdmaSupported(@NonNull PersistableBundle persistableBundle) {
        this.mSsOverCdmaSupported = persistableBundle.getBoolean("support_ss_over_cdma_bool");
    }

    @Override // com.android.internal.telephony.Phone
    public void setN1ModeEnabled(final boolean z, @Nullable final Message message) {
        if (this.mFeatureFlags.enableCarrierConfigN1ControlAttempt2()) {
            post(new Runnable() { // from class: com.android.internal.telephony.GsmCdmaPhone$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    GsmCdmaPhone.this.lambda$setN1ModeEnabled$0(z, message);
                }
            });
        } else {
            super.setN1ModeEnabled(z, message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setN1ModeEnabled$0(boolean z, Message message) {
        if (z) {
            this.mN1ModeDisallowedReasons.remove(N1_MODE_DISALLOWED_REASON_IMS);
        } else {
            this.mN1ModeDisallowedReasons.add(N1_MODE_DISALLOWED_REASON_IMS);
        }
        if (this.mModemN1Mode == null) {
            this.mCi.isN1ModeEnabled(obtainMessage(69, message));
        } else {
            maybeUpdateModemN1Mode(message);
        }
    }

    private void maybeUpdateModemN1Mode(@Nullable Message message) {
        boolean isEmpty = this.mN1ModeDisallowedReasons.isEmpty();
        logd("N1 Mode: isModemN1Enabled=" + this.mModemN1Mode + ", wantN1Enabled=" + isEmpty);
        if (this.mModemN1Mode.booleanValue() != isEmpty) {
            this.mModemN1Mode = Boolean.valueOf(isEmpty);
            super.setN1ModeEnabled(isEmpty, obtainMessage(70, message));
        } else if (message != null) {
            AsyncResult.forMessage(message);
            message.sendToTarget();
        }
    }

    private void updateCarrierN1ModeSupported(@NonNull PersistableBundle persistableBundle) {
        if (this.mFeatureFlags.enableCarrierConfigN1ControlAttempt2() && CarrierConfigManager.isConfigForIdentifiedCarrier(persistableBundle)) {
            if (ArrayUtils.contains(persistableBundle.getIntArray("carrier_nr_availabilities_int_array"), 2)) {
                this.mN1ModeDisallowedReasons.remove(N1_MODE_DISALLOWED_REASON_CARRIER);
            } else {
                this.mN1ModeDisallowedReasons.add(N1_MODE_DISALLOWED_REASON_CARRIER);
            }
            if (this.mModemN1Mode == null) {
                this.mCi.isN1ModeEnabled(obtainMessage(69));
            } else {
                maybeUpdateModemN1Mode(null);
            }
        }
    }

    @Override // com.android.internal.telephony.Phone
    public boolean useSsOverIms(Message message) {
        boolean isUtEnabled = isUtEnabled();
        Rlog.d(LOG_TAG, "useSsOverIms: isUtEnabled()= " + isUtEnabled + " isCsRetry(onComplete))= " + isCsRetry(message));
        return isUtEnabled && !isCsRetry(message);
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void getCallForwardingOption(int i, Message message) {
        getCallForwardingOption(i, 1, message);
    }

    @Override // com.android.internal.telephony.Phone, com.android.internal.telephony.PhoneInternalInterface
    public void getCallForwardingOption(int i, int i2, Message message) {
        if (isRequestBlockedByFDN(SsData.RequestType.SS_INTERROGATION, GsmMmiCode.cfReasonToServiceType(i))) {
            AsyncResult.forMessage(message, (Object) null, new CommandException(CommandException.Error.FDN_CHECK_FAILURE));
            message.sendToTarget();
            return;
        }
        Phone phone = this.mImsPhone;
        if (useSsOverIms(message)) {
            phone.getCallForwardingOption(i, i2, message);
            return;
        }
        if (isPhoneTypeGsm()) {
            if (isValidCommandInterfaceCFReason(i)) {
                logd("requesting call forwarding query.");
                if (i == 0) {
                    message = obtainMessage(13, message);
                }
                this.mCi.queryCallForwardStatus(i, i2, null, message);
                return;
            }
            return;
        }
        if (!this.mSsOverCdmaSupported) {
            AsyncResult.forMessage(message, (Object) null, new CommandException(CommandException.Error.INVALID_STATE, "Call Forwarding over CDMA unavailable"));
        } else {
            loge("getCallForwardingOption: not possible in CDMA, just return empty result");
            AsyncResult.forMessage(message, makeEmptyCallForward(), (Throwable) null);
        }
        message.sendToTarget();
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void setCallForwardingOption(int i, int i2, String str, int i3, Message message) {
        setCallForwardingOption(i, i2, str, 1, i3, message);
    }

    @Override // com.android.internal.telephony.Phone, com.android.internal.telephony.PhoneInternalInterface
    public void setCallForwardingOption(int i, int i2, String str, int i3, int i4, Message message) {
        if (isRequestBlockedByFDN(GsmMmiCode.cfActionToRequestType(i), GsmMmiCode.cfReasonToServiceType(i2))) {
            AsyncResult.forMessage(message, (Object) null, new CommandException(CommandException.Error.FDN_CHECK_FAILURE));
            message.sendToTarget();
            return;
        }
        String handlePreCheckCFDialingNumber = this.mGsmCdmaPhoneEx.handlePreCheckCFDialingNumber(str);
        Phone phone = this.mImsPhone;
        if (useSsOverIms(message)) {
            phone.setCallForwardingOption(i, i2, handlePreCheckCFDialingNumber, i3, i4, message);
            return;
        }
        if (isPhoneTypeGsm()) {
            if (isValidCommandInterfaceCFAction(i) && isValidCommandInterfaceCFReason(i2)) {
                if (i2 == 0) {
                    message = obtainMessage(12, isCfEnable(i) ? 1 : 0, 0, new Cfu(handlePreCheckCFDialingNumber, message));
                }
                this.mCi.setCallForward(i, i2, i3, handlePreCheckCFDialingNumber, i4, message);
                return;
            }
            return;
        }
        if (this.mSsOverCdmaSupported) {
            String callForwardingPrefixAndNumber = CdmaMmiCode.getCallForwardingPrefixAndNumber(i, i2, GsmCdmaConnection.formatDialString(handlePreCheckCFDialingNumber));
            loge("setCallForwardingOption: dial for set call forwarding prefixWithNumber= " + callForwardingPrefixAndNumber + " number= " + handlePreCheckCFDialingNumber);
            PhoneAccountHandle subscriptionIdToPhoneAccountHandle = subscriptionIdToPhoneAccountHandle(getSubId());
            Bundle bundle = new Bundle();
            bundle.putParcelable("android.telecom.extra.PHONE_ACCOUNT_HANDLE", subscriptionIdToPhoneAccountHandle);
            ((TelecomManager) this.mContext.getSystemService(TelecomManager.class)).placeCall(Uri.fromParts("tel", callForwardingPrefixAndNumber, null), bundle);
            AsyncResult.forMessage(message, 255, (Throwable) null);
            message.sendToTarget();
            return;
        }
        loge("setCallForwardingOption: SS over CDMA not supported, can not complete");
        AsyncResult.forMessage(message, 255, (Throwable) null);
        message.sendToTarget();
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void getCallBarring(String str, String str2, Message message, int i) {
        if (isRequestBlockedByFDN(SsData.RequestType.SS_INTERROGATION, GsmMmiCode.cbFacilityToServiceType(str))) {
            AsyncResult.forMessage(message, (Object) null, new CommandException(CommandException.Error.FDN_CHECK_FAILURE));
            message.sendToTarget();
            return;
        }
        Phone phone = this.mImsPhone;
        if (useSsOverIms(message)) {
            phone.getCallBarring(str, str2, message, i);
        } else if (isPhoneTypeGsm()) {
            this.mCi.queryFacilityLock(str, str2, i, message);
        } else {
            loge("getCallBarringOption: not possible in CDMA");
        }
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void setCallBarring(String str, boolean z, String str2, Message message, int i) {
        SsData.RequestType requestType;
        if (z) {
            requestType = SsData.RequestType.SS_ACTIVATION;
        } else {
            requestType = SsData.RequestType.SS_DEACTIVATION;
        }
        if (isRequestBlockedByFDN(requestType, GsmMmiCode.cbFacilityToServiceType(str))) {
            AsyncResult.forMessage(message, (Object) null, new CommandException(CommandException.Error.FDN_CHECK_FAILURE));
            message.sendToTarget();
            return;
        }
        Phone phone = this.mImsPhone;
        if (useSsOverIms(message)) {
            phone.setCallBarring(str, z, str2, message, i);
        } else if (isPhoneTypeGsm()) {
            this.mCi.setFacilityLock(str, z, str2, i, message);
        } else {
            loge("setCallBarringOption: not possible in CDMA");
        }
    }

    public void changeCallBarringPassword(String str, String str2, String str3, Message message) {
        if (FdnUtils.isSuppServiceRequestBlockedByFdn(this.mPhoneId, GsmMmiCode.getControlStringsForPwd(SsData.RequestType.SS_REGISTRATION, GsmMmiCode.cbFacilityToServiceType(str)), getCountryIso())) {
            AsyncResult.forMessage(message, (Object) null, new CommandException(CommandException.Error.FDN_CHECK_FAILURE));
            message.sendToTarget();
            return;
        }
        if (isPhoneTypeGsm()) {
            Phone phone = this.mImsPhone;
            if (phone != null && ((ImsPhone) phone).getWrapper().isInCall()) {
                AsyncResult.forMessage(message, (Object) null, new CommandException(CommandException.Error.GENERIC_FAILURE));
                message.sendToTarget();
                return;
            } else {
                this.mCi.changeBarringPassword(str, str2, str3, message);
                return;
            }
        }
        loge("changeCallBarringPassword: not possible in CDMA");
        AsyncResult.forMessage(message, (Object) null, new CommandException(CommandException.Error.REQUEST_NOT_SUPPORTED));
        message.sendToTarget();
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void getOutgoingCallerIdDisplay(Message message) {
        if (isRequestBlockedByFDN(SsData.RequestType.SS_INTERROGATION, SsData.ServiceType.SS_CLIR)) {
            AsyncResult.forMessage(message, (Object) null, new CommandException(CommandException.Error.FDN_CHECK_FAILURE));
            message.sendToTarget();
            return;
        }
        Phone phone = this.mImsPhone;
        if (useSsOverIms(message)) {
            phone.getOutgoingCallerIdDisplay(message);
        } else {
            if (isPhoneTypeGsm()) {
                this.mCi.getCLIR(message);
                return;
            }
            loge("getOutgoingCallerIdDisplay: not possible in CDMA");
            AsyncResult.forMessage(message, (Object) null, new CommandException(CommandException.Error.REQUEST_NOT_SUPPORTED));
            message.sendToTarget();
        }
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void setOutgoingCallerIdDisplay(int i, Message message) {
        if (isRequestBlockedByFDN(GsmMmiCode.clirModeToRequestType(i), SsData.ServiceType.SS_CLIR)) {
            AsyncResult.forMessage(message, (Object) null, new CommandException(CommandException.Error.FDN_CHECK_FAILURE));
            message.sendToTarget();
            return;
        }
        Phone phone = this.mImsPhone;
        if (useSsOverIms(message)) {
            phone.setOutgoingCallerIdDisplay(i, message);
        } else {
            if (isPhoneTypeGsm()) {
                this.mCi.setCLIR(i, obtainMessage(18, i, 0, message));
                return;
            }
            loge("setOutgoingCallerIdDisplay: not possible in CDMA");
            AsyncResult.forMessage(message, (Object) null, new CommandException(CommandException.Error.REQUEST_NOT_SUPPORTED));
            message.sendToTarget();
        }
    }

    @Override // com.android.internal.telephony.Phone
    public void queryCLIP(Message message) {
        if (isRequestBlockedByFDN(SsData.RequestType.SS_INTERROGATION, SsData.ServiceType.SS_CLIP)) {
            AsyncResult.forMessage(message, (Object) null, new CommandException(CommandException.Error.FDN_CHECK_FAILURE));
            message.sendToTarget();
            return;
        }
        Phone phone = this.mImsPhone;
        if (useSsOverIms(message)) {
            phone.queryCLIP(message);
        } else {
            if (isPhoneTypeGsm()) {
                this.mCi.queryCLIP(message);
                return;
            }
            loge("queryCLIP: not possible in CDMA");
            AsyncResult.forMessage(message, (Object) null, new CommandException(CommandException.Error.REQUEST_NOT_SUPPORTED));
            message.sendToTarget();
        }
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void getCallWaiting(Message message) {
        if (isRequestBlockedByFDN(SsData.RequestType.SS_INTERROGATION, SsData.ServiceType.SS_WAIT)) {
            AsyncResult.forMessage(message, (Object) null, new CommandException(CommandException.Error.FDN_CHECK_FAILURE));
            message.sendToTarget();
            return;
        }
        if (this.mCallWaitingController.getCallWaiting(message)) {
            return;
        }
        Phone phone = this.mImsPhone;
        if (useSsOverIms(message)) {
            phone.getCallWaiting(message);
            return;
        }
        if (isPhoneTypeGsm()) {
            this.mCi.queryCallWaiting(0, message);
            return;
        }
        if (!this.mSsOverCdmaSupported) {
            AsyncResult.forMessage(message, (Object) null, new CommandException(CommandException.Error.INVALID_STATE, "Call Waiting over CDMA unavailable"));
        } else {
            AsyncResult.forMessage(message, new int[]{255, 0}, (Throwable) null);
        }
        message.sendToTarget();
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void setCallWaiting(boolean z, Message message) {
        PersistableBundle configForSubId = ((CarrierConfigManager) getContext().getSystemService("carrier_config")).getConfigForSubId(getSubId());
        setCallWaiting(z, configForSubId != null ? configForSubId.getInt("call_waiting_service_class_int", 1) : 1, message);
    }

    @Override // com.android.internal.telephony.Phone
    public void setCallWaiting(boolean z, int i, Message message) {
        SsData.RequestType requestType;
        if (z) {
            requestType = SsData.RequestType.SS_ACTIVATION;
        } else {
            requestType = SsData.RequestType.SS_DEACTIVATION;
        }
        if (isRequestBlockedByFDN(requestType, SsData.ServiceType.SS_WAIT)) {
            AsyncResult.forMessage(message, (Object) null, new CommandException(CommandException.Error.FDN_CHECK_FAILURE));
            message.sendToTarget();
            return;
        }
        if (this.mCallWaitingController.setCallWaiting(z, i, message)) {
            return;
        }
        Phone phone = this.mImsPhone;
        if (useSsOverIms(message)) {
            phone.setCallWaiting(z, message);
            return;
        }
        if (isPhoneTypeGsm()) {
            this.mCi.setCallWaiting(z, i, message);
            return;
        }
        if (this.mSsOverCdmaSupported) {
            String callWaitingPrefix = CdmaMmiCode.getCallWaitingPrefix(z);
            Rlog.i(LOG_TAG, "setCallWaiting in CDMA : dial for set call waiting prefix= " + callWaitingPrefix);
            PhoneAccountHandle subscriptionIdToPhoneAccountHandle = subscriptionIdToPhoneAccountHandle(getSubId());
            Bundle bundle = new Bundle();
            bundle.putParcelable("android.telecom.extra.PHONE_ACCOUNT_HANDLE", subscriptionIdToPhoneAccountHandle);
            ((TelecomManager) this.mContext.getSystemService(TelecomManager.class)).placeCall(Uri.fromParts("tel", callWaitingPrefix, null), bundle);
            AsyncResult.forMessage(message, 255, (Throwable) null);
            message.sendToTarget();
            return;
        }
        loge("setCallWaiting: SS over CDMA not supported, can not complete");
        AsyncResult.forMessage(message, 255, (Throwable) null);
        message.sendToTarget();
    }

    @Override // com.android.internal.telephony.Phone
    public int getTerminalBasedCallWaitingState(boolean z) {
        return this.mCallWaitingController.getTerminalBasedCallWaitingState(z);
    }

    @Override // com.android.internal.telephony.Phone
    public void setTerminalBasedCallWaitingStatus(int i) {
        Phone phone = this.mImsPhone;
        if (phone != null) {
            phone.setTerminalBasedCallWaitingStatus(i);
        }
    }

    @Override // com.android.internal.telephony.Phone
    public void setTerminalBasedCallWaitingSupported(boolean z) {
        this.mCallWaitingController.setTerminalBasedCallWaitingSupported(z);
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void getAvailableNetworks(Message message) {
        if (isPhoneTypeGsm() || isPhoneTypeCdmaLte()) {
            ((IOplusNetworkManager) OplusTelephonyFactory.getInstance().getFeature(IOplusNetworkManager.DEFAULT, new Object[0])).setManualSearchingStatus(true);
            this.mCi.getAvailableNetworks(obtainMessage(51, message));
        } else {
            loge("getAvailableNetworks: not possible in CDMA");
            AsyncResult.forMessage(message, (Object) null, new CommandException(CommandException.Error.REQUEST_NOT_SUPPORTED));
            message.sendToTarget();
        }
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void startNetworkScan(NetworkScanRequest networkScanRequest, Message message) {
        if (this.mGsmCdmaPhoneEx.isManualSelectNetworksAllowed(this.mSST)) {
            this.mCi.startNetworkScan(networkScanRequest, message);
            return;
        }
        loge("startNetworkScan: not possible in CDMA");
        AsyncResult.forMessage(message, (Object) null, new CommandException(CommandException.Error.REQUEST_NOT_SUPPORTED));
        message.sendToTarget();
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void stopNetworkScan(Message message) {
        this.mCi.stopNetworkScan(message);
    }

    @Override // com.android.internal.telephony.Phone
    public void setTTYMode(int i, Message message) {
        super.setTTYMode(i, message);
        Phone phone = this.mImsPhone;
        if (phone != null) {
            phone.setTTYMode(i, message);
        }
    }

    @Override // com.android.internal.telephony.Phone
    public void setUiTTYMode(int i, Message message) {
        Phone phone = this.mImsPhone;
        if (phone != null) {
            phone.setUiTTYMode(i, message);
        }
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void setMute(boolean z) {
        this.mCT.setMute(z);
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public boolean getMute() {
        return this.mCT.getMute();
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void updateServiceLocation(WorkSource workSource) {
        this.mSST.enableSingleLocationUpdate(workSource);
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void enableLocationUpdates() {
        this.mSST.enableLocationUpdates();
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void disableLocationUpdates() {
        this.mSST.disableLocationUpdates();
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public boolean getDataRoamingEnabled() {
        return getDataSettingsManager().isDataRoamingEnabled();
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void setDataRoamingEnabled(boolean z) {
        getDataSettingsManager().setDataRoamingEnabled(z);
    }

    @Override // com.android.internal.telephony.Phone
    public void registerForCdmaOtaStatusChange(Handler handler, int i, Object obj) {
        this.mCi.registerForCdmaOtaProvision(handler, i, obj);
    }

    @Override // com.android.internal.telephony.Phone
    public void unregisterForCdmaOtaStatusChange(Handler handler) {
        this.mCi.unregisterForCdmaOtaProvision(handler);
    }

    @Override // com.android.internal.telephony.Phone
    public void registerForSubscriptionInfoReady(Handler handler, int i, Object obj) {
        this.mSST.registerForSubscriptionInfoReady(handler, i, obj);
    }

    @Override // com.android.internal.telephony.Phone
    public void unregisterForSubscriptionInfoReady(Handler handler) {
        this.mSST.unregisterForSubscriptionInfoReady(handler);
    }

    @Override // com.android.internal.telephony.Phone
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public void setOnEcbModeExitResponse(Handler handler, int i, Object obj) {
        this.mEcbmHandler.setOnEcbModeExitResponse(handler, i, obj);
    }

    @Override // com.android.internal.telephony.Phone
    public void unsetOnEcbModeExitResponse(Handler handler) {
        this.mEcbmHandler.unsetOnEcbModeExitResponse(handler);
    }

    @Override // com.android.internal.telephony.Phone
    public void registerForCallWaiting(Handler handler, int i, Object obj) {
        GsmCdmaCallTracker gsmCdmaCallTracker = this.mCT;
        if (gsmCdmaCallTracker != null) {
            gsmCdmaCallTracker.registerForCallWaiting(handler, i, obj);
        }
    }

    @Override // com.android.internal.telephony.Phone
    public void unregisterForCallWaiting(Handler handler) {
        GsmCdmaCallTracker gsmCdmaCallTracker = this.mCT;
        if (gsmCdmaCallTracker != null) {
            gsmCdmaCallTracker.unregisterForCallWaiting(handler);
        }
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public boolean isUserDataEnabled() {
        return getDataSettingsManager().isDataEnabledForReason(0);
    }

    public void onMMIDone(MmiCode mmiCode) {
        if (this.mPendingMMIs.remove(mmiCode) || (isPhoneTypeGsm() && (mmiCode.isUssdRequest() || ((GsmMmiCode) mmiCode).isSsInfo()))) {
            ResultReceiver ussdCallbackReceiver = mmiCode.getUssdCallbackReceiver();
            if (ussdCallbackReceiver != null) {
                Rlog.i(LOG_TAG, "onMMIDone: invoking callback: " + mmiCode);
                sendUssdResponse(mmiCode.getDialString(), mmiCode.getMessage(), mmiCode.getState() == MmiCode.State.COMPLETE ? 100 : -1, ussdCallbackReceiver);
                return;
            }
            Rlog.i(LOG_TAG, "onMMIDone: notifying registrants: " + mmiCode);
            this.mMmiCompleteRegistrants.notifyRegistrants(new AsyncResult((Object) null, mmiCode, (Throwable) null));
            return;
        }
        Rlog.i(LOG_TAG, "onMMIDone: invalid response or already handled; ignoring: " + mmiCode);
    }

    public boolean supports3gppCallForwardingWhileRoaming() {
        PersistableBundle configForSubId = ((CarrierConfigManager) getContext().getSystemService("carrier_config")).getConfigForSubId(getSubId());
        if (configForSubId != null) {
            return configForSubId.getBoolean("support_3gpp_call_forwarding_while_roaming_bool", true);
        }
        return true;
    }

    private void onNetworkInitiatedUssd(MmiCode mmiCode) {
        Rlog.v(LOG_TAG, "onNetworkInitiatedUssd: mmi=" + mmiCode);
        this.mMmiCompleteRegistrants.notifyRegistrants(new AsyncResult((Object) null, mmiCode, (Throwable) null));
    }

    private void onIncomingUSSD(int i, String str) {
        GsmMmiCode gsmMmiCode;
        if (!isPhoneTypeGsm()) {
            loge("onIncomingUSSD: not expected on GSM");
        }
        int i2 = 0;
        boolean z = i == 1;
        boolean z2 = (i == 0 || i == 1) ? false : true;
        boolean z3 = i == 2;
        int size = this.mPendingMMIs.size();
        while (true) {
            if (i2 >= size) {
                gsmMmiCode = null;
                break;
            } else {
                if (((GsmMmiCode) this.mPendingMMIs.get(i2)).isPendingUSSD()) {
                    gsmMmiCode = (GsmMmiCode) this.mPendingMMIs.get(i2);
                    break;
                }
                i2++;
            }
        }
        if (gsmMmiCode != null) {
            if (z3) {
                gsmMmiCode.onUssdRelease();
                return;
            } else if (z2) {
                gsmMmiCode.onUssdFinishedError();
                return;
            } else {
                gsmMmiCode.onUssdFinished(str, z);
                return;
            }
        }
        if (!z2 && !TextUtils.isEmpty(str)) {
            onNetworkInitiatedUssd(GsmMmiCode.newNetworkInitiatedUssd(str, z, this, this.mUiccApplication.get()));
        } else {
            if (!z2 || z3) {
                return;
            }
            GsmMmiCode.newNetworkInitiatedUssd(str, true, this, this.mUiccApplication.get()).onUssdFinishedError();
        }
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private void syncClirSetting() {
        if (hasCalling()) {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(getContext());
            migrateClirSettingIfNeeded(defaultSharedPreferences);
            int i = defaultSharedPreferences.getInt(Phone.CLIR_KEY + getSubId(), -1);
            Rlog.i(LOG_TAG, "syncClirSetting: clir_sub_key" + getSubId() + "=" + i);
            if (i >= 0) {
                this.mCi.setCLIR(i, null);
            } else {
                this.mCi.setCLIR(0, null);
            }
            this.mGsmCdmaPhoneEx.syncClirSetting(i);
        }
    }

    private void migrateClirSettingIfNeeded(SharedPreferences sharedPreferences) {
        int i = sharedPreferences.getInt("clir_key" + getPhoneId(), -1);
        if (i >= 0) {
            Rlog.i(LOG_TAG, "Migrate CLIR setting: value=" + i + ", clir_key" + getPhoneId() + " -> " + Phone.CLIR_KEY + getSubId());
            SharedPreferences.Editor edit = sharedPreferences.edit();
            StringBuilder sb = new StringBuilder();
            sb.append(Phone.CLIR_KEY);
            sb.append(getSubId());
            edit.putInt(sb.toString(), i);
            edit.remove("clir_key" + getPhoneId()).commit();
        }
    }

    private void handleRadioAvailable() {
        this.mCi.getBasebandVersion(obtainMessage(6));
        this.mCi.getImei(obtainMessage(67));
        this.mCi.getDeviceIdentity(obtainMessage(21));
        this.mCi.getRadioCapability(obtainMessage(35));
        this.mCi.areUiccApplicationsEnabled(obtainMessage(55));
        this.mCi.setSuppServiceNotifications(true, null);
        handleNullCipherEnabledChange();
        handleIdentifierDisclosureNotificationPreferenceChange();
        handleNullCipherNotificationPreferenceChanged();
    }

    private void handleRadioOn() {
        this.mCi.getVoiceRadioTechnology(obtainMessage(40));
        if (!isPhoneTypeGsm()) {
            this.mCdmaSubscriptionSource = this.mCdmaSSM.getCdmaSubscriptionSource();
        }
        this.mGsmCdmaPhoneEx.resetImsSS(this.mImsPhone);
    }

    private void handleRadioOffOrNotAvailable() {
        if (isPhoneTypeGsm()) {
            for (int size = this.mPendingMMIs.size() - 1; size >= 0; size--) {
                if (((GsmMmiCode) this.mPendingMMIs.get(size)).isPendingUSSD()) {
                    ((GsmMmiCode) this.mPendingMMIs.get(size)).onUssdFinishedError();
                }
            }
        }
        this.mRadioOffOrNotAvailableRegistrants.notifyRegistrants();
    }

    private void handleRadioPowerStateChange() {
        int radioState = this.mCi.getRadioState();
        Rlog.d(LOG_TAG, "handleRadioPowerStateChange, state= " + radioState);
        this.mNotifier.notifyRadioPowerStateChanged(this, radioState);
        TelephonyMetrics.getInstance().writeRadioState(this.mPhoneId, radioState);
    }

    @Override // com.android.internal.telephony.Phone, android.os.Handler
    public void handleMessage(Message message) {
        Object obj;
        Object obj2;
        Phone phone;
        Object obj3;
        Object obj4;
        CellularIdentifierDisclosureNotifier cellularIdentifierDisclosureNotifier;
        NullCipherNotifier nullCipherNotifier;
        Pair pair;
        Object obj5;
        int i = message.what;
        if (i == 1) {
            handleRadioAvailable();
            return;
        }
        if (i == 2) {
            logd("Event EVENT_SSN Received");
            if (isPhoneTypeGsm()) {
                AsyncResult asyncResult = (AsyncResult) message.obj;
                this.mSsnRegistrants.notifyRegistrants(asyncResult);
                return;
            }
            return;
        }
        if (i == 3) {
            updateCurrentCarrierInProvider();
            String vmSimImsi = getVmSimImsi();
            String subscriberId = getSubscriberId();
            if ((!isPhoneTypeGsm() || vmSimImsi != null) && subscriberId != null && !subscriberId.equals(vmSimImsi)) {
                storeVoiceMailNumber(null);
                setVmSimImsi(null);
                setVideoCallForwardingPreference(false);
            }
            updateVoiceMail();
            this.mSimRecordsLoadedRegistrants.notifyRegistrants();
            return;
        }
        if (i == 5) {
            logd("Event EVENT_RADIO_ON Received");
            handleRadioOn();
            return;
        }
        if (i == 6) {
            AsyncResult asyncResult2 = (AsyncResult) message.obj;
            if (asyncResult2.exception != null) {
                return;
            }
            logd("Baseband version: " + asyncResult2.result);
            String str = (String) asyncResult2.result;
            if (str != null) {
                int length = str.length();
                TelephonyManager from = TelephonyManager.from(this.mContext);
                int phoneId = getPhoneId();
                if (length > 45) {
                    str = str.substring(length - 45, length);
                }
                from.setBasebandVersionForPhone(phoneId, str);
                return;
            }
            return;
        }
        if (i == 7) {
            String[] strArr = (String[]) ((AsyncResult) message.obj).result;
            if (strArr.length > 1) {
                try {
                    onIncomingUSSD(Integer.parseInt(strArr[0]), strArr[1]);
                    return;
                } catch (NumberFormatException unused) {
                    Rlog.w(LOG_TAG, "error parsing USSD");
                    return;
                }
            }
            return;
        }
        if (i == 8) {
            logd("Event EVENT_RADIO_OFF_OR_NOT_AVAILABLE Received");
            handleRadioOffOrNotAvailable();
            return;
        }
        if (i == 12) {
            AsyncResult asyncResult3 = (AsyncResult) message.obj;
            Cfu cfu = (Cfu) asyncResult3.userObj;
            if (asyncResult3.exception == null) {
                setVoiceCallForwardingFlag(1, message.arg1 == 1, cfu.mSetCfNumber);
            }
            Message message2 = cfu.mOnComplete;
            if (message2 != null) {
                AsyncResult.forMessage(message2, asyncResult3.result, asyncResult3.exception);
                cfu.mOnComplete.sendToTarget();
                return;
            }
            return;
        }
        if (i == 13) {
            AsyncResult asyncResult4 = (AsyncResult) message.obj;
            if (asyncResult4.exception == null) {
                handleCfuQueryResult((CallForwardInfo[]) asyncResult4.result);
            }
            Message message3 = (Message) asyncResult4.userObj;
            if (message3 != null) {
                AsyncResult.forMessage(message3, asyncResult4.result, asyncResult4.exception);
                message3.sendToTarget();
                return;
            }
            return;
        }
        if (i == 35) {
            AsyncResult asyncResult5 = (AsyncResult) message.obj;
            RadioCapability radioCapability = (RadioCapability) asyncResult5.result;
            if (asyncResult5.exception != null) {
                Rlog.d(LOG_TAG, "get phone radio capability fail, no need to change mRadioCapability");
            } else {
                radioCapabilityUpdated(radioCapability, false);
            }
            Rlog.d(LOG_TAG, "EVENT_GET_RADIO_CAPABILITY: phone rc: " + radioCapability);
            return;
        }
        if (i == 36) {
            AsyncResult asyncResult6 = (AsyncResult) message.obj;
            logd("Event EVENT_SS received");
            if (isPhoneTypeGsm()) {
                new GsmMmiCode(this, this.mUiccApplication.get()).processSsData(asyncResult6);
                return;
            }
            return;
        }
        if (i == 100) {
            logd("Event EVENT_ESSENTIAL_SIM_RECORDS_LOADED Received");
            handleEssentialRecordsLoaded();
            return;
        }
        if (i != 101) {
            switch (i) {
                case 18:
                    AsyncResult asyncResult7 = (AsyncResult) message.obj;
                    if (asyncResult7.exception == null) {
                        saveClirSetting(message.arg1);
                    }
                    Message message4 = (Message) asyncResult7.userObj;
                    if (message4 != null) {
                        AsyncResult.forMessage(message4, asyncResult7.result, asyncResult7.exception);
                        message4.sendToTarget();
                        return;
                    }
                    return;
                case 19:
                    logd("Event EVENT_REGISTERED_TO_NETWORK Received");
                    if (isPhoneTypeGsm()) {
                        syncClirSetting();
                        return;
                    }
                    return;
                case 20:
                    AsyncResult asyncResult8 = (AsyncResult) message.obj;
                    if (((isPhoneTypeGsm() || this.mSimRecords != null) && IccVmNotSupportedException.class.isInstance(asyncResult8.exception)) || (!isPhoneTypeGsm() && this.mSimRecords == null && IccException.class.isInstance(asyncResult8.exception))) {
                        storeVoiceMailNumber(this.mVmNumber);
                        asyncResult8.exception = null;
                    }
                    Message message5 = (Message) asyncResult8.userObj;
                    if (message5 != null) {
                        AsyncResult.forMessage(message5, asyncResult8.result, asyncResult8.exception);
                        message5.sendToTarget();
                        return;
                    }
                    return;
                case 21:
                    AsyncResult asyncResult9 = (AsyncResult) message.obj;
                    if (asyncResult9.exception != null) {
                        return;
                    }
                    String[] strArr2 = (String[]) asyncResult9.result;
                    if (TextUtils.isEmpty(this.mImei)) {
                        this.mImei = strArr2[0];
                        this.mImeiSv = strArr2[1];
                    }
                    this.mEsn = strArr2[2];
                    String str2 = strArr2[3];
                    this.mMeid = str2;
                    if (TextUtils.isEmpty(str2) || !this.mMeid.matches("^0*$")) {
                        return;
                    }
                    logd("EVENT_GET_DEVICE_IDENTITY_DONE: set mMeid to null");
                    this.mMeid = null;
                    return;
                case 22:
                    logd("Event EVENT_RUIM_RECORDS_LOADED Received");
                    updateCurrentCarrierInProvider();
                    return;
                default:
                    switch (i) {
                        case 25:
                            handleEnterEmergencyCallbackMode(message);
                            return;
                        case 26:
                            handleExitEmergencyCallbackMode(message);
                            return;
                        case 27:
                            logd("EVENT_CDMA_SUBSCRIPTION_SOURCE_CHANGED");
                            this.mCdmaSubscriptionSource = this.mCdmaSSM.getCdmaSubscriptionSource();
                            return;
                        case 28:
                            AsyncResult asyncResult10 = (AsyncResult) message.obj;
                            if (this.mSST.mSS.getIsManualSelection()) {
                                setNetworkSelectionModeAutomatic((Message) asyncResult10.result);
                                logd("SET_NETWORK_SELECTION_AUTOMATIC: set to automatic");
                                return;
                            } else {
                                logd("SET_NETWORK_SELECTION_AUTOMATIC: already automatic, ignore");
                                return;
                            }
                        case 29:
                            processIccRecordEvents(((Integer) ((AsyncResult) message.obj).result).intValue());
                            return;
                        default:
                            switch (i) {
                                case 39:
                                case 40:
                                    String str3 = i == 39 ? "EVENT_VOICE_RADIO_TECH_CHANGED" : "EVENT_REQUEST_VOICE_RADIO_TECH_DONE";
                                    AsyncResult asyncResult11 = (AsyncResult) message.obj;
                                    if (asyncResult11.exception == null) {
                                        Object obj6 = asyncResult11.result;
                                        if (obj6 != null && ((int[]) obj6).length != 0) {
                                            int i2 = ((int[]) obj6)[0];
                                            logd(str3 + ": newVoiceTech=" + i2);
                                            phoneObjectUpdater(i2);
                                            return;
                                        }
                                        loge(str3 + ": has no tech!");
                                        return;
                                    }
                                    loge(str3 + ": exception=" + asyncResult11.exception);
                                    return;
                                case 41:
                                    AsyncResult asyncResult12 = (AsyncResult) message.obj;
                                    if (asyncResult12.exception == null && (obj = asyncResult12.result) != null) {
                                        this.mRilVersion = ((Integer) obj).intValue();
                                        return;
                                    } else {
                                        logd("Unexpected exception on EVENT_RIL_CONNECTED");
                                        this.mRilVersion = -1;
                                        return;
                                    }
                                case 42:
                                    phoneObjectUpdater(message.arg1);
                                    return;
                                case 43:
                                    if (!isPhoneTypeGsm()) {
                                        ((IOplusUiccManager) OplusTelephonyFactory.getInstance().getFeature(IOplusUiccManager.DEFAULT, new Object[0])).updateNumberForSubInfo(this.mContext, getSubId());
                                    }
                                    if (!this.mContext.getResources().getBoolean(17891928)) {
                                        this.mCi.getVoiceRadioTechnology(obtainMessage(40));
                                    }
                                    PersistableBundle configForSubId = ((CarrierConfigManager) getContext().getSystemService("carrier_config")).getConfigForSubId(getSubId());
                                    if (configForSubId != null) {
                                        this.mEnable14DigitImei = configForSubId.getBoolean("config_enable_display_14digit_imei");
                                        updateBroadcastEmergencyCallStateChangesAfterCarrierConfigChanged(configForSubId);
                                        updateCdmaRoamingSettingsAfterCarrierConfigChanged(configForSubId);
                                        if (hasCalling()) {
                                            updateNrSettingsAfterCarrierConfigChanged(configForSubId);
                                            updateVoNrSettings(configForSubId);
                                        }
                                        updateSsOverCdmaSupported(configForSubId);
                                        updateCarrierN1ModeSupported(configForSubId);
                                    } else {
                                        loge("Failed to retrieve a carrier config bundle for subId=" + getSubId());
                                    }
                                    loadAllowedNetworksFromSubscriptionDatabase();
                                    this.mCi.getRadioCapability(obtainMessage(35));
                                    return;
                                case 44:
                                    logd("cdma_roaming_mode change is done");
                                    return;
                                case 45:
                                    logd("Event EVENT_MODEM_RESET Received isInEcm = " + this.mEcbmHandler.isInEcm());
                                    if (this.mEcbmHandler.isInEcm()) {
                                        this.mEcbmHandler.handleExitEmergencyCallbackMode(this.mPhoneId);
                                    }
                                    this.mInterfaceImpl.handleModemReset();
                                    return;
                                case 46:
                                    Pair pair2 = (Pair) ((AsyncResult) message.obj).result;
                                    onVoiceRegStateOrRatChanged(((Integer) pair2.first).intValue(), ((Integer) pair2.second).intValue());
                                    return;
                                case 47:
                                    logd("EVENT EVENT_RADIO_STATE_CHANGED");
                                    handleRadioPowerStateChange();
                                    return;
                                case 48:
                                    getDataSettingsManager().setDataEnabled(2, ((Boolean) ((AsyncResult) message.obj).result).booleanValue(), this.mContext.getOpPackageName());
                                    return;
                                default:
                                    switch (i) {
                                        case 51:
                                            AsyncResult asyncResult13 = (AsyncResult) message.obj;
                                            if (asyncResult13.exception == null && (obj2 = asyncResult13.result) != null && this.mSST != null) {
                                                ArrayList arrayList = new ArrayList();
                                                for (OperatorInfo operatorInfo : (List) obj2) {
                                                    if (OperatorInfo.State.CURRENT == operatorInfo.getState()) {
                                                        arrayList.add(new OperatorInfo(this.mSST.filterOperatorNameByPattern(operatorInfo.getOperatorAlphaLong()), this.mSST.filterOperatorNameByPattern(operatorInfo.getOperatorAlphaShort()), operatorInfo.getOperatorNumeric(), operatorInfo.getState()));
                                                    } else {
                                                        arrayList.add(operatorInfo);
                                                    }
                                                }
                                                asyncResult13.result = arrayList;
                                            }
                                            Message message6 = (Message) asyncResult13.userObj;
                                            if (message6 != null) {
                                                AsyncResult.forMessage(message6, asyncResult13.result, asyncResult13.exception);
                                                message6.sendToTarget();
                                                return;
                                            }
                                            return;
                                        case 65:
                                            logd("EVENT_IMS_DEREGISTRATION_TRIGGERED");
                                            AsyncResult asyncResult14 = (AsyncResult) message.obj;
                                            Throwable th = asyncResult14.exception;
                                            if (th == null) {
                                                this.mImsPhone.triggerImsDeregistration(((int[]) asyncResult14.result)[0]);
                                                return;
                                            } else {
                                                Rlog.e(LOG_TAG, "Unexpected unsol with exception", th);
                                                return;
                                            }
                                        case 66:
                                            logd("EVENT_SET_NULL_CIPHER_AND_INTEGRITY_DONE");
                                            this.mIsNullCipherAndIntegritySupported = doesResultIndicateModemSupport((AsyncResult) message.obj);
                                            return;
                                        case TelephonyProto.RilErrno.RIL_E_INVALID_RESPONSE /* 67 */:
                                            parseImeiInfo(message);
                                            return;
                                        case 68:
                                            logd("EVENT_TRIGGER_NOTIFY_ANBR");
                                            AsyncResult asyncResult15 = (AsyncResult) message.obj;
                                            if (asyncResult15.exception != null || (phone = this.mImsPhone) == null) {
                                                return;
                                            }
                                            Object obj7 = asyncResult15.result;
                                            phone.triggerNotifyAnbr(((int[]) obj7)[0], ((int[]) obj7)[1], ((int[]) obj7)[2]);
                                            return;
                                        case CallFailCause.REQUESTED_FACILITY_NOT_IMPLEMENTED /* 69 */:
                                            logd("EVENT_GET_N1_MODE_ENABLED_DONE");
                                            AsyncResult asyncResult16 = (AsyncResult) message.obj;
                                            if (asyncResult16 == null || asyncResult16.exception != null || (obj3 = asyncResult16.result) == null || !(obj3 instanceof Boolean)) {
                                                Rlog.e(LOG_TAG, "Failed to Retrieve N1 Mode", asyncResult16.exception);
                                                Object obj8 = asyncResult16.userObj;
                                                if (obj8 instanceof Message) {
                                                    Message message7 = (Message) obj8;
                                                    AsyncResult.forMessage(message7, (Object) null, asyncResult16.exception);
                                                    message7.sendToTarget();
                                                    return;
                                                }
                                                return;
                                            }
                                            this.mModemN1Mode = (Boolean) obj3;
                                            maybeUpdateModemN1Mode((Message) asyncResult16.userObj);
                                            return;
                                        case 70:
                                            logd("EVENT_SET_N1_MODE_ENABLED_DONE");
                                            AsyncResult asyncResult17 = (AsyncResult) message.obj;
                                            if (asyncResult17 == null || asyncResult17.exception != null) {
                                                Rlog.e(LOG_TAG, "Failed to Set N1 Mode", asyncResult17.exception);
                                                this.mModemN1Mode = null;
                                            }
                                            if (asyncResult17 != null) {
                                                Object obj9 = asyncResult17.userObj;
                                                if (obj9 instanceof Message) {
                                                    Message message8 = (Message) obj9;
                                                    AsyncResult.forMessage(message8, (Object) null, asyncResult17.exception);
                                                    message8.sendToTarget();
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        case RadioNVItems.RIL_NV_LTE_BAND_ENABLE_25 /* 71 */:
                                            logd("EVENT_GET_DEVICE_IMEI_CHANGE_DONE phoneId = " + getPhoneId());
                                            parseImeiInfo(message);
                                            return;
                                        case RadioNVItems.RIL_NV_LTE_BAND_ENABLE_26 /* 72 */:
                                            logd("EVENT_CELL_IDENTIFIER_DISCLOSURE phoneId = " + getPhoneId());
                                            AsyncResult asyncResult18 = (AsyncResult) message.obj;
                                            if (asyncResult18 == null || (obj4 = asyncResult18.result) == null || asyncResult18.exception != null) {
                                                Rlog.e(LOG_TAG, "Failed to process cellular identifier disclosure", asyncResult18.exception);
                                                return;
                                            }
                                            CellularIdentifierDisclosure cellularIdentifierDisclosure = (CellularIdentifierDisclosure) obj4;
                                            if (!this.mFeatureFlags.enableIdentifierDisclosureTransparencyUnsolEvents() || (cellularIdentifierDisclosureNotifier = this.mIdentifierDisclosureNotifier) == null || cellularIdentifierDisclosure == null) {
                                                return;
                                            }
                                            cellularIdentifierDisclosureNotifier.addDisclosure(this.mContext, getSubId(), cellularIdentifierDisclosure);
                                            return;
                                        case RadioNVItems.RIL_NV_LTE_BAND_ENABLE_41 /* 73 */:
                                            logd("EVENT_SET_IDENTIFIER_DISCLOSURE_ENABLED_DONE");
                                            this.mIsIdentifierDisclosureTransparencySupported = doesResultIndicateModemSupport((AsyncResult) message.obj);
                                            return;
                                        case RadioNVItems.RIL_NV_LTE_SCAN_PRIORITY_25 /* 74 */:
                                            logd("EVENT_SECURITY_ALGORITHM_UPDATE phoneId = " + getPhoneId());
                                            if (!this.mFeatureFlags.enableModemCipherTransparencyUnsolEvents() || (nullCipherNotifier = this.mNullCipherNotifier) == null) {
                                                return;
                                            }
                                            nullCipherNotifier.onSecurityAlgorithmUpdate(this.mContext, getPhoneId(), getSubId(), (SecurityAlgorithmUpdate) ((AsyncResult) message.obj).result);
                                            return;
                                        case RadioNVItems.RIL_NV_LTE_SCAN_PRIORITY_26 /* 75 */:
                                            logd("EVENT_SET_SECURITY_ALGORITHMS_UPDATED_ENABLED_DONE");
                                            this.mIsNullCipherNotificationSupported = doesResultIndicateModemSupport((AsyncResult) message.obj);
                                            return;
                                        default:
                                            switch (i) {
                                                case 53:
                                                case 55:
                                                    AsyncResult asyncResult19 = (AsyncResult) message.obj;
                                                    if (asyncResult19 != null) {
                                                        if (asyncResult19.exception != null) {
                                                            logd("Received exception on event" + message.what + " : " + asyncResult19.exception);
                                                            return;
                                                        }
                                                        this.mUiccApplicationsEnabled = (Boolean) asyncResult19.result;
                                                        IOplusUiccManager iOplusUiccManager = (IOplusUiccManager) OplusTelephonyFactory.getInstance().getFeature(IOplusUiccManager.DEFAULT, new Object[0]);
                                                        if (this.mUiccApplicationsEnabled.booleanValue()) {
                                                            iOplusUiccManager.broadcastManualProvisionStatusChanged(this.mContext, getPhoneId(), 1);
                                                            break;
                                                        } else {
                                                            iOplusUiccManager.broadcastManualProvisionStatusChanged(this.mContext, getPhoneId(), 0);
                                                            break;
                                                        }
                                                    } else {
                                                        return;
                                                    }
                                                case 54:
                                                    break;
                                                case 56:
                                                    AsyncResult asyncResult20 = (AsyncResult) message.obj;
                                                    if (asyncResult20 == null || asyncResult20.exception == null || (pair = (Pair) asyncResult20.userObj) == null) {
                                                        return;
                                                    }
                                                    boolean booleanValue = ((Boolean) pair.first).booleanValue();
                                                    final int intValue = ((Integer) pair.second).intValue();
                                                    CommandException.Error commandError = ((CommandException) asyncResult20.exception).getCommandError();
                                                    loge("Error received when re-applying uicc application setting to " + booleanValue + " on phone " + this.mPhoneId + " Error code: " + commandError + " retry count left: " + intValue);
                                                    if (intValue > 0 && (commandError == CommandException.Error.GENERIC_FAILURE || commandError == CommandException.Error.SIM_BUSY)) {
                                                        postDelayed(new Runnable() { // from class: com.android.internal.telephony.GsmCdmaPhone$$ExternalSyntheticLambda5
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                GsmCdmaPhone.this.lambda$handleMessage$1(intValue);
                                                            }
                                                        }, 5000L);
                                                        return;
                                                    } else {
                                                        this.mGsmCdmaPhoneEx.rollbackSubinfoForSetFail(this.mUiccController, this.mUiccApplicationsEnabled.booleanValue(), getSubId());
                                                        return;
                                                    }
                                                case 57:
                                                    logd("Event RegistrationFailed Received");
                                                    RegistrationFailedEvent registrationFailedEvent = (RegistrationFailedEvent) ((AsyncResult) message.obj).result;
                                                    this.mNotifier.notifyRegistrationFailed(this, registrationFailedEvent.cellIdentity, registrationFailedEvent.chosenPlmn, registrationFailedEvent.domain, registrationFailedEvent.causeCode, registrationFailedEvent.additionalCauseCode);
                                                    return;
                                                case 58:
                                                    logd("Event BarringInfoChanged Received");
                                                    this.mNotifier.notifyBarringInfoChanged(this, (BarringInfo) ((AsyncResult) message.obj).result);
                                                    return;
                                                case 59:
                                                    AsyncResult asyncResult21 = (AsyncResult) message.obj;
                                                    if (asyncResult21.exception == null && (obj5 = asyncResult21.result) != null) {
                                                        updateLinkCapacityEstimate((List) obj5);
                                                        return;
                                                    } else {
                                                        logd("Unexpected exception on EVENT_LINK_CAPACITY_CHANGED");
                                                        return;
                                                    }
                                                case 60:
                                                    resetCarrierKeysForImsiEncryption();
                                                    return;
                                                case TelephonyProto.RilErrno.RIL_E_NETWORK_NOT_READY /* 61 */:
                                                    logd("EVENT_SET_VONR_ENABLED_DONE is done");
                                                    return;
                                                case TelephonyProto.RilErrno.RIL_E_NOT_PROVISIONED /* 62 */:
                                                    logd("EVENT_SUBSCRIPTIONS_CHANGED");
                                                    updateUsageSetting();
                                                    updateNullCipherNotifier();
                                                    return;
                                                default:
                                                    super.handleMessage(message);
                                                    return;
                                            }
                                            reapplyUiccAppsEnablementIfNeeded(ENABLE_UICC_APPS_MAX_RETRIES);
                                            return;
                                    }
                            }
                    }
            }
        }
        AsyncResult asyncResult22 = (AsyncResult) message.obj;
        if (asyncResult22 == null || asyncResult22.exception != null) {
            return;
        }
        Rlog.d(LOG_TAG, "Event EVENT_QUERY_VONR_ENABLED_DONE Received: " + ((Boolean) asyncResult22.result).booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleMessage$1(int i) {
        reapplyUiccAppsEnablementIfNeeded(i - 1);
    }

    private boolean doesResultIndicateModemSupport(AsyncResult asyncResult) {
        return asyncResult == null || asyncResult.exception == null;
    }

    private void parseImeiInfo(Message message) {
        Object obj;
        AsyncResult asyncResult = (AsyncResult) message.obj;
        if (asyncResult.exception != null || (obj = asyncResult.result) == null) {
            loge("parseImeiInfo :: Exception received : " + asyncResult.exception);
            return;
        }
        ImeiInfo imeiInfo = (ImeiInfo) obj;
        if (!TextUtils.isEmpty(imeiInfo.imei)) {
            this.mImeiType = imeiInfo.type;
            this.mImei = imeiInfo.imei;
            if (TextUtils.isEmpty(imeiInfo.svn)) {
                return;
            }
            this.mImeiSv = imeiInfo.svn;
            return;
        }
        loge("parseImeiInfo :: IMEI value is empty");
    }

    private void handleEssentialRecordsLoaded() {
        logd("handleEssentialRecordsLoaded: " + this.mPhoneId);
        resolveSubscriptionCarrierId("LOADED");
        ((CarrierConfigManager) this.mContext.getSystemService("carrier_config")).updateConfigForPhoneId(this.mPhoneId, "ESSENTIAL_LOADED");
        IOplusDataNetworkController iOplusDataNetworkController = (IOplusDataNetworkController) OplusTelephonyFactory.getFeatureFromCache(this.mPhoneId, IOplusDataNetworkController.DEFAULT);
        if (iOplusDataNetworkController != null) {
            iOplusDataNetworkController.setEssentialRecordsLoaded(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean currentSlotSubIdChanged() {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.mContext);
        StringBuilder sb = new StringBuilder();
        sb.append(CURR_SUBID);
        sb.append(this.mPhoneId);
        boolean z = defaultSharedPreferences.getInt(sb.toString(), -1) != getSubId();
        if (z) {
            SharedPreferences.Editor edit = defaultSharedPreferences.edit();
            edit.putInt(CURR_SUBID + this.mPhoneId, getSubId());
            edit.apply();
        }
        Rlog.d(LOG_TAG, "currentSlotSubIdChanged: changed=" + z);
        return z;
    }

    public UiccCardApplication getUiccCardApplication() {
        if (isPhoneTypeGsm()) {
            return this.mUiccController.getUiccCardApplication(this.mPhoneId, 1);
        }
        return this.mUiccController.getUiccCardApplication(this.mPhoneId, 2);
    }

    @Override // com.android.internal.telephony.Phone
    protected void onUpdateIccAvailability() {
        IsimUiccRecords isimUiccRecords;
        if (this.mUiccController == null) {
            return;
        }
        if (isPhoneTypeGsm() || isPhoneTypeCdmaLte()) {
            UiccCardApplication uiccCardApplication = this.mUiccController.getUiccCardApplication(this.mPhoneId, 3);
            if (uiccCardApplication != null) {
                isimUiccRecords = (IsimUiccRecords) uiccCardApplication.getIccRecords();
                logd("New ISIM application found");
            } else {
                isimUiccRecords = null;
            }
            this.mIsimUiccRecords = isimUiccRecords;
        }
        SIMRecords sIMRecords = this.mSimRecords;
        if (sIMRecords != null) {
            sIMRecords.unregisterForRecordsLoaded(this);
        }
        if (isPhoneTypeCdmaLte() || isPhoneTypeCdma()) {
            UiccCardApplication uiccCardApplication2 = this.mUiccController.getUiccCardApplication(this.mPhoneId, 1);
            SIMRecords sIMRecords2 = uiccCardApplication2 != null ? (SIMRecords) uiccCardApplication2.getIccRecords() : null;
            this.mSimRecords = sIMRecords2;
            if (sIMRecords2 != null) {
                sIMRecords2.registerForRecordsLoaded(this, 3, null);
            }
        } else {
            this.mSimRecords = null;
        }
        UiccCardApplication uiccCardApplication3 = getUiccCardApplication();
        if (!isPhoneTypeGsm() && uiccCardApplication3 == null) {
            logd("can't find 3GPP2 application; trying APP_FAM_3GPP");
            uiccCardApplication3 = this.mUiccController.getUiccCardApplication(this.mPhoneId, 1);
        }
        UiccCardApplication uiccCardApplication4 = this.mUiccApplication.get();
        if (uiccCardApplication4 != uiccCardApplication3) {
            if (uiccCardApplication4 != null) {
                logd("Removing stale icc objects.");
                if (this.mIccRecords.get() != null) {
                    unregisterForIccRecordEvents();
                    this.mIccPhoneBookIntManager.updateIccRecords(null);
                }
                this.mIccRecords.set(null);
                this.mUiccApplication.set(null);
            }
            if (uiccCardApplication3 != null) {
                logd("New Uicc application found. type = " + uiccCardApplication3.getType());
                IccRecords iccRecords = uiccCardApplication3.getIccRecords();
                this.mUiccApplication.set(uiccCardApplication3);
                this.mIccRecords.set(iccRecords);
                logd("mIccRecords = " + this.mIccRecords);
                registerForIccRecordEvents();
                this.mIccPhoneBookIntManager.updateIccRecords(iccRecords);
                if (iccRecords != null) {
                    String operatorNumeric = iccRecords.getOperatorNumeric();
                    logd("New simOperatorNumeric = " + operatorNumeric);
                    if (!TextUtils.isEmpty(operatorNumeric)) {
                        TelephonyManager.from(this.mContext).setSimOperatorNumericForPhone(this.mPhoneId, operatorNumeric);
                    }
                }
                updateCurrentCarrierInProvider();
            }
        }
        reapplyUiccAppsEnablementIfNeeded(ENABLE_UICC_APPS_MAX_RETRIES);
    }

    private void processIccRecordEvents(int i) {
        if (i != 1) {
            return;
        }
        logi("processIccRecordEvents: EVENT_CFI");
        notifyCallForwardingIndicator();
    }

    @Override // com.android.internal.telephony.Phone
    public boolean updateCurrentCarrierInProvider() {
        long defaultDataSubscriptionId = SubscriptionManager.getDefaultDataSubscriptionId();
        String operatorNumeric = getOperatorNumeric();
        logd("updateCurrentCarrierInProvider: mSubId = " + getSubId() + " currentDds = " + defaultDataSubscriptionId + " operatorNumeric = " + operatorNumeric);
        if (TextUtils.isEmpty(operatorNumeric) || getSubId() != defaultDataSubscriptionId) {
            return false;
        }
        try {
            Uri withAppendedPath = Uri.withAppendedPath(Telephony.Carriers.CONTENT_URI, "current");
            ContentValues contentValues = new ContentValues();
            contentValues.put("numeric", operatorNumeric);
            this.mContext.getContentResolver().insert(withAppendedPath, contentValues);
            return true;
        } catch (SQLException e) {
            Rlog.e(LOG_TAG, "Can't store current operator", e);
            return false;
        }
    }

    private boolean updateCurrentCarrierInProvider(String str) {
        if (isPhoneTypeCdma() || (isPhoneTypeCdmaLte() && this.mUiccController.getUiccCardApplication(this.mPhoneId, 1) == null)) {
            logd("CDMAPhone: updateCurrentCarrierInProvider called");
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            try {
                Uri withAppendedPath = Uri.withAppendedPath(Telephony.Carriers.CONTENT_URI, "current");
                ContentValues contentValues = new ContentValues();
                contentValues.put("numeric", str);
                logd("updateCurrentCarrierInProvider from system: numeric=" + str);
                getContext().getContentResolver().insert(withAppendedPath, contentValues);
                logd("update mccmnc=" + str);
                MccTable.updateMccMncConfiguration(this.mContext, str);
                return true;
            } catch (SQLException e) {
                Rlog.e(LOG_TAG, "Can't store current operator", e);
                return false;
            }
        }
        logd("updateCurrentCarrierInProvider not updated X retVal=true");
        return true;
    }

    private void handleCfuQueryResult(CallForwardInfo[] callForwardInfoArr) {
        if (callForwardInfoArr == null || callForwardInfoArr.length == 0) {
            setVoiceCallForwardingFlag(1, false, null);
            return;
        }
        for (CallForwardInfo callForwardInfo : callForwardInfoArr) {
            int i = callForwardInfo.serviceClass;
            if ((i & 1) != 0) {
                setVoiceCallForwardingFlag(1, callForwardInfo.status == 1, callForwardInfo.number);
                return;
            }
            if ((i & 512) != 0 || i == 16 || i == 80) {
                setVideoCallForwardingPreference(callForwardInfo.status == 1);
                notifyCallForwardingIndicator();
            }
        }
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public IccPhoneBookInterfaceManager getIccPhoneBookInterfaceManager() {
        return this.mIccPhoneBookIntManager;
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void activateCellBroadcastSms(int i, Message message) {
        loge("[GsmCdmaPhone] activateCellBroadcastSms() is obsolete; use SmsManager");
        message.sendToTarget();
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void getCellBroadcastSmsConfig(Message message) {
        loge("[GsmCdmaPhone] getCellBroadcastSmsConfig() is obsolete; use SmsManager");
        message.sendToTarget();
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public void setCellBroadcastSmsConfig(int[] iArr, Message message) {
        loge("[GsmCdmaPhone] setCellBroadcastSmsConfig() is obsolete; use SmsManager");
        message.sendToTarget();
    }

    @Override // com.android.internal.telephony.Phone
    public boolean needsOtaServiceProvisioning() {
        return (isPhoneTypeGsm() || this.mSST.getOtasp() == 3) ? false : true;
    }

    @Override // com.android.internal.telephony.Phone
    public boolean isCspPlmnEnabled() {
        IccRecords iccRecords = this.mIccRecords.get();
        if (iccRecords != null) {
            return iccRecords.isCspPlmnEnabled();
        }
        return false;
    }

    public boolean shouldForceAutoNetworkSelect() {
        RadioAccessFamily.getRafFromNetworkType(RILConstants.PREFERRED_NETWORK_MODE);
        if (!SubscriptionManager.isValidSubscriptionId(getSubId())) {
            return false;
        }
        int allowedNetworkTypes = (int) getAllowedNetworkTypes(0);
        logd("shouldForceAutoNetworkSelect in mode = " + allowedNetworkTypes);
        if (isManualSelProhibitedInGlobalMode() && (allowedNetworkTypes == RadioAccessFamily.getRafFromNetworkType(10) || allowedNetworkTypes == RadioAccessFamily.getRafFromNetworkType(7))) {
            logd("Should force auto network select mode = " + allowedNetworkTypes);
            return true;
        }
        logd("Should not force auto network select mode = " + allowedNetworkTypes);
        return false;
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private boolean isManualSelProhibitedInGlobalMode() {
        String[] split;
        String string = getContext().getResources().getString(17041615);
        boolean z = false;
        if (!TextUtils.isEmpty(string) && (split = string.split(";")) != null && ((split.length == 1 && split[0].equalsIgnoreCase("true")) || (split.length == 2 && !TextUtils.isEmpty(split[1]) && split[0].equalsIgnoreCase("true") && isMatchGid(split[1])))) {
            z = true;
        }
        logd("isManualNetSelAllowedInGlobal in current carrier is " + z);
        return z;
    }

    private void registerForIccRecordEvents() {
        IccRecords iccRecords = this.mIccRecords.get();
        if (iccRecords == null) {
            return;
        }
        if (isPhoneTypeGsm()) {
            iccRecords.registerForNetworkSelectionModeAutomatic(this, 28, null);
            iccRecords.registerForRecordsEvents(this, 29, null);
            iccRecords.registerForRecordsLoaded(this, 3, null);
        } else {
            iccRecords.registerForRecordsLoaded(this, 22, null);
            if (isPhoneTypeCdmaLte()) {
                iccRecords.registerForRecordsLoaded(this, 3, null);
            }
        }
        if (OplusTelephonyUtils.isQcomPlatform()) {
            iccRecords.registerForEssentialRecordsLoaded(this, 100, null);
        }
    }

    private void unregisterForIccRecordEvents() {
        IccRecords iccRecords = this.mIccRecords.get();
        if (iccRecords == null) {
            return;
        }
        iccRecords.unregisterForNetworkSelectionModeAutomatic(this);
        iccRecords.unregisterForRecordsEvents(this);
        iccRecords.unregisterForRecordsLoaded(this);
        if (OplusTelephonyUtils.isQcomPlatform()) {
            iccRecords.unregisterForEssentialRecordsLoaded(this);
        }
    }

    @Override // com.android.internal.telephony.Phone
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public void exitEmergencyCallbackMode() {
        try {
            EcbmHandler.getInstance().exitEmergencyCallbackMode();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void handleEnterEmergencyCallbackMode(Message message) {
        if (DomainSelectionResolver.getInstance().isDomainSelectionSupported()) {
            Rlog.d(LOG_TAG, "DomainSelection enabled: ignore ECBM enter event.");
        } else {
            this.mEcbmHandler.handleEnterEmergencyCallbackMode(this.mPhoneId);
        }
    }

    private void handleExitEmergencyCallbackMode(Message message) {
        if (DomainSelectionResolver.getInstance().isDomainSelectionSupported()) {
            Rlog.d(LOG_TAG, "DomainSelection enabled: ignore ECBM exit event.");
            return;
        }
        if (((AsyncResult) message.obj).exception == null) {
            this.mEcbmHandler.handleExitEmergencyCallbackMode(this.mPhoneId);
        }
        this.mIsTestingEmergencyCallbackMode = false;
    }

    public void notifyEmergencyCallRegistrants(boolean z) {
        this.mEmergencyCallToggledRegistrants.notifyResult(Integer.valueOf(z ? 1 : 0));
    }

    public void handleTimerInEmergencyCallbackMode(int i) {
        if (DomainSelectionResolver.getInstance().isDomainSelectionSupported()) {
            return;
        }
        EcbmHandler.getInstance().handleTimerInEmergencyCallbackMode(i);
    }

    private static boolean isIs683OtaSpDialStr(String str) {
        if (str.length() != 4) {
            switch (extractSelCodeFromOtaSpNum(str)) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    return true;
            }
        }
        if (str.equals("*228")) {
            return true;
        }
        return false;
    }

    private static int extractSelCodeFromOtaSpNum(String str) {
        int parseInt = (!str.regionMatches(0, "*228", 0, 4) || str.length() < 6) ? -1 : Integer.parseInt(str.substring(4, 6));
        Rlog.d(LOG_TAG, "extractSelCodeFromOtaSpNum " + parseInt);
        return parseInt;
    }

    private static boolean checkOtaSpNumBasedOnSysSelCode(int i, String[] strArr) {
        boolean z = true;
        try {
            int parseInt = Integer.parseInt(strArr[1]);
            int i2 = 0;
            while (true) {
                if (i2 >= parseInt) {
                    z = false;
                    break;
                }
                int i3 = i2 * 2;
                int i4 = i3 + 2;
                if (!TextUtils.isEmpty(strArr[i4])) {
                    int i5 = i3 + 3;
                    if (!TextUtils.isEmpty(strArr[i5])) {
                        int parseInt2 = Integer.parseInt(strArr[i4]);
                        int parseInt3 = Integer.parseInt(strArr[i5]);
                        if (i >= parseInt2 && i <= parseInt3) {
                            break;
                        }
                    } else {
                        continue;
                    }
                }
                i2++;
            }
            return z;
        } catch (NumberFormatException e) {
            Rlog.e(LOG_TAG, "checkOtaSpNumBasedOnSysSelCode, error", e);
            return false;
        }
    }

    private boolean isCarrierOtaSpNum(String str) {
        int extractSelCodeFromOtaSpNum = extractSelCodeFromOtaSpNum(str);
        if (extractSelCodeFromOtaSpNum == -1) {
            return false;
        }
        if (!TextUtils.isEmpty(this.mCarrierOtaSpNumSchema)) {
            Matcher matcher = pOtaSpNumSchema.matcher(this.mCarrierOtaSpNumSchema);
            Rlog.d(LOG_TAG, "isCarrierOtaSpNum,schema" + this.mCarrierOtaSpNumSchema);
            if (matcher.find()) {
                String[] split = pOtaSpNumSchema.split(this.mCarrierOtaSpNumSchema);
                if (!TextUtils.isEmpty(split[0]) && split[0].equals("SELC")) {
                    if (extractSelCodeFromOtaSpNum != -1) {
                        return checkOtaSpNumBasedOnSysSelCode(extractSelCodeFromOtaSpNum, split);
                    }
                    Rlog.d(LOG_TAG, "isCarrierOtaSpNum,sysSelCodeInt is invalid");
                    return false;
                }
                if (!TextUtils.isEmpty(split[0]) && split[0].equals("FC")) {
                    if (str.regionMatches(0, split[2], 0, Integer.parseInt(split[1]))) {
                        return true;
                    }
                    Rlog.d(LOG_TAG, "isCarrierOtaSpNum,not otasp number");
                    return false;
                }
                Rlog.d(LOG_TAG, "isCarrierOtaSpNum,ota schema not supported" + split[0]);
                return false;
            }
            Rlog.d(LOG_TAG, "isCarrierOtaSpNum,ota schema pattern not right" + this.mCarrierOtaSpNumSchema);
            return false;
        }
        Rlog.d(LOG_TAG, "isCarrierOtaSpNum,ota schema pattern empty");
        return false;
    }

    @Override // com.android.internal.telephony.Phone
    public boolean isOtaSpNumber(String str) {
        boolean z;
        if (isPhoneTypeGsm()) {
            return super.isOtaSpNumber(str);
        }
        String extractNetworkPortionAlt = PhoneNumberUtils.extractNetworkPortionAlt(str);
        if (extractNetworkPortionAlt != null) {
            z = isIs683OtaSpDialStr(extractNetworkPortionAlt);
            if (!z) {
                z = isCarrierOtaSpNum(extractNetworkPortionAlt);
            }
        } else {
            z = false;
        }
        Rlog.d(LOG_TAG, "isOtaSpNumber " + z);
        return z;
    }

    @Override // com.android.internal.telephony.Phone
    public int getOtasp() {
        return this.mSST.getOtasp();
    }

    @Override // com.android.internal.telephony.Phone
    public int getCdmaEriIconIndex() {
        if (isPhoneTypeGsm()) {
            return super.getCdmaEriIconIndex();
        }
        return getServiceState().getCdmaEriIconIndex();
    }

    @Override // com.android.internal.telephony.Phone
    public int getCdmaEriIconMode() {
        if (isPhoneTypeGsm()) {
            return super.getCdmaEriIconMode();
        }
        return getServiceState().getCdmaEriIconMode();
    }

    @Override // com.android.internal.telephony.Phone
    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public String getCdmaEriText() {
        if (isPhoneTypeGsm()) {
            return super.getCdmaEriText();
        }
        return this.mSST.getCdmaEriText(getServiceState().getCdmaRoamingIndicator(), getServiceState().getCdmaDefaultRoamingIndicator());
    }

    @Override // com.android.internal.telephony.Phone
    public boolean isCdmaSubscriptionAppPresent() {
        UiccCardApplication uiccCardApplication = this.mUiccController.getUiccCardApplication(this.mPhoneId, 2);
        return uiccCardApplication != null && (uiccCardApplication.getType() == IccCardApplicationStatus.AppType.APPTYPE_CSIM || uiccCardApplication.getType() == IccCardApplicationStatus.AppType.APPTYPE_RUIM);
    }

    protected void phoneObjectUpdater(int i) {
        logd("phoneObjectUpdater: newVoiceRadioTech=" + i);
        if (ServiceState.isPsOnlyTech(i) || i == 0) {
            PersistableBundle configForSubId = ((CarrierConfigManager) getContext().getSystemService("carrier_config")).getConfigForSubId(getSubId());
            if (configForSubId != null) {
                int i2 = configForSubId.getInt("volte_replacement_rat_int");
                logd("phoneObjectUpdater: volteReplacementRat=" + i2);
                if (i2 != 0 && (ServiceState.isGsm(i2) || isCdmaSubscriptionAppPresent())) {
                    i = i2;
                }
            } else {
                loge("phoneObjectUpdater: didn't get volteReplacementRat from carrier config");
            }
        }
        boolean z = true;
        if (this.mRilVersion == 6 && getLteOnCdmaMode() == 1) {
            if (getPhoneType() == 2) {
                logd("phoneObjectUpdater: LTE ON CDMA property is set. Use CDMA Phone newVoiceRadioTech=" + i + " mActivePhone=" + getPhoneName());
                return;
            }
            logd("phoneObjectUpdater: LTE ON CDMA property is set. Switch to CDMALTEPhone newVoiceRadioTech=" + i + " mActivePhone=" + getPhoneName());
            i = 6;
        } else {
            if (isShuttingDown()) {
                logd("Device is shutting down. No need to switch phone now.");
                return;
            }
            boolean isCdma = ServiceState.isCdma(i);
            boolean isGsm = ServiceState.isGsm(i);
            if ((isCdma && getPhoneType() == 2) || (isGsm && getPhoneType() == 1)) {
                this.mGsmCdmaPhoneEx.setCdmaSimVoiceRadioTech(i, getUiccProfile());
                logd("phoneObjectUpdater: No change ignore, newVoiceRadioTech=" + i + " mActivePhone=" + getPhoneName());
                return;
            }
            if (!isCdma && !isGsm) {
                loge("phoneObjectUpdater: newVoiceRadioTech=" + i + " doesn't match either CDMA or GSM - error! No phone change");
                return;
            }
        }
        if (i == 0) {
            logd("phoneObjectUpdater: Unknown rat ignore,  newVoiceRadioTech=Unknown. mActivePhone=" + getPhoneName());
            return;
        }
        if (this.mResetModemOnRadioTechnologyChange && this.mCi.getRadioState() == 1) {
            logd("phoneObjectUpdater: Setting Radio Power to Off");
            this.mCi.setRadioPower(false, null);
        } else {
            z = false;
        }
        switchVoiceRadioTech(i);
        if (this.mResetModemOnRadioTechnologyChange && z) {
            logd("phoneObjectUpdater: Resetting Radio");
            this.mCi.setRadioPower(z, null);
        }
        UiccProfile uiccProfile = getUiccProfile();
        if (uiccProfile != null) {
            uiccProfile.setVoiceRadioTech(i);
        }
        Intent intent = new Intent("android.intent.action.RADIO_TECHNOLOGY");
        intent.putExtra("phoneName", getPhoneName());
        SubscriptionManager.putPhoneIdAndSubIdExtra(intent, this.mPhoneId);
        this.mContext.sendStickyBroadcastAsUser(intent, UserHandle.ALL);
    }

    private void switchVoiceRadioTech(int i) {
        if (this.mGsmCdmaPhoneEx.setPhoneTypeSwitchPending()) {
            return;
        }
        String phoneName = getPhoneName();
        StringBuilder sb = new StringBuilder();
        sb.append("Switching Voice Phone : ");
        sb.append(phoneName);
        sb.append(" >>> ");
        sb.append(ServiceState.isGsm(i) ? "GSM" : "CDMA");
        logd(sb.toString());
        if (ServiceState.isCdma(i)) {
            UiccCardApplication uiccCardApplication = this.mUiccController.getUiccCardApplication(this.mPhoneId, 2);
            if (uiccCardApplication != null && uiccCardApplication.getType() == IccCardApplicationStatus.AppType.APPTYPE_RUIM) {
                switchPhoneType(2);
                return;
            } else {
                switchPhoneType(6);
                return;
            }
        }
        if (ServiceState.isGsm(i)) {
            switchPhoneType(1);
            return;
        }
        loge("deleteAndCreatePhone: newVoiceRadioTech=" + i + " is not CDMA or GSM (error) - aborting!");
    }

    @Override // com.android.internal.telephony.Phone
    public void setLinkCapacityReportingCriteria(int[] iArr, int[] iArr2, int i) {
        this.mCi.setLinkCapacityReportingCriteria(3000, 50, 50, iArr, iArr2, i, null);
    }

    @Override // com.android.internal.telephony.Phone
    public IccSmsInterfaceManager getIccSmsInterfaceManager() {
        return this.mIccSmsInterfaceManager;
    }

    @Override // com.android.internal.telephony.Phone
    public void updatePhoneObject(int i) {
        logd("updatePhoneObject: radioTechnology=" + i);
        sendMessage(obtainMessage(42, i, 0, null));
    }

    @Override // com.android.internal.telephony.Phone
    public void setImsRegistrationState(boolean z) {
        this.mSST.setImsRegistrationState(z);
        this.mCallWaitingController.setImsRegistrationState(z);
        this.mGsmCdmaPhoneEx.setImsRegistrationState(z);
    }

    @Override // com.android.internal.telephony.Phone
    public boolean getIccRecordsLoaded() {
        UiccProfile uiccProfile = getUiccProfile();
        return uiccProfile != null && uiccProfile.getIccRecordsLoaded();
    }

    @Override // com.android.internal.telephony.Phone
    public IccCard getIccCard() {
        UiccProfile uiccProfile = getUiccProfile();
        if (uiccProfile != null) {
            return uiccProfile;
        }
        UiccSlot uiccSlotForPhone = this.mUiccController.getUiccSlotForPhone(this.mPhoneId);
        if (uiccSlotForPhone == null || uiccSlotForPhone.isStateUnknown()) {
            return new IccCard(IccCardConstants.State.UNKNOWN);
        }
        return new IccCard(IccCardConstants.State.ABSENT);
    }

    private UiccProfile getUiccProfile() {
        return UiccController.getInstance().getUiccProfileForPhone(this.mPhoneId);
    }

    @Override // com.android.internal.telephony.Phone
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.println("GsmCdmaPhone extends:");
        super.dump(fileDescriptor, printWriter, strArr);
        printWriter.println(" mPrecisePhoneType=" + this.mPrecisePhoneType);
        printWriter.println(" mSimRecords=" + this.mSimRecords);
        printWriter.println(" mIsimUiccRecords=" + this.mIsimUiccRecords);
        printWriter.println(" mCT=" + this.mCT);
        printWriter.println(" mSST=" + this.mSST);
        printWriter.println(" mPendingMMIs=" + this.mPendingMMIs);
        printWriter.println(" mIccPhoneBookIntManager=" + this.mIccPhoneBookIntManager);
        printWriter.println(" mImei=" + pii(this.mImei));
        printWriter.println(" mImeiSv=" + pii(this.mImeiSv));
        printWriter.println(" mVmNumber=" + pii(this.mVmNumber));
        printWriter.println(" mCdmaSSM=" + this.mCdmaSSM);
        printWriter.println(" mCdmaSubscriptionSource=" + this.mCdmaSubscriptionSource);
        printWriter.println(" mWakeLock=" + this.mWakeLock);
        printWriter.println(" isInEcm()=" + isInEcm());
        printWriter.println(" mEsn=" + pii(this.mEsn));
        printWriter.println(" mMeid=" + pii(this.mMeid));
        printWriter.println(" mCarrierOtaSpNumSchema=" + this.mCarrierOtaSpNumSchema);
        if (!isPhoneTypeGsm()) {
            printWriter.println(" getCdmaEriIconIndex()=" + getCdmaEriIconIndex());
            printWriter.println(" getCdmaEriIconMode()=" + getCdmaEriIconMode());
            printWriter.println(" getCdmaEriText()=" + getCdmaEriText());
            printWriter.println(" isMinInfoReady()=" + isMinInfoReady());
        }
        printWriter.println(" isCspPlmnEnabled()=" + isCspPlmnEnabled());
        printWriter.println(" mManualNetworkSelectionPlmn=" + this.mManualNetworkSelectionPlmn);
        printWriter.println(" mTelecomVoiceServiceStateOverride=" + this.mTelecomVoiceServiceStateOverride + "(" + ServiceState.rilServiceStateToString(this.mTelecomVoiceServiceStateOverride) + ")");
        StringBuilder sb = new StringBuilder();
        sb.append(" mUiccApplicationsEnabled=");
        sb.append(this.mUiccApplicationsEnabled);
        printWriter.println(sb.toString());
        printWriter.flush();
        try {
            this.mCallWaitingController.dump(printWriter);
        } catch (Exception e) {
            e.printStackTrace();
        }
        printWriter.flush();
        try {
            this.mCellBroadcastConfigTracker.dump(fileDescriptor, printWriter, strArr);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        printWriter.flush();
    }

    @Override // com.android.internal.telephony.Phone
    public boolean setOperatorBrandOverride(String str) {
        UiccPort uiccPort;
        UiccController uiccController = this.mUiccController;
        if (uiccController == null || (uiccPort = uiccController.getUiccPort(getPhoneId())) == null) {
            return false;
        }
        boolean operatorBrandOverride = uiccPort.setOperatorBrandOverride(str);
        if (operatorBrandOverride) {
            TelephonyManager.from(this.mContext).setSimOperatorNameForPhone(getPhoneId(), this.mSST.getServiceProviderName());
            this.mSST.pollState();
        }
        return operatorBrandOverride;
    }

    private String checkForTestEmergencyNumber(String str) {
        String str2 = SystemProperties.get("ril.test.emergencynumber");
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        String[] split = str2.split(":");
        logd("checkForTestEmergencyNumber: values.length=" + split.length);
        if (split.length != 2 || !split[0].equals(PhoneNumberUtils.stripSeparators(str))) {
            return str;
        }
        logd("checkForTestEmergencyNumber: remap " + str + " to " + split[1]);
        return split[1];
    }

    @Override // com.android.internal.telephony.Phone
    @NonNull
    public String getOperatorNumeric() {
        IccRecords iccRecords;
        String str;
        String str2 = null;
        if (isPhoneTypeGsm()) {
            IccRecords iccRecords2 = this.mIccRecords.get();
            if (iccRecords2 != null) {
                str2 = iccRecords2.getOperatorNumeric();
            }
        } else {
            int cdmaSubscriptionSource = this.mCdmaSSM.getCdmaSubscriptionSource();
            this.mCdmaSubscriptionSource = cdmaSubscriptionSource;
            if (cdmaSubscriptionSource == 1) {
                str = SystemProperties.get(PROPERTY_CDMA_HOME_OPERATOR_NUMERIC);
                iccRecords = null;
            } else if (cdmaSubscriptionSource == 0) {
                UiccCardApplication uiccCardApplication = this.mUiccApplication.get();
                if (uiccCardApplication != null && uiccCardApplication.getType() == IccCardApplicationStatus.AppType.APPTYPE_RUIM) {
                    logd("Legacy RUIM app present");
                    iccRecords = this.mIccRecords.get();
                } else {
                    iccRecords = this.mSimRecords;
                }
                if (iccRecords != null && iccRecords == this.mSimRecords) {
                    str = iccRecords.getOperatorNumeric();
                } else {
                    iccRecords = this.mIccRecords.get();
                    str = (iccRecords == null || !(iccRecords instanceof RuimRecords)) ? null : ((RuimRecords) iccRecords).getRUIMOperatorNumeric();
                }
            } else {
                iccRecords = null;
                str = null;
            }
            if (str == null) {
                StringBuilder sb = new StringBuilder();
                sb.append("getOperatorNumeric: Cannot retrieve operatorNumeric: mCdmaSubscriptionSource = ");
                sb.append(this.mCdmaSubscriptionSource);
                sb.append(" mIccRecords = ");
                sb.append(iccRecords != null ? Boolean.valueOf(iccRecords.getRecordsLoaded()) : null);
                loge(sb.toString());
            }
            logd("getOperatorNumeric: mCdmaSubscriptionSource = " + this.mCdmaSubscriptionSource + " operatorNumeric = " + str);
            str2 = str;
        }
        return TextUtils.emptyIfNull(str2);
    }

    public String getCountryIso() {
        String countryIso;
        SubscriptionInfo activeSubscriptionInfo = SubscriptionManager.from(getContext()).getActiveSubscriptionInfo(getSubId());
        if (activeSubscriptionInfo == null || TextUtils.isEmpty(activeSubscriptionInfo.getCountryIso()) || (countryIso = activeSubscriptionInfo.getCountryIso()) == null) {
            return null;
        }
        return countryIso.toUpperCase();
    }

    public void notifyEcbmTimerReset(Boolean bool) {
        this.mEcbmHandler.notifyEcbmTimerReset(bool);
    }

    public int getCsCallRadioTech() {
        ServiceStateTracker serviceStateTracker = this.mSST;
        if (serviceStateTracker != null) {
            return getCsCallRadioTech(serviceStateTracker.mSS.getState(), this.mSST.mSS.getRilVoiceRadioTechnology());
        }
        return 0;
    }

    private int getCsCallRadioTech(int i, int i2) {
        logd("getCsCallRadioTech, current vrs=" + i + ", vrat=" + i2);
        if (i != 0 || ArrayUtils.contains(VOICE_PS_CALL_RADIO_TECHNOLOGY, i2)) {
            i2 = 0;
        }
        logd("getCsCallRadioTech, result calcVrat=" + i2);
        return i2;
    }

    private void onVoiceRegStateOrRatChanged(int i, int i2) {
        if (hasCalling()) {
            logd("onVoiceRegStateOrRatChanged");
            this.mCT.dispatchCsCallRadioTech(getCsCallRadioTech(i, i2));
        }
    }

    @Override // com.android.internal.telephony.Phone
    public void registerForEcmTimerReset(Handler handler, int i, Object obj) {
        this.mEcbmHandler.registerForEcmTimerReset(handler, i, obj);
    }

    @Override // com.android.internal.telephony.Phone
    public void unregisterForEcmTimerReset(Handler handler) {
        this.mEcbmHandler.unregisterForEcmTimerReset(handler);
    }

    @Override // com.android.internal.telephony.Phone
    public void registerForVolteSilentRedial(Handler handler, int i, Object obj) {
        this.mVolteSilentRedialRegistrants.addUnique(handler, i, obj);
    }

    @Override // com.android.internal.telephony.Phone
    public void unregisterForVolteSilentRedial(Handler handler) {
        this.mVolteSilentRedialRegistrants.remove(handler);
    }

    public void notifyVolteSilentRedial(String str, int i) {
        logd("notifyVolteSilentRedial: dialString=" + str + " causeCode=" + i);
        this.mVolteSilentRedialRegistrants.notifyRegistrants(new AsyncResult((Object) null, new Phone.SilentRedialParam(str, i, this.mDialArgs), (Throwable) null));
    }

    @Override // com.android.internal.telephony.Phone
    public void registerForEmergencyDomainSelected(@NonNull Handler handler, int i, @Nullable Object obj) {
        this.mEmergencyDomainSelectedRegistrants.addUnique(handler, i, obj);
    }

    @Override // com.android.internal.telephony.Phone
    public void unregisterForEmergencyDomainSelected(@NonNull Handler handler) {
        this.mEmergencyDomainSelectedRegistrants.remove(handler);
    }

    @Override // com.android.internal.telephony.Phone
    public void notifyEmergencyDomainSelected(int i) {
        logd("notifyEmergencyDomainSelected transportType=" + i);
        this.mEmergencyDomainSelectedRegistrants.notifyRegistrants(new AsyncResult((Object) null, Integer.valueOf(i), (Throwable) null));
    }

    @Override // com.android.internal.telephony.Phone
    public void setVoiceMessageWaiting(int i, int i2) {
        if (isPhoneTypeGsm()) {
            IccRecords iccRecords = this.mIccRecords.get();
            if (iccRecords != null) {
                iccRecords.setVoiceMessageWaiting(i, i2);
                return;
            } else {
                logd("SIM Records not found, MWI not updated");
                return;
            }
        }
        setVoiceMessageCount(i2);
    }

    private CallForwardInfo[] makeEmptyCallForward() {
        CallForwardInfo[] callForwardInfoArr = {new CallForwardInfo()};
        CallForwardInfo callForwardInfo = callForwardInfoArr[0];
        callForwardInfo.status = 255;
        callForwardInfo.reason = 0;
        callForwardInfo.serviceClass = 1;
        callForwardInfo.toa = 129;
        callForwardInfo.number = PhoneConfigurationManager.SSSS;
        callForwardInfo.timeSeconds = 0;
        return callForwardInfoArr;
    }

    private PhoneAccountHandle subscriptionIdToPhoneAccountHandle(int i) {
        TelecomManager telecomManager = (TelecomManager) this.mContext.getSystemService(TelecomManager.class);
        TelephonyManager from = TelephonyManager.from(this.mContext);
        ListIterator listIterator = telecomManager.getCallCapablePhoneAccounts(true).listIterator();
        while (listIterator.hasNext()) {
            PhoneAccountHandle phoneAccountHandle = (PhoneAccountHandle) listIterator.next();
            if (i == from.getSubIdForPhoneAccount(telecomManager.getPhoneAccount(phoneAccountHandle))) {
                return phoneAccountHandle;
            }
        }
        return null;
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private void logd(String str) {
        Rlog.d(LOG_TAG, "[" + this.mPhoneId + "] " + str);
    }

    private void logi(String str) {
        Rlog.i(LOG_TAG, "[" + this.mPhoneId + "] " + str);
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private void loge(String str) {
        Rlog.e(LOG_TAG, "[" + this.mPhoneId + "] " + str);
    }

    private static String pii(String str) {
        return Rlog.pii(LOG_TAG, str);
    }

    @Override // com.android.internal.telephony.Phone
    public boolean isUtEnabled() {
        Phone phone = this.mImsPhone;
        if (phone != null) {
            return phone.isUtEnabled();
        }
        logd("isUtEnabled: called for GsmCdma");
        return false;
    }

    public String getDtmfToneDelayKey() {
        if (isPhoneTypeGsm()) {
            return "gsm_dtmf_tone_delay_int";
        }
        return "cdma_dtmf_tone_delay_int";
    }

    @VisibleForTesting
    public PowerManager.WakeLock getWakeLock() {
        return this.mWakeLock;
    }

    public int getLteOnCdmaMode() {
        int intValue = TelephonyProperties.lte_on_cdma_device().orElse(0).intValue();
        UiccCardApplication uiccCardApplication = this.mUiccController.getUiccCardApplication(this.mPhoneId, 2);
        if (uiccCardApplication != null && uiccCardApplication.getType() == IccCardApplicationStatus.AppType.APPTYPE_RUIM && intValue == 1) {
            return 0;
        }
        return intValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTtyMode(int i) {
        logi(String.format("updateTtyMode ttyMode=%d", Integer.valueOf(i)));
        setTTYMode(telecomModeToPhoneMode(i), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateUiTtyMode(int i) {
        logi(String.format("updateUiTtyMode ttyMode=%d", Integer.valueOf(i)));
        setUiTTYMode(telecomModeToPhoneMode(i), null);
    }

    private void loadTtyMode() {
        if (hasCalling()) {
            TelecomManager telecomManager = (TelecomManager) this.mContext.getSystemService(TelecomManager.class);
            updateTtyMode(telecomManager != null ? telecomManager.getCurrentTtyMode() : 0);
            updateUiTtyMode(Settings.Secure.getInt(this.mContext.getContentResolver(), "preferred_tty_mode", 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reapplyUiccAppsEnablementIfNeeded(int i) {
        final UiccSlot uiccSlotForPhone = this.mUiccController.getUiccSlotForPhone(this.mPhoneId);
        if (uiccSlotForPhone == null || uiccSlotForPhone.getCardState() != IccCardStatus.CardState.CARDSTATE_PRESENT || this.mUiccApplicationsEnabled == null) {
            StringBuilder sb = new StringBuilder();
            sb.append("reapplyUiccAppsEnablementIfNeeded: slot state=");
            sb.append(uiccSlotForPhone != null ? uiccSlotForPhone.getCardState() : null);
            loge(sb.toString());
            return;
        }
        String iccId = uiccSlotForPhone.getIccId(uiccSlotForPhone.getPortIndexFromPhoneId(this.mPhoneId));
        String stripTrailingFs = IccUtils.stripTrailingFs(uiccSlotForPhone.getIccId(uiccSlotForPhone.getPortIndexFromPhoneId(this.mPhoneId)));
        if (!TextUtils.isEmpty(stripTrailingFs)) {
            iccId = stripTrailingFs;
        } else if (!TextUtils.isEmpty(iccId)) {
            logd("reapplyUiccAppsEnablementIfNeeded: iccid is null, replace with fullIccid");
        } else {
            logd("reapplyUiccAppsEnablementIfNeeded: iccid is null, do nothing");
            return;
        }
        SubscriptionInfo orElse = this.mSubscriptionManagerService.getAllSubInfoList(this.mContext.getOpPackageName(), this.mContext.getAttributionTag()).stream().filter(new Predicate() { // from class: com.android.internal.telephony.GsmCdmaPhone$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$reapplyUiccAppsEnablementIfNeeded$2;
                lambda$reapplyUiccAppsEnablementIfNeeded$2 = GsmCdmaPhone.this.lambda$reapplyUiccAppsEnablementIfNeeded$2(uiccSlotForPhone, (SubscriptionInfo) obj);
                return lambda$reapplyUiccAppsEnablementIfNeeded$2;
            }
        }).findFirst().orElse(null);
        if (orElse == null && !TextUtils.isEmpty(iccId)) {
            orElse = this.mSubscriptionManagerService.getAllSubInfoList(this.mContext.getOpPackageName(), this.mContext.getAttributionTag()).stream().filter(new Predicate() { // from class: com.android.internal.telephony.GsmCdmaPhone$$ExternalSyntheticLambda1
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    boolean lambda$reapplyUiccAppsEnablementIfNeeded$3;
                    lambda$reapplyUiccAppsEnablementIfNeeded$3 = GsmCdmaPhone.this.lambda$reapplyUiccAppsEnablementIfNeeded$3(uiccSlotForPhone, (SubscriptionInfo) obj);
                    return lambda$reapplyUiccAppsEnablementIfNeeded$3;
                }
            }).findFirst().orElse(null);
            logd("reapplyUiccAppsEnablementIfNeeded: get subinfo with fullIccid");
        }
        logd("reapplyUiccAppsEnablementIfNeeded: retries=" + i + ", subInfo=" + orElse);
        boolean z = false;
        boolean z2 = orElse == null || orElse.areUiccApplicationsEnabled();
        IOplusUiccManager iOplusUiccManager = (IOplusUiccManager) OplusTelephonyFactory.getInstance().getFeature(IOplusUiccManager.DEFAULT, new Object[0]);
        if (iOplusUiccManager == null || !iOplusUiccManager.isUiccSlotForbid(this.mPhoneId)) {
            z = z2;
        } else {
            logd("reapplyUiccAppsEnablementIfNeeded, forbid slotId:" + this.mPhoneId);
            if (orElse != null && orElse.areUiccApplicationsEnabled()) {
                logd("reapplyUiccAppsEnablementIfNeeded, store app enable to db, subId:" + orElse.getSubscriptionId());
                this.mSubscriptionManagerService.setUiccApplicationsEnabled(false, orElse.getSubscriptionId());
            }
        }
        if (z != this.mUiccApplicationsEnabled.booleanValue()) {
            this.mCi.enableUiccApplications(z, Message.obtain(this, 56, new Pair(Boolean.valueOf(z), Integer.valueOf(i))));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$reapplyUiccAppsEnablementIfNeeded$2(UiccSlot uiccSlot, SubscriptionInfo subscriptionInfo) {
        return subscriptionInfo.getIccId().equals(IccUtils.stripTrailingFs(uiccSlot.getIccId(uiccSlot.getPortIndexFromPhoneId(this.mPhoneId))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$reapplyUiccAppsEnablementIfNeeded$3(UiccSlot uiccSlot, SubscriptionInfo subscriptionInfo) {
        return subscriptionInfo.getIccId().equals(uiccSlot.getIccId(uiccSlot.getPortIndexFromPhoneId(this.mPhoneId)));
    }

    @Override // com.android.internal.telephony.Phone
    public void enableUiccApplications(boolean z, Message message) {
        UiccSlot uiccSlotForPhone = this.mUiccController.getUiccSlotForPhone(this.mPhoneId);
        if (uiccSlotForPhone != null && uiccSlotForPhone.getCardState() == IccCardStatus.CardState.CARDSTATE_PRESENT) {
            this.mCi.enableUiccApplications(z, message);
        } else if (message != null) {
            AsyncResult.forMessage(message, (Object) null, new IllegalStateException("No SIM card is present"));
            message.sendToTarget();
        }
    }

    @Override // com.android.internal.telephony.Phone
    public boolean canDisablePhysicalSubscription() {
        return this.mCi.canToggleUiccApplicationsEnablement();
    }

    @Override // com.android.internal.telephony.Phone
    @NonNull
    public List<String> getEquivalentHomePlmns() {
        if (isPhoneTypeGsm()) {
            IccRecords iccRecords = this.mIccRecords.get();
            if (iccRecords != null && iccRecords.getEhplmns() != null) {
                return Arrays.asList(iccRecords.getEhplmns());
            }
        } else if (isPhoneTypeCdma()) {
            loge("EHPLMN is not available in CDMA");
        }
        return Collections.emptyList();
    }

    @Override // com.android.internal.telephony.Phone
    @NonNull
    public List<String> getDataServicePackages() {
        return getDataNetworkController().getDataServicePackages();
    }

    private void updateBroadcastEmergencyCallStateChangesAfterCarrierConfigChanged(@NonNull PersistableBundle persistableBundle) {
        boolean z = persistableBundle.getBoolean("broadcast_emergency_call_state_changes_bool");
        logd("broadcastEmergencyCallStateChanges = " + z);
        setBroadcastEmergencyCallStateChanges(z);
    }

    private void updateNrSettingsAfterCarrierConfigChanged(@NonNull PersistableBundle persistableBundle) {
        this.mIsCarrierNrSupported = !ArrayUtils.isEmpty(persistableBundle.getIntArray("carrier_nr_availabilities_int_array"));
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0071, code lost:
    
        if (r6 == false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void updateVoNrSettings(@androidx.annotation.NonNull android.os.PersistableBundle r6) {
        /*
            r5 = this;
            com.android.internal.telephony.IccCard r0 = r5.getIccCard()
            com.android.internal.telephony.IccCardConstants$State r0 = r0.getState()
            com.android.internal.telephony.IccCardConstants$State r1 = com.android.internal.telephony.IccCardConstants.State.LOADED
            if (r0 == r1) goto Ld
            return
        Ld:
            boolean r0 = com.android.internal.telephony.OplusTelephonyUtils.isMTKPlatform()
            if (r0 == 0) goto L27
            java.lang.String r0 = "ro.vendor.mtk_telephony_add_on_policy"
            java.lang.String r1 = "0"
            java.lang.String r0 = android.os.SystemProperties.get(r0, r1)
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L27
            java.lang.String r6 = "didn't updateVoNrSettings for add on case, will update by ims."
            r5.logi(r6)
            return
        L27:
            java.lang.String r0 = "vonr_enabled_bool"
            boolean r0 = r6.getBoolean(r0)
            java.lang.String r1 = "vonr_on_by_default_bool"
            boolean r6 = r6.getBoolean(r1)
            com.android.internal.telephony.subscription.SubscriptionManagerService r1 = r5.mSubscriptionManagerService
            int r2 = r5.getSubId()
            com.android.internal.telephony.subscription.SubscriptionInfoInternal r1 = r1.getSubscriptionInfoInternal(r2)
            r2 = -1
            if (r1 == 0) goto L45
            int r1 = r1.getNrAdvancedCallingEnabled()
            goto L46
        L45:
            r1 = r2
        L46:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "VoNR setting from telephony.db:"
            r3.append(r4)
            r3.append(r1)
            java.lang.String r4 = " ,vonr_enabled_bool:"
            r3.append(r4)
            r3.append(r0)
            java.lang.String r4 = " ,vonr_on_by_default_bool:"
            r3.append(r4)
            r3.append(r6)
            java.lang.String r3 = r3.toString()
            r5.logd(r3)
            if (r0 == 0) goto L74
            r0 = 1
            if (r1 == r0) goto L75
            if (r1 != r2) goto L74
            if (r6 == 0) goto L74
            goto L75
        L74:
            r0 = 0
        L75:
            boolean r6 = com.android.internal.telephony.OplusTelephonyUtils.isQcomPlatform()
            r3 = 0
            if (r6 == 0) goto L8a
            if (r1 != r2) goto L8a
            com.android.internal.telephony.CommandsInterface r6 = r5.mCi
            r0 = 101(0x65, float:1.42E-43)
            android.os.Message r5 = r5.obtainMessage(r0)
            r6.isVoNrEnabled(r5, r3)
            goto L95
        L8a:
            com.android.internal.telephony.CommandsInterface r6 = r5.mCi
            r1 = 61
            android.os.Message r5 = r5.obtainMessage(r1)
            r6.setVoNrEnabled(r0, r5, r3)
        L95:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.GsmCdmaPhone.updateVoNrSettings(android.os.PersistableBundle):void");
    }

    private void updateCdmaRoamingSettingsAfterCarrierConfigChanged(@NonNull PersistableBundle persistableBundle) {
        int i = persistableBundle.getInt("cdma_roaming_mode_int");
        int i2 = Settings.Global.getInt(getContext().getContentResolver(), "roaming_settings", -1);
        if (i == -1) {
            if (i2 != i) {
                logd("cdma_roaming_mode is going to changed to " + i2);
                setCdmaRoamingPreference(i2, obtainMessage(44));
                return;
            }
            return;
        }
        if (i == 0 || i == 1 || i == 2) {
            logd("cdma_roaming_mode is going to changed to " + i);
            setCdmaRoamingPreference(i, obtainMessage(44));
            return;
        }
        loge("Invalid cdma_roaming_mode settings: " + i);
    }

    public boolean isImsUseEnabled() {
        ImsManager create = this.mImsManagerFactory.create(this.mContext, this.mPhoneId);
        return this.mGsmCdmaPhoneEx.isImsUseEnabled((create.isVolteEnabledByPlatform() && create.isEnhanced4gLteModeSettingEnabledByUser()) || (create.isWfcEnabledByPlatform() && create.isWfcEnabledByUser() && create.isNonTtyOrTtyOnVolteEnabled()));
    }

    @Override // com.android.internal.telephony.Phone
    public InboundSmsHandler getInboundSmsHandler(boolean z) {
        return this.mIccSmsInterfaceManager.getInboundSmsHandler(z);
    }

    @Override // com.android.internal.telephony.Phone
    public List<CellBroadcastIdRange> getCellBroadcastIdRanges() {
        return this.mCellBroadcastConfigTracker.getCellBroadcastIdRanges();
    }

    @Override // com.android.internal.telephony.Phone
    public void setCellBroadcastIdRanges(@NonNull List<CellBroadcastIdRange> list, Consumer<Integer> consumer) {
        this.mCellBroadcastConfigTracker.setCellBroadcastIdRanges(list, consumer);
    }

    private boolean isRequestBlockedByFDN(SsData.RequestType requestType, SsData.ServiceType serviceType) {
        return FdnUtils.isSuppServiceRequestBlockedByFdn(this.mPhoneId, GsmMmiCode.getControlStrings(requestType, serviceType), getCountryIso());
    }

    @Override // com.android.internal.telephony.Phone
    public void handleNullCipherEnabledChange() {
        if (!DeviceConfig.getBoolean("cellular_security", "enable_null_cipher_toggle", true)) {
            logi("Not handling null cipher update. Feature disabled by DeviceConfig.");
        } else {
            this.mCi.setNullCipherAndIntegrityEnabled(getNullCipherAndIntegrityEnabledPreference(), obtainMessage(66));
        }
    }

    protected boolean onHandleInCallMmi0(String str) {
        return handleCallDeflectionIncallSupplementaryService(str);
    }

    protected PersistableBundle onGetCarrierConfig(CarrierConfigManager carrierConfigManager) {
        return carrierConfigManager.getConfigForSubId(getSubId());
    }

    protected boolean onCheckIfIgnoreWifiOnlyModeCheck() {
        return OplusTelephonyUtils.isMTKPlatform() && SubscriptionManager.getIntegerSubscriptionProperty(getSubId(), "wfc_ims_mode", 2, this.mContext) != 0;
    }

    protected GsmMmiCode onCreateGsmMmiCode(String str, UiccCardApplication uiccCardApplication, ResultReceiver resultReceiver) {
        return GsmMmiCode.newFromDialString(str, this, this.mUiccApplication.get(), resultReceiver);
    }

    public void notifySuppService(SuppServiceNotification suppServiceNotification) {
        if (this.mSsnRegistrants.size() == 1) {
            Rlog.d(LOG_TAG, "notifySuppService ims to gcphone");
            this.mSsnRegistrants.notifyRegistrants(new AsyncResult((Object) null, suppServiceNotification, (Throwable) null));
        }
    }

    private boolean isCalloutControlLimited() {
        if (SystemProperties.getBoolean("ro.oplus.radio.checkservice", false) && !OplusTelephonyFactory.getInstance().isValidOplusService()) {
            return isMatchCallOutLimited();
        }
        return false;
    }

    private boolean isMatchCallOutLimited() {
        String registeredPlmn;
        NetworkRegistrationInfo networkRegistrationInfo = getServiceState().getNetworkRegistrationInfo(1, 1);
        NetworkRegistrationInfo networkRegistrationInfo2 = getServiceState().getNetworkRegistrationInfo(2, 1);
        if (networkRegistrationInfo != null && networkRegistrationInfo.isRegistered()) {
            registeredPlmn = networkRegistrationInfo.getRegisteredPlmn();
        } else {
            registeredPlmn = (networkRegistrationInfo2 == null || !networkRegistrationInfo2.isRegistered()) ? null : networkRegistrationInfo2.getRegisteredPlmn();
        }
        if (registeredPlmn != null && registeredPlmn.length() >= 3) {
            if (new ArrayList(Arrays.asList("404", "405", "310", "311", "312", "313", "314", "315", "316", "302", "250", "424", "420", "334", "425", "419", "410", "730", "401", "724", "470", "429", "414", "418", "427", "602", "603", "605", "244", "238", "240", "242", "234", "235", "262", "222", "208", "214", "204", "206", "260", "226", "520", "502", "525", "515", "452", "510")).contains(registeredPlmn.substring(0, 3))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.internal.telephony.Phone
    public void handleIdentifierDisclosureNotificationPreferenceChange() {
        if (!this.mFeatureFlags.enableIdentifierDisclosureTransparency()) {
            logi("Not handling identifier disclosure preference change. Feature flag enable_identifier_disclosure_transparency disabled");
            return;
        }
        boolean identifierDisclosureNotificationsPreferenceEnabled = getIdentifierDisclosureNotificationsPreferenceEnabled();
        if (!this.mFeatureFlags.enableIdentifierDisclosureTransparencyUnsolEvents()) {
            logi("Not toggling enable state for disclosure notifier. Feature flag enable_identifier_disclosure_transparency_unsol_events is disabled");
        } else if (identifierDisclosureNotificationsPreferenceEnabled) {
            this.mIdentifierDisclosureNotifier.enable(this.mContext);
        } else {
            this.mIdentifierDisclosureNotifier.disable(this.mContext);
        }
        this.mCi.setCellularIdentifierTransparencyEnabled(identifierDisclosureNotificationsPreferenceEnabled, obtainMessage(73));
    }

    @Override // com.android.internal.telephony.Phone
    public void handleNullCipherNotificationPreferenceChanged() {
        if (!this.mFeatureFlags.enableModemCipherTransparency()) {
            logi("Not handling null cipher notification preference change. Feature flag enable_modem_cipher_transparency disabled");
            return;
        }
        boolean nullCipherNotificationsPreferenceEnabled = getNullCipherNotificationsPreferenceEnabled();
        if (!this.mFeatureFlags.enableModemCipherTransparencyUnsolEvents()) {
            logi("Not toggling enable state for cipher notifier. Feature flag enable_modem_cipher_transparency_unsol_events is disabled.");
        } else if (nullCipherNotificationsPreferenceEnabled) {
            this.mNullCipherNotifier.enable(this.mContext);
        } else {
            this.mNullCipherNotifier.disable(this.mContext);
        }
        this.mCi.setSecurityAlgorithmsUpdatedEnabled(nullCipherNotificationsPreferenceEnabled, obtainMessage(75));
    }

    @VisibleForTesting
    public void updateNullCipherNotifier() {
        if (this.mFeatureFlags.enableModemCipherTransparencyUnsolEvents()) {
            SubscriptionInfoInternal subscriptionInfoInternal = this.mSubscriptionManagerService.getSubscriptionInfoInternal(getSubId());
            this.mNullCipherNotifier.setSubscriptionMapping(this.mContext, getPhoneId(), subscriptionInfoInternal != null ? subscriptionInfoInternal.isActive() : false ? subscriptionInfoInternal.getSubscriptionId() : -1);
        }
    }

    @Override // com.android.internal.telephony.Phone
    public boolean isNullCipherAndIntegritySupported() {
        return this.mIsNullCipherAndIntegritySupported;
    }

    @Override // com.android.internal.telephony.Phone
    public boolean isIdentifierDisclosureTransparencySupported() {
        return this.mIsIdentifierDisclosureTransparencySupported;
    }

    @Override // com.android.internal.telephony.Phone
    public boolean isNullCipherNotificationSupported() {
        return this.mIsNullCipherNotificationSupported;
    }

    @Override // com.android.internal.telephony.Phone
    public void refreshSafetySources(String str) {
        if (this.mFeatureFlags.enableIdentifierDisclosureTransparencyUnsolEvents() || this.mFeatureFlags.enableModemCipherTransparencyUnsolEvents()) {
            this.mSafetySource.refresh(this.mContext, str);
        }
    }
}
