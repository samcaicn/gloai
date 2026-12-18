package com.android.internal.telephony;

import android.R;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.app.BroadcastOptions;
import android.compat.annotation.UnsupportedAppUsage;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.internal.telephony.sysprop.TelephonyProperties;
import android.net.Uri;
import android.os.AsyncResult;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.PersistableBundle;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.os.UserHandle;
import android.os.UserManager;
import android.os.WorkSource;
import android.preference.PreferenceManager;
import android.telephony.CarrierConfigManager;
import android.telephony.CarrierRestrictionRules;
import android.telephony.CellBroadcastIdRange;
import android.telephony.CellIdentity;
import android.telephony.CellInfo;
import android.telephony.ClientRequestStats;
import android.telephony.ImsiEncryptionInfo;
import android.telephony.LinkCapacityEstimate;
import android.telephony.NetworkRegistrationInfo;
import android.telephony.PhoneNumberUtils;
import android.telephony.PhysicalChannelConfig;
import android.telephony.PreciseDataConnectionState;
import android.telephony.RadioAccessFamily;
import android.telephony.RadioAccessSpecifier;
import android.telephony.ServiceState;
import android.telephony.SignalStrength;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import android.telephony.emergency.EmergencyNumber;
import android.text.TextUtils;
import android.util.Log;
import android.util.Xml;
import com.android.ims.ImsCall;
import com.android.ims.ImsException;
import com.android.ims.ImsManager;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.Call;
import com.android.internal.telephony.CommandException;
import com.android.internal.telephony.PhoneConstants;
import com.android.internal.telephony.PhoneInternalInterface;
import com.android.internal.telephony.analytics.TelephonyAnalytics;
import com.android.internal.telephony.data.AccessNetworksManager;
import com.android.internal.telephony.data.DataNetworkController;
import com.android.internal.telephony.data.DataSettingsManager;
import com.android.internal.telephony.data.IOplusDataNetworkController;
import com.android.internal.telephony.data.KeepaliveStatus;
import com.android.internal.telephony.data.LinkBandwidthEstimator;
import com.android.internal.telephony.domainselection.DomainSelectionResolver;
import com.android.internal.telephony.emergency.EmergencyNumberTracker;
import com.android.internal.telephony.emergency.EmergencyStateTracker;
import com.android.internal.telephony.flags.FeatureFlags;
import com.android.internal.telephony.imsphone.ImsCallInfo;
import com.android.internal.telephony.imsphone.ImsPhone;
import com.android.internal.telephony.imsphone.ImsPhoneCall;
import com.android.internal.telephony.metrics.SmsStats;
import com.android.internal.telephony.metrics.VoiceCallSessionStats;
import com.android.internal.telephony.subscription.SubscriptionInfoInternal;
import com.android.internal.telephony.subscription.SubscriptionManagerService;
import com.android.internal.telephony.test.SimulatedRadioControl;
import com.android.internal.telephony.uicc.IccCardApplicationStatus;
import com.android.internal.telephony.uicc.IccFileHandler;
import com.android.internal.telephony.uicc.IccRecords;
import com.android.internal.telephony.uicc.IsimRecords;
import com.android.internal.telephony.uicc.UiccCard;
import com.android.internal.telephony.uicc.UiccCardApplication;
import com.android.internal.telephony.uicc.UiccController;
import com.android.internal.telephony.uicc.UiccPort;
import com.android.internal.telephony.uicc.UsimServiceTable;
import com.android.internal.telephony.util.TelephonyUtils;
import com.android.internal.util.XmlUtils;
import com.android.telephony.Rlog;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public abstract class Phone extends Handler implements PhoneInternalInterface {
    public static final int ALREADY_IN_AUTO_SELECTION = 1;
    public static final String CF_ID = "cf_id_key";
    public static final String CF_STATUS = "cf_status_key";
    public static final String CF_VIDEO = "cf_key_video";
    public static final String CLIR_KEY = "clir_sub_key";
    public static final String CS_FALLBACK = "cs_fallback";
    public static final String CS_FALLBACK_SS = "cs_fallback_ss";
    public static final String DATA_DISABLED_ON_BOOT_KEY = "disabled_on_boot_key";
    public static final String DATA_ROAMING_IS_USER_SETTING_KEY = "data_roaming_is_user_setting_key";
    protected static final int EVENT_BARRING_INFO_CHANGED = 58;
    protected static final int EVENT_CALL_RING = 14;
    protected static final int EVENT_CARRIER_CONFIG_CHANGED = 43;
    protected static final int EVENT_CDMA_SUBSCRIPTION_SOURCE_CHANGED = 27;
    protected static final int EVENT_CELL_IDENTIFIER_DISCLOSURE = 72;

    @VisibleForTesting
    public static final int EVENT_EMERGENCY_CALLBACK_MODE_ENTER = 25;
    protected static final int EVENT_ESSENTIAL_SIM_RECORDS_LOADED = 100;
    protected static final int EVENT_EXIT_EMERGENCY_CALLBACK_RESPONSE = 26;
    protected static final int EVENT_GET_AVAILABLE_NETWORKS_DONE = 51;
    protected static final int EVENT_GET_BASEBAND_VERSION_DONE = 6;
    protected static final int EVENT_GET_CALL_FORWARD_DONE = 13;
    protected static final int EVENT_GET_DEVICE_IDENTITY_DONE = 21;
    protected static final int EVENT_GET_DEVICE_IMEI_DONE = 67;
    protected static final int EVENT_GET_N1_MODE_ENABLED_DONE = 69;
    protected static final int EVENT_GET_RADIO_CAPABILITY = 35;
    protected static final int EVENT_GET_UICC_APPS_ENABLEMENT_DONE = 55;
    protected static final int EVENT_GET_USAGE_SETTING_DONE = 63;

    @VisibleForTesting
    protected static final int EVENT_ICC_CHANGED = 30;
    protected static final int EVENT_ICC_RECORD_EVENTS = 29;
    protected static final int EVENT_IMEI_MAPPING_CHANGED = 71;
    protected static final int EVENT_IMS_DEREGISTRATION_TRIGGERED = 65;
    protected static final int EVENT_LAST = 75;
    protected static final int EVENT_LINK_CAPACITY_CHANGED = 59;
    protected static final int EVENT_MODEM_RESET = 45;
    protected static final int EVENT_NV_READY = 23;
    protected static final int EVENT_QUERY_VONR_ENABLED_DONE = 101;
    protected static final int EVENT_RADIO_AVAILABLE = 1;

    @VisibleForTesting
    public static final int EVENT_RADIO_OFF_OR_NOT_AVAILABLE = 8;
    protected static final int EVENT_RADIO_ON = 5;
    protected static final int EVENT_RADIO_STATE_CHANGED = 47;
    protected static final int EVENT_REAPPLY_UICC_APPS_ENABLEMENT_DONE = 56;
    protected static final int EVENT_REGISTERED_TO_NETWORK = 19;
    protected static final int EVENT_REGISTRATION_FAILED = 57;
    protected static final int EVENT_REQUEST_VOICE_RADIO_TECH_DONE = 40;
    protected static final int EVENT_RESET_CARRIER_KEY_IMSI_ENCRYPTION = 60;
    protected static final int EVENT_RIL_CONNECTED = 41;
    protected static final int EVENT_RUIM_RECORDS_LOADED = 22;
    protected static final int EVENT_SECURITY_ALGORITHM_UPDATE = 74;
    protected static final int EVENT_SET_CALL_FORWARD_DONE = 12;
    protected static final int EVENT_SET_CARRIER_DATA_ENABLED = 48;
    protected static final int EVENT_SET_CLIR_COMPLETE = 18;
    protected static final int EVENT_SET_IDENTIFIER_DISCLOSURE_ENABLED_DONE = 73;
    protected static final int EVENT_SET_N1_MODE_ENABLED_DONE = 70;
    protected static final int EVENT_SET_NETWORK_AUTOMATIC = 28;
    public static final int EVENT_SET_NETWORK_AUTOMATIC_COMPLETE = 17;
    protected static final int EVENT_SET_NETWORK_MANUAL_COMPLETE = 16;
    protected static final int EVENT_SET_NULL_CIPHER_AND_INTEGRITY_DONE = 66;
    protected static final int EVENT_SET_ROAMING_PREFERENCE_DONE = 44;
    protected static final int EVENT_SET_SECURITY_ALGORITHMS_UPDATED_ENABLED_DONE = 75;
    protected static final int EVENT_SET_USAGE_SETTING_DONE = 64;
    protected static final int EVENT_SET_VM_NUMBER_DONE = 20;
    protected static final int EVENT_SET_VONR_ENABLED_DONE = 61;
    protected static final int EVENT_SIM_RECORDS_LOADED = 3;

    @VisibleForTesting
    protected static final int EVENT_SRVCC_STATE_CHANGED = 31;
    protected static final int EVENT_SS = 36;
    protected static final int EVENT_SSN = 2;
    protected static final int EVENT_SUBSCRIPTIONS_CHANGED = 62;
    protected static final int EVENT_TRIGGER_NOTIFY_ANBR = 68;
    protected static final int EVENT_UICC_APPS_ENABLEMENT_SETTING_CHANGED = 54;
    protected static final int EVENT_UICC_APPS_ENABLEMENT_STATUS_CHANGED = 53;
    protected static final int EVENT_UPDATE_PHONE_OBJECT = 42;
    protected static final int EVENT_USSD = 7;
    protected static final int EVENT_VOICE_RADIO_TECH_CHANGED = 39;
    protected static final int EVENT_VRS_OR_RAT_CHANGED = 46;

    @Deprecated
    public static final String EXTRA_KEY_ALERT_MESSAGE = "android.telephony.ims.extra.WFC_REGISTRATION_FAILURE_MESSAGE";
    public static final String EXTRA_KEY_ALERT_SHOW = "alertShow";

    @Deprecated
    public static final String EXTRA_KEY_ALERT_TITLE = "android.telephony.ims.extra.WFC_REGISTRATION_FAILURE_TITLE";
    public static final String EXTRA_KEY_NOTIFICATION_MESSAGE = "notificationMessage";
    private static String FROM_DESC = "TELE_FWK_Phone,";
    public static final int IMEI_TYPE_PRIMARY = 1;
    public static final int IMEI_TYPE_SECONDARY = 2;
    public static final int IMEI_TYPE_UNKNOWN = -1;
    public static final String NETWORK_SELECTION_KEY = "network_selection_key";
    public static final String NETWORK_SELECTION_NAME_KEY = "network_selection_name_key";
    public static final String NETWORK_SELECTION_SHORT_KEY = "network_selection_short_key";
    public static final String PREF_IDENTIFIER_DISCLOSURE_NOTIFICATIONS_ENABLED = "pref_identifier_disclosure_notifications_enabled";
    public static final String PREF_NULL_CIPHER_AND_INTEGRITY_ENABLED = "pref_null_cipher_and_integrity_enabled";
    public static final String PREF_NULL_CIPHER_NOTIFICATIONS_ENABLED = "pref_null_cipher_notifications_enabled";
    protected static final Object lockForRadioTechnologyChange = new Object();
    protected final int USSD_MAX_QUEUE;
    private final TelephonyAdminReceiver m2gAdminUpdater;
    protected AccessNetworksManager mAccessNetworksManager;
    private final String mActionAttached;
    private final String mActionDetached;
    private Map<Integer, Long> mAllowedNetworkTypesForReasons;
    private final AppSmsManager mAppSmsManager;
    private int mCallRingContinueToken;
    private int mCallRingDelay;
    protected CarrierActionAgent mCarrierActionAgent;
    protected CarrierResolver mCarrierResolver;
    protected CarrierSignalAgent mCarrierSignalAgent;
    private final RegistrantList mCellInfoRegistrants;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public CommandsInterface mCi;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    protected final Context mContext;
    protected DataNetworkController mDataNetworkController;
    protected DeviceStateMonitor mDeviceStateMonitor;
    protected final RegistrantList mDisconnectRegistrants;
    protected DisplayInfoController mDisplayInfoController;
    private boolean mDnsCheckDisabled;
    private boolean mDoesRilSendMultipleCallRing;
    protected EcbmHandler mEcbmHandler;
    protected final RegistrantList mEmergencyCallToggledRegistrants;
    protected final FeatureFlags mFeatureFlags;
    private final RegistrantList mHandoverRegistrants;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    protected final AtomicReference<IccRecords> mIccRecords;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    protected Phone mImsPhone;
    private final RegistrantList mIncomingRingRegistrants;
    protected IOplusPhone mInterfaceImpl;
    protected boolean mIsAllowedNetworkTypesLoadedFromDb;
    protected boolean mIsCarrierNrSupported;
    protected boolean mIsNrSupported;
    private boolean mIsUsageSettingSupported;
    protected boolean mIsVideoCapable;
    private boolean mIsVoiceCapable;
    protected LinkBandwidthEstimator mLinkBandwidthEstimator;
    protected final LocalLog mLocalLog;
    private final String mLogTag;
    private Looper mLooper;
    protected final RegistrantList mMmiCompleteRegistrants;

    @UnsupportedAppUsage
    protected final RegistrantList mMmiRegistrants;
    private String mName;
    private final RegistrantList mNewRingingConnectionRegistrants;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    protected PhoneNotifier mNotifier;
    private final RegistrantList mOtaspRegistrants;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    protected int mPhoneId;
    private final RegistrantList mPhysicalChannelConfigRegistrants;
    protected Registrant mPostDialHandler;
    protected final RegistrantList mPreciseCallStateRegistrants;
    private final RegistrantList mPreferredNetworkTypeRegistrants;
    private int mPreferredUsageSetting;
    private final File mProvisioningUrlFile;
    protected final AtomicReference<RadioCapability> mRadioCapability;
    protected final RegistrantList mRadioOffOrNotAvailableRegistrants;
    private final RegistrantList mRedialRegistrants;
    private final RegistrantList mServiceStateRegistrants;
    protected SignalStrengthController mSignalStrengthController;
    private SimActivationTracker mSimActivationTracker;
    protected final RegistrantList mSimRecordsLoadedRegistrants;
    protected SimulatedRadioControl mSimulatedRadioControl;
    protected boolean mSmartTempDdsSwitchSupported;
    protected SmsStats mSmsStats;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public SmsStorageMonitor mSmsStorageMonitor;
    public SmsUsageMonitor mSmsUsageMonitor;
    protected SubscriptionManagerService mSubscriptionManagerService;
    protected final RegistrantList mSuppServiceFailedRegistrants;
    protected TelephonyAnalytics mTelephonyAnalytics;
    protected TelephonyComponentFactory mTelephonyComponentFactory;
    protected boolean mTelephonyTempDdsSwitch;
    private TelephonyTester mTelephonyTester;
    private volatile long mTimeLastEmergencySmsSentMs;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    protected AtomicReference<UiccCardApplication> mUiccApplication;

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    protected UiccController mUiccController;
    private boolean mUnitTestMode;
    protected final RegistrantList mUnknownConnectionRegistrants;
    private int mUsageSettingFromModem;
    private final RegistrantList mVideoCapabilityChangedRegistrants;
    protected int mVmCount;
    protected VoiceCallSessionStats mVoiceCallSessionStats;
    private IPhoneWrapper mWrapper;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static class NetworkSelectMessage {
        public Message message;
        public String operatorAlphaLong;
        public String operatorAlphaShort;
        public String operatorNumeric;
    }

    public void callEndCleanupHandOverCallIfAny() {
    }

    public boolean canDisablePhysicalSubscription() {
        return false;
    }

    public void cancelUSSD(Message message) {
    }

    public void deleteCarrierInfoForImsiEncryption(int i) {
    }

    public void deleteCarrierInfoForImsiEncryption(int i, String str) {
    }

    protected Connection dialInternal(String str, PhoneInternalInterface.DialArgs dialArgs) throws CallStateException {
        return null;
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public void dispose() {
    }

    public void enableEnhancedVoicePrivacy(boolean z, Message message) {
    }

    public void enableUiccApplications(boolean z, Message message) {
    }

    @UnsupportedAppUsage
    public void exitEmergencyCallbackMode() {
    }

    public AccessNetworksManager getAccessNetworksManager() {
        return null;
    }

    public void getCallForwardingOption(int i, int i2, Message message) {
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public CallTracker getCallTracker() {
        return null;
    }

    public int getCarrierId() {
        return -1;
    }

    public int getCarrierIdListVersion() {
        return -1;
    }

    public ImsiEncryptionInfo getCarrierInfoForImsiEncryption(int i, boolean z) {
        return null;
    }

    public String getCarrierName() {
        return null;
    }

    public CarrierPrivilegesTracker getCarrierPrivilegesTracker() {
        return null;
    }

    public int getCdmaEriIconIndex() {
        return -1;
    }

    public int getCdmaEriIconMode() {
        return -1;
    }

    public String getCdmaMin() {
        return null;
    }

    public String getCdmaPrlVersion() {
        return null;
    }

    public Uri[] getCurrentSubscriberUris() {
        return null;
    }

    public Phone getDefaultPhone() {
        return this;
    }

    public DeviceStateMonitor getDeviceStateMonitor() {
        return null;
    }

    public DisplayInfoController getDisplayInfoController() {
        return null;
    }

    public int getEmergencyNumberDbVersion() {
        return -1;
    }

    public EmergencyNumberTracker getEmergencyNumberTracker() {
        return null;
    }

    public void getEnhancedVoicePrivacy(Message message) {
    }

    public Handler getHandler() {
        return this;
    }

    public ArrayList<Connection> getHandoverConnection() {
        return null;
    }

    @UnsupportedAppUsage
    public IccCard getIccCard() {
        return null;
    }

    @UnsupportedAppUsage
    public IccSmsInterfaceManager getIccSmsInterfaceManager() {
        return null;
    }

    public InboundSmsHandler getInboundSmsHandler(boolean z) {
        return null;
    }

    public int getMNOCarrierId() {
        return -1;
    }

    public String getManualNetworkSelectionPlmn() {
        return null;
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public String getMsisdn() {
        return null;
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public String getNai() {
        return null;
    }

    public int getOtasp() {
        return 1;
    }

    @UnsupportedAppUsage
    public abstract int getPhoneType();

    public List<PhysicalChannelConfig> getPhysicalChannelConfigList() {
        return null;
    }

    public String getPlmn() {
        return null;
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    @Nullable
    public PreciseDataConnectionState getPreciseDataConnectionState(String str) {
        return null;
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public ServiceStateTracker getServiceStateTracker() {
        return null;
    }

    public boolean getSmartTempDdsSwitchSupported() {
        return false;
    }

    public int getSpecificCarrierId() {
        return -1;
    }

    public String getSpecificCarrierName() {
        return null;
    }

    @UnsupportedAppUsage
    public abstract PhoneConstants.State getState();

    public String getSubscriberUriNumber() {
        return null;
    }

    public int getTerminalBasedCallWaitingState(boolean z) {
        return -1;
    }

    protected void handleExitEmergencyCallbackMode() {
    }

    public void handleIdentifierDisclosureNotificationPreferenceChange() {
    }

    public void handleNullCipherEnabledChange() {
    }

    public void handleNullCipherNotificationPreferenceChanged() {
    }

    public boolean isCdmaSubscriptionAppPresent() {
        return false;
    }

    @UnsupportedAppUsage
    public boolean isCspPlmnEnabled() {
        return false;
    }

    public boolean isDataSuspended() {
        return false;
    }

    public boolean isIdentifierDisclosureTransparencySupported() {
        return false;
    }

    public boolean isInEmergencyCall() {
        return false;
    }

    public boolean isMinInfoReady() {
        return false;
    }

    public boolean isNullCipherAndIntegritySupported() {
        return false;
    }

    public boolean isNullCipherNotificationSupported() {
        return false;
    }

    public boolean isOtaSpNumber(String str) {
        return false;
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public boolean needsOtaServiceProvisioning() {
        return false;
    }

    public void notifyCallForwardingIndicator() {
    }

    public void notifyEmergencyDomainSelected(int i) {
    }

    public void notifySrvccState(int i) {
    }

    public void onCarrierConfigLoadedForEssentialRecords() {
    }

    protected void onSetNetworkSelectionModeCompleted() {
    }

    protected abstract void onUpdateIccAvailability();

    public void queryCLIP(Message message) {
    }

    public void refreshSafetySources(String str) {
    }

    public void registerForCallWaiting(Handler handler, int i, Object obj) {
    }

    public void registerForCdmaOtaStatusChange(Handler handler, int i, Object obj) {
    }

    @UnsupportedAppUsage
    public void registerForEcmTimerReset(Handler handler, int i, Object obj) {
    }

    public void registerForEmergencyDomainSelected(@NonNull Handler handler, int i, @Nullable Object obj) {
    }

    public void registerForOnHoldTone(Handler handler, int i, Object obj) {
    }

    public void registerForSilentRedial(Handler handler, int i, Object obj) {
    }

    @UnsupportedAppUsage
    public void registerForSimRecordsLoaded(Handler handler, int i, Object obj) {
    }

    public void registerForSubscriptionInfoReady(Handler handler, int i, Object obj) {
    }

    public void registerForTtyModeReceived(Handler handler, int i, Object obj) {
    }

    public void registerForVolteSilentRedial(Handler handler, int i, Object obj) {
    }

    public void resetCarrierKeysForImsiEncryption() {
    }

    public void resolveSubscriptionCarrierId(String str) {
    }

    public void sendBurstDtmf(String str, int i, int i2, Message message) {
    }

    public abstract void sendEmergencyCallStateChange(boolean z);

    public abstract void setBroadcastEmergencyCallStateChanges(boolean z);

    public void setCallForwardingOption(int i, int i2, String str, int i3, int i4, Message message) {
    }

    public void setCallWaiting(boolean z, int i, Message message) {
    }

    public void setCarrierInfoForImsiEncryption(ImsiEncryptionInfo imsiEncryptionInfo) {
    }

    public void setCarrierTestOverride(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
    }

    public void setEchoSuppressionEnabled() {
    }

    public void setImsRegistrationState(boolean z) {
    }

    protected void setIsInEmergencyCall() {
    }

    public void setLinkCapacityReportingCriteria(int[] iArr, int[] iArr2, int i) {
    }

    @UnsupportedAppUsage
    public void setOnEcbModeExitResponse(Handler handler, int i, Object obj) {
    }

    public boolean setOperatorBrandOverride(String str) {
        return false;
    }

    public void setSmartTempDdsSwitchSupported(boolean z) {
    }

    public void setTerminalBasedCallWaitingStatus(int i) {
    }

    public void setTerminalBasedCallWaitingSupported(boolean z) {
    }

    public void setVoiceServiceStateOverride(boolean z) {
    }

    public void startRingbackTone() {
    }

    public void stopRingbackTone() {
    }

    public void triggerNotifyAnbr(int i, int i2, int i3) {
    }

    public void unregisterForCallWaiting(Handler handler) {
    }

    public void unregisterForCdmaOtaStatusChange(Handler handler) {
    }

    @UnsupportedAppUsage
    public void unregisterForEcmTimerReset(Handler handler) {
    }

    public void unregisterForEmergencyDomainSelected(@NonNull Handler handler) {
    }

    public void unregisterForOnHoldTone(Handler handler) {
    }

    public void unregisterForSilentRedial(Handler handler) {
    }

    @UnsupportedAppUsage
    public void unregisterForSimRecordsLoaded(Handler handler) {
    }

    public void unregisterForSubscriptionInfoReady(Handler handler) {
    }

    public void unregisterForTtyModeReceived(Handler handler) {
    }

    public void unregisterForVolteSilentRedial(Handler handler) {
    }

    @UnsupportedAppUsage
    public void unsetOnEcbModeExitResponse(Handler handler) {
    }

    public boolean updateCurrentCarrierInProvider() {
        return false;
    }

    public void updatePhoneObject(int i) {
    }

    public boolean useSsOverIms(Message message) {
        return false;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static class SilentRedialParam {
        public int causeCode;
        public PhoneInternalInterface.DialArgs dialArgs;
        public String dialString;

        public SilentRedialParam(String str, int i, PhoneInternalInterface.DialArgs dialArgs) {
            this.dialString = str;
            this.causeCode = i;
            this.dialArgs = dialArgs;
        }
    }

    public IccRecords getIccRecords() {
        return this.mIccRecords.get();
    }

    @UnsupportedAppUsage
    public String getPhoneName() {
        return this.mName;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setPhoneName(String str) {
        this.mName = str;
    }

    public String getActionDetached() {
        return this.mActionDetached;
    }

    public String getActionAttached() {
        return this.mActionAttached;
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public String getSystemProperty(String str, String str2) {
        if (getUnitTestMode()) {
            return null;
        }
        return SystemProperties.get(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Phone(String str, PhoneNotifier phoneNotifier, Context context, CommandsInterface commandsInterface, boolean z, FeatureFlags featureFlags) {
        this(str, phoneNotifier, context, commandsInterface, z, KeepaliveStatus.INVALID_HANDLE, TelephonyComponentFactory.getInstance(), featureFlags);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Phone(String str, PhoneNotifier phoneNotifier, Context context, CommandsInterface commandsInterface, boolean z, int i, TelephonyComponentFactory telephonyComponentFactory, FeatureFlags featureFlags) {
        this.USSD_MAX_QUEUE = 10;
        this.mSmartTempDdsSwitchSupported = false;
        this.mTelephonyTempDdsSwitch = true;
        this.mVmCount = 0;
        this.mIsVoiceCapable = true;
        this.mTimeLastEmergencySmsSentMs = -1L;
        this.mIsVideoCapable = false;
        this.mUiccController = null;
        this.mIccRecords = new AtomicReference<>();
        this.mUiccApplication = new AtomicReference<>();
        this.mImsPhone = null;
        this.mRadioCapability = new AtomicReference<>();
        this.mPreferredUsageSetting = -1;
        this.mUsageSettingFromModem = -1;
        this.mIsUsageSettingSupported = true;
        this.mPreciseCallStateRegistrants = new RegistrantList();
        this.mHandoverRegistrants = new RegistrantList();
        this.mNewRingingConnectionRegistrants = new RegistrantList();
        this.mIncomingRingRegistrants = new RegistrantList();
        this.mDisconnectRegistrants = new RegistrantList();
        this.mServiceStateRegistrants = new RegistrantList();
        this.mMmiCompleteRegistrants = new RegistrantList();
        this.mMmiRegistrants = new RegistrantList();
        this.mUnknownConnectionRegistrants = new RegistrantList();
        this.mSuppServiceFailedRegistrants = new RegistrantList();
        this.mRadioOffOrNotAvailableRegistrants = new RegistrantList();
        this.mSimRecordsLoadedRegistrants = new RegistrantList();
        this.mVideoCapabilityChangedRegistrants = new RegistrantList();
        this.mEmergencyCallToggledRegistrants = new RegistrantList();
        this.mCellInfoRegistrants = new RegistrantList();
        this.mRedialRegistrants = new RegistrantList();
        this.mPhysicalChannelConfigRegistrants = new RegistrantList();
        this.mOtaspRegistrants = new RegistrantList();
        this.mPreferredNetworkTypeRegistrants = new RegistrantList();
        this.mAllowedNetworkTypesForReasons = new HashMap();
        this.mIsCarrierNrSupported = SystemProperties.getBoolean("ro.oplus.radio.IsCarrierNrSupported", true);
        this.mIsNrSupported = SystemProperties.getBoolean("ro.oplus.radio.IsCarrierNrSupported", true);
        this.mIsAllowedNetworkTypesLoadedFromDb = false;
        this.mProvisioningUrlFile = new File("/data/misc/radio/provisioning_urls.xml");
        this.mWrapper = new PhoneWrapper();
        String str2 = "Phone-" + i;
        this.mLogTag = str2;
        this.mPhoneId = i;
        this.mName = str;
        this.mNotifier = phoneNotifier;
        this.mContext = context;
        this.mLooper = Looper.myLooper();
        this.mCi = commandsInterface;
        this.mActionDetached = getClass().getPackage().getName() + ".action_detached";
        this.mActionAttached = getClass().getPackage().getName() + ".action_attached";
        this.mAppSmsManager = telephonyComponentFactory.inject(AppSmsManager.class.getName()).makeAppSmsManager(context);
        this.mLocalLog = new LocalLog(64);
        this.mFeatureFlags = featureFlags;
        setUnitTestMode(z);
        this.mDnsCheckDisabled = PreferenceManager.getDefaultSharedPreferences(context).getBoolean("dns_server_check_disabled_key", false);
        this.mCi.setOnCallRing(this, 14, null);
        this.mIsVoiceCapable = ((TelephonyManager) context.getSystemService("phone")).isVoiceCapable();
        this.mDoesRilSendMultipleCallRing = TelephonyProperties.ril_sends_multiple_call_ring().orElse(Boolean.TRUE).booleanValue();
        Rlog.d(str2, "mDoesRilSendMultipleCallRing=" + this.mDoesRilSendMultipleCallRing);
        this.mCallRingDelay = TelephonyProperties.call_ring_delay().orElse(3000).intValue();
        Rlog.d(str2, "mCallRingDelay=" + this.mCallRingDelay);
        this.mSmsStats = new SmsStats(this);
        this.mSubscriptionManagerService = SubscriptionManagerService.getInstance();
        this.m2gAdminUpdater = new TelephonyAdminReceiver(context, this);
        if (getPhoneType() == 5) {
            return;
        }
        if (TelephonyUtils.IS_DEBUGGABLE) {
            this.mTelephonyTester = new TelephonyTester(this);
        }
        this.mTelephonyComponentFactory = telephonyComponentFactory;
        this.mSmsStorageMonitor = telephonyComponentFactory.inject(SmsStorageMonitor.class.getName()).makeSmsStorageMonitor(this);
        this.mSmsUsageMonitor = this.mTelephonyComponentFactory.inject(SmsUsageMonitor.class.getName()).makeSmsUsageMonitor(context);
        UiccController uiccController = UiccController.getInstance();
        this.mUiccController = uiccController;
        uiccController.registerForIccChanged(this, 30, new Object());
        this.mSimActivationTracker = this.mTelephonyComponentFactory.inject(SimActivationTracker.class.getName()).makeSimActivationTracker(this);
        if (getPhoneType() != 3) {
            this.mCi.registerForSrvccStateChanged(this, 31, null);
        }
        if (featureFlags.enableTelephonyAnalytics()) {
            this.mTelephonyAnalytics = new TelephonyAnalytics(this);
        }
        this.mInterfaceImpl = (IOplusPhone) OplusTelephonyFactory.getInstance().getFeature(IOplusPhone.DEFAULT, this);
    }

    public void createImsPhone() {
        if (getPhoneType() == 3) {
            return;
        }
        synchronized (lockForRadioTechnologyChange) {
            try {
                if (this.mImsPhone == null) {
                    this.mImsPhone = PhoneFactory.makeImsPhone(this.mNotifier, this);
                    CallManager.getInstance().registerPhone(this.mImsPhone);
                    this.mImsPhone.registerForSilentRedial(this, 32, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        EcbmHandler ecbmHandler = this.mEcbmHandler;
        if (ecbmHandler != null) {
            ecbmHandler.updateImsPhone(this.mImsPhone, this.mPhoneId);
        }
        ((IOplusDataNetworkController) OplusTelephonyFactory.getFeatureFromCache(this.mPhoneId, IOplusDataNetworkController.DEFAULT)).registerOnImsCallStateChange();
    }

    public boolean supportsConversionOfCdmaCallerIdMmiCodesWhileRoaming() {
        PersistableBundle configForSubId = ((CarrierConfigManager) getContext().getSystemService("carrier_config")).getConfigForSubId(getSubId());
        if (configForSubId != null) {
            return configForSubId.getBoolean("convert_cdma_caller_id_mmi_codes_while_roaming_on_3gpp_bool", false);
        }
        return false;
    }

    public boolean isClirActivationAndDeactivationPrevented() {
        PersistableBundle configForSubId = ((CarrierConfigManager) getContext().getSystemService("carrier_config")).getConfigForSubId(getSubId());
        if (configForSubId == null) {
            configForSubId = CarrierConfigManager.getDefaultConfig();
        }
        return configForSubId.getBoolean("prevent_clir_activation_and_deactivation_code_bool");
    }

    public boolean shouldPreferInServiceSimForNormalRoutedEmergencyCall() {
        PersistableBundle configForSubId = ((CarrierConfigManager) getContext().getSystemService("carrier_config")).getConfigForSubId(getSubId(), "prefer_in_service_sim_for_normal_routed_emergency_calls_bool");
        if (configForSubId != null) {
            return configForSubId.getBoolean("prefer_in_service_sim_for_normal_routed_emergency_calls_bool", false);
        }
        return false;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        Object obj;
        int i = message.what;
        if (i == 16 || i == 17) {
            handleSetSelectNetwork((AsyncResult) message.obj);
            onSetNetworkSelectionModeCompleted();
            return;
        }
        if (i == 14) {
            Rlog.d(this.mLogTag, "Event EVENT_CALL_RING Received state=" + getState());
            if (((AsyncResult) message.obj).exception == null) {
                PhoneConstants.State state = getState();
                if (!this.mDoesRilSendMultipleCallRing && (state == PhoneConstants.State.RINGING || state == PhoneConstants.State.IDLE)) {
                    int i2 = this.mCallRingContinueToken + 1;
                    this.mCallRingContinueToken = i2;
                    sendIncomingCallRingNotification(i2);
                    return;
                }
                notifyIncomingRing();
                return;
            }
            return;
        }
        if (i == 15) {
            Rlog.d(this.mLogTag, "Event EVENT_CALL_RING_CONTINUE Received state=" + getState());
            if (getState() == PhoneConstants.State.RINGING) {
                sendIncomingCallRingNotification(message.arg1);
                return;
            }
            return;
        }
        if (i != 34) {
            if (i == 38) {
                onCheckForNetworkSelectionModeAutomatic(message);
                return;
            }
            if (i == 63) {
                AsyncResult asyncResult = (AsyncResult) message.obj;
                Throwable th = asyncResult.exception;
                if (th == null) {
                    try {
                        this.mUsageSettingFromModem = ((int[]) asyncResult.result)[0];
                        logd("Received mUsageSettingFromModem=" + this.mUsageSettingFromModem);
                        if (this.mUsageSettingFromModem != this.mPreferredUsageSetting) {
                            this.mCi.setUsageSetting(obtainMessage(64), this.mPreferredUsageSetting);
                            return;
                        }
                        return;
                    } catch (ClassCastException | NullPointerException unused) {
                        Rlog.e(this.mLogTag, "Invalid response for usage setting " + asyncResult.result);
                        return;
                    }
                }
                try {
                    CommandException commandException = (CommandException) th;
                    if (commandException.getCommandError() == CommandException.Error.REQUEST_NOT_SUPPORTED) {
                        this.mIsUsageSettingSupported = false;
                    }
                    Rlog.w(this.mLogTag, "Unexpected failure to retrieve usage setting " + commandException);
                    return;
                } catch (ClassCastException unused2) {
                    Rlog.e(this.mLogTag, "Invalid Exception for usage setting " + asyncResult.exception);
                    return;
                }
            }
            if (i != 64) {
                switch (i) {
                    case 30:
                        AsyncResult asyncResult2 = (AsyncResult) message.obj;
                        Rlog.d(this.mLogTag, "EVENT_ICC_CHANGED, phone id = " + getPhoneId() + ", result = " + ((Integer) asyncResult2.result));
                        if (asyncResult2.userObj != null || (asyncResult2.result != null && getPhoneId() == ((Integer) asyncResult2.result).intValue())) {
                            onUpdateIccAvailability();
                            return;
                        }
                        return;
                    case 31:
                        AsyncResult asyncResult3 = (AsyncResult) message.obj;
                        if (asyncResult3.exception == null) {
                            handleSrvccStateChanged((int[]) asyncResult3.result);
                            return;
                        }
                        Rlog.e(this.mLogTag, "Srvcc exception: " + asyncResult3.exception);
                        return;
                    case 32:
                        Rlog.d(this.mLogTag, "Event EVENT_INITIATE_SILENT_REDIAL Received");
                        AsyncResult asyncResult4 = (AsyncResult) message.obj;
                        if (asyncResult4.exception != null || (obj = asyncResult4.result) == null) {
                            return;
                        }
                        SilentRedialParam silentRedialParam = (SilentRedialParam) obj;
                        String str = silentRedialParam.dialString;
                        PhoneInternalInterface.DialArgs dialArgs = silentRedialParam.dialArgs;
                        if (TextUtils.isEmpty(str)) {
                            return;
                        }
                        try {
                            Connection dialInternal = dialInternal(str, dialArgs);
                            Rlog.d(this.mLogTag, "Notify redial connection changed cn: " + dialInternal);
                            Phone phone = this.mImsPhone;
                            if (phone != null) {
                                phone.notifyRedialConnectionChanged(dialInternal);
                                return;
                            }
                            return;
                        } catch (CallStateException e) {
                            Rlog.e(this.mLogTag, "silent redial failed: " + e);
                            Phone phone2 = this.mImsPhone;
                            if (phone2 != null) {
                                phone2.notifyRedialConnectionChanged(null);
                                return;
                            }
                            return;
                        }
                    default:
                        throw new RuntimeException("unexpected event not handled, msgId=" + message.what);
                }
            }
            AsyncResult asyncResult5 = (AsyncResult) message.obj;
            Throwable th2 = asyncResult5.exception;
            if (th2 != null) {
                try {
                    CommandException commandException2 = (CommandException) th2;
                    if (commandException2.getCommandError() == CommandException.Error.REQUEST_NOT_SUPPORTED) {
                        this.mIsUsageSettingSupported = false;
                    }
                    Rlog.w(this.mLogTag, "Unexpected failure to set usage setting " + commandException2);
                } catch (ClassCastException unused3) {
                    Rlog.e(this.mLogTag, "Invalid Exception for usage setting " + asyncResult5.exception);
                }
            }
        }
    }

    private void handleSrvccStateChanged(int[] iArr) {
        Call.SrvccState srvccState;
        Rlog.d(this.mLogTag, "handleSrvccStateChanged");
        Phone phone = this.mImsPhone;
        Call.SrvccState srvccState2 = Call.SrvccState.NONE;
        if (iArr == null || iArr.length == 0) {
            return;
        }
        int i = iArr[0];
        if (phone != null) {
            phone.notifySrvccState(i);
        }
        ArrayList<Connection> arrayList = null;
        if (i == 0) {
            Call.SrvccState srvccState3 = Call.SrvccState.STARTED;
            if (phone != null) {
                arrayList = phone.getHandoverConnection();
                migrateFrom(phone);
            } else {
                Rlog.d(this.mLogTag, "HANDOVER_STARTED: mImsPhone null");
            }
            srvccState = srvccState3;
        } else if (i == 1) {
            srvccState = Call.SrvccState.COMPLETED;
        } else if (i != 2 && i != 3) {
            return;
        } else {
            srvccState = Call.SrvccState.FAILED;
        }
        getCallTracker().notifySrvccState(srvccState, arrayList);
        notifySrvccStateChanged(i);
        this.mInterfaceImpl.handleSrvccStateChanged(srvccState);
    }

    @UnsupportedAppUsage
    public Context getContext() {
        return this.mContext;
    }

    public void disableDnsCheck(boolean z) {
        this.mDnsCheckDisabled = z;
        SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(getContext()).edit();
        edit.putBoolean("dns_server_check_disabled_key", z);
        edit.apply();
    }

    public boolean isDnsCheckDisabled() {
        return this.mDnsCheckDisabled;
    }

    @UnsupportedAppUsage
    public void registerForPreciseCallStateChanged(Handler handler, int i, Object obj) {
        checkCorrectThread(handler);
        this.mPreciseCallStateRegistrants.addUnique(handler, i, obj);
    }

    @UnsupportedAppUsage
    public void unregisterForPreciseCallStateChanged(Handler handler) {
        this.mPreciseCallStateRegistrants.remove(handler);
    }

    public void registerForHandoverStateChanged(Handler handler, int i, Object obj) {
        checkCorrectThread(handler);
        this.mHandoverRegistrants.addUnique(handler, i, obj);
    }

    public void unregisterForHandoverStateChanged(Handler handler) {
        this.mHandoverRegistrants.remove(handler);
    }

    public void notifyHandoverStateChanged(Connection connection) {
        this.mHandoverRegistrants.notifyRegistrants(new AsyncResult((Object) null, connection, (Throwable) null));
    }

    public void registerForRedialConnectionChanged(Handler handler, int i, Object obj) {
        checkCorrectThread(handler);
        this.mRedialRegistrants.addUnique(handler, i, obj);
    }

    public void unregisterForRedialConnectionChanged(Handler handler) {
        this.mRedialRegistrants.remove(handler);
    }

    public void notifyRedialConnectionChanged(Connection connection) {
        this.mRedialRegistrants.notifyRegistrants(new AsyncResult((Object) null, connection, (Throwable) null));
    }

    public void notifySmsSent(String str) {
        TelephonyManager telephonyManager = (TelephonyManager) getContext().getSystemService("phone");
        if (!this.mFeatureFlags.enforceTelephonyFeatureMappingForPublicApis()) {
            if (telephonyManager == null || !telephonyManager.isEmergencyNumber(str)) {
                return;
            }
            this.mLocalLog.log("Emergency SMS detected, recording time.");
            this.mTimeLastEmergencySmsSentMs = SystemClock.elapsedRealtime();
            return;
        }
        if (this.mContext.getPackageManager() == null || !this.mContext.getPackageManager().hasSystemFeature("android.hardware.telephony.calling") || telephonyManager == null || !telephonyManager.isEmergencyNumber(str)) {
            return;
        }
        this.mLocalLog.log("Emergency SMS detected, recording time.");
        this.mTimeLastEmergencySmsSentMs = SystemClock.elapsedRealtime();
    }

    public boolean isInEmergencySmsMode() {
        PersistableBundle configForSubId;
        int i;
        long j = this.mTimeLastEmergencySmsSentMs;
        if (j == -1 || (configForSubId = ((CarrierConfigManager) getContext().getSystemService("carrier_config")).getConfigForSubId(getSubId())) == null || (i = configForSubId.getInt("emergency_sms_mode_timer_ms_int", 0)) == 0) {
            return false;
        }
        if (i > 300000) {
            i = 300000;
        }
        boolean z = SystemClock.elapsedRealtime() <= j + ((long) i);
        if (!z) {
            this.mTimeLastEmergencySmsSentMs = -1L;
        } else {
            this.mLocalLog.log("isInEmergencySmsMode: queried while eSMS mode is active.");
        }
        return z;
    }

    public void migrateUssdFrom(Phone phone, String str, ResultReceiver resultReceiver) throws UnsupportedOperationException {
        try {
            notifyMigrateUssd(str, resultReceiver);
            migrate(this.mMmiRegistrants, phone.mMmiRegistrants);
        } catch (UnsupportedOperationException e) {
            Rlog.e(this.mLogTag, "Error: " + e);
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void migrateFrom(Phone phone) {
        migrate(this.mHandoverRegistrants, phone.mHandoverRegistrants);
        migrate(this.mPreciseCallStateRegistrants, phone.mPreciseCallStateRegistrants);
        migrate(this.mNewRingingConnectionRegistrants, phone.mNewRingingConnectionRegistrants);
        migrate(this.mIncomingRingRegistrants, phone.mIncomingRingRegistrants);
        migrate(this.mDisconnectRegistrants, phone.mDisconnectRegistrants);
        migrate(this.mServiceStateRegistrants, phone.mServiceStateRegistrants);
        migrate(this.mMmiCompleteRegistrants, phone.mMmiCompleteRegistrants);
        migrate(this.mMmiRegistrants, phone.mMmiRegistrants);
        migrate(this.mUnknownConnectionRegistrants, phone.mUnknownConnectionRegistrants);
        migrate(this.mSuppServiceFailedRegistrants, phone.mSuppServiceFailedRegistrants);
        migrate(this.mCellInfoRegistrants, phone.mCellInfoRegistrants);
        migrate(this.mRedialRegistrants, phone.mRedialRegistrants);
        if (phone.isInEmergencyCall()) {
            setIsInEmergencyCall();
        }
        setEcmCanceledForEmergency(phone.isEcmCanceledForEmergency());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void migrate(RegistrantList registrantList, RegistrantList registrantList2) {
        if (registrantList2 == null) {
            return;
        }
        registrantList2.removeCleared();
        int size = registrantList2.size();
        for (int i = 0; i < size; i++) {
            Registrant registrant = (Registrant) registrantList2.get(i);
            Message messageForRegistrant = registrant.messageForRegistrant();
            if (messageForRegistrant != null) {
                if (messageForRegistrant.obj != CallManager.getInstance().getRegistrantIdentifier() && noHasRegistrant(registrant.getHandler(), registrantList)) {
                    registrantList.add(registrant);
                }
            } else {
                Rlog.d(this.mLogTag, "msg is null");
            }
        }
    }

    public boolean noHasRegistrant(Handler handler, RegistrantList registrantList) {
        int size = registrantList.size();
        for (int i = 0; i < size; i++) {
            Handler handler2 = ((Registrant) registrantList.get(i)).getHandler();
            if (handler2 != null && handler2 == handler) {
                return false;
            }
        }
        return true;
    }

    @UnsupportedAppUsage
    public void registerForUnknownConnection(Handler handler, int i, Object obj) {
        checkCorrectThread(handler);
        this.mUnknownConnectionRegistrants.addUnique(handler, i, obj);
    }

    @UnsupportedAppUsage
    public void unregisterForUnknownConnection(Handler handler) {
        this.mUnknownConnectionRegistrants.remove(handler);
    }

    @UnsupportedAppUsage
    public void registerForNewRingingConnection(Handler handler, int i, Object obj) {
        checkCorrectThread(handler);
        this.mNewRingingConnectionRegistrants.addUnique(handler, i, obj);
    }

    @UnsupportedAppUsage
    public void unregisterForNewRingingConnection(Handler handler) {
        this.mNewRingingConnectionRegistrants.remove(handler);
    }

    public void registerForVideoCapabilityChanged(Handler handler, int i, Object obj) {
        checkCorrectThread(handler);
        this.mVideoCapabilityChangedRegistrants.addUnique(handler, i, obj);
        notifyForVideoCapabilityChanged(this.mIsVideoCapable);
    }

    public void unregisterForVideoCapabilityChanged(Handler handler) {
        this.mVideoCapabilityChangedRegistrants.remove(handler);
    }

    public void registerForInCallVoicePrivacyOn(Handler handler, int i, Object obj) {
        this.mCi.registerForInCallVoicePrivacyOn(handler, i, obj);
    }

    public void unregisterForInCallVoicePrivacyOn(Handler handler) {
        this.mCi.unregisterForInCallVoicePrivacyOn(handler);
    }

    public void registerForInCallVoicePrivacyOff(Handler handler, int i, Object obj) {
        this.mCi.registerForInCallVoicePrivacyOff(handler, i, obj);
    }

    public void unregisterForInCallVoicePrivacyOff(Handler handler) {
        this.mCi.unregisterForInCallVoicePrivacyOff(handler);
    }

    @UnsupportedAppUsage
    public void registerForIncomingRing(Handler handler, int i, Object obj) {
        checkCorrectThread(handler);
        this.mIncomingRingRegistrants.addUnique(handler, i, obj);
    }

    @UnsupportedAppUsage
    public void unregisterForIncomingRing(Handler handler) {
        this.mIncomingRingRegistrants.remove(handler);
    }

    @UnsupportedAppUsage
    public void registerForDisconnect(Handler handler, int i, Object obj) {
        checkCorrectThread(handler);
        this.mDisconnectRegistrants.addUnique(handler, i, obj);
    }

    @UnsupportedAppUsage
    public void unregisterForDisconnect(Handler handler) {
        this.mDisconnectRegistrants.remove(handler);
    }

    public void registerForSuppServiceFailed(Handler handler, int i, Object obj) {
        checkCorrectThread(handler);
        this.mSuppServiceFailedRegistrants.addUnique(handler, i, obj);
    }

    public void unregisterForSuppServiceFailed(Handler handler) {
        this.mSuppServiceFailedRegistrants.remove(handler);
    }

    @UnsupportedAppUsage
    public void registerForMmiInitiate(Handler handler, int i, Object obj) {
        checkCorrectThread(handler);
        this.mMmiRegistrants.addUnique(handler, i, obj);
    }

    @UnsupportedAppUsage
    public void unregisterForMmiInitiate(Handler handler) {
        this.mMmiRegistrants.remove(handler);
    }

    @UnsupportedAppUsage
    public void registerForMmiComplete(Handler handler, int i, Object obj) {
        checkCorrectThread(handler);
        this.mMmiCompleteRegistrants.addUnique(handler, i, obj);
    }

    @UnsupportedAppUsage
    public void unregisterForMmiComplete(Handler handler) {
        checkCorrectThread(handler);
        this.mMmiCompleteRegistrants.remove(handler);
    }

    @UnsupportedAppUsage
    public void setNetworkSelectionModeAutomatic(Message message) {
        Rlog.d(this.mLogTag, "setNetworkSelectionModeAutomatic, querying current mode");
        Message obtainMessage = obtainMessage(38);
        obtainMessage.obj = message;
        this.mCi.getNetworkSelectionMode(obtainMessage);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void onCheckForNetworkSelectionModeAutomatic(android.os.Message r6) {
        /*
            r5 = this;
            java.lang.Object r6 = r6.obj
            android.os.AsyncResult r6 = (android.os.AsyncResult) r6
            java.lang.Object r0 = r6.userObj
            android.os.Message r0 = (android.os.Message) r0
            java.lang.Throwable r1 = r6.exception
            r2 = 1
            if (r1 != 0) goto L22
            java.lang.Object r1 = r6.result
            if (r1 == 0) goto L22
            int[] r1 = (int[]) r1     // Catch: java.lang.Exception -> L22
            r3 = 0
            r1 = r1[r3]     // Catch: java.lang.Exception -> L22
            if (r1 != 0) goto L22
            com.android.internal.telephony.IOplusPhone r1 = r5.mInterfaceImpl     // Catch: java.lang.Exception -> L23
            android.telephony.ServiceState r4 = r5.getServiceState()     // Catch: java.lang.Exception -> L23
            r1.connectLaterWhenOos(r6, r4)     // Catch: java.lang.Exception -> L23
            goto L23
        L22:
            r3 = r2
        L23:
            com.android.internal.telephony.Phone$NetworkSelectMessage r1 = new com.android.internal.telephony.Phone$NetworkSelectMessage
            r1.<init>()
            r1.message = r0
            java.lang.String r0 = ""
            r1.operatorNumeric = r0
            r1.operatorAlphaLong = r0
            r1.operatorAlphaShort = r0
            if (r3 == 0) goto L47
            java.lang.String r6 = r5.mLogTag
            java.lang.String r0 = "setNetworkSelectionModeAutomatic - set network selection auto"
            com.android.telephony.Rlog.d(r6, r0)
            r6 = 17
            android.os.Message r6 = r5.obtainMessage(r6, r1)
            com.android.internal.telephony.CommandsInterface r0 = r5.mCi
            r0.setNetworkSelectionModeAutomatic(r6)
            goto L59
        L47:
            java.lang.String r0 = r5.mLogTag
            java.lang.String r3 = "setNetworkSelectionModeAutomatic - already auto, ignoring"
            com.android.telephony.Rlog.d(r0, r3)
            android.os.Message r0 = r1.message
            if (r0 == 0) goto L54
            r0.arg1 = r2
        L54:
            r6.userObj = r1
            r5.handleSetSelectNetwork(r6)
        L59:
            r5.updateSavedNetworkOperator(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.Phone.onCheckForNetworkSelectionModeAutomatic(android.os.Message):void");
    }

    public void getNetworkSelectionMode(Message message) {
        this.mCi.getNetworkSelectionMode(message);
    }

    public List<ClientRequestStats> getClientRequestStats() {
        return this.mCi.getClientRequestStats();
    }

    @UnsupportedAppUsage
    public void selectNetworkManually(OperatorInfo operatorInfo, boolean z, Message message) {
        NetworkSelectMessage networkSelectMessage = new NetworkSelectMessage();
        networkSelectMessage.message = message;
        if (operatorInfo == null) {
            Rlog.d("NetworkOffer", "Hope add debug" + Log.getStackTraceString(new Throwable()));
            return;
        }
        networkSelectMessage.operatorNumeric = operatorInfo.getOperatorNumeric();
        networkSelectMessage.operatorAlphaLong = operatorInfo.getOperatorAlphaLong();
        networkSelectMessage.operatorAlphaShort = operatorInfo.getOperatorAlphaShort();
        ((IOplusNetworkSelectManager) OplusTelephonyFactory.getFeatureFromCache(this.mPhoneId, IOplusNetworkSelectManager.DEFAULT)).selectNetworkManually(operatorInfo.getOperatorNumeric(), operatorInfo.getRan(), obtainMessage(16, networkSelectMessage));
        if (z) {
            updateSavedNetworkOperator(networkSelectMessage);
        } else {
            clearSavedNetworkSelection();
            updateManualNetworkSelection(networkSelectMessage);
        }
    }

    public void registerForEmergencyCallToggle(Handler handler, int i, Object obj) {
        this.mEmergencyCallToggledRegistrants.add(new Registrant(handler, i, obj));
    }

    public void unregisterForEmergencyCallToggle(Handler handler) {
        this.mEmergencyCallToggledRegistrants.remove(handler);
    }

    public void updateSavedNetworkOperator(NetworkSelectMessage networkSelectMessage) {
        int subId = getSubId();
        if (SubscriptionManager.isValidSubscriptionId(subId)) {
            SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(getContext()).edit();
            edit.putString(NETWORK_SELECTION_KEY + subId, networkSelectMessage.operatorNumeric);
            edit.putString(NETWORK_SELECTION_NAME_KEY + subId, networkSelectMessage.operatorAlphaLong);
            edit.putString(NETWORK_SELECTION_SHORT_KEY + subId, networkSelectMessage.operatorAlphaShort);
            if (!edit.commit()) {
                Rlog.e(this.mLogTag, "failed to commit network selection preference");
            }
            ((IOplusNetworkSelectManager) OplusTelephonyFactory.getFeatureFromCache(this.mPhoneId, IOplusNetworkSelectManager.DEFAULT)).updateNetworkSelectionRule(!TextUtils.isEmpty(networkSelectMessage.operatorNumeric));
            return;
        }
        Rlog.e(this.mLogTag, "Cannot update network selection preference due to invalid subId " + subId);
    }

    protected void updateManualNetworkSelection(NetworkSelectMessage networkSelectMessage) {
        Rlog.e(this.mLogTag, "updateManualNetworkSelection() should be overridden");
    }

    public void handleSetSelectNetwork(AsyncResult asyncResult) {
        Object obj = asyncResult.userObj;
        if (!(obj instanceof NetworkSelectMessage)) {
            Rlog.e(this.mLogTag, "unexpected result from user object.");
            return;
        }
        NetworkSelectMessage networkSelectMessage = (NetworkSelectMessage) obj;
        Message message = networkSelectMessage.message;
        if (message != null) {
            AsyncResult.forMessage(message, asyncResult.result, asyncResult.exception);
            networkSelectMessage.message.sendToTarget();
        }
    }

    @NonNull
    public OperatorInfo getSavedNetworkSelection() {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(getContext());
        String string = defaultSharedPreferences.getString(NETWORK_SELECTION_KEY + getSubId(), PhoneConfigurationManager.SSSS);
        return new OperatorInfo(defaultSharedPreferences.getString(NETWORK_SELECTION_NAME_KEY + getSubId(), PhoneConfigurationManager.SSSS), defaultSharedPreferences.getString(NETWORK_SELECTION_SHORT_KEY + getSubId(), PhoneConfigurationManager.SSSS), string);
    }

    private void clearSavedNetworkSelection() {
        PreferenceManager.getDefaultSharedPreferences(getContext()).edit().remove(NETWORK_SELECTION_KEY + getSubId()).remove(NETWORK_SELECTION_NAME_KEY + getSubId()).remove(NETWORK_SELECTION_SHORT_KEY + getSubId()).commit();
    }

    private void restoreSavedNetworkSelection(Message message) {
        OperatorInfo savedNetworkSelection = getSavedNetworkSelection();
        if (savedNetworkSelection == null || TextUtils.isEmpty(savedNetworkSelection.getOperatorNumeric())) {
            setNetworkSelectionModeAutomatic(message);
        } else {
            selectNetworkManually(savedNetworkSelection, true, message);
        }
    }

    public void saveClirSetting(int i) {
        SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(getContext()).edit();
        edit.putInt(CLIR_KEY + getSubId(), i);
        Rlog.i(this.mLogTag, "saveClirSetting: clir_sub_key" + getSubId() + "=" + i);
        if (edit.commit()) {
            return;
        }
        Rlog.e(this.mLogTag, "Failed to commit CLIR preference");
    }

    private void setUnitTestMode(boolean z) {
        this.mUnitTestMode = z;
    }

    public boolean getUnitTestMode() {
        return this.mUnitTestMode;
    }

    protected void notifyDisconnectP(Connection connection) {
        this.mDisconnectRegistrants.notifyRegistrants(new AsyncResult((Object) null, connection, (Throwable) null));
    }

    @UnsupportedAppUsage
    public void registerForServiceStateChanged(Handler handler, int i, Object obj) {
        this.mServiceStateRegistrants.add(handler, i, obj);
    }

    @UnsupportedAppUsage
    public void unregisterForServiceStateChanged(Handler handler) {
        this.mServiceStateRegistrants.remove(handler);
    }

    @UnsupportedAppUsage
    public void registerForRingbackTone(Handler handler, int i, Object obj) {
        this.mCi.registerForRingbackTone(handler, i, obj);
    }

    @UnsupportedAppUsage
    public void unregisterForRingbackTone(Handler handler) {
        this.mCi.unregisterForRingbackTone(handler);
    }

    public void registerForResendIncallMute(Handler handler, int i, Object obj) {
        this.mCi.registerForResendIncallMute(handler, i, obj);
    }

    public void unregisterForResendIncallMute(Handler handler) {
        this.mCi.unregisterForResendIncallMute(handler);
    }

    public void registerForCellInfo(Handler handler, int i, Object obj) {
        this.mCellInfoRegistrants.add(handler, i, obj);
    }

    public void unregisterForCellInfo(Handler handler) {
        this.mCellInfoRegistrants.remove(handler);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void notifyServiceStateChangedP(ServiceState serviceState) {
        this.mServiceStateRegistrants.notifyRegistrants(new AsyncResult((Object) null, new ServiceState(serviceState), (Throwable) null));
        this.mNotifier.notifyServiceState(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void notifyServiceStateChangedPForSubId(ServiceState serviceState, int i) {
        this.mServiceStateRegistrants.notifyRegistrants(new AsyncResult((Object) null, serviceState, (Throwable) null));
        this.mNotifier.notifyServiceStateForSubId(this, serviceState, i);
    }

    public SimulatedRadioControl getSimulatedRadioControl() {
        return this.mSimulatedRadioControl;
    }

    private void checkCorrectThread(Handler handler) {
        if (handler.getLooper() != this.mLooper) {
            throw new RuntimeException("com.android.internal.telephony.Phone must be used from within one thread");
        }
    }

    @Nullable
    Locale getLocaleFromCarrierProperties() {
        String str = SystemProperties.get("ro.carrier");
        if (str != null && str.length() != 0 && !"unknown".equals(str)) {
            CharSequence[] textArray = this.mContext.getResources().getTextArray(R.array.common_nicknames);
            for (int i = 0; i < textArray.length; i += 3) {
                if (str.equals(textArray[i].toString())) {
                    return Locale.forLanguageTag(textArray[i + 1].toString().replace('_', '-'));
                }
            }
        }
        return null;
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public IccFileHandler getIccFileHandler() {
        IccFileHandler iccFileHandler;
        UiccCardApplication uiccCardApplication = this.mUiccApplication.get();
        if (uiccCardApplication == null) {
            Rlog.d(this.mLogTag, "getIccFileHandler: uiccApplication == null, return null");
            iccFileHandler = null;
        } else {
            iccFileHandler = uiccCardApplication.getIccFileHandler();
        }
        Rlog.d(this.mLogTag, "getIccFileHandler: fh=" + iccFileHandler);
        return iccFileHandler;
    }

    public boolean isRadioOffForThermalMitigation() {
        ServiceStateTracker serviceStateTracker = getServiceStateTracker();
        return serviceStateTracker != null && serviceStateTracker.getRadioPowerOffReasons().contains(1);
    }

    public SignalStrengthController getSignalStrengthController() {
        Log.wtf(this.mLogTag, "getSignalStrengthController return null.");
        return null;
    }

    public void setVoiceActivationState(int i) {
        this.mSimActivationTracker.setVoiceActivationState(i);
    }

    public void setDataActivationState(int i) {
        this.mSimActivationTracker.setDataActivationState(i);
    }

    public int getVoiceActivationState() {
        return this.mSimActivationTracker.getVoiceActivationState();
    }

    public int getDataActivationState() {
        return this.mSimActivationTracker.getDataActivationState();
    }

    public void updateVoiceMail() {
        Rlog.e(this.mLogTag, "updateVoiceMail() should be overridden");
    }

    public IccCardApplicationStatus.AppType getCurrentUiccAppType() {
        UiccCardApplication uiccCardApplication = this.mUiccApplication.get();
        if (uiccCardApplication != null) {
            return uiccCardApplication.getType();
        }
        return IccCardApplicationStatus.AppType.APPTYPE_UNKNOWN;
    }

    @UnsupportedAppUsage
    public String getIccSerialNumber() {
        IccRecords iccRecords = this.mIccRecords.get();
        if (iccRecords != null) {
            return iccRecords.getIccId();
        }
        return null;
    }

    public String getFullIccSerialNumber() {
        IccRecords iccRecords = this.mIccRecords.get();
        if (iccRecords != null) {
            return iccRecords.getFullIccId();
        }
        return null;
    }

    public boolean getIccRecordsLoaded() {
        IccRecords iccRecords = this.mIccRecords.get();
        if (iccRecords != null) {
            return iccRecords.getRecordsLoaded();
        }
        return false;
    }

    public void setCellInfoMinInterval(int i) {
        getServiceStateTracker().setCellInfoMinInterval(i);
    }

    public List<CellInfo> getAllCellInfo() {
        return getServiceStateTracker().getAllCellInfo();
    }

    public void requestCellInfoUpdate(WorkSource workSource, Message message) {
        getServiceStateTracker().requestAllCellInfo(workSource, message);
    }

    public CellIdentity getCurrentCellIdentity() {
        return getServiceStateTracker().getCellIdentity();
    }

    public void getCellIdentity(WorkSource workSource, Message message) {
        getServiceStateTracker().requestCellIdentity(workSource, message);
    }

    public void setCellInfoListRate(int i, WorkSource workSource) {
        this.mCi.setCellInfoListRate(i, null, workSource);
    }

    public boolean getMessageWaitingIndicator() {
        return this.mVmCount != 0;
    }

    protected int getCallForwardingIndicatorFromSharedPref() {
        String string;
        int subId = getSubId();
        if (SubscriptionManager.isValidSubscriptionId(subId)) {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.mContext);
            int i = defaultSharedPreferences.getInt(CF_STATUS + subId, -1);
            Rlog.d(this.mLogTag, "getCallForwardingIndicatorFromSharedPref: for subId " + subId + "= " + i);
            if (i == -1 && (string = defaultSharedPreferences.getString(CF_ID, null)) != null) {
                if (string.equals(getSubscriberId())) {
                    i = defaultSharedPreferences.getInt(CF_STATUS, 0);
                    setCallForwardingIndicatorInSharedPref(i == 1);
                    Rlog.d(this.mLogTag, "getCallForwardingIndicatorFromSharedPref: " + i);
                } else {
                    Rlog.d(this.mLogTag, "getCallForwardingIndicatorFromSharedPref: returning DISABLED as status for matching subscriberId not found");
                }
                SharedPreferences.Editor edit = defaultSharedPreferences.edit();
                edit.remove(CF_ID);
                edit.remove(CF_STATUS);
                edit.apply();
            }
            return i;
        }
        Rlog.e(this.mLogTag, "getCallForwardingIndicatorFromSharedPref: invalid subId " + subId);
        return 0;
    }

    protected void setCallForwardingIndicatorInSharedPref(boolean z) {
        int subId = getSubId();
        Rlog.i(this.mLogTag, "setCallForwardingIndicatorInSharedPref: Storing status = " + (z ? 1 : 0) + " in pref " + CF_STATUS + subId);
        SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(this.mContext).edit();
        StringBuilder sb = new StringBuilder();
        sb.append(CF_STATUS);
        sb.append(subId);
        edit.putInt(sb.toString(), z ? 1 : 0);
        edit.apply();
    }

    public void setVoiceCallForwardingFlag(int i, boolean z, String str) {
        setCallForwardingIndicatorInSharedPref(z);
        IccRecords iccRecords = getIccRecords();
        if (iccRecords != null) {
            iccRecords.setVoiceCallForwardingFlag(i, z, str);
        }
        notifyCallForwardingIndicator();
    }

    public void setVoiceCallForwardingFlag(IccRecords iccRecords, int i, boolean z, String str) {
        IccRecords iccRecords2;
        setCallForwardingIndicatorInSharedPref(z);
        UiccController uiccController = UiccController.getInstance();
        if (uiccController != null && (iccRecords2 = uiccController.getIccRecords(this.mPhoneId, 1)) != null) {
            iccRecords2.setVoiceCallForwardingFlag(i, z, str);
        }
        notifyCallForwardingIndicator();
    }

    public boolean getCallForwardingIndicator() {
        UiccController uiccController = this.mUiccController;
        IccRecords iccRecords = uiccController != null ? uiccController.getIccRecords(this.mPhoneId, 1) : null;
        int voiceCallForwardingFlag = iccRecords != null ? iccRecords.getVoiceCallForwardingFlag() : -1;
        if (voiceCallForwardingFlag == -1) {
            voiceCallForwardingFlag = getCallForwardingIndicatorFromSharedPref();
        }
        if (Build.isMtkPlatform()) {
            PersistableBundle configForSubId = ((CarrierConfigManager) getContext().getSystemService("carrier_config")).getConfigForSubId(getSubId());
            if (configForSubId != null && configForSubId.getBoolean("oplus_cf_notication_sharepref_first", false) && voiceCallForwardingFlag != 1) {
                Rlog.w(this.mLogTag, "oplus_cf_notication_sharepref_first = true");
                voiceCallForwardingFlag = getCallForwardingIndicatorFromSharedPref();
            }
            String str = this.mLogTag;
            StringBuilder sb = new StringBuilder();
            sb.append("getCallForwardingIndicator: iccForwardingFlag=");
            sb.append(iccRecords != null ? Integer.valueOf(iccRecords.getVoiceCallForwardingFlag()) : "null");
            sb.append(", sharedPrefFlag=");
            sb.append(getCallForwardingIndicatorFromSharedPref());
            Rlog.w(str, sb.toString());
        } else {
            String str2 = this.mLogTag;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("getCallForwardingIndicator: iccForwardingFlag=");
            sb2.append(iccRecords != null ? Integer.valueOf(iccRecords.getVoiceCallForwardingFlag()) : "null");
            sb2.append(", sharedPrefFlag=");
            sb2.append(getCallForwardingIndicatorFromSharedPref());
            Rlog.v(str2, sb2.toString());
        }
        return voiceCallForwardingFlag == 1 || getVideoCallForwardingPreference();
    }

    public void setVideoCallForwardingPreference(boolean z) {
        Rlog.d(this.mLogTag, "Set video call forwarding info to preferences enabled = " + z + "subId = " + getSubId());
        SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(this.mContext).edit();
        StringBuilder sb = new StringBuilder();
        sb.append(CF_VIDEO);
        sb.append(getSubId());
        edit.putBoolean(sb.toString(), z);
        edit.commit();
    }

    public boolean getVideoCallForwardingPreference() {
        Rlog.d(this.mLogTag, "Get video call forwarding info from preferences");
        return PreferenceManager.getDefaultSharedPreferences(this.mContext).getBoolean(CF_VIDEO + getSubId(), false);
    }

    public CarrierSignalAgent getCarrierSignalAgent() {
        return this.mCarrierSignalAgent;
    }

    public CarrierActionAgent getCarrierActionAgent() {
        return this.mCarrierActionAgent;
    }

    public void queryCdmaRoamingPreference(Message message) {
        this.mCi.queryCdmaRoamingPreference(message);
    }

    public void queryCdmaSubscriptionMode(Message message) {
        this.mCi.getCdmaSubscriptionSource(message);
    }

    @NonNull
    public SignalStrength getSignalStrength() {
        SignalStrengthController signalStrengthController = getSignalStrengthController();
        if (signalStrengthController == null) {
            return new SignalStrength();
        }
        return signalStrengthController.getSignalStrength();
    }

    public boolean isConcurrentVoiceAndDataAllowed() {
        ServiceStateTracker serviceStateTracker = getServiceStateTracker();
        if (serviceStateTracker == null) {
            return false;
        }
        return serviceStateTracker.isConcurrentVoiceAndDataAllowed();
    }

    public void setCdmaRoamingPreference(int i, Message message) {
        this.mCi.setCdmaRoamingPreference(i, message);
    }

    public void setCdmaSubscriptionMode(int i, Message message) {
        this.mCi.setCdmaSubscriptionSource(i, message);
    }

    public long getEffectiveAllowedNetworkTypes() {
        long allNetworkTypesBitmask = TelephonyManager.getAllNetworkTypesBitmask();
        synchronized (this.mAllowedNetworkTypesForReasons) {
            try {
                Iterator<Long> it = this.mAllowedNetworkTypesForReasons.values().iterator();
                while (it.hasNext()) {
                    allNetworkTypesBitmask &= it.next().longValue();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        boolean z = false;
        IOplusNetworkManager iOplusNetworkManager = (IOplusNetworkManager) OplusTelephonyFactory.getInstance().getFeature(IOplusNetworkManager.DEFAULT, new Object[0]);
        if (iOplusNetworkManager != null) {
            if (this.mIsNrSupported && iOplusNetworkManager.isRegionLockNrSupported()) {
                z = true;
            }
            this.mIsCarrierNrSupported = z;
        }
        if (!this.mIsCarrierNrSupported) {
            allNetworkTypesBitmask &= -524289;
        }
        if (iOplusNetworkManager != null && iOplusNetworkManager.is2gForbidden(this.mPhoneId)) {
            logd("is2gForbidden() disabling 2g in getEffectiveAllowedNetworkTypes");
            allNetworkTypesBitmask &= -32844;
        }
        if (this.m2gAdminUpdater.isCellular2gDisabled()) {
            logd("SubId " + getSubId() + " disabling 2g in getEffectiveAllowedNetworkTypes according to admin user restriction");
            allNetworkTypesBitmask &= -32844;
        }
        logd("SubId" + getSubId() + ",getEffectiveAllowedNetworkTypes: " + TelephonyManager.convertNetworkTypeBitmaskToString(allNetworkTypesBitmask));
        return allNetworkTypesBitmask;
    }

    public void notifyAllowedNetworkTypesChanged(int i) {
        logd("SubId" + getSubId() + ",notifyAllowedNetworkTypesChanged: reason: " + i + " value:" + TelephonyManager.convertNetworkTypeBitmaskToString(getAllowedNetworkTypes(i)));
        this.mNotifier.notifyAllowedNetworkTypesChanged(this, i, getAllowedNetworkTypes(i));
    }

    public void isNrDualConnectivityEnabled(Message message, WorkSource workSource) {
        this.mCi.isNrDualConnectivityEnabled(message, workSource);
    }

    public void setNrDualConnectivityState(int i, Message message, WorkSource workSource) {
        this.mCi.setNrDualConnectivityState(i, message, workSource);
    }

    public long getAllowedNetworkTypes(int i) {
        long longValue;
        long rafFromNetworkType = RadioAccessFamily.getRafFromNetworkType(RILConstants.PREFERRED_NETWORK_MODE);
        if (!TelephonyManager.isValidAllowedNetworkTypesReason(i)) {
            throw new IllegalArgumentException("AllowedNetworkTypes NumberFormat exception");
        }
        synchronized (this.mAllowedNetworkTypesForReasons) {
            longValue = this.mAllowedNetworkTypesForReasons.getOrDefault(Integer.valueOf(i), Long.valueOf(rafFromNetworkType)).longValue();
        }
        if (!this.mIsCarrierNrSupported && i == 2) {
            longValue = updateAllowedNetworkTypeForCarrierWithCarrierConfig();
        }
        logd("SubId" + getSubId() + ",get allowed network types " + convertAllowedNetworkTypeMapIndexToDbName(i) + ": value = " + TelephonyManager.convertNetworkTypeBitmaskToString(longValue));
        return longValue;
    }

    public void loadAllowedNetworksFromSubscriptionDatabase() {
        SubscriptionInfoInternal subscriptionInfoInternal = this.mSubscriptionManagerService.getSubscriptionInfoInternal(getSubId());
        String allowedNetworkTypesForReasons = subscriptionInfoInternal != null ? subscriptionInfoInternal.getAllowedNetworkTypesForReasons() : null;
        this.mIsAllowedNetworkTypesLoadedFromDb = SubscriptionManager.isValidSubscriptionId(getSubId());
        if (TextUtils.isEmpty(allowedNetworkTypesForReasons)) {
            return;
        }
        logd("SubId" + getSubId() + ",load allowed network types : value = " + allowedNetworkTypesForReasons);
        HashMap hashMap = new HashMap(this.mAllowedNetworkTypesForReasons);
        this.mAllowedNetworkTypesForReasons.clear();
        try {
            for (String str : allowedNetworkTypesForReasons.trim().split(",")) {
                String[] split = str.trim().toLowerCase(Locale.ROOT).split("=");
                if (split.length != 2) {
                    Rlog.e(this.mLogTag, "Invalid ALLOWED_NETWORK_TYPES from DB, value = " + str);
                } else {
                    int convertAllowedNetworkTypeDbNameToMapIndex = convertAllowedNetworkTypeDbNameToMapIndex(split[0]);
                    long parseLong = Long.parseLong(split[1]);
                    if (TelephonyManager.isValidAllowedNetworkTypesReason(convertAllowedNetworkTypeDbNameToMapIndex) && parseLong != -1) {
                        synchronized (this.mAllowedNetworkTypesForReasons) {
                            this.mAllowedNetworkTypesForReasons.put(Integer.valueOf(convertAllowedNetworkTypeDbNameToMapIndex), Long.valueOf(parseLong));
                        }
                        if (!hashMap.containsKey(Integer.valueOf(convertAllowedNetworkTypeDbNameToMapIndex)) || ((Long) hashMap.get(Integer.valueOf(convertAllowedNetworkTypeDbNameToMapIndex))).longValue() != parseLong) {
                            if (hashMap.containsKey(Integer.valueOf(convertAllowedNetworkTypeDbNameToMapIndex))) {
                                hashMap.remove(Integer.valueOf(convertAllowedNetworkTypeDbNameToMapIndex));
                            }
                            notifyAllowedNetworkTypesChanged(convertAllowedNetworkTypeDbNameToMapIndex);
                        }
                    }
                }
            }
        } catch (NumberFormatException e) {
            Rlog.e(this.mLogTag, "allowedNetworkTypes NumberFormat exception" + e);
        }
        Iterator it = hashMap.keySet().iterator();
        while (it.hasNext()) {
            notifyAllowedNetworkTypesChanged(((Integer) it.next()).intValue());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int convertAllowedNetworkTypeDbNameToMapIndex(String str) {
        char c;
        switch (str.hashCode()) {
            case -631655759:
                if (str.equals("enable_2g")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 3599307:
                if (str.equals("user")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 106858757:
                if (str.equals("power")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 554360568:
                if (str.equals("carrier")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0) {
            return 0;
        }
        if (c == 1) {
            return 1;
        }
        if (c != 2) {
            return c != 3 ? -1 : 3;
        }
        return 2;
    }

    public static String convertAllowedNetworkTypeMapIndexToDbName(int i) {
        if (i == 0) {
            return "user";
        }
        if (i == 1) {
            return "power";
        }
        if (i == 2) {
            return "carrier";
        }
        if (i == 3) {
            return "enable_2g";
        }
        throw new IllegalArgumentException("No DB name conversion available for allowed network type reason: " + i + ". Did you forget to add an ALLOWED_NETWORK_TYPE_TEXT entry for a new reason?");
    }

    private long updateAllowedNetworkTypeForCarrierWithCarrierConfig() {
        long longValue;
        long rafFromNetworkType = RadioAccessFamily.getRafFromNetworkType(RILConstants.PREFERRED_NETWORK_MODE);
        synchronized (this.mAllowedNetworkTypesForReasons) {
            longValue = this.mAllowedNetworkTypesForReasons.getOrDefault(2, Long.valueOf(rafFromNetworkType)).longValue();
        }
        if (this.mIsCarrierNrSupported) {
            return longValue;
        }
        long j = longValue & (-524289);
        logd("Allowed network types for 'carrier' reason is changed by carrier config = " + TelephonyManager.convertNetworkTypeBitmaskToString(j));
        return j;
    }

    public void setAllowedNetworkTypes(int i, long j, @Nullable Message message) {
        String str;
        int subId = getSubId();
        if (!TelephonyManager.isValidAllowedNetworkTypesReason(i)) {
            loge("setAllowedNetworkTypes: Invalid allowed network type reason: " + i);
            if (message != null) {
                AsyncResult.forMessage(message, (Object) null, new CommandException(CommandException.Error.INVALID_ARGUMENTS));
                message.sendToTarget();
                return;
            }
            return;
        }
        if (!SubscriptionManager.isUsableSubscriptionId(subId) || !this.mIsAllowedNetworkTypesLoadedFromDb) {
            loge("setAllowedNetworkTypes: no sim or network type is not loaded. SubscriptionId: " + subId + ", isNetworkTypeLoaded" + this.mIsAllowedNetworkTypesLoadedFromDb);
            if (message != null) {
                AsyncResult.forMessage(message, (Object) null, new CommandException(CommandException.Error.MISSING_RESOURCE));
                message.sendToTarget();
                return;
            }
            return;
        }
        IOplusNetworkManager iOplusNetworkManager = (IOplusNetworkManager) OplusTelephonyFactory.getInstance().getFeature(IOplusNetworkManager.DEFAULT, new Object[0]);
        if (iOplusNetworkManager != null && !iOplusNetworkManager.isAllowedSetNetworkType(this.mPhoneId, i, j)) {
            loge("setAllowedNetworkTypes: user set wrong networkTypes!");
            if (message != null) {
                AsyncResult.forMessage(message, (Object) null, new CommandException(CommandException.Error.INVALID_ARGUMENTS));
                message.sendToTarget();
                return;
            }
            return;
        }
        synchronized (this.mAllowedNetworkTypesForReasons) {
            this.mAllowedNetworkTypesForReasons.put(Integer.valueOf(i), Long.valueOf(j));
            str = (String) this.mAllowedNetworkTypesForReasons.keySet().stream().map(new Function() { // from class: com.android.internal.telephony.Phone$$ExternalSyntheticLambda0
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    String lambda$setAllowedNetworkTypes$0;
                    lambda$setAllowedNetworkTypes$0 = Phone.this.lambda$setAllowedNetworkTypes$0((Integer) obj);
                    return lambda$setAllowedNetworkTypes$0;
                }
            }).collect(Collectors.joining(","));
        }
        SubscriptionManager.setSubscriptionProperty(subId, "allowed_network_types_for_reasons", str);
        logd("setAllowedNetworkTypes: SubId" + subId + ",setAllowedNetworkTypes " + str);
        updateAllowedNetworkTypes(message);
        notifyAllowedNetworkTypesChanged(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String lambda$setAllowedNetworkTypes$0(Integer num) {
        return convertAllowedNetworkTypeMapIndexToDbName(num.intValue()) + "=" + this.mAllowedNetworkTypesForReasons.get(num);
    }

    public void updateAllowedNetworkTypes(Message message) {
        int radioAccessFamily = getRadioAccessFamily();
        if (radioAccessFamily == 0) {
            Rlog.d(this.mLogTag, "setPreferredNetworkType: Abort, unknown RAF: " + radioAccessFamily);
            if (message != null) {
                CommandException commandException = new CommandException(CommandException.Error.GENERIC_FAILURE);
                if (this.mInterfaceImpl.isVirtualConsumerDevice()) {
                    this.mPreferredNetworkTypeRegistrants.notifyRegistrants();
                    commandException = null;
                }
                AsyncResult.forMessage(message, (Object) null, commandException);
                message.sendToTarget();
                return;
            }
            return;
        }
        long j = radioAccessFamily;
        int effectiveAllowedNetworkTypes = (int) (getEffectiveAllowedNetworkTypes() & j);
        IOplusNetworkManager iOplusNetworkManager = (IOplusNetworkManager) OplusTelephonyFactory.getInstance().getFeature(IOplusNetworkManager.DEFAULT, new Object[0]);
        if (iOplusNetworkManager != null) {
            iOplusNetworkManager.savePreferrdNetworkType(this.mPhoneId);
        }
        logd("setAllowedNetworkTypes: modemRafBitMask = " + radioAccessFamily + " ,modemRaf = " + TelephonyManager.convertNetworkTypeBitmaskToString(j) + " ,filteredRafBitMask = " + effectiveAllowedNetworkTypes + " ,filteredRaf = " + TelephonyManager.convertNetworkTypeBitmaskToString(effectiveAllowedNetworkTypes));
        this.mCi.setAllowedNetworkTypesBitmap(effectiveAllowedNetworkTypes, message);
        this.mPreferredNetworkTypeRegistrants.notifyRegistrants();
    }

    public void getAllowedNetworkTypesBitmask(Message message) {
        this.mCi.getAllowedNetworkTypesBitmap(message);
    }

    public void registerForPreferredNetworkTypeChanged(Handler handler, int i, Object obj) {
        checkCorrectThread(handler);
        this.mPreferredNetworkTypeRegistrants.addUnique(handler, i, obj);
    }

    public void unregisterForPreferredNetworkTypeChanged(Handler handler) {
        this.mPreferredNetworkTypeRegistrants.remove(handler);
    }

    public int getCachedAllowedNetworkTypesBitmask() {
        CommandsInterface commandsInterface = this.mCi;
        if (commandsInterface != null && (commandsInterface instanceof BaseCommands)) {
            return ((BaseCommands) commandsInterface).mAllowedNetworkTypesBitmask;
        }
        return RadioAccessFamily.getRafFromNetworkType(RILConstants.PREFERRED_NETWORK_MODE);
    }

    @UnsupportedAppUsage
    public void getSmscAddress(Message message) {
        this.mCi.getSmscAddress(message);
    }

    @UnsupportedAppUsage
    public void setSmscAddress(String str, Message message) {
        this.mCi.setSmscAddress(str, message);
    }

    public void setTTYMode(int i, Message message) {
        this.mCi.setTTYMode(i, message);
    }

    public void setUiTTYMode(int i, Message message) {
        Rlog.d(this.mLogTag, "unexpected setUiTTYMode method call");
    }

    public void queryTTYMode(Message message) {
        this.mCi.queryTTYMode(message);
    }

    public void setBandMode(int i, Message message) {
        this.mCi.setBandMode(i, message);
    }

    public void queryAvailableBandMode(Message message) {
        this.mCi.queryAvailableBandMode(message);
    }

    @UnsupportedAppUsage
    @Deprecated
    public void invokeOemRilRequestRaw(byte[] bArr, Message message) {
        this.mInterfaceImpl.invokeOemRilRequestRaw(bArr, message);
    }

    @UnsupportedAppUsage
    @Deprecated
    public void invokeOemRilRequestStrings(String[] strArr, Message message) {
        this.mInterfaceImpl.invokeOemRilRequestStrings(strArr, message);
    }

    public void nvReadItem(int i, Message message, WorkSource workSource) {
        this.mCi.nvReadItem(i, message, workSource);
    }

    public void nvWriteItem(int i, String str, Message message, WorkSource workSource) {
        this.mCi.nvWriteItem(i, str, message, workSource);
    }

    public void nvWriteCdmaPrl(byte[] bArr, Message message) {
        this.mCi.nvWriteCdmaPrl(bArr, message);
    }

    public void rebootModem(Message message) {
        this.mCi.nvResetConfig(1, message);
    }

    public void resetModemConfig(Message message) {
        this.mCi.nvResetConfig(3, message);
    }

    public void eraseModemConfig(Message message) {
        this.mCi.nvResetConfig(2, message);
    }

    public boolean eraseDataInSharedPreferences() {
        SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(getContext()).edit();
        Rlog.d(this.mLogTag, "Erase all data saved in SharedPreferences");
        edit.clear();
        return edit.commit();
    }

    public void setSystemSelectionChannels(List<RadioAccessSpecifier> list, Message message) {
        this.mCi.setSystemSelectionChannels(list, message);
    }

    public void getSystemSelectionChannels(Message message) {
        this.mCi.getSystemSelectionChannels(message);
    }

    public void notifyDataActivity() {
        this.mNotifier.notifyDataActivity(this);
    }

    private void notifyMessageWaitingIndicator() {
        if (this.mIsVoiceCapable) {
            this.mNotifier.notifyMessageWaitingChanged(this);
        }
    }

    public void notifyDataConnection(PreciseDataConnectionState preciseDataConnectionState) {
        if (this.mInterfaceImpl.isNeedToDelayNotifyDataDisconnectState(this.mPhoneId, preciseDataConnectionState)) {
            return;
        }
        this.mNotifier.notifyDataConnection(this, preciseDataConnectionState);
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public void notifyOtaspChanged(int i) {
        this.mOtaspRegistrants.notifyRegistrants(new AsyncResult((Object) null, Integer.valueOf(i), (Throwable) null));
    }

    public void notifyVoiceActivationStateChanged(int i) {
        this.mNotifier.notifyVoiceActivationStateChanged(this, i);
    }

    public void notifyDataActivationStateChanged(int i) {
        this.mNotifier.notifyDataActivationStateChanged(this, i);
    }

    public void notifyUserMobileDataStateChanged(boolean z) {
        this.mNotifier.notifyUserMobileDataStateChanged(this, z);
    }

    public void notifyDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
        this.mNotifier.notifyDisplayInfoChanged(this, telephonyDisplayInfo);
    }

    public void notifySignalStrength() {
        this.mNotifier.notifySignalStrength(this);
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public PhoneConstants.DataState getDataConnectionState(String str) {
        return PhoneConstants.DataState.DISCONNECTED;
    }

    public void notifyCellInfo(List<CellInfo> list) {
        this.mCellInfoRegistrants.notifyRegistrants(new AsyncResult((Object) null, list, (Throwable) null));
        this.mNotifier.notifyCellInfo(this, list);
    }

    protected void notifyMigrateUssd(String str, ResultReceiver resultReceiver) throws UnsupportedOperationException {
        throw new UnsupportedOperationException("notifyMigrateUssd: not supported");
    }

    public void registerForPhysicalChannelConfig(Handler handler, int i, Object obj) {
        checkCorrectThread(handler);
        Registrant registrant = new Registrant(handler, i, obj);
        this.mPhysicalChannelConfigRegistrants.add(registrant);
        List<PhysicalChannelConfig> physicalChannelConfigList = getPhysicalChannelConfigList();
        if (physicalChannelConfigList != null) {
            registrant.notifyRegistrant(new AsyncResult((Object) null, physicalChannelConfigList, (Throwable) null));
        }
    }

    public void unregisterForPhysicalChannelConfig(Handler handler) {
        this.mPhysicalChannelConfigRegistrants.remove(handler);
    }

    public void notifyPhysicalChannelConfig(List<PhysicalChannelConfig> list) {
        this.mPhysicalChannelConfigRegistrants.notifyRegistrants(new AsyncResult((Object) null, list, (Throwable) null));
        this.mNotifier.notifyPhysicalChannelConfig(this, list);
    }

    public void notifySrvccStateChanged(int i) {
        this.mNotifier.notifySrvccStateChanged(this, i);
    }

    public void notifyEmergencyNumberList() {
        this.mNotifier.notifyEmergencyNumberList(this);
    }

    public void notifyOutgoingEmergencySms(EmergencyNumber emergencyNumber) {
        this.mNotifier.notifyOutgoingEmergencySms(this, emergencyNumber);
    }

    public void notifyDataEnabled(boolean z, int i) {
        this.mNotifier.notifyDataEnabled(this, z, i);
    }

    public void notifyLinkCapacityEstimateChanged(List<LinkCapacityEstimate> list) {
        this.mNotifier.notifyLinkCapacityEstimateChanged(this, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static boolean getInEcmMode() {
        if (DomainSelectionResolver.getInstance().isDomainSelectionSupported()) {
            return EmergencyStateTracker.getInstance().isInEcm();
        }
        return TelephonyProperties.in_ecm_mode().orElse(Boolean.FALSE).booleanValue();
    }

    public boolean isInEcm() {
        return EcbmHandler.getInstance().isInEcm();
    }

    public boolean isInImsEcm() {
        return EcbmHandler.getInstance().isInImsEcm();
    }

    public boolean isInCdmaEcm() {
        Phone phone;
        if (DomainSelectionResolver.getInstance().isDomainSelectionSupported()) {
            return EmergencyStateTracker.getInstance().isInCdmaEcm();
        }
        return getPhoneType() == 2 && isInEcm() && ((phone = this.mImsPhone) == null || !phone.isInImsEcm());
    }

    public void setIsInEcm(boolean z) {
        EcbmHandler.getInstance().setIsInEcm(z);
    }

    public boolean isEcmCanceledForEmergency() {
        return EcbmHandler.getInstance().isEcmCanceledForEmergency();
    }

    public void setEcmCanceledForEmergency(boolean z) {
        EcbmHandler.getInstance().setEcmCanceledForEmergency(z);
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    private static int getVideoState(Call call) {
        Connection earliestConnection = call.getEarliestConnection();
        if (earliestConnection != null) {
            return earliestConnection.getVideoState();
        }
        return 0;
    }

    private boolean isVideoCallOrConference(Call call) {
        if (call.isMultiparty()) {
            return true;
        }
        if (!(call instanceof ImsPhoneCall)) {
            return false;
        }
        ImsCall imsCall = ((ImsPhoneCall) call).getImsCall();
        return imsCall != null && (imsCall.isVideoCall() || imsCall.wasVideoCall());
    }

    public boolean isImsVideoCallOrConferencePresent() {
        Phone phone = this.mImsPhone;
        boolean z = false;
        if (phone != null && (isVideoCallOrConference(phone.getForegroundCall()) || isVideoCallOrConference(this.mImsPhone.getBackgroundCall()) || isVideoCallOrConference(this.mImsPhone.getRingingCall()))) {
            z = true;
        }
        Rlog.d(this.mLogTag, "isImsVideoCallOrConferencePresent: " + z);
        return z;
    }

    public int getVoiceMessageCount() {
        return this.mVmCount;
    }

    public void setVoiceMessageCount(int i) {
        this.mVmCount = i;
        int subId = getSubId();
        if (SubscriptionManager.isValidSubscriptionId(subId)) {
            Rlog.d(this.mLogTag, "setVoiceMessageCount: Storing Voice Mail Count = " + i + " for mVmCountKey = vm_count_key" + subId + " in preferences.");
            SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(this.mContext).edit();
            StringBuilder sb = new StringBuilder();
            sb.append("vm_count_key");
            sb.append(subId);
            edit.putInt(sb.toString(), i);
            edit.apply();
        } else {
            Rlog.e(this.mLogTag, "setVoiceMessageCount in sharedPreference: invalid subId " + subId);
        }
        IccRecords iccRecords = UiccController.getInstance().getIccRecords(this.mPhoneId, 1);
        if (iccRecords != null) {
            Rlog.d(this.mLogTag, "setVoiceMessageCount: updating SIM Records");
            iccRecords.setVoiceMessageWaiting(1, i);
        } else {
            Rlog.d(this.mLogTag, "setVoiceMessageCount: SIM Records not found");
        }
        notifyMessageWaitingIndicator();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getStoredVoiceMessageCount() {
        int subId = getSubId();
        int i = 0;
        if (SubscriptionManager.from(this.mContext).isActiveSubId(subId)) {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.mContext);
            int i2 = defaultSharedPreferences.getInt("vm_count_key" + subId, -2);
            if (i2 != -2) {
                Rlog.d(this.mLogTag, "getStoredVoiceMessageCount: from preference for subId " + subId + "= " + i2);
                return i2;
            }
            String string = defaultSharedPreferences.getString("vm_id_key", null);
            if (string == null) {
                return 0;
            }
            String subscriberId = getSubscriberId();
            if (subscriberId != null && subscriberId.equals(string)) {
                i = defaultSharedPreferences.getInt("vm_count_key", 0);
                setVoiceMessageCount(i);
                Rlog.d(this.mLogTag, "getStoredVoiceMessageCount: from preference = " + i);
            } else {
                Rlog.d(this.mLogTag, "getStoredVoiceMessageCount: returning 0 as count for matching subscriberId not found");
            }
            SharedPreferences.Editor edit = defaultSharedPreferences.edit();
            edit.remove("vm_id_key");
            edit.remove("vm_count_key");
            edit.apply();
            return i;
        }
        Rlog.e(this.mLogTag, "getStoredVoiceMessageCount: invalid subId " + subId);
        return 0;
    }

    public void sendDialerSpecialCode(String str) {
        this.mInterfaceImpl.handleCustomizedMMICodes(str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        int length = str.length();
        if (length > 8 && str.startsWith("*#*#") && str.endsWith("#*#*")) {
            str = str.substring(4, length - 4);
        }
        BroadcastOptions makeBasic = BroadcastOptions.makeBasic();
        makeBasic.setBackgroundActivityStartsAllowed(true);
        Intent intent = new Intent("android.provider.Telephony.SECRET_CODE", Uri.parse("android_secret_code://" + str));
        intent.addFlags(268435456);
        this.mContext.sendBroadcast(intent, null, makeBasic.toBundle());
        Intent intent2 = new Intent("android.telephony.action.SECRET_CODE", Uri.parse("android_secret_code://" + str));
        intent2.addFlags(268435456);
        this.mContext.sendBroadcast(intent2, null, makeBasic.toBundle());
    }

    public String getCdmaEriText() {
        return "GSM nw, no ERI";
    }

    @UnsupportedAppUsage
    public void setOnPostDialCharacter(Handler handler, int i, Object obj) {
        this.mPostDialHandler = new Registrant(handler, i, obj);
    }

    public Registrant getPostDialHandler() {
        return this.mPostDialHandler;
    }

    public void registerForOtaspChange(Handler handler, int i, Object obj) {
        checkCorrectThread(handler);
        this.mOtaspRegistrants.addUnique(handler, i, obj);
        new Registrant(handler, i, obj).notifyRegistrant(new AsyncResult((Object) null, Integer.valueOf(getOtasp()), (Throwable) null));
    }

    public void unregisterForOtaspChange(Handler handler) {
        this.mOtaspRegistrants.remove(handler);
    }

    public void registerForSignalInfo(Handler handler, int i, Object obj) {
        this.mCi.registerForSignalInfo(handler, i, obj);
    }

    public void unregisterForSignalInfo(Handler handler) {
        this.mCi.unregisterForSignalInfo(handler);
    }

    public void registerForDisplayInfo(Handler handler, int i, Object obj) {
        this.mCi.registerForDisplayInfo(handler, i, obj);
    }

    public void unregisterForDisplayInfo(Handler handler) {
        this.mCi.unregisterForDisplayInfo(handler);
    }

    public void registerForNumberInfo(Handler handler, int i, Object obj) {
        this.mCi.registerForNumberInfo(handler, i, obj);
    }

    public void unregisterForNumberInfo(Handler handler) {
        this.mCi.unregisterForNumberInfo(handler);
    }

    public void registerForRedirectedNumberInfo(Handler handler, int i, Object obj) {
        this.mCi.registerForRedirectedNumberInfo(handler, i, obj);
    }

    public void unregisterForRedirectedNumberInfo(Handler handler) {
        this.mCi.unregisterForRedirectedNumberInfo(handler);
    }

    public void registerForLineControlInfo(Handler handler, int i, Object obj) {
        this.mCi.registerForLineControlInfo(handler, i, obj);
    }

    public void unregisterForLineControlInfo(Handler handler) {
        this.mCi.unregisterForLineControlInfo(handler);
    }

    public void registerFoT53ClirlInfo(Handler handler, int i, Object obj) {
        this.mCi.registerFoT53ClirlInfo(handler, i, obj);
    }

    public void unregisterForT53ClirInfo(Handler handler) {
        this.mCi.unregisterForT53ClirInfo(handler);
    }

    public void registerForT53AudioControlInfo(Handler handler, int i, Object obj) {
        this.mCi.registerForT53AudioControlInfo(handler, i, obj);
    }

    public void unregisterForT53AudioControlInfo(Handler handler) {
        this.mCi.unregisterForT53AudioControlInfo(handler);
    }

    public void registerForRadioOffOrNotAvailable(Handler handler, int i, Object obj) {
        this.mRadioOffOrNotAvailableRegistrants.addUnique(handler, i, obj);
    }

    public void unregisterForRadioOffOrNotAvailable(Handler handler) {
        this.mRadioOffOrNotAvailableRegistrants.remove(handler);
    }

    private String getProvisioningUrlBaseFromFile() {
        String attributeValue;
        String attributeValue2;
        Configuration configuration = this.mContext.getResources().getConfiguration();
        try {
            FileReader fileReader = new FileReader(this.mProvisioningUrlFile);
            try {
                XmlPullParser newPullParser = Xml.newPullParser();
                newPullParser.setInput(fileReader);
                XmlUtils.beginDocument(newPullParser, "provisioningUrls");
                while (true) {
                    XmlUtils.nextElement(newPullParser);
                    String name = newPullParser.getName();
                    if (name != null) {
                        if (name.equals("provisioningUrl") && (attributeValue = newPullParser.getAttributeValue(null, "mcc")) != null) {
                            try {
                                if (Integer.parseInt(attributeValue) == configuration.mcc && (attributeValue2 = newPullParser.getAttributeValue(null, "mnc")) != null && Integer.parseInt(attributeValue2) == configuration.mnc) {
                                    newPullParser.next();
                                    if (newPullParser.getEventType() == 4) {
                                        String text = newPullParser.getText();
                                        fileReader.close();
                                        return text;
                                    }
                                    continue;
                                }
                            } catch (NumberFormatException e) {
                                Rlog.e(this.mLogTag, "Exception in getProvisioningUrlBaseFromFile: " + e);
                            }
                        }
                    } else {
                        fileReader.close();
                        return null;
                    }
                }
            } catch (Throwable th) {
                try {
                    fileReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (FileNotFoundException unused) {
            Rlog.e(this.mLogTag, "Carrier Provisioning Urls file not found");
            return null;
        } catch (IOException e2) {
            Rlog.e(this.mLogTag, "I/O exception reading Carrier Provisioning Urls file: " + e2);
            return null;
        } catch (XmlPullParserException e3) {
            Rlog.e(this.mLogTag, "Xml parser exception reading Carrier Provisioning Urls file: " + e3);
            return null;
        }
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public String getMobileProvisioningUrl() {
        String provisioningUrlBaseFromFile = getProvisioningUrlBaseFromFile();
        if (TextUtils.isEmpty(provisioningUrlBaseFromFile)) {
            provisioningUrlBaseFromFile = this.mContext.getResources().getString(R.string.permlab_videoWrite);
            Rlog.d(this.mLogTag, "getMobileProvisioningUrl: url from resource =" + provisioningUrlBaseFromFile);
        } else {
            Rlog.d(this.mLogTag, "getMobileProvisioningUrl: url from File =" + provisioningUrlBaseFromFile);
        }
        if (TextUtils.isEmpty(provisioningUrlBaseFromFile)) {
            return provisioningUrlBaseFromFile;
        }
        String line1Number = getLine1Number();
        if (TextUtils.isEmpty(line1Number)) {
            line1Number = "0000000000";
        }
        return String.format(provisioningUrlBaseFromFile, getIccSerialNumber(), getDeviceId(), line1Number);
    }

    public boolean hasMatchedTetherApnSetting() {
        NetworkRegistrationInfo networkRegistrationInfo = getServiceState().getNetworkRegistrationInfo(2, 1);
        if (networkRegistrationInfo != null) {
            return getDataNetworkController().getDataProfileManager().isTetheringDataProfileExisting(networkRegistrationInfo.getAccessNetworkTechnology());
        }
        return false;
    }

    public boolean isDataAllowed() {
        return getDataNetworkController().isInternetDataAllowed(false);
    }

    public void carrierActionSetMeteredApnsEnabled(boolean z) {
        this.mCarrierActionAgent.carrierActionSetMeteredApnsEnabled(z);
    }

    public void carrierActionSetRadioEnabled(boolean z) {
        this.mCarrierActionAgent.carrierActionSetRadioEnabled(z);
    }

    public void carrierActionReportDefaultNetworkStatus(boolean z) {
        this.mCarrierActionAgent.carrierActionReportDefaultNetworkStatus(z);
    }

    public void carrierActionResetAll() {
        this.mCarrierActionAgent.carrierActionReset();
    }

    public void notifyNewRingingConnectionP(Connection connection) {
        Rlog.i(this.mLogTag, String.format("notifyNewRingingConnection: phoneId=[%d], connection=[%s], registrants=[%s]", Integer.valueOf(getPhoneId()), connection, getNewRingingConnectionRegistrantsAsString()));
        if (!this.mIsVoiceCapable) {
            this.mInterfaceImpl.broadcastMoMtFailureEvent(this.mPhoneId, "MtFailureEvent", FROM_DESC + "notifyNewRingingConnectionP," + OemConstant.MT_FAIL_VOICE_NOT_CAPABLE);
            return;
        }
        this.mNewRingingConnectionRegistrants.notifyRegistrants(new AsyncResult((Object) null, connection, (Throwable) null));
    }

    private String getNewRingingConnectionRegistrantsAsString() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.mNewRingingConnectionRegistrants.size(); i++) {
            arrayList.add(this.mNewRingingConnectionRegistrants.get(i).toString());
        }
        return String.join(", ", arrayList);
    }

    public void notifyUnknownConnectionP(Connection connection) {
        this.mUnknownConnectionRegistrants.notifyResult(connection);
    }

    public void notifyForVideoCapabilityChanged(boolean z) {
        this.mIsVideoCapable = z;
        this.mVideoCapabilityChangedRegistrants.notifyRegistrants(new AsyncResult((Object) null, Boolean.valueOf(z), (Throwable) null));
    }

    private void notifyIncomingRing() {
        if (this.mIsVoiceCapable) {
            this.mIncomingRingRegistrants.notifyRegistrants(new AsyncResult((Object) null, this, (Throwable) null));
        }
    }

    private void sendIncomingCallRingNotification(int i) {
        if (this.mIsVoiceCapable && !this.mDoesRilSendMultipleCallRing && i == this.mCallRingContinueToken) {
            Rlog.d(this.mLogTag, "Sending notifyIncomingRing");
            notifyIncomingRing();
            sendMessageDelayed(obtainMessage(15, i, 0), this.mCallRingDelay);
            return;
        }
        Rlog.d(this.mLogTag, "Ignoring ring notification request, mDoesRilSendMultipleCallRing=" + this.mDoesRilSendMultipleCallRing + " token=" + i + " mCallRingContinueToken=" + this.mCallRingContinueToken + " mIsVoiceCapable=" + this.mIsVoiceCapable);
    }

    public void setAlwaysReportSignalStrength(boolean z) {
        DeviceStateMonitor deviceStateMonitor = this.mDeviceStateMonitor;
        if (deviceStateMonitor != null) {
            deviceStateMonitor.setAlwaysReportSignalStrength(z);
        }
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public IsimRecords getIsimRecords() {
        Rlog.e(this.mLogTag, "getIsimRecords() is only supported on LTE devices");
        return null;
    }

    public void setVoiceMessageWaiting(int i, int i2) {
        Rlog.e(this.mLogTag, "Error! This function should never be executed, inactive Phone.");
    }

    public UsimServiceTable getUsimServiceTable() {
        IccRecords iccRecords = this.mIccRecords.get();
        if (iccRecords != null) {
            return iccRecords.getUsimServiceTable();
        }
        return null;
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public UiccCard getUiccCard() {
        return this.mUiccController.getUiccCard(this.mPhoneId);
    }

    public UiccPort getUiccPort() {
        return this.mUiccController.getUiccPort(this.mPhoneId);
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public Phone getImsPhone() {
        return this.mImsPhone;
    }

    @VisibleForTesting
    public void setImsPhone(ImsPhone imsPhone) {
        this.mImsPhone = imsPhone;
    }

    public boolean isOutgoingImsVoiceAllowed() {
        Phone phone = this.mImsPhone;
        if (phone != null) {
            return phone.isOutgoingImsVoiceAllowed();
        }
        return false;
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public boolean isUtEnabled() {
        Phone phone = this.mImsPhone;
        if (phone != null) {
            return phone.isUtEnabled();
        }
        return false;
    }

    @UnsupportedAppUsage
    public int getSubId() {
        return this.mSubscriptionManagerService.getSubId(this.mPhoneId);
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public int getPhoneId() {
        return this.mPhoneId;
    }

    public boolean setRoamingOverride(List<String> list, List<String> list2, List<String> list3, List<String> list4) {
        String iccSerialNumber = getIccSerialNumber();
        if (TextUtils.isEmpty(iccSerialNumber)) {
            return false;
        }
        setRoamingOverrideHelper(list, "gsm_roaming_list_", iccSerialNumber);
        setRoamingOverrideHelper(list2, "gsm_non_roaming_list_", iccSerialNumber);
        setRoamingOverrideHelper(list3, "cdma_roaming_list_", iccSerialNumber);
        setRoamingOverrideHelper(list4, "cdma_non_roaming_list_", iccSerialNumber);
        ServiceStateTracker serviceStateTracker = getServiceStateTracker();
        if (serviceStateTracker == null) {
            return true;
        }
        serviceStateTracker.pollState();
        return true;
    }

    private void setRoamingOverrideHelper(List<String> list, String str, String str2) {
        SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(this.mContext).edit();
        String str3 = str + str2;
        if (list == null || list.isEmpty()) {
            edit.remove(str3).commit();
        } else {
            edit.putStringSet(str3, new HashSet(list)).commit();
        }
    }

    public boolean isMccMncMarkedAsRoaming(String str) {
        return getRoamingOverrideHelper("gsm_roaming_list_", str);
    }

    public boolean isMccMncMarkedAsNonRoaming(String str) {
        return getRoamingOverrideHelper("gsm_non_roaming_list_", str);
    }

    public boolean isSidMarkedAsRoaming(int i) {
        return getRoamingOverrideHelper("cdma_roaming_list_", Integer.toString(i));
    }

    public boolean isSidMarkedAsNonRoaming(int i) {
        return getRoamingOverrideHelper("cdma_non_roaming_list_", Integer.toString(i));
    }

    public boolean isImsRegistered() {
        boolean isImsRegistered;
        Phone phone = this.mImsPhone;
        if (phone != null) {
            isImsRegistered = phone.isImsRegistered();
        } else {
            ServiceStateTracker serviceStateTracker = getServiceStateTracker();
            isImsRegistered = serviceStateTracker != null ? serviceStateTracker.isImsRegistered() : false;
        }
        Rlog.d(this.mLogTag, "isImsRegistered =" + isImsRegistered);
        return isImsRegistered;
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public boolean isWifiCallingEnabled() {
        Phone phone = this.mImsPhone;
        boolean isWifiCallingEnabled = phone != null ? phone.isWifiCallingEnabled() : false;
        Rlog.d(this.mLogTag, "isWifiCallingEnabled =" + isWifiCallingEnabled);
        return isWifiCallingEnabled;
    }

    public boolean isImsCapabilityAvailable(int i, int i2) throws ImsException {
        Phone phone = this.mImsPhone;
        boolean isImsCapabilityAvailable = phone != null ? phone.isImsCapabilityAvailable(i, i2) : false;
        Rlog.d(this.mLogTag, "isImsCapabilityAvailable, capability=" + i + ", regTech=" + i2 + ", isAvailable=" + isImsCapabilityAvailable);
        return isImsCapabilityAvailable;
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    @Deprecated
    public boolean isVolteEnabled() {
        return isVoiceOverCellularImsEnabled();
    }

    public boolean isVoiceOverCellularImsEnabled() {
        Phone phone = this.mImsPhone;
        boolean isVoiceOverCellularImsEnabled = phone != null ? phone.isVoiceOverCellularImsEnabled() : false;
        Rlog.d(this.mLogTag, "isVoiceOverCellularImsEnabled=" + isVoiceOverCellularImsEnabled);
        return isVoiceOverCellularImsEnabled;
    }

    public int getImsRegistrationTech() {
        Phone phone = this.mImsPhone;
        int imsRegistrationTech = phone != null ? phone.getImsRegistrationTech() : -1;
        Rlog.d(this.mLogTag, "getImsRegistrationTechnology =" + imsRegistrationTech);
        return imsRegistrationTech;
    }

    public void getImsRegistrationTech(Consumer<Integer> consumer) {
        Phone phone = this.mImsPhone;
        if (phone != null) {
            phone.getImsRegistrationTech(consumer);
        } else {
            consumer.accept(-1);
        }
    }

    public void getImsRegistrationState(Consumer<Integer> consumer) {
        Phone phone = this.mImsPhone;
        if (phone != null) {
            phone.getImsRegistrationState(consumer);
        } else {
            consumer.accept(0);
        }
    }

    private boolean getRoamingOverrideHelper(String str, String str2) {
        String iccSerialNumber = getIccSerialNumber();
        if (TextUtils.isEmpty(iccSerialNumber) || TextUtils.isEmpty(str2)) {
            return false;
        }
        Set<String> stringSet = PreferenceManager.getDefaultSharedPreferences(this.mContext).getStringSet(str + iccSerialNumber, null);
        if (stringSet == null) {
            return false;
        }
        return stringSet.contains(str2);
    }

    public int getRadioPowerState() {
        return this.mCi.getRadioState();
    }

    public boolean isRadioAvailable() {
        return this.mCi.getRadioState() != 2;
    }

    public boolean isRadioOn() {
        return this.mCi.getRadioState() == 1;
    }

    public void shutdownRadio() {
        this.mInterfaceImpl.notifyForShutDownChanged();
        getServiceStateTracker().requestShutdown();
    }

    public boolean isShuttingDown() {
        return getServiceStateTracker().isDeviceShuttingDown();
    }

    public void setRadioCapability(RadioCapability radioCapability, Message message) {
        this.mCi.setRadioCapability(radioCapability, message);
    }

    public int getRadioAccessFamily() {
        RadioCapability radioCapability = getRadioCapability();
        if (radioCapability == null) {
            return 0;
        }
        return radioCapability.getRadioAccessFamily();
    }

    public String getModemUuId() {
        RadioCapability radioCapability = getRadioCapability();
        return radioCapability == null ? PhoneConfigurationManager.SSSS : radioCapability.getLogicalModemUuid();
    }

    public RadioCapability getRadioCapability() {
        return this.mRadioCapability.get();
    }

    public void radioCapabilityUpdated(RadioCapability radioCapability, boolean z) {
        this.mRadioCapability.set(radioCapability);
        if (SubscriptionManager.isValidSubscriptionId(getSubId())) {
            sendSubscriptionSettings(!this.mContext.getResources().getBoolean(17892014));
        }
        if (z) {
            this.mCi.getImei(obtainMessage(67));
            this.mCi.getDeviceIdentity(obtainMessage(21));
        }
    }

    public void sendSubscriptionSettings(boolean z) {
        if (this.mIsAllowedNetworkTypesLoadedFromDb) {
            updateAllowedNetworkTypes(null);
        }
        if (((IOplusNetworkSelectManager) OplusTelephonyFactory.getFeatureFromCache(this.mPhoneId, IOplusNetworkSelectManager.DEFAULT)).isNeedRestoreNetworkSelection() || z) {
            restoreSavedNetworkSelection(null);
        }
        updateUsageSetting();
    }

    private int getResolvedUsageSetting(int i) {
        SubscriptionInfoInternal subscriptionInfoInternal = this.mSubscriptionManagerService.getSubscriptionInfoInternal(i);
        SubscriptionInfo subscriptionInfo = subscriptionInfoInternal != null ? subscriptionInfoInternal.toSubscriptionInfo() : null;
        if (subscriptionInfo == null) {
            loge("Failed to get SubscriptionInfo for subId=" + i);
            return -1;
        }
        if (subscriptionInfo.getUsageSetting() == -1) {
            return -1;
        }
        if (subscriptionInfo.getUsageSetting() != 0) {
            return subscriptionInfo.getUsageSetting();
        }
        if (subscriptionInfo.isOpportunistic()) {
            return 2;
        }
        return this.mContext.getResources().getInteger(R.integer.config_lidNavigationAccessibility);
    }

    @Override // com.android.internal.telephony.PhoneInternalInterface
    public boolean updateUsageSetting() {
        if (!this.mIsUsageSettingSupported) {
            return false;
        }
        int subId = getSubId();
        if (!SubscriptionManager.isValidSubscriptionId(subId)) {
            return false;
        }
        int i = this.mPreferredUsageSetting;
        int resolvedUsageSetting = getResolvedUsageSetting(subId);
        this.mPreferredUsageSetting = resolvedUsageSetting;
        if (resolvedUsageSetting == -1) {
            loge("Usage Setting is Supported but Preferred Setting Unknown!");
            return false;
        }
        if (resolvedUsageSetting == i) {
            return false;
        }
        String str = "mPreferredUsageSetting=" + this.mPreferredUsageSetting + ", lastPreferredUsageSetting=" + i + ", mUsageSettingFromModem=" + this.mUsageSettingFromModem;
        logd(str);
        this.mLocalLog.log(str);
        int i2 = this.mUsageSettingFromModem;
        if (i2 == -1) {
            this.mCi.getUsageSetting(obtainMessage(63));
            return true;
        }
        if (this.mPreferredUsageSetting == i2) {
            return true;
        }
        this.mCi.setUsageSetting(obtainMessage(64), this.mPreferredUsageSetting);
        return true;
    }

    public void registerForRadioCapabilityChanged(Handler handler, int i, Object obj) {
        this.mCi.registerForRadioCapabilityChanged(handler, i, obj);
    }

    public void unregisterForRadioCapabilityChanged(Handler handler) {
        this.mCi.unregisterForRadioCapabilityChanged(this);
    }

    public boolean isImsAvailable() {
        Phone phone = this.mImsPhone;
        if (phone == null) {
            return false;
        }
        return phone.isImsAvailable();
    }

    @UnsupportedAppUsage(maxTargetSdk = 30, trackingBug = 170729553)
    public boolean isVideoEnabled() {
        Phone phone = this.mImsPhone;
        if (phone != null) {
            return phone.isVideoEnabled();
        }
        return false;
    }

    public void getModemActivityInfo(Message message, WorkSource workSource) {
        if (this.mInterfaceImpl.oemGetModemActivityInfo(message, workSource)) {
            return;
        }
        this.mCi.getModemActivityInfo(message, workSource);
    }

    public void setDataThrottling(Message message, WorkSource workSource, int i, long j) {
        this.mCi.setDataThrottling(message, workSource, i, j);
    }

    public void setAllowedCarriers(CarrierRestrictionRules carrierRestrictionRules, Message message, WorkSource workSource) {
        this.mCi.setAllowedCarriers(carrierRestrictionRules, message, workSource);
    }

    public void getAllowedCarriers(Message message, WorkSource workSource) {
        this.mCi.getAllowedCarriers(message, workSource);
    }

    public Locale getLocaleFromSimAndCarrierPrefs() {
        IccRecords iccRecords = this.mIccRecords.get();
        if (iccRecords != null && iccRecords.getSimLanguage() != null) {
            return new Locale(iccRecords.getSimLanguage());
        }
        return getLocaleFromCarrierProperties();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isMatchGid(String str) {
        String groupIdLevel1 = getGroupIdLevel1();
        int length = str.length();
        return !TextUtils.isEmpty(groupIdLevel1) && groupIdLevel1.length() >= length && groupIdLevel1.substring(0, length).equalsIgnoreCase(str);
    }

    public static void checkWfcWifiOnlyModeBeforeDial(Phone phone, int i, Context context) throws CallStateException {
        if (phone == null || !phone.isWifiCallingEnabled()) {
            ImsManager imsManager = ImsManager.getInstance(context, i);
            if (imsManager.isWfcEnabledByPlatform() && imsManager.isWfcEnabledByUser() && imsManager.getWfcMode() == 0) {
                throw new CallStateException(1, "WFC Wi-Fi Only Mode: IMS not registered");
            }
        }
    }

    public boolean isImsServiceSimultaneousCallingSupportCapable(Context context) {
        ImsManager imsManager;
        if (!this.mFeatureFlags.simultaneousCallingIndications() || (imsManager = ImsManager.getInstance(context, this.mPhoneId)) == null) {
            return false;
        }
        try {
            return imsManager.isCapable(8L);
        } catch (ImsException e) {
            loge("initializeTerminalBasedCallWaiting : exception " + e);
            return false;
        }
    }

    public AppSmsManager getAppSmsManager() {
        return this.mAppSmsManager;
    }

    public void setSimPowerState(int i, Message message, WorkSource workSource) {
        this.mCi.setSimCardPower(i, message, workSource);
    }

    public void setVoNrEnabled(boolean z, Message message, WorkSource workSource) {
        this.mInterfaceImpl.setVoNrEnabled(z, message);
    }

    public void isVoNrEnabled(Message message, WorkSource workSource) {
        this.mInterfaceImpl.isVoNrEnabled(message);
    }

    public static boolean isEmergencyCallOnly() {
        boolean z = false;
        for (Phone phone : PhoneFactory.getPhones()) {
            if (phone != null) {
                ServiceStateTracker serviceStateTracker = phone.getServiceStateTracker();
                ServiceState serviceState = serviceStateTracker.getServiceState();
                if (serviceStateTracker.getCombinedRegState(serviceState) == 0) {
                    return false;
                }
                z |= serviceState.isEmergencyOnly();
            }
        }
        return z;
    }

    @Deprecated
    public HalVersion getHalVersion() {
        return getHalVersion(0);
    }

    public HalVersion getHalVersion(int i) {
        CommandsInterface commandsInterface = this.mCi;
        if (commandsInterface != null && (commandsInterface instanceof RIL)) {
            return ((RIL) commandsInterface).getHalVersion(i);
        }
        return RIL.RADIO_HAL_VERSION_UNKNOWN;
    }

    @NonNull
    public String getOperatorNumeric() {
        return PhoneConfigurationManager.SSSS;
    }

    public VoiceCallSessionStats getVoiceCallSessionStats() {
        return this.mVoiceCallSessionStats;
    }

    @VisibleForTesting
    public void setVoiceCallSessionStats(VoiceCallSessionStats voiceCallSessionStats) {
        this.mVoiceCallSessionStats = voiceCallSessionStats;
    }

    public SmsStats getSmsStats() {
        return this.mSmsStats;
    }

    @VisibleForTesting
    public void setSmsStats(SmsStats smsStats) {
        this.mSmsStats = smsStats;
    }

    public TelephonyAnalytics getTelephonyAnalytics() {
        return this.mTelephonyAnalytics;
    }

    public boolean isDeviceIdle() {
        if (getDeviceStateMonitor() == null) {
            Rlog.e(this.mLogTag, "isDeviceIdle: DeviceStateMonitor is null");
            return false;
        }
        return !r0.shouldEnableHighPowerConsumptionIndications();
    }

    public void notifyDeviceIdleStateChanged(boolean z) {
        SignalStrengthController signalStrengthController = getSignalStrengthController();
        if (signalStrengthController == null) {
            Rlog.e(this.mLogTag, "notifyDeviceIdleStateChanged: SignalStrengthController is null");
        } else {
            signalStrengthController.onDeviceIdleStateChanged(z);
        }
    }

    @NonNull
    public List<String> getEquivalentHomePlmns() {
        return Collections.emptyList();
    }

    @NonNull
    public List<String> getDataServicePackages() {
        return Collections.emptyList();
    }

    public LinkBandwidthEstimator getLinkBandwidthEstimator() {
        return this.mLinkBandwidthEstimator;
    }

    public void getSlicingConfig(Message message) {
        this.mCi.getSlicingConfig(message);
    }

    @NonNull
    public DataNetworkController getDataNetworkController() {
        return this.mDataNetworkController;
    }

    @NonNull
    public DataSettingsManager getDataSettingsManager() {
        return this.mDataNetworkController.getDataSettingsManager();
    }

    @VisibleForTesting
    public boolean isAllowedNetworkTypesLoadedFromDb() {
        return this.mIsAllowedNetworkTypesLoadedFromDb;
    }

    public void startImsTraffic(int i, int i2, int i3, int i4, Message message) {
        this.mCi.startImsTraffic(i, i2, i3, i4, message);
    }

    public void stopImsTraffic(int i, Message message) {
        this.mCi.stopImsTraffic(i, message);
    }

    public void registerForConnectionSetupFailure(Handler handler, int i, Object obj) {
        this.mCi.registerForConnectionSetupFailure(handler, i, obj);
    }

    public void unregisterForConnectionSetupFailure(Handler handler) {
        this.mCi.unregisterForConnectionSetupFailure(handler);
    }

    public void triggerEpsFallback(int i, Message message) {
        this.mCi.triggerEpsFallback(i, message);
    }

    public void setEmergencyMode(int i, @Nullable Message message) {
        this.mCi.setEmergencyMode(i, message);
    }

    public void triggerEmergencyNetworkScan(@NonNull int[] iArr, int i, @Nullable Message message) {
        this.mCi.triggerEmergencyNetworkScan(iArr, i, message);
    }

    public void cancelEmergencyNetworkScan(boolean z, @Nullable Message message) {
        this.mCi.cancelEmergencyNetworkScan(z, message);
    }

    public void exitEmergencyMode(@Nullable Message message) {
        this.mCi.exitEmergencyMode(message);
    }

    public void registerForEmergencyNetworkScan(@NonNull Handler handler, int i, @Nullable Object obj) {
        this.mCi.registerForEmergencyNetworkScan(handler, i, obj);
    }

    public void unregisterForEmergencyNetworkScan(@NonNull Handler handler) {
        this.mCi.unregisterForEmergencyNetworkScan(handler);
    }

    public void triggerImsDeregistration(int i) {
        Phone phone = this.mImsPhone;
        if (phone != null) {
            phone.triggerImsDeregistration(i);
        }
    }

    @Nullable
    public TelephonyTester getTelephonyTester() {
        return this.mTelephonyTester;
    }

    @Nullable
    public UserHandle getUserHandle() {
        int subId = getSubId();
        try {
            SubscriptionManager subscriptionManager = (SubscriptionManager) this.mContext.getSystemService(SubscriptionManager.class);
            if (subscriptionManager != null) {
                return subscriptionManager.getSubscriptionUserHandle(subId);
            }
            return null;
        } catch (IllegalArgumentException e) {
            loge("getUserHandle: ex=" + e);
            return null;
        }
    }

    public boolean isManagedProfile() {
        UserHandle userHandle = getUserHandle();
        UserManager userManager = (UserManager) this.mContext.getSystemService(UserManager.class);
        if (userHandle == null || userManager == null) {
            return false;
        }
        return userManager.isManagedProfile(userHandle.getIdentifier());
    }

    public boolean getNullCipherAndIntegrityEnabledPreference() {
        return PreferenceManager.getDefaultSharedPreferences(getContext()).getBoolean(PREF_NULL_CIPHER_AND_INTEGRITY_ENABLED, true);
    }

    public boolean getIdentifierDisclosureNotificationsPreferenceEnabled() {
        return PreferenceManager.getDefaultSharedPreferences(getContext()).getBoolean(PREF_IDENTIFIER_DISCLOSURE_NOTIFICATIONS_ENABLED, false);
    }

    public boolean getNullCipherNotificationsPreferenceEnabled() {
        return PreferenceManager.getDefaultSharedPreferences(getContext()).getBoolean(PREF_NULL_CIPHER_NOTIFICATIONS_ENABLED, false);
    }

    public void updateImsCallStatus(@NonNull List<ImsCallInfo> list, Message message) {
        this.mCi.updateImsCallStatus(list, message);
    }

    public void setN1ModeEnabled(boolean z, Message message) {
        this.mCi.setN1ModeEnabled(z, message);
    }

    public void isN1ModeEnabled(Message message) {
        this.mCi.isN1ModeEnabled(message);
    }

    public List<CellBroadcastIdRange> getCellBroadcastIdRanges() {
        return new ArrayList();
    }

    public void setCellBroadcastIdRanges(@NonNull List<CellBroadcastIdRange> list, Consumer<Integer> consumer) {
        consumer.accept(1);
    }

    public void startCallbackMode(int i) {
        Rlog.d(this.mLogTag, "startCallbackMode:type=" + i);
        this.mNotifier.notifyCallbackModeStarted(this, i);
    }

    public void stopCallbackMode(int i, int i2) {
        Rlog.d(this.mLogTag, "stopCallbackMode:type=" + i + ", reason=" + i2);
        this.mNotifier.notifyCallbackModeStopped(this, i, i2);
    }

    public void notifyCarrierRoamingNtnModeChanged(boolean z) {
        logd("notifyCarrierRoamingNtnModeChanged active:" + z);
        this.mNotifier.notifyCarrierRoamingNtnModeChanged(this, z);
    }

    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.println("Phone: subId=" + getSubId());
        printWriter.println(" mPhoneId=" + this.mPhoneId);
        printWriter.println(" mCi=" + this.mCi);
        printWriter.println(" mDnsCheckDisabled=" + this.mDnsCheckDisabled);
        printWriter.println(" mDoesRilSendMultipleCallRing=" + this.mDoesRilSendMultipleCallRing);
        printWriter.println(" mCallRingContinueToken=" + this.mCallRingContinueToken);
        printWriter.println(" mCallRingDelay=" + this.mCallRingDelay);
        printWriter.println(" mIsVoiceCapable=" + this.mIsVoiceCapable);
        printWriter.println(" mIccRecords=" + this.mIccRecords.get());
        printWriter.println(" mUiccApplication=" + this.mUiccApplication.get());
        printWriter.println(" mSmsStorageMonitor=" + this.mSmsStorageMonitor);
        printWriter.println(" mSmsUsageMonitor=" + this.mSmsUsageMonitor);
        printWriter.flush();
        printWriter.println(" mLooper=" + this.mLooper);
        printWriter.println(" mContext=" + this.mContext);
        printWriter.println(" mNotifier=" + this.mNotifier);
        printWriter.println(" mSimulatedRadioControl=" + this.mSimulatedRadioControl);
        printWriter.println(" mUnitTestMode=" + this.mUnitTestMode);
        printWriter.println(" isDnsCheckDisabled()=" + isDnsCheckDisabled());
        printWriter.println(" getUnitTestMode()=" + getUnitTestMode());
        printWriter.println(" getState()=" + getState());
        printWriter.println(" getIccSerialNumber()=" + Rlog.pii(this.mLogTag, getIccSerialNumber()));
        printWriter.println(" getIccRecordsLoaded()=" + getIccRecordsLoaded());
        printWriter.println(" getMessageWaitingIndicator()=" + getMessageWaitingIndicator());
        printWriter.println(" getCallForwardingIndicator()=" + getCallForwardingIndicator());
        printWriter.println(" isInEmergencyCall()=" + isInEmergencyCall());
        printWriter.flush();
        printWriter.println(" isInEcm()=" + isInEcm());
        printWriter.println(" getPhoneName()=" + getPhoneName());
        printWriter.println(" getPhoneType()=" + getPhoneType());
        printWriter.println(" getVoiceMessageCount()=" + getVoiceMessageCount());
        printWriter.println(" needsOtaServiceProvisioning=" + needsOtaServiceProvisioning());
        printWriter.println(" isInEmergencySmsMode=" + isInEmergencySmsMode());
        printWriter.println(" isEcmCanceledForEmergency=" + isEcmCanceledForEmergency());
        printWriter.println(" service state=" + getServiceState());
        printWriter.flush();
        printWriter.println("++++++++++++++++++++++++++++++++");
        Phone phone = this.mImsPhone;
        if (phone != null) {
            try {
                phone.dump(fileDescriptor, printWriter, strArr);
            } catch (Exception e) {
                e.printStackTrace();
            }
            printWriter.flush();
            printWriter.println("++++++++++++++++++++++++++++++++");
        }
        DataNetworkController dataNetworkController = this.mDataNetworkController;
        if (dataNetworkController != null) {
            try {
                dataNetworkController.dump(fileDescriptor, printWriter, strArr);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            printWriter.flush();
            printWriter.println("++++++++++++++++++++++++++++++++");
        }
        if (getServiceStateTracker() != null) {
            try {
                getServiceStateTracker().dump(fileDescriptor, printWriter, strArr);
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            printWriter.flush();
            printWriter.println("++++++++++++++++++++++++++++++++");
        }
        if (getEmergencyNumberTracker() != null) {
            try {
                getEmergencyNumberTracker().dump(fileDescriptor, printWriter, strArr);
            } catch (Exception e4) {
                e4.printStackTrace();
            }
            printWriter.flush();
            printWriter.println("++++++++++++++++++++++++++++++++");
        }
        if (getDisplayInfoController() != null) {
            try {
                getDisplayInfoController().dump(fileDescriptor, printWriter, strArr);
            } catch (Exception e5) {
                e5.printStackTrace();
            }
            printWriter.flush();
            printWriter.println("++++++++++++++++++++++++++++++++");
        }
        CarrierResolver carrierResolver = this.mCarrierResolver;
        if (carrierResolver != null) {
            try {
                carrierResolver.dump(fileDescriptor, printWriter, strArr);
            } catch (Exception e6) {
                e6.printStackTrace();
            }
            printWriter.flush();
            printWriter.println("++++++++++++++++++++++++++++++++");
        }
        CarrierActionAgent carrierActionAgent = this.mCarrierActionAgent;
        if (carrierActionAgent != null) {
            try {
                carrierActionAgent.dump(fileDescriptor, printWriter, strArr);
            } catch (Exception e7) {
                e7.printStackTrace();
            }
            printWriter.flush();
            printWriter.println("++++++++++++++++++++++++++++++++");
        }
        CarrierSignalAgent carrierSignalAgent = this.mCarrierSignalAgent;
        if (carrierSignalAgent != null) {
            try {
                carrierSignalAgent.dump(fileDescriptor, printWriter, strArr);
            } catch (Exception e8) {
                e8.printStackTrace();
            }
            printWriter.flush();
            printWriter.println("++++++++++++++++++++++++++++++++");
        }
        if (getCallTracker() != null) {
            try {
                getCallTracker().dump(fileDescriptor, printWriter, strArr);
            } catch (Exception e9) {
                e9.printStackTrace();
            }
            printWriter.flush();
            printWriter.println("++++++++++++++++++++++++++++++++");
        }
        SimActivationTracker simActivationTracker = this.mSimActivationTracker;
        if (simActivationTracker != null) {
            try {
                simActivationTracker.dump(fileDescriptor, printWriter, strArr);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            printWriter.flush();
            printWriter.println("++++++++++++++++++++++++++++++++");
        }
        if (this.mDeviceStateMonitor != null) {
            printWriter.println("DeviceStateMonitor:");
            this.mDeviceStateMonitor.dump(fileDescriptor, printWriter, strArr);
            printWriter.println("++++++++++++++++++++++++++++++++");
        }
        if (this.mSignalStrengthController != null) {
            printWriter.println("SignalStrengthController:");
            this.mSignalStrengthController.dump(fileDescriptor, printWriter, strArr);
            printWriter.println("++++++++++++++++++++++++++++++++");
        }
        AccessNetworksManager accessNetworksManager = this.mAccessNetworksManager;
        if (accessNetworksManager != null) {
            accessNetworksManager.dump(fileDescriptor, printWriter, strArr);
        }
        CommandsInterface commandsInterface = this.mCi;
        if (commandsInterface != null && (commandsInterface instanceof RIL)) {
            try {
                ((RIL) commandsInterface).dump(fileDescriptor, printWriter, strArr);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            printWriter.flush();
            printWriter.println("++++++++++++++++++++++++++++++++");
        }
        if (getCarrierPrivilegesTracker() != null) {
            printWriter.println("CarrierPrivilegesTracker:");
            getCarrierPrivilegesTracker().dump(fileDescriptor, printWriter, strArr);
            printWriter.println("++++++++++++++++++++++++++++++++");
        }
        if (getLinkBandwidthEstimator() != null) {
            printWriter.println("LinkBandwidthEstimator:");
            getLinkBandwidthEstimator().dump(fileDescriptor, printWriter, strArr);
            printWriter.println("++++++++++++++++++++++++++++++++");
        }
        printWriter.println("Phone Local Log: ");
        LocalLog localLog = this.mLocalLog;
        if (localLog != null) {
            try {
                localLog.dump(fileDescriptor, printWriter, strArr);
            } catch (Exception e12) {
                e12.printStackTrace();
            }
            printWriter.flush();
            printWriter.println("++++++++++++++++++++++++++++++++");
        }
        TelephonyAnalytics telephonyAnalytics = this.mTelephonyAnalytics;
        if (telephonyAnalytics != null) {
            try {
                telephonyAnalytics.dump(fileDescriptor, printWriter, strArr);
            } catch (Exception e13) {
                e13.printStackTrace();
            }
        }
    }

    private void logd(String str) {
        Rlog.d(this.mLogTag, "[" + this.mPhoneId + "] " + str);
    }

    private void loge(String str) {
        Rlog.e(this.mLogTag, "[" + this.mPhoneId + "] " + str);
    }

    public String getOemSpn() {
        IOplusServiceStateTracker iOplusServiceStateTracker = (IOplusServiceStateTracker) OplusTelephonyFactory.getFeatureFromCache(getPhoneId(), IOplusServiceStateTracker.DEFAULT);
        if (iOplusServiceStateTracker != null) {
            return iOplusServiceStateTracker.getOemSpn();
        }
        return null;
    }

    public boolean isEmergencyNumber(String str) {
        return PhoneNumberUtils.isEmergencyNumber(getSubId(), str);
    }

    public void exitScbm() {
        this.mInterfaceImpl.exitScbm();
    }

    public void setOnScbmExitResponse(Handler handler, int i, Object obj) {
        this.mInterfaceImpl.setOnScbmExitResponse(handler, i, obj);
    }

    public void unsetOnScbmExitResponse(Handler handler) {
        this.mInterfaceImpl.unsetOnScbmExitResponse(handler);
    }

    public void registerForScbmTimerReset(Handler handler, int i, Object obj) {
        this.mInterfaceImpl.registerForScbmTimerReset(handler, i, obj);
    }

    public void unregisterForScbmTimerReset(Handler handler) {
        this.mInterfaceImpl.unregisterForScbmTimerReset(handler);
    }

    public boolean isInScbm(int i) {
        return this.mInterfaceImpl.isInScbm(i);
    }

    public boolean isInScbm() {
        return this.mInterfaceImpl.isInScbm();
    }

    public boolean isExitScbmFeatureSupported() {
        return this.mInterfaceImpl.isExitScbmFeatureSupported();
    }

    public boolean isScbmTimerCanceledForEmergency() {
        return this.mInterfaceImpl.isScbmTimerCanceledForEmergency();
    }

    public IPhoneWrapper getPhoneWrapper() {
        return this.mWrapper;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    private class PhoneWrapper implements IPhoneWrapper {
        private PhoneWrapper() {
        }

        @Override // com.android.internal.telephony.IPhoneWrapper
        public void migrateFrom(Phone phone) {
            Phone.this.migrateFrom(phone);
        }

        @Override // com.android.internal.telephony.IPhoneWrapper
        public boolean hasHoRegistrants() {
            return Phone.this.mHandoverRegistrants.size() > 0;
        }

        @Override // com.android.internal.telephony.IPhoneWrapper
        public AtomicReference<UiccCardApplication> getUiccApplication() {
            return Phone.this.mUiccApplication;
        }

        @Override // com.android.internal.telephony.IPhoneWrapper
        public RegistrantList getMmiRegistrants() {
            return Phone.this.mMmiRegistrants;
        }
    }
}
