package com.android.internal.telephony.data;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.content.Intent;
import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.NetworkAgentConfig;
import android.net.NetworkCapabilities;
import android.net.NetworkProvider;
import android.net.NetworkRequest;
import android.net.NetworkScore;
import android.net.ProxyInfo;
import android.net.RouteInfo;
import android.net.TelephonyNetworkSpecifier;
import android.net.Uri;
import android.net.vcn.VcnManager;
import android.net.vcn.VcnNetworkPolicyResult;
import android.os.AsyncResult;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.telephony.AccessNetworkConstants;
import android.telephony.AnomalyReporter;
import android.telephony.DataFailCause;
import android.telephony.DataSpecificRegistrationInfo;
import android.telephony.LinkCapacityEstimate;
import android.telephony.NetworkRegistrationInfo;
import android.telephony.PcoData;
import android.telephony.PreciseDataConnectionState;
import android.telephony.ServiceState;
import android.telephony.SubscriptionPlan;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import android.telephony.data.ApnSetting;
import android.telephony.data.DataCallResponse;
import android.telephony.data.DataProfile;
import android.telephony.data.DataServiceCallback;
import android.telephony.data.NetworkSliceInfo;
import android.telephony.data.Qos;
import android.telephony.data.QosBearerSession;
import android.telephony.data.TrafficDescriptor;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.SparseArray;
import android.util.SparseIntArray;
import com.android.internal.telephony.AndroidUtilIndentingPrintWriter;
import com.android.internal.telephony.CommandsInterface;
import com.android.internal.telephony.IOplusCallManager;
import com.android.internal.telephony.IOplusDataManager;
import com.android.internal.telephony.IOplusServiceStateTracker;
import com.android.internal.telephony.IState;
import com.android.internal.telephony.LocalLog;
import com.android.internal.telephony.NetworkTypeController$$ExternalSyntheticLambda0;
import com.android.internal.telephony.OplusTelephonyFactory;
import com.android.internal.telephony.Phone;
import com.android.internal.telephony.PhoneConfigurationManager;
import com.android.internal.telephony.PhoneConstants;
import com.android.internal.telephony.PhoneFactory;
import com.android.internal.telephony.RIL;
import com.android.internal.telephony.State;
import com.android.internal.telephony.StateMachine;
import com.android.internal.telephony.data.AccessNetworksManager;
import com.android.internal.telephony.data.DataConfigManager;
import com.android.internal.telephony.data.DataEvaluation;
import com.android.internal.telephony.data.DataNetwork;
import com.android.internal.telephony.data.DataNetworkController;
import com.android.internal.telephony.data.DataRetryManager;
import com.android.internal.telephony.data.DataSettingsManager;
import com.android.internal.telephony.data.LinkBandwidthEstimator;
import com.android.internal.telephony.data.TelephonyNetworkAgent;
import com.android.internal.telephony.flags.FeatureFlags;
import com.android.internal.telephony.metrics.DataCallSessionStats;
import com.android.internal.telephony.metrics.DataNetworkValidationStats;
import com.android.internal.telephony.metrics.TelephonyMetrics;
import com.android.internal.telephony.util.LinkPropertiesUtils;
import com.android.internal.telephony.util.NetUtils;
import com.android.internal.telephony.util.NetworkCapabilitiesUtils;
import com.android.internal.util.ArrayUtils;
import com.android.internal.util.FunctionalUtils;
import com.android.telephony.Rlog;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.math.BigInteger;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class DataNetwork extends StateMachine {
    public static final int BANDWIDTH_SOURCE_BANDWIDTH_ESTIMATOR = 3;
    public static final int BANDWIDTH_SOURCE_CARRIER_CONFIG = 2;
    public static final int BANDWIDTH_SOURCE_MODEM = 1;
    public static final int BANDWIDTH_SOURCE_UNKNOWN = 0;
    private static final List<Integer> MUTABLE_CAPABILITIES = List.of((Object[]) new Integer[]{14, 16, 17, 18, 19, 20, 21, 24, 25, 28, 32, 11, 33});
    public static final int TEAR_DOWN_REASON_AIRPLANE_MODE_ON = 3;
    public static final int TEAR_DOWN_REASON_CDMA_EMERGENCY_CALLBACK_MODE = 22;
    public static final int TEAR_DOWN_REASON_CONCURRENT_VOICE_DATA_NOT_ALLOWED = 8;
    public static final int TEAR_DOWN_REASON_CONNECTIVITY_SERVICE_UNWANTED = 1;
    public static final int TEAR_DOWN_REASON_DATA_CONFIG_NOT_READY = 19;
    public static final int TEAR_DOWN_REASON_DATA_DISABLED = 4;
    public static final int TEAR_DOWN_REASON_DATA_LIMIT_REACHED = 31;
    public static final int TEAR_DOWN_REASON_DATA_NETWORK_TRANSPORT_NOT_ALLOWED = 32;
    public static final int TEAR_DOWN_REASON_DATA_PROFILE_INVALID = 25;
    public static final int TEAR_DOWN_REASON_DATA_PROFILE_NOT_PREFERRED = 26;
    public static final int TEAR_DOWN_REASON_DATA_SERVICE_NOT_READY = 10;
    public static final int TEAR_DOWN_REASON_DATA_STALL = 12;
    public static final int TEAR_DOWN_REASON_DATA_THROTTLED = 24;
    public static final int TEAR_DOWN_REASON_DEFAULT_DATA_UNSELECTED = 17;
    public static final int TEAR_DOWN_REASON_HANDOVER_FAILED = 13;
    public static final int TEAR_DOWN_REASON_HANDOVER_NOT_ALLOWED = 14;
    public static final int TEAR_DOWN_REASON_ILLEGAL_STATE = 28;
    public static final int TEAR_DOWN_REASON_NONE = 0;
    public static final int TEAR_DOWN_REASON_NOT_ALLOWED_BY_POLICY = 27;
    public static final int TEAR_DOWN_REASON_NOT_IN_SERVICE = 18;
    public static final int TEAR_DOWN_REASON_NO_LIVE_REQUEST = 5;
    public static final int TEAR_DOWN_REASON_NO_SUITABLE_DATA_PROFILE = 21;
    public static final int TEAR_DOWN_REASON_ONLY_ALLOWED_SINGLE_NETWORK = 29;
    public static final int TEAR_DOWN_REASON_PENDING_TEAR_DOWN_ALL = 20;
    public static final int TEAR_DOWN_REASON_POWER_OFF_BY_CARRIER = 11;
    public static final int TEAR_DOWN_REASON_PREFERRED_DATA_SWITCHED = 30;
    public static final int TEAR_DOWN_REASON_RAT_NOT_ALLOWED = 6;
    public static final int TEAR_DOWN_REASON_RETRY_SCHEDULED = 23;
    public static final int TEAR_DOWN_REASON_ROAMING_DISABLED = 7;
    public static final int TEAR_DOWN_REASON_SERVICE_OPTION_NOT_SUPPORTED = 9;
    public static final int TEAR_DOWN_REASON_SIM_REMOVAL = 2;
    public static final int TEAR_DOWN_REASON_VCN_REQUESTED = 15;
    public static final int TEAR_DOWN_REASON_VOPS_NOT_SUPPORTED = 16;

    @NonNull
    private final AccessNetworksManager mAccessNetworksManager;

    @Nullable
    private AccessNetworksManager.AccessNetworksManagerCallback mAccessNetworksManagerCallback;

    @NonNull
    private int[] mAdministratorUids;

    @NonNull
    private final DataNetworkController.NetworkRequestList mAttachedNetworkRequestList;

    @Nullable
    private TelephonyManager.CarrierPrivilegesCallback mCarrierPrivilegesCallback;
    private int mCarrierServicePackageUid;
    private final SparseIntArray mCid;
    private boolean mCongested;
    private final ConnectedState mConnectedState;
    private final ConnectingState mConnectingState;

    @NonNull
    private final DataEvaluation.DataAllowedReason mDataAllowedReason;

    @Nullable
    private DataCallResponse mDataCallResponse;

    @Nullable
    private DataCallResponse mDataCallResponseEx;
    private final DataCallSessionStats mDataCallSessionStats;

    @NonNull
    private final DataConfigManager mDataConfigManager;

    @Nullable
    private DataConfigManager.DataConfigManagerCallback mDataConfigManagerCallback;

    @NonNull
    private final DataNetworkCallback mDataNetworkCallback;

    @NonNull
    private final DataNetworkController mDataNetworkController;

    @NonNull
    private final DataNetworkController.DataNetworkControllerCallback mDataNetworkControllerCallback;
    private IOplusDataNetworkController mDataNetworkControllerImpl;

    @NonNull
    private final DataNetworkValidationStats mDataNetworkValidationStats;

    @NonNull
    private DataProfile mDataProfile;

    @NonNull
    private final SparseArray<DataServiceManager> mDataServiceManagers;

    @NonNull
    private DataSettingsManager.DataSettingsManagerCallback mDataSettingsManagerCallback;

    @Nullable
    private Qos mDefaultQos;
    private final DefaultState mDefaultState;
    private final DisconnectedState mDisconnectedState;
    private final DisconnectingState mDisconnectingState;
    private DataNetworkWrapper mDnWrapper;
    private boolean mEverConnected;
    private int mFailCause;

    @NonNull
    private final FeatureFlags mFlags;

    @Nullable
    private DataProfile mHandoverDataProfile;
    private final HandoverState mHandoverState;
    private int mInitialNetworkAgentId;
    private boolean mInvokedDataDeactivation;
    private final boolean mIsSatellite;

    @Nullable
    private KeepaliveTracker mKeepaliveTracker;
    private int mLastKnownDataNetworkType;
    private boolean mLastKnownRoamingState;

    @Nullable
    private LinkBandwidthEstimator.LinkBandwidthEstimatorCallback mLinkBandwidthEstimatorCallback;

    @NonNull
    private LinkProperties mLinkProperties;
    private int mLinkStatus;
    private final LocalLog mLocalLog;
    private String mLogTag;

    @NonNull
    private TelephonyNetworkAgent mNetworkAgent;

    @NonNull
    private NetworkBandwidth mNetworkBandwidth;

    @NonNull
    private NetworkCapabilities mNetworkCapabilities;

    @NonNull
    private NetworkScore mNetworkScore;

    @Nullable
    private NetworkSliceInfo mNetworkSliceInfo;

    @Nullable
    private Consumer<Integer> mNetworkValidationResultCodeCallback;
    private int mNetworkValidationStatus;
    private IOplusDataNetwork mOplusDataNetwork;

    @NonNull
    private final Map<Integer, Map<Integer, PcoData>> mPcoData;
    private int mPduSessionId;

    @NonNull
    private final Phone mPhone;

    @Nullable
    private PreciseDataConnectionState mPreciseDataConnectionState;

    @NonNull
    private final List<QosBearerSession> mQosBearerSessions;

    @Nullable
    private QosCallbackTracker mQosCallbackTracker;
    private long mRetryDelayMillis;

    @NonNull
    private final CommandsInterface mRil;
    private final int mSubId;
    private boolean mSuspended;

    @NonNull
    private String mTcpBufferSizes;

    @TearDownReason
    private int mTearDownReason;

    @NonNull
    private TelephonyDisplayInfo mTelephonyDisplayInfo;
    private boolean mTempNotMetered;
    private boolean mTempNotMeteredSupported;

    @NonNull
    private final List<TrafficDescriptor> mTrafficDescriptors;
    private int mTransport;

    @Nullable
    private final VcnManager mVcnManager;

    @Nullable
    private VcnManager.VcnNetworkPolicyChangeListener mVcnPolicyChangeListener;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public @interface BandwidthEstimationSource {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public @interface TearDownReason {
    }

    @Override // com.android.internal.telephony.StateMachine
    protected void logv(@NonNull String str) {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static class NetworkBandwidth {
        public final int downlinkBandwidthKbps;
        public final int uplinkBandwidthKbps;

        public NetworkBandwidth(int i, int i2) {
            this.downlinkBandwidthKbps = i;
            this.uplinkBandwidthKbps = i2;
        }

        public String toString() {
            return String.format("NetworkBandwidth=[downlink=%d, uplink=%d]", Integer.valueOf(this.downlinkBandwidthKbps), Integer.valueOf(this.uplinkBandwidthKbps));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static abstract class DataNetworkCallback extends DataCallback {
        public abstract void onAttachFailed(@NonNull DataNetwork dataNetwork, @NonNull DataNetworkController.NetworkRequestList networkRequestList);

        public abstract void onConnected(@NonNull DataNetwork dataNetwork);

        public abstract void onDisconnected(@NonNull DataNetwork dataNetwork, int i, @TearDownReason int i2);

        public abstract void onHandoverFailed(@NonNull DataNetwork dataNetwork, int i, long j, int i2);

        public abstract void onHandoverSucceeded(@NonNull DataNetwork dataNetwork);

        public abstract void onLinkStatusChanged(@NonNull DataNetwork dataNetwork, int i);

        public abstract void onNetworkCapabilitiesChanged(@NonNull DataNetwork dataNetwork);

        public abstract void onPcoDataChanged(@NonNull DataNetwork dataNetwork);

        public abstract void onQosSessionsChanged(@NonNull List<QosBearerSession> list);

        public abstract void onRetryUnsatisfiedNetworkRequest(@NonNull TelephonyNetworkRequest telephonyNetworkRequest);

        public abstract void onSetupDataFailed(@NonNull DataNetwork dataNetwork, @NonNull DataNetworkController.NetworkRequestList networkRequestList, int i, long j);

        public abstract void onSuspendedStateChanged(@NonNull DataNetwork dataNetwork, boolean z);

        public abstract void onTrackNetworkUnwanted(@NonNull DataNetwork dataNetwork);

        public abstract void onValidationStatusChanged(@NonNull DataNetwork dataNetwork, int i, @Nullable Uri uri);

        public DataNetworkCallback(@NonNull Executor executor) {
            super(executor);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DataNetwork(@NonNull Phone phone, FeatureFlags featureFlags, @NonNull Looper looper, @NonNull SparseArray<DataServiceManager> sparseArray, @NonNull DataProfile dataProfile, @NonNull DataNetworkController.NetworkRequestList networkRequestList, int i, @NonNull DataEvaluation.DataAllowedReason dataAllowedReason, @NonNull DataNetworkCallback dataNetworkCallback) {
        super("DataNetwork", looper);
        this.mDefaultState = new DefaultState();
        this.mConnectingState = new ConnectingState();
        this.mConnectedState = new ConnectedState();
        this.mHandoverState = new HandoverState();
        this.mDisconnectingState = new DisconnectingState();
        this.mDisconnectedState = new DisconnectedState();
        this.mInvokedDataDeactivation = false;
        this.mEverConnected = false;
        this.mLocalLog = new LocalLog(128);
        this.mCid = new SparseIntArray(2);
        this.mPduSessionId = 0;
        ArrayList arrayList = new ArrayList();
        this.mTrafficDescriptors = arrayList;
        this.mLinkStatus = -1;
        this.mNetworkBandwidth = new NetworkBandwidth(14, 14);
        this.mTempNotMeteredSupported = false;
        this.mTempNotMetered = false;
        this.mCongested = false;
        this.mAttachedNetworkRequestList = new DataNetworkController.NetworkRequestList();
        this.mDataCallResponse = null;
        this.mDataCallResponseEx = null;
        this.mFailCause = 0;
        this.mTearDownReason = 0;
        this.mRetryDelayMillis = -1L;
        this.mSuspended = false;
        this.mPcoData = new ArrayMap();
        this.mQosBearerSessions = new ArrayList();
        this.mAdministratorUids = new int[0];
        this.mCarrierServicePackageUid = -1;
        this.mNetworkValidationStatus = 0;
        this.mDnWrapper = new DataNetworkWrapper();
        this.mOplusDataNetwork = (IOplusDataNetwork) OplusTelephonyFactory.getInstance().getFeature(IOplusDataNetwork.DEFAULT, this, phone, looper);
        initializeStateMachine();
        this.mPhone = phone;
        this.mFlags = featureFlags;
        this.mSubId = phone.getSubId();
        this.mRil = phone.mCi;
        this.mLinkProperties = new LinkProperties();
        this.mDataServiceManagers = sparseArray;
        AccessNetworksManager accessNetworksManager = phone.getAccessNetworksManager();
        this.mAccessNetworksManager = accessNetworksManager;
        this.mVcnManager = (VcnManager) phone.getContext().getSystemService(VcnManager.class);
        DataNetworkController dataNetworkController = phone.getDataNetworkController();
        this.mDataNetworkController = dataNetworkController;
        Handler handler = getHandler();
        Objects.requireNonNull(handler);
        DataNetworkController.DataNetworkControllerCallback dataNetworkControllerCallback = new DataNetworkController.DataNetworkControllerCallback(new NetworkTypeController$$ExternalSyntheticLambda0(handler)) { // from class: com.android.internal.telephony.data.DataNetwork.1
            @Override // com.android.internal.telephony.data.DataNetworkController.DataNetworkControllerCallback
            public void onSubscriptionPlanOverride() {
                DataNetwork.this.sendMessage(16);
            }
        };
        this.mDataNetworkControllerCallback = dataNetworkControllerCallback;
        dataNetworkController.registerDataNetworkControllerCallback(dataNetworkControllerCallback);
        this.mDataConfigManager = dataNetworkController.getDataConfigManager();
        this.mDataCallSessionStats = new DataCallSessionStats(phone);
        this.mDataNetworkValidationStats = new DataNetworkValidationStats(phone);
        this.mDataNetworkCallback = dataNetworkCallback;
        this.mDataProfile = dataProfile;
        if (dataProfile.getTrafficDescriptor() != null) {
            arrayList.add(dataProfile.getTrafficDescriptor());
        }
        this.mTransport = i;
        this.mLastKnownDataNetworkType = getDataNetworkType();
        this.mLastKnownRoamingState = phone.getServiceState().getDataRoamingFromRegistration();
        this.mIsSatellite = phone.getServiceState().isUsingNonTerrestrialNetwork() && i == 1;
        this.mDataAllowedReason = dataAllowedReason;
        dataProfile.setLastSetupTimestamp(SystemClock.elapsedRealtime());
        for (int i2 : accessNetworksManager.getAvailableTransports()) {
            this.mCid.put(i2, -1);
        }
        TelephonyDisplayInfo telephonyDisplayInfo = this.mPhone.getDisplayInfoController().getTelephonyDisplayInfo();
        this.mTelephonyDisplayInfo = telephonyDisplayInfo;
        this.mTcpBufferSizes = this.mDataConfigManager.getTcpConfigString(telephonyDisplayInfo);
        this.mAttachedNetworkRequestList.addAll(networkRequestList);
        updateNetworkCapabilities();
        ListIterator<TelephonyNetworkRequest> listIterator = this.mAttachedNetworkRequestList.listIterator();
        while (listIterator.hasNext()) {
            TelephonyNetworkRequest next = listIterator.next();
            if (next.canBeSatisfiedBy(this.mNetworkCapabilities)) {
                next.setAttachedNetwork(this);
                next.setState(1);
            } else {
                listIterator.remove();
            }
        }
        this.mNetworkBandwidth = this.mDataConfigManager.getBandwidthForNetworkType(this.mTelephonyDisplayInfo);
        OplusTelephonyFactory.getInstance();
        this.mDataNetworkControllerImpl = (IOplusDataNetworkController) OplusTelephonyFactory.getFeatureFromCache(this.mPhone.getPhoneId(), IOplusDataNetworkController.DEFAULT);
    }

    private void initializeStateMachine() {
        addState(this.mDefaultState);
        addState(this.mConnectingState, this.mDefaultState);
        addState(this.mConnectedState, this.mDefaultState);
        addState(this.mHandoverState, this.mDefaultState);
        addState(this.mDisconnectingState, this.mDefaultState);
        addState(this.mDisconnectedState, this.mDefaultState);
        setInitialState(this.mConnectingState);
        start();
    }

    private boolean shouldSkip464Xlat() {
        if (this.mDataProfile.getApnSetting() != null) {
            int skip464Xlat = this.mDataProfile.getApnSetting().getSkip464Xlat();
            if (skip464Xlat == 0) {
                return false;
            }
            if (skip464Xlat == 1) {
                return true;
            }
        }
        NetworkCapabilities networkCapabilities = getNetworkCapabilities();
        return networkCapabilities.hasCapability(4) && !networkCapabilities.hasCapability(12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public TelephonyNetworkAgent createNetworkAgent() {
        NetworkAgentConfig.Builder builder = new NetworkAgentConfig.Builder();
        builder.setLegacyType(0);
        builder.setLegacyTypeName("MOBILE");
        int dataNetworkType = getDataNetworkType();
        builder.setLegacySubType(dataNetworkType);
        builder.setLegacySubTypeName(TelephonyManager.getNetworkTypeName(dataNetworkType));
        if (this.mDataProfile.getApnSetting() != null) {
            builder.setLegacyExtraInfo(this.mDataProfile.getApnSetting().getApnName());
        }
        if (this.mPhone.getCarrierSignalAgent().hasRegisteredReceivers("android.telephony.action.CARRIER_SIGNAL_REDIRECTED")) {
            builder.setProvisioningNotificationEnabled(false);
        }
        String subscriberId = this.mPhone.getSubscriberId();
        if (!TextUtils.isEmpty(subscriberId)) {
            builder.setSubscriberId(subscriberId);
        }
        if (shouldSkip464Xlat()) {
            builder.setNat64DetectionEnabled(false);
        }
        TelephonyNetworkFactory networkFactory = PhoneFactory.getNetworkFactory(this.mPhone.getPhoneId());
        NetworkProvider provider = networkFactory == null ? null : networkFactory.getProvider();
        this.mNetworkScore = new NetworkScore.Builder().setKeepConnectedReason(isHandoverInProgress() ? 1 : 0).build();
        Phone phone = this.mPhone;
        Looper looper = getHandler().getLooper();
        NetworkScore networkScore = this.mNetworkScore;
        NetworkAgentConfig build = builder.build();
        Handler handler = getHandler();
        Objects.requireNonNull(handler);
        return new TelephonyNetworkAgent(phone, looper, this, networkScore, build, provider, new AnonymousClass2(new NetworkTypeController$$ExternalSyntheticLambda0(handler)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.android.internal.telephony.data.DataNetwork$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class AnonymousClass2 extends TelephonyNetworkAgent.TelephonyNetworkAgentCallback {
        AnonymousClass2(Executor executor) {
            super(executor);
        }

        @Override // com.android.internal.telephony.data.TelephonyNetworkAgent.TelephonyNetworkAgentCallback
        public void onValidationStatus(final int i, @Nullable final Uri uri) {
            if (DataNetwork.this.mDataProfile.getApnSetting() != null && DataNetwork.this.mOplusDataNetwork.skipDataStallAlarm(DataNetwork.this.mDataProfile.getApnSetting().getApnName())) {
                DataNetwork.this.log("configured skip data stall.");
            } else {
                DataNetwork.this.mDataNetworkCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataNetwork$2$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        DataNetwork.AnonymousClass2.this.lambda$onValidationStatus$0(i, uri);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onValidationStatus$0(int i, Uri uri) {
            DataNetwork.this.mDataNetworkCallback.onValidationStatusChanged(DataNetwork.this, i, uri);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public final class DefaultState extends State {
        private DefaultState() {
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public void enter() {
            DataNetwork.this.logv("Registering all events.");
            DataNetwork dataNetwork = DataNetwork.this;
            Handler handler = dataNetwork.getHandler();
            Objects.requireNonNull(handler);
            dataNetwork.mDataConfigManagerCallback = new DataConfigManager.DataConfigManagerCallback(new NetworkTypeController$$ExternalSyntheticLambda0(handler)) { // from class: com.android.internal.telephony.data.DataNetwork.DefaultState.1
                @Override // com.android.internal.telephony.data.DataConfigManager.DataConfigManagerCallback
                public void onCarrierConfigChanged() {
                    DataNetwork.this.sendMessage(1);
                }
            };
            DataNetwork.this.mRil.registerForPcoData(DataNetwork.this.getHandler(), 17, null);
            DataNetwork.this.mDataConfigManager.registerCallback(DataNetwork.this.mDataConfigManagerCallback);
            DataNetwork dataNetwork2 = DataNetwork.this;
            Handler handler2 = dataNetwork2.getHandler();
            Objects.requireNonNull(handler2);
            dataNetwork2.mDataSettingsManagerCallback = new DataSettingsManager.DataSettingsManagerCallback(new NetworkTypeController$$ExternalSyntheticLambda0(handler2)) { // from class: com.android.internal.telephony.data.DataNetwork.DefaultState.2
                @Override // com.android.internal.telephony.data.DataSettingsManager.DataSettingsManagerCallback
                public void onDataEnabledChanged(boolean z, int i, @NonNull String str) {
                    if (z) {
                        DataNetwork.this.log("Data enabled. update network capabilities.");
                        DataNetwork.this.updateNetworkCapabilities();
                    }
                }

                @Override // com.android.internal.telephony.data.DataSettingsManager.DataSettingsManagerCallback
                public void onDataRoamingEnabledChanged(boolean z) {
                    if (z) {
                        DataNetwork.this.log("Data roaming enabled. update network capabilities.");
                        DataNetwork.this.updateNetworkCapabilities();
                    }
                }
            };
            DataNetwork.this.mDataNetworkController.getDataSettingsManager().registerCallback(DataNetwork.this.mDataSettingsManagerCallback);
            DataNetwork.this.mPhone.getDisplayInfoController().registerForTelephonyDisplayInfoChanged(DataNetwork.this.getHandler(), 13, null);
            DataNetwork.this.mPhone.getServiceStateTracker().registerForServiceStateChanged(DataNetwork.this.getHandler(), 9, null);
            for (int i : DataNetwork.this.mAccessNetworksManager.getAvailableTransports()) {
                ((DataServiceManager) DataNetwork.this.mDataServiceManagers.get(i)).registerForDataCallListChanged(DataNetwork.this.getHandler(), 8);
            }
            DataNetwork.this.mCarrierPrivilegesCallback = new TelephonyManager.CarrierPrivilegesCallback() { // from class: com.android.internal.telephony.data.DataNetwork$DefaultState$$ExternalSyntheticLambda0
                public final void onCarrierPrivilegesChanged(Set set, Set set2) {
                    DataNetwork.DefaultState.this.lambda$enter$1(set, set2);
                }
            };
            TelephonyManager telephonyManager = (TelephonyManager) DataNetwork.this.mPhone.getContext().getSystemService(TelephonyManager.class);
            if (telephonyManager != null) {
                int phoneId = DataNetwork.this.mPhone.getPhoneId();
                Handler handler3 = DataNetwork.this.getHandler();
                Objects.requireNonNull(handler3);
                telephonyManager.registerCarrierPrivilegesCallback(phoneId, new NetworkTypeController$$ExternalSyntheticLambda0(handler3), DataNetwork.this.mCarrierPrivilegesCallback);
            }
            DataNetwork.this.mPhone.getServiceStateTracker().registerForCssIndicatorChanged(DataNetwork.this.getHandler(), 24, null);
            if (DataNetwork.this.mPhone.getCallTracker() != null) {
                DataNetwork.this.mPhone.getCallTracker().registerForVoiceCallStarted(DataNetwork.this.getHandler(), 22, null);
                DataNetwork.this.mPhone.getCallTracker().registerForVoiceCallEnded(DataNetwork.this.getHandler(), 23, null);
            }
            if (DataNetwork.this.mPhone.getImsPhone() != null && DataNetwork.this.mPhone.getImsPhone().getCallTracker() != null) {
                DataNetwork.this.mPhone.getImsPhone().getCallTracker().registerForVoiceCallStarted(DataNetwork.this.getHandler(), 22, null);
                DataNetwork.this.mPhone.getImsPhone().getCallTracker().registerForVoiceCallEnded(DataNetwork.this.getHandler(), 23, null);
            }
            DataNetwork.this.mOplusDataNetwork.enterState(0);
            if (DataNetwork.this.mFlags.forceIwlanMms() && DataNetwork.this.mDataConfigManager.isForceIwlanMmsFeatureEnabled() && DataNetwork.this.mDataProfile.canSatisfy(0)) {
                DataNetwork dataNetwork3 = DataNetwork.this;
                Handler handler4 = dataNetwork3.getHandler();
                Objects.requireNonNull(handler4);
                dataNetwork3.mAccessNetworksManagerCallback = new AccessNetworksManager.AccessNetworksManagerCallback(new NetworkTypeController$$ExternalSyntheticLambda0(handler4)) { // from class: com.android.internal.telephony.data.DataNetwork.DefaultState.3
                    @Override // com.android.internal.telephony.data.AccessNetworksManager.AccessNetworksManagerCallback
                    public void onPreferredTransportChanged(int i2, boolean z) {
                        if (i2 == 0) {
                            DataNetwork.this.log("MMS preference changed.");
                            DataNetwork.this.updateNetworkCapabilities();
                        }
                    }
                };
                DataNetwork.this.mAccessNetworksManager.registerCallback(DataNetwork.this.mAccessNetworksManagerCallback);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$enter$1(Set set, Set set2) {
            DataNetwork.this.log("onCarrierPrivilegesChanged, Uids=" + set2);
            Message obtainMessage = DataNetwork.this.obtainMessage(18);
            AsyncResult.forMessage(obtainMessage, set2.stream().mapToInt(new ToIntFunction() { // from class: com.android.internal.telephony.data.DataNetwork$DefaultState$$ExternalSyntheticLambda1
                @Override // java.util.function.ToIntFunction
                public final int applyAsInt(Object obj) {
                    int intValue;
                    intValue = ((Integer) obj).intValue();
                    return intValue;
                }
            }).toArray(), (Throwable) null);
            DataNetwork.this.sendMessage(obtainMessage);
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public void exit() {
            DataNetwork.this.logv("Unregistering all events.");
            if (DataNetwork.this.mFlags.forceIwlanMms() && DataNetwork.this.mAccessNetworksManagerCallback != null && DataNetwork.this.mDataConfigManager.isForceIwlanMmsFeatureEnabled()) {
                DataNetwork.this.mAccessNetworksManager.unregisterCallback(DataNetwork.this.mAccessNetworksManagerCallback);
            }
            if (DataNetwork.this.mPhone.getImsPhone() != null && DataNetwork.this.mPhone.getImsPhone().getCallTracker() != null) {
                DataNetwork.this.mPhone.getImsPhone().getCallTracker().unregisterForVoiceCallStarted(DataNetwork.this.getHandler());
                DataNetwork.this.mPhone.getImsPhone().getCallTracker().unregisterForVoiceCallEnded(DataNetwork.this.getHandler());
            }
            if (DataNetwork.this.mPhone.getCallTracker() != null) {
                DataNetwork.this.mPhone.getCallTracker().unregisterForVoiceCallStarted(DataNetwork.this.getHandler());
                DataNetwork.this.mPhone.getCallTracker().unregisterForVoiceCallEnded(DataNetwork.this.getHandler());
            }
            DataNetwork.this.mPhone.getServiceStateTracker().unregisterForCssIndicatorChanged(DataNetwork.this.getHandler());
            TelephonyManager telephonyManager = (TelephonyManager) DataNetwork.this.mPhone.getContext().getSystemService(TelephonyManager.class);
            if (telephonyManager != null && DataNetwork.this.mCarrierPrivilegesCallback != null) {
                telephonyManager.unregisterCarrierPrivilegesCallback(DataNetwork.this.mCarrierPrivilegesCallback);
            }
            for (int i : DataNetwork.this.mAccessNetworksManager.getAvailableTransports()) {
                ((DataServiceManager) DataNetwork.this.mDataServiceManagers.get(i)).unregisterForDataCallListChanged(DataNetwork.this.getHandler());
            }
            DataNetwork.this.mPhone.getServiceStateTracker().unregisterForServiceStateChanged(DataNetwork.this.getHandler());
            DataNetwork.this.mPhone.getDisplayInfoController().unregisterForTelephonyDisplayInfoChanged(DataNetwork.this.getHandler());
            DataNetwork.this.mDataNetworkController.getDataSettingsManager().unregisterCallback(DataNetwork.this.mDataSettingsManagerCallback);
            DataNetwork.this.mRil.unregisterForPcoData(DataNetwork.this.getHandler());
            DataNetwork.this.mDataConfigManager.unregisterCallback(DataNetwork.this.mDataConfigManagerCallback);
            DataNetwork.this.mOplusDataNetwork.exitState(0);
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public boolean processMessage(Message message) {
            switch (message.what) {
                case 1:
                    DataNetwork.this.onCarrierConfigUpdated();
                    return true;
                case 2:
                    DataNetwork.this.onAttachNetworkRequests((DataNetworkController.NetworkRequestList) message.obj);
                    DataNetwork dataNetwork = DataNetwork.this;
                    dataNetwork.updateNetworkScore(dataNetwork.isHandoverInProgress());
                    return true;
                case 3:
                    DataNetwork.this.onDetachNetworkRequest((TelephonyNetworkRequest) message.obj, message.arg1 != 0);
                    DataNetwork dataNetwork2 = DataNetwork.this;
                    dataNetwork2.updateNetworkScore(dataNetwork2.isHandoverInProgress());
                    return true;
                case 4:
                    DataNetwork.this.mFailCause = 65537;
                    DataNetwork.this.loge(DataNetwork.eventToString(message.what) + ": transition to disconnected state");
                    DataNetwork dataNetwork3 = DataNetwork.this;
                    dataNetwork3.transitionTo(dataNetwork3.mDisconnectedState);
                    return true;
                case 5:
                case 6:
                case 14:
                case 15:
                case 16:
                case 19:
                default:
                    DataNetwork.this.loge("Unhandled event " + DataNetwork.eventToString(message.what));
                    return true;
                case 7:
                case 11:
                case 12:
                case 13:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                    DataNetwork.this.log("Ignored " + DataNetwork.eventToString(message.what));
                    return true;
                case 8:
                    AsyncResult asyncResult = (AsyncResult) message.obj;
                    DataNetwork.this.onDataStateChanged(((Integer) asyncResult.userObj).intValue(), (List) asyncResult.result);
                    return true;
                case 9:
                    int dataNetworkType = DataNetwork.this.getDataNetworkType();
                    DataNetwork.this.mDataCallSessionStats.onDrsOrRatChanged(dataNetworkType);
                    if (dataNetworkType != 0) {
                        DataNetwork.this.mLastKnownDataNetworkType = dataNetworkType;
                    }
                    NetworkRegistrationInfo networkRegistrationInfo = DataNetwork.this.mPhone.getServiceState().getNetworkRegistrationInfo(2, 1);
                    if (networkRegistrationInfo != null && networkRegistrationInfo.isInService()) {
                        DataNetwork.this.mLastKnownRoamingState = networkRegistrationInfo.getNetworkRegistrationState() == 5;
                    }
                    DataNetwork.this.updateSuspendState();
                    DataNetwork.this.updateNetworkCapabilities();
                    return true;
                case 10:
                    Iterator<TelephonyNetworkRequest> it = DataNetwork.this.mAttachedNetworkRequestList.iterator();
                    while (it.hasNext()) {
                        TelephonyNetworkRequest next = it.next();
                        next.setState(0);
                        next.setAttachedNetwork(null);
                    }
                    DataNetwork.this.log("All network requests detached.");
                    DataNetwork.this.mAttachedNetworkRequestList.clear();
                    return true;
                case 17:
                    DataNetwork.this.onPcoDataReceived((PcoData) ((AsyncResult) message.obj).result);
                    return true;
                case 18:
                    int[] iArr = (int[]) ((AsyncResult) message.obj).result;
                    DataNetwork.this.mAdministratorUids = Arrays.copyOf(iArr, iArr.length);
                    DataNetwork.this.updateNetworkCapabilities();
                    return true;
                case 25:
                case 26:
                    Object obj = message.obj;
                    if (obj != null) {
                        ((DataRetryManager.DataHandoverRetryEntry) obj).setState(4);
                    }
                    DataNetwork.this.log("Ignore handover to " + AccessNetworkConstants.transportTypeToString(message.arg1) + " request.");
                    return true;
                case 27:
                    DataNetwork.this.removeMessages(12);
                    DataNetwork.this.log("Notified handover cancelled.");
                    return true;
                case 28:
                    DataNetwork.this.handleErrorDataNetworkValidationRequest((Consumer) message.obj);
                    return true;
                case 29:
                    DataNetwork.this.handleDataNetworkValidationRequestResultCode(message.arg1);
                    return true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public final class ConnectingState extends State {
        private int mRegStateWhenSetup;

        private ConnectingState() {
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public void enter() {
            DataNetwork.this.sendMessageDelayed(20, r0.mDataConfigManager.getAnomalyNetworkConnectingTimeoutMs());
            DataNetwork dataNetwork = DataNetwork.this;
            dataNetwork.mNetworkAgent = dataNetwork.createNetworkAgent();
            DataNetwork dataNetwork2 = DataNetwork.this;
            dataNetwork2.mInitialNetworkAgentId = dataNetwork2.mNetworkAgent.getId();
            DataNetwork dataNetwork3 = DataNetwork.this;
            StringBuilder sb = new StringBuilder();
            sb.append("DN-");
            sb.append(DataNetwork.this.mInitialNetworkAgentId);
            sb.append("-");
            sb.append(DataNetwork.this.mTransport == 1 ? "C" : "I");
            dataNetwork3.mLogTag = sb.toString();
            DataNetwork.this.mOplusDataNetwork.updateLogTag(DataNetwork.this.mLogTag);
            DataNetwork dataNetwork4 = DataNetwork.this;
            dataNetwork4.mCarrierServicePackageUid = dataNetwork4.mPhone.getCarrierPrivilegesTracker().getCarrierServicePackageUid();
            DataNetwork.this.notifyPreciseDataConnectionState();
            if (DataNetwork.this.mTransport == 2) {
                DataNetwork.this.allocatePduSessionId();
            } else {
                setupData();
                DataNetwork.this.mOplusDataNetwork.enterState(1);
            }
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public void exit() {
            DataNetwork.this.removeMessages(20);
            DataNetwork.this.mOplusDataNetwork.exitState(1);
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public boolean processMessage(Message message) {
            DataNetwork.this.logv("event=" + DataNetwork.eventToString(message.what));
            int i = message.what;
            if (i == 5) {
                AsyncResult asyncResult = (AsyncResult) message.obj;
                if (asyncResult.exception == null) {
                    DataNetwork.this.mPduSessionId = ((Integer) asyncResult.result).intValue();
                    DataNetwork.this.log("Set PDU session id to " + DataNetwork.this.mPduSessionId);
                } else {
                    DataNetwork.this.loge("Failed to allocate PDU session id. e=" + asyncResult.exception);
                }
                if (!DataNetwork.this.mAttachedNetworkRequestList.isEmpty()) {
                    setupData();
                    return true;
                }
                DataNetwork.this.mRetryDelayMillis = -1L;
                if (!DataNetwork.this.mFlags.keepEmptyRequestsNetwork()) {
                    DataNetwork.this.mFailCause = 65547;
                }
                DataNetwork dataNetwork = DataNetwork.this;
                dataNetwork.transitionTo(dataNetwork.mDisconnectedState);
                return true;
            }
            if (i == 6) {
                onSetupResponse(message.arg1, (DataCallResponse) message.getData().getParcelable("data_call_response"));
                return true;
            }
            if (i != 7 && i != 25) {
                if (i != 100) {
                    switch (i) {
                        case 19:
                            DataNetwork.this.onDeactivateResponse(message.arg1);
                            return true;
                        case 20:
                            DataNetwork.this.reportAnomaly("Data network stuck in connecting state for " + TimeUnit.MILLISECONDS.toSeconds(DataNetwork.this.mDataConfigManager.getAnomalyNetworkConnectingTimeoutMs()) + " seconds.", "58c56403-7ea7-4e56-a0c7-e467114d09b8");
                            DataNetwork.this.mRetryDelayMillis = -1L;
                            DataNetwork.this.mFailCause = 65547;
                            if (message.arg1 == 88) {
                                DataNetwork.this.mRetryDelayMillis = 0L;
                            }
                            DataNetwork dataNetwork2 = DataNetwork.this;
                            dataNetwork2.transitionTo(dataNetwork2.mDisconnectedState);
                            return true;
                        case 21:
                            break;
                        default:
                            return false;
                    }
                } else {
                    setupData();
                    return true;
                }
            }
            DataNetwork.this.log("Defer message " + DataNetwork.eventToString(message.what));
            DataNetwork.this.deferMessage(message);
            return true;
        }

        private void setupData() {
            int dataNetworkType = DataNetwork.this.getDataNetworkType();
            IOplusDataManager iOplusDataManager = (IOplusDataManager) OplusTelephonyFactory.getInstance().getFeature(IOplusDataManager.DEFAULT, new Object[0]);
            boolean z = true;
            if (iOplusDataManager != null) {
                iOplusDataManager.sendDataEventBroadcastUst(1, 0, null);
            }
            NetworkRegistrationInfo networkRegistrationInfo = DataNetwork.this.getNetworkRegistrationInfo();
            this.mRegStateWhenSetup = networkRegistrationInfo != null ? networkRegistrationInfo.getNetworkRegistrationState() : 4;
            boolean dataRoamingFromRegistration = DataNetwork.this.mPhone.getServiceState().getDataRoamingFromRegistration();
            boolean z2 = DataNetwork.this.mPhone.getDataRoamingEnabled() || (dataRoamingFromRegistration && (!DataNetwork.this.mPhone.getServiceState().getDataRoaming() || DataNetwork.this.mNetworkCapabilities.hasCapability(11)));
            DataNetwork.this.log("setupData() allowRoaming = " + z2 + ", NET_CAPABILITY_NOT_METERED = " + DataNetwork.this.mNetworkCapabilities.hasCapability(11));
            TrafficDescriptor trafficDescriptor = DataNetwork.this.mDataProfile.getTrafficDescriptor();
            if (trafficDescriptor != null && TextUtils.isEmpty(trafficDescriptor.getDataNetworkName()) && (!TextUtils.isEmpty(trafficDescriptor.getDataNetworkName()) || trafficDescriptor.getOsAppId() != null)) {
                z = false;
            }
            int networkTypeToAccessNetworkType = DataUtils.networkTypeToAccessNetworkType(dataNetworkType);
            boolean z3 = z2;
            ((DataServiceManager) DataNetwork.this.mDataServiceManagers.get(DataNetwork.this.mTransport)).setupDataCall(networkTypeToAccessNetworkType, DataNetwork.this.mOplusDataNetwork.replaceDataProfileIfNeeded(DataNetwork.this.mDataProfile, DataNetwork.this.mDataNetworkController.getProfileID(DataNetwork.this.getApnTypeNetworkCapability())), dataRoamingFromRegistration, z2, 1, null, DataNetwork.this.mPduSessionId, null, trafficDescriptor, z, DataNetwork.this.obtainMessage(6));
            DataNetwork.this.mDataCallSessionStats.onSetupDataCall(DataNetwork.this.mDataProfile.getApnSetting() != null ? DataNetwork.this.mDataProfile.getApnSetting().getApnTypeBitmask() : 0, DataNetwork.this.isSatellite());
            DataNetwork.this.logl("setupData: accessNetwork=" + AccessNetworkConstants.AccessNetworkType.toString(networkTypeToAccessNetworkType) + ", " + DataNetwork.this.mDataProfile + ", isModemRoaming=" + dataRoamingFromRegistration + ", allowRoaming=" + z3 + ", PDU session id=" + DataNetwork.this.mPduSessionId + ", matchAllRuleAllowed=" + z);
            TelephonyMetrics.getInstance().writeSetupDataCall(DataNetwork.this.mPhone.getPhoneId(), ServiceState.networkTypeToRilRadioTechnology(dataNetworkType), DataNetwork.this.mDataProfile.getProfileId(), DataNetwork.this.mDataProfile.getApn(), DataNetwork.this.mDataProfile.getProtocolType());
        }

        private void onSetupResponse(int i, @Nullable DataCallResponse dataCallResponse) {
            int i2;
            DataNetwork.this.logl("onSetupResponse: resultCode=" + DataServiceCallback.resultCodeToString(i) + ", response=" + dataCallResponse);
            DataNetwork dataNetwork = DataNetwork.this;
            dataNetwork.mFailCause = dataNetwork.getFailCauseFromDataCallResponse(i, dataCallResponse);
            DataNetwork.this.validateDataCallResponse(dataCallResponse, this.mRegStateWhenSetup);
            int i3 = 0;
            if (DataNetwork.this.mOplusDataNetwork.handleSetupResponse(DataNetwork.this.mFailCause, dataCallResponse)) {
                DataNetwork.this.mFailCause = 0;
                return;
            }
            if (DataNetwork.this.mFailCause == -1000) {
                DataNetwork.this.mFailCause = 0;
            }
            boolean isPermanentFailure = DataFailCause.isPermanentFailure(DataNetwork.this.mPhone.getContext(), DataNetwork.this.mFailCause, DataNetwork.this.mPhone.getSubId());
            if (DataNetwork.this.mFailCause == 0) {
                DataNetwork dataNetworkByInterface = DataNetwork.this.mDataNetworkController.getDataNetworkByInterface(dataCallResponse.getInterfaceName());
                if (dataNetworkByInterface != null) {
                    DataNetwork.this.logl("Interface " + dataCallResponse.getInterfaceName() + " has been already used by " + dataNetworkByInterface + ". Silently tear down now.");
                    if (dataCallResponse.getTrafficDescriptors().isEmpty() && dataNetworkByInterface.isConnected()) {
                        DataNetwork.this.reportAnomaly("Duplicate network interface " + dataCallResponse.getInterfaceName() + " detected.", "62f66e7e-8d71-45de-a57b-dc5c78223fd5");
                    }
                    DataNetwork.this.mRetryDelayMillis = -1L;
                    DataNetwork.this.mFailCause = 65547;
                    DataNetwork dataNetwork2 = DataNetwork.this;
                    dataNetwork2.transitionTo(dataNetwork2.mDisconnectedState);
                    if (DataNetwork.this.mDataNetworkControllerImpl != null) {
                        boolean isPermanentFailure2 = DataFailCause.isPermanentFailure(DataNetwork.this.mPhone.getContext(), DataNetwork.this.mFailCause, DataNetwork.this.mPhone.getSubId());
                        IOplusDataNetworkController iOplusDataNetworkController = DataNetwork.this.mDataNetworkControllerImpl;
                        DataNetwork dataNetwork3 = DataNetwork.this;
                        iOplusDataNetworkController.setupDataComplete(dataNetwork3, false, dataNetwork3.mFailCause, isPermanentFailure2);
                        return;
                    }
                    return;
                }
                if (DataNetwork.this.mDataNetworkControllerImpl != null) {
                    IOplusDataNetworkController iOplusDataNetworkController2 = DataNetwork.this.mDataNetworkControllerImpl;
                    DataNetwork dataNetwork4 = DataNetwork.this;
                    iOplusDataNetworkController2.setupDataComplete(dataNetwork4, true, dataNetwork4.mFailCause, isPermanentFailure);
                }
                DataNetwork.this.updateDataNetwork(dataCallResponse);
                if (!DataNetwork.this.mFlags.keepEmptyRequestsNetwork() && DataNetwork.this.mAttachedNetworkRequestList.isEmpty()) {
                    DataNetwork.this.log("Tear down the network since there is no live network request.");
                    DataNetwork.this.onTearDown(5);
                    return;
                } else {
                    if (DataNetwork.this.mVcnManager != null && DataNetwork.this.mVcnManager.applyVcnNetworkPolicy(DataNetwork.this.mNetworkCapabilities, DataNetwork.this.mLinkProperties).isTeardownRequested()) {
                        DataNetwork.this.log("VCN service requested to tear down the network.");
                        DataNetwork.this.onTearDown(15);
                        return;
                    }
                    DataNetwork.this.mDataCallResponseEx = dataCallResponse;
                    IOplusDataManager iOplusDataManager = (IOplusDataManager) OplusTelephonyFactory.getInstance().getFeature(IOplusDataManager.DEFAULT, new Object[0]);
                    if (iOplusDataManager != null) {
                        iOplusDataManager.sendDataEventBroadcastUst(2, 0, dataCallResponse);
                    }
                    DataNetwork dataNetwork5 = DataNetwork.this;
                    dataNetwork5.transitionTo(dataNetwork5.mConnectedState);
                }
            } else {
                if (DataNetwork.this.mDataNetworkControllerImpl != null) {
                    IOplusDataNetworkController iOplusDataNetworkController3 = DataNetwork.this.mDataNetworkControllerImpl;
                    DataNetwork dataNetwork6 = DataNetwork.this;
                    iOplusDataNetworkController3.setupDataComplete(dataNetwork6, false, dataNetwork6.mFailCause, isPermanentFailure);
                }
                DataNetwork.this.mRetryDelayMillis = dataCallResponse != null ? dataCallResponse.getRetryDurationMillis() : -1L;
                if (DataNetwork.this.mTransport == 1) {
                    IOplusDataManager iOplusDataManager2 = (IOplusDataManager) OplusTelephonyFactory.getInstance().getFeature(IOplusDataManager.DEFAULT, new Object[0]);
                    DataNetwork dataNetwork7 = DataNetwork.this;
                    dataNetwork7.mRetryDelayMillis = iOplusDataManager2.resetDelayTimeForAuTelstraOperator(dataNetwork7.mPhone, DataNetwork.this.mFailCause, DataNetwork.this.mRetryDelayMillis);
                }
                IOplusDataManager iOplusDataManager3 = (IOplusDataManager) OplusTelephonyFactory.getInstance().getFeature(IOplusDataManager.DEFAULT, new Object[0]);
                if (iOplusDataManager3 != null) {
                    iOplusDataManager3.sendDataEventBroadcastUst(3, 0, null);
                }
                DataNetwork dataNetwork8 = DataNetwork.this;
                dataNetwork8.transitionTo(dataNetwork8.mDisconnectedState);
            }
            if (DataNetwork.this.mDataProfile.getApnSetting() != null) {
                i3 = DataNetwork.this.mDataProfile.getApnSetting().getApnTypeBitmask();
                i2 = DataNetwork.this.mDataProfile.getApnSetting().getProtocol();
            } else {
                i2 = -1;
            }
            DataNetwork.this.mDataCallSessionStats.onSetupDataCallResponse(dataCallResponse, DataNetwork.this.getDataNetworkType(), i3, i2, dataCallResponse != null ? dataCallResponse.getCause() : DataNetwork.this.mFailCause);
            ((IOplusServiceStateTracker) OplusTelephonyFactory.getFeatureFromCache(DataNetwork.this.mPhone.getPhoneId(), IOplusServiceStateTracker.DEFAULT)).addDataCallCount();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public final class ConnectedState extends State {
        private ConnectedState() {
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public void enter() {
            if (!DataNetwork.this.mEverConnected) {
                DataNetwork.this.log("network connected.");
                DataNetwork.this.mEverConnected = true;
                DataNetwork.this.mNetworkAgent.markConnected();
                DataNetwork.this.mDataNetworkCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataNetwork$ConnectedState$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        DataNetwork.ConnectedState.this.lambda$enter$0();
                    }
                });
                DataNetwork.this.mQosCallbackTracker = new QosCallbackTracker(DataNetwork.this.mNetworkAgent, DataNetwork.this.mPhone);
                DataNetwork.this.mQosCallbackTracker.updateSessions(DataNetwork.this.mQosBearerSessions);
                DataNetwork dataNetwork = DataNetwork.this;
                Phone phone = DataNetwork.this.mPhone;
                Looper looper = DataNetwork.this.getHandler().getLooper();
                DataNetwork dataNetwork2 = DataNetwork.this;
                dataNetwork.mKeepaliveTracker = new KeepaliveTracker(phone, looper, dataNetwork2, dataNetwork2.mNetworkAgent);
                if (DataNetwork.this.mTransport == 1) {
                    DataNetwork.this.registerForWwanEvents();
                }
                if (DataNetwork.this.mVcnManager != null) {
                    DataNetwork.this.mVcnPolicyChangeListener = new VcnManager.VcnNetworkPolicyChangeListener() { // from class: com.android.internal.telephony.data.DataNetwork$ConnectedState$$ExternalSyntheticLambda1
                        public final void onPolicyChanged() {
                            DataNetwork.ConnectedState.this.lambda$enter$1();
                        }
                    };
                    VcnManager vcnManager = DataNetwork.this.mVcnManager;
                    Handler handler = DataNetwork.this.getHandler();
                    Objects.requireNonNull(handler);
                    vcnManager.addVcnNetworkPolicyChangeListener(new NetworkTypeController$$ExternalSyntheticLambda0(handler), DataNetwork.this.mVcnPolicyChangeListener);
                }
                if (DataNetwork.this.mTransport == 1) {
                    IOplusDataManager iOplusDataManager = (IOplusDataManager) OplusTelephonyFactory.getInstance().getFeature(IOplusDataManager.DEFAULT, new Object[0]);
                    if (DataNetwork.this.mDataProfile.canSatisfy(4)) {
                        iOplusDataManager.activateDataCall(DataNetwork.this.mDataCallResponseEx, DataNetwork.this.mPhone);
                    } else if (DataNetwork.this.mDataProfile.canSatisfy(12)) {
                        iOplusDataManager.activateDefalutDataCall(DataNetwork.this.mDataCallResponseEx, DataNetwork.this.mPhone);
                    }
                }
            }
            ((Map) DataNetwork.this.mPcoData.getOrDefault(Integer.valueOf(DataNetwork.this.mCid.get(DataNetwork.this.mTransport)), Collections.emptyMap())).forEach(new BiConsumer() { // from class: com.android.internal.telephony.data.DataNetwork$ConnectedState$$ExternalSyntheticLambda2
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    DataNetwork.ConnectedState.this.lambda$enter$2((Integer) obj, (PcoData) obj2);
                }
            });
            DataNetwork dataNetwork3 = DataNetwork.this;
            dataNetwork3.mNetworkBandwidth = dataNetwork3.mDataConfigManager.getBandwidthForNetworkType(DataNetwork.this.mTelephonyDisplayInfo);
            DataNetwork.this.updateNetworkCapabilities();
            DataNetwork.this.mDataNetworkCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataNetwork$ConnectedState$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    DataNetwork.ConnectedState.this.lambda$enter$3();
                }
            });
            DataNetwork.this.notifyPreciseDataConnectionState();
            DataNetwork.this.updateSuspendState();
            DataNetwork.this.mOplusDataNetwork.enterState(2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$enter$0() {
            DataNetwork.this.mDataNetworkCallback.onConnected(DataNetwork.this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$enter$1() {
            DataNetwork.this.log("VCN policy changed.");
            if (DataNetwork.this.mVcnManager.applyVcnNetworkPolicy(DataNetwork.this.mNetworkCapabilities, DataNetwork.this.mLinkProperties).isTeardownRequested()) {
                DataNetwork.this.lambda$tearDownWhenConditionMet$10(15);
            } else {
                DataNetwork.this.updateNetworkCapabilities();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$enter$2(Integer num, PcoData pcoData) {
            DataNetwork.this.onPcoDataChanged(pcoData);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$enter$3() {
            DataNetworkCallback dataNetworkCallback = DataNetwork.this.mDataNetworkCallback;
            DataNetwork dataNetwork = DataNetwork.this;
            dataNetworkCallback.onLinkStatusChanged(dataNetwork, dataNetwork.mLinkStatus);
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public boolean processMessage(Message message) {
            DataNetwork.this.logv("event=" + DataNetwork.eventToString(message.what));
            int i = message.what;
            if (i == 7) {
                if (DataNetwork.this.mInvokedDataDeactivation) {
                    DataNetwork.this.log("Ignore tear down request because network is being torn down.");
                    return true;
                }
                int i2 = message.arg1;
                DataNetwork.this.mOplusDataNetwork.oplusTearDownNetwork(DataNetwork.this.mDataProfile);
                DataNetwork.this.removeMessages(7);
                DataNetwork.this.removeDeferredMessages(7);
                DataNetwork dataNetwork = DataNetwork.this;
                dataNetwork.transitionTo(dataNetwork.mDisconnectingState);
                DataNetwork.this.onTearDown(i2);
                return true;
            }
            if (i == 16) {
                DataNetwork.this.updateMeteredAndCongested();
                return true;
            }
            if (i == 19) {
                DataNetwork.this.onDeactivateResponse(message.arg1);
                return true;
            }
            if (i != 28) {
                switch (i) {
                    case 11:
                        AsyncResult asyncResult = (AsyncResult) message.obj;
                        if (asyncResult.exception != null) {
                            DataNetwork.this.log("EVENT_BANDWIDTH_ESTIMATE_FROM_MODEM_CHANGED: error ignoring, e=" + asyncResult.exception);
                            return true;
                        }
                        DataNetwork.this.onBandwidthUpdatedFromModem((List) asyncResult.result);
                        return true;
                    case 12:
                        DataNetwork.this.reportAnomaly("Cancel handover no response within " + TimeUnit.MILLISECONDS.toSeconds(DataNetwork.this.mDataConfigManager.getNetworkHandoverTimeoutMs()) + " seconds.", "ad320988-0601-4955-836a-e6b67289c294");
                        return true;
                    case 13:
                        DataNetwork.this.onDisplayInfoChanged();
                        return true;
                    default:
                        switch (i) {
                            case 21:
                                DataNetwork dataNetwork2 = DataNetwork.this;
                                dataNetwork2.transitionTo(dataNetwork2.mDisconnectingState);
                                DataNetwork.this.sendMessageDelayed(7, message.arg1, message.arg2);
                                return true;
                            case 22:
                            case 23:
                            case 24:
                                DataNetwork.this.updateSuspendState();
                                DataNetwork.this.updateNetworkCapabilities();
                                return true;
                            case 25:
                                DataNetwork.this.log("Notifying source transport " + AccessNetworkConstants.transportTypeToString(DataNetwork.this.mTransport) + " that handover is about to start.");
                                ((DataServiceManager) DataNetwork.this.mDataServiceManagers.get(DataNetwork.this.mTransport)).startHandover(DataNetwork.this.mCid.get(DataNetwork.this.mTransport), DataNetwork.this.obtainMessage(26, 0, message.arg2, message.obj));
                                DataNetwork dataNetwork3 = DataNetwork.this;
                                dataNetwork3.transitionTo(dataNetwork3.mHandoverState);
                                return true;
                            default:
                                return false;
                        }
                }
            }
            DataNetwork.this.handleDataNetworkValidationRequest((Consumer) message.obj);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public final class HandoverState extends State {
        private HandoverState() {
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public void enter() {
            DataNetwork.this.removeMessages(12);
            DataNetwork.this.sendMessageDelayed(20, r0.mDataConfigManager.getNetworkHandoverTimeoutMs());
            DataNetwork.this.notifyPreciseDataConnectionState();
            DataNetwork.this.updateNetworkScore(true);
            DataNetwork.this.mOplusDataNetwork.enterState(5);
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public void exit() {
            DataNetwork.this.removeMessages(20);
            DataNetwork.this.updateNetworkScore(false);
            DataNetwork.this.mOplusDataNetwork.exitState(5);
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public boolean processMessage(Message message) {
            DataNetwork.this.logv("event=" + DataNetwork.eventToString(message.what));
            int i = message.what;
            if (i != 7) {
                if (i == 8) {
                    AsyncResult asyncResult = (AsyncResult) message.obj;
                    int intValue = ((Integer) asyncResult.userObj).intValue();
                    List list = (List) asyncResult.result;
                    if (intValue != DataNetwork.this.mTransport) {
                        DataNetwork.this.log("Dropped unrelated " + AccessNetworkConstants.transportTypeToString(intValue) + " data call list changed event. " + list);
                        return true;
                    }
                    DataNetwork.this.log("Defer message " + DataNetwork.eventToString(message.what) + ":" + list);
                    DataNetwork.this.deferMessage(message);
                    return true;
                }
                if (i != 13) {
                    if (i == 15) {
                        DataNetwork.this.onHandoverResponse(message.arg1, message.getData().getParcelable("data_call_response"), (DataRetryManager.DataHandoverRetryEntry) message.obj);
                        return true;
                    }
                    if (i == 26) {
                        DataNetwork.this.onStartHandover(message.arg2, (DataRetryManager.DataHandoverRetryEntry) message.obj);
                        return true;
                    }
                    if (i != 28) {
                        switch (i) {
                            case 20:
                                DataNetwork.this.reportAnomaly("Data service did not respond the handover request within " + TimeUnit.MILLISECONDS.toSeconds(DataNetwork.this.mDataConfigManager.getNetworkHandoverTimeoutMs()) + " seconds.", "1afe68cb-8b41-4964-a737-4f34372429ea");
                                DataNetwork.this.mFailCause = 65535;
                                final long j = -1;
                                final int i2 = 3;
                                DataNetwork.this.mDataNetworkCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataNetwork$HandoverState$$ExternalSyntheticLambda0
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        DataNetwork.HandoverState.this.lambda$processMessage$0(j, i2);
                                    }
                                });
                                DataNetwork dataNetwork = DataNetwork.this;
                                dataNetwork.transitionTo(dataNetwork.mConnectedState);
                                return true;
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                                break;
                            default:
                                return false;
                        }
                    }
                }
            }
            DataNetwork.this.log("Defer message " + DataNetwork.eventToString(message.what));
            DataNetwork.this.deferMessage(message);
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$processMessage$0(long j, int i) {
            DataNetworkCallback dataNetworkCallback = DataNetwork.this.mDataNetworkCallback;
            DataNetwork dataNetwork = DataNetwork.this;
            dataNetworkCallback.onHandoverFailed(dataNetwork, dataNetwork.mFailCause, j, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public final class DisconnectingState extends State {
        private DisconnectingState() {
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public void enter() {
            DataNetwork.this.sendMessageDelayed(20, r0.mDataConfigManager.getAnomalyNetworkDisconnectingTimeoutMs());
            DataNetwork.this.notifyPreciseDataConnectionState();
            DataNetwork.this.mOplusDataNetwork.enterState(3);
            DataNetwork.this.mNetworkAgent.clearTeardownDelay();
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public void exit() {
            DataNetwork.this.removeMessages(20);
            DataNetwork.this.mOplusDataNetwork.exitState(3);
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public boolean processMessage(Message message) {
            DataNetwork.this.logv("event=" + DataNetwork.eventToString(message.what));
            int i = message.what;
            if (i == 7) {
                if (!DataNetwork.this.mInvokedDataDeactivation) {
                    DataNetwork.this.removeMessages(7);
                    DataNetwork.this.removeDeferredMessages(7);
                    DataNetwork.this.onTearDown(message.arg1);
                    return true;
                }
                DataNetwork.this.log("Ignore tear down request because network is being torn down.");
                return true;
            }
            if (i == 13) {
                DataNetwork.this.onDisplayInfoChanged();
                return true;
            }
            if (i == 19) {
                DataNetwork.this.onDeactivateResponse(message.arg1);
                DataNetwork.this.mOplusDataNetwork.oplusTearDownNetworkComplete(DataNetwork.this.mDataProfile);
                return true;
            }
            if (i == 20) {
                DataNetwork.this.reportAnomaly("RIL did not send data call list changed event after deactivate data call request within " + TimeUnit.MILLISECONDS.toSeconds(DataNetwork.this.mDataConfigManager.getAnomalyNetworkDisconnectingTimeoutMs()) + " seconds.", "d0e4fa1c-c57b-4ba5-b4b6-8955487012cc");
                DataNetwork.this.mFailCause = 65540;
                DataNetwork dataNetwork = DataNetwork.this;
                dataNetwork.transitionTo(dataNetwork.mDisconnectedState);
                return true;
            }
            switch (i) {
                case 22:
                case 23:
                case 24:
                    DataNetwork.this.updateSuspendState();
                    DataNetwork.this.updateNetworkCapabilities();
                    return true;
                default:
                    return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public final class DisconnectedState extends State {
        private DisconnectedState() {
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public void enter() {
            DataNetwork.this.logl("Data network disconnected. mEverConnected=" + DataNetwork.this.mEverConnected);
            final DataNetworkController.NetworkRequestList networkRequestList = new DataNetworkController.NetworkRequestList(DataNetwork.this.mAttachedNetworkRequestList);
            DataNetwork.this.sendMessage(10);
            DataNetwork.this.quit();
            DataNetwork.this.mOplusDataNetwork.enterState(4);
            if (DataNetwork.this.mEverConnected) {
                DataNetwork.this.mLinkStatus = 0;
                DataNetwork.this.mNetworkValidationStatus = 0;
                DataNetwork.this.mDataNetworkCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataNetwork$DisconnectedState$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        DataNetwork.DisconnectedState.this.lambda$enter$0();
                    }
                });
                DataNetwork.this.mDataNetworkCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataNetwork$DisconnectedState$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        DataNetwork.DisconnectedState.this.lambda$enter$1();
                    }
                });
                if (DataNetwork.this.mTransport == 1) {
                    DataNetwork.this.unregisterForWwanEvents();
                }
                DataNetwork.this.mDataNetworkValidationStats.onDataNetworkDisconnected(DataNetwork.this.getDataNetworkType());
            } else {
                DataNetwork.this.mDataNetworkCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataNetwork$DisconnectedState$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        DataNetwork.DisconnectedState.this.lambda$enter$2(networkRequestList);
                    }
                });
            }
            DataNetwork.this.notifyPreciseDataConnectionState();
            DataNetwork.this.mNetworkAgent.reset();
            DataNetwork.this.mNetworkAgent.unregister();
            DataNetwork.this.mDataNetworkController.unregisterDataNetworkControllerCallback(DataNetwork.this.mDataNetworkControllerCallback);
            DataNetwork.this.mDataCallSessionStats.onDataCallDisconnected(DataNetwork.this.mFailCause);
            if (DataNetwork.this.mTransport == 2 && DataNetwork.this.mPduSessionId != 0) {
                DataNetwork.this.mRil.releasePduSessionId(null, DataNetwork.this.mPduSessionId);
            }
            if (DataNetwork.this.mVcnManager == null || DataNetwork.this.mVcnPolicyChangeListener == null) {
                return;
            }
            DataNetwork.this.mVcnManager.removeVcnNetworkPolicyChangeListener(DataNetwork.this.mVcnPolicyChangeListener);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$enter$0() {
            DataNetworkCallback dataNetworkCallback = DataNetwork.this.mDataNetworkCallback;
            DataNetwork dataNetwork = DataNetwork.this;
            dataNetworkCallback.onLinkStatusChanged(dataNetwork, dataNetwork.mLinkStatus);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$enter$1() {
            DataNetworkCallback dataNetworkCallback = DataNetwork.this.mDataNetworkCallback;
            DataNetwork dataNetwork = DataNetwork.this;
            dataNetworkCallback.onDisconnected(dataNetwork, dataNetwork.mFailCause, DataNetwork.this.mTearDownReason);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$enter$2(DataNetworkController.NetworkRequestList networkRequestList) {
            DataNetworkCallback dataNetworkCallback = DataNetwork.this.mDataNetworkCallback;
            DataNetwork dataNetwork = DataNetwork.this;
            dataNetworkCallback.onSetupDataFailed(dataNetwork, networkRequestList, dataNetwork.mFailCause, DataNetwork.this.mRetryDelayMillis);
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public boolean processMessage(Message message) {
            DataNetwork.this.logv("event=" + DataNetwork.eventToString(message.what));
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void registerForWwanEvents() {
        registerForBandwidthUpdate();
        this.mKeepaliveTracker.registerForKeepaliveStatus();
        this.mRil.registerForNotAvailable(getHandler(), 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unregisterForWwanEvents() {
        unregisterForBandwidthUpdate();
        this.mKeepaliveTracker.unregisterForKeepaliveStatus();
        this.mRil.unregisterForNotAvailable(getHandler());
    }

    @Override // com.android.internal.telephony.StateMachine
    protected void unhandledMessage(Message message) {
        IState currentState = getCurrentState();
        StringBuilder sb = new StringBuilder();
        sb.append("Unhandled message ");
        sb.append(message.what);
        sb.append(" in state ");
        sb.append(currentState == null ? "null" : currentState.getName());
        loge(sb.toString());
    }

    public boolean attachNetworkRequests(@NonNull DataNetworkController.NetworkRequestList networkRequestList) {
        if (getCurrentState() == null || isDisconnected()) {
            return false;
        }
        sendMessage(obtainMessage(2, networkRequestList));
        return true;
    }

    public void onAttachNetworkRequests(@NonNull DataNetworkController.NetworkRequestList networkRequestList) {
        final DataNetworkController.NetworkRequestList networkRequestList2 = new DataNetworkController.NetworkRequestList();
        Iterator<TelephonyNetworkRequest> it = networkRequestList.iterator();
        while (it.hasNext()) {
            TelephonyNetworkRequest next = it.next();
            if (!this.mDataNetworkController.isNetworkRequestExisting(next)) {
                networkRequestList2.add(next);
                log("Attached failed. Network request was already removed. " + next);
            } else if (!next.canBeSatisfiedBy(getNetworkCapabilities())) {
                networkRequestList2.add(next);
                log("Attached failed. Cannot satisfy the network request " + next);
            } else {
                this.mAttachedNetworkRequestList.add(next);
                next.setAttachedNetwork(this);
                next.setState(1);
                log("Successfully attached network request " + next);
            }
        }
        if (networkRequestList2.isEmpty()) {
            return;
        }
        this.mDataNetworkCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataNetwork$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                DataNetwork.this.lambda$onAttachNetworkRequests$0(networkRequestList2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onAttachNetworkRequests$0(DataNetworkController.NetworkRequestList networkRequestList) {
        this.mDataNetworkCallback.onAttachFailed(this, networkRequestList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDetachNetworkRequest(@NonNull final TelephonyNetworkRequest telephonyNetworkRequest, boolean z) {
        this.mAttachedNetworkRequestList.remove(telephonyNetworkRequest);
        telephonyNetworkRequest.setState(0);
        telephonyNetworkRequest.setAttachedNetwork(null);
        if (z) {
            this.mDataNetworkCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataNetwork$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    DataNetwork.this.lambda$onDetachNetworkRequest$1(telephonyNetworkRequest);
                }
            });
        }
        if (this.mAttachedNetworkRequestList.isEmpty()) {
            log("All network requests are detached.");
            int preferredDataPhoneId = PhoneSwitcher.getInstance().getPreferredDataPhoneId();
            if (Build.isMtkPlatform()) {
                if (isConnecting() && preferredDataPhoneId != -1 && preferredDataPhoneId == this.mPhone.getPhoneId()) {
                    log("tearDownConnecting TNA-" + this.mNetworkAgent.getId());
                    lambda$tearDownWhenConditionMet$10(30);
                } else {
                    log("Unregistering TNA-" + this.mNetworkAgent.getId());
                    this.mNetworkAgent.unregister();
                }
            } else if (preferredDataPhoneId != -1 && preferredDataPhoneId != this.mPhone.getPhoneId()) {
                if (Build.isQcomPlatform()) {
                    if (isConnecting()) {
                        log("tearDownConnecting TNA-" + this.mNetworkAgent.getId());
                        lambda$tearDownWhenConditionMet$10(30);
                    } else {
                        log("Unregistering TNA-" + this.mNetworkAgent.getId());
                        this.mNetworkAgent.unregister();
                    }
                } else {
                    lambda$tearDownWhenConditionMet$10(30);
                }
            }
        }
        this.mOplusDataNetwork.onDetachNetworkRequest(telephonyNetworkRequest);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDetachNetworkRequest$1(TelephonyNetworkRequest telephonyNetworkRequest) {
        this.mDataNetworkCallback.onRetryUnsatisfiedNetworkRequest(telephonyNetworkRequest);
    }

    public void detachNetworkRequest(@NonNull TelephonyNetworkRequest telephonyNetworkRequest, boolean z) {
        if (getCurrentState() == null || isDisconnected()) {
            return;
        }
        sendMessage(obtainMessage(3, z ? 1 : 0, 0, telephonyNetworkRequest));
    }

    private void registerForBandwidthUpdate() {
        int bandwidthEstimateSource = this.mDataConfigManager.getBandwidthEstimateSource();
        if (bandwidthEstimateSource == 1) {
            this.mPhone.mCi.registerForLceInfo(getHandler(), 11, null);
            return;
        }
        if (bandwidthEstimateSource == 3) {
            if (this.mLinkBandwidthEstimatorCallback == null) {
                Handler handler = getHandler();
                Objects.requireNonNull(handler);
                this.mLinkBandwidthEstimatorCallback = new LinkBandwidthEstimator.LinkBandwidthEstimatorCallback(new NetworkTypeController$$ExternalSyntheticLambda0(handler)) { // from class: com.android.internal.telephony.data.DataNetwork.3
                    @Override // com.android.internal.telephony.data.LinkBandwidthEstimator.LinkBandwidthEstimatorCallback
                    public void onBandwidthChanged(int i, int i2) {
                        if (DataNetwork.this.isConnected()) {
                            DataNetwork.this.onBandwidthUpdated(i, i2);
                        }
                    }
                };
                this.mPhone.getLinkBandwidthEstimator().registerCallback(this.mLinkBandwidthEstimatorCallback);
                return;
            }
            return;
        }
        loge("Invalid bandwidth source configuration: " + bandwidthEstimateSource);
    }

    private void unregisterForBandwidthUpdate() {
        int bandwidthEstimateSource = this.mDataConfigManager.getBandwidthEstimateSource();
        if (bandwidthEstimateSource == 1) {
            this.mPhone.mCi.unregisterForLceInfo(getHandler());
            return;
        }
        if (bandwidthEstimateSource == 3) {
            if (this.mLinkBandwidthEstimatorCallback != null) {
                this.mPhone.getLinkBandwidthEstimator().unregisterCallback(this.mLinkBandwidthEstimatorCallback);
                this.mLinkBandwidthEstimatorCallback = null;
                return;
            }
            return;
        }
        loge("Invalid bandwidth source configuration: " + bandwidthEstimateSource);
    }

    private void removeUnsatisfiedNetworkRequests(boolean z) {
        Iterator<TelephonyNetworkRequest> it = this.mAttachedNetworkRequestList.iterator();
        while (it.hasNext()) {
            TelephonyNetworkRequest next = it.next();
            if (!next.canBeSatisfiedBy(this.mNetworkCapabilities)) {
                log("removeUnsatisfiedNetworkRequests: " + next + " can't be satisfied anymore. Will be detached.");
                detachNetworkRequest(next, z);
            }
        }
    }

    private boolean isLinkPropertiesCompatible(@NonNull LinkProperties linkProperties, @NonNull LinkProperties linkProperties2) {
        if (!Objects.equals(linkProperties, linkProperties2) && !LinkPropertiesUtils.isIdenticalAddresses(linkProperties, linkProperties2)) {
            LinkPropertiesUtils.CompareOrUpdateResult compareOrUpdateResult = new LinkPropertiesUtils.CompareOrUpdateResult(linkProperties.getLinkAddresses(), linkProperties2.getLinkAddresses(), new Function() { // from class: com.android.internal.telephony.data.DataNetwork$$ExternalSyntheticLambda24
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    Integer lambda$isLinkPropertiesCompatible$2;
                    lambda$isLinkPropertiesCompatible$2 = DataNetwork.lambda$isLinkPropertiesCompatible$2((LinkAddress) obj);
                    return lambda$isLinkPropertiesCompatible$2;
                }
            });
            log("isLinkPropertiesCompatible: old=" + linkProperties + " new=" + linkProperties2 + " result=" + compareOrUpdateResult);
            for (T t : compareOrUpdateResult.added) {
                Iterator it = compareOrUpdateResult.removed.iterator();
                while (it.hasNext()) {
                    if (NetUtils.addressTypeMatches(((LinkAddress) it.next()).getAddress(), t.getAddress())) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$isLinkPropertiesCompatible$2(LinkAddress linkAddress) {
        return Integer.valueOf(Objects.hash(linkAddress.getAddress(), Integer.valueOf(linkAddress.getPrefixLength()), Integer.valueOf(linkAddress.getScope())));
    }

    private static boolean areImmutableCapabilitiesChanged(@NonNull NetworkCapabilities networkCapabilities, @NonNull NetworkCapabilities networkCapabilities2) {
        if (ArrayUtils.isEmpty(networkCapabilities.getCapabilities())) {
            return false;
        }
        List list = (List) Arrays.stream(networkCapabilities.getCapabilities()).boxed().collect(Collectors.toList());
        List<Integer> list2 = MUTABLE_CAPABILITIES;
        list.removeAll(list2);
        List list3 = (List) Arrays.stream(networkCapabilities2.getCapabilities()).boxed().collect(Collectors.toList());
        list3.removeAll(list2);
        return (list.size() == list3.size() && list.containsAll(list3)) ? false : true;
    }

    private void recreateNetworkAgent() {
        if (isConnecting() || isDisconnected() || isDisconnecting()) {
            loge("Incorrect state for re-creating the network agent.");
            return;
        }
        this.mNetworkAgent.abandon();
        TelephonyNetworkAgent createNetworkAgent = createNetworkAgent();
        this.mNetworkAgent = createNetworkAgent;
        createNetworkAgent.markConnected();
        notifyPreciseDataConnectionState();
        if (this.mSuspended) {
            log("recreateNetworkAgent: The network is in suspended state. Update the network capability again. nc=" + this.mNetworkCapabilities);
            this.mNetworkAgent.sendNetworkCapabilities(this.mNetworkCapabilities);
        }
    }

    public boolean isSatellite() {
        return this.mIsSatellite;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateNetworkCapabilities() {
        NetworkRegistrationInfo networkRegistrationInfo;
        DataProfile dataProfileForNetworkRequest;
        final NetworkCapabilities.Builder builder = new NetworkCapabilities.Builder();
        if (this.mFlags.satelliteInternet() && this.mIsSatellite && this.mDataConfigManager.getForcedCellularTransportCapabilities().stream().noneMatch(new Predicate() { // from class: com.android.internal.telephony.data.DataNetwork$$ExternalSyntheticLambda10
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return DataNetwork.this.hasNetworkCapabilityInNetworkRequests(((Integer) obj).intValue());
            }
        })) {
            try {
                builder.addTransportType(10);
            } catch (IllegalArgumentException unused) {
                loge("TRANSPORT_SATELLITE is not supported.");
                builder.addTransportType(0);
            }
        } else {
            builder.addTransportType(0);
        }
        boolean dataRoaming = this.mPhone.getServiceState().getDataRoaming();
        builder.setNetworkSpecifier(new TelephonyNetworkSpecifier.Builder().setSubscriptionId(this.mSubId).build());
        builder.setSubscriptionIds(Collections.singleton(Integer.valueOf(this.mSubId)));
        ApnSetting apnSetting = this.mDataProfile.getApnSetting();
        if (apnSetting != null) {
            apnSetting.getApnTypes().stream().map(new DataConfigManager$$ExternalSyntheticLambda14()).filter(new Predicate() { // from class: com.android.internal.telephony.data.DataNetwork$$ExternalSyntheticLambda11
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    boolean lambda$updateNetworkCapabilities$3;
                    lambda$updateNetworkCapabilities$3 = DataNetwork.lambda$updateNetworkCapabilities$3((Integer) obj);
                    return lambda$updateNetworkCapabilities$3;
                }
            }).forEach(new Consumer() { // from class: com.android.internal.telephony.data.DataNetwork$$ExternalSyntheticLambda12
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    builder.addCapability(((Integer) obj).intValue());
                }
            });
            if (apnSetting.getApnTypes().contains(16384)) {
                builder.addCapability(12);
            }
            this.mOplusDataNetwork.addSliceCapabilityForBuilder(this.mDataProfile, builder);
        }
        if (hasNetworkCapabilityInNetworkRequests(33)) {
            builder.addCapability(33);
        } else if (this.mDataProfile.canSatisfy(4)) {
            builder.addCapability(33);
            if (this.mTransport == 1 && (networkRegistrationInfo = getNetworkRegistrationInfo()) != null) {
                DataSpecificRegistrationInfo dataSpecificInfo = networkRegistrationInfo.getDataSpecificInfo();
                if (dataSpecificInfo != null && dataSpecificInfo.getVopsSupportInfo() != null && !dataSpecificInfo.getVopsSupportInfo().isVopsSupported() && (this.mFlags.allowMmtelInNonVops() || !this.mDataConfigManager.shouldKeepNetworkUpInNonVops(networkRegistrationInfo.getNetworkRegistrationState()))) {
                    builder.removeCapability(33);
                }
                log("updateNetworkCapabilities: dsri=" + dataSpecificInfo);
            }
        }
        for (TrafficDescriptor trafficDescriptor : this.mTrafficDescriptors) {
            try {
                if (trafficDescriptor.getOsAppId() != null) {
                    TrafficDescriptor.OsAppId osAppId = new TrafficDescriptor.OsAppId(trafficDescriptor.getOsAppId());
                    if (osAppId.getOsId().equals(TrafficDescriptor.OsAppId.ANDROID_OS_ID)) {
                        int networkCapabilityFromString = DataUtils.getNetworkCapabilityFromString(osAppId.getAppId());
                        if (networkCapabilityFromString != 5) {
                            if (networkCapabilityFromString == 29) {
                                builder.addCapability(networkCapabilityFromString);
                                builder.addCapability(12);
                                builder.addEnterpriseId(osAppId.getDifferentiator());
                            } else if (networkCapabilityFromString != 34 && networkCapabilityFromString != 35) {
                                loge("Invalid app id " + osAppId.getAppId());
                            }
                        }
                        builder.addCapability(networkCapabilityFromString);
                    } else {
                        loge("Received non-Android OS id " + osAppId.getOsId());
                    }
                }
            } catch (Exception e) {
                loge("Exception: " + e + ". Failed to create osAppId from " + new BigInteger(1, trafficDescriptor.getOsAppId()).toString(16));
            }
        }
        if (!this.mCongested) {
            builder.addCapability(20);
        }
        if (this.mTempNotMeteredSupported && this.mTempNotMetered) {
            builder.addCapability(25);
        }
        builder.addCapability(28);
        VcnNetworkPolicyResult vcnPolicy = getVcnPolicy(builder.build());
        if (vcnPolicy != null && !vcnPolicy.getNetworkCapabilities().hasCapability(28)) {
            builder.removeCapability(28);
        }
        if (!dataRoaming) {
            builder.addCapability(18);
        }
        if (!this.mSuspended) {
            builder.addCapability(21);
        }
        int i = this.mCarrierServicePackageUid;
        if (i != -1 && ArrayUtils.contains(this.mAdministratorUids, i)) {
            builder.setOwnerUid(this.mCarrierServicePackageUid);
            builder.setAllowedUids(Collections.singleton(Integer.valueOf(this.mCarrierServicePackageUid)));
        }
        builder.setAdministratorUids(this.mAdministratorUids);
        Set set = (Set) this.mDataConfigManager.getMeteredNetworkCapabilities(dataRoaming).stream().filter(new Predicate() { // from class: com.android.internal.telephony.data.DataNetwork$$ExternalSyntheticLambda13
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$updateNetworkCapabilities$4;
                lambda$updateNetworkCapabilities$4 = DataNetwork.this.lambda$updateNetworkCapabilities$4((Integer) obj);
                return lambda$updateNetworkCapabilities$4;
            }
        }).collect(Collectors.toSet());
        builder.addCapability(13);
        if (!this.mDataNetworkController.getDataSettingsManager().isDataEnabled() || (this.mPhone.getServiceState().getDataRoaming() && !this.mDataNetworkController.getDataSettingsManager().isDataRoamingEnabled())) {
            DataEvaluation.DataAllowedReason dataAllowedReason = this.mDataAllowedReason;
            if (dataAllowedReason == DataEvaluation.DataAllowedReason.RESTRICTED_REQUEST) {
                builder.removeCapability(13);
            } else if (dataAllowedReason == DataEvaluation.DataAllowedReason.UNMETERED_USAGE || dataAllowedReason == DataEvaluation.DataAllowedReason.MMS_REQUEST || dataAllowedReason == DataEvaluation.DataAllowedReason.EMERGENCY_SUPL) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    int intValue = ((Integer) it.next()).intValue();
                    if (intValue != 0 || this.mDataAllowedReason != DataEvaluation.DataAllowedReason.MMS_REQUEST) {
                        if (intValue != 1 || this.mDataAllowedReason != DataEvaluation.DataAllowedReason.EMERGENCY_SUPL) {
                            builder.removeCapability(intValue);
                        }
                    }
                }
            }
        }
        Stream stream = set.stream();
        final Set set2 = (Set) Arrays.stream(builder.build().getCapabilities()).boxed().collect(Collectors.toSet());
        Objects.requireNonNull(set2);
        if (stream.noneMatch(new Predicate() { // from class: com.android.internal.telephony.data.DataNetwork$$ExternalSyntheticLambda14
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return set2.contains((Integer) obj);
            }
        })) {
            builder.addCapability(11);
        }
        if (this.mDataNetworkController.isEsimBootStrapProvisioningActivated()) {
            builder.removeCapability(13);
        }
        if (this.mFlags.forceIwlanMms() && builder.build().hasCapability(0) && this.mDataConfigManager.isForceIwlanMmsFeatureEnabled() && this.mAccessNetworksManager.getPreferredTransportByNetworkCapability(0) == 2 && this.mTransport == 1 && (dataProfileForNetworkRequest = this.mDataNetworkController.getDataProfileManager().getDataProfileForNetworkRequest(new TelephonyNetworkRequest(new NetworkRequest.Builder().addCapability(0).build(), this.mPhone, this.mFlags), 18, false, false, false)) != null && !dataProfileForNetworkRequest.getApn().equals(this.mDataProfile.getApn())) {
            log("Found a different apn name " + this.mDataProfile.getApn() + " that can serve MMS on IWLAN.");
            builder.removeCapability(0);
        }
        if (NetworkCapabilitiesUtils.inferRestrictedCapability(builder.build()) || (vcnPolicy != null && !vcnPolicy.getNetworkCapabilities().hasCapability(13))) {
            builder.removeCapability(13);
        }
        builder.setLinkDownstreamBandwidthKbps(this.mNetworkBandwidth.downlinkBandwidthKbps);
        builder.setLinkUpstreamBandwidthKbps(this.mNetworkBandwidth.uplinkBandwidthKbps);
        this.mOplusDataNetwork.updateNetworkCapabilities(builder);
        if (this.mFlags.satelliteInternet() && this.mIsSatellite && builder.build().hasCapability(13)) {
            int satelliteDataSupportMode = this.mDataConfigManager.getSatelliteDataSupportMode();
            if (satelliteDataSupportMode == 0) {
                builder.removeCapability(13);
            } else if (satelliteDataSupportMode == 1) {
                try {
                    builder.removeCapability(37);
                } catch (Exception unused2) {
                }
            }
        }
        NetworkCapabilities build = builder.build();
        NetworkCapabilities networkCapabilities = this.mNetworkCapabilities;
        if (networkCapabilities == null || this.mNetworkAgent == null) {
            this.mNetworkCapabilities = build;
            logl("Initial capabilities " + this.mNetworkCapabilities);
            return;
        }
        if (!build.equals(networkCapabilities)) {
            if (this.mEverConnected && areImmutableCapabilitiesChanged(this.mNetworkCapabilities, build) && (isConnected() || isHandoverInProgress())) {
                logl("updateNetworkCapabilities: Immutable capabilities changed. Re-create the network agent. Attempted to change from " + this.mNetworkCapabilities + " to " + build);
                this.mNetworkCapabilities = build;
                recreateNetworkAgent();
            } else {
                this.mNetworkCapabilities = build;
                log("Capabilities changed to " + this.mNetworkCapabilities);
                this.mNetworkAgent.sendNetworkCapabilities(this.mNetworkCapabilities);
            }
            removeUnsatisfiedNetworkRequests(isConnected() || isHandoverInProgress());
            this.mDataNetworkCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataNetwork$$ExternalSyntheticLambda15
                @Override // java.lang.Runnable
                public final void run() {
                    DataNetwork.this.lambda$updateNetworkCapabilities$5();
                }
            });
            return;
        }
        log("updateNetworkCapabilities: Capabilities not changed.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$updateNetworkCapabilities$3(Integer num) {
        return num.intValue() >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$updateNetworkCapabilities$4(Integer num) {
        return this.mAccessNetworksManager.getPreferredTransportByNetworkCapability(num.intValue()) == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateNetworkCapabilities$5() {
        this.mDataNetworkCallback.onNetworkCapabilitiesChanged(this);
    }

    @NonNull
    public NetworkCapabilities getNetworkCapabilities() {
        return this.mNetworkCapabilities;
    }

    @NonNull
    public LinkProperties getLinkProperties() {
        return this.mLinkProperties;
    }

    @NonNull
    public DataProfile getDataProfile() {
        return this.mDataProfile;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSuspendState() {
        boolean z;
        if (isConnecting() || isDisconnected()) {
            return;
        }
        if (Build.isMtkPlatform()) {
            z = this.mOplusDataNetwork.getSuspendState(this.mSuspended);
        } else {
            NetworkRegistrationInfo networkRegistrationInfo = getNetworkRegistrationInfo();
            if (networkRegistrationInfo == null) {
                return;
            } else {
                z = (this.mNetworkCapabilities.hasCapability(10) || ((networkRegistrationInfo.getRegistrationState() == 1 || networkRegistrationInfo.getRegistrationState() == 5) && (this.mPhone.getServiceStateTracker().isConcurrentVoiceAndDataAllowed() || this.mTransport != 1 || this.mPhone.getCallTracker() == null || this.mPhone.getCallTracker().getState() == PhoneConstants.State.IDLE))) ? false : true;
            }
        }
        if (this.mSuspended != z) {
            this.mSuspended = z;
            StringBuilder sb = new StringBuilder();
            sb.append("Network becomes ");
            sb.append(this.mSuspended ? "suspended" : "unsuspended");
            logl(sb.toString());
            updateNetworkCapabilities();
            if (!this.mSuspended) {
                this.mNetworkAgent.markConnected();
            }
            notifyPreciseDataConnectionState();
            this.mDataNetworkCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataNetwork$$ExternalSyntheticLambda16
                @Override // java.lang.Runnable
                public final void run() {
                    DataNetwork.this.lambda$updateSuspendState$6();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateSuspendState$6() {
        this.mDataNetworkCallback.onSuspendedStateChanged(this, this.mSuspended);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void allocatePduSessionId() {
        this.mRil.allocatePduSessionId(obtainMessage(5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getFailCauseFromDataCallResponse(int i, @Nullable DataCallResponse dataCallResponse) {
        if (i != 0) {
            if (i == 1) {
                return 65546;
            }
            if (i == 2) {
                return 65538;
            }
            if (i != 3) {
                if (i == 4) {
                    return 65537;
                }
                if (i != 5) {
                }
            }
            return 65545;
        }
        if (dataCallResponse != null) {
            return DataFailCause.getFailCause(dataCallResponse.getCause());
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateDataNetwork(@Nullable DataCallResponse dataCallResponse) {
        if (dataCallResponse == null) {
            return;
        }
        this.mCid.put(this.mTransport, dataCallResponse.getId());
        LinkProperties linkProperties = new LinkProperties();
        linkProperties.setInterfaceName(dataCallResponse.getInterfaceName());
        if (this.mPduSessionId != dataCallResponse.getPduSessionId()) {
            this.mPduSessionId = dataCallResponse.getPduSessionId();
            log("PDU session id updated to " + this.mPduSessionId);
        }
        if (this.mLinkStatus != dataCallResponse.getLinkStatus()) {
            this.mLinkStatus = dataCallResponse.getLinkStatus();
            log("Link status updated to " + DataUtils.linkStatusToString(this.mLinkStatus));
            if (isConnected()) {
                this.mDataNetworkCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataNetwork$$ExternalSyntheticLambda21
                    @Override // java.lang.Runnable
                    public final void run() {
                        DataNetwork.this.lambda$updateDataNetwork$7();
                    }
                });
            }
        }
        if (dataCallResponse.getAddresses().isEmpty()) {
            loge("no address for ifname=" + dataCallResponse.getInterfaceName());
        } else {
            for (LinkAddress linkAddress : dataCallResponse.getAddresses()) {
                if (!linkAddress.getAddress().isAnyLocalAddress()) {
                    logv("addr/pl=" + linkAddress.getAddress() + "/" + linkAddress.getPrefixLength());
                    linkProperties.addLinkAddress(linkAddress);
                }
            }
        }
        if (!dataCallResponse.getDnsAddresses().isEmpty()) {
            for (InetAddress inetAddress : dataCallResponse.getDnsAddresses()) {
                if (!inetAddress.isAnyLocalAddress()) {
                    linkProperties.addDnsServer(inetAddress);
                }
            }
        } else {
            loge("Empty dns response");
        }
        if (!dataCallResponse.getPcscfAddresses().isEmpty()) {
            Iterator it = dataCallResponse.getPcscfAddresses().iterator();
            while (it.hasNext()) {
                linkProperties.addPcscfServer((InetAddress) it.next());
            }
        }
        int mtuV4 = dataCallResponse.getMtuV4() > 0 ? dataCallResponse.getMtuV4() : dataCallResponse.getMtu();
        if (mtuV4 <= 0) {
            if (this.mDataProfile.getApnSetting() != null) {
                mtuV4 = this.mDataProfile.getApnSetting().getMtuV4();
            }
            if (mtuV4 <= 0) {
                mtuV4 = this.mDataConfigManager.getDefaultMtu();
            }
        }
        int mtuV6 = dataCallResponse.getMtuV6() > 0 ? dataCallResponse.getMtuV6() : dataCallResponse.getMtu();
        if (mtuV6 <= 0) {
            if (this.mDataProfile.getApnSetting() != null) {
                mtuV6 = this.mDataProfile.getApnSetting().getMtuV6();
            }
            if (mtuV6 <= 0) {
                mtuV6 = this.mDataConfigManager.getDefaultMtu();
            }
        }
        for (InetAddress inetAddress2 : dataCallResponse.getGatewayAddresses()) {
            linkProperties.addRoute(new RouteInfo(null, inetAddress2, null, 1, inetAddress2 instanceof Inet6Address ? mtuV6 : mtuV4));
        }
        linkProperties.setMtu(Math.max(mtuV4, mtuV6));
        ((IOplusDataManager) OplusTelephonyFactory.getInstance().getFeature(IOplusDataManager.DEFAULT, new Object[0])).oemCheckSetMtu(this.mDataProfile.getApnSetting(), linkProperties, this.mPhone);
        if (this.mDataProfile.getApnSetting() != null && !TextUtils.isEmpty(this.mDataProfile.getApnSetting().getProxyAddressAsString())) {
            int proxyPort = this.mDataProfile.getApnSetting().getProxyPort();
            if (proxyPort == -1) {
                proxyPort = 8080;
            }
            linkProperties.setHttpProxy(ProxyInfo.buildDirectProxy(this.mDataProfile.getApnSetting().getProxyAddressAsString(), proxyPort));
        }
        linkProperties.setTcpBufferSizes(this.mTcpBufferSizes);
        this.mNetworkSliceInfo = dataCallResponse.getSliceInfo();
        this.mTrafficDescriptors.clear();
        this.mTrafficDescriptors.addAll(dataCallResponse.getTrafficDescriptors());
        this.mDefaultQos = dataCallResponse.getDefaultQos();
        HashSet hashSet = new HashSet(dataCallResponse.getQosBearerSessions());
        if (hashSet.size() != this.mQosBearerSessions.size() || !hashSet.containsAll(this.mQosBearerSessions)) {
            this.mDataNetworkCallback.onQosSessionsChanged(dataCallResponse.getQosBearerSessions());
        }
        updateQosBearerSessions(dataCallResponse.getQosBearerSessions());
        if (!linkProperties.equals(this.mLinkProperties)) {
            if ((isConnected() || isHandoverInProgress()) && !isLinkPropertiesCompatible(this.mLinkProperties, linkProperties)) {
                logl("updateDataNetwork: Incompatible link properties detected. Re-create the network agent. Changed from " + this.mLinkProperties + " to " + linkProperties);
                this.mLinkProperties = linkProperties;
                recreateNetworkAgent();
            } else {
                this.mLinkProperties = linkProperties;
                log("sendLinkProperties " + this.mLinkProperties);
                this.mNetworkAgent.sendLinkProperties(this.mLinkProperties);
            }
        }
        updateNetworkCapabilities();
        updateValidationStatus(dataCallResponse.getNetworkValidationStatus());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateDataNetwork$7() {
        this.mDataNetworkCallback.onLinkStatusChanged(this, this.mLinkStatus);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateQosBearerSessions(@NonNull List<QosBearerSession> list) {
        log("updateQosBearerSessions: " + list);
        this.mQosBearerSessions.clear();
        this.mQosBearerSessions.addAll(list);
        QosCallbackTracker qosCallbackTracker = this.mQosCallbackTracker;
        if (qosCallbackTracker != null) {
            qosCallbackTracker.updateSessions(this.mQosBearerSessions);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void validateDataCallResponse(@Nullable DataCallResponse dataCallResponse, int i) {
        int protocol;
        if (dataCallResponse == null || dataCallResponse.getLinkStatus() == 0) {
            return;
        }
        int cause = dataCallResponse.getCause();
        if (cause == 0) {
            if (TextUtils.isEmpty(dataCallResponse.getInterfaceName()) || dataCallResponse.getAddresses().isEmpty() || dataCallResponse.getLinkStatus() < -1 || dataCallResponse.getLinkStatus() > 2 || dataCallResponse.getProtocolType() < -1 || dataCallResponse.getProtocolType() > 5 || dataCallResponse.getHandoverFailureMode() < -1 || dataCallResponse.getHandoverFailureMode() > 3) {
                loge("Invalid DataCallResponse:" + dataCallResponse);
                reportAnomaly("Invalid DataCallResponse detected", "1f273e9d-b09c-46eb-ad1c-421d01f61164");
            }
            NetworkRegistrationInfo networkRegistrationInfo = getNetworkRegistrationInfo();
            if (i == -1 || this.mDataProfile.getApnSetting() == null || networkRegistrationInfo == null || !networkRegistrationInfo.isInService()) {
                return;
            }
            boolean z = i == 5;
            boolean z2 = networkRegistrationInfo.getNetworkRegistrationState() == 5;
            if (z == z2) {
                if (z2) {
                    protocol = this.mDataProfile.getApnSetting().getRoamingProtocol();
                } else {
                    protocol = this.mDataProfile.getApnSetting().getProtocol();
                }
                String str = this.mTransport == 1 ? "RIL" : "IWLAN data service";
                if (protocol == 0) {
                    if (dataCallResponse.getAddresses().stream().noneMatch(new Predicate() { // from class: com.android.internal.telephony.data.DataNetwork$$ExternalSyntheticLambda22
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            boolean lambda$validateDataCallResponse$8;
                            lambda$validateDataCallResponse$8 = DataNetwork.lambda$validateDataCallResponse$8((LinkAddress) obj);
                            return lambda$validateDataCallResponse$8;
                        }
                    })) {
                        loge("Invalid DataCallResponse. Requested IPv4 but didn't get an IPv4 address." + dataCallResponse);
                        reportAnomaly(str + " reported mismatched IP type. Requested IPv4 but didn't get an IPv4 address.", "7744f920-fb64-4db0-ba47-de0eae485a82");
                        return;
                    }
                    return;
                }
                if (protocol == 1 && dataCallResponse.getAddresses().stream().noneMatch(new Predicate() { // from class: com.android.internal.telephony.data.DataNetwork$$ExternalSyntheticLambda23
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        boolean lambda$validateDataCallResponse$9;
                        lambda$validateDataCallResponse$9 = DataNetwork.lambda$validateDataCallResponse$9((LinkAddress) obj);
                        return lambda$validateDataCallResponse$9;
                    }
                })) {
                    loge("Invalid DataCallResponse. Requested IPv6 but didn't get an IPv6 address." + dataCallResponse);
                    reportAnomaly(str + " reported mismatched IP type. Requested IPv6 but didn't get an IPv6 address.", "7744f920-fb64-4db0-ba47-de0eae485a82");
                    return;
                }
                return;
            }
            return;
        }
        if (DataFailCause.isFailCauseExisting(cause)) {
            return;
        }
        loge("Invalid DataFailCause in " + dataCallResponse);
        reportAnomaly("Invalid DataFailCause: (0x" + Integer.toHexString(cause) + ")", "6b264f28-9f58-4cbd-9e0e-d7624ba30879");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$validateDataCallResponse$8(LinkAddress linkAddress) {
        return linkAddress.getAddress() instanceof Inet4Address;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$validateDataCallResponse$9(LinkAddress linkAddress) {
        return linkAddress.getAddress() instanceof Inet6Address;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDeactivateResponse(int i) {
        logl("onDeactivateResponse: resultCode=" + DataServiceCallback.resultCodeToString(i));
        IOplusDataManager iOplusDataManager = (IOplusDataManager) OplusTelephonyFactory.getInstance().getFeature(IOplusDataManager.DEFAULT, new Object[0]);
        if (iOplusDataManager != null) {
            iOplusDataManager.sendDataEventBroadcastUst(3, 0, null);
        }
        if (i == 4) {
            log("Remove network since deactivate request returned an error.");
            this.mFailCause = 65537;
            transitionTo(this.mDisconnectedState);
        } else if (this.mPhone.getHalVersion(1).less(RIL.RADIO_HAL_VERSION_2_0)) {
            log("Remove network on deactivate data response on old HAL " + this.mPhone.getHalVersion(1));
            this.mFailCause = 65540;
            transitionTo(this.mDisconnectedState);
        }
    }

    /* renamed from: tearDown, reason: merged with bridge method [inline-methods] */
    public void lambda$tearDownWhenConditionMet$10(@TearDownReason int i) {
        if (getCurrentState() == null || isDisconnected()) {
            return;
        }
        this.mTearDownReason = i;
        sendMessage(obtainMessage(7, i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onTearDown(@TearDownReason int i) {
        logl("onTearDown: reason=" + tearDownReasonToString(i));
        if (i == 1 && isConnected() && (this.mNetworkCapabilities.hasCapability(4) || this.mNetworkCapabilities.hasCapability(12))) {
            this.mDataNetworkCallback.onTrackNetworkUnwanted(this);
        }
        int replaceTearDownReason = this.mOplusDataNetwork.replaceTearDownReason(i);
        this.mDataServiceManagers.get(this.mTransport).deactivateDataCall(this.mCid.get(this.mTransport), replaceTearDownReason, obtainMessage(19));
        this.mDataCallSessionStats.setDeactivateDataCallReason(replaceTearDownReason);
        this.mInvokedDataDeactivation = true;
        if (this.mTransport == 1) {
            ((IOplusDataManager) OplusTelephonyFactory.getInstance().getFeature(IOplusDataManager.DEFAULT, new Object[0])).deactivateDataCall(this.mPhone, this.mCid.get(this.mTransport));
        }
    }

    public boolean shouldDelayImsTearDownDueToInCall() {
        NetworkCapabilities networkCapabilities;
        return (!this.mDataConfigManager.isImsDelayTearDownUntilVoiceCallEndEnabled() || (networkCapabilities = this.mNetworkCapabilities) == null || !networkCapabilities.hasCapability(4) || this.mPhone.getImsPhone() == null || this.mPhone.getImsPhone().getCallTracker().getState() == PhoneConstants.State.IDLE) ? false : true;
    }

    @Nullable
    public Runnable tearDownWhenConditionMet(@TearDownReason final int i, long j) {
        if (getCurrentState() == null || isDisconnected() || isDisconnecting()) {
            loge("tearDownWhenConditionMet: Not in the right state. State=" + getCurrentState());
            return null;
        }
        logl("tearDownWhenConditionMet: reason=" + tearDownReasonToString(i) + ", timeout=" + j + "ms.");
        sendMessage(21, i, (int) j);
        return new Runnable() { // from class: com.android.internal.telephony.data.DataNetwork$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                DataNetwork.this.lambda$tearDownWhenConditionMet$10(i);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDataStateChanged(int i, @NonNull List<DataCallResponse> list) {
        logv("onDataStateChanged: " + list);
        int i2 = this.mTransport;
        if (i != i2 || this.mCid.get(i2) == -1 || isDisconnected()) {
            return;
        }
        DataCallResponse orElse = list.stream().filter(new Predicate() { // from class: com.android.internal.telephony.data.DataNetwork$$ExternalSyntheticLambda19
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$onDataStateChanged$11;
                lambda$onDataStateChanged$11 = DataNetwork.this.lambda$onDataStateChanged$11((DataCallResponse) obj);
                return lambda$onDataStateChanged$11;
            }
        }).findFirst().orElse(null);
        if (orElse != null) {
            if (!orElse.equals(this.mDataCallResponse)) {
                log("onDataStateChanged: " + orElse);
                validateDataCallResponse(orElse, -1);
                this.mDataCallResponse = orElse;
                if (orElse.getLinkStatus() != 0) {
                    updateDataNetwork(this.mDataServiceManagers.get(this.mTransport).appendQosParamsToDataCallResponseIfNeeded(this.mCid.get(this.mTransport), this.mDataProfile, orElse));
                    notifyPreciseDataConnectionState();
                } else {
                    log("onDataStateChanged: PDN inactive reported by " + AccessNetworkConstants.transportTypeToString(this.mTransport) + " data service.");
                    this.mFailCause = this.mEverConnected ? orElse.getCause() : 65547;
                    this.mRetryDelayMillis = -1L;
                    transitionTo(this.mDisconnectedState);
                }
            }
        } else {
            log("onDataStateChanged: PDN disconnected reported by " + AccessNetworkConstants.transportTypeToString(this.mTransport) + " data service.");
            this.mFailCause = 65540;
            this.mRetryDelayMillis = -1L;
            transitionTo(this.mDisconnectedState);
        }
        if (this.mTransport == 1) {
            ((IOplusDataManager) OplusTelephonyFactory.getInstance().getFeature(IOplusDataManager.DEFAULT, new Object[0])).onDataStateChanged((ArrayList) list, this.mPhone);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onDataStateChanged$11(DataCallResponse dataCallResponse) {
        return this.mCid.get(this.mTransport) == dataCallResponse.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onCarrierConfigUpdated() {
        log("onCarrierConfigUpdated");
        updateBandwidthFromDataConfig();
        updateTcpBufferSizes();
        updateMeteredAndCongested();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onBandwidthUpdatedFromModem(@NonNull List<LinkCapacityEstimate> list) {
        Objects.requireNonNull(list);
        if (list.isEmpty()) {
            return;
        }
        Iterator<LinkCapacityEstimate> it = list.iterator();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            LinkCapacityEstimate next = it.next();
            if (next.getType() == 2) {
                i = next.getUplinkCapacityKbps();
                i2 = next.getDownlinkCapacityKbps();
                break;
            } else if (next.getType() == 0 || next.getType() == 1) {
                i += next.getUplinkCapacityKbps();
                i2 += next.getDownlinkCapacityKbps();
            } else {
                loge("Invalid LinkCapacityEstimate type " + next.getType());
            }
        }
        onBandwidthUpdated(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onBandwidthUpdated(int i, int i2) {
        log("onBandwidthUpdated: downlinkBandwidthKbps=" + i2 + ", uplinkBandwidthKbps=" + i);
        NetworkBandwidth bandwidthForNetworkType = this.mDataConfigManager.getBandwidthForNetworkType(this.mTelephonyDisplayInfo);
        if (i2 == -1) {
            i2 = bandwidthForNetworkType.downlinkBandwidthKbps;
        }
        if (i == -1) {
            i = bandwidthForNetworkType.uplinkBandwidthKbps;
        }
        this.mNetworkBandwidth = new NetworkBandwidth(i2, Math.min(i, i2));
        updateNetworkCapabilities();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDisplayInfoChanged() {
        this.mTelephonyDisplayInfo = this.mPhone.getDisplayInfoController().getTelephonyDisplayInfo();
        updateBandwidthFromDataConfig();
        updateTcpBufferSizes();
        updateMeteredAndCongested();
    }

    private void updateBandwidthFromDataConfig() {
        if (this.mDataConfigManager.getBandwidthEstimateSource() != 2) {
            return;
        }
        log("updateBandwidthFromDataConfig");
        this.mNetworkBandwidth = this.mDataConfigManager.getBandwidthForNetworkType(this.mTelephonyDisplayInfo);
        updateNetworkCapabilities();
    }

    private void updateTcpBufferSizes() {
        log("updateTcpBufferSizes");
        this.mTcpBufferSizes = this.mDataConfigManager.getTcpConfigString(this.mTelephonyDisplayInfo);
        LinkProperties linkProperties = new LinkProperties(this.mLinkProperties);
        linkProperties.setTcpBufferSizes(this.mTcpBufferSizes);
        if (linkProperties.equals(this.mLinkProperties)) {
            return;
        }
        this.mLinkProperties = linkProperties;
        log("sendLinkProperties " + this.mLinkProperties);
        this.mNetworkAgent.sendLinkProperties(this.mLinkProperties);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateMeteredAndCongested() {
        boolean z;
        int networkType = this.mTelephonyDisplayInfo.getNetworkType();
        int overrideNetworkType = this.mTelephonyDisplayInfo.getOverrideNetworkType();
        boolean z2 = true;
        if (overrideNetworkType == 1 || overrideNetworkType == 2) {
            networkType = 19;
        } else if (overrideNetworkType == 3 || overrideNetworkType == 5) {
            networkType = 20;
        }
        log("updateMeteredAndCongested: networkType=" + TelephonyManager.getNetworkTypeName(networkType));
        boolean isTempNotMeteredSupportedByCarrier = this.mDataConfigManager.isTempNotMeteredSupportedByCarrier();
        boolean z3 = this.mTempNotMeteredSupported;
        boolean z4 = false;
        if (isTempNotMeteredSupportedByCarrier != z3) {
            this.mTempNotMeteredSupported = !z3;
            log("updateMeteredAndCongested: mTempNotMeteredSupported changed to " + this.mTempNotMeteredSupported);
            z = true;
        } else {
            z = false;
        }
        if (this.mDataConfigManager.isNetworkTypeUnmetered(this.mTelephonyDisplayInfo, this.mPhone.getServiceState()) && (this.mDataNetworkController.getUnmeteredOverrideNetworkTypes().contains(Integer.valueOf(networkType)) || isNetworkTypeUnmetered(networkType))) {
            z4 = true;
        }
        if (z4 != this.mTempNotMetered) {
            this.mTempNotMetered = z4;
            log("updateMeteredAndCongested: mTempNotMetered changed to " + this.mTempNotMetered);
            z = true;
        }
        boolean contains = this.mDataNetworkController.getCongestedOverrideNetworkTypes().contains(Integer.valueOf(networkType));
        boolean z5 = this.mCongested;
        if (contains != z5) {
            this.mCongested = !z5;
            log("updateMeteredAndCongested: mCongested changed to " + this.mCongested);
        } else {
            z2 = z;
        }
        if (z2) {
            updateNetworkCapabilities();
        }
        if (this.mTempNotMetered && isInternetSupported()) {
            this.mDataCallSessionStats.onUnmeteredUpdate(networkType);
        }
    }

    private boolean isNetworkTypeUnmetered(int i) {
        List<SubscriptionPlan> subscriptionPlans = this.mDataNetworkController.getSubscriptionPlans();
        if (subscriptionPlans.isEmpty()) {
            return false;
        }
        Set set = (Set) Arrays.stream(TelephonyManager.getAllNetworkTypes()).boxed().collect(Collectors.toSet());
        boolean z = true;
        for (SubscriptionPlan subscriptionPlan : subscriptionPlans) {
            if (((Set) Arrays.stream(subscriptionPlan.getNetworkTypes()).boxed().collect(Collectors.toSet())).containsAll(set)) {
                if (subscriptionPlan.getDataLimitBytes() != Long.MAX_VALUE) {
                    z = false;
                }
            } else if (i != 0) {
                for (int i2 : subscriptionPlan.getNetworkTypes()) {
                    if (i2 == i) {
                        return subscriptionPlan.getDataLimitBytes() == Long.MAX_VALUE;
                    }
                }
            } else {
                continue;
            }
        }
        return z;
    }

    public int getId() {
        return this.mCid.get(this.mTransport);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getDataNetworkType() {
        return getDataNetworkType(this.mTransport);
    }

    private int getDataNetworkType(int i) {
        NetworkRegistrationInfo networkRegistrationInfo;
        IOplusDataNetworkController iOplusDataNetworkController = (IOplusDataNetworkController) OplusTelephonyFactory.getFeatureFromCache(this.mPhone.getPhoneId(), IOplusDataNetworkController.DEFAULT);
        if (iOplusDataNetworkController == null || iOplusDataNetworkController.getTurboSS() == null || i != 1 || (networkRegistrationInfo = iOplusDataNetworkController.getTurboSS().getNetworkRegistrationInfo(2, i)) == null) {
            if (i == 2) {
                return 18;
            }
            NetworkRegistrationInfo networkRegistrationInfo2 = this.mPhone.getServiceState().getNetworkRegistrationInfo(2, i);
            if (networkRegistrationInfo2 != null) {
                return networkRegistrationInfo2.getAccessNetworkTechnology();
            }
            return 0;
        }
        int accessNetworkTechnology = networkRegistrationInfo.getAccessNetworkTechnology();
        log("getTurboSS network type: " + accessNetworkTechnology);
        return accessNetworkTechnology;
    }

    public int getLinkStatus() {
        return this.mLinkStatus;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateNetworkScore(boolean z) {
        if (this.mNetworkScore.getKeepConnectedReason() != z) {
            NetworkScore build = new NetworkScore.Builder().setKeepConnectedReason(z ? 1 : 0).build();
            this.mNetworkScore = build;
            this.mNetworkAgent.sendNetworkScore(build);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public NetworkRegistrationInfo getNetworkRegistrationInfo() {
        NetworkRegistrationInfo networkRegistrationInfo = this.mPhone.getServiceStateTracker().getServiceState().getNetworkRegistrationInfo(2, this.mTransport);
        if (networkRegistrationInfo != null) {
            return networkRegistrationInfo;
        }
        loge("Can't get network registration info for " + AccessNetworkConstants.transportTypeToString(this.mTransport));
        return null;
    }

    public int getApnTypeNetworkCapability() {
        if (!this.mAttachedNetworkRequestList.isEmpty()) {
            return this.mAttachedNetworkRequestList.get(0).getApnTypeNetworkCapability();
        }
        Stream<Integer> filter = Arrays.stream(getNetworkCapabilities().getCapabilities()).boxed().filter(new Predicate() { // from class: com.android.internal.telephony.data.DataNetwork$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$getApnTypeNetworkCapability$12;
                lambda$getApnTypeNetworkCapability$12 = DataNetwork.lambda$getApnTypeNetworkCapability$12((Integer) obj);
                return lambda$getApnTypeNetworkCapability$12;
            }
        });
        DataConfigManager dataConfigManager = this.mDataConfigManager;
        Objects.requireNonNull(dataConfigManager);
        return filter.max(Comparator.comparingInt(new DataNetwork$$ExternalSyntheticLambda1(dataConfigManager))).orElse(-1).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getApnTypeNetworkCapability$12(Integer num) {
        return DataUtils.networkCapabilityToApnType(num.intValue()) != 0;
    }

    public int getPriority() {
        if (!this.mAttachedNetworkRequestList.isEmpty()) {
            return this.mAttachedNetworkRequestList.get(0).getPriority();
        }
        Stream<Integer> boxed = Arrays.stream(getNetworkCapabilities().getCapabilities()).boxed();
        final DataConfigManager dataConfigManager = this.mDataConfigManager;
        Objects.requireNonNull(dataConfigManager);
        return ((Integer) boxed.map(new Function() { // from class: com.android.internal.telephony.data.DataNetwork$$ExternalSyntheticLambda5
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Integer.valueOf(DataConfigManager.this.getNetworkCapabilityPriority(((Integer) obj).intValue()));
            }
        }).max(new Comparator() { // from class: com.android.internal.telephony.data.DataNetwork$$ExternalSyntheticLambda6
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Integer.compare(((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        }).orElse(0)).intValue();
    }

    @NonNull
    public DataNetworkController.NetworkRequestList getAttachedNetworkRequestList() {
        return this.mAttachedNetworkRequestList;
    }

    public boolean isConnecting() {
        return getCurrentState() == this.mConnectingState;
    }

    public boolean isConnected() {
        return getCurrentState() == this.mConnectedState;
    }

    public boolean isDisconnecting() {
        return getCurrentState() == this.mDisconnectingState;
    }

    public boolean isDisconnected() {
        return getCurrentState() == this.mDisconnectedState;
    }

    public boolean isHandoverInProgress() {
        return getCurrentState() == this.mHandoverState;
    }

    public boolean isSuspended() {
        return getState() == 3;
    }

    public int getTransport() {
        return this.mTransport;
    }

    private int getState() {
        if (getCurrentState() == null || isDisconnected()) {
            return 0;
        }
        if (isConnecting()) {
            return 1;
        }
        if (isConnected()) {
            return this.mSuspended ? 3 : 2;
        }
        if (isDisconnecting()) {
            return 4;
        }
        return isHandoverInProgress() ? 5 : -1;
    }

    public boolean isInternetSupported() {
        return this.mNetworkCapabilities.hasCapability(12);
    }

    public boolean isEmergencySupl() {
        return this.mDataAllowedReason == DataEvaluation.DataAllowedReason.EMERGENCY_SUPL;
    }

    private PreciseDataConnectionState getPreciseDataConnectionState() {
        int state = getState();
        IOplusDataManager iOplusDataManager = (IOplusDataManager) OplusTelephonyFactory.getInstance().getFeature(IOplusDataManager.DEFAULT, new Object[0]);
        if (((IOplusCallManager) OplusTelephonyFactory.getInstance().getFeature(IOplusCallManager.DEFAULT, new Object[0])).isOtherPhoneInCall(this.mPhone) && Build.isQcomPlatform()) {
            if (iOplusDataManager.isDSDSMode(this.mPhone.getContext())) {
                state = 3;
            } else if (iOplusDataManager.isDSDAMode(this.mPhone.getContext()) && isConnected()) {
                state = 2;
            }
        }
        return new PreciseDataConnectionState.Builder().setTransportType(this.mTransport).setId(this.mCid.get(this.mTransport)).setNetworkAgentId(this.mNetworkAgent.getId()).setState(state).setApnSetting(this.mDataProfile.getApnSetting()).setLinkProperties(this.mLinkProperties).setNetworkType(getDataNetworkType()).setFailCause(this.mFailCause).setDefaultQos(this.mDefaultQos).setNetworkValidationStatus(this.mNetworkValidationStatus).build();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void notifyPreciseDataConnectionState() {
        PreciseDataConnectionState preciseDataConnectionState = getPreciseDataConnectionState();
        PreciseDataConnectionState preciseDataConnectionState2 = this.mPreciseDataConnectionState;
        if (preciseDataConnectionState2 != null && preciseDataConnectionState2.getState() == preciseDataConnectionState.getState() && this.mPreciseDataConnectionState.getNetworkValidationStatus() == preciseDataConnectionState.getNetworkValidationStatus() && this.mPreciseDataConnectionState.getNetId() == preciseDataConnectionState.getNetId()) {
            return;
        }
        this.mPreciseDataConnectionState = preciseDataConnectionState;
        logv("notifyPreciseDataConnectionState=" + preciseDataConnectionState);
        this.mPhone.notifyDataConnection(preciseDataConnectionState);
    }

    public boolean startHandover(int i, @Nullable DataRetryManager.DataHandoverRetryEntry dataHandoverRetryEntry) {
        if (getCurrentState() != null && !isDisconnected() && !isDisconnecting()) {
            sendMessage(obtainMessage(25, 0, i, dataHandoverRetryEntry));
            return true;
        }
        if (dataHandoverRetryEntry != null) {
            dataHandoverRetryEntry.setState(4);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onStartHandover(int i, @Nullable DataRetryManager.DataHandoverRetryEntry dataHandoverRetryEntry) {
        if (this.mTransport == i) {
            log("onStartHandover: The network is already on " + AccessNetworkConstants.transportTypeToString(this.mTransport) + ", handover is not needed.");
            if (dataHandoverRetryEntry != null) {
                dataHandoverRetryEntry.setState(4);
                return;
            }
            return;
        }
        boolean dataRoamingFromRegistration = this.mPhone.getServiceState().getDataRoamingFromRegistration();
        boolean z = this.mPhone.getDataRoamingEnabled() || (dataRoamingFromRegistration && !this.mPhone.getServiceState().getDataRoaming());
        this.mHandoverDataProfile = this.mDataProfile;
        int dataNetworkType = getDataNetworkType(i);
        if (dataNetworkType != 0 && !this.mAttachedNetworkRequestList.isEmpty()) {
            DataProfile dataProfileForNetworkRequest = this.mDataNetworkController.getDataProfileManager().getDataProfileForNetworkRequest(this.mAttachedNetworkRequestList.get(0), dataNetworkType, this.mPhone.getServiceState().isUsingNonTerrestrialNetwork(), this.mDataNetworkController.isEsimBootStrapProvisioningActivated(), false);
            if (Build.isMtkPlatform()) {
                if (dataProfileForNetworkRequest != null && dataProfileForNetworkRequest.getApnSetting() != null && this.mDataProfile.getApnSetting() != null && TextUtils.equals(dataProfileForNetworkRequest.getApnSetting().getApnName(), this.mDataProfile.getApnSetting().getApnName()) && !dataProfileForNetworkRequest.equals(this.mDataProfile)) {
                    this.mHandoverDataProfile = dataProfileForNetworkRequest;
                    log("Used different data profile for handover. " + this.mDataProfile);
                }
            } else if (dataProfileForNetworkRequest != null) {
                this.mHandoverDataProfile = dataProfileForNetworkRequest;
                log("Used different data profile for handover. " + this.mDataProfile);
            }
        }
        DataProfile replaceDataProfileIfNeeded = this.mOplusDataNetwork.replaceDataProfileIfNeeded(this.mHandoverDataProfile, this.mDataNetworkController.getProfileID(getApnTypeNetworkCapability()));
        logl("Start handover from " + AccessNetworkConstants.transportTypeToString(this.mTransport) + " to " + AccessNetworkConstants.transportTypeToString(i));
        this.mDataServiceManagers.get(i).setupDataCall(DataUtils.networkTypeToAccessNetworkType(getDataNetworkType(i)), replaceDataProfileIfNeeded, dataRoamingFromRegistration, z, 3, this.mLinkProperties, this.mPduSessionId, this.mNetworkSliceInfo, this.mHandoverDataProfile.getTrafficDescriptor(), true, obtainMessage(15, dataHandoverRetryEntry));
        this.mDataNetworkValidationStats.onHandoverAttempted();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onHandoverResponse(int i, @Nullable DataCallResponse dataCallResponse, @Nullable DataRetryManager.DataHandoverRetryEntry dataHandoverRetryEntry) {
        logl("onHandoverResponse: resultCode=" + DataServiceCallback.resultCodeToString(i) + ", response=" + dataCallResponse);
        this.mFailCause = getFailCauseFromDataCallResponse(i, dataCallResponse);
        validateDataCallResponse(dataCallResponse, -1);
        if (this.mFailCause == 0) {
            this.mDataServiceManagers.get(this.mTransport).deactivateDataCall(this.mCid.get(this.mTransport), 3, null);
            this.mTransport = DataUtils.getTargetTransport(this.mTransport);
            StringBuilder sb = new StringBuilder();
            sb.append("DN-");
            sb.append(this.mInitialNetworkAgentId);
            sb.append("-");
            sb.append(this.mTransport == 1 ? "C" : "I");
            String sb2 = sb.toString();
            this.mLogTag = sb2;
            this.mOplusDataNetwork.updateLogTag(sb2);
            this.mDataProfile = this.mHandoverDataProfile;
            updateDataNetwork(dataCallResponse);
            if (this.mTransport != 1) {
                unregisterForWwanEvents();
            } else {
                registerForWwanEvents();
            }
            if (dataHandoverRetryEntry != null) {
                dataHandoverRetryEntry.setState(3);
            }
            this.mDataNetworkCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataNetwork$$ExternalSyntheticLambda17
                @Override // java.lang.Runnable
                public final void run() {
                    DataNetwork.this.lambda$onHandoverResponse$13();
                }
            });
        } else {
            this.mDataServiceManagers.get(this.mTransport).cancelHandover(this.mCid.get(this.mTransport), obtainMessage(27));
            sendMessageDelayed(12, this.mDataConfigManager.getNetworkHandoverTimeoutMs());
            final long retryDurationMillis = dataCallResponse != null ? dataCallResponse.getRetryDurationMillis() : -1L;
            final int handoverFailureMode = dataCallResponse != null ? dataCallResponse.getHandoverFailureMode() : -1;
            if (dataHandoverRetryEntry != null) {
                dataHandoverRetryEntry.setState(2);
            }
            this.mDataNetworkCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataNetwork$$ExternalSyntheticLambda18
                @Override // java.lang.Runnable
                public final void run() {
                    DataNetwork.this.lambda$onHandoverResponse$14(retryDurationMillis, handoverFailureMode);
                }
            });
            trackHandoverFailure(dataCallResponse != null ? dataCallResponse.getCause() : this.mFailCause);
        }
        transitionTo(this.mConnectedState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onHandoverResponse$13() {
        this.mDataNetworkCallback.onHandoverSucceeded(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onHandoverResponse$14(long j, int i) {
        this.mDataNetworkCallback.onHandoverFailed(this, this.mFailCause, j, i);
    }

    private void trackHandoverFailure(int i) {
        this.mDataCallSessionStats.onHandoverFailure(i, getDataNetworkType(), getDataNetworkType(DataUtils.getTargetTransport(this.mTransport)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onPcoDataChanged(@NonNull PcoData pcoData) {
        log("onPcoDataChanged: " + pcoData);
        this.mDataNetworkCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataNetwork$$ExternalSyntheticLambda20
            @Override // java.lang.Runnable
            public final void run() {
                DataNetwork.this.lambda$onPcoDataChanged$15();
            }
        });
        if (this.mDataProfile.getApnSetting() != null) {
            Iterator it = this.mDataProfile.getApnSetting().getApnTypes().iterator();
            while (it.hasNext()) {
                int intValue = ((Integer) it.next()).intValue();
                Intent intent = new Intent("android.telephony.action.CARRIER_SIGNAL_PCO_VALUE");
                intent.putExtra("android.telephony.extra.APN_TYPE", intValue);
                intent.putExtra("android.telephony.extra.APN_PROTOCOL", ApnSetting.getProtocolIntFromString(pcoData.bearerProto));
                intent.putExtra("android.telephony.extra.PCO_ID", pcoData.pcoId);
                intent.putExtra("android.telephony.extra.PCO_VALUE", pcoData.contents);
                this.mPhone.getCarrierSignalAgent().notifyCarrierSignalReceivers(intent);
            }
            ((IOplusDataNetworkController) OplusTelephonyFactory.getFeatureFromCache(this.mPhone.getPhoneId(), IOplusDataNetworkController.DEFAULT)).handlePcoStateUsv(this.mDataProfile, pcoData);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onPcoDataChanged$15() {
        this.mDataNetworkCallback.onPcoDataChanged(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onPcoDataReceived(@NonNull PcoData pcoData) {
        log("onPcoDataReceived: " + pcoData);
        PcoData put = this.mPcoData.computeIfAbsent(Integer.valueOf(pcoData.cid), new Function() { // from class: com.android.internal.telephony.data.DataNetwork$$ExternalSyntheticLambda7
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                Map lambda$onPcoDataReceived$16;
                lambda$onPcoDataReceived$16 = DataNetwork.lambda$onPcoDataReceived$16((Integer) obj);
                return lambda$onPcoDataReceived$16;
            }
        }).put(Integer.valueOf(pcoData.pcoId), pcoData);
        if (getId() == -1 || pcoData.cid != getId() || Objects.equals(put, pcoData)) {
            return;
        }
        onPcoDataChanged(pcoData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Map lambda$onPcoDataReceived$16(Integer num) {
        return new ArrayMap();
    }

    public int getLastKnownDataNetworkType() {
        return this.mLastKnownDataNetworkType;
    }

    public boolean getLastKnownRoamingState() {
        return this.mLastKnownRoamingState;
    }

    @NonNull
    public Map<Integer, PcoData> getPcoData() {
        int i = this.mTransport;
        if (i == 2 || this.mCid.get(i) == -1) {
            return Collections.emptyMap();
        }
        return this.mPcoData.getOrDefault(Integer.valueOf(this.mCid.get(this.mTransport)), Collections.emptyMap());
    }

    private VcnNetworkPolicyResult getVcnPolicy(NetworkCapabilities networkCapabilities) {
        VcnManager vcnManager = this.mVcnManager;
        if (vcnManager == null) {
            return null;
        }
        return vcnManager.applyVcnNetworkPolicy(networkCapabilities, getLinkProperties());
    }

    public boolean hasNetworkCapabilityInNetworkRequests(final int i) {
        return this.mAttachedNetworkRequestList.stream().anyMatch(new Predicate() { // from class: com.android.internal.telephony.data.DataNetwork$$ExternalSyntheticLambda4
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$hasNetworkCapabilityInNetworkRequests$17;
                lambda$hasNetworkCapabilityInNetworkRequests$17 = DataNetwork.lambda$hasNetworkCapabilityInNetworkRequests$17(i, (TelephonyNetworkRequest) obj);
                return lambda$hasNetworkCapabilityInNetworkRequests$17;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$hasNetworkCapabilityInNetworkRequests$17(int i, TelephonyNetworkRequest telephonyNetworkRequest) {
        return telephonyNetworkRequest.hasCapability(i);
    }

    public void requestNetworkValidation(@NonNull Consumer<Integer> consumer) {
        sendMessage(28, consumer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleDataNetworkValidationRequest(@NonNull Consumer<Integer> consumer) {
        if (this.mNetworkValidationResultCodeCallback != null) {
            loge("requestNetworkValidation: previous networkValidationRequest is in progress.");
            Objects.requireNonNull(consumer);
            FunctionalUtils.ignoreRemoteException(new DataNetwork$$ExternalSyntheticLambda8(consumer)).accept(3);
        } else {
            this.mNetworkValidationResultCodeCallback = consumer;
            this.mDataServiceManagers.get(this.mTransport).requestNetworkValidation(this.mCid.get(this.mTransport), obtainMessage(29));
            this.mDataNetworkValidationStats.onRequestNetworkValidation(this.mDataProfile.getApnSetting() != null ? this.mDataProfile.getApnSetting().getApnTypeBitmask() : 0);
            log("handleDataNetworkValidationRequest, network validation requested");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleErrorDataNetworkValidationRequest(@NonNull Consumer<Integer> consumer) {
        loge("handleErrorDataNetworkValidationRequest: DataNetwork is not in Connected state");
        Objects.requireNonNull(consumer);
        FunctionalUtils.ignoreRemoteException(new DataNetwork$$ExternalSyntheticLambda8(consumer)).accept(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleDataNetworkValidationRequestResultCode(int i) {
        if (this.mNetworkValidationResultCodeCallback != null) {
            log("handleDataNetworkValidationRequestResultCode, resultCode:" + DataServiceCallback.resultCodeToString(i));
            Consumer<Integer> consumer = this.mNetworkValidationResultCodeCallback;
            Objects.requireNonNull(consumer);
            FunctionalUtils.ignoreRemoteException(new DataNetwork$$ExternalSyntheticLambda8(consumer)).accept(Integer.valueOf(i));
            this.mNetworkValidationResultCodeCallback = null;
        }
    }

    private void updateValidationStatus(int i) {
        if (this.mFlags.networkValidation()) {
            if (this.mNetworkValidationStatus != i) {
                log("updateValidationStatus:" + PreciseDataConnectionState.networkValidationStatusToString(i));
                this.mNetworkValidationStatus = i;
            }
            this.mDataNetworkValidationStats.onUpdateNetworkValidationState(this.mNetworkValidationStatus, getDataNetworkType());
        }
    }

    @NonNull
    public static String tearDownReasonToString(@TearDownReason int i) {
        switch (i) {
            case 0:
                return "NONE";
            case 1:
                return "CONNECTIVITY_SERVICE_UNWANTED";
            case 2:
                return "SIM_REMOVAL";
            case 3:
                return "AIRPLANE_MODE_ON";
            case 4:
                return "DATA_DISABLED";
            case 5:
                return "TEAR_DOWN_REASON_NO_LIVE_REQUEST";
            case 6:
                return "TEAR_DOWN_REASON_RAT_NOT_ALLOWED";
            case 7:
                return "TEAR_DOWN_REASON_ROAMING_DISABLED";
            case 8:
                return "TEAR_DOWN_REASON_CONCURRENT_VOICE_DATA_NOT_ALLOWED";
            case 9:
                return "TEAR_DOWN_REASON_SERVICE_OPTION_NOT_SUPPORTED";
            case 10:
                return "TEAR_DOWN_REASON_DATA_SERVICE_NOT_READY";
            case 11:
                return "TEAR_DOWN_REASON_POWER_OFF_BY_CARRIER";
            case 12:
                return "TEAR_DOWN_REASON_DATA_STALL";
            case 13:
                return "TEAR_DOWN_REASON_HANDOVER_FAILED";
            case 14:
                return "TEAR_DOWN_REASON_HANDOVER_NOT_ALLOWED";
            case 15:
                return "TEAR_DOWN_REASON_VCN_REQUESTED";
            case 16:
                return "TEAR_DOWN_REASON_VOPS_NOT_SUPPORTED";
            case 17:
                return "TEAR_DOWN_REASON_DEFAULT_DATA_UNSELECTED";
            case 18:
                return "TEAR_DOWN_REASON_NOT_IN_SERVICE";
            case 19:
                return "TEAR_DOWN_REASON_DATA_CONFIG_NOT_READY";
            case 20:
                return "TEAR_DOWN_REASON_PENDING_TEAR_DOWN_ALL";
            case 21:
                return "TEAR_DOWN_REASON_NO_SUITABLE_DATA_PROFILE";
            case 22:
                return "TEAR_DOWN_REASON_CDMA_EMERGENCY_CALLBACK_MODE";
            case 23:
                return "TEAR_DOWN_REASON_RETRY_SCHEDULED";
            case 24:
                return "TEAR_DOWN_REASON_DATA_THROTTLED";
            case 25:
                return "TEAR_DOWN_REASON_DATA_PROFILE_INVALID";
            case 26:
                return "TEAR_DOWN_REASON_DATA_PROFILE_NOT_PREFERRED";
            case 27:
                return "TEAR_DOWN_REASON_NOT_ALLOWED_BY_POLICY";
            case 28:
                return "TEAR_DOWN_REASON_ILLEGAL_STATE";
            case 29:
                return "TEAR_DOWN_REASON_ONLY_ALLOWED_SINGLE_NETWORK";
            case 30:
                return "TEAR_DOWN_REASON_PREFERRED_DATA_SWITCHED";
            case 31:
                return "TEAR_DOWN_REASON_DATA_LIMIT_REACHED";
            case 32:
                return "TEAR_DOWN_REASON_DATA_NETWORK_TRANSPORT_NOT_ALLOWED";
            default:
                return "UNKNOWN(" + i + ")";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public static String eventToString(int i) {
        switch (i) {
            case 1:
                return "EVENT_DATA_CONFIG_UPDATED";
            case 2:
                return "EVENT_ATTACH_NETWORK_REQUEST";
            case 3:
                return "EVENT_DETACH_NETWORK_REQUEST";
            case 4:
                return "EVENT_RADIO_NOT_AVAILABLE";
            case 5:
                return "EVENT_ALLOCATE_PDU_SESSION_ID_RESPONSE";
            case 6:
                return "EVENT_SETUP_DATA_NETWORK_RESPONSE";
            case 7:
                return "EVENT_TEAR_DOWN_NETWORK";
            case 8:
                return "EVENT_DATA_STATE_CHANGED";
            case 9:
                return "EVENT_DATA_NETWORK_TYPE_REG_STATE_CHANGED";
            case 10:
                return "EVENT_DETACH_ALL_NETWORK_REQUESTS";
            case 11:
                return "EVENT_BANDWIDTH_ESTIMATE_FROM_MODEM_CHANGED";
            case 12:
                return "EVENT_CANCEL_HANDOVER_NO_RESPONSE";
            case 13:
                return "EVENT_DISPLAY_INFO_CHANGED";
            case 14:
            default:
                return "Unknown(" + i + ")";
            case 15:
                return "EVENT_HANDOVER_RESPONSE";
            case 16:
                return "EVENT_SUBSCRIPTION_PLAN_OVERRIDE";
            case 17:
                return "EVENT_PCO_DATA_RECEIVED";
            case 18:
                return "EVENT_CARRIER_PRIVILEGED_UIDS_CHANGED";
            case 19:
                return "EVENT_DEACTIVATE_DATA_NETWORK_RESPONSE";
            case 20:
                return "EVENT_STUCK_IN_TRANSIENT_STATE";
            case 21:
                return "EVENT_WAITING_FOR_TEARING_DOWN_CONDITION_MET";
            case 22:
                return "EVENT_VOICE_CALL_STARTED";
            case 23:
                return "EVENT_VOICE_CALL_ENDED";
            case 24:
                return "EVENT_CSS_INDICATOR_CHANGED";
            case 25:
                return "EVENT_NOTIFY_HANDOVER_STARTED";
            case 26:
                return "EVENT_NOTIFY_HANDOVER_STARTED_RESPONSE";
            case 27:
                return "EVENT_NOTIFY_HANDOVER_CANCELLED_RESPONSE";
            case 28:
                return "EVENT_DATA_NETWORK_VALIDATION_REQUESTED";
            case 29:
                return "EVENT_DATA_NETWORK_VALIDATION_RESPONSE";
        }
    }

    @Override // com.android.internal.telephony.StateMachine
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[DataNetwork: ");
        sb.append(this.mLogTag);
        sb.append(", ");
        sb.append(this.mDataProfile.getApnSetting() != null ? this.mDataProfile.getApnSetting().getApnName() : null);
        sb.append(", state=");
        sb.append(getCurrentState() != null ? getCurrentState().getName() : null);
        sb.append("]");
        return sb.toString();
    }

    @NonNull
    public String name() {
        return this.mLogTag;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reportAnomaly(@NonNull String str, @NonNull String str2) {
        logl(str);
        AnomalyReporter.reportAnomaly(UUID.fromString(str2), str, this.mPhone.getCarrierId());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.android.internal.telephony.StateMachine
    public void log(@NonNull String str) {
        String str2;
        String str3 = this.mLogTag;
        StringBuilder sb = new StringBuilder();
        if (getCurrentState() != null) {
            str2 = getCurrentState().getName() + ": ";
        } else {
            str2 = PhoneConfigurationManager.SSSS;
        }
        sb.append(str2);
        sb.append(str);
        Rlog.d(str3, sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.android.internal.telephony.StateMachine
    public void loge(@NonNull String str) {
        String str2;
        String str3 = this.mLogTag;
        StringBuilder sb = new StringBuilder();
        if (getCurrentState() != null) {
            str2 = getCurrentState().getName() + ": ";
        } else {
            str2 = PhoneConfigurationManager.SSSS;
        }
        sb.append(str2);
        sb.append(str);
        Rlog.e(str3, sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logl(@NonNull String str) {
        String str2;
        log(str);
        LocalLog localLog = this.mLocalLog;
        StringBuilder sb = new StringBuilder();
        if (getCurrentState() != null) {
            str2 = getCurrentState().getName() + ": ";
        } else {
            str2 = PhoneConfigurationManager.SSSS;
        }
        sb.append(str2);
        sb.append(str);
        localLog.log(sb.toString());
    }

    @Override // com.android.internal.telephony.StateMachine
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        AndroidUtilIndentingPrintWriter androidUtilIndentingPrintWriter = new AndroidUtilIndentingPrintWriter(printWriter, "  ");
        super.dump(fileDescriptor, androidUtilIndentingPrintWriter, strArr);
        androidUtilIndentingPrintWriter.println("Tag: " + name());
        androidUtilIndentingPrintWriter.increaseIndent();
        androidUtilIndentingPrintWriter.println("mSubId=" + this.mSubId);
        androidUtilIndentingPrintWriter.println("mTransport=" + AccessNetworkConstants.transportTypeToString(this.mTransport));
        androidUtilIndentingPrintWriter.println("mLastKnownDataNetworkType=" + TelephonyManager.getNetworkTypeName(this.mLastKnownDataNetworkType));
        androidUtilIndentingPrintWriter.println("WWAN cid=" + this.mCid.get(1));
        androidUtilIndentingPrintWriter.println("WLAN cid=" + this.mCid.get(2));
        androidUtilIndentingPrintWriter.println("mNetworkScore=" + this.mNetworkScore);
        androidUtilIndentingPrintWriter.println("mDataAllowedReason=" + this.mDataAllowedReason);
        androidUtilIndentingPrintWriter.println("mPduSessionId=" + this.mPduSessionId);
        androidUtilIndentingPrintWriter.println("mDataProfile=" + this.mDataProfile);
        androidUtilIndentingPrintWriter.println("mNetworkCapabilities=" + this.mNetworkCapabilities);
        androidUtilIndentingPrintWriter.println("mLinkProperties=" + this.mLinkProperties);
        androidUtilIndentingPrintWriter.println("mNetworkSliceInfo=" + this.mNetworkSliceInfo);
        androidUtilIndentingPrintWriter.println("mNetworkBandwidth=" + this.mNetworkBandwidth);
        androidUtilIndentingPrintWriter.println("mTcpBufferSizes=" + this.mTcpBufferSizes);
        androidUtilIndentingPrintWriter.println("mTelephonyDisplayInfo=" + this.mTelephonyDisplayInfo);
        androidUtilIndentingPrintWriter.println("mTempNotMeteredSupported=" + this.mTempNotMeteredSupported);
        androidUtilIndentingPrintWriter.println("mTempNotMetered=" + this.mTempNotMetered);
        androidUtilIndentingPrintWriter.println("mCongested=" + this.mCongested);
        androidUtilIndentingPrintWriter.println("mSuspended=" + this.mSuspended);
        androidUtilIndentingPrintWriter.println("mDataCallResponse=" + this.mDataCallResponse);
        androidUtilIndentingPrintWriter.println("mFailCause=" + DataFailCause.toString(this.mFailCause));
        androidUtilIndentingPrintWriter.println("mAdministratorUids=" + Arrays.toString(this.mAdministratorUids));
        androidUtilIndentingPrintWriter.println("mCarrierServicePackageUid=" + this.mCarrierServicePackageUid);
        androidUtilIndentingPrintWriter.println("mEverConnected=" + this.mEverConnected);
        androidUtilIndentingPrintWriter.println("mInvokedDataDeactivation=" + this.mInvokedDataDeactivation);
        androidUtilIndentingPrintWriter.println("Attached network requests:");
        androidUtilIndentingPrintWriter.increaseIndent();
        Iterator<TelephonyNetworkRequest> it = this.mAttachedNetworkRequestList.iterator();
        while (it.hasNext()) {
            androidUtilIndentingPrintWriter.println(it.next());
        }
        androidUtilIndentingPrintWriter.decreaseIndent();
        androidUtilIndentingPrintWriter.println("mQosBearerSessions=" + this.mQosBearerSessions);
        this.mNetworkAgent.dump(fileDescriptor, androidUtilIndentingPrintWriter, strArr);
        androidUtilIndentingPrintWriter.println("Local logs:");
        androidUtilIndentingPrintWriter.increaseIndent();
        this.mLocalLog.dump(fileDescriptor, androidUtilIndentingPrintWriter, strArr);
        androidUtilIndentingPrintWriter.decreaseIndent();
        androidUtilIndentingPrintWriter.decreaseIndent();
        androidUtilIndentingPrintWriter.println("---------------");
    }

    public IOplusDataNetwork getOplusDataNetwork() {
        return this.mOplusDataNetwork;
    }

    public IDataNetworkWrapper getWrapper() {
        return this.mDnWrapper;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class DataNetworkWrapper implements IDataNetworkWrapper {
        public DataNetworkWrapper() {
        }

        @Override // com.android.internal.telephony.data.IDataNetworkWrapper
        public void oplusRequestSetupData() {
            DataNetwork.this.sendMessage(100);
        }

        @Override // com.android.internal.telephony.data.IDataNetworkWrapper
        public void oplusRequestUpdateSuspendState() {
            DataNetwork.this.updateSuspendState();
        }

        @Override // com.android.internal.telephony.data.IDataNetworkWrapper
        public void oplusRequestTearDown(int i) {
            DataNetwork.this.onTearDown(i);
        }

        @Override // com.android.internal.telephony.data.IDataNetworkWrapper
        public void oplusRequestUpdateLinkProperities(LinkProperties linkProperties) {
            if (DataNetwork.this.mNetworkAgent != null) {
                DataNetwork.this.mNetworkAgent.sendLinkProperties(linkProperties);
            }
        }

        @Override // com.android.internal.telephony.data.IDataNetworkWrapper
        public void oplusNotifyVoiceCallEvent() {
            DataNetwork.this.mOplusDataNetwork.notifyVoiceCallEvent();
        }

        @Override // com.android.internal.telephony.data.IDataNetworkWrapper
        public int getNetId() {
            return DataNetwork.this.mInitialNetworkAgentId;
        }

        @Override // com.android.internal.telephony.data.IDataNetworkWrapper
        public int getPhoneId() {
            return DataNetwork.this.mPhone.getPhoneId();
        }

        @Override // com.android.internal.telephony.data.IDataNetworkWrapper
        public void updateQosBearerSessions(List<QosBearerSession> list) {
            DataNetwork.this.updateQosBearerSessions(list);
        }
    }
}
