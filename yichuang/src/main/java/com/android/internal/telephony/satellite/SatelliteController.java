package com.android.internal.telephony.satellite;

import android.R;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.bluetooth.BluetoothAdapter;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.nfc.NfcAdapter;
import android.os.AsyncResult;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.HandlerExecutor;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.ICancellationSignal;
import android.os.Looper;
import android.os.Message;
import android.os.PersistableBundle;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.os.UserHandle;
import android.provider.Settings;
import android.provider.Telephony;
import android.telephony.CarrierConfigManager;
import android.telephony.DropBoxManagerLoggerBackend;
import android.telephony.NetworkRegistrationInfo;
import android.telephony.PersistentLogger;
import android.telephony.Rlog;
import android.telephony.ServiceState;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.telephony.satellite.INtnSignalStrengthCallback;
import android.telephony.satellite.ISatelliteCapabilitiesCallback;
import android.telephony.satellite.ISatelliteDatagramCallback;
import android.telephony.satellite.ISatelliteModemStateCallback;
import android.telephony.satellite.ISatelliteProvisionStateCallback;
import android.telephony.satellite.ISatelliteSupportedStateCallback;
import android.telephony.satellite.ISatelliteTransmissionUpdateCallback;
import android.telephony.satellite.NtnSignalStrength;
import android.telephony.satellite.SatelliteCapabilities;
import android.telephony.satellite.SatelliteDatagram;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.uwb.UwbManager;
import com.android.internal.annotations.GuardedBy;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.CommandsInterface;
import com.android.internal.telephony.DeviceStateMonitor;
import com.android.internal.telephony.IIntegerConsumer;
import com.android.internal.telephony.IOplusServiceStateTracker;
import com.android.internal.telephony.OplusTelephonyFactory;
import com.android.internal.telephony.Phone;
import com.android.internal.telephony.PhoneConfigurationManager;
import com.android.internal.telephony.PhoneFactory;
import com.android.internal.telephony.Registrant;
import com.android.internal.telephony.RegistrantList;
import com.android.internal.telephony.configupdate.ConfigParser;
import com.android.internal.telephony.configupdate.ConfigProviderAdaptor;
import com.android.internal.telephony.configupdate.TelephonyConfigUpdateInstallReceiver;
import com.android.internal.telephony.data.AccessNetworksManager$QualifiedNetworksServiceCallback$$ExternalSyntheticLambda0;
import com.android.internal.telephony.data.KeepaliveStatus;
import com.android.internal.telephony.flags.FeatureFlags;
import com.android.internal.telephony.satellite.SatelliteController;
import com.android.internal.telephony.satellite.metrics.CarrierRoamingSatelliteControllerStats;
import com.android.internal.telephony.satellite.metrics.CarrierRoamingSatelliteSessionStats;
import com.android.internal.telephony.satellite.metrics.ControllerMetricsStats;
import com.android.internal.telephony.satellite.metrics.ProvisionMetricsStats;
import com.android.internal.telephony.satellite.metrics.SessionMetricsStats;
import com.android.internal.telephony.subscription.SubscriptionManagerService;
import com.android.internal.telephony.util.NetworkStackConstants;
import com.android.internal.telephony.util.TelephonyUtils;
import com.android.internal.util.FunctionalUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.LongUnaryOperator;
import java.util.function.Supplier;
import java.util.stream.Collectors;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class SatelliteController extends Handler {
    public static final int INVALID_EMERGENCY_CALL_TO_SATELLITE_HANDOVER_TYPE = -1;
    public static final int SATELLITE_MODE_ENABLED_FALSE = 0;
    public static final int SATELLITE_MODE_ENABLED_TRUE = 1;
    public static final String SATELLITE_SHARED_PREF = "satellite_shared_pref";
    public static final String SATELLITE_SUBSCRIPTION_ID = "satellite_subscription_id";
    public static final int TIMEOUT_TYPE_DEMO_POINTING_ALIGNED_DURATION_MILLIS = 2;
    public static final int TIMEOUT_TYPE_DEMO_POINTING_NOT_ALIGNED_DURATION_MILLIS = 3;
    public static final int TIMEOUT_TYPE_WAIT_FOR_SATELLITE_ENABLING_RESPONSE = 1;

    @NonNull
    private static SatelliteController sInstance;

    @GuardedBy({"mRadioStateLock"})
    private boolean mBTStateEnabled;
    private final BTWifiNFCStateReceiver mBTWifiNFCSateReceiver;

    @NonNull
    @GuardedBy({"mCarrierConfigArrayLock"})
    private final SparseArray<PersistableBundle> mCarrierConfigArray;

    @NonNull
    private final Object mCarrierConfigArrayLock;

    @NonNull
    private final CarrierConfigManager.CarrierConfigChangeListener mCarrierConfigChangeListener;

    @NonNull
    private final CarrierConfigManager mCarrierConfigManager;

    @NonNull
    private CarrierRoamingSatelliteControllerStats mCarrierRoamingSatelliteControllerStats;

    @NonNull
    @GuardedBy({"mSatelliteConnectedLock"})
    private final Map<Integer, CarrierRoamingSatelliteSessionStats> mCarrierRoamingSatelliteSessionStatsMap;
    private final CommandsInterface mCi;

    @NonNull
    private final ConfigProviderAdaptor.Callback mConfigDataUpdatedCallback;
    private ContentResolver mContentResolver;

    @NonNull
    private final Context mContext;

    @NonNull
    private final ControllerMetricsStats mControllerMetricsStats;
    private final DeviceStateMonitor mDSM;

    @NonNull
    private final DatagramController mDatagramController;
    private int mDelayInSendingEventDisplayEmergencyMessage;
    private long mDemoPointingAlignedDurationMillis;
    private long mDemoPointingNotAlignedDurationMillis;
    private String mDeviceRotationLockToBackupAndRestore;
    private boolean mDisableBTOnSatelliteEnabled;
    private boolean mDisableNFCOnSatelliteEnabled;
    private boolean mDisableUWBOnSatelliteEnabled;
    private boolean mDisableWifiOnSatelliteEnabled;
    private int mEnforcedEmergencyCallToSatelliteHandoverType;

    @GuardedBy({"mSupportedSatelliteServicesLock"})
    private SparseArray<List<String>> mEntitlementBarredPlmnListPerCarrier;

    @GuardedBy({"mSupportedSatelliteServicesLock"})
    private SparseArray<List<String>> mEntitlementPlmnListPerCarrier;

    @NonNull
    private final FeatureFlags mFeatureFlags;

    @NonNull
    @GuardedBy({"mSatelliteConnectedLock"})
    private final SparseBooleanArray mInitialized;
    private boolean mIsDemoModeEnabled;
    private boolean mIsEmergency;
    private final AtomicBoolean mIsModemEnabledReportingNtnSignalStrength;

    @GuardedBy({"mIsRadioOnLock"})
    private boolean mIsRadioOn;
    private final Object mIsRadioOnLock;

    @NonNull
    @GuardedBy({"mIsSatelliteEnabledLock"})
    private final Map<Integer, Boolean> mIsSatelliteAttachEnabledForCarrierArrayPerSub;

    @GuardedBy({"mIsSatelliteEnabledLock"})
    private Boolean mIsSatelliteEnabled;
    private final Object mIsSatelliteEnabledLock;

    @GuardedBy({"mIsSatelliteSupportedLock"})
    private Boolean mIsSatelliteSupported;
    private final Object mIsSatelliteSupportedLock;

    @GuardedBy({"mSatelliteViaOemProvisionLock"})
    private Boolean mIsSatelliteViaOemProvisioned;

    @GuardedBy({"mLock"})
    private long mLastEmergencyCallTime;

    @NonNull
    @GuardedBy({"mSatelliteConnectedLock"})
    private final SparseBooleanArray mLastNotifiedNtnMode;

    @NonNull
    @GuardedBy({"mSatelliteConnectedLock"})
    private final SparseArray<Long> mLastSatelliteDisconnectedTimesMillis;
    private final AtomicBoolean mLatestRequestedStateForNtnSignalStrengthReport;
    private final Object mLock;

    @GuardedBy({"mSupportedSatelliteServicesLock"})
    private final SparseArray<List<String>> mMergedPlmnListPerCarrier;

    @GuardedBy({"mNeedsSatellitePointingLock"})
    private boolean mNeedsSatellitePointing;
    private final Object mNeedsSatellitePointingLock;

    @GuardedBy({"mRadioStateLock"})
    private boolean mNfcStateEnabled;

    @GuardedBy({"mNtnSignalsStrengthLock"})
    private NtnSignalStrength mNtnSignalStrength;
    private final ConcurrentHashMap<IBinder, INtnSignalStrengthCallback> mNtnSignalStrengthChangedListeners;
    private final Object mNtnSignalsStrengthLock;

    @GuardedBy({"mSatelliteViaOemProvisionLock"})
    private Boolean mOverriddenIsSatelliteViaOemProvisioned;

    @Nullable
    private PersistentLogger mPersistentLogger;

    @NonNull
    private final PointingAppController mPointingAppController;

    @NonNull
    private final ProvisionMetricsStats mProvisionMetricsStats;
    private final Object mRadioStateLock;
    private final AtomicBoolean mRegisteredForNtnSignalStrengthChanged;
    private final AtomicBoolean mRegisteredForPendingDatagramCountWithSatelliteService;
    private final AtomicBoolean mRegisteredForProvisionStateChangedWithSatelliteService;
    private final AtomicBoolean mRegisteredForSatelliteCapabilitiesChanged;
    private final AtomicBoolean mRegisteredForSatelliteModemStateChangedWithSatelliteService;
    private final AtomicBoolean mRegisteredForSatelliteSupportedStateChanged;

    @NonNull
    @GuardedBy({"mSatelliteConnectedLock"})
    private final Map<Integer, List<Integer>> mSatModeCapabilitiesForCarrierRoaming;

    @NonNull
    @GuardedBy({"mIsSatelliteEnabledLock"})
    private final Map<Integer, Set<Integer>> mSatelliteAttachRestrictionForCarrierArray;

    @GuardedBy({"mSatelliteCapabilitiesLock"})
    private SatelliteCapabilities mSatelliteCapabilities;
    private final ConcurrentHashMap<IBinder, ISatelliteCapabilitiesCallback> mSatelliteCapabilitiesChangedListeners;
    private final Object mSatelliteCapabilitiesLock;
    private final RegistrantList mSatelliteConfigUpdateChangedRegistrants;

    @NonNull
    private final Object mSatelliteConnectedLock;
    private long mSatelliteEmergencyModeDurationMillis;

    @GuardedBy({"mSatelliteEnabledRequestLock"})
    private RequestSatelliteEnabledArgument mSatelliteEnabledRequest;
    private final Object mSatelliteEnabledRequestLock;

    @GuardedBy({"mSupportedSatelliteServicesLock"})
    private SparseBooleanArray mSatelliteEntitlementStatusPerCarrier;

    @NonNull
    private final SatelliteModemInterface mSatelliteModemInterface;

    @NonNull
    private final List<String> mSatellitePlmnListFromOverlayConfig;
    private final ConcurrentHashMap<Integer, Consumer<Integer>> mSatelliteProvisionCallbacks;
    private final ConcurrentHashMap<IBinder, ISatelliteProvisionStateCallback> mSatelliteProvisionStateChangedListeners;

    @NonNull
    @GuardedBy({"mSupportedSatelliteServicesLock"})
    private final Map<Integer, Map<String, Set<Integer>>> mSatelliteServicesSupportedByCarriers;

    @NonNull
    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PRIVATE)
    protected SatelliteSessionController mSatelliteSessionController;
    private final ConcurrentHashMap<IBinder, ISatelliteSupportedStateCallback> mSatelliteSupportedStateChangedListeners;
    private final Object mSatelliteViaOemProvisionLock;

    @NonNull
    private SessionMetricsStats mSessionMetricsStats;
    private long mSessionProcessingTimeStamp;
    private long mSessionStartTimeStamp;

    @NonNull
    private SharedPreferences mSharedPreferences;

    @NonNull
    private final SubscriptionManagerService mSubscriptionManagerService;

    @NonNull
    private final Object mSupportedSatelliteServicesLock;
    private final UwbAdapterStateCallback mUwbAdapterStateCallback;

    @GuardedBy({"mRadioStateLock"})
    private boolean mUwbStateEnabled;
    private long mWaitTimeForSatelliteEnablingResponse;
    private boolean mWaitingForDisableSatelliteModemResponse;

    @GuardedBy({"mSatelliteEnabledRequestLock"})
    private boolean mWaitingForRadioDisabled;
    private boolean mWaitingForSatelliteModemOff;

    @NonNull
    @GuardedBy({"mSatelliteConnectedLock"})
    private final SparseBooleanArray mWasSatelliteConnectedViaCarrier;

    @GuardedBy({"mRadioStateLock"})
    private boolean mWifiStateEnabled;
    private static final boolean DEBUG = !"user".equals(Build.TYPE);
    public static final long DEFAULT_CARRIER_EMERGENCY_CALL_WAIT_FOR_CONNECTION_TIMEOUT_MILLIS = TimeUnit.SECONDS.toMillis(30);
    private static AtomicLong sNextSatelliteEnableRequestId = new AtomicLong(0);

    private boolean isHandoverTypeValid(int i) {
        return i == 1 || i == 2;
    }

    public static SatelliteController getInstance() {
        if (sInstance == null) {
            loge("SatelliteController was not yet initialized.");
        }
        return sInstance;
    }

    public static void make(@NonNull Context context, @NonNull FeatureFlags featureFlags) {
        if (sInstance == null) {
            HandlerThread handlerThread = new HandlerThread("SatelliteController");
            handlerThread.start();
            sInstance = new SatelliteController(context, handlerThread.getLooper(), featureFlags);
        }
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PRIVATE)
    public SatelliteController(@NonNull Context context, @NonNull Looper looper, @NonNull FeatureFlags featureFlags) {
        super(looper);
        this.mRadioStateLock = new Object();
        this.mBTStateEnabled = false;
        this.mNfcStateEnabled = false;
        this.mUwbStateEnabled = false;
        this.mWifiStateEnabled = false;
        this.mDisableBTOnSatelliteEnabled = false;
        this.mDisableNFCOnSatelliteEnabled = false;
        this.mDisableUWBOnSatelliteEnabled = false;
        this.mDisableWifiOnSatelliteEnabled = false;
        this.mSatelliteEnabledRequestLock = new Object();
        this.mSatelliteEnabledRequest = null;
        this.mWaitingForRadioDisabled = false;
        this.mWaitingForDisableSatelliteModemResponse = false;
        this.mWaitingForSatelliteModemOff = false;
        this.mRegisteredForProvisionStateChangedWithSatelliteService = new AtomicBoolean(false);
        this.mRegisteredForPendingDatagramCountWithSatelliteService = new AtomicBoolean(false);
        this.mRegisteredForSatelliteModemStateChangedWithSatelliteService = new AtomicBoolean(false);
        this.mRegisteredForNtnSignalStrengthChanged = new AtomicBoolean(false);
        this.mRegisteredForSatelliteCapabilitiesChanged = new AtomicBoolean(false);
        this.mIsModemEnabledReportingNtnSignalStrength = new AtomicBoolean(false);
        this.mLatestRequestedStateForNtnSignalStrengthReport = new AtomicBoolean(false);
        this.mRegisteredForSatelliteSupportedStateChanged = new AtomicBoolean(false);
        this.mSatelliteProvisionCallbacks = new ConcurrentHashMap<>();
        this.mSatelliteProvisionStateChangedListeners = new ConcurrentHashMap<>();
        this.mNtnSignalStrengthChangedListeners = new ConcurrentHashMap<>();
        this.mSatelliteCapabilitiesChangedListeners = new ConcurrentHashMap<>();
        this.mSatelliteSupportedStateChangedListeners = new ConcurrentHashMap<>();
        this.mIsSatelliteSupportedLock = new Object();
        this.mIsSatelliteSupported = null;
        this.mIsDemoModeEnabled = false;
        this.mIsEmergency = false;
        this.mIsSatelliteEnabledLock = new Object();
        this.mIsSatelliteEnabled = null;
        Object obj = new Object();
        this.mIsRadioOnLock = obj;
        this.mIsRadioOn = false;
        this.mSatelliteViaOemProvisionLock = new Object();
        this.mIsSatelliteViaOemProvisioned = null;
        this.mOverriddenIsSatelliteViaOemProvisioned = null;
        this.mSatelliteCapabilitiesLock = new Object();
        this.mNeedsSatellitePointingLock = new Object();
        this.mNeedsSatellitePointing = false;
        this.mNtnSignalsStrengthLock = new Object();
        this.mNtnSignalStrength = new NtnSignalStrength(0);
        this.mSatelliteServicesSupportedByCarriers = new HashMap();
        this.mSupportedSatelliteServicesLock = new Object();
        this.mCarrierConfigArrayLock = new Object();
        this.mCarrierConfigArray = new SparseArray<>();
        this.mSatelliteAttachRestrictionForCarrierArray = new HashMap();
        this.mIsSatelliteAttachEnabledForCarrierArrayPerSub = new HashMap();
        this.mSatelliteConnectedLock = new Object();
        this.mLastSatelliteDisconnectedTimesMillis = new SparseArray<>();
        this.mWasSatelliteConnectedViaCarrier = new SparseBooleanArray();
        this.mLastNotifiedNtnMode = new SparseBooleanArray();
        this.mInitialized = new SparseBooleanArray();
        this.mCarrierRoamingSatelliteSessionStatsMap = new HashMap();
        this.mSatModeCapabilitiesForCarrierRoaming = new HashMap();
        this.mEnforcedEmergencyCallToSatelliteHandoverType = -1;
        this.mDelayInSendingEventDisplayEmergencyMessage = 0;
        this.mSharedPreferences = null;
        this.mPersistentLogger = null;
        this.mSatelliteEntitlementStatusPerCarrier = new SparseBooleanArray();
        this.mEntitlementPlmnListPerCarrier = new SparseArray<>();
        this.mEntitlementBarredPlmnListPerCarrier = new SparseArray<>();
        this.mMergedPlmnListPerCarrier = new SparseArray<>();
        this.mLock = new Object();
        this.mSatelliteConfigUpdateChangedRegistrants = new RegistrantList();
        this.mDeviceRotationLockToBackupAndRestore = null;
        if (isSatellitePersistentLoggingEnabled(context, featureFlags)) {
            this.mPersistentLogger = new PersistentLogger(DropBoxManagerLoggerBackend.getInstance(context));
        }
        this.mContext = context;
        this.mFeatureFlags = featureFlags;
        Phone phone = SatelliteServiceUtils.getPhone();
        CommandsInterface commandsInterface = phone.mCi;
        this.mCi = commandsInterface;
        DeviceStateMonitor deviceStateMonitor = phone.getDeviceStateMonitor();
        this.mDSM = deviceStateMonitor;
        this.mSatelliteModemInterface = SatelliteModemInterface.make(context, this, featureFlags);
        PointingAppController make = PointingAppController.make(context, featureFlags);
        this.mPointingAppController = make;
        this.mControllerMetricsStats = ControllerMetricsStats.make(context);
        this.mProvisionMetricsStats = ProvisionMetricsStats.getOrCreateInstance();
        this.mSessionMetricsStats = SessionMetricsStats.getInstance();
        this.mCarrierRoamingSatelliteControllerStats = CarrierRoamingSatelliteControllerStats.getOrCreateInstance();
        this.mSubscriptionManagerService = SubscriptionManagerService.getInstance();
        this.mDatagramController = DatagramController.make(context, looper, featureFlags, make);
        commandsInterface.registerForRadioStateChanged(this, 23, null);
        synchronized (obj) {
            this.mIsRadioOn = phone.isRadioOn();
        }
        registerForSatelliteProvisionStateChanged();
        registerForPendingDatagramCount();
        registerForSatelliteModemStateChanged();
        registerForServiceStateChanged();
        this.mContentResolver = context.getContentResolver();
        CarrierConfigManager carrierConfigManager = (CarrierConfigManager) context.getSystemService(CarrierConfigManager.class);
        this.mCarrierConfigManager = carrierConfigManager;
        this.mBTWifiNFCSateReceiver = new BTWifiNFCStateReceiver();
        this.mUwbAdapterStateCallback = new UwbAdapterStateCallback();
        initializeSatelliteModeRadios();
        ContentObserver contentObserver = new ContentObserver(this) { // from class: com.android.internal.telephony.satellite.SatelliteController.1
            @Override // android.database.ContentObserver
            public void onChange(boolean z) {
                SatelliteController.this.initializeSatelliteModeRadios();
            }
        };
        ContentResolver contentResolver = this.mContentResolver;
        if (contentResolver != null) {
            contentResolver.registerContentObserver(Settings.Global.getUriFor("satellite_mode_radios"), false, contentObserver);
        }
        this.mSatellitePlmnListFromOverlayConfig = readSatellitePlmnsFromOverlayConfig();
        updateSupportedSatelliteServicesForActiveSubscriptions();
        CarrierConfigManager.CarrierConfigChangeListener carrierConfigChangeListener = new CarrierConfigManager.CarrierConfigChangeListener() { // from class: com.android.internal.telephony.satellite.SatelliteController$$ExternalSyntheticLambda6
            @Override // android.telephony.CarrierConfigManager.CarrierConfigChangeListener
            public final void onCarrierConfigChanged(int i, int i2, int i3, int i4) {
                SatelliteController.this.lambda$new$0(i, i2, i3, i4);
            }
        };
        this.mCarrierConfigChangeListener = carrierConfigChangeListener;
        carrierConfigManager.registerCarrierConfigChangeListener(new HandlerExecutor(new Handler(looper)), carrierConfigChangeListener);
        ConfigProviderAdaptor.Callback callback = new ConfigProviderAdaptor.Callback() { // from class: com.android.internal.telephony.satellite.SatelliteController.2
            @Override // com.android.internal.telephony.configupdate.ConfigProviderAdaptor.Callback
            public void onChanged(@Nullable ConfigParser configParser) {
                SatelliteController.this.sendRequestAsync(40, new SatelliteControllerHandlerRequest(Boolean.TRUE, SatelliteServiceUtils.getPhone()), null);
            }
        };
        this.mConfigDataUpdatedCallback = callback;
        TelephonyConfigUpdateInstallReceiver.getInstance().registerCallback(Executors.newSingleThreadExecutor(), callback);
        deviceStateMonitor.registerForSignalStrengthReportDecision(this, 35, null);
        loadSatelliteSharedPreferences();
        this.mWaitTimeForSatelliteEnablingResponse = getWaitForSatelliteEnablingResponseTimeoutMillis();
        this.mDemoPointingAlignedDurationMillis = getDemoPointingAlignedDurationMillisFromResources();
        this.mDemoPointingNotAlignedDurationMillis = getDemoPointingNotAlignedDurationMillisFromResources();
        this.mSatelliteEmergencyModeDurationMillis = getSatelliteEmergencyModeDurationFromOverlayConfig(context);
    }

    public void registerForConfigUpdateChanged(Handler handler, int i, Object obj) {
        this.mSatelliteConfigUpdateChangedRegistrants.add(new Registrant(handler, i, obj));
    }

    public void unregisterForConfigUpdateChanged(Handler handler) {
        this.mSatelliteConfigUpdateChangedRegistrants.remove(handler);
    }

    public SatelliteConfig getSatelliteConfig() {
        SatelliteConfigParser satelliteConfigParser = getSatelliteConfigParser();
        if (satelliteConfigParser == null) {
            Log.d("SatelliteController", "satelliteConfigParser is not ready");
            return null;
        }
        return satelliteConfigParser.getConfig();
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PRIVATE)
    public SatelliteConfigParser getSatelliteConfigParser() {
        return (SatelliteConfigParser) TelephonyConfigUpdateInstallReceiver.getInstance().getConfigParser(ConfigProviderAdaptor.DOMAIN_SATELLITE);
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PRIVATE)
    protected void initializeSatelliteModeRadios() {
        UwbManager uwbManager;
        WifiManager wifiManager;
        BluetoothAdapter defaultAdapter;
        if (this.mContentResolver != null) {
            IntentFilter intentFilter = new IntentFilter();
            synchronized (this.mRadioStateLock) {
                try {
                    this.mDisableBTOnSatelliteEnabled = false;
                    this.mDisableNFCOnSatelliteEnabled = false;
                    this.mDisableWifiOnSatelliteEnabled = false;
                    this.mDisableUWBOnSatelliteEnabled = false;
                    this.mBTStateEnabled = false;
                    this.mNfcStateEnabled = false;
                    this.mWifiStateEnabled = false;
                    this.mUwbStateEnabled = false;
                    String string = Settings.Global.getString(this.mContentResolver, "satellite_mode_radios");
                    if (string == null) {
                        ploge("initializeSatelliteModeRadios: satelliteModeRadios is null");
                        return;
                    }
                    plogd("Radios To be checked when satellite is on: " + string);
                    if (string.contains("bluetooth") && (defaultAdapter = BluetoothAdapter.getDefaultAdapter()) != null) {
                        this.mDisableBTOnSatelliteEnabled = true;
                        this.mBTStateEnabled = defaultAdapter.isEnabled();
                        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
                    }
                    if (string.contains("nfc")) {
                        NfcAdapter defaultAdapter2 = this.mContext.getApplicationContext() != null ? NfcAdapter.getDefaultAdapter(this.mContext.getApplicationContext()) : null;
                        if (defaultAdapter2 != null) {
                            this.mDisableNFCOnSatelliteEnabled = true;
                            this.mNfcStateEnabled = defaultAdapter2.isEnabled();
                            intentFilter.addAction("android.nfc.action.ADAPTER_STATE_CHANGED");
                        }
                    }
                    if (string.contains("wifi") && (wifiManager = (WifiManager) this.mContext.getSystemService(WifiManager.class)) != null) {
                        this.mDisableWifiOnSatelliteEnabled = true;
                        this.mWifiStateEnabled = wifiManager.isWifiEnabled();
                        intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
                    }
                    try {
                        this.mContext.unregisterReceiver(this.mBTWifiNFCSateReceiver);
                    } catch (IllegalArgumentException e) {
                        plogd("initializeSatelliteModeRadios: unregisterReceiver, e=" + e);
                    }
                    this.mContext.registerReceiver(this.mBTWifiNFCSateReceiver, intentFilter);
                    if (string.contains("uwb") && (uwbManager = (UwbManager) this.mContext.getSystemService(UwbManager.class)) != null) {
                        this.mDisableUWBOnSatelliteEnabled = true;
                        this.mUwbStateEnabled = uwbManager.isUwbEnabled();
                        long clearCallingIdentity = Binder.clearCallingIdentity();
                        try {
                            uwbManager.unregisterAdapterStateCallback(this.mUwbAdapterStateCallback);
                            uwbManager.registerAdapterStateCallback(this.mContext.getMainExecutor(), this.mUwbAdapterStateCallback);
                            Binder.restoreCallingIdentity(clearCallingIdentity);
                        } catch (Throwable th) {
                            Binder.restoreCallingIdentity(clearCallingIdentity);
                            throw th;
                        }
                    }
                    plogd("mDisableBTOnSatelliteEnabled: " + this.mDisableBTOnSatelliteEnabled + " mDisableNFCOnSatelliteEnabled: " + this.mDisableNFCOnSatelliteEnabled + " mDisableWifiOnSatelliteEnabled: " + this.mDisableWifiOnSatelliteEnabled + " mDisableUWBOnSatelliteEnabled: " + this.mDisableUWBOnSatelliteEnabled);
                    plogd("mBTStateEnabled: " + this.mBTStateEnabled + " mNfcStateEnabled: " + this.mNfcStateEnabled + " mWifiStateEnabled: " + this.mWifiStateEnabled + " mUwbStateEnabled: " + this.mUwbStateEnabled);
                } finally {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class UwbAdapterStateCallback implements UwbManager.AdapterStateCallback {
        protected UwbAdapterStateCallback() {
        }

        public String toString(int i) {
            if (i == 0) {
                return "Disabled";
            }
            if (i == 1) {
                return "Inactive";
            }
            if (i == 2) {
                return "Active";
            }
            return PhoneConfigurationManager.SSSS;
        }

        public void onStateChanged(int i, int i2) {
            SatelliteController.this.plogd("UwbAdapterStateCallback#onStateChanged() called, state = " + toString(i));
            SatelliteController.this.plogd("Adapter state changed reason " + String.valueOf(i2));
            synchronized (SatelliteController.this.mRadioStateLock) {
                try {
                    if (i == 0) {
                        SatelliteController.this.mUwbStateEnabled = false;
                        SatelliteController.this.evaluateToSendSatelliteEnabledSuccess();
                    } else {
                        SatelliteController.this.mUwbStateEnabled = true;
                    }
                    SatelliteController.this.plogd("mUwbStateEnabled: " + SatelliteController.this.mUwbStateEnabled);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class BTWifiNFCStateReceiver extends BroadcastReceiver {
        protected BTWifiNFCStateReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            char c;
            String action = intent.getAction();
            if (action == null) {
                SatelliteController.this.plogd("BTWifiNFCStateReceiver NULL action for intent " + intent);
                return;
            }
            int hashCode = action.hashCode();
            if (hashCode == -1875733435) {
                if (action.equals("android.net.wifi.WIFI_STATE_CHANGED")) {
                    c = 2;
                }
                c = 65535;
            } else if (hashCode != -1530327060) {
                if (hashCode == 1943044864 && action.equals("android.nfc.action.ADAPTER_STATE_CHANGED")) {
                    c = 1;
                }
                c = 65535;
            } else {
                if (action.equals("android.bluetooth.adapter.action.STATE_CHANGED")) {
                    c = 0;
                }
                c = 65535;
            }
            if (c == 0) {
                int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", NetworkStackConstants.NEIGHBOR_ADVERTISEMENT_FLAG_ROUTER);
                synchronized (SatelliteController.this.mRadioStateLock) {
                    try {
                        boolean z = SatelliteController.this.mBTStateEnabled;
                        if (intExtra == 10) {
                            SatelliteController.this.mBTStateEnabled = false;
                            SatelliteController.this.evaluateToSendSatelliteEnabledSuccess();
                        } else if (intExtra == 12) {
                            SatelliteController.this.mBTStateEnabled = true;
                        }
                        if (z != SatelliteController.this.mBTStateEnabled) {
                            SatelliteController.this.plogd("mBTStateEnabled=" + SatelliteController.this.mBTStateEnabled);
                        }
                    } finally {
                    }
                }
                return;
            }
            if (c == 1) {
                int intExtra2 = intent.getIntExtra("android.nfc.extra.ADAPTER_STATE", -1);
                synchronized (SatelliteController.this.mRadioStateLock) {
                    try {
                        boolean z2 = SatelliteController.this.mNfcStateEnabled;
                        if (intExtra2 == 3) {
                            SatelliteController.this.mNfcStateEnabled = true;
                        } else if (intExtra2 == 1) {
                            SatelliteController.this.mNfcStateEnabled = false;
                            SatelliteController.this.evaluateToSendSatelliteEnabledSuccess();
                        }
                        if (z2 != SatelliteController.this.mNfcStateEnabled) {
                            SatelliteController.this.plogd("mNfcStateEnabled=" + SatelliteController.this.mNfcStateEnabled);
                        }
                    } finally {
                    }
                }
                return;
            }
            if (c != 2) {
                return;
            }
            int intExtra3 = intent.getIntExtra("wifi_state", 4);
            synchronized (SatelliteController.this.mRadioStateLock) {
                try {
                    boolean z3 = SatelliteController.this.mWifiStateEnabled;
                    if (intExtra3 == 3) {
                        SatelliteController.this.mWifiStateEnabled = true;
                    } else if (intExtra3 == 1) {
                        SatelliteController.this.mWifiStateEnabled = false;
                        SatelliteController.this.evaluateToSendSatelliteEnabledSuccess();
                    }
                    if (z3 != SatelliteController.this.mWifiStateEnabled) {
                        SatelliteController.this.plogd("mWifiStateEnabled=" + SatelliteController.this.mWifiStateEnabled);
                    }
                } finally {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class SatelliteControllerHandlerRequest {

        @NonNull
        public Object argument;

        @NonNull
        public Phone phone;

        @Nullable
        public Object result;

        SatelliteControllerHandlerRequest(Object obj, Phone phone) {
            this.argument = obj;
            this.phone = phone;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class RequestSatelliteEnabledArgument {

        @NonNull
        public Consumer<Integer> callback;
        public boolean enableDemoMode;
        public boolean enableSatellite;
        public boolean isEmergency;
        public long requestId = SatelliteController.sNextSatelliteEnableRequestId.getAndUpdate(new LongUnaryOperator() { // from class: com.android.internal.telephony.satellite.SatelliteController$RequestSatelliteEnabledArgument$$ExternalSyntheticLambda0
            @Override // java.util.function.LongUnaryOperator
            public final long applyAsLong(long j) {
                long lambda$new$0;
                lambda$new$0 = SatelliteController.RequestSatelliteEnabledArgument.lambda$new$0(j);
                return lambda$new$0;
            }
        });

        RequestSatelliteEnabledArgument(boolean z, boolean z2, boolean z3, Consumer<Integer> consumer) {
            this.enableSatellite = z;
            this.enableDemoMode = z2;
            this.isEmergency = z3;
            this.callback = consumer;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ long lambda$new$0(long j) {
            return (j + 1) % Long.MAX_VALUE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class RequestHandleSatelliteAttachRestrictionForCarrierArgument {

        @NonNull
        public Consumer<Integer> callback;
        public int reason;
        public int subId;

        RequestHandleSatelliteAttachRestrictionForCarrierArgument(int i, int i2, Consumer<Integer> consumer) {
            this.subId = i;
            this.reason = i2;
            this.callback = consumer;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class ProvisionSatelliteServiceArgument {

        @NonNull
        public Consumer<Integer> callback;

        @NonNull
        public byte[] provisionData;
        public int subId;

        @NonNull
        public String token;

        ProvisionSatelliteServiceArgument(String str, byte[] bArr, Consumer<Integer> consumer, int i) {
            this.token = str;
            this.provisionData = bArr;
            this.callback = consumer;
            this.subId = i;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class SatelliteTransmissionUpdateArgument {

        @NonNull
        public ISatelliteTransmissionUpdateCallback callback;

        @NonNull
        public Consumer<Integer> errorCallback;
        public int subId;

        SatelliteTransmissionUpdateArgument(Consumer<Integer> consumer, ISatelliteTransmissionUpdateCallback iSatelliteTransmissionUpdateCallback, int i) {
            this.errorCallback = consumer;
            this.callback = iSatelliteTransmissionUpdateCallback;
            this.subId = i;
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = 6;
        switch (message.what) {
            case 1:
                this.mPointingAppController.startSatelliteTransmissionUpdates(obtainMessage(2, (SatelliteControllerHandlerRequest) message.obj));
                return;
            case 2:
                handleStartSatelliteTransmissionUpdatesDone((AsyncResult) message.obj);
                return;
            case 3:
                this.mPointingAppController.stopSatelliteTransmissionUpdates(obtainMessage(4, (SatelliteControllerHandlerRequest) message.obj));
                return;
            case 4:
                AsyncResult asyncResult = (AsyncResult) message.obj;
                ((Consumer) ((SatelliteControllerHandlerRequest) asyncResult.userObj).argument).accept(Integer.valueOf(SatelliteServiceUtils.getSatelliteError(asyncResult, "stopSatelliteTransmissionUpdates")));
                return;
            case 5:
            case 6:
            case 19:
            case 20:
            default:
                Log.w("SatelliteController", "SatelliteControllerHandler: unexpected message code: " + message.what);
                return;
            case 7:
                SatelliteControllerHandlerRequest satelliteControllerHandlerRequest = (SatelliteControllerHandlerRequest) message.obj;
                ProvisionSatelliteServiceArgument provisionSatelliteServiceArgument = (ProvisionSatelliteServiceArgument) satelliteControllerHandlerRequest.argument;
                if (this.mSatelliteProvisionCallbacks.containsKey(Integer.valueOf(provisionSatelliteServiceArgument.subId))) {
                    provisionSatelliteServiceArgument.callback.accept(14);
                    notifyRequester(satelliteControllerHandlerRequest);
                    return;
                } else {
                    this.mSatelliteProvisionCallbacks.put(Integer.valueOf(provisionSatelliteServiceArgument.subId), provisionSatelliteServiceArgument.callback);
                    Message obtainMessage = obtainMessage(8, satelliteControllerHandlerRequest);
                    this.mProvisionMetricsStats.setProvisioningStartTime();
                    this.mSatelliteModemInterface.provisionSatelliteService(provisionSatelliteServiceArgument.token, provisionSatelliteServiceArgument.provisionData, obtainMessage);
                    return;
                }
            case 8:
                AsyncResult asyncResult2 = (AsyncResult) message.obj;
                SatelliteControllerHandlerRequest satelliteControllerHandlerRequest2 = (SatelliteControllerHandlerRequest) asyncResult2.userObj;
                handleEventProvisionSatelliteServiceDone((ProvisionSatelliteServiceArgument) satelliteControllerHandlerRequest2.argument, SatelliteServiceUtils.getSatelliteError(asyncResult2, "provisionSatelliteService"));
                notifyRequester(satelliteControllerHandlerRequest2);
                return;
            case 9:
                SatelliteControllerHandlerRequest satelliteControllerHandlerRequest3 = (SatelliteControllerHandlerRequest) message.obj;
                ProvisionSatelliteServiceArgument provisionSatelliteServiceArgument2 = (ProvisionSatelliteServiceArgument) satelliteControllerHandlerRequest3.argument;
                Message obtainMessage2 = obtainMessage(10, satelliteControllerHandlerRequest3);
                if (provisionSatelliteServiceArgument2.callback != null) {
                    this.mProvisionMetricsStats.setProvisioningStartTime();
                }
                this.mSatelliteModemInterface.deprovisionSatelliteService(provisionSatelliteServiceArgument2.token, obtainMessage2);
                return;
            case 10:
                AsyncResult asyncResult3 = (AsyncResult) message.obj;
                handleEventDeprovisionSatelliteServiceDone((ProvisionSatelliteServiceArgument) ((SatelliteControllerHandlerRequest) asyncResult3.userObj).argument, SatelliteServiceUtils.getSatelliteError(asyncResult3, "deprovisionSatelliteService"));
                return;
            case 11:
                handleSatelliteEnabled((SatelliteControllerHandlerRequest) message.obj);
                return;
            case 12:
                AsyncResult asyncResult4 = (AsyncResult) message.obj;
                RequestSatelliteEnabledArgument requestSatelliteEnabledArgument = (RequestSatelliteEnabledArgument) ((SatelliteControllerHandlerRequest) asyncResult4.userObj).argument;
                int satelliteError = SatelliteServiceUtils.getSatelliteError(asyncResult4, "setSatelliteEnabled");
                plogd("EVENT_SET_SATELLITE_ENABLED_DONE = " + satelliteError);
                if (!shouldProcessEventSetSatelliteEnabledDone(requestSatelliteEnabledArgument)) {
                    plogw("The request ID=" + requestSatelliteEnabledArgument.requestId + ", enableSatellite=" + requestSatelliteEnabledArgument.enableSatellite + " was already processed");
                    return;
                }
                stopWaitForSatelliteEnablingResponseTimer(requestSatelliteEnabledArgument);
                if (satelliteError == 0) {
                    if (requestSatelliteEnabledArgument.enableSatellite) {
                        synchronized (this.mSatelliteEnabledRequestLock) {
                            this.mWaitingForRadioDisabled = true;
                        }
                        setSettingsKeyForSatelliteMode(1);
                        setSettingsKeyToAllowDeviceRotation(1);
                        evaluateToSendSatelliteEnabledSuccess();
                    } else {
                        if (this.mNeedsSatellitePointing) {
                            this.mPointingAppController.removeListenerForPointingUI();
                        }
                        synchronized (this.mSatelliteEnabledRequestLock) {
                            try {
                                RequestSatelliteEnabledArgument requestSatelliteEnabledArgument2 = this.mSatelliteEnabledRequest;
                                if (requestSatelliteEnabledArgument2 != null && requestSatelliteEnabledArgument2.enableSatellite && !requestSatelliteEnabledArgument.enableSatellite && this.mWaitingForRadioDisabled) {
                                    requestSatelliteEnabledArgument2.callback.accept(0);
                                }
                            } finally {
                            }
                        }
                        synchronized (this.mIsSatelliteEnabledLock) {
                            try {
                                if (!this.mWaitingForSatelliteModemOff) {
                                    moveSatelliteToOffStateAndCleanUpResources(0, requestSatelliteEnabledArgument.callback);
                                } else {
                                    plogd("Wait for satellite modem off before updating satellite modem state");
                                }
                                this.mWaitingForDisableSatelliteModemResponse = false;
                            } finally {
                            }
                        }
                    }
                    this.mLatestRequestedStateForNtnSignalStrengthReport.set(requestSatelliteEnabledArgument.enableSatellite);
                    updateNtnSignalStrengthReporting(requestSatelliteEnabledArgument.enableSatellite);
                } else {
                    synchronized (this.mSatelliteEnabledRequestLock) {
                        try {
                            RequestSatelliteEnabledArgument requestSatelliteEnabledArgument3 = this.mSatelliteEnabledRequest;
                            if (requestSatelliteEnabledArgument3 != null && requestSatelliteEnabledArgument3.enableSatellite && !requestSatelliteEnabledArgument.enableSatellite && this.mWaitingForRadioDisabled) {
                                requestSatelliteEnabledArgument3.callback.accept(0);
                            }
                        } finally {
                        }
                    }
                    notifyEnablementFailedToSatelliteSessionController();
                    resetSatelliteEnabledRequest();
                    requestSatelliteEnabledArgument.callback.accept(Integer.valueOf(satelliteError));
                }
                if (requestSatelliteEnabledArgument.enableSatellite) {
                    this.mSessionMetricsStats.setInitializationResult(satelliteError).setSatelliteTechnology(getSupportedNtnRadioTechnology()).setInitializationProcessingTime(System.currentTimeMillis() - this.mSessionProcessingTimeStamp).setIsDemoMode(this.mIsDemoModeEnabled);
                    this.mSessionProcessingTimeStamp = 0L;
                    if (satelliteError == 0) {
                        this.mControllerMetricsStats.onSatelliteEnabled();
                        this.mControllerMetricsStats.reportServiceEnablementSuccessCount();
                        return;
                    } else {
                        this.mSessionMetricsStats.reportSessionMetrics();
                        this.mSessionStartTimeStamp = 0L;
                        this.mControllerMetricsStats.reportServiceEnablementFailCount();
                        return;
                    }
                }
                this.mSessionMetricsStats.setTerminationResult(satelliteError).setTerminationProcessingTime(System.currentTimeMillis() - this.mSessionProcessingTimeStamp).setSessionDurationSec(calculateSessionDurationTimeSec()).reportSessionMetrics();
                this.mSessionStartTimeStamp = 0L;
                this.mSessionProcessingTimeStamp = 0L;
                this.mControllerMetricsStats.onSatelliteDisabled();
                handlePersistentLoggingOnSessionEnd(this.mIsEmergency);
                synchronized (this.mIsSatelliteEnabledLock) {
                    this.mWaitingForDisableSatelliteModemResponse = false;
                }
                return;
            case 13:
                this.mSatelliteModemInterface.requestIsSatelliteEnabled(obtainMessage(14, (SatelliteControllerHandlerRequest) message.obj));
                return;
            case 14:
                AsyncResult asyncResult5 = (AsyncResult) message.obj;
                SatelliteControllerHandlerRequest satelliteControllerHandlerRequest4 = (SatelliteControllerHandlerRequest) asyncResult5.userObj;
                int satelliteError2 = SatelliteServiceUtils.getSatelliteError(asyncResult5, "isSatelliteEnabled");
                Bundle bundle = new Bundle();
                if (satelliteError2 == 0) {
                    Object obj = asyncResult5.result;
                    if (obj == null) {
                        ploge("isSatelliteEnabled: result is null");
                        ((ResultReceiver) satelliteControllerHandlerRequest4.argument).send(i, bundle);
                        return;
                    } else {
                        boolean z = ((int[]) obj)[0] == 1;
                        bundle.putBoolean("satellite_enabled", z);
                        updateSatelliteEnabledState(z, "EVENT_IS_SATELLITE_ENABLED_DONE");
                    }
                } else if (satelliteError2 == 11) {
                    updateSatelliteSupportedStateWhenSatelliteServiceConnected(false);
                }
                i = satelliteError2;
                ((ResultReceiver) satelliteControllerHandlerRequest4.argument).send(i, bundle);
                return;
            case 15:
                this.mSatelliteModemInterface.requestIsSatelliteSupported(obtainMessage(16, (SatelliteControllerHandlerRequest) message.obj));
                return;
            case 16:
                AsyncResult asyncResult6 = (AsyncResult) message.obj;
                SatelliteControllerHandlerRequest satelliteControllerHandlerRequest5 = (SatelliteControllerHandlerRequest) asyncResult6.userObj;
                int satelliteError3 = SatelliteServiceUtils.getSatelliteError(asyncResult6, "isSatelliteSupported");
                Bundle bundle2 = new Bundle();
                if (satelliteError3 == 0) {
                    Object obj2 = asyncResult6.result;
                    if (obj2 == null) {
                        ploge("isSatelliteSupported: result is null");
                        ((ResultReceiver) satelliteControllerHandlerRequest5.argument).send(i, bundle2);
                        return;
                    }
                    boolean booleanValue = ((Boolean) obj2).booleanValue();
                    plogd("isSatelliteSupported: " + booleanValue);
                    bundle2.putBoolean("satellite_supported", booleanValue);
                    updateSatelliteSupportedStateWhenSatelliteServiceConnected(booleanValue);
                }
                i = satelliteError3;
                ((ResultReceiver) satelliteControllerHandlerRequest5.argument).send(i, bundle2);
                return;
            case 17:
                this.mSatelliteModemInterface.requestSatelliteCapabilities(obtainMessage(18, (SatelliteControllerHandlerRequest) message.obj));
                return;
            case 18:
                AsyncResult asyncResult7 = (AsyncResult) message.obj;
                SatelliteControllerHandlerRequest satelliteControllerHandlerRequest6 = (SatelliteControllerHandlerRequest) asyncResult7.userObj;
                int satelliteError4 = SatelliteServiceUtils.getSatelliteError(asyncResult7, "getSatelliteCapabilities");
                Bundle bundle3 = new Bundle();
                if (satelliteError4 == 0) {
                    Object obj3 = asyncResult7.result;
                    if (obj3 == null) {
                        ploge("getSatelliteCapabilities: result is null");
                        ((ResultReceiver) satelliteControllerHandlerRequest6.argument).send(i, bundle3);
                        return;
                    }
                    SatelliteCapabilities satelliteCapabilities = (SatelliteCapabilities) obj3;
                    synchronized (this.mNeedsSatellitePointingLock) {
                        this.mNeedsSatellitePointing = satelliteCapabilities.isPointingRequired();
                    }
                    bundle3.putParcelable("satellite_capabilities", satelliteCapabilities);
                    synchronized (this.mSatelliteCapabilitiesLock) {
                        this.mSatelliteCapabilities = satelliteCapabilities;
                    }
                }
                i = satelliteError4;
                ((ResultReceiver) satelliteControllerHandlerRequest6.argument).send(i, bundle3);
                return;
            case 21:
                this.mSatelliteModemInterface.requestTimeForNextSatelliteVisibility(obtainMessage(22, (SatelliteControllerHandlerRequest) message.obj));
                return;
            case 22:
                AsyncResult asyncResult8 = (AsyncResult) message.obj;
                SatelliteControllerHandlerRequest satelliteControllerHandlerRequest7 = (SatelliteControllerHandlerRequest) asyncResult8.userObj;
                int satelliteError5 = SatelliteServiceUtils.getSatelliteError(asyncResult8, "requestTimeForNextSatelliteVisibility");
                Bundle bundle4 = new Bundle();
                if (satelliteError5 == 0) {
                    Object obj4 = asyncResult8.result;
                    if (obj4 == null) {
                        ploge("requestTimeForNextSatelliteVisibility: result is null");
                        ((ResultReceiver) satelliteControllerHandlerRequest7.argument).send(i, bundle4);
                        return;
                    }
                    bundle4.putInt("satellite_next_visibility", ((int[]) obj4)[0]);
                }
                i = satelliteError5;
                ((ResultReceiver) satelliteControllerHandlerRequest7.argument).send(i, bundle4);
                return;
            case 23:
                synchronized (this.mIsRadioOnLock) {
                    try {
                        logd("EVENT_RADIO_STATE_CHANGED: radioState=" + this.mCi.getRadioState());
                        if (this.mCi.getRadioState() == 1) {
                            this.mIsRadioOn = true;
                        } else if (this.mCi.getRadioState() == 0) {
                            resetCarrierRoamingSatelliteModeParams();
                        }
                    } finally {
                    }
                }
                if (this.mCi.getRadioState() == 2 || !this.mSatelliteModemInterface.isSatelliteServiceConnected()) {
                    return;
                }
                synchronized (this.mIsSatelliteSupportedLock) {
                    try {
                        Boolean bool = this.mIsSatelliteSupported;
                        if (bool != null) {
                            if (!bool.booleanValue()) {
                            }
                        }
                        sendRequestAsync(15, new ResultReceiver(this) { // from class: com.android.internal.telephony.satellite.SatelliteController.3
                            @Override // android.os.ResultReceiver
                            protected void onReceiveResult(int i2, Bundle bundle5) {
                                SatelliteController.this.plogd("onRadioStateChanged.requestIsSatelliteSupported: resultCode=" + i2 + ", resultData=" + bundle5);
                            }
                        }, null);
                    } finally {
                    }
                }
                return;
            case 24:
                this.mSatelliteModemInterface.requestIsSatelliteProvisioned(obtainMessage(25, (SatelliteControllerHandlerRequest) message.obj));
                return;
            case 25:
                handleIsSatelliteProvisionedDoneEvent((AsyncResult) message.obj);
                return;
            case 26:
                Object obj5 = ((AsyncResult) message.obj).result;
                if (obj5 == null) {
                    ploge("EVENT_SATELLITE_PROVISION_STATE_CHANGED: result is null");
                    return;
                } else {
                    handleEventSatelliteProvisionStateChanged(((Boolean) obj5).booleanValue());
                    return;
                }
            case 27:
                plogd("Received EVENT_PENDING_DATAGRAMS");
                pollPendingDatagrams(KeepaliveStatus.INVALID_HANDLE, new IIntegerConsumer.Stub() { // from class: com.android.internal.telephony.satellite.SatelliteController.4
                    public void accept(int i2) {
                        SatelliteController.this.plogd("pollPendingSatelliteDatagram result: " + i2);
                    }
                });
                return;
            case 28:
                Object obj6 = ((AsyncResult) message.obj).result;
                if (obj6 == null) {
                    ploge("EVENT_SATELLITE_MODEM_STATE_CHANGED: result is null");
                    return;
                } else {
                    handleEventSatelliteModemStateChanged(((Integer) obj6).intValue());
                    return;
                }
            case 29:
                handleSetSatellitePlmnInfoDoneEvent(message);
                return;
            case 30:
                plogd("CMD_EVALUATE_SATELLITE_ATTACH_RESTRICTION_CHANGE");
                handleRequestSatelliteAttachRestrictionForCarrierCmd((SatelliteControllerHandlerRequest) message.obj);
                return;
            case 31:
                AsyncResult asyncResult9 = (AsyncResult) message.obj;
                RequestHandleSatelliteAttachRestrictionForCarrierArgument requestHandleSatelliteAttachRestrictionForCarrierArgument = (RequestHandleSatelliteAttachRestrictionForCarrierArgument) ((SatelliteControllerHandlerRequest) asyncResult9.userObj).argument;
                int i2 = requestHandleSatelliteAttachRestrictionForCarrierArgument.subId;
                int satelliteError6 = SatelliteServiceUtils.getSatelliteError(asyncResult9, "requestSetSatelliteEnabledForCarrier");
                synchronized (this.mIsSatelliteEnabledLock) {
                    try {
                        if (satelliteError6 == 0) {
                            this.mIsSatelliteAttachEnabledForCarrierArrayPerSub.put(Integer.valueOf(i2), Boolean.valueOf(this.mSatelliteAttachRestrictionForCarrierArray.getOrDefault(Integer.valueOf(requestHandleSatelliteAttachRestrictionForCarrierArgument.subId), Collections.emptySet()).isEmpty()));
                        } else {
                            this.mIsSatelliteAttachEnabledForCarrierArrayPerSub.remove(Integer.valueOf(i2));
                        }
                    } finally {
                    }
                }
                requestHandleSatelliteAttachRestrictionForCarrierArgument.callback.accept(Integer.valueOf(satelliteError6));
                return;
            case 32:
                plogd("CMD_REQUEST_NTN_SIGNAL_STRENGTH");
                this.mSatelliteModemInterface.requestNtnSignalStrength(obtainMessage(33, (SatelliteControllerHandlerRequest) message.obj));
                return;
            case 33:
                AsyncResult asyncResult10 = (AsyncResult) message.obj;
                ResultReceiver resultReceiver = (ResultReceiver) ((SatelliteControllerHandlerRequest) asyncResult10.userObj).argument;
                int satelliteError7 = SatelliteServiceUtils.getSatelliteError(asyncResult10, "requestNtnSignalStrength");
                if (satelliteError7 == 0) {
                    NtnSignalStrength ntnSignalStrength = (NtnSignalStrength) asyncResult10.result;
                    if (ntnSignalStrength != null) {
                        synchronized (this.mNtnSignalsStrengthLock) {
                            this.mNtnSignalStrength = ntnSignalStrength;
                        }
                        Bundle bundle5 = new Bundle();
                        bundle5.putParcelable("ntn_signal_strength", ntnSignalStrength);
                        resultReceiver.send(0, bundle5);
                        return;
                    }
                    synchronized (this.mNtnSignalsStrengthLock) {
                        try {
                            if (this.mNtnSignalStrength.getLevel() != 0) {
                                this.mNtnSignalStrength = new NtnSignalStrength(0);
                            }
                        } finally {
                        }
                    }
                    ploge("EVENT_REQUEST_NTN_SIGNAL_STRENGTH_DONE: ntnSignalStrength is null");
                    resultReceiver.send(9, null);
                    return;
                }
                synchronized (this.mNtnSignalsStrengthLock) {
                    try {
                        if (this.mNtnSignalStrength.getLevel() != 0) {
                            this.mNtnSignalStrength = new NtnSignalStrength(0);
                        }
                    } finally {
                    }
                }
                resultReceiver.send(satelliteError7, null);
                return;
            case 34:
                Object obj7 = ((AsyncResult) message.obj).result;
                if (obj7 == null) {
                    ploge("EVENT_NTN_SIGNAL_STRENGTH_CHANGED: result is null");
                    return;
                } else {
                    handleEventNtnSignalStrengthChanged((NtnSignalStrength) obj7);
                    return;
                }
            case 35:
                handleCmdUpdateNtnSignalStrengthReporting(((Boolean) ((AsyncResult) message.obj).result).booleanValue());
                return;
            case 36:
                AsyncResult asyncResult11 = (AsyncResult) message.obj;
                SatelliteControllerHandlerRequest satelliteControllerHandlerRequest8 = (SatelliteControllerHandlerRequest) asyncResult11.userObj;
                boolean booleanValue2 = ((Boolean) satelliteControllerHandlerRequest8.argument).booleanValue();
                int satelliteError8 = SatelliteServiceUtils.getSatelliteError(asyncResult11, "EVENT_UPDATE_NTN_SIGNAL_STRENGTH_REPORTING_DONE: shouldReport=" + booleanValue2);
                if (satelliteError8 == 0) {
                    this.mIsModemEnabledReportingNtnSignalStrength.set(booleanValue2);
                    if (this.mLatestRequestedStateForNtnSignalStrengthReport.get() != this.mIsModemEnabledReportingNtnSignalStrength.get()) {
                        logd("mLatestRequestedStateForNtnSignalStrengthReport does not match with mIsModemEnabledReportingNtnSignalStrength");
                        updateNtnSignalStrengthReporting(this.mLatestRequestedStateForNtnSignalStrengthReport.get());
                        return;
                    }
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(((Boolean) satelliteControllerHandlerRequest8.argument).booleanValue() ? "startSendingNtnSignalStrength" : "stopSendingNtnSignalStrength");
                sb.append("returns ");
                sb.append(satelliteError8);
                loge(sb.toString());
                return;
            case 37:
                handleEventServiceStateChanged();
                return;
            case 38:
                Object obj8 = ((AsyncResult) message.obj).result;
                if (obj8 == null) {
                    ploge("EVENT_SATELLITE_CAPABILITIES_CHANGED: result is null");
                    return;
                } else {
                    handleEventSatelliteCapabilitiesChanged((SatelliteCapabilities) obj8);
                    return;
                }
            case 39:
                handleEventWaitForSatelliteEnablingResponseTimedOut((RequestSatelliteEnabledArgument) message.obj);
                return;
            case 40:
                handleEventConfigDataUpdated();
                this.mSatelliteConfigUpdateChangedRegistrants.notifyRegistrants();
                return;
            case 41:
                Object obj9 = ((AsyncResult) message.obj).result;
                if (obj9 == null) {
                    ploge("EVENT_SATELLITE_SUPPORTED_STATE_CHANGED: result is null");
                    return;
                } else {
                    handleEventSatelliteSupportedStateChanged(((Boolean) obj9).booleanValue());
                    return;
                }
            case 42:
                updateLastNotifiedNtnModeAndNotify(PhoneFactory.getPhone(((Integer) message.obj).intValue()));
                return;
        }
    }

    private void handleEventConfigDataUpdated() {
        updateSupportedSatelliteServicesForActiveSubscriptions();
        int[] activeSubIdList = this.mSubscriptionManagerService.getActiveSubIdList(true);
        if (activeSubIdList != null) {
            for (int i : activeSubIdList) {
                processNewCarrierConfigData(i);
            }
            return;
        }
        ploge("updateSupportedSatelliteServicesForActiveSubscriptions: activeSubIds is null");
    }

    private void notifyRequester(SatelliteControllerHandlerRequest satelliteControllerHandlerRequest) {
        synchronized (satelliteControllerHandlerRequest) {
            satelliteControllerHandlerRequest.notifyAll();
        }
    }

    public void requestSatelliteEnabled(int i, boolean z, boolean z2, boolean z3, @NonNull IIntegerConsumer iIntegerConsumer) {
        plogd("requestSatelliteEnabled subId: " + i + " enableSatellite: " + z + " enableDemoMode: " + z2 + " isEmergency: " + z3);
        Objects.requireNonNull(iIntegerConsumer);
        Consumer<Integer> ignoreRemoteException = FunctionalUtils.ignoreRemoteException(new AccessNetworksManager$QualifiedNetworksServiceCallback$$ExternalSyntheticLambda0(iIntegerConsumer));
        int evaluateOemSatelliteRequestAllowed = evaluateOemSatelliteRequestAllowed(true);
        if (evaluateOemSatelliteRequestAllowed != 0) {
            sendErrorAndReportSessionMetrics(evaluateOemSatelliteRequestAllowed, ignoreRemoteException);
            return;
        }
        if (z) {
            synchronized (this.mIsRadioOnLock) {
                try {
                    if (!this.mIsRadioOn) {
                        ploge("Radio is not on, can not enable satellite");
                        sendErrorAndReportSessionMetrics(7, ignoreRemoteException);
                        return;
                    }
                } finally {
                }
            }
        } else {
            z2 = false;
        }
        synchronized (this.mIsSatelliteEnabledLock) {
            try {
                Boolean bool = this.mIsSatelliteEnabled;
                if (bool != null && bool.booleanValue() == z) {
                    if (z2 != this.mIsDemoModeEnabled) {
                        ploge("Received invalid demo mode while satellite session is enabled enableDemoMode = " + z2);
                        sendErrorAndReportSessionMetrics(8, ignoreRemoteException);
                        return;
                    }
                    plogd("Enable request matches with current state enableSatellite = " + z);
                    sendErrorAndReportSessionMetrics(0, ignoreRemoteException);
                    return;
                }
                RequestSatelliteEnabledArgument requestSatelliteEnabledArgument = new RequestSatelliteEnabledArgument(z, z2, z3, ignoreRemoteException);
                synchronized (this.mSatelliteEnabledRequestLock) {
                    try {
                        RequestSatelliteEnabledArgument requestSatelliteEnabledArgument2 = this.mSatelliteEnabledRequest;
                        if (requestSatelliteEnabledArgument2 == null) {
                            this.mSatelliteEnabledRequest = requestSatelliteEnabledArgument;
                        } else {
                            boolean z4 = requestSatelliteEnabledArgument2.enableSatellite;
                            boolean z5 = requestSatelliteEnabledArgument.enableSatellite;
                            if (z4 == z5) {
                                plogd("requestSatelliteEnabled enableSatellite: " + z + " is already in progress.");
                                sendErrorAndReportSessionMetrics(21, ignoreRemoteException);
                                return;
                            }
                            if (!z4 && z5) {
                                plogd("requestSatelliteEnabled enableSatellite: " + z + " cannot be processed. Disable satellite is already in progress.");
                                sendErrorAndReportSessionMetrics(1, ignoreRemoteException);
                                return;
                            }
                        }
                        sendRequestAsync(11, requestSatelliteEnabledArgument, null);
                    } finally {
                    }
                }
            } finally {
            }
        }
    }

    public void requestIsSatelliteEnabled(int i, @NonNull ResultReceiver resultReceiver) {
        int evaluateOemSatelliteRequestAllowed = evaluateOemSatelliteRequestAllowed(false);
        if (evaluateOemSatelliteRequestAllowed != 0) {
            resultReceiver.send(evaluateOemSatelliteRequestAllowed, null);
            return;
        }
        synchronized (this.mIsSatelliteEnabledLock) {
            try {
                if (this.mIsSatelliteEnabled != null) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("satellite_enabled", this.mIsSatelliteEnabled.booleanValue());
                    resultReceiver.send(0, bundle);
                    return;
                }
                sendRequestAsync(13, resultReceiver, null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean isSatelliteEnabled() {
        if (!this.mFeatureFlags.oemEnabledSatelliteFlag()) {
            plogd("isSatelliteEnabled: oemEnabledSatelliteFlag is disabled");
            return false;
        }
        Boolean bool = this.mIsSatelliteEnabled;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public boolean isSatelliteBeingEnabled() {
        if (!this.mFeatureFlags.oemEnabledSatelliteFlag()) {
            plogd("isSatelliteBeingEnabled: oemEnabledSatelliteFlag is disabled");
            return false;
        }
        SatelliteSessionController satelliteSessionController = this.mSatelliteSessionController;
        if (satelliteSessionController != null) {
            return satelliteSessionController.isInEnablingState();
        }
        return false;
    }

    public void requestIsDemoModeEnabled(int i, @NonNull ResultReceiver resultReceiver) {
        int evaluateOemSatelliteRequestAllowed = evaluateOemSatelliteRequestAllowed(true);
        if (evaluateOemSatelliteRequestAllowed != 0) {
            resultReceiver.send(evaluateOemSatelliteRequestAllowed, null);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("demo_mode_enabled", this.mIsDemoModeEnabled);
        resultReceiver.send(0, bundle);
    }

    public boolean isDemoModeEnabled() {
        if (!this.mFeatureFlags.oemEnabledSatelliteFlag()) {
            plogd("isDemoModeEnabled: oemEnabledSatelliteFlag is disabled");
            return false;
        }
        return this.mIsDemoModeEnabled;
    }

    public void requestIsSatelliteSupported(int i, @NonNull ResultReceiver resultReceiver) {
        if (!this.mFeatureFlags.oemEnabledSatelliteFlag()) {
            plogd("requestIsSatelliteSupported: oemEnabledSatelliteFlag is disabled");
            resultReceiver.send(20, null);
            return;
        }
        synchronized (this.mIsSatelliteSupportedLock) {
            try {
                if (this.mIsSatelliteSupported != null) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("satellite_supported", this.mIsSatelliteSupported.booleanValue());
                    bundle.putInt(SATELLITE_SUBSCRIPTION_ID, i);
                    resultReceiver.send(0, bundle);
                    return;
                }
                sendRequestAsync(15, resultReceiver, null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void requestSatelliteCapabilities(int i, @NonNull ResultReceiver resultReceiver) {
        int evaluateOemSatelliteRequestAllowed = evaluateOemSatelliteRequestAllowed(false);
        if (evaluateOemSatelliteRequestAllowed != 0) {
            resultReceiver.send(evaluateOemSatelliteRequestAllowed, null);
            return;
        }
        synchronized (this.mSatelliteCapabilitiesLock) {
            try {
                if (this.mSatelliteCapabilities != null) {
                    Bundle bundle = new Bundle();
                    bundle.putParcelable("satellite_capabilities", this.mSatelliteCapabilities);
                    resultReceiver.send(0, bundle);
                    return;
                }
                sendRequestAsync(17, resultReceiver, null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void startSatelliteTransmissionUpdates(int i, @NonNull IIntegerConsumer iIntegerConsumer, @NonNull ISatelliteTransmissionUpdateCallback iSatelliteTransmissionUpdateCallback) {
        Objects.requireNonNull(iIntegerConsumer);
        Consumer ignoreRemoteException = FunctionalUtils.ignoreRemoteException(new AccessNetworksManager$QualifiedNetworksServiceCallback$$ExternalSyntheticLambda0(iIntegerConsumer));
        int evaluateOemSatelliteRequestAllowed = evaluateOemSatelliteRequestAllowed(true);
        if (evaluateOemSatelliteRequestAllowed != 0) {
            ignoreRemoteException.accept(Integer.valueOf(evaluateOemSatelliteRequestAllowed));
            return;
        }
        int validSatelliteSubId = SatelliteServiceUtils.getValidSatelliteSubId(i, this.mContext);
        this.mPointingAppController.registerForSatelliteTransmissionUpdates(validSatelliteSubId, iSatelliteTransmissionUpdateCallback);
        sendRequestAsync(1, new SatelliteTransmissionUpdateArgument(ignoreRemoteException, iSatelliteTransmissionUpdateCallback, validSatelliteSubId), null);
    }

    public void stopSatelliteTransmissionUpdates(int i, @NonNull IIntegerConsumer iIntegerConsumer, @NonNull ISatelliteTransmissionUpdateCallback iSatelliteTransmissionUpdateCallback) {
        Objects.requireNonNull(iIntegerConsumer);
        Consumer<Integer> ignoreRemoteException = FunctionalUtils.ignoreRemoteException(new AccessNetworksManager$QualifiedNetworksServiceCallback$$ExternalSyntheticLambda0(iIntegerConsumer));
        int evaluateOemSatelliteRequestAllowed = evaluateOemSatelliteRequestAllowed(true);
        if (evaluateOemSatelliteRequestAllowed != 0) {
            ignoreRemoteException.accept(Integer.valueOf(evaluateOemSatelliteRequestAllowed));
            return;
        }
        this.mPointingAppController.unregisterForSatelliteTransmissionUpdates(SatelliteServiceUtils.getValidSatelliteSubId(i, this.mContext), ignoreRemoteException, iSatelliteTransmissionUpdateCallback);
        sendRequestAsync(3, ignoreRemoteException, null);
    }

    @Nullable
    public ICancellationSignal provisionSatelliteService(int i, @NonNull final String str, @NonNull final byte[] bArr, @NonNull IIntegerConsumer iIntegerConsumer) {
        Objects.requireNonNull(iIntegerConsumer);
        Consumer ignoreRemoteException = FunctionalUtils.ignoreRemoteException(new AccessNetworksManager$QualifiedNetworksServiceCallback$$ExternalSyntheticLambda0(iIntegerConsumer));
        int evaluateOemSatelliteRequestAllowed = evaluateOemSatelliteRequestAllowed(false);
        if (evaluateOemSatelliteRequestAllowed != 0) {
            ignoreRemoteException.accept(Integer.valueOf(evaluateOemSatelliteRequestAllowed));
            return null;
        }
        final int validSatelliteSubId = SatelliteServiceUtils.getValidSatelliteSubId(i, this.mContext);
        if (this.mSatelliteProvisionCallbacks.containsKey(Integer.valueOf(validSatelliteSubId))) {
            ignoreRemoteException.accept(14);
            return null;
        }
        Boolean isSatelliteViaOemProvisioned = isSatelliteViaOemProvisioned();
        if (isSatelliteViaOemProvisioned != null && isSatelliteViaOemProvisioned.booleanValue()) {
            ignoreRemoteException.accept(0);
            return null;
        }
        sendRequestAsync(7, new ProvisionSatelliteServiceArgument(str, bArr, ignoreRemoteException, validSatelliteSubId), null);
        ICancellationSignal createTransport = CancellationSignal.createTransport();
        CancellationSignal.fromTransport(createTransport).setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: com.android.internal.telephony.satellite.SatelliteController$$ExternalSyntheticLambda7
            @Override // android.os.CancellationSignal.OnCancelListener
            public final void onCancel() {
                SatelliteController.this.lambda$provisionSatelliteService$1(str, bArr, validSatelliteSubId);
            }
        });
        return createTransport;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$provisionSatelliteService$1(String str, byte[] bArr, int i) {
        sendRequestAsync(9, new ProvisionSatelliteServiceArgument(str, bArr, null, i), null);
        this.mProvisionMetricsStats.setIsCanceled(true);
    }

    public void deprovisionSatelliteService(int i, @NonNull String str, @NonNull IIntegerConsumer iIntegerConsumer) {
        Objects.requireNonNull(iIntegerConsumer);
        Consumer ignoreRemoteException = FunctionalUtils.ignoreRemoteException(new AccessNetworksManager$QualifiedNetworksServiceCallback$$ExternalSyntheticLambda0(iIntegerConsumer));
        int evaluateOemSatelliteRequestAllowed = evaluateOemSatelliteRequestAllowed(false);
        if (evaluateOemSatelliteRequestAllowed != 0) {
            ignoreRemoteException.accept(Integer.valueOf(evaluateOemSatelliteRequestAllowed));
            return;
        }
        Boolean isSatelliteViaOemProvisioned = isSatelliteViaOemProvisioned();
        if (isSatelliteViaOemProvisioned == null) {
            ignoreRemoteException.accept(6);
        } else if (!isSatelliteViaOemProvisioned.booleanValue()) {
            ignoreRemoteException.accept(0);
        } else {
            sendRequestAsync(9, new ProvisionSatelliteServiceArgument(str, null, ignoreRemoteException, SatelliteServiceUtils.getValidSatelliteSubId(i, this.mContext)), null);
        }
    }

    public int registerForSatelliteProvisionStateChanged(int i, @NonNull ISatelliteProvisionStateCallback iSatelliteProvisionStateCallback) {
        int evaluateOemSatelliteRequestAllowed = evaluateOemSatelliteRequestAllowed(false);
        if (evaluateOemSatelliteRequestAllowed != 0) {
            return evaluateOemSatelliteRequestAllowed;
        }
        this.mSatelliteProvisionStateChangedListeners.put(iSatelliteProvisionStateCallback.asBinder(), iSatelliteProvisionStateCallback);
        return 0;
    }

    public void unregisterForSatelliteProvisionStateChanged(int i, @NonNull ISatelliteProvisionStateCallback iSatelliteProvisionStateCallback) {
        if (!this.mFeatureFlags.oemEnabledSatelliteFlag()) {
            plogd("unregisterForSatelliteProvisionStateChanged: oemEnabledSatelliteFlag is disabled");
        } else {
            this.mSatelliteProvisionStateChangedListeners.remove(iSatelliteProvisionStateCallback.asBinder());
        }
    }

    public void requestIsSatelliteProvisioned(int i, @NonNull ResultReceiver resultReceiver) {
        int evaluateOemSatelliteRequestAllowed = evaluateOemSatelliteRequestAllowed(false);
        if (evaluateOemSatelliteRequestAllowed != 0) {
            resultReceiver.send(evaluateOemSatelliteRequestAllowed, null);
            return;
        }
        synchronized (this.mSatelliteViaOemProvisionLock) {
            try {
                if (this.mIsSatelliteViaOemProvisioned != null) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("satellite_provisioned", this.mIsSatelliteViaOemProvisioned.booleanValue());
                    resultReceiver.send(0, bundle);
                    return;
                }
                sendRequestAsync(24, resultReceiver, null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int registerForSatelliteModemStateChanged(int i, @NonNull ISatelliteModemStateCallback iSatelliteModemStateCallback) {
        if (!this.mFeatureFlags.oemEnabledSatelliteFlag()) {
            plogd("registerForSatelliteModemStateChanged: oemEnabledSatelliteFlag is disabled");
            return 20;
        }
        SatelliteSessionController satelliteSessionController = this.mSatelliteSessionController;
        if (satelliteSessionController != null) {
            satelliteSessionController.registerForSatelliteModemStateChanged(iSatelliteModemStateCallback);
            return 0;
        }
        ploge("registerForSatelliteModemStateChanged: mSatelliteSessionController is not initialized yet");
        return 6;
    }

    public void unregisterForModemStateChanged(int i, @NonNull ISatelliteModemStateCallback iSatelliteModemStateCallback) {
        if (!this.mFeatureFlags.oemEnabledSatelliteFlag()) {
            plogd("unregisterForModemStateChanged: oemEnabledSatelliteFlag is disabled");
            return;
        }
        SatelliteSessionController satelliteSessionController = this.mSatelliteSessionController;
        if (satelliteSessionController != null) {
            satelliteSessionController.unregisterForSatelliteModemStateChanged(iSatelliteModemStateCallback);
        } else {
            ploge("unregisterForModemStateChanged: mSatelliteSessionController is not initialized yet");
        }
    }

    public int registerForIncomingDatagram(int i, @NonNull ISatelliteDatagramCallback iSatelliteDatagramCallback) {
        if (!this.mFeatureFlags.oemEnabledSatelliteFlag()) {
            plogd("registerForIncomingDatagram: oemEnabledSatelliteFlag is disabled");
            return 20;
        }
        if (!this.mSatelliteModemInterface.isSatelliteServiceSupported()) {
            return 20;
        }
        plogd("registerForIncomingDatagram: callback=" + iSatelliteDatagramCallback);
        return this.mDatagramController.registerForSatelliteDatagram(i, iSatelliteDatagramCallback);
    }

    public void unregisterForIncomingDatagram(int i, @NonNull ISatelliteDatagramCallback iSatelliteDatagramCallback) {
        if (!this.mFeatureFlags.oemEnabledSatelliteFlag()) {
            plogd("unregisterForIncomingDatagram: oemEnabledSatelliteFlag is disabled");
            return;
        }
        if (this.mSatelliteModemInterface.isSatelliteServiceSupported()) {
            plogd("unregisterForIncomingDatagram: callback=" + iSatelliteDatagramCallback);
            this.mDatagramController.unregisterForSatelliteDatagram(i, iSatelliteDatagramCallback);
        }
    }

    public void pollPendingDatagrams(int i, @NonNull IIntegerConsumer iIntegerConsumer) {
        Objects.requireNonNull(iIntegerConsumer);
        Consumer<Integer> ignoreRemoteException = FunctionalUtils.ignoreRemoteException(new AccessNetworksManager$QualifiedNetworksServiceCallback$$ExternalSyntheticLambda0(iIntegerConsumer));
        int evaluateOemSatelliteRequestAllowed = evaluateOemSatelliteRequestAllowed(true);
        if (evaluateOemSatelliteRequestAllowed != 0) {
            ignoreRemoteException.accept(Integer.valueOf(evaluateOemSatelliteRequestAllowed));
        } else {
            this.mDatagramController.pollPendingSatelliteDatagrams(SatelliteServiceUtils.getValidSatelliteSubId(i, this.mContext), ignoreRemoteException);
        }
    }

    public void sendDatagram(int i, int i2, SatelliteDatagram satelliteDatagram, boolean z, @NonNull IIntegerConsumer iIntegerConsumer) {
        plogd("sendSatelliteDatagram: subId: " + i + " datagramType: " + i2 + " needFullScreenPointingUI: " + z);
        Objects.requireNonNull(iIntegerConsumer);
        Consumer<Integer> ignoreRemoteException = FunctionalUtils.ignoreRemoteException(new AccessNetworksManager$QualifiedNetworksServiceCallback$$ExternalSyntheticLambda0(iIntegerConsumer));
        int evaluateOemSatelliteRequestAllowed = evaluateOemSatelliteRequestAllowed(true);
        if (evaluateOemSatelliteRequestAllowed != 0) {
            ignoreRemoteException.accept(Integer.valueOf(evaluateOemSatelliteRequestAllowed));
            return;
        }
        if (this.mNeedsSatellitePointing) {
            this.mPointingAppController.startPointingUI(z, this.mIsDemoModeEnabled, this.mIsEmergency);
        }
        this.mDatagramController.sendSatelliteDatagram(SatelliteServiceUtils.getValidSatelliteSubId(i, this.mContext), i2, satelliteDatagram, z, ignoreRemoteException);
    }

    public void requestTimeForNextSatelliteVisibility(int i, @NonNull ResultReceiver resultReceiver) {
        int evaluateOemSatelliteRequestAllowed = evaluateOemSatelliteRequestAllowed(true);
        if (evaluateOemSatelliteRequestAllowed != 0) {
            resultReceiver.send(evaluateOemSatelliteRequestAllowed, null);
        } else {
            sendRequestAsync(21, resultReceiver, null);
        }
    }

    public void setDeviceAlignedWithSatellite(@NonNull int i, @NonNull boolean z) {
        if (!this.mFeatureFlags.oemEnabledSatelliteFlag()) {
            plogd("setDeviceAlignedWithSatellite: oemEnabledSatelliteFlag is disabled");
        } else {
            DemoSimulator.getInstance().setDeviceAlignedWithSatellite(z);
            this.mDatagramController.setDeviceAlignedWithSatellite(z);
        }
    }

    public void addAttachRestrictionForCarrier(int i, int i2, @NonNull IIntegerConsumer iIntegerConsumer) {
        Objects.requireNonNull(iIntegerConsumer);
        Consumer ignoreRemoteException = FunctionalUtils.ignoreRemoteException(new AccessNetworksManager$QualifiedNetworksServiceCallback$$ExternalSyntheticLambda0(iIntegerConsumer));
        if (!this.mFeatureFlags.carrierEnabledSatelliteFlag()) {
            ignoreRemoteException.accept(11);
            logd("addAttachRestrictionForCarrier: carrierEnabledSatelliteFlag is disabled");
            return;
        }
        synchronized (this.mIsSatelliteEnabledLock) {
            try {
                if (this.mSatelliteAttachRestrictionForCarrierArray.getOrDefault(Integer.valueOf(i), Collections.emptySet()).isEmpty()) {
                    this.mSatelliteAttachRestrictionForCarrierArray.put(Integer.valueOf(i), new HashSet());
                } else if (this.mSatelliteAttachRestrictionForCarrierArray.get(Integer.valueOf(i)).contains(Integer.valueOf(i2))) {
                    ignoreRemoteException.accept(0);
                    return;
                }
                this.mSatelliteAttachRestrictionForCarrierArray.get(Integer.valueOf(i)).add(Integer.valueOf(i2));
                sendRequestAsync(30, new RequestHandleSatelliteAttachRestrictionForCarrierArgument(i, i2, ignoreRemoteException), SatelliteServiceUtils.getPhone(i));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void removeAttachRestrictionForCarrier(int i, int i2, @NonNull IIntegerConsumer iIntegerConsumer) {
        Objects.requireNonNull(iIntegerConsumer);
        Consumer ignoreRemoteException = FunctionalUtils.ignoreRemoteException(new AccessNetworksManager$QualifiedNetworksServiceCallback$$ExternalSyntheticLambda0(iIntegerConsumer));
        if (!this.mFeatureFlags.carrierEnabledSatelliteFlag()) {
            ignoreRemoteException.accept(11);
            logd("removeAttachRestrictionForCarrier: carrierEnabledSatelliteFlag is disabled");
            return;
        }
        synchronized (this.mIsSatelliteEnabledLock) {
            if (!this.mSatelliteAttachRestrictionForCarrierArray.getOrDefault(Integer.valueOf(i), Collections.emptySet()).isEmpty() && this.mSatelliteAttachRestrictionForCarrierArray.get(Integer.valueOf(i)).contains(Integer.valueOf(i2))) {
                this.mSatelliteAttachRestrictionForCarrierArray.get(Integer.valueOf(i)).remove(Integer.valueOf(i2));
                sendRequestAsync(30, new RequestHandleSatelliteAttachRestrictionForCarrierArgument(i, i2, ignoreRemoteException), SatelliteServiceUtils.getPhone(i));
                return;
            }
            ignoreRemoteException.accept(0);
        }
    }

    @NonNull
    public Set<Integer> getAttachRestrictionReasonsForCarrier(int i) {
        if (!this.mFeatureFlags.carrierEnabledSatelliteFlag()) {
            logd("getAttachRestrictionReasonsForCarrier: carrierEnabledSatelliteFlag is disabled");
            return new HashSet();
        }
        synchronized (this.mIsSatelliteEnabledLock) {
            try {
                Set<Integer> set = this.mSatelliteAttachRestrictionForCarrierArray.get(Integer.valueOf(i));
                if (set == null) {
                    return new HashSet();
                }
                return new HashSet(set);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void requestNtnSignalStrength(int i, @NonNull ResultReceiver resultReceiver) {
        int evaluateOemSatelliteRequestAllowed = evaluateOemSatelliteRequestAllowed(true);
        if (evaluateOemSatelliteRequestAllowed != 0) {
            resultReceiver.send(evaluateOemSatelliteRequestAllowed, null);
            return;
        }
        synchronized (this.mNtnSignalsStrengthLock) {
            try {
                if (this.mNtnSignalStrength.getLevel() != 0) {
                    Bundle bundle = new Bundle();
                    bundle.putParcelable("ntn_signal_strength", this.mNtnSignalStrength);
                    resultReceiver.send(0, bundle);
                    return;
                }
                sendRequestAsync(32, resultReceiver, SatelliteServiceUtils.getPhone());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void registerForNtnSignalStrengthChanged(int i, @NonNull INtnSignalStrengthCallback iNtnSignalStrengthCallback) throws RemoteException {
        int evaluateOemSatelliteRequestAllowed = evaluateOemSatelliteRequestAllowed(true);
        if (evaluateOemSatelliteRequestAllowed == 0) {
            this.mNtnSignalStrengthChangedListeners.put(iNtnSignalStrengthCallback.asBinder(), iNtnSignalStrengthCallback);
            synchronized (this.mNtnSignalsStrengthLock) {
                try {
                    iNtnSignalStrengthCallback.onNtnSignalStrengthChanged(this.mNtnSignalStrength);
                    plogd("registerForNtnSignalStrengthChanged: " + this.mNtnSignalStrength);
                } catch (RemoteException e) {
                    ploge("registerForNtnSignalStrengthChanged: RemoteException ex=" + e);
                }
            }
            return;
        }
        throw new RemoteException(new IllegalStateException("registration fails: " + evaluateOemSatelliteRequestAllowed));
    }

    public void unregisterForNtnSignalStrengthChanged(int i, @NonNull INtnSignalStrengthCallback iNtnSignalStrengthCallback) {
        if (evaluateOemSatelliteRequestAllowed(true) == 0) {
            this.mNtnSignalStrengthChangedListeners.remove(iNtnSignalStrengthCallback.asBinder());
        }
    }

    public int registerForCapabilitiesChanged(int i, @NonNull ISatelliteCapabilitiesCallback iSatelliteCapabilitiesCallback) {
        int evaluateOemSatelliteRequestAllowed = evaluateOemSatelliteRequestAllowed(true);
        if (evaluateOemSatelliteRequestAllowed != 0) {
            return evaluateOemSatelliteRequestAllowed;
        }
        this.mSatelliteCapabilitiesChangedListeners.put(iSatelliteCapabilitiesCallback.asBinder(), iSatelliteCapabilitiesCallback);
        return 0;
    }

    public void unregisterForCapabilitiesChanged(int i, @NonNull ISatelliteCapabilitiesCallback iSatelliteCapabilitiesCallback) {
        if (evaluateOemSatelliteRequestAllowed(true) == 0) {
            this.mSatelliteCapabilitiesChangedListeners.remove(iSatelliteCapabilitiesCallback.asBinder());
        }
    }

    public int registerForSatelliteSupportedStateChanged(int i, @NonNull ISatelliteSupportedStateCallback iSatelliteSupportedStateCallback) {
        if (!this.mFeatureFlags.oemEnabledSatelliteFlag()) {
            plogd("registerForSatelliteSupportedStateChanged: oemEnabledSatelliteFlag is disabled");
            return 11;
        }
        this.mSatelliteSupportedStateChangedListeners.put(iSatelliteSupportedStateCallback.asBinder(), iSatelliteSupportedStateCallback);
        return 0;
    }

    public void unregisterForSatelliteSupportedStateChanged(int i, @NonNull ISatelliteSupportedStateCallback iSatelliteSupportedStateCallback) {
        if (!this.mFeatureFlags.oemEnabledSatelliteFlag()) {
            plogd("unregisterForSatelliteSupportedStateChanged: oemEnabledSatelliteFlag is disabled");
        } else {
            this.mSatelliteSupportedStateChangedListeners.remove(iSatelliteSupportedStateCallback.asBinder());
        }
    }

    public boolean setSatelliteServicePackageName(@Nullable String str) {
        if (!this.mFeatureFlags.oemEnabledSatelliteFlag()) {
            plogd("setSatelliteServicePackageName: oemEnabledSatelliteFlag is disabled");
            return false;
        }
        if (!isMockModemAllowed()) {
            plogd("setSatelliteServicePackageName: mock modem not allowed");
            return false;
        }
        plogd("setSatelliteServicePackageName: Resetting cached states");
        synchronized (this.mIsSatelliteSupportedLock) {
            this.mIsSatelliteSupported = null;
        }
        synchronized (this.mSatelliteViaOemProvisionLock) {
            this.mIsSatelliteViaOemProvisioned = null;
        }
        synchronized (this.mIsSatelliteEnabledLock) {
            this.mIsSatelliteEnabled = null;
        }
        synchronized (this.mSatelliteCapabilitiesLock) {
            this.mSatelliteCapabilities = null;
        }
        this.mSatelliteModemInterface.setSatelliteServicePackageName(str);
        return true;
    }

    public boolean setSatelliteListeningTimeoutDuration(long j) {
        if (!this.mFeatureFlags.oemEnabledSatelliteFlag()) {
            plogd("setSatelliteListeningTimeoutDuration: oemEnabledSatelliteFlag is disabled");
            return false;
        }
        SatelliteSessionController satelliteSessionController = this.mSatelliteSessionController;
        if (satelliteSessionController == null) {
            ploge("mSatelliteSessionController is not initialized yet");
            return false;
        }
        return satelliteSessionController.setSatelliteListeningTimeoutDuration(j);
    }

    public boolean setDatagramControllerTimeoutDuration(boolean z, int i, long j) {
        if (!this.mFeatureFlags.oemEnabledSatelliteFlag()) {
            plogd("setDatagramControllerTimeoutDuration: oemEnabledSatelliteFlag is disabled");
            return false;
        }
        plogd("setDatagramControllerTimeoutDuration: reset=" + z + ", timeoutType=" + i + ", timeoutMillis=" + j);
        return this.mDatagramController.setDatagramControllerTimeoutDuration(z, i, j);
    }

    public boolean setDatagramControllerBooleanConfig(boolean z, int i, boolean z2) {
        if (!this.mFeatureFlags.oemEnabledSatelliteFlag()) {
            logd("setDatagramControllerBooleanConfig: oemEnabledSatelliteFlag is disabled");
            return false;
        }
        logd("setDatagramControllerBooleanConfig: reset=" + z + ", booleanType=" + i + ", enable=" + z2);
        return this.mDatagramController.setDatagramControllerBooleanConfig(z, i, z2);
    }

    public boolean setSatelliteControllerTimeoutDuration(boolean z, int i, long j) {
        if (!this.mFeatureFlags.oemEnabledSatelliteFlag()) {
            plogd("setSatelliteControllerTimeoutDuration: oemEnabledSatelliteFlag is disabled");
            return false;
        }
        if (!isMockModemAllowed()) {
            plogd("setSatelliteControllerTimeoutDuration: mock modem is not allowed");
            return false;
        }
        plogd("setSatelliteControllerTimeoutDuration: reset=" + z + ", timeoutType=" + i + ", timeoutMillis=" + j);
        if (i == 1) {
            if (z) {
                this.mWaitTimeForSatelliteEnablingResponse = getWaitForSatelliteEnablingResponseTimeoutMillis();
            } else {
                this.mWaitTimeForSatelliteEnablingResponse = j;
            }
            plogd("mWaitTimeForSatelliteEnablingResponse=" + this.mWaitTimeForSatelliteEnablingResponse);
        } else if (i == 2) {
            if (z) {
                this.mDemoPointingAlignedDurationMillis = getDemoPointingAlignedDurationMillisFromResources();
            } else {
                this.mDemoPointingAlignedDurationMillis = j;
            }
        } else {
            if (i != 3) {
                plogw("Invalid timeoutType=" + i);
                return false;
            }
            if (z) {
                this.mDemoPointingNotAlignedDurationMillis = getDemoPointingNotAlignedDurationMillisFromResources();
            } else {
                this.mDemoPointingNotAlignedDurationMillis = j;
            }
        }
        return true;
    }

    public boolean setSatelliteGatewayServicePackageName(@Nullable String str) {
        if (!this.mFeatureFlags.oemEnabledSatelliteFlag()) {
            plogd("setSatelliteGatewayServicePackageName: oemEnabledSatelliteFlag is disabled");
            return false;
        }
        SatelliteSessionController satelliteSessionController = this.mSatelliteSessionController;
        if (satelliteSessionController == null) {
            ploge("mSatelliteSessionController is not initialized yet");
            return false;
        }
        return satelliteSessionController.setSatelliteGatewayServicePackageName(str);
    }

    public boolean setSatellitePointingUiClassName(@Nullable String str, @Nullable String str2) {
        if (!this.mFeatureFlags.oemEnabledSatelliteFlag()) {
            plogd("setSatellitePointingUiClassName: oemEnabledSatelliteFlag is disabled");
            return false;
        }
        return this.mPointingAppController.setSatellitePointingUiClassName(str, str2);
    }

    public boolean setEmergencyCallToSatelliteHandoverType(int i, int i2) {
        if (!isMockModemAllowed()) {
            ploge("setEmergencyCallToSatelliteHandoverType: mock modem not allowed");
            return false;
        }
        if (isHandoverTypeValid(i)) {
            this.mEnforcedEmergencyCallToSatelliteHandoverType = i;
            if (i2 <= 0) {
                i2 = 0;
            }
            this.mDelayInSendingEventDisplayEmergencyMessage = i2;
            return true;
        }
        this.mEnforcedEmergencyCallToSatelliteHandoverType = -1;
        this.mDelayInSendingEventDisplayEmergencyMessage = 0;
        return true;
    }

    public boolean setOemEnabledSatelliteProvisionStatus(boolean z, boolean z2) {
        if (!isMockModemAllowed()) {
            ploge("setOemEnabledSatelliteProvisionStatus: mock modem not allowed");
            return false;
        }
        synchronized (this.mSatelliteViaOemProvisionLock) {
            try {
                if (z) {
                    this.mOverriddenIsSatelliteViaOemProvisioned = null;
                } else {
                    this.mOverriddenIsSatelliteViaOemProvisioned = Boolean.valueOf(z2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PACKAGE)
    public int getEnforcedEmergencyCallToSatelliteHandoverType() {
        return this.mEnforcedEmergencyCallToSatelliteHandoverType;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PACKAGE)
    public int getDelayInSendingEventDisplayEmergencyMessage() {
        return this.mDelayInSendingEventDisplayEmergencyMessage;
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PACKAGE)
    public void onSatelliteServiceConnected() {
        if (!this.mFeatureFlags.oemEnabledSatelliteFlag()) {
            plogd("onSatelliteServiceConnected: oemEnabledSatelliteFlag is disabled");
            return;
        }
        if (this.mSatelliteModemInterface.isSatelliteServiceSupported()) {
            synchronized (this.mIsSatelliteSupportedLock) {
                try {
                    if (this.mIsSatelliteSupported == null) {
                        requestIsSatelliteSupported(KeepaliveStatus.INVALID_HANDLE, new ResultReceiver(this) { // from class: com.android.internal.telephony.satellite.SatelliteController.5
                            @Override // android.os.ResultReceiver
                            protected void onReceiveResult(int i, Bundle bundle) {
                                SatelliteController.this.plogd("onSatelliteServiceConnected.requestIsSatelliteSupported: resultCode=" + i);
                            }
                        });
                    }
                } finally {
                }
            }
            return;
        }
        plogd("onSatelliteServiceConnected: Satellite vendor service is not supported. Ignored the event");
    }

    public void onCellularRadioPowerOffRequested() {
        logd("onCellularRadioPowerOffRequested()");
        if (!this.mFeatureFlags.oemEnabledSatelliteFlag()) {
            plogd("onCellularRadioPowerOffRequested: oemEnabledSatelliteFlag is disabled");
            return;
        }
        synchronized (this.mIsRadioOnLock) {
            this.mIsRadioOn = false;
        }
        requestSatelliteEnabled(KeepaliveStatus.INVALID_HANDLE, false, false, false, new IIntegerConsumer.Stub() { // from class: com.android.internal.telephony.satellite.SatelliteController.6
            public void accept(int i) {
                SatelliteController.this.plogd("onRadioPowerOffRequested: requestSatelliteEnabled result=" + i);
            }
        });
    }

    public boolean isSatelliteSupportedViaOem() {
        if (!this.mFeatureFlags.oemEnabledSatelliteFlag()) {
            plogd("isSatelliteSupported: oemEnabledSatelliteFlag is disabled");
            return false;
        }
        Boolean isSatelliteSupportedViaOemInternal = isSatelliteSupportedViaOemInternal();
        if (isSatelliteSupportedViaOemInternal != null) {
            return isSatelliteSupportedViaOemInternal.booleanValue();
        }
        return false;
    }

    @NonNull
    public List<String> getSatellitePlmnsForCarrier(int i) {
        List<String> list;
        if (!this.mFeatureFlags.carrierEnabledSatelliteFlag()) {
            logd("getSatellitePlmnsForCarrier: carrierEnabledSatelliteFlag is disabled");
            return new ArrayList();
        }
        if (!isSatelliteSupportedViaCarrier(i)) {
            logd("Satellite for carrier is not supported.");
            return new ArrayList();
        }
        synchronized (this.mSupportedSatelliteServicesLock) {
            list = this.mMergedPlmnListPerCarrier.get(i, new ArrayList()).stream().toList();
        }
        return list;
    }

    @NonNull
    public List<Integer> getSupportedSatelliteServices(int i, String str) {
        if (!this.mFeatureFlags.carrierEnabledSatelliteFlag()) {
            logd("getSupportedSatelliteServices: carrierEnabledSatelliteFlag is disabled");
            return new ArrayList();
        }
        synchronized (this.mSupportedSatelliteServicesLock) {
            try {
                if (this.mSatelliteServicesSupportedByCarriers.containsKey(Integer.valueOf(i))) {
                    Map<String, Set<Integer>> map = this.mSatelliteServicesSupportedByCarriers.get(Integer.valueOf(i));
                    if (map != null && map.containsKey(str)) {
                        return new ArrayList(map.get(str));
                    }
                    loge("getSupportedSatelliteServices: subId=" + i + ", supportedServices does not contain key plmn=" + str);
                } else {
                    loge("getSupportedSatelliteServices: mSatelliteServicesSupportedByCarriers does not contain key subId=" + i);
                }
                int[] intArray = getPersistableBundle(i).getIntArray("carrier_roaming_satellite_default_services_int_array");
                if (intArray == null) {
                    logd("getSupportedSatelliteServices: defaultCapabilities is null");
                    return new ArrayList();
                }
                List<Integer> list = (List) Arrays.stream(intArray).boxed().collect(Collectors.toList());
                logd("getSupportedSatelliteServices: subId=" + i + ", supportedServices does not contain key plmn=" + str + ", return default values " + list);
                return list;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean isSatelliteAttachRequired() {
        if (!this.mFeatureFlags.oemEnabledSatelliteFlag()) {
            plogd("isSatelliteAttachRequired: oemEnabledSatelliteFlag is disabled");
            return false;
        }
        synchronized (this.mSatelliteCapabilitiesLock) {
            try {
                SatelliteCapabilities satelliteCapabilities = this.mSatelliteCapabilities;
                if (satelliteCapabilities != null) {
                    return satelliteCapabilities.getSupportedRadioTechnologies().contains(1);
                }
                ploge("isSatelliteAttachRequired: mSatelliteCapabilities is null");
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean isSatelliteSupportedViaCarrier() {
        if (!this.mFeatureFlags.carrierEnabledSatelliteFlag()) {
            logd("isSatelliteSupportedViaCarrier: carrierEnabledSatelliteFlag is disabled");
            return false;
        }
        for (Phone phone : PhoneFactory.getPhones()) {
            if (isSatelliteSupportedViaCarrier(phone.getSubId())) {
                return true;
            }
        }
        return false;
    }

    public boolean isSatelliteEmergencyMessagingSupportedViaCarrier() {
        if (!this.mFeatureFlags.carrierEnabledSatelliteFlag()) {
            logd("isSatelliteEmergencyMessagingSupportedViaCarrier: carrierEnabledSatelliteFlag is disabled");
            return false;
        }
        for (Phone phone : PhoneFactory.getPhones()) {
            if (isSatelliteEmergencyMessagingSupportedViaCarrier(phone.getSubId())) {
                return true;
            }
        }
        return false;
    }

    private boolean isSatelliteEmergencyMessagingSupportedViaCarrier(int i) {
        if (isSatelliteSupportedViaCarrier(i)) {
            return getPersistableBundle(i).getBoolean("emergency_messaging_supported_bool");
        }
        return false;
    }

    private Pair<Boolean, Integer> isUsingNonTerrestrialNetworkViaCarrier() {
        if (!this.mFeatureFlags.carrierEnabledSatelliteFlag()) {
            logd("isUsingNonTerrestrialNetwork: carrierEnabledSatelliteFlag is disabled");
            return new Pair<>(Boolean.FALSE, null);
        }
        for (Phone phone : PhoneFactory.getPhones()) {
            ServiceState serviceState = phone.getServiceState();
            if (serviceState != null && serviceState.isUsingNonTerrestrialNetwork()) {
                return new Pair<>(Boolean.TRUE, Integer.valueOf(phone.getSubId()));
            }
        }
        return new Pair<>(Boolean.FALSE, null);
    }

    public boolean isSatelliteConnectedViaCarrierWithinHysteresisTime() {
        if (!this.mFeatureFlags.carrierEnabledSatelliteFlag()) {
            logd("isSatelliteConnectedViaCarrierWithinHysteresisTime: carrierEnabledSatelliteFlag is disabled");
            return false;
        }
        if (((Boolean) isUsingNonTerrestrialNetworkViaCarrier().first).booleanValue()) {
            return true;
        }
        for (Phone phone : PhoneFactory.getPhones()) {
            if (isInSatelliteModeForCarrierRoaming(phone)) {
                logd("isSatelliteConnectedViaCarrierWithinHysteresisTime: subId:" + phone.getSubId() + " is connected to satellite within hysteresis time");
                return true;
            }
        }
        return false;
    }

    public boolean isInSatelliteModeForCarrierRoaming(@Nullable Phone phone) {
        ServiceState serviceState;
        if (!this.mFeatureFlags.carrierEnabledSatelliteFlag()) {
            logd("isInSatelliteModeForCarrierRoaming: carrierEnabledSatelliteFlag is disabled");
            return false;
        }
        if (phone == null) {
            return false;
        }
        int subId = phone.getSubId();
        if (!isSatelliteSupportedViaCarrier(subId) || (serviceState = phone.getServiceState()) == null) {
            return false;
        }
        if (serviceState.isUsingNonTerrestrialNetwork()) {
            return true;
        }
        if (getWwanIsInService(serviceState)) {
            resetCarrierRoamingSatelliteModeParams(subId);
            return false;
        }
        synchronized (this.mSatelliteConnectedLock) {
            try {
                Long l = this.mLastSatelliteDisconnectedTimesMillis.get(subId);
                long satelliteConnectionHysteresisTimeMillis = getSatelliteConnectionHysteresisTimeMillis(subId);
                if (l != null && getElapsedRealtime() - l.longValue() <= satelliteConnectionHysteresisTimeMillis) {
                    logd("isInSatelliteModeForCarrierRoaming: subId:" + subId + " is connected to satellite within hysteresis time");
                    return true;
                }
                resetCarrierRoamingSatelliteModeParams(subId);
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NonNull
    public List<Integer> getCapabilitiesForCarrierRoamingSatelliteMode(Phone phone) {
        if (!this.mFeatureFlags.carrierEnabledSatelliteFlag()) {
            logd("getCapabilitiesForCarrierRoamingSatelliteMode: carrierEnabledSatelliteFlag is disabled");
            return new ArrayList();
        }
        synchronized (this.mSatelliteConnectedLock) {
            try {
                int subId = phone.getSubId();
                if (this.mSatModeCapabilitiesForCarrierRoaming.containsKey(Integer.valueOf(subId))) {
                    return this.mSatModeCapabilitiesForCarrierRoaming.get(Integer.valueOf(subId));
                }
                return new ArrayList();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void requestSatelliteSessionStats(int i, @NonNull ResultReceiver resultReceiver) {
        if (this.mFeatureFlags.oemEnabledSatelliteFlag()) {
            this.mSessionMetricsStats.requestSatelliteSessionStats(i, resultReceiver);
        }
    }

    public long getCarrierEmergencyCallWaitForConnectionTimeoutMillis() {
        long j = 0;
        for (Phone phone : PhoneFactory.getPhones()) {
            if (isSatelliteEmergencyMessagingSupportedViaCarrier(phone.getSubId())) {
                int carrierEmergencyCallWaitForConnectionTimeoutMillis = getCarrierEmergencyCallWaitForConnectionTimeoutMillis(phone.getSubId());
                if (isInSatelliteModeForCarrierRoaming(phone)) {
                    return carrierEmergencyCallWaitForConnectionTimeoutMillis;
                }
                long j2 = carrierEmergencyCallWaitForConnectionTimeoutMillis;
                if (j < j2) {
                    j = j2;
                }
            }
        }
        return j != 0 ? j : DEFAULT_CARRIER_EMERGENCY_CALL_WAIT_FOR_CONNECTION_TIMEOUT_MILLIS;
    }

    private int getCarrierEmergencyCallWaitForConnectionTimeoutMillis(int i) {
        return getPersistableBundle(i).getInt("emergency_call_to_satellite_t911_handover_timeout_millis_int");
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PRIVATE)
    protected long getElapsedRealtime() {
        return SystemClock.elapsedRealtime();
    }

    public void registerIccRefresh(Handler handler, int i) {
        for (Phone phone : PhoneFactory.getPhones()) {
            phone.mCi.registerForIccRefresh(handler, i, null);
        }
    }

    public void unRegisterIccRefresh(Handler handler) {
        for (Phone phone : PhoneFactory.getPhones()) {
            phone.mCi.unregisterForIccRefresh(handler);
        }
    }

    public void onSatelliteEntitlementStatusUpdated(int i, boolean z, @Nullable List<String> list, @Nullable List<String> list2, @Nullable IIntegerConsumer iIntegerConsumer) {
        if (!this.mFeatureFlags.carrierEnabledSatelliteFlag()) {
            logd("onSatelliteEntitlementStatusUpdated: carrierEnabledSatelliteFlag is not enabled");
            return;
        }
        if (iIntegerConsumer == null) {
            iIntegerConsumer = new IIntegerConsumer.Stub() { // from class: com.android.internal.telephony.satellite.SatelliteController.7
                public void accept(int i2) {
                    SatelliteController.logd("updateSatelliteEntitlementStatus:" + i2);
                }
            };
        }
        if (list == null) {
            list = new ArrayList<>();
        }
        if (list2 == null) {
            list2 = new ArrayList<>();
        }
        logd("onSatelliteEntitlementStatusUpdated subId=" + i + ", entitlementEnabled=" + z + ", allowedPlmnList=[" + String.join(",", list) + "], barredPlmnList=[" + String.join(",", list2) + "]");
        synchronized (this.mSupportedSatelliteServicesLock) {
            try {
                if (this.mSatelliteEntitlementStatusPerCarrier.get(i, false) != z) {
                    logd("update the carrier satellite enabled to " + z);
                    this.mSatelliteEntitlementStatusPerCarrier.put(i, z);
                    try {
                        this.mSubscriptionManagerService.setSubscriptionProperty(i, "satellite_entitlement_status", z ? "1" : "0");
                    } catch (IllegalArgumentException | SecurityException e) {
                        loge("onSatelliteEntitlementStatusUpdated: setSubscriptionProperty, e=" + e);
                    }
                }
                if (isValidPlmnList(list) && isValidPlmnList(list2)) {
                    this.mMergedPlmnListPerCarrier.remove(i);
                    this.mEntitlementPlmnListPerCarrier.put(i, list);
                    this.mEntitlementBarredPlmnListPerCarrier.put(i, list2);
                    updatePlmnListPerCarrier(i);
                    configureSatellitePlmnForCarrier(i);
                    this.mSubscriptionManagerService.setSatelliteEntitlementPlmnList(i, list);
                } else {
                    loge("onSatelliteEntitlementStatusUpdated: either invalid allowedPlmnList or invalid barredPlmnList");
                }
                if (this.mSatelliteEntitlementStatusPerCarrier.get(i, false)) {
                    removeAttachRestrictionForCarrier(i, 2, iIntegerConsumer);
                } else {
                    addAttachRestrictionForCarrier(i, 2, iIntegerConsumer);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean isValidPlmnList(@NonNull List<String> list) {
        for (String str : list) {
            if (!TelephonyUtils.isValidPlmn(str)) {
                ploge("Invalid PLMN = " + str);
                return false;
            }
        }
        return true;
    }

    private Boolean isSatelliteSupportedViaOemInternal() {
        synchronized (this.mIsSatelliteSupportedLock) {
            try {
                Boolean bool = this.mIsSatelliteSupported;
                if (bool != null) {
                    return bool;
                }
                requestIsSatelliteSupported(KeepaliveStatus.INVALID_HANDLE, new ResultReceiver(this) { // from class: com.android.internal.telephony.satellite.SatelliteController.8
                    @Override // android.os.ResultReceiver
                    protected void onReceiveResult(int i, Bundle bundle) {
                        SatelliteController.this.plogd("isSatelliteSupportedViaOemInternal.requestIsSatelliteSupported: resultCode=" + i);
                    }
                });
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void handleEventProvisionSatelliteServiceDone(@NonNull ProvisionSatelliteServiceArgument provisionSatelliteServiceArgument, int i) {
        plogd("handleEventProvisionSatelliteServiceDone: result=" + i + ", subId=" + provisionSatelliteServiceArgument.subId);
        Consumer<Integer> remove = this.mSatelliteProvisionCallbacks.remove(Integer.valueOf(provisionSatelliteServiceArgument.subId));
        if (remove == null) {
            ploge("handleEventProvisionSatelliteServiceDone: callback is null for subId=" + provisionSatelliteServiceArgument.subId);
            this.mProvisionMetricsStats.setResultCode(6).setIsProvisionRequest(true).reportProvisionMetrics();
            this.mControllerMetricsStats.reportProvisionCount(6);
            return;
        }
        if (i == 0 || i == 11) {
            persistOemEnabledSatelliteProvisionStatus(true);
            synchronized (this.mSatelliteViaOemProvisionLock) {
                this.mIsSatelliteViaOemProvisioned = Boolean.TRUE;
            }
            remove.accept(0);
            handleEventSatelliteProvisionStateChanged(true);
        } else {
            remove.accept(Integer.valueOf(i));
        }
        this.mProvisionMetricsStats.setResultCode(i).setIsProvisionRequest(true).reportProvisionMetrics();
        this.mControllerMetricsStats.reportProvisionCount(i);
    }

    private void handleEventDeprovisionSatelliteServiceDone(@NonNull ProvisionSatelliteServiceArgument provisionSatelliteServiceArgument, int i) {
        if (provisionSatelliteServiceArgument == null) {
            ploge("handleEventDeprovisionSatelliteServiceDone: arg is null");
            return;
        }
        plogd("handleEventDeprovisionSatelliteServiceDone: result=" + i + ", subId=" + provisionSatelliteServiceArgument.subId);
        if (i == 0 || i == 11) {
            persistOemEnabledSatelliteProvisionStatus(false);
            synchronized (this.mSatelliteViaOemProvisionLock) {
                this.mIsSatelliteViaOemProvisioned = Boolean.FALSE;
            }
            Consumer<Integer> consumer = provisionSatelliteServiceArgument.callback;
            if (consumer != null) {
                consumer.accept(0);
            }
            handleEventSatelliteProvisionStateChanged(false);
        } else {
            Consumer<Integer> consumer2 = provisionSatelliteServiceArgument.callback;
            if (consumer2 != null) {
                consumer2.accept(Integer.valueOf(i));
            }
        }
        this.mProvisionMetricsStats.setResultCode(i).setIsProvisionRequest(false).reportProvisionMetrics();
        this.mControllerMetricsStats.reportDeprovisionCount(i);
    }

    private void handleStartSatelliteTransmissionUpdatesDone(@NonNull AsyncResult asyncResult) {
        SatelliteTransmissionUpdateArgument satelliteTransmissionUpdateArgument = (SatelliteTransmissionUpdateArgument) ((SatelliteControllerHandlerRequest) asyncResult.userObj).argument;
        int satelliteError = SatelliteServiceUtils.getSatelliteError(asyncResult, "handleStartSatelliteTransmissionUpdatesDone");
        satelliteTransmissionUpdateArgument.errorCallback.accept(Integer.valueOf(satelliteError));
        if (satelliteError != 0) {
            this.mPointingAppController.setStartedSatelliteTransmissionUpdates(false);
            this.mPointingAppController.unregisterForSatelliteTransmissionUpdates(satelliteTransmissionUpdateArgument.subId, satelliteTransmissionUpdateArgument.errorCallback, satelliteTransmissionUpdateArgument.callback);
        } else {
            this.mPointingAppController.setStartedSatelliteTransmissionUpdates(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendRequestAsync(int i, @NonNull Object obj, @Nullable Phone phone) {
        obtainMessage(i, new SatelliteControllerHandlerRequest(obj, phone)).sendToTarget();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PACKAGE)
    @Nullable
    public Boolean isSatelliteViaOemProvisioned() {
        synchronized (this.mSatelliteViaOemProvisionLock) {
            try {
                Boolean bool = this.mOverriddenIsSatelliteViaOemProvisioned;
                if (bool != null) {
                    return bool;
                }
                Boolean bool2 = this.mIsSatelliteViaOemProvisioned;
                if (bool2 != null) {
                    return bool2;
                }
                requestIsSatelliteProvisioned(KeepaliveStatus.INVALID_HANDLE, new ResultReceiver(this) { // from class: com.android.internal.telephony.satellite.SatelliteController.9
                    @Override // android.os.ResultReceiver
                    protected void onReceiveResult(int i, Bundle bundle) {
                        SatelliteController.this.plogd("isSatelliteViaOemProvisioned: resultCode=" + i);
                    }
                });
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void handleSatelliteEnabled(SatelliteControllerHandlerRequest satelliteControllerHandlerRequest) {
        RequestSatelliteEnabledArgument requestSatelliteEnabledArgument = (RequestSatelliteEnabledArgument) satelliteControllerHandlerRequest.argument;
        handlePersistentLoggingOnSessionStart(requestSatelliteEnabledArgument);
        SatelliteSessionController satelliteSessionController = this.mSatelliteSessionController;
        if (satelliteSessionController != null) {
            satelliteSessionController.onSatelliteEnablementStarted(requestSatelliteEnabledArgument.enableSatellite);
        } else {
            ploge("handleSatelliteEnabled: mSatelliteSessionController is not initialized yet");
        }
        if (!requestSatelliteEnabledArgument.enableSatellite && this.mSatelliteModemInterface.isSatelliteServiceSupported()) {
            synchronized (this.mIsSatelliteEnabledLock) {
                this.mWaitingForDisableSatelliteModemResponse = true;
                this.mWaitingForSatelliteModemOff = true;
            }
        }
        this.mSatelliteModemInterface.requestSatelliteEnabled(requestSatelliteEnabledArgument.enableSatellite, requestSatelliteEnabledArgument.enableDemoMode, requestSatelliteEnabledArgument.isEmergency, obtainMessage(12, satelliteControllerHandlerRequest));
        startWaitForSatelliteEnablingResponseTimer(requestSatelliteEnabledArgument);
        if (requestSatelliteEnabledArgument.enableSatellite) {
            this.mSessionStartTimeStamp = System.currentTimeMillis();
        }
        this.mSessionProcessingTimeStamp = System.currentTimeMillis();
    }

    private void handleRequestSatelliteAttachRestrictionForCarrierCmd(SatelliteControllerHandlerRequest satelliteControllerHandlerRequest) {
        RequestHandleSatelliteAttachRestrictionForCarrierArgument requestHandleSatelliteAttachRestrictionForCarrierArgument = (RequestHandleSatelliteAttachRestrictionForCarrierArgument) satelliteControllerHandlerRequest.argument;
        if (requestHandleSatelliteAttachRestrictionForCarrierArgument.reason == 0 && !persistSatelliteAttachEnabledForCarrierSetting(requestHandleSatelliteAttachRestrictionForCarrierArgument.subId)) {
            requestHandleSatelliteAttachRestrictionForCarrierArgument.callback.accept(6);
        } else {
            evaluateEnablingSatelliteForCarrier(requestHandleSatelliteAttachRestrictionForCarrierArgument.subId, requestHandleSatelliteAttachRestrictionForCarrierArgument.reason, requestHandleSatelliteAttachRestrictionForCarrierArgument.callback);
        }
    }

    private void updateSatelliteSupportedStateWhenSatelliteServiceConnected(boolean z) {
        synchronized (this.mIsSatelliteSupportedLock) {
            this.mIsSatelliteSupported = Boolean.valueOf(z);
        }
        this.mSatelliteSessionController = SatelliteSessionController.make(this.mContext, getLooper(), this.mFeatureFlags, z);
        plogd("create a new SatelliteSessionController due to isSatelliteSupported state has changed to " + z);
        if (z) {
            registerForSatelliteProvisionStateChanged();
            registerForPendingDatagramCount();
            registerForSatelliteModemStateChanged();
            registerForNtnSignalStrengthChanged();
            registerForCapabilitiesChanged();
            requestIsSatelliteProvisioned(KeepaliveStatus.INVALID_HANDLE, new ResultReceiver(this) { // from class: com.android.internal.telephony.satellite.SatelliteController.10
                @Override // android.os.ResultReceiver
                protected void onReceiveResult(int i, Bundle bundle) {
                    SatelliteController.this.plogd("requestIsSatelliteProvisioned: resultCode=" + i + ", resultData=" + bundle);
                    SatelliteController.this.requestSatelliteEnabled(KeepaliveStatus.INVALID_HANDLE, false, false, false, new IIntegerConsumer.Stub() { // from class: com.android.internal.telephony.satellite.SatelliteController.10.1
                        public void accept(int i2) {
                            SatelliteController.this.plogd("requestSatelliteEnabled: result=" + i2);
                        }
                    });
                }
            });
            requestSatelliteCapabilities(KeepaliveStatus.INVALID_HANDLE, new ResultReceiver(this) { // from class: com.android.internal.telephony.satellite.SatelliteController.11
                @Override // android.os.ResultReceiver
                protected void onReceiveResult(int i, Bundle bundle) {
                    SatelliteController.this.plogd("requestSatelliteCapabilities: resultCode=" + i + ", resultData=" + bundle);
                }
            });
        }
        registerForSatelliteSupportedStateChanged();
    }

    private void updateSatelliteEnabledState(boolean z, String str) {
        synchronized (this.mIsSatelliteEnabledLock) {
            this.mIsSatelliteEnabled = Boolean.valueOf(z);
        }
        SatelliteSessionController satelliteSessionController = this.mSatelliteSessionController;
        if (satelliteSessionController != null) {
            satelliteSessionController.onSatelliteEnabledStateChanged(z);
            this.mSatelliteSessionController.setDemoMode(this.mIsDemoModeEnabled);
        } else {
            ploge(str + ": mSatelliteSessionController is not initialized yet");
        }
        if (z) {
            return;
        }
        this.mIsModemEnabledReportingNtnSignalStrength.set(false);
    }

    private void registerForSatelliteProvisionStateChanged() {
        if (!this.mSatelliteModemInterface.isSatelliteServiceSupported() || this.mRegisteredForProvisionStateChangedWithSatelliteService.get()) {
            return;
        }
        this.mSatelliteModemInterface.registerForSatelliteProvisionStateChanged(this, 26, null);
        this.mRegisteredForProvisionStateChangedWithSatelliteService.set(true);
    }

    private void registerForPendingDatagramCount() {
        if (!this.mSatelliteModemInterface.isSatelliteServiceSupported() || this.mRegisteredForPendingDatagramCountWithSatelliteService.get()) {
            return;
        }
        this.mSatelliteModemInterface.registerForPendingDatagrams(this, 27, null);
        this.mRegisteredForPendingDatagramCountWithSatelliteService.set(true);
    }

    private void registerForSatelliteModemStateChanged() {
        if (!this.mSatelliteModemInterface.isSatelliteServiceSupported() || this.mRegisteredForSatelliteModemStateChangedWithSatelliteService.get()) {
            return;
        }
        this.mSatelliteModemInterface.registerForSatelliteModemStateChanged(this, 28, null);
        this.mRegisteredForSatelliteModemStateChangedWithSatelliteService.set(true);
    }

    private void registerForNtnSignalStrengthChanged() {
        if (!this.mFeatureFlags.oemEnabledSatelliteFlag()) {
            plogd("registerForNtnSignalStrengthChanged: oemEnabledSatelliteFlag is disabled");
        } else {
            if (!this.mSatelliteModemInterface.isSatelliteServiceSupported() || this.mRegisteredForNtnSignalStrengthChanged.get()) {
                return;
            }
            this.mSatelliteModemInterface.registerForNtnSignalStrengthChanged(this, 34, null);
            this.mRegisteredForNtnSignalStrengthChanged.set(true);
        }
    }

    private void registerForCapabilitiesChanged() {
        if (!this.mFeatureFlags.oemEnabledSatelliteFlag()) {
            plogd("registerForCapabilitiesChanged: oemEnabledSatelliteFlag is disabled");
        } else {
            if (!this.mSatelliteModemInterface.isSatelliteServiceSupported() || this.mRegisteredForSatelliteCapabilitiesChanged.get()) {
                return;
            }
            this.mSatelliteModemInterface.registerForSatelliteCapabilitiesChanged(this, 38, null);
            this.mRegisteredForSatelliteCapabilitiesChanged.set(true);
        }
    }

    private void registerForSatelliteSupportedStateChanged() {
        if (!this.mSatelliteModemInterface.isSatelliteServiceSupported() || this.mRegisteredForSatelliteSupportedStateChanged.get()) {
            return;
        }
        this.mSatelliteModemInterface.registerForSatelliteSupportedStateChanged(this, 41, null);
        this.mRegisteredForSatelliteSupportedStateChanged.set(true);
    }

    private void handleEventSatelliteProvisionStateChanged(final boolean z) {
        plogd("handleSatelliteProvisionStateChangedEvent: provisioned=" + z);
        synchronized (this.mSatelliteViaOemProvisionLock) {
            persistOemEnabledSatelliteProvisionStatus(z);
            this.mIsSatelliteViaOemProvisioned = Boolean.valueOf(z);
        }
        final ArrayList arrayList = new ArrayList();
        this.mSatelliteProvisionStateChangedListeners.values().forEach(new Consumer() { // from class: com.android.internal.telephony.satellite.SatelliteController$$ExternalSyntheticLambda3
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                SatelliteController.this.lambda$handleEventSatelliteProvisionStateChanged$2(z, arrayList, (ISatelliteProvisionStateCallback) obj);
            }
        });
        arrayList.forEach(new Consumer() { // from class: com.android.internal.telephony.satellite.SatelliteController$$ExternalSyntheticLambda4
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                SatelliteController.this.lambda$handleEventSatelliteProvisionStateChanged$3((ISatelliteProvisionStateCallback) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleEventSatelliteProvisionStateChanged$2(boolean z, List list, ISatelliteProvisionStateCallback iSatelliteProvisionStateCallback) {
        try {
            iSatelliteProvisionStateCallback.onSatelliteProvisionStateChanged(z);
        } catch (RemoteException e) {
            plogd("handleSatelliteProvisionStateChangedEvent RemoteException: " + e);
            list.add(iSatelliteProvisionStateCallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleEventSatelliteProvisionStateChanged$3(ISatelliteProvisionStateCallback iSatelliteProvisionStateCallback) {
        this.mSatelliteProvisionStateChangedListeners.remove(iSatelliteProvisionStateCallback.asBinder());
    }

    private void handleEventSatelliteModemStateChanged(int i) {
        Consumer<Integer> consumer;
        plogd("handleEventSatelliteModemStateChanged: state=" + i);
        if (i == 5 || i == 4) {
            synchronized (this.mIsSatelliteEnabledLock) {
                if (i != 5) {
                    try {
                        if (this.mIsSatelliteEnabled != null) {
                            if (isSatelliteEnabled()) {
                            }
                            plogd("Either waiting for the response of disabling satellite modem or the event should be ignored because isSatelliteEnabled=" + isSatelliteEnabled() + ", mIsSatelliteEnabled=" + this.mIsSatelliteEnabled);
                            this.mWaitingForSatelliteModemOff = false;
                        }
                        if (!this.mWaitingForDisableSatelliteModemResponse) {
                        }
                        plogd("Either waiting for the response of disabling satellite modem or the event should be ignored because isSatelliteEnabled=" + isSatelliteEnabled() + ", mIsSatelliteEnabled=" + this.mIsSatelliteEnabled);
                        this.mWaitingForSatelliteModemOff = false;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                int i2 = i == 4 ? 0 : 7;
                synchronized (this.mSatelliteEnabledRequestLock) {
                    try {
                        RequestSatelliteEnabledArgument requestSatelliteEnabledArgument = this.mSatelliteEnabledRequest;
                        consumer = requestSatelliteEnabledArgument != null ? requestSatelliteEnabledArgument.callback : null;
                    } finally {
                    }
                }
                moveSatelliteToOffStateAndCleanUpResources(i2, consumer);
                this.mWaitingForSatelliteModemOff = false;
            }
            return;
        }
        SatelliteSessionController satelliteSessionController = this.mSatelliteSessionController;
        if (satelliteSessionController != null) {
            satelliteSessionController.onSatelliteModemStateChanged(i);
        } else {
            ploge("handleEventSatelliteModemStateChanged: mSatelliteSessionController is null");
        }
    }

    private void handleEventNtnSignalStrengthChanged(final NtnSignalStrength ntnSignalStrength) {
        logd("handleEventNtnSignalStrengthChanged: ntnSignalStrength=" + ntnSignalStrength);
        if (!this.mFeatureFlags.oemEnabledSatelliteFlag()) {
            logd("handleEventNtnSignalStrengthChanged: oemEnabledSatelliteFlag is disabled");
            return;
        }
        synchronized (this.mNtnSignalsStrengthLock) {
            this.mNtnSignalStrength = ntnSignalStrength;
        }
        this.mSessionMetricsStats.updateMaxNtnSignalStrengthLevel(ntnSignalStrength.getLevel());
        final ArrayList arrayList = new ArrayList();
        this.mNtnSignalStrengthChangedListeners.values().forEach(new Consumer() { // from class: com.android.internal.telephony.satellite.SatelliteController$$ExternalSyntheticLambda10
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                SatelliteController.this.lambda$handleEventNtnSignalStrengthChanged$4(ntnSignalStrength, arrayList, (INtnSignalStrengthCallback) obj);
            }
        });
        arrayList.forEach(new Consumer() { // from class: com.android.internal.telephony.satellite.SatelliteController$$ExternalSyntheticLambda11
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                SatelliteController.this.lambda$handleEventNtnSignalStrengthChanged$5((INtnSignalStrengthCallback) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleEventNtnSignalStrengthChanged$4(NtnSignalStrength ntnSignalStrength, List list, INtnSignalStrengthCallback iNtnSignalStrengthCallback) {
        try {
            iNtnSignalStrengthCallback.onNtnSignalStrengthChanged(ntnSignalStrength);
        } catch (RemoteException e) {
            plogd("handleEventNtnSignalStrengthChanged RemoteException: " + e);
            list.add(iNtnSignalStrengthCallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleEventNtnSignalStrengthChanged$5(INtnSignalStrengthCallback iNtnSignalStrengthCallback) {
        this.mNtnSignalStrengthChangedListeners.remove(iNtnSignalStrengthCallback.asBinder());
    }

    private void handleEventSatelliteCapabilitiesChanged(final SatelliteCapabilities satelliteCapabilities) {
        plogd("handleEventSatelliteCapabilitiesChanged()");
        if (!this.mFeatureFlags.oemEnabledSatelliteFlag()) {
            plogd("handleEventSatelliteCapabilitiesChanged: oemEnabledSatelliteFlag is disabled");
            return;
        }
        synchronized (this.mSatelliteCapabilitiesLock) {
            this.mSatelliteCapabilities = satelliteCapabilities;
        }
        final ArrayList arrayList = new ArrayList();
        this.mSatelliteCapabilitiesChangedListeners.values().forEach(new Consumer() { // from class: com.android.internal.telephony.satellite.SatelliteController$$ExternalSyntheticLambda13
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                SatelliteController.this.lambda$handleEventSatelliteCapabilitiesChanged$6(satelliteCapabilities, arrayList, (ISatelliteCapabilitiesCallback) obj);
            }
        });
        arrayList.forEach(new Consumer() { // from class: com.android.internal.telephony.satellite.SatelliteController$$ExternalSyntheticLambda14
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                SatelliteController.this.lambda$handleEventSatelliteCapabilitiesChanged$7((ISatelliteCapabilitiesCallback) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleEventSatelliteCapabilitiesChanged$6(SatelliteCapabilities satelliteCapabilities, List list, ISatelliteCapabilitiesCallback iSatelliteCapabilitiesCallback) {
        try {
            iSatelliteCapabilitiesCallback.onSatelliteCapabilitiesChanged(satelliteCapabilities);
        } catch (RemoteException e) {
            plogd("handleEventSatelliteCapabilitiesChanged RemoteException: " + e);
            list.add(iSatelliteCapabilitiesCallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleEventSatelliteCapabilitiesChanged$7(ISatelliteCapabilitiesCallback iSatelliteCapabilitiesCallback) {
        this.mSatelliteCapabilitiesChangedListeners.remove(iSatelliteCapabilitiesCallback.asBinder());
    }

    private void handleEventSatelliteSupportedStateChanged(final boolean z) {
        plogd("handleSatelliteSupportedStateChangedEvent: supported=" + z);
        synchronized (this.mIsSatelliteSupportedLock) {
            try {
                Boolean bool = this.mIsSatelliteSupported;
                if (bool == null || bool.booleanValue() != z) {
                    updateSatelliteSupportedStateWhenSatelliteServiceConnected(z);
                    synchronized (this.mIsSatelliteEnabledLock) {
                        if (!z) {
                            try {
                                Boolean bool2 = this.mIsSatelliteEnabled;
                                if (bool2 != null && bool2.booleanValue()) {
                                    plogd("Invoke requestSatelliteEnabled(), supported=false, mIsSatelliteEnabled=true");
                                    requestSatelliteEnabled(KeepaliveStatus.INVALID_HANDLE, false, false, false, new IIntegerConsumer.Stub() { // from class: com.android.internal.telephony.satellite.SatelliteController.12
                                        public void accept(int i) {
                                            SatelliteController.this.plogd("handleSatelliteSupportedStateChangedEvent: request satellite disable, result=" + i);
                                        }
                                    });
                                }
                            } finally {
                            }
                        }
                    }
                    this.mIsSatelliteSupported = Boolean.valueOf(z);
                    final ArrayList arrayList = new ArrayList();
                    this.mSatelliteSupportedStateChangedListeners.values().forEach(new Consumer() { // from class: com.android.internal.telephony.satellite.SatelliteController$$ExternalSyntheticLambda8
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            SatelliteController.this.lambda$handleEventSatelliteSupportedStateChanged$8(z, arrayList, (ISatelliteSupportedStateCallback) obj);
                        }
                    });
                    arrayList.forEach(new Consumer() { // from class: com.android.internal.telephony.satellite.SatelliteController$$ExternalSyntheticLambda9
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            SatelliteController.this.lambda$handleEventSatelliteSupportedStateChanged$9((ISatelliteSupportedStateCallback) obj);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleEventSatelliteSupportedStateChanged$8(boolean z, List list, ISatelliteSupportedStateCallback iSatelliteSupportedStateCallback) {
        try {
            iSatelliteSupportedStateCallback.onSatelliteSupportedStateChanged(z);
        } catch (RemoteException e) {
            plogd("handleSatelliteSupportedStateChangedEvent RemoteException: " + e);
            list.add(iSatelliteSupportedStateCallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleEventSatelliteSupportedStateChanged$9(ISatelliteSupportedStateCallback iSatelliteSupportedStateCallback) {
        this.mSatelliteSupportedStateChangedListeners.remove(iSatelliteSupportedStateCallback.asBinder());
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PRIVATE)
    protected void setSettingsKeyForSatelliteMode(int i) {
        plogd("setSettingsKeyForSatelliteMode val: " + i);
        Settings.Global.putInt(this.mContext.getContentResolver(), "satellite_mode_enabled", i);
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PRIVATE)
    protected void setSettingsKeyToAllowDeviceRotation(int i) {
        if (isFoldable(this.mContext)) {
            String str = PhoneConfigurationManager.SSSS;
            if (i == 0) {
                String str2 = this.mDeviceRotationLockToBackupAndRestore;
                if (str2 == null) {
                    return;
                }
                Settings.Secure.putString(this.mContentResolver, "device_state_rotation_lock", str2);
                logd("setSettingsKeyToAllowDeviceRotation(FALSE), RotationSettings is restored to" + this.mDeviceRotationLockToBackupAndRestore);
                this.mDeviceRotationLockToBackupAndRestore = PhoneConfigurationManager.SSSS;
                return;
            }
            if (i == 1) {
                String string = Settings.Secure.getString(this.mContentResolver, "device_state_rotation_lock");
                this.mDeviceRotationLockToBackupAndRestore = string;
                if (string != null) {
                    str = string;
                }
                String replaceDeviceRotationValue = replaceDeviceRotationValue(str, 2, 2);
                Settings.Secure.putString(this.mContentResolver, "device_state_rotation_lock", replaceDeviceRotationValue);
                logd("setSettingsKeyToAllowDeviceRotation(TRUE), RotationSettings is changed from " + this.mDeviceRotationLockToBackupAndRestore + " to " + replaceDeviceRotationValue);
                return;
            }
            loge("setSettingsKeyToAllowDeviceRotation(" + i + "), never reach here.");
        }
    }

    private boolean isFoldable(Context context) {
        return context.getResources().getIntArray(R.array.config_tether_usb_regexs).length > 0;
    }

    private static String replaceDeviceRotationValue(@NonNull String str, int i, int i2) {
        ArrayList arrayList = new ArrayList();
        String[] split = str.split(":");
        if (split.length % 2 != 0) {
            loge("The length of key-value pair do not match. Return without modification.");
            return str;
        }
        for (int i3 = 0; i3 < split.length; i3 += 2) {
            try {
                int parseInt = Integer.parseInt(split[i3]);
                int parseInt2 = Integer.parseInt(split[i3 + 1]);
                Integer valueOf = Integer.valueOf(parseInt);
                if (parseInt == i) {
                    parseInt2 = i2;
                }
                arrayList.add(new Pair(valueOf, Integer.valueOf(parseInt2)));
            } catch (ArrayIndexOutOfBoundsException | NumberFormatException e) {
                loge("got error while parsing key-value. Return without modification. e:" + e);
                return str;
            }
        }
        return (String) arrayList.stream().map(new Function() { // from class: com.android.internal.telephony.satellite.SatelliteController$$ExternalSyntheticLambda5
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                String lambda$replaceDeviceRotationValue$10;
                lambda$replaceDeviceRotationValue$10 = SatelliteController.lambda$replaceDeviceRotationValue$10((Pair) obj);
                return lambda$replaceDeviceRotationValue$10;
            }
        }).collect(Collectors.joining(":"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$replaceDeviceRotationValue$10(Pair pair) {
        return pair.first + ":" + pair.second;
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PRIVATE)
    protected boolean areAllRadiosDisabled() {
        synchronized (this.mRadioStateLock) {
            try {
                if (this.mDisableBTOnSatelliteEnabled) {
                    if (!this.mBTStateEnabled) {
                    }
                    plogd("All radios are not disabled yet.");
                    return false;
                }
                if ((!this.mDisableNFCOnSatelliteEnabled || !this.mNfcStateEnabled) && ((!this.mDisableWifiOnSatelliteEnabled || !this.mWifiStateEnabled) && (!this.mDisableUWBOnSatelliteEnabled || !this.mUwbStateEnabled))) {
                    plogd("All radios are disabled.");
                    return true;
                }
                plogd("All radios are not disabled yet.");
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void evaluateToSendSatelliteEnabledSuccess() {
        plogd("evaluateToSendSatelliteEnabledSuccess");
        synchronized (this.mSatelliteEnabledRequestLock) {
            if (areAllRadiosDisabled() && this.mSatelliteEnabledRequest != null && this.mWaitingForRadioDisabled) {
                plogd("Sending success to callback that sent enable satellite request");
                setDemoModeEnabled(this.mSatelliteEnabledRequest.enableDemoMode);
                this.mIsEmergency = this.mSatelliteEnabledRequest.isEmergency;
                synchronized (this.mIsSatelliteEnabledLock) {
                    this.mIsSatelliteEnabled = Boolean.valueOf(this.mSatelliteEnabledRequest.enableSatellite);
                }
                this.mSatelliteEnabledRequest.callback.accept(0);
                updateSatelliteEnabledState(this.mSatelliteEnabledRequest.enableSatellite, "EVENT_SET_SATELLITE_ENABLED_DONE");
                this.mSatelliteEnabledRequest = null;
                this.mWaitingForRadioDisabled = false;
            }
        }
    }

    private void resetSatelliteEnabledRequest() {
        plogd("resetSatelliteEnabledRequest");
        synchronized (this.mSatelliteEnabledRequestLock) {
            this.mSatelliteEnabledRequest = null;
            this.mWaitingForRadioDisabled = false;
        }
    }

    private void moveSatelliteToOffStateAndCleanUpResources(int i, @Nullable Consumer<Integer> consumer) {
        plogd("moveSatelliteToOffStateAndCleanUpResources");
        synchronized (this.mIsSatelliteEnabledLock) {
            try {
                resetSatelliteEnabledRequest();
                setDemoModeEnabled(false);
                handlePersistentLoggingOnSessionEnd(this.mIsEmergency);
                this.mIsEmergency = false;
                this.mIsSatelliteEnabled = Boolean.FALSE;
                setSettingsKeyForSatelliteMode(0);
                setSettingsKeyToAllowDeviceRotation(0);
                if (consumer != null) {
                    consumer.accept(Integer.valueOf(i));
                }
                updateSatelliteEnabledState(false, "moveSatelliteToOffStateAndCleanUpResources");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void setDemoModeEnabled(boolean z) {
        this.mIsDemoModeEnabled = z;
        this.mDatagramController.setDemoMode(z);
        plogd("setDemoModeEnabled: mIsDemoModeEnabled=" + this.mIsDemoModeEnabled);
    }

    private boolean isMockModemAllowed() {
        return DEBUG || SystemProperties.getBoolean("persist.radio.allow_mock_modem", false);
    }

    private void configureSatellitePlmnForCarrier(int i) {
        logd("configureSatellitePlmnForCarrier");
        if (!this.mFeatureFlags.carrierEnabledSatelliteFlag()) {
            logd("configureSatellitePlmnForCarrier: carrierEnabledSatelliteFlag is disabled");
            return;
        }
        synchronized (this.mSupportedSatelliteServicesLock) {
            List<String> list = this.mMergedPlmnListPerCarrier.get(i, new ArrayList()).stream().toList();
            List<String> list2 = this.mEntitlementBarredPlmnListPerCarrier.get(i, new ArrayList()).stream().toList();
            this.mSatelliteModemInterface.setSatellitePlmn(SubscriptionManager.getSlotIndex(i), list, SatelliteServiceUtils.mergeStrLists(list, this.mSatellitePlmnListFromOverlayConfig, list2), obtainMessage(29));
        }
    }

    private void handleSetSatellitePlmnInfoDoneEvent(Message message) {
        SatelliteServiceUtils.getSatelliteError((AsyncResult) message.obj, "handleSetSatellitePlmnInfoCmd");
    }

    private void updateSupportedSatelliteServicesForActiveSubscriptions() {
        if (!this.mFeatureFlags.carrierEnabledSatelliteFlag()) {
            logd("updateSupportedSatelliteServicesForActiveSubscriptions: carrierEnabledSatelliteFlag is disabled");
            return;
        }
        synchronized (this.mSupportedSatelliteServicesLock) {
            try {
                this.mSatelliteServicesSupportedByCarriers.clear();
                this.mMergedPlmnListPerCarrier.clear();
                int[] activeSubIdList = this.mSubscriptionManagerService.getActiveSubIdList(true);
                if (activeSubIdList != null) {
                    for (int i : activeSubIdList) {
                        updateSupportedSatelliteServices(i);
                    }
                } else {
                    loge("updateSupportedSatelliteServicesForActiveSubscriptions: activeSubIds is null");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void updatePlmnListPerCarrier(int i) {
        List<String> arrayList;
        plogd("updatePlmnListPerCarrier: subId=" + i);
        synchronized (this.mSupportedSatelliteServicesLock) {
            try {
                if (getConfigForSubId(i).getBoolean("satellite_entitlement_supported_bool", false)) {
                    List<String> list = this.mEntitlementPlmnListPerCarrier.get(i, new ArrayList()).stream().toList();
                    plogd("updatePlmnListPerCarrier: entitlementPlmnList=" + String.join(",", list) + " size=" + list.size());
                    if (!list.isEmpty()) {
                        this.mMergedPlmnListPerCarrier.put(i, list);
                        plogd("mMergedPlmnListPerCarrier is updated by Entitlement");
                        this.mCarrierRoamingSatelliteControllerStats.reportConfigDataSource(1);
                        return;
                    }
                }
                SatelliteConfig satelliteConfig = getSatelliteConfig();
                if (satelliteConfig != null) {
                    List<String> allSatellitePlmnsForCarrier = satelliteConfig.getAllSatellitePlmnsForCarrier(((TelephonyManager) this.mContext.getSystemService(TelephonyManager.class)).createForSubscriptionId(i).getSimCarrierId());
                    if (!allSatellitePlmnsForCarrier.isEmpty()) {
                        plogd("mMergedPlmnListPerCarrier is updated by ConfigUpdater : " + String.join(",", allSatellitePlmnsForCarrier));
                        this.mMergedPlmnListPerCarrier.put(i, allSatellitePlmnsForCarrier);
                        this.mCarrierRoamingSatelliteControllerStats.reportConfigDataSource(2);
                        return;
                    }
                }
                if (this.mSatelliteServicesSupportedByCarriers.containsKey(Integer.valueOf(i)) && this.mSatelliteServicesSupportedByCarriers.get(Integer.valueOf(i)) != null) {
                    arrayList = this.mSatelliteServicesSupportedByCarriers.get(Integer.valueOf(i)).keySet().stream().toList();
                    plogd("mMergedPlmnListPerCarrier is updated by carrier config: " + String.join(",", arrayList));
                    this.mCarrierRoamingSatelliteControllerStats.reportConfigDataSource(3);
                } else {
                    arrayList = new ArrayList<>();
                    plogd("Empty mMergedPlmnListPerCarrier");
                }
                this.mMergedPlmnListPerCarrier.put(i, arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void updateSupportedSatelliteServices(int i) {
        plogd("updateSupportedSatelliteServices with subId " + i);
        synchronized (this.mSupportedSatelliteServicesLock) {
            try {
                SatelliteConfig satelliteConfig = getSatelliteConfig();
                int simCarrierId = ((TelephonyManager) this.mContext.getSystemService(TelephonyManager.class)).createForSubscriptionId(i).getSimCarrierId();
                if (satelliteConfig != null) {
                    Map<String, Set<Integer>> supportedSatelliteServices = satelliteConfig.getSupportedSatelliteServices(simCarrierId);
                    if (!supportedSatelliteServices.isEmpty()) {
                        this.mSatelliteServicesSupportedByCarriers.put(Integer.valueOf(i), supportedSatelliteServices);
                        plogd("updateSupportedSatelliteServices using ConfigUpdater, supportedServicesPerPlmn = " + supportedSatelliteServices.size());
                        updatePlmnListPerCarrier(i);
                        return;
                    }
                    plogd("supportedServicesPerPlmn is empty");
                }
                this.mSatelliteServicesSupportedByCarriers.put(Integer.valueOf(i), readSupportedSatelliteServicesFromCarrierConfig(i));
                updatePlmnListPerCarrier(i);
                plogd("updateSupportedSatelliteServices using carrier config");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NonNull
    private List<String> readSatellitePlmnsFromOverlayConfig() {
        if (!this.mFeatureFlags.carrierEnabledSatelliteFlag()) {
            logd("readSatellitePlmnsFromOverlayConfig: carrierEnabledSatelliteFlag is disabled");
            return new ArrayList();
        }
        return Arrays.stream(readStringArrayFromOverlayConfig(17236151)).toList();
    }

    @NonNull
    private Map<String, Set<Integer>> readSupportedSatelliteServicesFromCarrierConfig(int i) {
        return SatelliteServiceUtils.parseSupportedSatelliteServices(getPersistableBundle(i).getPersistableBundle("carrier_supported_satellite_services_per_provider_bundle"));
    }

    @NonNull
    private PersistableBundle getConfigForSubId(int i) {
        PersistableBundle configForSubId = this.mCarrierConfigManager.getConfigForSubId(i, "carrier_supported_satellite_services_per_provider_bundle", "satellite_attach_supported_bool", "satellite_connection_hysteresis_sec_int", "satellite_entitlement_supported_bool", "carrier_roaming_satellite_default_services_int_array", "emergency_messaging_supported_bool", "emergency_call_to_satellite_t911_handover_timeout_millis_int");
        return (configForSubId == null || configForSubId.isEmpty()) ? CarrierConfigManager.getDefaultConfig() : configForSubId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: handleCarrierConfigChanged, reason: merged with bridge method [inline-methods] */
    public void lambda$new$0(int i, int i2, int i3, int i4) {
        plogd("handleCarrierConfigChanged(): slotIndex(" + i + "), subId(" + i2 + "), carrierId(" + i3 + "), specificCarrierId(" + i4 + ")");
        if (i2 == -1) {
            return;
        }
        updateCarrierConfig(i2);
        updateEntitlementPlmnListPerCarrier(i2);
        updateSupportedSatelliteServicesForActiveSubscriptions();
        processNewCarrierConfigData(i2);
        resetCarrierRoamingSatelliteModeParams(i2);
    }

    private void processNewCarrierConfigData(int i) {
        configureSatellitePlmnForCarrier(i);
        setSatelliteAttachEnabledForCarrierOnSimLoaded(i);
        updateRestrictReasonForEntitlementPerCarrier(i);
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PRIVATE)
    protected void updateCarrierConfig(int i) {
        synchronized (this.mCarrierConfigArrayLock) {
            this.mCarrierConfigArray.put(i, getConfigForSubId(i));
        }
    }

    private void updateEntitlementPlmnListPerCarrier(int i) {
        if (!getConfigForSubId(i).getBoolean("satellite_entitlement_supported_bool", false)) {
            plogd("don't support entitlement");
            return;
        }
        synchronized (this.mSupportedSatelliteServicesLock) {
            try {
                if (this.mEntitlementPlmnListPerCarrier.indexOfKey(i) < 0) {
                    plogd("updateEntitlementPlmnListPerCarrier: no correspondent cache, load from persist storage");
                    List<String> satelliteEntitlementPlmnList = this.mSubscriptionManagerService.getSatelliteEntitlementPlmnList(i);
                    if (satelliteEntitlementPlmnList.isEmpty()) {
                        plogd("updateEntitlementPlmnListPerCarrier: read empty list");
                        return;
                    }
                    plogd("updateEntitlementPlmnListPerCarrier: entitlementPlmnList=" + String.join(",", satelliteEntitlementPlmnList));
                    this.mEntitlementPlmnListPerCarrier.put(i, satelliteEntitlementPlmnList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void setSatelliteAttachEnabledForCarrierOnSimLoaded(int i) {
        synchronized (this.mIsSatelliteEnabledLock) {
            try {
                if (isSatelliteAttachEnabledForCarrierByUser(i) && !this.mIsSatelliteAttachEnabledForCarrierArrayPerSub.getOrDefault(Integer.valueOf(i), Boolean.FALSE).booleanValue()) {
                    evaluateEnablingSatelliteForCarrier(i, 0, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NonNull
    private String[] readStringArrayFromOverlayConfig(int i) {
        String[] strArr;
        try {
            strArr = this.mContext.getResources().getStringArray(i);
        } catch (Resources.NotFoundException e) {
            this.ploge("readStringArrayFromOverlayConfig: id= " + i + ", ex=" + e);
            strArr = null;
        }
        return strArr == null ? new String[0] : strArr;
    }

    private boolean isSatelliteSupportedViaCarrier(int i) {
        return getConfigForSubId(i).getBoolean("satellite_attach_supported_bool");
    }

    private boolean isSatelliteAttachEnabledForCarrierByUser(int i) {
        boolean equals;
        synchronized (this.mIsSatelliteEnabledLock) {
            try {
                if (this.mSatelliteAttachRestrictionForCarrierArray.get(Integer.valueOf(i)) != null) {
                    return !r1.contains(0);
                }
                plogd("isSatelliteAttachEnabledForCarrierByUser() no correspondent cache, load from persist storage");
                try {
                    String subscriptionProperty = this.mSubscriptionManagerService.getSubscriptionProperty(i, "satellite_attach_enabled_for_carrier", this.mContext.getOpPackageName(), this.mContext.getAttributionTag());
                    if (subscriptionProperty == null) {
                        ploge("isSatelliteAttachEnabledForCarrierByUser: invalid subId, subId=" + i);
                        return false;
                    }
                    if (subscriptionProperty.isEmpty()) {
                        ploge("isSatelliteAttachEnabledForCarrierByUser: no data for subId(" + i + ")");
                        return false;
                    }
                    synchronized (this.mIsSatelliteEnabledLock) {
                        try {
                            equals = subscriptionProperty.equals("1");
                            if (!equals) {
                                this.mSatelliteAttachRestrictionForCarrierArray.put(Integer.valueOf(i), new HashSet());
                                this.mSatelliteAttachRestrictionForCarrierArray.get(Integer.valueOf(i)).add(0);
                            }
                        } finally {
                        }
                    }
                    return equals;
                } catch (IllegalArgumentException | SecurityException e) {
                    ploge("isSatelliteAttachEnabledForCarrierByUser: ex=" + e);
                    return false;
                }
            } finally {
            }
        }
    }

    private boolean hasReasonToRestrictSatelliteCommunicationForCarrier(int i) {
        boolean z;
        synchronized (this.mIsSatelliteEnabledLock) {
            z = !this.mSatelliteAttachRestrictionForCarrierArray.getOrDefault(Integer.valueOf(i), Collections.emptySet()).isEmpty();
        }
        return z;
    }

    private void updateRestrictReasonForEntitlementPerCarrier(int i) {
        String str;
        if (!getConfigForSubId(i).getBoolean("satellite_entitlement_supported_bool", false)) {
            plogd("don't support entitlement");
            return;
        }
        IIntegerConsumer.Stub stub = new IIntegerConsumer.Stub() { // from class: com.android.internal.telephony.satellite.SatelliteController.13
            public void accept(int i2) {
                SatelliteController.this.plogd("updateRestrictReasonForEntitlementPerCarrier:" + i2);
            }
        };
        synchronized (this.mSupportedSatelliteServicesLock) {
            if (this.mSatelliteEntitlementStatusPerCarrier.indexOfKey(i) < 0) {
                plogd("updateRestrictReasonForEntitlementPerCarrier: no correspondent cache, load from persist storage");
                try {
                    str = this.mSubscriptionManagerService.getSubscriptionProperty(i, "satellite_entitlement_status", this.mContext.getOpPackageName(), this.mContext.getAttributionTag());
                } catch (IllegalArgumentException | SecurityException e) {
                    ploge("updateRestrictReasonForEntitlementPerCarrier, e=" + e);
                    str = null;
                }
                if (str == null) {
                    ploge("updateRestrictReasonForEntitlementPerCarrier: invalid subId, subId=" + i + " set to default value");
                    str = "0";
                }
                if (str.isEmpty()) {
                    ploge("updateRestrictReasonForEntitlementPerCarrier: no data for subId(" + i + "). set to default value");
                    str = "0";
                }
                this.mSatelliteEntitlementStatusPerCarrier.put(i, str.equals("1"));
            }
            if (!this.mSatelliteEntitlementStatusPerCarrier.get(i, false)) {
                addAttachRestrictionForCarrier(i, 2, stub);
            }
        }
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PRIVATE)
    protected boolean persistSatelliteAttachEnabledForCarrierSetting(int i) {
        plogd("persistSatelliteAttachEnabledForCarrierSetting");
        if (!SubscriptionManager.isValidSubscriptionId(i)) {
            ploge("persistSatelliteAttachEnabledForCarrierSetting: subId is not valid, subId=" + i);
            return false;
        }
        synchronized (this.mIsSatelliteEnabledLock) {
            try {
                try {
                    this.mSubscriptionManagerService.setSubscriptionProperty(i, "satellite_attach_enabled_for_carrier", this.mSatelliteAttachRestrictionForCarrierArray.get(Integer.valueOf(i)).contains(0) ? "0" : "1");
                } catch (IllegalArgumentException | SecurityException e) {
                    ploge("persistSatelliteAttachEnabledForCarrierSetting, ex=" + e);
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    private boolean isSatelliteRestrictedForCarrier(int i) {
        return !isSatelliteAttachEnabledForCarrierByUser(i) || hasReasonToRestrictSatelliteCommunicationForCarrier(i);
    }

    private boolean isSatelliteEnabledForCarrierAtModem(int i) {
        boolean booleanValue;
        synchronized (this.mIsSatelliteEnabledLock) {
            booleanValue = this.mIsSatelliteAttachEnabledForCarrierArrayPerSub.getOrDefault(Integer.valueOf(i), Boolean.FALSE).booleanValue();
        }
        return booleanValue;
    }

    private void evaluateEnablingSatelliteForCarrier(int i, int i2, @Nullable Consumer<Integer> consumer) {
        if (consumer == null) {
            consumer = new Consumer() { // from class: com.android.internal.telephony.satellite.SatelliteController$$ExternalSyntheticLambda12
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    SatelliteController.this.lambda$evaluateEnablingSatelliteForCarrier$11((Integer) obj);
                }
            };
        }
        if (!isSatelliteSupportedViaCarrier(i)) {
            plogd("Satellite for carrier is not supported. Only user setting is stored");
            consumer.accept(0);
            return;
        }
        boolean z = !isSatelliteRestrictedForCarrier(i);
        if (z != isSatelliteEnabledForCarrierAtModem(i)) {
            if (this.mSatelliteModemInterface.isSatelliteServiceSupported()) {
                this.mSatelliteModemInterface.requestSetSatelliteEnabledForCarrier(SubscriptionManager.getSlotIndex(i), z, obtainMessage(31, new SatelliteControllerHandlerRequest(new RequestHandleSatelliteAttachRestrictionForCarrierArgument(i, i2, consumer), SatelliteServiceUtils.getPhone(i))));
                return;
            }
            consumer.accept(6);
            return;
        }
        consumer.accept(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$evaluateEnablingSatelliteForCarrier$11(Integer num) {
        plogd("evaluateEnablingSatelliteForCarrier: SetSatelliteAttachEnableForCarrier error code =" + num);
    }

    private int evaluateOemSatelliteRequestAllowed(boolean z) {
        if (!this.mFeatureFlags.oemEnabledSatelliteFlag()) {
            plogd("oemEnabledSatelliteFlag is disabled");
            return 11;
        }
        if (!this.mSatelliteModemInterface.isSatelliteServiceSupported()) {
            plogd("evaluateOemSatelliteRequestAllowed: satellite service is not supported");
            return 11;
        }
        Boolean isSatelliteSupportedViaOemInternal = isSatelliteSupportedViaOemInternal();
        if (isSatelliteSupportedViaOemInternal == null) {
            plogd("evaluateOemSatelliteRequestAllowed: satelliteSupported is null");
            return 6;
        }
        if (!isSatelliteSupportedViaOemInternal.booleanValue()) {
            return 20;
        }
        if (!z) {
            return 0;
        }
        Boolean isSatelliteViaOemProvisioned = isSatelliteViaOemProvisioned();
        if (isSatelliteViaOemProvisioned != null) {
            return !isSatelliteViaOemProvisioned.booleanValue() ? 13 : 0;
        }
        plogd("evaluateOemSatelliteRequestAllowed: satelliteProvisioned is null");
        return 6;
    }

    @VisibleForTesting
    protected int getSupportedNtnRadioTechnology() {
        synchronized (this.mSatelliteCapabilitiesLock) {
            try {
                SatelliteCapabilities satelliteCapabilities = this.mSatelliteCapabilities;
                if (satelliteCapabilities == null) {
                    return 0;
                }
                return ((Integer) satelliteCapabilities.getSupportedRadioTechnologies().stream().findFirst().orElse(0)).intValue();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void sendErrorAndReportSessionMetrics(int i, Consumer<Integer> consumer) {
        consumer.accept(Integer.valueOf(i));
        this.mSessionMetricsStats.setInitializationResult(i).setSatelliteTechnology(getSupportedNtnRadioTechnology()).setIsDemoMode(this.mIsDemoModeEnabled).reportSessionMetrics();
        this.mSessionStartTimeStamp = 0L;
        this.mSessionProcessingTimeStamp = 0L;
    }

    private void registerForServiceStateChanged() {
        if (this.mFeatureFlags.carrierEnabledSatelliteFlag()) {
            for (Phone phone : PhoneFactory.getPhones()) {
                phone.registerForServiceStateChanged(this, 37, null);
            }
        }
    }

    private void handleEventServiceStateChanged() {
        handleServiceStateForSatelliteConnectionViaCarrier();
        determineSystemNotification();
    }

    private void handleServiceStateForSatelliteConnectionViaCarrier() {
        for (Phone phone : PhoneFactory.getPhones()) {
            int subId = phone.getSubId();
            ServiceState serviceState = phone.getServiceState();
            if (serviceState != null) {
                synchronized (this.mSatelliteConnectedLock) {
                    try {
                        CarrierRoamingSatelliteSessionStats carrierRoamingSatelliteSessionStats = this.mCarrierRoamingSatelliteSessionStatsMap.get(Integer.valueOf(subId));
                        if (serviceState.isUsingNonTerrestrialNetwork()) {
                            if (carrierRoamingSatelliteSessionStats != null) {
                                carrierRoamingSatelliteSessionStats.onSignalStrength(phone);
                                if (!this.mWasSatelliteConnectedViaCarrier.get(subId)) {
                                    carrierRoamingSatelliteSessionStats.onConnectionStart(phone);
                                }
                            }
                            resetCarrierRoamingSatelliteModeParams(subId);
                            this.mWasSatelliteConnectedViaCarrier.put(subId, true);
                            for (NetworkRegistrationInfo networkRegistrationInfo : serviceState.getNetworkRegistrationInfoList()) {
                                if (networkRegistrationInfo.isNonTerrestrialNetwork()) {
                                    this.mSatModeCapabilitiesForCarrierRoaming.put(Integer.valueOf(subId), networkRegistrationInfo.getAvailableServices());
                                }
                            }
                        } else {
                            boolean z = this.mWasSatelliteConnectedViaCarrier.get(subId);
                            if (getWwanIsInService(serviceState)) {
                                resetCarrierRoamingSatelliteModeParams(subId);
                            } else if (z) {
                                this.mLastSatelliteDisconnectedTimesMillis.put(subId, Long.valueOf(getElapsedRealtime()));
                                plogd("sendMessageDelayed subId:" + subId + " phoneId:" + phone.getPhoneId() + " time:" + getSatelliteConnectionHysteresisTimeMillis(subId));
                                sendMessageDelayed(obtainMessage(42, Integer.valueOf(phone.getPhoneId())), getSatelliteConnectionHysteresisTimeMillis(subId));
                                if (carrierRoamingSatelliteSessionStats != null) {
                                    carrierRoamingSatelliteSessionStats.onConnectionEnd();
                                }
                            }
                            this.mWasSatelliteConnectedViaCarrier.put(subId, false);
                        }
                        updateLastNotifiedNtnModeAndNotify(phone);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    private void updateLastNotifiedNtnModeAndNotify(@Nullable Phone phone) {
        if (this.mFeatureFlags.carrierEnabledSatelliteFlag() && phone != null) {
            int subId = phone.getSubId();
            synchronized (this.mSatelliteConnectedLock) {
                try {
                    boolean z = this.mInitialized.get(subId);
                    boolean z2 = this.mLastNotifiedNtnMode.get(subId);
                    boolean isInSatelliteModeForCarrierRoaming = isInSatelliteModeForCarrierRoaming(phone);
                    if (!z || z2 != isInSatelliteModeForCarrierRoaming) {
                        if (!z) {
                            this.mInitialized.put(subId, true);
                        }
                        this.mLastNotifiedNtnMode.put(subId, isInSatelliteModeForCarrierRoaming);
                        phone.notifyCarrierRoamingNtnModeChanged(isInSatelliteModeForCarrierRoaming);
                        logCarrierRoamingSatelliteSessionStats(phone, z2, isInSatelliteModeForCarrierRoaming);
                    }
                    IOplusServiceStateTracker iOplusServiceStateTracker = (IOplusServiceStateTracker) OplusTelephonyFactory.getFeatureFromCache(phone.getPhoneId(), IOplusServiceStateTracker.DEFAULT);
                    if (iOplusServiceStateTracker != null) {
                        iOplusServiceStateTracker.updateLastNotifiedNtnModeAndNotifyExt(phone, isInSatelliteModeForCarrierRoaming);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private void logCarrierRoamingSatelliteSessionStats(@NonNull Phone phone, boolean z, boolean z2) {
        synchronized (this.mSatelliteConnectedLock) {
            try {
                int subId = phone.getSubId();
                if (!z && z2) {
                    CarrierRoamingSatelliteSessionStats carrierRoamingSatelliteSessionStats = CarrierRoamingSatelliteSessionStats.getInstance(subId);
                    carrierRoamingSatelliteSessionStats.onSessionStart(phone.getCarrierId(), phone);
                    this.mCarrierRoamingSatelliteSessionStatsMap.put(Integer.valueOf(subId), carrierRoamingSatelliteSessionStats);
                } else if (z && !z2) {
                    this.mCarrierRoamingSatelliteSessionStatsMap.get(Integer.valueOf(subId)).onSessionEnd();
                    this.mCarrierRoamingSatelliteSessionStatsMap.remove(Integer.valueOf(subId));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private long getSatelliteConnectionHysteresisTimeMillis(int i) {
        return getPersistableBundle(i).getInt("satellite_connection_hysteresis_sec_int") * 1000;
    }

    private void persistOemEnabledSatelliteProvisionStatus(boolean z) {
        synchronized (this.mSatelliteViaOemProvisionLock) {
            try {
                plogd("persistOemEnabledSatelliteProvisionStatus: isProvisioned=" + z);
                if (loadSatelliteSharedPreferences()) {
                    SharedPreferences sharedPreferences = this.mSharedPreferences;
                    if (sharedPreferences == null) {
                        ploge("persistOemEnabledSatelliteProvisionStatus: mSharedPreferences is null");
                    } else {
                        sharedPreferences.edit().putBoolean("oem_enabled_satellite_provision_status_key", z).apply();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean getPersistedOemEnabledSatelliteProvisionStatus() {
        synchronized (this.mSatelliteViaOemProvisionLock) {
            try {
                if (!loadSatelliteSharedPreferences()) {
                    return false;
                }
                SharedPreferences sharedPreferences = this.mSharedPreferences;
                if (sharedPreferences == null) {
                    ploge("getPersistedOemEnabledSatelliteProvisionStatus: mSharedPreferences is null");
                    return false;
                }
                return sharedPreferences.getBoolean("oem_enabled_satellite_provision_status_key", false);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private boolean loadSatelliteSharedPreferences() {
        if (this.mSharedPreferences != null) {
            return true;
        }
        try {
            this.mSharedPreferences = this.mContext.getSharedPreferences(SATELLITE_SHARED_PREF, 0);
            return true;
        } catch (Exception e) {
            ploge("loadSatelliteSharedPreferences: Cannot get default shared preferences, e=" + e);
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x001e, code lost:
    
        if (((int[]) r6)[0] == 1) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void handleIsSatelliteProvisionedDoneEvent(@androidx.annotation.NonNull android.os.AsyncResult r6) {
        /*
            r5 = this;
            java.lang.Object r0 = r6.userObj
            com.android.internal.telephony.satellite.SatelliteController$SatelliteControllerHandlerRequest r0 = (com.android.internal.telephony.satellite.SatelliteController.SatelliteControllerHandlerRequest) r0
            java.lang.String r1 = "handleIsSatelliteProvisionedDoneEvent"
            int r1 = com.android.internal.telephony.satellite.SatelliteServiceUtils.getSatelliteError(r6, r1)
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L21
            java.lang.Object r6 = r6.result
            if (r6 != 0) goto L1a
            java.lang.String r6 = "handleIsSatelliteProvisionedDoneEvent: result is null"
            r5.ploge(r6)
            r1 = 6
        L18:
            r6 = r3
            goto L2b
        L1a:
            int[] r6 = (int[]) r6
            r6 = r6[r3]
            if (r6 != r2) goto L18
            goto L2a
        L21:
            r6 = 11
            if (r1 != r6) goto L18
            java.lang.String r6 = "handleIsSatelliteProvisionedDoneEvent: Modem does not support this request"
            r5.plogd(r6)
        L2a:
            r6 = r2
        L2b:
            if (r6 == 0) goto L34
            boolean r4 = r5.getPersistedOemEnabledSatelliteProvisionStatus()
            if (r4 == 0) goto L34
            goto L35
        L34:
            r2 = r3
        L35:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "isSatelliteProvisionedInModem="
            r3.append(r4)
            r3.append(r6)
            java.lang.String r6 = ", isSatelliteViaOemProvisioned="
            r3.append(r6)
            r3.append(r2)
            java.lang.String r6 = r3.toString()
            r5.plogd(r6)
            android.os.Bundle r6 = new android.os.Bundle
            r6.<init>()
            java.lang.String r3 = "satellite_provisioned"
            r6.putBoolean(r3, r2)
            java.lang.Object r3 = r5.mSatelliteViaOemProvisionLock
            monitor-enter(r3)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Throwable -> L6d
            r5.mIsSatelliteViaOemProvisioned = r2     // Catch: java.lang.Throwable -> L6d
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r5 = r0.argument
            android.os.ResultReceiver r5 = (android.os.ResultReceiver) r5
            r5.send(r1, r6)
            return
        L6d:
            r5 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L6d
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.satellite.SatelliteController.handleIsSatelliteProvisionedDoneEvent(android.os.AsyncResult):void");
    }

    private long getWaitForSatelliteEnablingResponseTimeoutMillis() {
        return this.mContext.getResources().getInteger(17695042);
    }

    private void startWaitForSatelliteEnablingResponseTimer(@NonNull RequestSatelliteEnabledArgument requestSatelliteEnabledArgument) {
        synchronized (this.mSatelliteEnabledRequestLock) {
            try {
                if (hasMessages(39, requestSatelliteEnabledArgument)) {
                    plogd("WaitForSatelliteEnablingResponseTimer of request ID " + requestSatelliteEnabledArgument.requestId + " was already started");
                    return;
                }
                plogd("Start timer to wait for response of the satellite enabling request ID=" + requestSatelliteEnabledArgument.requestId + ", enableSatellite=" + requestSatelliteEnabledArgument.enableSatellite + ", mWaitTimeForSatelliteEnablingResponse=" + this.mWaitTimeForSatelliteEnablingResponse);
                sendMessageDelayed(obtainMessage(39, requestSatelliteEnabledArgument), this.mWaitTimeForSatelliteEnablingResponse);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void stopWaitForSatelliteEnablingResponseTimer(@NonNull RequestSatelliteEnabledArgument requestSatelliteEnabledArgument) {
        synchronized (this.mSatelliteEnabledRequestLock) {
            plogd("Stop timer to wait for response of the satellite enabling request ID=" + requestSatelliteEnabledArgument.requestId + ", enableSatellite=" + requestSatelliteEnabledArgument.enableSatellite);
            removeMessages(39, requestSatelliteEnabledArgument);
        }
    }

    private boolean shouldProcessEventSetSatelliteEnabledDone(@NonNull RequestSatelliteEnabledArgument requestSatelliteEnabledArgument) {
        synchronized (this.mSatelliteEnabledRequestLock) {
            try {
                return hasMessages(39, requestSatelliteEnabledArgument);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void handleEventWaitForSatelliteEnablingResponseTimedOut(@NonNull RequestSatelliteEnabledArgument requestSatelliteEnabledArgument) {
        plogw("Timed out to wait for response of the satellite enabling request ID=" + requestSatelliteEnabledArgument.requestId + ", enableSatellite=" + requestSatelliteEnabledArgument.enableSatellite);
        synchronized (this.mSatelliteEnabledRequestLock) {
            try {
                RequestSatelliteEnabledArgument requestSatelliteEnabledArgument2 = this.mSatelliteEnabledRequest;
                if (requestSatelliteEnabledArgument2 != null) {
                    if (requestSatelliteEnabledArgument2.enableSatellite && !requestSatelliteEnabledArgument.enableSatellite && this.mWaitingForRadioDisabled) {
                        requestSatelliteEnabledArgument2.callback.accept(0);
                        resetSatelliteEnabledRequest();
                    } else if (requestSatelliteEnabledArgument2.requestId == requestSatelliteEnabledArgument.requestId) {
                        resetSatelliteEnabledRequest();
                    }
                }
            } finally {
            }
        }
        requestSatelliteEnabledArgument.callback.accept(24);
        synchronized (this.mIsSatelliteEnabledLock) {
            if (requestSatelliteEnabledArgument.enableSatellite) {
                if (!this.mWaitingForDisableSatelliteModemResponse && !this.mWaitingForSatelliteModemOff) {
                    resetSatelliteEnabledRequest();
                    RequestSatelliteEnabledArgument requestSatelliteEnabledArgument3 = new RequestSatelliteEnabledArgument(false, false, false, FunctionalUtils.ignoreRemoteException(new AccessNetworksManager$QualifiedNetworksServiceCallback$$ExternalSyntheticLambda0(new IIntegerConsumer.Stub() { // from class: com.android.internal.telephony.satellite.SatelliteController.14
                        public void accept(int i) {
                            SatelliteController.this.plogd("handleEventWaitForSatelliteEnablingResponseTimedOut: disable satellite result=" + i);
                        }
                    })));
                    synchronized (this.mSatelliteEnabledRequestLock) {
                        this.mSatelliteEnabledRequest = requestSatelliteEnabledArgument3;
                    }
                    sendRequestAsync(11, requestSatelliteEnabledArgument3, null);
                }
                notifyEnablementFailedToSatelliteSessionController();
                this.mControllerMetricsStats.reportServiceEnablementFailCount();
                this.mSessionMetricsStats.setInitializationResult(24).setSatelliteTechnology(getSupportedNtnRadioTechnology()).setInitializationProcessingTime(System.currentTimeMillis() - this.mSessionProcessingTimeStamp).setIsDemoMode(this.mIsDemoModeEnabled).reportSessionMetrics();
                this.mSessionStartTimeStamp = 0L;
                this.mSessionProcessingTimeStamp = 0L;
            } else {
                synchronized (this.mNeedsSatellitePointingLock) {
                    try {
                        if (this.mNeedsSatellitePointing) {
                            this.mPointingAppController.removeListenerForPointingUI();
                        }
                    } finally {
                    }
                }
                moveSatelliteToOffStateAndCleanUpResources(24, null);
                this.mControllerMetricsStats.onSatelliteDisabled();
                this.mWaitingForDisableSatelliteModemResponse = false;
                this.mWaitingForSatelliteModemOff = false;
                this.mSessionMetricsStats.setTerminationResult(24).setSatelliteTechnology(getSupportedNtnRadioTechnology()).setTerminationProcessingTime(System.currentTimeMillis() - this.mSessionProcessingTimeStamp).setSessionDurationSec(calculateSessionDurationTimeSec()).reportSessionMetrics();
                this.mSessionStartTimeStamp = 0L;
                this.mSessionProcessingTimeStamp = 0L;
            }
        }
    }

    private void handleCmdUpdateNtnSignalStrengthReporting(boolean z) {
        if (!this.mFeatureFlags.oemEnabledSatelliteFlag()) {
            plogd("handleCmdUpdateNtnSignalStrengthReporting: oemEnabledSatelliteFlag is disabled");
            return;
        }
        if (!isSatelliteEnabled()) {
            plogd("handleCmdUpdateNtnSignalStrengthReporting: ignore request, satellite is disabled");
            return;
        }
        this.mLatestRequestedStateForNtnSignalStrengthReport.set(z);
        if (this.mIsModemEnabledReportingNtnSignalStrength.get() == z) {
            plogd("handleCmdUpdateNtnSignalStrengthReporting: ignore request. mIsModemEnabledReportingNtnSignalStrength=" + this.mIsModemEnabledReportingNtnSignalStrength.get());
            return;
        }
        updateNtnSignalStrengthReporting(z);
    }

    private void updateNtnSignalStrengthReporting(boolean z) {
        if (!this.mFeatureFlags.oemEnabledSatelliteFlag()) {
            plogd("updateNtnSignalStrengthReporting: oemEnabledSatelliteFlag is disabled");
            return;
        }
        Message obtainMessage = obtainMessage(36, new SatelliteControllerHandlerRequest(Boolean.valueOf(z), SatelliteServiceUtils.getPhone()));
        if (z) {
            plogd("updateNtnSignalStrengthReporting: startSendingNtnSignalStrength");
            this.mSatelliteModemInterface.startSendingNtnSignalStrength(obtainMessage);
        } else {
            plogd("updateNtnSignalStrengthReporting: stopSendingNtnSignalStrength");
            this.mSatelliteModemInterface.stopSendingNtnSignalStrength(obtainMessage);
        }
    }

    public boolean setShouldSendDatagramToModemInDemoMode(boolean z) {
        if (!this.mFeatureFlags.oemEnabledSatelliteFlag()) {
            plogd("setShouldSendDatagramToModemInDemoMode: oemEnabledSatelliteFlag is disabled");
            return false;
        }
        if (!isMockModemAllowed()) {
            plogd("setShouldSendDatagramToModemInDemoMode: mock modem not allowed.");
            return false;
        }
        this.mDatagramController.setShouldSendDatagramToModemInDemoMode(z);
        return true;
    }

    private void determineSystemNotification() {
        if (!this.mFeatureFlags.carrierEnabledSatelliteFlag()) {
            logd("determineSystemNotification: carrierEnabledSatelliteFlag is disabled");
            return;
        }
        Pair<Boolean, Integer> isUsingNonTerrestrialNetworkViaCarrier = isUsingNonTerrestrialNetworkViaCarrier();
        if (((Boolean) isUsingNonTerrestrialNetworkViaCarrier.first).booleanValue()) {
            if (this.mSharedPreferences == null) {
                try {
                    this.mSharedPreferences = this.mContext.getSharedPreferences(SATELLITE_SHARED_PREF, 0);
                } catch (Exception e) {
                    loge("Cannot get default shared preferences: " + e);
                }
            }
            SharedPreferences sharedPreferences = this.mSharedPreferences;
            if (sharedPreferences == null) {
                loge("determineSystemNotification: Cannot get default shared preferences");
            } else {
                if (sharedPreferences.getBoolean("satellite_system_notification_done_key", false)) {
                    return;
                }
                showSatelliteSystemNotification(((Integer) isUsingNonTerrestrialNetworkViaCarrier.second).intValue());
                this.mSharedPreferences.edit().putBoolean("satellite_system_notification_done_key", true).apply();
            }
        }
    }

    private void showSatelliteSystemNotification(int i) {
        plogd("showSatelliteSystemNotification");
        NotificationChannel notificationChannel = new NotificationChannel(ConfigProviderAdaptor.DOMAIN_SATELLITE, "satelliteChannel", 3);
        notificationChannel.setSound(null, null);
        NotificationManager notificationManager = (NotificationManager) this.mContext.getSystemService(NotificationManager.class);
        notificationManager.createNotificationChannel(notificationChannel);
        Notification.Builder visibility = new Notification.Builder(this.mContext).setContentTitle(this.mContext.getResources().getString(17041710)).setContentText(this.mContext.getResources().getString(17041709)).setSmallIcon(R.drawable.ic_corp_icon).setChannelId(ConfigProviderAdaptor.DOMAIN_SATELLITE).setAutoCancel(true).setColor(this.mContext.getColor(R.color.system_notification_accent_color)).setVisibility(1);
        visibility.addAction(new Notification.Action.Builder(0, this.mContext.getResources().getString(17041708), PendingIntent.getActivity(this.mContext, 0, (Intent) Optional.ofNullable(Telephony.Sms.getDefaultSmsPackage(this.mContext)).flatMap(new Function() { // from class: com.android.internal.telephony.satellite.SatelliteController$$ExternalSyntheticLambda0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                Optional lambda$showSatelliteSystemNotification$12;
                lambda$showSatelliteSystemNotification$12 = SatelliteController.this.lambda$showSatelliteSystemNotification$12((String) obj);
                return lambda$showSatelliteSystemNotification$12;
            }
        }).map(new Function() { // from class: com.android.internal.telephony.satellite.SatelliteController$$ExternalSyntheticLambda1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                Intent lambda$showSatelliteSystemNotification$13;
                lambda$showSatelliteSystemNotification$13 = SatelliteController.lambda$showSatelliteSystemNotification$13((Intent) obj);
                return lambda$showSatelliteSystemNotification$13;
            }
        }).orElseGet(new Supplier() { // from class: com.android.internal.telephony.satellite.SatelliteController$$ExternalSyntheticLambda2
            @Override // java.util.function.Supplier
            public final Object get() {
                Intent lambda$showSatelliteSystemNotification$14;
                lambda$showSatelliteSystemNotification$14 = SatelliteController.this.lambda$showSatelliteSystemNotification$14();
                return lambda$showSatelliteSystemNotification$14;
            }
        }), 67108864)).build());
        Intent intent = new Intent("android.settings.SATELLITE_SETTING");
        intent.putExtra("sub_id", i);
        visibility.addAction(new Notification.Action.Builder((Icon) null, this.mContext.getResources().getString(17041707), PendingIntent.getActivity(this.mContext, 0, intent, 67108864)).build());
        notificationManager.notifyAsUser("SatelliteController", 1, visibility.build(), UserHandle.ALL);
        this.mCarrierRoamingSatelliteControllerStats.reportCountOfSatelliteNotificationDisplayed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Optional lambda$showSatelliteSystemNotification$12(String str) {
        return Optional.ofNullable(this.mContext.getPackageManager().getLaunchIntentForPackage(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Intent lambda$showSatelliteSystemNotification$13(Intent intent) {
        intent.setAction("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.HOME");
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Intent lambda$showSatelliteSystemNotification$14() {
        ploge("showSatelliteSystemNotification: no default sms package name, Invoke default sms compose window instead");
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse("sms:"));
        return intent;
    }

    private void resetCarrierRoamingSatelliteModeParams() {
        if (this.mFeatureFlags.carrierEnabledSatelliteFlag()) {
            for (Phone phone : PhoneFactory.getPhones()) {
                resetCarrierRoamingSatelliteModeParams(phone.getSubId());
            }
        }
    }

    private void resetCarrierRoamingSatelliteModeParams(int i) {
        if (this.mFeatureFlags.carrierEnabledSatelliteFlag()) {
            synchronized (this.mSatelliteConnectedLock) {
                this.mLastSatelliteDisconnectedTimesMillis.put(i, null);
                this.mSatModeCapabilitiesForCarrierRoaming.remove(Integer.valueOf(i));
                this.mWasSatelliteConnectedViaCarrier.put(i, false);
            }
        }
    }

    @NonNull
    private PersistableBundle getPersistableBundle(int i) {
        PersistableBundle persistableBundle;
        synchronized (this.mCarrierConfigArrayLock) {
            try {
                persistableBundle = this.mCarrierConfigArray.get(i);
                if (persistableBundle == null) {
                    persistableBundle = getConfigForSubId(i);
                    this.mCarrierConfigArray.put(i, persistableBundle);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return persistableBundle;
    }

    private int calculateSessionDurationTimeSec() {
        return (int) ((((System.currentTimeMillis() - this.mSessionStartTimeStamp) - this.mSessionMetricsStats.getSessionInitializationProcessingTimeMillis()) - this.mSessionMetricsStats.getSessionTerminationProcessingTimeMillis()) / 1000);
    }

    private void notifyEnablementFailedToSatelliteSessionController() {
        SatelliteSessionController satelliteSessionController = this.mSatelliteSessionController;
        if (satelliteSessionController != null) {
            satelliteSessionController.onSatelliteEnablementFailed();
        } else {
            ploge("notifyEnablementFailedToSatelliteSessionController: mSatelliteSessionController is not initialized yet");
        }
    }

    private long getDemoPointingAlignedDurationMillisFromResources() {
        try {
            return this.mContext.getResources().getInteger(R.integer.config_lightSensorWarmupTime);
        } catch (Resources.NotFoundException e) {
            loge("getPointingAlignedDurationMillis: ex=" + e);
            return 15000L;
        }
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PACKAGE)
    public long getDemoPointingAlignedDurationMillis() {
        return this.mDemoPointingAlignedDurationMillis;
    }

    private long getDemoPointingNotAlignedDurationMillisFromResources() {
        try {
            return this.mContext.getResources().getInteger(R.integer.config_lockSoundVolumeDb);
        } catch (Resources.NotFoundException e) {
            loge("getPointingNotAlignedDurationMillis: ex=" + e);
            return SatelliteSessionController.DEFAULT_SATELLITE_STAY_AT_LISTENING_FROM_RECEIVING_MILLIS;
        }
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PACKAGE)
    public long getDemoPointingNotAlignedDurationMillis() {
        return this.mDemoPointingNotAlignedDurationMillis;
    }

    private boolean getWwanIsInService(ServiceState serviceState) {
        Iterator it = serviceState.getNetworkRegistrationInfoListForTransportType(1).iterator();
        while (it.hasNext()) {
            if (((NetworkRegistrationInfo) it.next()).isInService()) {
                logv("getWwanIsInService: return true");
                return true;
            }
        }
        logv("getWwanIsInService: return false");
        return false;
    }

    private static void logv(@NonNull String str) {
        Rlog.v("SatelliteController", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void logd(@NonNull String str) {
        Rlog.d("SatelliteController", str);
    }

    private static void loge(@NonNull String str) {
        Rlog.e("SatelliteController", str);
    }

    private boolean isSatellitePersistentLoggingEnabled(@NonNull Context context, @NonNull FeatureFlags featureFlags) {
        if (featureFlags.satellitePersistentLogging()) {
            return true;
        }
        try {
            return context.getResources().getBoolean(17891675);
        } catch (RuntimeException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void plogd(@NonNull String str) {
        Rlog.d("SatelliteController", str);
        PersistentLogger persistentLogger = this.mPersistentLogger;
        if (persistentLogger != null) {
            persistentLogger.debug("SatelliteController", str);
        }
    }

    private void plogw(@NonNull String str) {
        Rlog.w("SatelliteController", str);
        PersistentLogger persistentLogger = this.mPersistentLogger;
        if (persistentLogger != null) {
            persistentLogger.warn("SatelliteController", str);
        }
    }

    private void ploge(@NonNull String str) {
        Rlog.e("SatelliteController", str);
        PersistentLogger persistentLogger = this.mPersistentLogger;
        if (persistentLogger != null) {
            persistentLogger.error("SatelliteController", str);
        }
    }

    private void handlePersistentLoggingOnSessionStart(RequestSatelliteEnabledArgument requestSatelliteEnabledArgument) {
        if (this.mPersistentLogger != null && requestSatelliteEnabledArgument.isEmergency) {
            DropBoxManagerLoggerBackend.getInstance(this.mContext).setLoggingEnabled(true);
        }
    }

    private void handlePersistentLoggingOnSessionEnd(boolean z) {
        if (this.mPersistentLogger == null) {
            return;
        }
        DropBoxManagerLoggerBackend dropBoxManagerLoggerBackend = DropBoxManagerLoggerBackend.getInstance(this.mContext);
        if (z) {
            dropBoxManagerLoggerBackend.flushAsync();
        }
        dropBoxManagerLoggerBackend.setLoggingEnabled(false);
    }

    public void setLastEmergencyCallTime() {
        synchronized (this.mLock) {
            this.mLastEmergencyCallTime = getElapsedRealtime();
            plogd("mLastEmergencyCallTime=" + this.mLastEmergencyCallTime);
        }
    }

    public boolean isInEmergencyMode() {
        synchronized (this.mLock) {
            try {
                if (this.mLastEmergencyCallTime == 0) {
                    return false;
                }
                if (getElapsedRealtime() - this.mLastEmergencyCallTime > this.mSatelliteEmergencyModeDurationMillis) {
                    return false;
                }
                plogd("Satellite is in emergency mode");
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private long getSatelliteEmergencyModeDurationFromOverlayConfig(@NonNull Context context) {
        Integer num = 300;
        try {
            num = Integer.valueOf(context.getResources().getInteger(R.integer.leanback_setup_alpha_backward_in_content_duration));
        } catch (Resources.NotFoundException e) {
            ploge("getSatelliteEmergencyModeDurationFromOverlayConfig: got ex=" + e);
        }
        return TimeUnit.SECONDS.toMillis(num.intValue());
    }
}
