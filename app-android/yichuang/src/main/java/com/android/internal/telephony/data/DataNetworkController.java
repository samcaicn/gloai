package com.android.internal.telephony.data;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.app.usage.NetworkStats;
import android.app.usage.NetworkStatsManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.LinkProperties;
import android.net.NetworkCapabilities;
import android.net.NetworkPolicyManager;
import android.net.NetworkRequest;
import android.net.NetworkTemplate;
import android.net.Uri;
import android.os.AsyncResult;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.telecom.TelecomManager;
import android.telephony.AccessNetworkConstants;
import android.telephony.AnomalyReporter;
import android.telephony.DataFailCause;
import android.telephony.DataSpecificRegistrationInfo;
import android.telephony.NetworkRegistrationInfo;
import android.telephony.PcoData;
import android.telephony.ServiceState;
import android.telephony.SubscriptionManager;
import android.telephony.SubscriptionPlan;
import android.telephony.TelephonyManager;
import android.telephony.TelephonyRegistryManager;
import android.telephony.data.ApnSetting;
import android.telephony.data.DataCallResponse;
import android.telephony.data.DataProfile;
import android.telephony.data.QosBearerSession;
import android.telephony.ims.ImsException;
import android.telephony.ims.ImsManager;
import android.telephony.ims.ImsReasonInfo;
import android.telephony.ims.ImsRegistrationAttributes;
import android.telephony.ims.ImsStateCallback;
import android.telephony.ims.RegistrationManager;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.AndroidUtilIndentingPrintWriter;
import com.android.internal.telephony.CallFailCause;
import com.android.internal.telephony.IOplusDataManager;
import com.android.internal.telephony.LocalLog;
import com.android.internal.telephony.OplusTelephonyFactory;
import com.android.internal.telephony.Phone;
import com.android.internal.telephony.PhoneConfigurationManager;
import com.android.internal.telephony.PhoneConstants;
import com.android.internal.telephony.SlidingWindowEventCounter;
import com.android.internal.telephony.TelephonyCapabilities;
import com.android.internal.telephony.TelephonyComponentFactory;
import com.android.internal.telephony.data.AccessNetworksManager;
import com.android.internal.telephony.data.DataConfigManager;
import com.android.internal.telephony.data.DataEvaluation;
import com.android.internal.telephony.data.DataNetwork;
import com.android.internal.telephony.data.DataNetworkController;
import com.android.internal.telephony.data.DataProfileManager;
import com.android.internal.telephony.data.DataRetryManager;
import com.android.internal.telephony.data.DataSettingsManager;
import com.android.internal.telephony.data.DataStallRecoveryManager;
import com.android.internal.telephony.data.LinkBandwidthEstimator;
import com.android.internal.telephony.flags.FeatureFlags;
import com.android.internal.telephony.ims.ImsResolver;
import com.android.internal.telephony.subscription.SubscriptionInfoInternal;
import com.android.internal.telephony.subscription.SubscriptionManagerService;
import com.android.internal.telephony.util.TelephonyUtils;
import com.android.internal.util.FunctionalUtils;
import com.android.telephony.Rlog;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.IntPredicate;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class DataNetworkController extends Handler {
    private static final long GUARD_TIMER_INTERVAL_TO_QUERY_DATA_USAGE_API_STATS_MILLIS;
    private static final long REEVALUATE_PREFERRED_TRANSPORT_DELAY_MILLIS;
    private static final long REEVALUATE_UNSATISFIED_NETWORK_REQUESTS_AFTER_CALL_END_DELAY_MILLIS;
    private static final long REEVALUATE_UNSATISFIED_NETWORK_REQUESTS_AFTER_DETACHED_DELAY_MILLIS;
    private static final long REEVALUATE_UNSATISFIED_NETWORK_REQUESTS_TAC_CHANGED_DELAY_MILLIS;
    private static final Collection<Integer> SUPPORTED_IMS_FEATURES = List.of(1, 2);

    @NonNull
    private final AccessNetworksManager mAccessNetworksManager;

    @NonNull
    private final NetworkRequestList mAllNetworkRequestList;
    private boolean mAnyDataNetworkExisting;
    private long mBootStrapSimTotalDataUsageBytes;
    private long mBootstrapSimLastDataUsageQueryTime;

    @NonNull
    private final Set<Integer> mCongestedOverrideNetworkTypes;

    @NonNull
    private Set<DataNetwork> mConnectedInternetNetworks;
    private int mDataActivity;

    @NonNull
    private final DataConfigManager mDataConfigManager;

    @NonNull
    private final Set<DataNetworkControllerCallback> mDataNetworkControllerCallbacks;
    private IOplusDataNetworkController mDataNetworkControllerImpl;

    @NonNull
    private final List<DataNetwork> mDataNetworkList;

    @NonNull
    private final DataProfileManager mDataProfileManager;

    @NonNull
    private final DataRetryManager mDataRetryManager;

    @NonNull
    private final SparseBooleanArray mDataServiceBound;

    @NonNull
    private final SparseArray<DataServiceManager> mDataServiceManagers;

    @NonNull
    private final DataSettingsManager mDataSettingsManager;

    @NonNull
    private final DataStallRecoveryManager mDataStallRecoveryManager;
    private DataNetworkCWrapper mDnWrapper;

    @NonNull
    private final FeatureFlags mFeatureFlags;
    private int mImsDataNetworkState;

    @NonNull
    private final SparseArray<String> mImsFeaturePackageName;

    @NonNull
    private final SparseArray<RegistrationManager.RegistrationCallback> mImsFeatureRegistrationCallbacks;

    @NonNull
    private final ImsManager mImsManager;

    @NonNull
    private final SparseArray<ImsStateCallback> mImsStateCallbacks;

    @NonNull
    private SlidingWindowEventCounter mImsThrottleCounter;
    private final BroadcastReceiver mIntentReceiver;
    private int mInternetDataNetworkState;
    private int mInternetLinkStatus;
    private boolean mIsSrvccHandoverInProcess;
    private boolean mLastImsOperationIsRelease;
    private int[] mLastReleasedImsRequestCapabilities;
    private final LocalLog mLocalLog;
    private final String mLogTag;

    @NonNull
    private final NetworkPolicyManager mNetworkPolicyManager;

    @NonNull
    private SlidingWindowEventCounter mNetworkUnwantedCounter;
    private boolean mNrAdvancedCapableByPco;

    @NonNull
    private final Map<DataNetwork, Runnable> mPendingImsDeregDataNetworks;
    private final Phone mPhone;

    @NonNull
    private final List<DataNetwork> mPreviousConnectedDataNetworkList;
    private boolean mPsRestricted;

    @NonNull
    private final Set<Integer> mRegisteredImsFeatures;

    @NonNull
    private ServiceState mServiceState;

    @NonNull
    private SlidingWindowEventCounter mSetupDataCallWlanFailureCounter;

    @NonNull
    private SlidingWindowEventCounter mSetupDataCallWwanFailureCounter;
    private int mSimState;
    private int mSubId;

    @NonNull
    private final List<SubscriptionPlan> mSubscriptionPlans;

    @NonNull
    private final TelecomManager mTelecomManager;

    @NonNull
    private final Set<Integer> mUnmeteredOverrideNetworkTypes;

    private void logv(@NonNull String str) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int getProfileID(int i) {
        if (i == 0) {
            return 1001;
        }
        int i2 = 1;
        if (i == 1) {
            return 1002;
        }
        if (i != 2) {
            i2 = 3;
            if (i != 3) {
                if (i == 4) {
                    return 2;
                }
                if (i == 5) {
                    return 4;
                }
                if (i == 9) {
                    return 1005;
                }
                if (i == 10) {
                    return 1004;
                }
                if (i == 23) {
                    return CallFailCause.CDMA_ACCESS_BLOCKED;
                }
                if (i == 30) {
                    return CallFailCause.CDMA_NOT_EMERGENCY;
                }
                if (i != 31) {
                    return 0;
                }
                return CallFailCause.CDMA_PREEMPTED;
            }
        }
        return i2;
    }

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        REEVALUATE_PREFERRED_TRANSPORT_DELAY_MILLIS = timeUnit.toMillis(3L);
        TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
        REEVALUATE_UNSATISFIED_NETWORK_REQUESTS_AFTER_CALL_END_DELAY_MILLIS = timeUnit2.toMillis(500L);
        REEVALUATE_UNSATISFIED_NETWORK_REQUESTS_TAC_CHANGED_DELAY_MILLIS = timeUnit2.toMillis(100L);
        REEVALUATE_UNSATISFIED_NETWORK_REQUESTS_AFTER_DETACHED_DELAY_MILLIS = timeUnit.toMillis(1L);
        GUARD_TIMER_INTERVAL_TO_QUERY_DATA_USAGE_API_STATS_MILLIS = timeUnit.toMillis(1L);
    }

    private boolean hasCalling() {
        if (TelephonyCapabilities.minimalTelephonyCdmCheck(this.mFeatureFlags)) {
            return this.mPhone.getContext().getPackageManager().hasSystemFeature("android.hardware.telephony.calling");
        }
        return true;
    }

    @VisibleForTesting
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static class NetworkRequestList extends LinkedList<TelephonyNetworkRequest> {
        public NetworkRequestList() {
        }

        public NetworkRequestList(@NonNull NetworkRequestList networkRequestList) {
            addAll(networkRequestList);
        }

        public NetworkRequestList(@NonNull List<TelephonyNetworkRequest> list) {
            addAll(list);
        }

        public NetworkRequestList(@NonNull TelephonyNetworkRequest telephonyNetworkRequest) {
            this();
            add(telephonyNetworkRequest);
        }

        @Override // java.util.LinkedList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque, java.util.Queue
        public boolean add(@NonNull TelephonyNetworkRequest telephonyNetworkRequest) {
            int i = 0;
            while (i < size()) {
                TelephonyNetworkRequest telephonyNetworkRequest2 = get(i);
                if (telephonyNetworkRequest2.equals(telephonyNetworkRequest)) {
                    return false;
                }
                if (telephonyNetworkRequest.getPriority() > telephonyNetworkRequest2.getPriority()) {
                    break;
                }
                i++;
            }
            super.add(i, (int) telephonyNetworkRequest);
            return true;
        }

        @Override // java.util.LinkedList, java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public void add(int i, @NonNull TelephonyNetworkRequest telephonyNetworkRequest) {
            throw new UnsupportedOperationException("Insertion to certain position is illegal.");
        }

        @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
        public boolean addAll(Collection<? extends TelephonyNetworkRequest> collection) {
            Iterator<? extends TelephonyNetworkRequest> it = collection.iterator();
            while (it.hasNext()) {
                add(it.next());
            }
            return true;
        }

        @Nullable
        public TelephonyNetworkRequest get(@NonNull int[] iArr) {
            for (int i = 0; i < size(); i++) {
                TelephonyNetworkRequest telephonyNetworkRequest = get(i);
                if (((Set) Arrays.stream(telephonyNetworkRequest.getCapabilities()).boxed().collect(Collectors.toSet())).containsAll(Arrays.stream(iArr).boxed().toList())) {
                    return telephonyNetworkRequest;
                }
            }
            return null;
        }

        public boolean hasNetworkRequestsFromPackage(@NonNull String str) {
            Iterator<TelephonyNetworkRequest> it = iterator();
            while (it.hasNext()) {
                if (str.equals(it.next().getNativeNetworkRequest().getRequestorPackageName())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("[NetworkRequestList: size=");
            sb.append(size());
            if (size() > 0) {
                str = ", leading by " + get(0);
            } else {
                str = PhoneConfigurationManager.SSSS;
            }
            sb.append(str);
            sb.append("]");
            return sb.toString();
        }

        @NonNull
        public String toStringSimplified() {
            if (size() > 0) {
                return DataUtils.networkCapabilitiesToString(get(0).getCapabilities()) + "-" + DataUtils.connectivityTransportsToString(get(0).getTransportTypes());
            }
            return PhoneConfigurationManager.SSSS;
        }

        public void dump(AndroidUtilIndentingPrintWriter androidUtilIndentingPrintWriter) {
            androidUtilIndentingPrintWriter.increaseIndent();
            Iterator<TelephonyNetworkRequest> it = iterator();
            while (it.hasNext()) {
                androidUtilIndentingPrintWriter.println(it.next());
            }
            androidUtilIndentingPrintWriter.decreaseIndent();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static class DataNetworkControllerCallback extends DataCallback {
        public void onAnyDataNetworkExistingChanged(boolean z) {
        }

        public void onConnectedInternetDataNetworksChanged(@NonNull Set<DataNetwork> set) {
        }

        public void onDataNetworkConnected(int i, @NonNull DataProfile dataProfile) {
        }

        public void onDataServiceBound(int i) {
        }

        public void onInternetDataNetworkValidationStatusChanged(int i) {
        }

        public void onNrAdvancedCapableByPcoChanged(boolean z) {
        }

        public void onPhysicalLinkStatusChanged(int i) {
        }

        public void onQosSessionsChanged(@NonNull List<QosBearerSession> list) {
        }

        public void onSimStateChanged(int i) {
        }

        public void onSubscriptionPlanOverride() {
        }

        public DataNetworkControllerCallback(@NonNull Executor executor) {
            super(executor);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static class HandoverRule {
        public static final int RULE_TYPE_ALLOWED = 1;
        public static final int RULE_TYPE_DISALLOWED = 2;
        public final boolean isOnlyForRoaming;

        @NonNull
        public final Set<Integer> networkCapabilities;

        @NonNull
        public final Set<Integer> sourceAccessNetworks;

        @NonNull
        public final Set<Integer> targetAccessNetworks;
        public final int type;

        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
        public @interface HandoverRuleType {
        }

        public HandoverRule(@NonNull String str) {
            char c;
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("illegal rule " + str);
            }
            Set<Integer> emptySet = Collections.emptySet();
            String lowerCase = str.trim().toLowerCase(Locale.ROOT);
            String[] split = lowerCase.split("\\s*,\\s*");
            int length = split.length;
            Set<Integer> set = null;
            char c2 = 0;
            Set<Integer> set2 = null;
            int i = 0;
            int i2 = 0;
            boolean z = false;
            while (i < length) {
                String[] split2 = split[i].trim().split("\\s*=\\s*");
                if (split2.length != 2) {
                    throw new IllegalArgumentException("illegal rule " + lowerCase + ", tokens=" + Arrays.toString(split2));
                }
                String trim = split2[c2].trim();
                String trim2 = split2[1].trim();
                try {
                    switch (trim.hashCode()) {
                        case -1487597642:
                            if (trim.equals("capabilities")) {
                                c = 3;
                                break;
                            }
                            break;
                        case -896505829:
                            if (trim.equals("source")) {
                                c = 0;
                                break;
                            }
                            break;
                        case -880905839:
                            if (trim.equals("target")) {
                                c = 1;
                                break;
                            }
                            break;
                        case 3575610:
                            if (trim.equals("type")) {
                                c = 2;
                                break;
                            }
                            break;
                        case 1366973465:
                            if (trim.equals("roaming")) {
                                c = 4;
                                break;
                            }
                            break;
                    }
                    c = 65535;
                    if (c == 0) {
                        set = (Set) Arrays.stream(trim2.split("\\s*\\|\\s*")).map(new DataNetworkController$HandoverRule$$ExternalSyntheticLambda0()).map(new Function() { // from class: com.android.internal.telephony.data.DataNetworkController$HandoverRule$$ExternalSyntheticLambda1
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                return Integer.valueOf(AccessNetworkConstants.AccessNetworkType.fromString((String) obj));
                            }
                        }).collect(Collectors.toSet());
                    } else if (c == 1) {
                        set2 = (Set) Arrays.stream(trim2.split("\\s*\\|\\s*")).map(new DataNetworkController$HandoverRule$$ExternalSyntheticLambda0()).map(new Function() { // from class: com.android.internal.telephony.data.DataNetworkController$HandoverRule$$ExternalSyntheticLambda1
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                return Integer.valueOf(AccessNetworkConstants.AccessNetworkType.fromString((String) obj));
                            }
                        }).collect(Collectors.toSet());
                    } else if (c == 2) {
                        Locale locale = Locale.ROOT;
                        if (trim2.toLowerCase(locale).equals("allowed")) {
                            i2 = 1;
                        } else {
                            if (!trim2.toLowerCase(locale).equals("disallowed")) {
                                throw new IllegalArgumentException("unexpected rule type " + trim2);
                            }
                            i2 = 2;
                        }
                    } else if (c == 3) {
                        emptySet = DataUtils.getNetworkCapabilitiesFromString(trim2);
                    } else if (c == 4) {
                        z = Boolean.parseBoolean(trim2);
                    } else {
                        throw new IllegalArgumentException("unexpected key " + trim);
                    }
                    i++;
                    c2 = 0;
                } catch (Exception e) {
                    e.printStackTrace();
                    throw new IllegalArgumentException("illegal rule \"" + lowerCase + "\", e=" + e);
                }
            }
            if (set == null || set2 == null || set.isEmpty() || set2.isEmpty()) {
                throw new IllegalArgumentException("Need to specify both source and target. \"" + lowerCase + "\"");
            }
            if (set.contains(0) && i2 != 2) {
                throw new IllegalArgumentException("Unknown access network can be only specified in the disallowed rule. \"" + lowerCase + "\"");
            }
            if (set2.contains(0)) {
                throw new IllegalArgumentException("Target access networks contains unknown. \"" + lowerCase + "\"");
            }
            if (i2 == 0) {
                throw new IllegalArgumentException("Rule type is not specified correctly. \"" + lowerCase + "\"");
            }
            if (emptySet != null && emptySet.contains(-1)) {
                throw new IllegalArgumentException("Network capabilities contains unknown. \"" + lowerCase + "\"");
            }
            if (!set.contains(5) && !set2.contains(5)) {
                throw new IllegalArgumentException("IWLAN must be specified in either source or target access networks.\"" + lowerCase + "\"");
            }
            this.sourceAccessNetworks = set;
            this.targetAccessNetworks = set2;
            this.type = i2;
            this.networkCapabilities = emptySet;
            this.isOnlyForRoaming = z;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("[HandoverRule: type=");
            sb.append(this.type == 1 ? "allowed" : "disallowed");
            sb.append(", source=");
            sb.append((String) this.sourceAccessNetworks.stream().map(new Function() { // from class: com.android.internal.telephony.data.DataNetworkController$HandoverRule$$ExternalSyntheticLambda2
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return AccessNetworkConstants.AccessNetworkType.toString(((Integer) obj).intValue());
                }
            }).collect(Collectors.joining("|")));
            sb.append(", target=");
            sb.append((String) this.targetAccessNetworks.stream().map(new Function() { // from class: com.android.internal.telephony.data.DataNetworkController$HandoverRule$$ExternalSyntheticLambda2
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return AccessNetworkConstants.AccessNetworkType.toString(((Integer) obj).intValue());
                }
            }).collect(Collectors.joining("|")));
            sb.append(", isRoaming=");
            sb.append(this.isOnlyForRoaming);
            sb.append(", capabilities=");
            sb.append(DataUtils.networkCapabilitiesToString(this.networkCapabilities));
            sb.append("]");
            return sb.toString();
        }
    }

    public DataNetworkController(@NonNull Phone phone, @NonNull Looper looper, @NonNull FeatureFlags featureFlags) {
        super(looper);
        this.mBootStrapSimTotalDataUsageBytes = 0L;
        this.mBootstrapSimLastDataUsageQueryTime = 0L;
        this.mLocalLog = new LocalLog(128);
        this.mDataServiceManagers = new SparseArray<>();
        this.mSubId = -1;
        this.mSubscriptionPlans = new ArrayList();
        this.mUnmeteredOverrideNetworkTypes = new ArraySet();
        this.mCongestedOverrideNetworkTypes = new ArraySet();
        this.mAllNetworkRequestList = new NetworkRequestList();
        this.mDataNetworkList = new ArrayList();
        this.mPreviousConnectedDataNetworkList = new ArrayList();
        this.mInternetDataNetworkState = 0;
        this.mConnectedInternetNetworks = new HashSet();
        this.mImsDataNetworkState = 0;
        this.mInternetLinkStatus = -1;
        this.mDataNetworkControllerCallbacks = new ArraySet();
        this.mPsRestricted = false;
        this.mNrAdvancedCapableByPco = false;
        this.mIsSrvccHandoverInProcess = false;
        this.mDataServiceBound = new SparseBooleanArray();
        this.mSimState = 0;
        this.mDataActivity = 0;
        this.mImsStateCallbacks = new SparseArray<>();
        this.mRegisteredImsFeatures = new ArraySet();
        this.mImsFeaturePackageName = new SparseArray<>();
        this.mPendingImsDeregDataNetworks = new ArrayMap();
        this.mImsFeatureRegistrationCallbacks = new SparseArray<>();
        this.mIntentReceiver = new BroadcastReceiver() { // from class: com.android.internal.telephony.data.DataNetworkController.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                boolean z;
                String action = intent.getAction();
                int hashCode = action.hashCode();
                if (hashCode != -1157582292) {
                    if (hashCode == 657207618 && action.equals("android.telephony.action.SIM_CARD_STATE_CHANGED")) {
                        z = false;
                    }
                    z = -1;
                } else {
                    if (action.equals("android.telephony.action.SIM_APPLICATION_STATE_CHANGED")) {
                        z = true;
                    }
                    z = -1;
                }
                if ((!z || z) && DataNetworkController.this.mPhone.getPhoneId() == intent.getIntExtra("android.telephony.extra.SLOT_INDEX", -1)) {
                    int intExtra = intent.getIntExtra("android.telephony.extra.SIM_STATE", 0);
                    DataNetworkController dataNetworkController = DataNetworkController.this;
                    dataNetworkController.sendMessage(dataNetworkController.obtainMessage(9, intExtra, 0));
                }
            }
        };
        this.mDnWrapper = new DataNetworkCWrapper();
        this.mPhone = phone;
        this.mFeatureFlags = featureFlags;
        this.mLogTag = "DNC-" + phone.getPhoneId();
        log("DataNetworkController created.");
        this.mDataNetworkControllerImpl = (IOplusDataNetworkController) OplusTelephonyFactory.getInstance().getFeature(IOplusDataNetworkController.DEFAULT, phone);
        OplusTelephonyFactory.getInstance().getFeature(IOplusDataConfigManager.DEFAULT, phone);
        OplusTelephonyFactory.getInstance().getFeature(IOplusDataProfileManager.DEFAULT, phone);
        OplusTelephonyFactory.getInstance().getFeature(IOplusDataRetryManager.DEFAULT, phone);
        AccessNetworksManager accessNetworksManager = phone.getAccessNetworksManager();
        this.mAccessNetworksManager = accessNetworksManager;
        for (int i : accessNetworksManager.getAvailableTransports()) {
            this.mDataServiceManagers.put(i, new DataServiceManager(this.mPhone, looper, i));
        }
        DataConfigManager dataConfigManager = new DataConfigManager(this.mPhone, looper, featureFlags);
        this.mDataConfigManager = dataConfigManager;
        this.mImsThrottleCounter = new SlidingWindowEventCounter(dataConfigManager.getAnomalyImsReleaseRequestThreshold().timeWindow, dataConfigManager.getAnomalyImsReleaseRequestThreshold().eventNumOccurrence);
        this.mNetworkUnwantedCounter = new SlidingWindowEventCounter(dataConfigManager.getAnomalyNetworkUnwantedThreshold().timeWindow, dataConfigManager.getAnomalyNetworkUnwantedThreshold().eventNumOccurrence);
        this.mSetupDataCallWlanFailureCounter = new SlidingWindowEventCounter(dataConfigManager.getAnomalySetupDataCallThreshold().timeWindow, dataConfigManager.getAnomalySetupDataCallThreshold().eventNumOccurrence);
        this.mSetupDataCallWwanFailureCounter = new SlidingWindowEventCounter(dataConfigManager.getAnomalySetupDataCallThreshold().timeWindow, dataConfigManager.getAnomalySetupDataCallThreshold().eventNumOccurrence);
        this.mDataSettingsManager = TelephonyComponentFactory.getInstance().inject(DataSettingsManager.class.getName()).makeDataSettingsManager(this.mPhone, this, this.mFeatureFlags, looper, new DataSettingsManager.DataSettingsManagerCallback(new DataNetworkController$$ExternalSyntheticLambda3(this)) { // from class: com.android.internal.telephony.data.DataNetworkController.2
            @Override // com.android.internal.telephony.data.DataSettingsManager.DataSettingsManagerCallback
            public void onDataEnabledChanged(boolean z, int i2, @NonNull String str) {
                DataNetworkController.this.logl("onDataEnabledChanged: enabled=" + z);
                DataNetworkController dataNetworkController = DataNetworkController.this;
                dataNetworkController.sendMessage(dataNetworkController.obtainMessage(z ? 5 : 16, DataEvaluation.DataEvaluationReason.DATA_ENABLED_CHANGED));
                DataNetworkController.this.mDataNetworkControllerImpl.onDataEnabledChanged(z, i2);
            }

            @Override // com.android.internal.telephony.data.DataSettingsManager.DataSettingsManagerCallback
            public void onDataEnabledOverrideChanged(boolean z, int i2) {
                DataNetworkController.this.logl("onDataEnabledOverrideChanged: enabled=" + z);
                DataNetworkController dataNetworkController = DataNetworkController.this;
                dataNetworkController.sendMessage(dataNetworkController.obtainMessage(z ? 5 : 16, DataEvaluation.DataEvaluationReason.DATA_ENABLED_OVERRIDE_CHANGED));
                DataNetworkController.this.mDataNetworkControllerImpl.onDataEnabledOverrideChanged(z, i2);
            }

            @Override // com.android.internal.telephony.data.DataSettingsManager.DataSettingsManagerCallback
            public void onDataRoamingEnabledChanged(boolean z) {
                DataNetworkController.this.logl("onDataRoamingEnabledChanged: enabled=" + z);
                if (DataNetworkController.this.mDataNetworkControllerImpl != null) {
                    DataNetworkController.this.mDataNetworkControllerImpl.updateDataRoamingSettings();
                }
                DataNetworkController dataNetworkController = DataNetworkController.this;
                dataNetworkController.sendMessage(dataNetworkController.obtainMessage(z ? 5 : 16, DataEvaluation.DataEvaluationReason.ROAMING_ENABLED_CHANGED));
            }
        });
        this.mDataProfileManager = TelephonyComponentFactory.getInstance().inject(DataProfileManager.class.getName()).makeDataProfileManager(this.mPhone, this, this.mDataServiceManagers.get(1), looper, this.mFeatureFlags, new DataProfileManager.DataProfileManagerCallback(new DataNetworkController$$ExternalSyntheticLambda3(this)) { // from class: com.android.internal.telephony.data.DataNetworkController.3
            @Override // com.android.internal.telephony.data.DataProfileManager.DataProfileManagerCallback
            public void onDataProfilesChanged() {
                DataNetworkController dataNetworkController = DataNetworkController.this;
                DataEvaluation.DataEvaluationReason dataEvaluationReason = DataEvaluation.DataEvaluationReason.DATA_PROFILES_CHANGED;
                dataNetworkController.sendMessage(dataNetworkController.obtainMessage(16, dataEvaluationReason));
                DataNetworkController dataNetworkController2 = DataNetworkController.this;
                dataNetworkController2.sendMessage(dataNetworkController2.obtainMessage(5, dataEvaluationReason));
            }
        });
        this.mDataStallRecoveryManager = new DataStallRecoveryManager(this.mPhone, this, this.mDataServiceManagers.get(1), this.mFeatureFlags, looper, new DataStallRecoveryManager.DataStallRecoveryManagerCallback(new DataNetworkController$$ExternalSyntheticLambda3(this)) { // from class: com.android.internal.telephony.data.DataNetworkController.4
            @Override // com.android.internal.telephony.data.DataStallRecoveryManager.DataStallRecoveryManagerCallback
            public void onDataStallReestablishInternet() {
                DataNetworkController.this.onDataStallReestablishInternet();
            }
        });
        this.mDataRetryManager = new DataRetryManager(this.mPhone, this, this.mDataServiceManagers, looper, this.mFeatureFlags, new DataRetryManager.DataRetryManagerCallback(new DataNetworkController$$ExternalSyntheticLambda3(this)) { // from class: com.android.internal.telephony.data.DataNetworkController.5
            @Override // com.android.internal.telephony.data.DataRetryManager.DataRetryManagerCallback
            public void onDataNetworkSetupRetry(@NonNull DataRetryManager.DataSetupRetryEntry dataSetupRetryEntry) {
                Objects.requireNonNull(dataSetupRetryEntry);
                DataNetworkController.this.onDataNetworkSetupRetry(dataSetupRetryEntry);
            }

            @Override // com.android.internal.telephony.data.DataRetryManager.DataRetryManagerCallback
            public void onDataNetworkHandoverRetry(@NonNull DataRetryManager.DataHandoverRetryEntry dataHandoverRetryEntry) {
                Objects.requireNonNull(dataHandoverRetryEntry);
                DataNetworkController.this.onDataNetworkHandoverRetry(dataHandoverRetryEntry);
            }

            @Override // com.android.internal.telephony.data.DataRetryManager.DataRetryManagerCallback
            public void onDataNetworkHandoverRetryStopped(@NonNull DataNetwork dataNetwork) {
                Objects.requireNonNull(dataNetwork);
                DataNetworkController.this.onDataNetworkHandoverRetryStopped(dataNetwork);
            }
        });
        this.mImsManager = (ImsManager) this.mPhone.getContext().getSystemService(ImsManager.class);
        this.mNetworkPolicyManager = (NetworkPolicyManager) this.mPhone.getContext().getSystemService(NetworkPolicyManager.class);
        this.mTelecomManager = (TelecomManager) this.mPhone.getContext().getSystemService(TelecomManager.class);
        this.mServiceState = this.mPhone.getServiceStateTracker().getServiceState();
        sendEmptyMessage(19);
    }

    private void onRegisterAllEvents() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.telephony.action.SIM_CARD_STATE_CHANGED");
        intentFilter.addAction("android.telephony.action.SIM_APPLICATION_STATE_CHANGED");
        this.mPhone.getContext().registerReceiver(this.mIntentReceiver, intentFilter, null, this.mPhone);
        this.mAccessNetworksManager.registerCallback(new AccessNetworksManager.AccessNetworksManagerCallback(new DataNetworkController$$ExternalSyntheticLambda3(this)) { // from class: com.android.internal.telephony.data.DataNetworkController.6
            @Override // com.android.internal.telephony.data.AccessNetworksManager.AccessNetworksManagerCallback
            public void onPreferredTransportChanged(int i, boolean z) {
                int preferredTransportByNetworkCapability = DataNetworkController.this.mAccessNetworksManager.getPreferredTransportByNetworkCapability(i);
                DataNetworkController dataNetworkController = DataNetworkController.this;
                StringBuilder sb = new StringBuilder();
                sb.append("onPreferredTransportChanged: ");
                sb.append(DataUtils.networkCapabilityToString(i));
                sb.append(" preferred on ");
                sb.append(AccessNetworkConstants.transportTypeToString(preferredTransportByNetworkCapability));
                sb.append(z ? "forceReconnect:true" : PhoneConfigurationManager.SSSS);
                dataNetworkController.logl(sb.toString());
                DataNetworkController.this.onEvaluatePreferredTransport(i, z);
                if (!DataNetworkController.this.hasMessages(5)) {
                    DataNetworkController dataNetworkController2 = DataNetworkController.this;
                    dataNetworkController2.sendMessage(dataNetworkController2.obtainMessage(5, DataEvaluation.DataEvaluationReason.PREFERRED_TRANSPORT_CHANGED));
                } else {
                    DataNetworkController.this.log("onPreferredTransportChanged: Skipped evaluating unsatisfied network requests because another evaluation was already scheduled.");
                }
            }
        });
        this.mNetworkPolicyManager.registerSubscriptionCallback(new NetworkPolicyManager.SubscriptionCallback() { // from class: com.android.internal.telephony.data.DataNetworkController.7
            public void onSubscriptionPlansChanged(int i, SubscriptionPlan[] subscriptionPlanArr) {
                if (DataNetworkController.this.mSubId != i) {
                    return;
                }
                DataNetworkController.this.obtainMessage(22, subscriptionPlanArr).sendToTarget();
            }

            public void onSubscriptionOverride(int i, int i2, int i3, int[] iArr) {
                if (DataNetworkController.this.mSubId != i) {
                    return;
                }
                DataNetworkController.this.obtainMessage(23, i2, i3, iArr).sendToTarget();
            }
        });
        this.mPhone.getServiceStateTracker().registerForServiceStateChanged(this, 17, null);
        this.mDataConfigManager.registerCallback(new DataConfigManager.DataConfigManagerCallback(new DataNetworkController$$ExternalSyntheticLambda3(this)) { // from class: com.android.internal.telephony.data.DataNetworkController.8
            @Override // com.android.internal.telephony.data.DataConfigManager.DataConfigManagerCallback
            public void onCarrierConfigChanged() {
                DataNetworkController.this.onCarrierConfigUpdated();
            }

            @Override // com.android.internal.telephony.data.DataConfigManager.DataConfigManagerCallback
            public void onDeviceConfigChanged() {
                DataNetworkController.this.onDeviceConfigUpdated();
            }
        });
        this.mPhone.getServiceStateTracker().registerForPsRestrictedEnabled(this, 6, null);
        this.mPhone.getServiceStateTracker().registerForPsRestrictedDisabled(this, 7, null);
        this.mPhone.getServiceStateTracker().registerForAreaCodeChanged(this, 25, null);
        this.mPhone.getServiceStateTracker().registerForDataRoamingOn(this, 100, null);
        this.mPhone.getServiceStateTracker().registerForDataRoamingOff(this, 101, null, true);
        this.mPhone.registerForEmergencyCallToggle(this, 20, null);
        this.mDataServiceManagers.get(1).registerForServiceBindingChanged(this, 8);
        this.mPhone.getServiceStateTracker().registerForServiceStateChanged(this, 17, null);
        this.mDataServiceManagers.get(2).registerForServiceBindingChanged(this, 8);
        ((TelephonyRegistryManager) this.mPhone.getContext().getSystemService(TelephonyRegistryManager.class)).addOnSubscriptionsChangedListener(new SubscriptionManager.OnSubscriptionsChangedListener() { // from class: com.android.internal.telephony.data.DataNetworkController.9
            @Override // android.telephony.SubscriptionManager.OnSubscriptionsChangedListener
            public void onSubscriptionsChanged() {
                DataNetworkController.this.sendEmptyMessage(15);
            }
        }, new DataNetworkController$$ExternalSyntheticLambda3(this));
        if (hasCalling()) {
            this.mPhone.getCallTracker().registerForVoiceCallEnded(this, 18, null);
            if (this.mPhone.getImsPhone() != null) {
                this.mPhone.getImsPhone().getCallTracker().registerForVoiceCallEnded(this, 18, null);
            }
        }
        this.mPhone.mCi.registerForSlicingConfigChanged(this, 24, null);
        this.mPhone.mCi.registerForSrvccStateChanged(this, 4, null);
        this.mPhone.getLinkBandwidthEstimator().registerCallback(new LinkBandwidthEstimator.LinkBandwidthEstimatorCallback(new DataNetworkController$$ExternalSyntheticLambda3(this)) { // from class: com.android.internal.telephony.data.DataNetworkController.10
            @Override // com.android.internal.telephony.data.LinkBandwidthEstimator.LinkBandwidthEstimatorCallback
            public void onDataActivityChanged(int i) {
                DataNetworkController.this.updateDataActivity();
            }
        });
        PhoneSwitcher.getInstance().registerForActivePhoneSwitch(this, 26, null);
        IOplusDataNetworkController iOplusDataNetworkController = this.mDataNetworkControllerImpl;
        if (iOplusDataNetworkController != null) {
            iOplusDataNetworkController.oplusRegisterEvenets();
        }
    }

    @Override // android.os.Handler
    public void handleMessage(@NonNull Message message) {
        int i = message.what;
        if (i == 100) {
            log("EVENT_ROAMING_ON");
            ((IOplusDataNetworkController) OplusTelephonyFactory.getFeatureFromCache(this.mPhone.getPhoneId(), IOplusDataNetworkController.DEFAULT)).blockBackgroundData(true);
            return;
        }
        int i2 = 0;
        if (i != 101) {
            switch (i) {
                case 2:
                    onAddNetworkRequest((TelephonyNetworkRequest) message.obj);
                    return;
                case 3:
                    onRemoveNetworkRequest((TelephonyNetworkRequest) message.obj);
                    return;
                case 4:
                    AsyncResult asyncResult = (AsyncResult) message.obj;
                    if (asyncResult.exception == null) {
                        onSrvccStateChanged((int[]) asyncResult.result);
                        return;
                    }
                    return;
                case 5:
                    onReevaluateUnsatisfiedNetworkRequests((DataEvaluation.DataEvaluationReason) message.obj);
                    return;
                case 6:
                    this.mPsRestricted = true;
                    return;
                case 7:
                    this.mPsRestricted = false;
                    sendMessage(obtainMessage(5, DataEvaluation.DataEvaluationReason.DATA_RESTRICTED_CHANGED));
                    return;
                case 8:
                    AsyncResult asyncResult2 = (AsyncResult) message.obj;
                    onDataServiceBindingChanged(((Integer) asyncResult2.userObj).intValue(), ((Boolean) asyncResult2.result).booleanValue());
                    return;
                case 9:
                    onSimStateChanged(message.arg1);
                    return;
                default:
                    switch (i) {
                        case 12:
                            onTearDownAllDataNetworks(message.arg1);
                            return;
                        case 13:
                            final DataNetworkControllerCallback dataNetworkControllerCallback = (DataNetworkControllerCallback) message.obj;
                            this.mDataNetworkControllerCallbacks.add(dataNetworkControllerCallback);
                            if (this.mDataNetworkList.isEmpty()) {
                                dataNetworkControllerCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        DataNetworkController.DataNetworkControllerCallback.this.onAnyDataNetworkExistingChanged(false);
                                    }
                                });
                                return;
                            }
                            return;
                        case 14:
                            this.mDataNetworkControllerCallbacks.remove((DataNetworkControllerCallback) message.obj);
                            return;
                        case 15:
                            onSubscriptionChanged();
                            return;
                        case 16:
                            onReevaluateExistingDataNetworks((DataEvaluation.DataEvaluationReason) message.obj);
                            return;
                        case 17:
                            onServiceStateChanged();
                            return;
                        case 18:
                            DataEvaluation.DataEvaluationReason dataEvaluationReason = DataEvaluation.DataEvaluationReason.VOICE_CALL_ENDED;
                            sendMessage(obtainMessage(16, dataEvaluationReason));
                            sendMessageDelayed(obtainMessage(5, dataEvaluationReason), REEVALUATE_UNSATISFIED_NETWORK_REQUESTS_AFTER_CALL_END_DELAY_MILLIS);
                            return;
                        case 19:
                            onRegisterAllEvents();
                            return;
                        case 20:
                            if (this.mPhone.isInEcm()) {
                                sendMessage(obtainMessage(16, DataEvaluation.DataEvaluationReason.EMERGENCY_CALL_CHANGED));
                                return;
                            } else {
                                sendMessage(obtainMessage(5, DataEvaluation.DataEvaluationReason.EMERGENCY_CALL_CHANGED));
                                return;
                            }
                        case 21:
                            onEvaluatePreferredTransport(message.arg1, message.arg2 != 0);
                            return;
                        case 22:
                            SubscriptionPlan[] subscriptionPlanArr = (SubscriptionPlan[]) message.obj;
                            log("Subscription plans changed: " + Arrays.toString(subscriptionPlanArr));
                            this.mSubscriptionPlans.clear();
                            this.mSubscriptionPlans.addAll(Arrays.asList(subscriptionPlanArr));
                            this.mDataNetworkControllerCallbacks.forEach(new Consumer() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda7
                                @Override // java.util.function.Consumer
                                public final void accept(Object obj) {
                                    DataNetworkController.lambda$handleMessage$1((DataNetworkController.DataNetworkControllerCallback) obj);
                                }
                            });
                            return;
                        case 23:
                            int i3 = message.arg1;
                            boolean z = message.arg2 != 0;
                            int[] iArr = (int[]) message.obj;
                            if (i3 == 1) {
                                log("Unmetered subscription override: override=" + z + ", networkTypes=" + ((String) Arrays.stream(iArr).mapToObj(new IntFunction() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda8
                                    @Override // java.util.function.IntFunction
                                    public final Object apply(int i4) {
                                        return TelephonyManager.getNetworkTypeName(i4);
                                    }
                                }).collect(Collectors.joining(","))));
                                int length = iArr.length;
                                while (i2 < length) {
                                    int i4 = iArr[i2];
                                    if (z) {
                                        this.mUnmeteredOverrideNetworkTypes.add(Integer.valueOf(i4));
                                    } else {
                                        this.mUnmeteredOverrideNetworkTypes.remove(Integer.valueOf(i4));
                                    }
                                    i2++;
                                }
                                this.mDataNetworkControllerCallbacks.forEach(new Consumer() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda9
                                    @Override // java.util.function.Consumer
                                    public final void accept(Object obj) {
                                        DataNetworkController.lambda$handleMessage$2((DataNetworkController.DataNetworkControllerCallback) obj);
                                    }
                                });
                                return;
                            }
                            if (i3 == 2) {
                                log("Congested subscription override: override=" + z + ", networkTypes=" + ((String) Arrays.stream(iArr).mapToObj(new IntFunction() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda8
                                    @Override // java.util.function.IntFunction
                                    public final Object apply(int i42) {
                                        return TelephonyManager.getNetworkTypeName(i42);
                                    }
                                }).collect(Collectors.joining(","))));
                                int length2 = iArr.length;
                                while (i2 < length2) {
                                    int i5 = iArr[i2];
                                    if (z) {
                                        this.mCongestedOverrideNetworkTypes.add(Integer.valueOf(i5));
                                    } else {
                                        this.mCongestedOverrideNetworkTypes.remove(Integer.valueOf(i5));
                                    }
                                    i2++;
                                }
                                this.mDataNetworkControllerCallbacks.forEach(new Consumer() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda10
                                    @Override // java.util.function.Consumer
                                    public final void accept(Object obj) {
                                        DataNetworkController.lambda$handleMessage$3((DataNetworkController.DataNetworkControllerCallback) obj);
                                    }
                                });
                                return;
                            }
                            loge("Unknown override mask: " + i3);
                            return;
                        case 24:
                            sendMessage(obtainMessage(5, DataEvaluation.DataEvaluationReason.SLICE_CONFIG_CHANGED));
                            return;
                        case 25:
                            sendMessageDelayed(obtainMessage(5, DataEvaluation.DataEvaluationReason.TAC_CHANGED), REEVALUATE_UNSATISFIED_NETWORK_REQUESTS_TAC_CHANGED_DELAY_MILLIS);
                            return;
                        case 26:
                            log("EVENT_ACTIVE_PHONE_SWITCH");
                            sendMessage(obtainMessage(5, DataEvaluation.DataEvaluationReason.DDS_SWITCHED));
                            return;
                        default:
                            loge("Unexpected event " + message.what);
                            return;
                    }
            }
        }
        log("EVENT_ROAMING_OFF");
        ((IOplusDataNetworkController) OplusTelephonyFactory.getFeatureFromCache(this.mPhone.getPhoneId(), IOplusDataNetworkController.DEFAULT)).blockBackgroundData(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$handleMessage$1(DataNetworkControllerCallback dataNetworkControllerCallback) {
        Objects.requireNonNull(dataNetworkControllerCallback);
        dataNetworkControllerCallback.invokeFromExecutor(new DataNetworkController$$ExternalSyntheticLambda24(dataNetworkControllerCallback));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$handleMessage$2(DataNetworkControllerCallback dataNetworkControllerCallback) {
        Objects.requireNonNull(dataNetworkControllerCallback);
        dataNetworkControllerCallback.invokeFromExecutor(new DataNetworkController$$ExternalSyntheticLambda24(dataNetworkControllerCallback));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$handleMessage$3(DataNetworkControllerCallback dataNetworkControllerCallback) {
        Objects.requireNonNull(dataNetworkControllerCallback);
        dataNetworkControllerCallback.invokeFromExecutor(new DataNetworkController$$ExternalSyntheticLambda24(dataNetworkControllerCallback));
    }

    public void addNetworkRequest(@NonNull TelephonyNetworkRequest telephonyNetworkRequest) {
        sendMessage(obtainMessage(2, telephonyNetworkRequest));
    }

    private void onAddNetworkRequest(@NonNull TelephonyNetworkRequest telephonyNetworkRequest) {
        if (this.mLastImsOperationIsRelease) {
            this.mLastImsOperationIsRelease = false;
            if (Arrays.equals(this.mLastReleasedImsRequestCapabilities, telephonyNetworkRequest.getCapabilities()) && this.mImsThrottleCounter.addOccurrence()) {
                reportAnomaly(telephonyNetworkRequest.getNativeNetworkRequest().getRequestorPackageName() + " requested with same capabilities " + this.mImsThrottleCounter.getFrequencyString(), "ead6f8db-d2f2-4ed3-8da5-1d8560fe7daf");
            }
        }
        if (!this.mAllNetworkRequestList.add(telephonyNetworkRequest)) {
            loge("onAddNetworkRequest: Duplicate network request. " + telephonyNetworkRequest);
            return;
        }
        IOplusDataNetworkController iOplusDataNetworkController = this.mDataNetworkControllerImpl;
        if (iOplusDataNetworkController != null && iOplusDataNetworkController.isPdpRejectRetryOngoing(telephonyNetworkRequest)) {
            loge("onAddNetworkRequest: Pdp reject retry in progress. " + telephonyNetworkRequest);
            return;
        }
        log("onAddNetworkRequest: added " + telephonyNetworkRequest);
        onSatisfyNetworkRequest(telephonyNetworkRequest);
    }

    private void onSatisfyNetworkRequest(@NonNull TelephonyNetworkRequest telephonyNetworkRequest) {
        if (telephonyNetworkRequest.getState() == 1) {
            logv("Already satisfied. " + telephonyNetworkRequest);
            return;
        }
        if (findCompatibleDataNetworkAndAttach(telephonyNetworkRequest)) {
            return;
        }
        DataEvaluation.DataEvaluationReason dataEvaluationReason = DataEvaluation.DataEvaluationReason.NEW_REQUEST;
        DataEvaluation evaluateNetworkRequest = evaluateNetworkRequest(telephonyNetworkRequest, dataEvaluationReason);
        if (!this.mDataNetworkControllerImpl.isShareSlaveDevice()) {
            int preferredTransportByNetworkCapability = this.mAccessNetworksManager.getPreferredTransportByNetworkCapability(telephonyNetworkRequest.getApnTypeNetworkCapability());
            IOplusDataNetworkController iOplusDataNetworkController = this.mDataNetworkControllerImpl;
            if (iOplusDataNetworkController != null) {
                iOplusDataNetworkController.oplusEvaluateNetworkRequest(evaluateNetworkRequest, telephonyNetworkRequest, dataEvaluationReason, preferredTransportByNetworkCapability);
            }
        }
        this.mDataNetworkControllerImpl.noDataIconErrorDetect(telephonyNetworkRequest, true ^ evaluateNetworkRequest.containsDisallowedReasons(), evaluateNetworkRequest.getDataDisallowedReasons());
        if (!evaluateNetworkRequest.containsDisallowedReasons()) {
            DataProfile candidateDataProfile = evaluateNetworkRequest.getCandidateDataProfile();
            if (candidateDataProfile != null) {
                this.mDataNetworkControllerImpl.recordNecInfo(telephonyNetworkRequest);
                setupDataNetwork(candidateDataProfile, null, evaluateNetworkRequest.getDataAllowedReason());
                return;
            }
            return;
        }
        if (evaluateNetworkRequest.contains(DataEvaluation.DataDisallowedReason.ONLY_ALLOWED_SINGLE_NETWORK)) {
            sendMessage(obtainMessage(16, DataEvaluation.DataEvaluationReason.SINGLE_DATA_NETWORK_ARBITRATION));
        }
    }

    private boolean findCompatibleDataNetworkAndAttach(@NonNull TelephonyNetworkRequest telephonyNetworkRequest) {
        return findCompatibleDataNetworkAndAttach(new NetworkRequestList(telephonyNetworkRequest));
    }

    private boolean findCompatibleDataNetworkAndAttach(@NonNull NetworkRequestList networkRequestList) {
        if (networkRequestList.isEmpty()) {
            return false;
        }
        for (final DataNetwork dataNetwork : this.mDataNetworkList) {
            if (((TelephonyNetworkRequest) networkRequestList.stream().filter(new Predicate() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda50
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    boolean lambda$findCompatibleDataNetworkAndAttach$4;
                    lambda$findCompatibleDataNetworkAndAttach$4 = DataNetworkController.lambda$findCompatibleDataNetworkAndAttach$4(DataNetwork.this, (TelephonyNetworkRequest) obj);
                    return lambda$findCompatibleDataNetworkAndAttach$4;
                }
            }).findAny().orElse(null)) == null) {
                logv("Found a compatible data network " + dataNetwork + ". Attaching " + networkRequestList);
                return dataNetwork.attachNetworkRequests(networkRequestList);
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$findCompatibleDataNetworkAndAttach$4(DataNetwork dataNetwork, TelephonyNetworkRequest telephonyNetworkRequest) {
        return !telephonyNetworkRequest.canBeSatisfiedBy(dataNetwork.getNetworkCapabilities());
    }

    private boolean serviceStateAllowsPSAttach(@NonNull ServiceState serviceState, int i) {
        int dataRegistrationState = getDataRegistrationState(serviceState, i);
        if (dataRegistrationState == 1 || dataRegistrationState == 5) {
            return true;
        }
        return serviceState.getVoiceRegState() == 0 && this.mPhone.getPhoneId() != PhoneSwitcher.getInstance().getPreferredDataPhoneId() && isLegacyCs(serviceState.getVoiceNetworkType());
    }

    private boolean isLegacyCs(int i) {
        int networkTypeToAccessNetworkType = DataUtils.networkTypeToAccessNetworkType(i);
        return networkTypeToAccessNetworkType == 1 || networkTypeToAccessNetworkType == 2 || networkTypeToAccessNetworkType == 4;
    }

    private boolean isOnlySingleDataNetworkAllowed(int i) {
        if (i == 2) {
            return false;
        }
        return this.mDataConfigManager.getNetworkTypesOnlySupportSingleDataNetwork().contains(Integer.valueOf(getDataNetworkType(i)));
    }

    private boolean hasCapabilityExemptsFromSinglePdnRule(int[] iArr) {
        Set<Integer> capabilitiesExemptFromSingleDataNetwork = this.mDataConfigManager.getCapabilitiesExemptFromSingleDataNetwork();
        IntStream stream = Arrays.stream(iArr);
        Objects.requireNonNull(capabilitiesExemptFromSingleDataNetwork);
        return stream.anyMatch(new DataNetworkController$$ExternalSyntheticLambda46(capabilitiesExemptFromSingleDataNetwork));
    }

    public boolean isInternetDataAllowed(boolean z) {
        return !getInternetEvaluation(z).containsDisallowedReasons();
    }

    @NonNull
    public DataEvaluation getInternetEvaluation(boolean z) {
        final TelephonyNetworkRequest telephonyNetworkRequest = new TelephonyNetworkRequest(new NetworkRequest.Builder().addCapability(12).build(), this.mPhone, this.mFeatureFlags);
        if ((!this.mFeatureFlags.ignoreExistingNetworksForInternetAllowedChecking() || !z) && this.mDataNetworkList.stream().anyMatch(new Predicate() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda17
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$getInternetEvaluation$5;
                lambda$getInternetEvaluation$5 = DataNetworkController.lambda$getInternetEvaluation$5(TelephonyNetworkRequest.this, (DataNetwork) obj);
                return lambda$getInternetEvaluation$5;
            }
        })) {
            return new DataEvaluation(DataEvaluation.DataEvaluationReason.EXTERNAL_QUERY);
        }
        DataEvaluation evaluateNetworkRequest = evaluateNetworkRequest(telephonyNetworkRequest, DataEvaluation.DataEvaluationReason.EXTERNAL_QUERY);
        if (evaluateNetworkRequest.containsOnly(DataEvaluation.DataDisallowedReason.ONLY_ALLOWED_SINGLE_NETWORK) && telephonyNetworkRequest.getPriority() > ((Integer) this.mDataNetworkList.stream().map(new Function() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda18
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Integer.valueOf(((DataNetwork) obj).getPriority());
            }
        }).max(Comparator.comparing(new Function() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda19
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                Integer num = (Integer) obj;
                num.intValue();
                return num;
            }
        })).orElse(0)).intValue()) {
            evaluateNetworkRequest.addDataAllowedReason(DataEvaluation.DataAllowedReason.NORMAL);
        }
        return evaluateNetworkRequest;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getInternetEvaluation$5(TelephonyNetworkRequest telephonyNetworkRequest, DataNetwork dataNetwork) {
        return telephonyNetworkRequest.canBeSatisfiedBy(dataNetwork.getNetworkCapabilities());
    }

    public boolean isInternetUnmetered() {
        return this.mDataNetworkList.stream().filter(new Predicate() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda21
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$isInternetUnmetered$6;
                lambda$isInternetUnmetered$6 = DataNetworkController.lambda$isInternetUnmetered$6((DataNetwork) obj);
                return lambda$isInternetUnmetered$6;
            }
        }).filter(new DataNetworkController$$ExternalSyntheticLambda22()).allMatch(new Predicate() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda23
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$isInternetUnmetered$7;
                lambda$isInternetUnmetered$7 = DataNetworkController.lambda$isInternetUnmetered$7((DataNetwork) obj);
                return lambda$isInternetUnmetered$7;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$isInternetUnmetered$6(DataNetwork dataNetwork) {
        return (dataNetwork.isConnecting() || dataNetwork.isDisconnected()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$isInternetUnmetered$7(DataNetwork dataNetwork) {
        return dataNetwork.getNetworkCapabilities().hasCapability(11) || dataNetwork.getNetworkCapabilities().hasCapability(25);
    }

    public boolean areAllDataDisconnected() {
        if (isMtkImsDataSupport()) {
            if ((!this.mDataNetworkList.stream().anyMatch(new Predicate() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda4
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    boolean lambda$areAllDataDisconnected$8;
                    lambda$areAllDataDisconnected$8 = DataNetworkController.lambda$areAllDataDisconnected$8((DataNetwork) obj);
                    return lambda$areAllDataDisconnected$8;
                }
            }) || this.mDataNetworkList.size() != 1) && !this.mDataNetworkList.isEmpty()) {
                return false;
            }
            log("all data disconnect except ims, power off radio immediately");
            return true;
        }
        if (!this.mDataNetworkList.isEmpty()) {
            log("areAllDataDisconnected false due to: " + ((String) this.mDataNetworkList.stream().map(new Function() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda5
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ((DataNetwork) obj).name();
                }
            }).collect(Collectors.joining(", "))));
        }
        return this.mDataNetworkList.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$areAllDataDisconnected$8(DataNetwork dataNetwork) {
        return dataNetwork.getNetworkCapabilities().hasCapability(4);
    }

    @NonNull
    public List<DataEvaluation.DataDisallowedReason> getInternetDataDisallowedReasons() {
        return evaluateNetworkRequest(new TelephonyNetworkRequest(new NetworkRequest.Builder().addCapability(12).build(), this.mPhone, this.mFeatureFlags), DataEvaluation.DataEvaluationReason.EXTERNAL_QUERY).getDataDisallowedReasons();
    }

    @NonNull
    private DataEvaluation evaluateNetworkRequest(@NonNull TelephonyNetworkRequest telephonyNetworkRequest, DataEvaluation.DataEvaluationReason dataEvaluationReason) {
        NetworkRegistrationInfo networkRegistrationInfo;
        DataSpecificRegistrationInfo dataSpecificInfo;
        DataEvaluation dataEvaluation = new DataEvaluation(dataEvaluationReason);
        int preferredTransportByNetworkCapability = this.mAccessNetworksManager.getPreferredTransportByNetworkCapability(telephonyNetworkRequest.getApnTypeNetworkCapability());
        if (this.mDataNetworkControllerImpl.evaluateNetworkRequestSlave(telephonyNetworkRequest, dataEvaluationReason, preferredTransportByNetworkCapability, dataEvaluation)) {
            return dataEvaluation;
        }
        IOplusDataProfileManager iOplusDataProfileManager = (IOplusDataProfileManager) OplusTelephonyFactory.getFeatureFromCache(this.mPhone.getPhoneId(), IOplusDataProfileManager.DEFAULT);
        if (iOplusDataProfileManager.needToManualSelectApnOnUI(telephonyNetworkRequest)) {
            dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.DATA_DISABLED);
            telephonyNetworkRequest.setEvaluation(dataEvaluation);
            return dataEvaluation;
        }
        if (iOplusDataProfileManager.isMmsBlock(telephonyNetworkRequest)) {
            log("MMSblock");
            dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.DATA_DISABLED);
            telephonyNetworkRequest.setEvaluation(dataEvaluation);
            return dataEvaluation;
        }
        if (!((IOplusDataManager) OplusTelephonyFactory.getInstance().getFeature(IOplusDataManager.DEFAULT, new Object[0])).isDataAllowByPolicy(this.mPhone)) {
            log("isDataAllowed : data disallowed by  isDataAllowByPolicy()");
            dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.DATA_DISABLED);
            telephonyNetworkRequest.setEvaluation(dataEvaluation);
            return dataEvaluation;
        }
        if (this.mFeatureFlags.satelliteInternet() && !canConnectivityTransportSatisfyNetworkRequest(telephonyNetworkRequest, preferredTransportByNetworkCapability)) {
            dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.DATA_NETWORK_TRANSPORT_NOT_ALLOWED);
        }
        if (telephonyNetworkRequest.hasCapability(10)) {
            DataProfile dataProfileForNetworkRequest = this.mDataProfileManager.getDataProfileForNetworkRequest(telephonyNetworkRequest, getDataNetworkType(preferredTransportByNetworkCapability), this.mServiceState.isUsingNonTerrestrialNetwork(), false, true);
            if (this.mDataConfigManager.shouldHonorRetryTimerForEmergencyNetworkRequest() && dataProfileForNetworkRequest != null && this.mDataRetryManager.isDataProfileThrottled(dataProfileForNetworkRequest, preferredTransportByNetworkCapability)) {
                dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.DATA_THROTTLED);
                log("Emergency network request is throttled by the previous setup data call response.");
            }
            if (!dataEvaluation.containsDisallowedReasons()) {
                dataEvaluation.addDataAllowedReason(DataEvaluation.DataAllowedReason.EMERGENCY_REQUEST);
                if (dataProfileForNetworkRequest != null) {
                    dataEvaluation.setCandidateDataProfile(dataProfileForNetworkRequest);
                }
            }
            telephonyNetworkRequest.setEvaluation(dataEvaluation);
            log(dataEvaluation.toString());
            return dataEvaluation;
        }
        if (!serviceStateAllowsPSAttach(this.mServiceState, preferredTransportByNetworkCapability)) {
            dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.NOT_IN_SERVICE);
        }
        IOplusDataNetworkController iOplusDataNetworkController = this.mDataNetworkControllerImpl;
        if (iOplusDataNetworkController != null) {
            iOplusDataNetworkController.checkDataEvaluationForSimStateAndSecureMode(dataEvaluation);
        }
        if (this.mDataNetworkControllerImpl.checkSimAndNetworkRequest(telephonyNetworkRequest)) {
            log("data disallowed due to imsi is null");
            dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.SIM_NOT_READY);
        }
        if (!this.mDataConfigManager.isConfigCarrierSpecific()) {
            dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.DATA_CONFIG_NOT_READY);
        }
        if (hasCalling() && this.mPhone.getCallTracker().getState() != PhoneConstants.State.IDLE && !this.mPhone.getServiceStateTracker().isConcurrentVoiceAndDataAllowed()) {
            dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.CONCURRENT_VOICE_DATA_NOT_ALLOWED);
        }
        if (preferredTransportByNetworkCapability == 1 && telephonyNetworkRequest.hasCapability(33) && (networkRegistrationInfo = this.mServiceState.getNetworkRegistrationInfo(2, 1)) != null && (dataSpecificInfo = networkRegistrationInfo.getDataSpecificInfo()) != null && dataSpecificInfo.getVopsSupportInfo() != null && !dataSpecificInfo.getVopsSupportInfo().isVopsSupported() && !this.mDataConfigManager.allowBringUpNetworkInNonVops(networkRegistrationInfo.getNetworkRegistrationState())) {
            dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.VOPS_NOT_SUPPORTED);
        }
        if (!SubscriptionManager.isValidSubscriptionId(SubscriptionManager.getDefaultDataSubscriptionId())) {
            dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.DEFAULT_DATA_UNSELECTED);
        }
        if (this.mServiceState.getDataRoaming() && !this.mDataSettingsManager.isDataRoamingEnabled()) {
            dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.ROAMING_DISABLED);
        }
        if (!this.mDataNetworkControllerImpl.isOplusRoamingAllowed()) {
            dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.ROAMING_DISABLED);
        }
        if (this.mDataNetworkControllerImpl.isInBootwizard(telephonyNetworkRequest)) {
            log("isInBootwizard and data disallowed");
            dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.DATA_DISABLED);
        }
        if (this.mPsRestricted && preferredTransportByNetworkCapability == 1) {
            dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.DATA_RESTRICTED_BY_NETWORK);
        }
        if (this.mPhone.getServiceStateTracker().isPendingRadioPowerOffAfterDataOff()) {
            dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.PENDING_TEAR_DOWN_ALL);
        }
        if (preferredTransportByNetworkCapability == 1 && getDataNetworkType(preferredTransportByNetworkCapability) != 18 && (!this.mPhone.getServiceStateTracker().getDesiredPowerState() || this.mPhone.mCi.getRadioState() != 1)) {
            dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.RADIO_POWER_OFF);
        }
        if (!this.mPhone.getServiceStateTracker().getPowerStateFromCarrier()) {
            dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.RADIO_DISABLED_BY_CARRIER);
        }
        if (!this.mDataServiceBound.get(preferredTransportByNetworkCapability)) {
            dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.DATA_SERVICE_NOT_READY);
        }
        if (this.mPhone.isInCdmaEcm()) {
            dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.CDMA_EMERGENCY_CALLBACK_MODE);
        }
        if (isOnlySingleDataNetworkAllowed(preferredTransportByNetworkCapability) && !hasCapabilityExemptsFromSinglePdnRule(telephonyNetworkRequest.getCapabilities()) && this.mDataNetworkList.stream().anyMatch(new Predicate() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda20
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$evaluateNetworkRequest$9;
                lambda$evaluateNetworkRequest$9 = DataNetworkController.this.lambda$evaluateNetworkRequest$9((DataNetwork) obj);
                return lambda$evaluateNetworkRequest$9;
            }
        })) {
            dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.ONLY_ALLOWED_SINGLE_NETWORK);
        }
        if (this.mDataSettingsManager.isDataInitialized()) {
            if (!this.mDataSettingsManager.isDataEnabled(DataUtils.networkCapabilityToApnType(telephonyNetworkRequest.getApnTypeNetworkCapability())) && !this.mDataNetworkControllerImpl.haveVsimIgnoreUserDataSetting()) {
                dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.DATA_DISABLED);
            }
        } else {
            dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.DATA_SETTINGS_NOT_READY);
        }
        if (!dataEvaluation.containsDisallowedReasons()) {
            dataEvaluation.addDataAllowedReason(DataEvaluation.DataAllowedReason.NORMAL);
            if (!this.mDataSettingsManager.isDataEnabled() && telephonyNetworkRequest.hasCapability(0) && this.mDataSettingsManager.isMobileDataPolicyEnabled(2)) {
                dataEvaluation.addDataAllowedReason(DataEvaluation.DataAllowedReason.MMS_REQUEST);
            }
        } else if (!dataEvaluation.containsHardDisallowedReasons()) {
            if ((this.mDataNetworkControllerImpl.isInEmergencyCall() || this.mPhone.isInEcm()) && telephonyNetworkRequest.hasCapability(1)) {
                dataEvaluation.addDataAllowedReason(DataEvaluation.DataAllowedReason.EMERGENCY_SUPL);
            } else if (!telephonyNetworkRequest.hasCapability(13) && isValidRestrictedRequest(telephonyNetworkRequest)) {
                dataEvaluation.addDataAllowedReason(DataEvaluation.DataAllowedReason.RESTRICTED_REQUEST);
            } else if (preferredTransportByNetworkCapability == 2) {
                dataEvaluation.addDataAllowedReason(DataEvaluation.DataAllowedReason.UNMETERED_USAGE);
            } else if (preferredTransportByNetworkCapability == 1 && !telephonyNetworkRequest.isMeteredRequest()) {
                dataEvaluation.addDataAllowedReason(DataEvaluation.DataAllowedReason.UNMETERED_USAGE);
            }
        }
        int dataNetworkType = getDataNetworkType(preferredTransportByNetworkCapability);
        if (dataNetworkType == 0 && preferredTransportByNetworkCapability == 1) {
            dataNetworkType = this.mServiceState.getVoiceNetworkType();
        }
        DataProfile dataProfileForNetworkRequest2 = this.mDataProfileManager.getDataProfileForNetworkRequest(telephonyNetworkRequest, dataNetworkType, this.mServiceState.isUsingNonTerrestrialNetwork(), isEsimBootStrapProvisioningActivated(), dataEvaluationReason.isConditionBased());
        if (dataProfileForNetworkRequest2 == null) {
            dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.NO_SUITABLE_DATA_PROFILE);
        } else if (dataEvaluationReason == DataEvaluation.DataEvaluationReason.NEW_REQUEST && this.mDataRetryManager.isSimilarNetworkRequestRetryScheduled(telephonyNetworkRequest, preferredTransportByNetworkCapability)) {
            dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.RETRY_SCHEDULED);
        } else if (this.mDataRetryManager.isDataProfileThrottled(dataProfileForNetworkRequest2, preferredTransportByNetworkCapability)) {
            dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.DATA_THROTTLED);
        }
        IOplusDataNetworkController iOplusDataNetworkController2 = this.mDataNetworkControllerImpl;
        if (iOplusDataNetworkController2 != null && !iOplusDataNetworkController2.isShareSlaveDevice()) {
            this.mDataNetworkControllerImpl.oplusEvaluateNetworkRequest(dataEvaluation, telephonyNetworkRequest, dataEvaluationReason, preferredTransportByNetworkCapability);
        }
        if (!dataEvaluation.containsDisallowedReasons()) {
            if (preferredTransportByNetworkCapability == 1 && isEsimBootStrapProvisioningActivated() && isEsimBootStrapMaxDataLimitReached()) {
                log("BootStrap Sim Data Usage limit reached");
                dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.DATA_LIMIT_REACHED);
            } else {
                dataEvaluation.setCandidateDataProfile(dataProfileForNetworkRequest2);
                if (telephonyNetworkRequest.hasCapability(12)) {
                    this.mDataNetworkControllerImpl.doDataRoamingAlertCheck(telephonyNetworkRequest);
                }
            }
        }
        telephonyNetworkRequest.setEvaluation(dataEvaluation);
        if (dataEvaluationReason != DataEvaluation.DataEvaluationReason.EXTERNAL_QUERY) {
            log(dataEvaluation + ", network type=" + TelephonyManager.getNetworkTypeName(getDataNetworkType(preferredTransportByNetworkCapability)) + ", reg state=" + NetworkRegistrationInfo.registrationStateToString(getDataRegistrationState(this.mServiceState, preferredTransportByNetworkCapability)) + ", " + telephonyNetworkRequest);
        }
        return dataEvaluation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$evaluateNetworkRequest$9(DataNetwork dataNetwork) {
        return !hasCapabilityExemptsFromSinglePdnRule(dataNetwork.getNetworkCapabilities().getCapabilities());
    }

    private boolean isEsimBootStrapMaxDataLimitReached() {
        long esimBootStrapMaxDataLimitBytes = this.mDataConfigManager.getEsimBootStrapMaxDataLimitBytes();
        if (esimBootStrapMaxDataLimitBytes < 0) {
            return false;
        }
        if (this.mBootStrapSimTotalDataUsageBytes < esimBootStrapMaxDataLimitBytes && (this.mBootstrapSimLastDataUsageQueryTime == 0 || SystemClock.elapsedRealtime() - this.mBootstrapSimLastDataUsageQueryTime > GUARD_TIMER_INTERVAL_TO_QUERY_DATA_USAGE_API_STATS_MILLIS)) {
            this.mBootStrapSimTotalDataUsageBytes = getDataUsage();
            log("current bootstrap sim data usage: " + this.mBootStrapSimTotalDataUsageBytes);
            this.mBootstrapSimLastDataUsageQueryTime = SystemClock.elapsedRealtime();
        }
        return this.mBootStrapSimTotalDataUsageBytes >= esimBootStrapMaxDataLimitBytes;
    }

    private long getDataUsage() {
        NetworkStatsManager networkStatsManager = (NetworkStatsManager) this.mPhone.getContext().getSystemService(NetworkStatsManager.class);
        if (networkStatsManager == null) {
            return 0L;
        }
        NetworkTemplate.Builder builder = new NetworkTemplate.Builder(1);
        String subscriberId = this.mPhone.getSubscriberId();
        if (TextUtils.isEmpty(subscriberId)) {
            return 0L;
        }
        builder.setSubscriberIds(Set.of(subscriberId));
        builder.setMeteredness(1);
        NetworkStats.Bucket querySummaryForDevice = networkStatsManager.querySummaryForDevice(builder.build(), 0L, System.currentTimeMillis());
        return querySummaryForDevice.getRxBytes() + querySummaryForDevice.getTxBytes();
    }

    @NonNull
    private List<NetworkRequestList> getGroupedUnsatisfiedNetworkRequests() {
        NetworkRequestList networkRequestList = new NetworkRequestList();
        Iterator<TelephonyNetworkRequest> it = this.mAllNetworkRequestList.iterator();
        while (it.hasNext()) {
            TelephonyNetworkRequest next = it.next();
            if (next.getState() == 0) {
                networkRequestList.add(next);
            }
        }
        return DataUtils.getGroupedNetworkRequestList(networkRequestList, this.mFeatureFlags);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onReevaluateUnsatisfiedNetworkRequests(@NonNull DataEvaluation.DataEvaluationReason dataEvaluationReason) {
        IOplusDataNetworkController iOplusDataNetworkController;
        DataProfile candidateDataProfile;
        List<NetworkRequestList> groupedUnsatisfiedNetworkRequests = getGroupedUnsatisfiedNetworkRequests();
        log("Re-evaluating " + groupedUnsatisfiedNetworkRequests.stream().mapToInt(new ToIntFunction() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda25
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return ((DataNetworkController.NetworkRequestList) obj).size();
            }
        }).sum() + " unsatisfied network requests in " + groupedUnsatisfiedNetworkRequests.size() + " groups, " + ((String) groupedUnsatisfiedNetworkRequests.stream().map(new Function() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda26
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DataNetworkController.NetworkRequestList) obj).toStringSimplified();
            }
        }).collect(Collectors.joining(", "))) + " due to " + dataEvaluationReason);
        for (NetworkRequestList networkRequestList : groupedUnsatisfiedNetworkRequests) {
            if (!findCompatibleDataNetworkAndAttach(networkRequestList) && ((iOplusDataNetworkController = this.mDataNetworkControllerImpl) == null || !iOplusDataNetworkController.isPdpRejectRetryOngoing(networkRequestList.get(0)))) {
                DataEvaluation evaluateNetworkRequest = evaluateNetworkRequest(networkRequestList.get(0), dataEvaluationReason);
                if (!this.mDataNetworkControllerImpl.isShareSlaveDevice()) {
                    int preferredTransportByNetworkCapability = this.mAccessNetworksManager.getPreferredTransportByNetworkCapability(networkRequestList.get(0).getApnTypeNetworkCapability());
                    IOplusDataNetworkController iOplusDataNetworkController2 = this.mDataNetworkControllerImpl;
                    if (iOplusDataNetworkController2 != null) {
                        iOplusDataNetworkController2.oplusEvaluateNetworkRequest(evaluateNetworkRequest, networkRequestList.get(0), dataEvaluationReason, preferredTransportByNetworkCapability);
                    }
                }
                this.mDataNetworkControllerImpl.noDataIconErrorDetect(networkRequestList.get(0), !evaluateNetworkRequest.containsDisallowedReasons(), evaluateNetworkRequest.getDataDisallowedReasons());
                if (!evaluateNetworkRequest.containsDisallowedReasons() && (candidateDataProfile = evaluateNetworkRequest.getCandidateDataProfile()) != null) {
                    this.mDataNetworkControllerImpl.recordNecInfo(networkRequestList.get(0));
                    setupDataNetwork(candidateDataProfile, null, evaluateNetworkRequest.getDataAllowedReason());
                }
            }
        }
    }

    @NonNull
    private DataEvaluation evaluateDataNetwork(@NonNull final DataNetwork dataNetwork, @NonNull DataEvaluation.DataEvaluationReason dataEvaluationReason) {
        NetworkRegistrationInfo networkRegistrationInfo;
        DataSpecificRegistrationInfo dataSpecificInfo;
        DataEvaluation dataEvaluation = new DataEvaluation(dataEvaluationReason);
        if (dataNetwork.getNetworkCapabilities().hasCapability(10)) {
            dataEvaluation.addDataAllowedReason(DataEvaluation.DataAllowedReason.EMERGENCY_REQUEST);
            log(dataEvaluation.toString());
            return dataEvaluation;
        }
        if (this.mDataNetworkControllerImpl.evaluateDataNetworkSlave(dataNetwork, dataEvaluationReason, dataEvaluation)) {
            return dataEvaluation;
        }
        IOplusDataNetworkController iOplusDataNetworkController = this.mDataNetworkControllerImpl;
        if (iOplusDataNetworkController != null) {
            iOplusDataNetworkController.checkDataEvaluationForSimStateAndSecureMode(dataEvaluation);
        }
        if (this.mPhone.isInCdmaEcm()) {
            dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.CDMA_EMERGENCY_CALLBACK_MODE);
        }
        if (this.mFeatureFlags.satelliteInternet() && dataNetwork.getTransport() != 2 && this.mServiceState.isUsingNonTerrestrialNetwork() != dataNetwork.isSatellite()) {
            dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.DATA_NETWORK_TRANSPORT_NOT_ALLOWED);
        }
        if (isEsimBootStrapProvisioningActivated() && dataNetwork.getTransport() == 1) {
            if (isEsimBootStrapMaxDataLimitReached()) {
                log("BootStrap Sim Data Usage limit reached");
                dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.DATA_LIMIT_REACHED);
            } else if (!hasMessages(16)) {
                sendMessageDelayed(obtainMessage(16, DataEvaluation.DataEvaluationReason.CHECK_DATA_USAGE), this.mDataConfigManager.getReevaluateBootstrapSimDataUsageMillis());
            } else {
                log("skip scheduling evaluating existing data networks since alreadyscheduled");
            }
        }
        if (isOnlySingleDataNetworkAllowed(dataNetwork.getTransport()) && !hasCapabilityExemptsFromSinglePdnRule(dataNetwork.getNetworkCapabilities().getCapabilities())) {
            if (this.mAllNetworkRequestList.stream().filter(new Predicate() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda52
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    boolean lambda$evaluateDataNetwork$10;
                    lambda$evaluateDataNetwork$10 = DataNetworkController.this.lambda$evaluateDataNetwork$10(dataNetwork, (TelephonyNetworkRequest) obj);
                    return lambda$evaluateDataNetwork$10;
                }
            }).filter(new Predicate() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda53
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    boolean lambda$evaluateDataNetwork$11;
                    lambda$evaluateDataNetwork$11 = DataNetworkController.this.lambda$evaluateDataNetwork$11((TelephonyNetworkRequest) obj);
                    return lambda$evaluateDataNetwork$11;
                }
            }).anyMatch(new Predicate() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda54
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    boolean lambda$evaluateDataNetwork$12;
                    lambda$evaluateDataNetwork$12 = DataNetworkController.lambda$evaluateDataNetwork$12(DataNetwork.this, (TelephonyNetworkRequest) obj);
                    return lambda$evaluateDataNetwork$12;
                }
            })) {
                dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.ONLY_ALLOWED_SINGLE_NETWORK);
            } else {
                log("evaluateDataNetwork: " + dataNetwork + " has the highest priority. No need to tear down");
            }
        }
        boolean hasNetworkCapabilityInNetworkRequests = dataNetwork.hasNetworkCapabilityInNetworkRequests(33);
        if (!dataNetwork.shouldDelayImsTearDownDueToInCall()) {
            if (hasNetworkCapabilityInNetworkRequests && dataNetwork.getTransport() == 1 && (networkRegistrationInfo = this.mServiceState.getNetworkRegistrationInfo(2, 1)) != null && (dataSpecificInfo = networkRegistrationInfo.getDataSpecificInfo()) != null && dataSpecificInfo.getVopsSupportInfo() != null && !dataSpecificInfo.getVopsSupportInfo().isVopsSupported() && !this.mDataConfigManager.shouldKeepNetworkUpInNonVops(networkRegistrationInfo.getNetworkRegistrationState())) {
                dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.VOPS_NOT_SUPPORTED);
            }
            if (this.mAccessNetworksManager.getPreferredTransportByNetworkCapability(dataNetwork.getApnTypeNetworkCapability()) != dataNetwork.getTransport() && this.mDataRetryManager.isDataNetworkHandoverRetryStopped(dataNetwork)) {
                dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.HANDOVER_RETRY_STOPPED);
            }
        } else if (hasNetworkCapabilityInNetworkRequests) {
            log("Ignored VoPS check due to delay IMS tear down until call ends.");
        }
        boolean z = (this.mDataSettingsManager.isDataEnabled() || this.mDataNetworkControllerImpl.haveVsimIgnoreUserDataSetting()) ? false : true;
        if (this.mServiceState.getDataRoaming() && !this.mDataSettingsManager.isDataRoamingEnabled()) {
            dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.ROAMING_DISABLED);
        }
        if (dataEvaluationReason == DataEvaluation.DataEvaluationReason.ROAMING_DISABLED_SPECIAL_SIM) {
            dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.ROAMING_DISABLED);
        }
        int dataNetworkType = getDataNetworkType(dataNetwork.getTransport());
        DataProfile dataProfile = dataNetwork.getDataProfile();
        if (dataProfile.getApnSetting() != null) {
            z = (this.mDataSettingsManager.isDataEnabled(DataUtils.networkCapabilityToApnType(dataNetwork.getApnTypeNetworkCapability())) || this.mDataNetworkControllerImpl.haveVsimIgnoreUserDataSetting()) ? false : true;
            if (dataNetworkType != 0 && !dataProfile.getApnSetting().canSupportLingeringNetworkType(dataNetworkType)) {
                log("networkType=" + TelephonyManager.getNetworkTypeName(dataNetworkType) + ", networkTypeBitmask=" + TelephonyManager.convertNetworkTypeBitmaskToString(dataProfile.getApnSetting().getNetworkTypeBitmask()) + ", lingeringNetworkTypeBitmask=" + TelephonyManager.convertNetworkTypeBitmaskToString(dataProfile.getApnSetting().getLingeringNetworkTypeBitmask()));
                dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.DATA_NETWORK_TYPE_NOT_ALLOWED);
            }
        }
        if (z) {
            dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.DATA_DISABLED);
        }
        if (!this.mDataProfileManager.isDataProfileCompatible(dataProfile)) {
            dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.DATA_PROFILE_INVALID);
        }
        IOplusDataProfileManager iOplusDataProfileManager = (IOplusDataProfileManager) OplusTelephonyFactory.getFeatureFromCache(this.mPhone.getPhoneId(), IOplusDataProfileManager.DEFAULT);
        if (dataNetwork.isInternetSupported() && !this.mDataProfileManager.isDataProfilePreferred(dataProfile) && (this.mDataProfileManager.canPreferredDataProfileSatisfy(dataNetwork.getAttachedNetworkRequestList()) || (iOplusDataProfileManager != null && iOplusDataProfileManager.isAnyPreferredDataProfileExisting()))) {
            dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.DATA_PROFILE_NOT_PREFERRED);
        }
        IOplusDataNetworkController iOplusDataNetworkController2 = this.mDataNetworkControllerImpl;
        if (iOplusDataNetworkController2 != null) {
            iOplusDataNetworkController2.oplusEvaluateDataNetwork(dataEvaluation, dataNetwork, dataEvaluationReason, dataNetwork.getTransport());
        }
        if (!dataEvaluation.containsDisallowedReasons()) {
            dataEvaluation.addDataAllowedReason(DataEvaluation.DataAllowedReason.NORMAL);
        } else if (!dataEvaluation.containsHardDisallowedReasons()) {
            if ((this.mDataNetworkControllerImpl.isInEmergencyCall() || this.mPhone.isInEcm()) && dataNetwork.isEmergencySupl()) {
                dataEvaluation.addDataAllowedReason(DataEvaluation.DataAllowedReason.EMERGENCY_SUPL);
            } else if (!dataNetwork.getNetworkCapabilities().hasCapability(13) && dataNetwork.getAttachedNetworkRequestList().stream().allMatch(new Predicate() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda55
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    boolean isValidRestrictedRequest;
                    isValidRestrictedRequest = DataNetworkController.this.isValidRestrictedRequest((TelephonyNetworkRequest) obj);
                    return isValidRestrictedRequest;
                }
            })) {
                dataEvaluation.addDataAllowedReason(DataEvaluation.DataAllowedReason.RESTRICTED_REQUEST);
            } else if (dataNetwork.getTransport() == 2) {
                dataEvaluation.addDataAllowedReason(DataEvaluation.DataAllowedReason.UNMETERED_USAGE);
            } else if (!this.mDataConfigManager.isAnyMeteredCapability(dataNetwork.getNetworkCapabilities().getCapabilities(), this.mServiceState.getDataRoaming())) {
                dataEvaluation.addDataAllowedReason(DataEvaluation.DataAllowedReason.UNMETERED_USAGE);
            }
        }
        boolean z2 = hasNetworkCapabilityInNetworkRequests && this.mIsSrvccHandoverInProcess;
        if (dataEvaluation.containsOnly(DataEvaluation.DataDisallowedReason.DATA_NETWORK_TYPE_NOT_ALLOWED) && (dataNetwork.shouldDelayImsTearDownDueToInCall() || z2)) {
            dataEvaluation.addDataAllowedReason(DataEvaluation.DataAllowedReason.IN_VOICE_CALL);
        }
        log("Evaluated " + dataNetwork + ", " + dataEvaluation);
        return dataEvaluation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$evaluateDataNetwork$10(DataNetwork dataNetwork, TelephonyNetworkRequest telephonyNetworkRequest) {
        return dataNetwork.getTransport() == this.mAccessNetworksManager.getPreferredTransportByNetworkCapability(telephonyNetworkRequest.getApnTypeNetworkCapability());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$evaluateDataNetwork$11(TelephonyNetworkRequest telephonyNetworkRequest) {
        return !hasCapabilityExemptsFromSinglePdnRule(telephonyNetworkRequest.getCapabilities());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$evaluateDataNetwork$12(DataNetwork dataNetwork, TelephonyNetworkRequest telephonyNetworkRequest) {
        return telephonyNetworkRequest.getPriority() > dataNetwork.getPriority();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0027, code lost:
    
        if (r6.hasCapability(37) != false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean canConnectivityTransportSatisfyNetworkRequest(@androidx.annotation.NonNull com.android.internal.telephony.data.TelephonyNetworkRequest r6, int r7) {
        /*
            r5 = this;
            r0 = 2
            r1 = 1
            if (r7 != r0) goto L5
            return r1
        L5:
            android.telephony.ServiceState r7 = r5.mServiceState
            boolean r7 = r7.isUsingNonTerrestrialNetwork()
            r0 = 0
            if (r7 == 0) goto L2a
            r7 = 13
            boolean r7 = r6.hasCapability(r7)
            if (r7 == 0) goto L2a
            com.android.internal.telephony.data.DataConfigManager r7 = r5.mDataConfigManager
            int r7 = r7.getSatelliteDataSupportMode()
            if (r7 == 0) goto L29
            if (r7 == r1) goto L21
            goto L2a
        L21:
            r7 = 37
            boolean r7 = r6.hasCapability(r7)     // Catch: java.lang.Exception -> L2a
            if (r7 == 0) goto L2a
        L29:
            return r0
        L2a:
            boolean r7 = r6.hasTransport(r0)
            r2 = 10
            if (r7 != 0) goto L39
            boolean r7 = r6.hasTransport(r2)
            if (r7 != 0) goto L39
            return r1
        L39:
            boolean r7 = r6.hasTransport(r0)
            if (r7 == 0) goto L5c
            int[] r7 = r6.getCapabilities()
            java.util.stream.IntStream r7 = java.util.Arrays.stream(r7)
            com.android.internal.telephony.data.DataConfigManager r3 = r5.mDataConfigManager
            java.util.Set r3 = r3.getForcedCellularTransportCapabilities()
            java.util.Objects.requireNonNull(r3)
            com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda46 r4 = new com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda46
            r4.<init>(r3)
            boolean r7 = r7.anyMatch(r4)
            if (r7 == 0) goto L5c
            return r1
        L5c:
            android.telephony.ServiceState r7 = r5.mServiceState
            boolean r7 = r7.isUsingNonTerrestrialNetwork()
            if (r7 == 0) goto L6a
            boolean r7 = r6.hasTransport(r2)
            if (r7 != 0) goto L7a
        L6a:
            android.telephony.ServiceState r5 = r5.mServiceState
            boolean r5 = r5.isUsingNonTerrestrialNetwork()
            if (r5 != 0) goto L79
            boolean r5 = r6.hasTransport(r0)
            if (r5 == 0) goto L79
            goto L7a
        L79:
            r1 = r0
        L7a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.data.DataNetworkController.canConnectivityTransportSatisfyNetworkRequest(com.android.internal.telephony.data.TelephonyNetworkRequest, int):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isValidRestrictedRequest(@NonNull TelephonyNetworkRequest telephonyNetworkRequest) {
        if (!this.mFeatureFlags.satelliteInternet()) {
            return (telephonyNetworkRequest.hasCapability(2) || telephonyNetworkRequest.hasCapability(29)) ? false : true;
        }
        if (telephonyNetworkRequest.hasCapability(2) || telephonyNetworkRequest.hasCapability(29) || telephonyNetworkRequest.hasCapability(0)) {
            return false;
        }
        return (this.mServiceState.isUsingNonTerrestrialNetwork() && telephonyNetworkRequest.hasCapability(12)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onReevaluateExistingDataNetworks(@NonNull DataEvaluation.DataEvaluationReason dataEvaluationReason) {
        if (this.mDataNetworkList.isEmpty()) {
            log("onReevaluateExistingDataNetworks: No existing data networks to re-evaluate.");
            return;
        }
        log("Re-evaluating " + this.mDataNetworkList.size() + " existing data networks due to " + dataEvaluationReason);
        for (DataNetwork dataNetwork : this.mDataNetworkList) {
            if (dataNetwork.isConnecting() || dataNetwork.isConnected()) {
                DataEvaluation evaluateDataNetwork = evaluateDataNetwork(dataNetwork, dataEvaluationReason);
                IOplusDataNetworkController iOplusDataNetworkController = this.mDataNetworkControllerImpl;
                if (iOplusDataNetworkController != null && !iOplusDataNetworkController.isShareSlaveDevice()) {
                    this.mDataNetworkControllerImpl.oplusEvaluateDataNetwork(evaluateDataNetwork, dataNetwork, dataEvaluationReason, dataNetwork.getTransport());
                }
                IOplusDataNetworkController iOplusDataNetworkController2 = this.mDataNetworkControllerImpl;
                if (iOplusDataNetworkController2 != null) {
                    iOplusDataNetworkController2.addDisallowedReasonsForDun(dataNetwork, evaluateDataNetwork, this.mDataNetworkList);
                }
                IOplusDataNetworkController iOplusDataNetworkController3 = this.mDataNetworkControllerImpl;
                if (iOplusDataNetworkController3 != null) {
                    iOplusDataNetworkController3.oplusEvaluateForWifiCelluarDualData(evaluateDataNetwork, dataNetwork, dataEvaluationReason);
                }
                if (evaluateDataNetwork.containsDisallowedReasons()) {
                    tearDownGracefully(dataNetwork, getTearDownReason(evaluateDataNetwork));
                }
            }
        }
    }

    @NonNull
    private DataEvaluation evaluateDataNetworkHandover(@NonNull DataNetwork dataNetwork) {
        boolean lastKnownRoamingState;
        DataSpecificRegistrationInfo dataSpecificInfo;
        DataEvaluation dataEvaluation = new DataEvaluation(DataEvaluation.DataEvaluationReason.DATA_HANDOVER);
        if (!dataNetwork.isConnecting() && !dataNetwork.isConnected()) {
            dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.ILLEGAL_STATE);
            return dataEvaluation;
        }
        if (this.mDataConfigManager.isEnhancedIwlanHandoverCheckEnabled()) {
            NetworkRegistrationInfo networkRegistrationInfo = this.mServiceState.getNetworkRegistrationInfo(2, DataUtils.getTargetTransport(dataNetwork.getTransport()));
            if (networkRegistrationInfo != null) {
                if (!networkRegistrationInfo.isInService() && (!isMtkImsDataSupport() || !dataNetwork.getNetworkCapabilities().hasCapability(4))) {
                    dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.NOT_IN_SERVICE);
                }
                if (isMtkImsDataSupport()) {
                    DataEvaluation.DataDisallowedReason dataDisallowedReason = DataEvaluation.DataDisallowedReason.NOT_IN_SERVICE;
                    if (dataEvaluation.contains(dataDisallowedReason) && (dataNetwork.getNetworkCapabilities().hasCapability(4) || dataNetwork.getNetworkCapabilities().hasCapability(0))) {
                        dataEvaluation.removeDataDisallowedReason(dataDisallowedReason);
                    }
                }
                if (dataNetwork.getAttachedNetworkRequestList().stream().anyMatch(new Predicate() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda57
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        boolean hasCapability;
                        hasCapability = ((TelephonyNetworkRequest) obj).hasCapability(33);
                        return hasCapability;
                    }
                }) && (dataSpecificInfo = networkRegistrationInfo.getDataSpecificInfo()) != null && dataSpecificInfo.getVopsSupportInfo() != null && !dataSpecificInfo.getVopsSupportInfo().isVopsSupported() && !this.mDataConfigManager.shouldKeepNetworkUpInNonVops(networkRegistrationInfo.getNetworkRegistrationState())) {
                    dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.VOPS_NOT_SUPPORTED);
                }
                if (dataEvaluation.containsDisallowedReasons()) {
                    return dataEvaluation;
                }
            }
        }
        if (this.mDataConfigManager.isIwlanHandoverPolicyEnabled()) {
            List<HandoverRule> handoverRules = this.mDataConfigManager.getHandoverRules();
            int dataNetworkType = getDataNetworkType(dataNetwork.getTransport());
            if (dataNetworkType == 0) {
                dataNetworkType = dataNetwork.getLastKnownDataNetworkType();
            }
            int networkTypeToAccessNetworkType = DataUtils.networkTypeToAccessNetworkType(dataNetworkType);
            NetworkRegistrationInfo networkRegistrationInfo2 = this.mServiceState.getNetworkRegistrationInfo(2, 1);
            if (networkRegistrationInfo2 != null && networkRegistrationInfo2.isInService()) {
                lastKnownRoamingState = this.mServiceState.getDataRoamingFromRegistration();
            } else {
                lastKnownRoamingState = dataNetwork.getLastKnownRoamingState();
            }
            int networkTypeToAccessNetworkType2 = DataUtils.networkTypeToAccessNetworkType(getDataNetworkType(DataUtils.getTargetTransport(dataNetwork.getTransport())));
            final NetworkCapabilities networkCapabilities = dataNetwork.getNetworkCapabilities();
            log("evaluateDataNetworkHandover: source=" + AccessNetworkConstants.AccessNetworkType.toString(networkTypeToAccessNetworkType) + ", target=" + AccessNetworkConstants.AccessNetworkType.toString(networkTypeToAccessNetworkType2) + ", roaming=" + lastKnownRoamingState + ", ServiceState=" + this.mServiceState + ", capabilities=" + networkCapabilities);
            for (HandoverRule handoverRule : handoverRules) {
                if (!handoverRule.isOnlyForRoaming || lastKnownRoamingState) {
                    if (handoverRule.sourceAccessNetworks.contains(Integer.valueOf(networkTypeToAccessNetworkType)) && handoverRule.targetAccessNetworks.contains(Integer.valueOf(networkTypeToAccessNetworkType2))) {
                        if (!handoverRule.networkCapabilities.isEmpty()) {
                            Stream<Integer> stream = handoverRule.networkCapabilities.stream();
                            Objects.requireNonNull(networkCapabilities);
                            if (stream.anyMatch(new Predicate() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda58
                                @Override // java.util.function.Predicate
                                public final boolean test(Object obj) {
                                    return networkCapabilities.hasCapability(((Integer) obj).intValue());
                                }
                            })) {
                            }
                        }
                        log("evaluateDataNetworkHandover: Matched " + handoverRule);
                        if (handoverRule.type == 2) {
                            dataEvaluation.addDataDisallowedReason(DataEvaluation.DataDisallowedReason.NOT_ALLOWED_BY_POLICY);
                        } else {
                            dataEvaluation.addDataAllowedReason(DataEvaluation.DataAllowedReason.NORMAL);
                        }
                        log("evaluateDataNetworkHandover: " + dataEvaluation);
                        return dataEvaluation;
                    }
                }
            }
            log("evaluateDataNetworkHandover: Did not find matching rule.");
        } else {
            log("evaluateDataNetworkHandover: IWLAN handover policy not enabled.");
        }
        dataEvaluation.addDataAllowedReason(DataEvaluation.DataAllowedReason.NORMAL);
        return dataEvaluation;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.android.internal.telephony.data.DataNetworkController$14, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static /* synthetic */ class AnonymousClass14 {
        static final /* synthetic */ int[] $SwitchMap$com$android$internal$telephony$data$DataEvaluation$DataDisallowedReason;

        static {
            int[] iArr = new int[DataEvaluation.DataDisallowedReason.values().length];
            $SwitchMap$com$android$internal$telephony$data$DataEvaluation$DataDisallowedReason = iArr;
            try {
                iArr[DataEvaluation.DataDisallowedReason.DATA_DISABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$data$DataEvaluation$DataDisallowedReason[DataEvaluation.DataDisallowedReason.ROAMING_DISABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$data$DataEvaluation$DataDisallowedReason[DataEvaluation.DataDisallowedReason.DEFAULT_DATA_UNSELECTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$data$DataEvaluation$DataDisallowedReason[DataEvaluation.DataDisallowedReason.NOT_IN_SERVICE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$data$DataEvaluation$DataDisallowedReason[DataEvaluation.DataDisallowedReason.DATA_CONFIG_NOT_READY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$data$DataEvaluation$DataDisallowedReason[DataEvaluation.DataDisallowedReason.SIM_NOT_READY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$data$DataEvaluation$DataDisallowedReason[DataEvaluation.DataDisallowedReason.CONCURRENT_VOICE_DATA_NOT_ALLOWED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$data$DataEvaluation$DataDisallowedReason[DataEvaluation.DataDisallowedReason.SERVICE_OPTION_NOT_SUPPORTED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$data$DataEvaluation$DataDisallowedReason[DataEvaluation.DataDisallowedReason.RADIO_POWER_OFF.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$data$DataEvaluation$DataDisallowedReason[DataEvaluation.DataDisallowedReason.PENDING_TEAR_DOWN_ALL.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$data$DataEvaluation$DataDisallowedReason[DataEvaluation.DataDisallowedReason.RADIO_DISABLED_BY_CARRIER.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$data$DataEvaluation$DataDisallowedReason[DataEvaluation.DataDisallowedReason.DATA_SERVICE_NOT_READY.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$data$DataEvaluation$DataDisallowedReason[DataEvaluation.DataDisallowedReason.NO_SUITABLE_DATA_PROFILE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$data$DataEvaluation$DataDisallowedReason[DataEvaluation.DataDisallowedReason.DATA_NETWORK_TYPE_NOT_ALLOWED.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$data$DataEvaluation$DataDisallowedReason[DataEvaluation.DataDisallowedReason.CDMA_EMERGENCY_CALLBACK_MODE.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$data$DataEvaluation$DataDisallowedReason[DataEvaluation.DataDisallowedReason.RETRY_SCHEDULED.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$data$DataEvaluation$DataDisallowedReason[DataEvaluation.DataDisallowedReason.DATA_THROTTLED.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$data$DataEvaluation$DataDisallowedReason[DataEvaluation.DataDisallowedReason.DATA_PROFILE_INVALID.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$data$DataEvaluation$DataDisallowedReason[DataEvaluation.DataDisallowedReason.DATA_PROFILE_NOT_PREFERRED.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$data$DataEvaluation$DataDisallowedReason[DataEvaluation.DataDisallowedReason.NOT_ALLOWED_BY_POLICY.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$data$DataEvaluation$DataDisallowedReason[DataEvaluation.DataDisallowedReason.ILLEGAL_STATE.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$data$DataEvaluation$DataDisallowedReason[DataEvaluation.DataDisallowedReason.VOPS_NOT_SUPPORTED.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$data$DataEvaluation$DataDisallowedReason[DataEvaluation.DataDisallowedReason.ONLY_ALLOWED_SINGLE_NETWORK.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$data$DataEvaluation$DataDisallowedReason[DataEvaluation.DataDisallowedReason.HANDOVER_RETRY_STOPPED.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$data$DataEvaluation$DataDisallowedReason[DataEvaluation.DataDisallowedReason.DATA_LIMIT_REACHED.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                $SwitchMap$com$android$internal$telephony$data$DataEvaluation$DataDisallowedReason[DataEvaluation.DataDisallowedReason.DATA_NETWORK_TRANSPORT_NOT_ALLOWED.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
        }
    }

    @DataNetwork.TearDownReason
    private static int getTearDownReason(@NonNull DataEvaluation dataEvaluation) {
        if (dataEvaluation.containsDisallowedReasons()) {
            switch (AnonymousClass14.$SwitchMap$com$android$internal$telephony$data$DataEvaluation$DataDisallowedReason[dataEvaluation.getDataDisallowedReasons().get(0).ordinal()]) {
                case 1:
                    return 4;
                case 2:
                    return 7;
                case 3:
                    return 17;
                case 4:
                    return 18;
                case 5:
                    return 19;
                case 6:
                    return 2;
                case 7:
                    return 8;
                case 8:
                    return 9;
                case 9:
                    return 3;
                case 10:
                    return 20;
                case 11:
                    return 11;
                case 12:
                    return 10;
                case 13:
                    return 21;
                case 14:
                    return 6;
                case 15:
                    return 22;
                case 16:
                    return 23;
                case 17:
                    return 24;
                case 18:
                    return 25;
                case 19:
                    return 26;
                case 20:
                    return 27;
                case 21:
                    return 28;
                case 22:
                    return 16;
                case 23:
                    return 29;
                case 24:
                    return 13;
                case 25:
                    return 31;
                case 26:
                    return 32;
            }
        }
        return 0;
    }

    public boolean isInternetNetwork(int i) {
        for (DataNetwork dataNetwork : this.mDataNetworkList) {
            if (dataNetwork.getId() == i && dataNetwork.isConnected() && dataNetwork.isInternetSupported()) {
                return true;
            }
        }
        return false;
    }

    private boolean isDataDormant() {
        return this.mDataNetworkList.stream().anyMatch(new Predicate() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda30
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$isDataDormant$14;
                lambda$isDataDormant$14 = DataNetworkController.lambda$isDataDormant$14((DataNetwork) obj);
                return lambda$isDataDormant$14;
            }
        }) && this.mDataNetworkList.stream().noneMatch(new Predicate() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda31
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$isDataDormant$15;
                lambda$isDataDormant$15 = DataNetworkController.lambda$isDataDormant$15((DataNetwork) obj);
                return lambda$isDataDormant$15;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$isDataDormant$14(DataNetwork dataNetwork) {
        return dataNetwork.getLinkStatus() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$isDataDormant$15(DataNetwork dataNetwork) {
        return dataNetwork.getLinkStatus() == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateDataActivity() {
        int dataActivity;
        if (isDataDormant()) {
            dataActivity = 4;
        } else {
            dataActivity = this.mPhone.getLinkBandwidthEstimator() != null ? this.mPhone.getLinkBandwidthEstimator().getDataActivity() : 0;
        }
        if (this.mDataActivity != dataActivity) {
            logv("updateDataActivity: dataActivity=" + DataUtils.dataActivityToString(dataActivity));
            this.mDataActivity = dataActivity;
            this.mPhone.notifyDataActivity();
        }
    }

    public void removeNetworkRequest(@NonNull TelephonyNetworkRequest telephonyNetworkRequest) {
        sendMessage(obtainMessage(3, telephonyNetworkRequest));
    }

    private void onRemoveNetworkRequest(@NonNull final TelephonyNetworkRequest telephonyNetworkRequest) {
        IOplusDataNetworkController iOplusDataNetworkController = this.mDataNetworkControllerImpl;
        if (iOplusDataNetworkController != null) {
            iOplusDataNetworkController.oplusRemoveNetworkRequests(telephonyNetworkRequest);
        }
        TelephonyNetworkRequest telephonyNetworkRequest2 = (TelephonyNetworkRequest) this.mAllNetworkRequestList.stream().filter(new Predicate() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda27
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$onRemoveNetworkRequest$16;
                lambda$onRemoveNetworkRequest$16 = DataNetworkController.lambda$onRemoveNetworkRequest$16(TelephonyNetworkRequest.this, (TelephonyNetworkRequest) obj);
                return lambda$onRemoveNetworkRequest$16;
            }
        }).findFirst().orElse(null);
        if (telephonyNetworkRequest2 == null || !this.mAllNetworkRequestList.remove(telephonyNetworkRequest2)) {
            loge("onRemoveNetworkRequest: Network request does not exist. " + telephonyNetworkRequest2);
            return;
        }
        if (telephonyNetworkRequest2.hasCapability(4)) {
            this.mImsThrottleCounter.addOccurrence();
            this.mLastReleasedImsRequestCapabilities = telephonyNetworkRequest2.getCapabilities();
            this.mLastImsOperationIsRelease = true;
        }
        if (telephonyNetworkRequest2.getAttachedNetwork() != null) {
            telephonyNetworkRequest2.getAttachedNetwork().detachNetworkRequest(telephonyNetworkRequest2, false);
        }
        log("onRemoveNetworkRequest: Removed " + telephonyNetworkRequest2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$onRemoveNetworkRequest$16(TelephonyNetworkRequest telephonyNetworkRequest, TelephonyNetworkRequest telephonyNetworkRequest2) {
        return telephonyNetworkRequest2.equals(telephonyNetworkRequest);
    }

    public boolean isNetworkRequestExisting(@NonNull TelephonyNetworkRequest telephonyNetworkRequest) {
        return this.mAllNetworkRequestList.contains(telephonyNetworkRequest);
    }

    @Nullable
    public DataNetwork getDataNetworkByInterface(@NonNull final String str) {
        return this.mDataNetworkList.stream().filter(new Predicate() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$getDataNetworkByInterface$17;
                lambda$getDataNetworkByInterface$17 = DataNetworkController.lambda$getDataNetworkByInterface$17((DataNetwork) obj);
                return lambda$getDataNetworkByInterface$17;
            }
        }).filter(new Predicate() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$getDataNetworkByInterface$18;
                lambda$getDataNetworkByInterface$18 = DataNetworkController.lambda$getDataNetworkByInterface$18(str, (DataNetwork) obj);
                return lambda$getDataNetworkByInterface$18;
            }
        }).findFirst().orElse(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getDataNetworkByInterface$17(DataNetwork dataNetwork) {
        return (dataNetwork.isDisconnecting() || dataNetwork.isDisconnected()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getDataNetworkByInterface$18(String str, DataNetwork dataNetwork) {
        return str.equals(dataNetwork.getLinkProperties().getInterfaceName());
    }

    public boolean isEsimBootStrapProvisioningActivated() {
        SubscriptionInfoInternal subscriptionInfoInternal;
        return this.mFeatureFlags.esimBootstrapProvisioningFlag() && (subscriptionInfoInternal = SubscriptionManagerService.getInstance().getSubscriptionInfoInternal(this.mPhone.getSubId())) != null && subscriptionInfoInternal.getProfileClass() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void registerImsFeatureRegistrationState(int i, final int i2) {
        RegistrationManager.RegistrationCallback registrationCallback = new RegistrationManager.RegistrationCallback() { // from class: com.android.internal.telephony.data.DataNetworkController.11
            @Override // android.telephony.ims.RegistrationManager.RegistrationCallback
            public void onRegistered(@NonNull ImsRegistrationAttributes imsRegistrationAttributes) {
                DataNetworkController.this.log("IMS " + DataUtils.imsFeatureToString(i2) + " registered. Attributes=" + imsRegistrationAttributes);
                DataNetworkController.this.mRegisteredImsFeatures.add(Integer.valueOf(i2));
            }

            @Override // android.telephony.ims.RegistrationManager.RegistrationCallback
            public void onUnregistered(@NonNull ImsReasonInfo imsReasonInfo) {
                DataNetworkController.this.log("IMS " + DataUtils.imsFeatureToString(i2) + " deregistered. Info=" + imsReasonInfo);
                DataNetworkController.this.mRegisteredImsFeatures.remove(Integer.valueOf(i2));
                DataNetworkController.this.evaluatePendingImsDeregDataNetworks();
            }
        };
        try {
            if (i2 == 1) {
                this.mImsManager.getImsMmTelManager(i).registerImsRegistrationCallback(new DataNetworkController$$ExternalSyntheticLambda3(this), registrationCallback);
            } else if (i2 == 2) {
                this.mImsManager.getImsRcsManager(i).registerImsRegistrationCallback(new DataNetworkController$$ExternalSyntheticLambda3(this), registrationCallback);
            }
            this.mImsFeatureRegistrationCallbacks.put(i2, registrationCallback);
            log("Successfully register " + DataUtils.imsFeatureToString(i2) + " registration state. subId=" + i);
        } catch (ImsException e) {
            loge("updateImsFeatureRegistrationStateListening: subId=" + i + ", imsFeature=" + DataUtils.imsFeatureToString(i2) + ", " + e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unregisterImsFeatureRegistrationState(int i, int i2) {
        RegistrationManager.RegistrationCallback registrationCallback = this.mImsFeatureRegistrationCallbacks.get(i2);
        if (registrationCallback != null) {
            if (i2 == 1) {
                this.mImsManager.getImsMmTelManager(i).unregisterImsRegistrationCallback(registrationCallback);
            } else if (i2 == 2) {
                this.mImsManager.getImsRcsManager(i).unregisterImsRegistrationCallback(registrationCallback);
            }
            log("Successfully unregistered " + DataUtils.imsFeatureToString(i2) + " registration state. sudId=" + i);
            this.mImsFeatureRegistrationCallbacks.remove(i2);
        }
    }

    private void registerImsStateCallback(final int i) {
        Function function = new Function() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda51
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                ImsStateCallback lambda$registerImsStateCallback$19;
                lambda$registerImsStateCallback$19 = DataNetworkController.this.lambda$registerImsStateCallback$19(i, (Integer) obj);
                return lambda$registerImsStateCallback$19;
            }
        };
        try {
            ImsStateCallback imsStateCallback = (ImsStateCallback) function.apply(1);
            this.mImsManager.getImsMmTelManager(i).registerImsStateCallback(new DataNetworkController$$ExternalSyntheticLambda3(this), imsStateCallback);
            this.mImsStateCallbacks.put(1, imsStateCallback);
            log("Successfully register MMTEL state on sub " + i);
            ImsStateCallback imsStateCallback2 = (ImsStateCallback) function.apply(2);
            this.mImsManager.getImsRcsManager(i).registerImsStateCallback(new DataNetworkController$$ExternalSyntheticLambda3(this), imsStateCallback2);
            this.mImsStateCallbacks.put(2, imsStateCallback2);
            log("Successfully register RCS state on sub " + i);
        } catch (ImsException e) {
            loge("Exception when registering IMS state callback. " + e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ImsStateCallback lambda$registerImsStateCallback$19(final int i, final Integer num) {
        return new ImsStateCallback() { // from class: com.android.internal.telephony.data.DataNetworkController.12
            @Override // android.telephony.ims.ImsStateCallback
            public void onError() {
            }

            @Override // android.telephony.ims.ImsStateCallback
            public void onUnavailable(int i2) {
                DataNetworkController.this.unregisterImsFeatureRegistrationState(i, num.intValue());
            }

            @Override // android.telephony.ims.ImsStateCallback
            public void onAvailable() {
                DataNetworkController.this.mImsFeaturePackageName.put(num.intValue(), ImsResolver.getInstance().getConfiguredImsServicePackageName(DataNetworkController.this.mPhone.getPhoneId(), num.intValue()));
                DataNetworkController.this.registerImsFeatureRegistrationState(i, num.intValue());
            }
        };
    }

    private void unregisterImsStateCallbacks(int i) {
        ImsStateCallback imsStateCallback = this.mImsStateCallbacks.get(1);
        if (imsStateCallback != null) {
            this.mImsManager.getImsMmTelManager(i).unregisterImsStateCallback(imsStateCallback);
            this.mImsStateCallbacks.remove(1);
            log("Unregister MMTEL state on sub " + i);
        }
        ImsStateCallback imsStateCallback2 = this.mImsStateCallbacks.get(2);
        if (imsStateCallback2 != null) {
            this.mImsManager.getImsRcsManager(i).unregisterImsStateCallback(imsStateCallback2);
            this.mImsStateCallbacks.remove(2);
            log("Unregister RCS state on sub " + i);
        }
    }

    private void onSubscriptionChanged() {
        IOplusDataNetworkController iOplusDataNetworkController = this.mDataNetworkControllerImpl;
        if (iOplusDataNetworkController != null) {
            iOplusDataNetworkController.onSubscriptionChanged();
        }
        if (this.mSubId != this.mPhone.getSubId()) {
            log("onDataConfigUpdated: mSubId changed from " + this.mSubId + " to " + this.mPhone.getSubId());
            if (isImsGracefulTearDownSupported()) {
                if (SubscriptionManager.isValidSubscriptionId(this.mPhone.getSubId())) {
                    registerImsStateCallback(this.mPhone.getSubId());
                } else {
                    unregisterImsStateCallbacks(this.mSubId);
                }
            }
            this.mSubId = this.mPhone.getSubId();
            updateSubscriptionPlans();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onCarrierConfigUpdated() {
        StringBuilder sb = new StringBuilder();
        sb.append("onCarrierConfigUpdated: config is ");
        sb.append(this.mDataConfigManager.isConfigCarrierSpecific() ? PhoneConfigurationManager.SSSS : "not ");
        sb.append("carrier specific. mSimState=");
        sb.append(TelephonyManager.simStateToString(this.mSimState));
        log(sb.toString());
        updateNetworkRequestsPriority();
        onReevaluateUnsatisfiedNetworkRequests(DataEvaluation.DataEvaluationReason.DATA_CONFIG_CHANGED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDeviceConfigUpdated() {
        log("onDeviceConfigUpdated: DeviceConfig updated.");
        updateAnomalySlidingWindowCounters();
    }

    private void updateNetworkRequestsPriority() {
        Iterator<TelephonyNetworkRequest> it = this.mAllNetworkRequestList.iterator();
        while (it.hasNext()) {
            it.next().updatePriority();
        }
    }

    private void updateAnomalySlidingWindowCounters() {
        this.mImsThrottleCounter = new SlidingWindowEventCounter(this.mDataConfigManager.getAnomalyImsReleaseRequestThreshold().timeWindow, this.mDataConfigManager.getAnomalyImsReleaseRequestThreshold().eventNumOccurrence);
        this.mNetworkUnwantedCounter = new SlidingWindowEventCounter(this.mDataConfigManager.getAnomalyNetworkUnwantedThreshold().timeWindow, this.mDataConfigManager.getAnomalyNetworkUnwantedThreshold().eventNumOccurrence);
        this.mSetupDataCallWwanFailureCounter = new SlidingWindowEventCounter(this.mDataConfigManager.getAnomalySetupDataCallThreshold().timeWindow, this.mDataConfigManager.getAnomalySetupDataCallThreshold().eventNumOccurrence);
        this.mSetupDataCallWlanFailureCounter = new SlidingWindowEventCounter(this.mDataConfigManager.getAnomalySetupDataCallThreshold().timeWindow, this.mDataConfigManager.getAnomalySetupDataCallThreshold().eventNumOccurrence);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onTrackNetworkUnwanted() {
        if (this.mNetworkUnwantedCounter.addOccurrence()) {
            reportAnomaly("Network Unwanted called " + this.mNetworkUnwantedCounter.getFrequencyString(), "9f3bc55b-bfa6-4e26-afaa-5031426a66d3");
        }
    }

    @NonNull
    private NetworkRequestList findSatisfiableNetworkRequests(@NonNull final DataProfile dataProfile) {
        return new NetworkRequestList((List<TelephonyNetworkRequest>) this.mAllNetworkRequestList.stream().filter(new Predicate() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda63
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$findSatisfiableNetworkRequests$20;
                lambda$findSatisfiableNetworkRequests$20 = DataNetworkController.lambda$findSatisfiableNetworkRequests$20((TelephonyNetworkRequest) obj);
                return lambda$findSatisfiableNetworkRequests$20;
            }
        }).filter(new Predicate() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda64
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$findSatisfiableNetworkRequests$21;
                lambda$findSatisfiableNetworkRequests$21 = DataNetworkController.lambda$findSatisfiableNetworkRequests$21(dataProfile, (TelephonyNetworkRequest) obj);
                return lambda$findSatisfiableNetworkRequests$21;
            }
        }).collect(Collectors.toList()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$findSatisfiableNetworkRequests$20(TelephonyNetworkRequest telephonyNetworkRequest) {
        return telephonyNetworkRequest.getState() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$findSatisfiableNetworkRequests$21(DataProfile dataProfile, TelephonyNetworkRequest telephonyNetworkRequest) {
        return telephonyNetworkRequest.canBeSatisfiedBy(dataProfile);
    }

    private void setupDataNetwork(@NonNull DataProfile dataProfile, @Nullable DataRetryManager.DataSetupRetryEntry dataSetupRetryEntry, @NonNull DataEvaluation.DataAllowedReason dataAllowedReason) {
        log("onSetupDataNetwork: dataProfile=" + dataProfile + ", retryEntry=" + dataSetupRetryEntry + ", allowed reason=" + dataAllowedReason + ", service state=" + this.mServiceState);
        for (DataNetwork dataNetwork : this.mDataNetworkList) {
            DataProfile dataProfile2 = dataNetwork.getDataProfile();
            if (dataProfile.equals(dataProfile2) || this.mDataProfileManager.lambda$isDataProfileCompatible$19(dataProfile, dataProfile2)) {
                log("onSetupDataNetwork: Found existing data network " + dataNetwork + " using the same or a similar data profile.");
                if (dataSetupRetryEntry != null) {
                    dataSetupRetryEntry.setState(4);
                    return;
                }
                return;
            }
        }
        IOplusDataNetworkController iOplusDataNetworkController = this.mDataNetworkControllerImpl;
        if (iOplusDataNetworkController == null || iOplusDataNetworkController.canContinueSetUpDataOem(this.mDataNetworkList)) {
            NetworkRequestList checkAndAddSliceNetworkRequest = this.mDataNetworkControllerImpl.checkAndAddSliceNetworkRequest(findSatisfiableNetworkRequests(dataProfile), dataProfile);
            if (checkAndAddSliceNetworkRequest.isEmpty()) {
                log("Can't find any unsatisfied network requests that can be satisfied by this data profile.");
                if (dataSetupRetryEntry != null) {
                    dataSetupRetryEntry.setState(4);
                    return;
                }
                return;
            }
            int preferredTransportByNetworkCapability = this.mAccessNetworksManager.getPreferredTransportByNetworkCapability(checkAndAddSliceNetworkRequest.get(0).getApnTypeNetworkCapability());
            logl("Creating data network on " + AccessNetworkConstants.transportTypeToString(preferredTransportByNetworkCapability) + " with " + dataProfile + ", and attaching " + checkAndAddSliceNetworkRequest.size() + " network requests to it.");
            ApnSetting apnSetting = dataProfile.getApnSetting();
            if (Build.isMtkPlatform() && apnSetting != null && dataSetupRetryEntry == null && !this.mDataNetworkControllerImpl.isShareSlaveDevice()) {
                this.mDataNetworkControllerImpl.resetMdDataRetryCount(apnSetting);
            }
            if (apnSetting != null) {
                this.mDataNetworkControllerImpl.startTimerForSetupData(apnSetting.getApnTypeBitmask());
            }
            this.mDataNetworkList.add(new DataNetwork(this.mPhone, this.mFeatureFlags, getLooper(), this.mDataServiceManagers, dataProfile, checkAndAddSliceNetworkRequest, preferredTransportByNetworkCapability, dataAllowedReason, new AnonymousClass13(new DataNetworkController$$ExternalSyntheticLambda3(this), dataSetupRetryEntry)));
            if (this.mAnyDataNetworkExisting) {
                return;
            }
            this.mAnyDataNetworkExisting = true;
            this.mDataNetworkControllerCallbacks.forEach(new Consumer() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda47
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    DataNetworkController.this.lambda$setupDataNetwork$23((DataNetworkController.DataNetworkControllerCallback) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.android.internal.telephony.data.DataNetworkController$13, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class AnonymousClass13 extends DataNetwork.DataNetworkCallback {
        final /* synthetic */ DataRetryManager.DataSetupRetryEntry val$dataSetupRetryEntry;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass13(Executor executor, DataRetryManager.DataSetupRetryEntry dataSetupRetryEntry) {
            super(executor);
            this.val$dataSetupRetryEntry = dataSetupRetryEntry;
        }

        @Override // com.android.internal.telephony.data.DataNetwork.DataNetworkCallback
        public void onSetupDataFailed(@NonNull DataNetwork dataNetwork, @NonNull NetworkRequestList networkRequestList, int i, long j) {
            DataRetryManager.DataSetupRetryEntry dataSetupRetryEntry = this.val$dataSetupRetryEntry;
            if (dataSetupRetryEntry != null) {
                dataSetupRetryEntry.setState(2);
            }
            DataNetworkController.this.onDataNetworkSetupFailed(dataNetwork, networkRequestList, i, j);
            DataNetworkController.this.mDataNetworkControllerImpl.recordNecInfo(dataNetwork, false);
            DataNetworkController.this.mDataNetworkControllerImpl.recordNecInfo(i);
            DataNetworkController.this.mDataNetworkControllerImpl.onDataSetupCompleteOem(dataNetwork, false, i);
        }

        @Override // com.android.internal.telephony.data.DataNetwork.DataNetworkCallback
        public void onConnected(@NonNull DataNetwork dataNetwork) {
            DataRetryManager.DataSetupRetryEntry dataSetupRetryEntry = this.val$dataSetupRetryEntry;
            if (dataSetupRetryEntry != null) {
                dataSetupRetryEntry.setState(3);
            }
            DataNetworkController.this.onDataNetworkConnected(dataNetwork);
            DataNetworkController.this.mDataNetworkControllerImpl.recordNecInfo(dataNetwork, true);
            DataNetworkController.this.mDataNetworkControllerImpl.noDataIconRecovery(dataNetwork);
            DataNetworkController.this.mDataNetworkControllerImpl.onDataSetupCompleteOem(dataNetwork, true, 0);
        }

        @Override // com.android.internal.telephony.data.DataNetwork.DataNetworkCallback
        public void onAttachFailed(@NonNull DataNetwork dataNetwork, @NonNull NetworkRequestList networkRequestList) {
            DataNetworkController.this.onAttachNetworkRequestsFailed(dataNetwork, networkRequestList);
        }

        @Override // com.android.internal.telephony.data.DataNetwork.DataNetworkCallback
        public void onValidationStatusChanged(@NonNull DataNetwork dataNetwork, int i, @Nullable Uri uri) {
            DataNetworkController.this.onDataNetworkValidationStatusChanged(dataNetwork, i, uri);
        }

        @Override // com.android.internal.telephony.data.DataNetwork.DataNetworkCallback
        public void onSuspendedStateChanged(@NonNull DataNetwork dataNetwork, boolean z) {
            DataNetworkController.this.onDataNetworkSuspendedStateChanged(dataNetwork, z);
        }

        @Override // com.android.internal.telephony.data.DataNetwork.DataNetworkCallback
        public void onDisconnected(@NonNull DataNetwork dataNetwork, int i, @DataNetwork.TearDownReason int i2) {
            DataNetworkController.this.onDataNetworkDisconnected(dataNetwork, i, i2);
            DataNetworkController.this.mDataNetworkControllerImpl.oemIsCloseSAReason(dataNetwork, i);
        }

        @Override // com.android.internal.telephony.data.DataNetwork.DataNetworkCallback
        public void onHandoverSucceeded(@NonNull DataNetwork dataNetwork) {
            DataNetworkController.this.onDataNetworkHandoverSucceeded(dataNetwork);
        }

        @Override // com.android.internal.telephony.data.DataNetwork.DataNetworkCallback
        public void onHandoverFailed(@NonNull DataNetwork dataNetwork, int i, long j, int i2) {
            DataNetworkController.this.onDataNetworkHandoverFailed(dataNetwork, i, j, i2);
        }

        @Override // com.android.internal.telephony.data.DataNetwork.DataNetworkCallback
        public void onLinkStatusChanged(@NonNull DataNetwork dataNetwork, int i) {
            DataNetworkController.this.onLinkStatusChanged(dataNetwork, i);
        }

        @Override // com.android.internal.telephony.data.DataNetwork.DataNetworkCallback
        public void onPcoDataChanged(@NonNull DataNetwork dataNetwork) {
            DataNetworkController.this.onPcoDataChanged(dataNetwork);
        }

        @Override // com.android.internal.telephony.data.DataNetwork.DataNetworkCallback
        public void onNetworkCapabilitiesChanged(@NonNull DataNetwork dataNetwork) {
            DataNetworkController.this.onNetworkCapabilitiesChanged(dataNetwork);
        }

        @Override // com.android.internal.telephony.data.DataNetwork.DataNetworkCallback
        public void onTrackNetworkUnwanted(@NonNull DataNetwork dataNetwork) {
            DataNetworkController.this.onTrackNetworkUnwanted();
        }

        @Override // com.android.internal.telephony.data.DataNetwork.DataNetworkCallback
        public void onRetryUnsatisfiedNetworkRequest(@NonNull TelephonyNetworkRequest telephonyNetworkRequest) {
            DataNetworkController.this.onRetryUnsatisfiedNetworkRequest(telephonyNetworkRequest);
        }

        @Override // com.android.internal.telephony.data.DataNetwork.DataNetworkCallback
        public void onQosSessionsChanged(@NonNull final List<QosBearerSession> list) {
            DataNetworkController.this.mDataNetworkControllerCallbacks.forEach(new Consumer() { // from class: com.android.internal.telephony.data.DataNetworkController$13$$ExternalSyntheticLambda0
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    DataNetworkController.AnonymousClass13.lambda$onQosSessionsChanged$1(list, (DataNetworkController.DataNetworkControllerCallback) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onQosSessionsChanged$1(final List list, final DataNetworkControllerCallback dataNetworkControllerCallback) {
            dataNetworkControllerCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataNetworkController$13$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    DataNetworkController.DataNetworkControllerCallback.this.onQosSessionsChanged(list);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupDataNetwork$23(final DataNetworkControllerCallback dataNetworkControllerCallback) {
        dataNetworkControllerCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda70
            @Override // java.lang.Runnable
            public final void run() {
                DataNetworkController.this.lambda$setupDataNetwork$22(dataNetworkControllerCallback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupDataNetwork$22(DataNetworkControllerCallback dataNetworkControllerCallback) {
        dataNetworkControllerCallback.onAnyDataNetworkExistingChanged(this.mAnyDataNetworkExisting);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDataNetworkSetupFailed(@NonNull DataNetwork dataNetwork, @NonNull NetworkRequestList networkRequestList, int i, long j) {
        logl("onDataNetworkSetupDataFailed: " + dataNetwork + ", cause=" + DataFailCause.toString(i) + ", retryDelayMillis=" + j + "ms.");
        this.mDataNetworkControllerImpl.catchErrorCode(j, i);
        this.mDataNetworkList.remove(dataNetwork);
        trackSetupDataCallFailure(dataNetwork.getTransport(), i);
        if (this.mAnyDataNetworkExisting && this.mDataNetworkList.isEmpty()) {
            this.mAnyDataNetworkExisting = false;
            this.mDataNetworkControllerCallbacks.forEach(new Consumer() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda48
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    DataNetworkController.this.lambda$onDataNetworkSetupFailed$25((DataNetworkController.DataNetworkControllerCallback) obj);
                }
            });
        }
        networkRequestList.removeIf(new Predicate() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda49
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$onDataNetworkSetupFailed$26;
                lambda$onDataNetworkSetupFailed$26 = DataNetworkController.this.lambda$onDataNetworkSetupFailed$26((TelephonyNetworkRequest) obj);
                return lambda$onDataNetworkSetupFailed$26;
            }
        });
        if (networkRequestList.isEmpty()) {
            log("onDataNetworkSetupFailed: All requests have been released. Will not evaluate retry.");
        } else {
            this.mDataRetryManager.evaluateDataSetupRetry(dataNetwork.getDataProfile(), dataNetwork.getTransport(), networkRequestList, i, j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDataNetworkSetupFailed$25(final DataNetworkControllerCallback dataNetworkControllerCallback) {
        dataNetworkControllerCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda72
            @Override // java.lang.Runnable
            public final void run() {
                DataNetworkController.this.lambda$onDataNetworkSetupFailed$24(dataNetworkControllerCallback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDataNetworkSetupFailed$24(DataNetworkControllerCallback dataNetworkControllerCallback) {
        dataNetworkControllerCallback.onAnyDataNetworkExistingChanged(this.mAnyDataNetworkExisting);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onDataNetworkSetupFailed$26(TelephonyNetworkRequest telephonyNetworkRequest) {
        return !this.mAllNetworkRequestList.contains(telephonyNetworkRequest);
    }

    private void trackSetupDataCallFailure(int i, int i2) {
        if (i == 1) {
            if (this.mPhone.getSignalStrength().getLevel() <= 1) {
                return;
            }
            if (i2 == 65535 || i2 == 65536) {
                reportAnomaly("RIL set up data call fails: unknown/unspecified error", "ce7d1465-d8e4-404a-b76f-de2c60bee843");
            }
            if (this.mSetupDataCallWwanFailureCounter.addOccurrence()) {
                reportAnomaly("RIL fails setup data call request " + this.mSetupDataCallWwanFailureCounter.getFrequencyString(), "e6a98b97-9e34-4977-9a92-01d52a6691f6");
                return;
            }
            return;
        }
        if (i == 2) {
            if (i2 == 65535 || i2 == 65536) {
                reportAnomaly("IWLAN set up data call fails: unknown/unspecified error", "a16fc15c-815b-4908-b8e6-5f3bc7cbc20b");
            }
            if (this.mSetupDataCallWlanFailureCounter.addOccurrence()) {
                reportAnomaly("IWLAN data service fails setup data call request " + this.mSetupDataCallWlanFailureCounter.getFrequencyString(), "e2248d8b-d55f-42bd-871c-0cfd80c3ddd1");
                return;
            }
            return;
        }
        loge("trackSetupDataCallFailure: INVALID transport.");
    }

    private void reportAnomaly(@NonNull String str, @NonNull String str2) {
        logl(str);
        AnomalyReporter.reportAnomaly(UUID.fromString(str2), str, this.mPhone.getCarrierId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDataNetworkConnected(@NonNull final DataNetwork dataNetwork) {
        logl("onDataNetworkConnected: " + dataNetwork);
        this.mDataNetworkControllerCallbacks.forEach(new Consumer() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda61
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                DataNetworkController.lambda$onDataNetworkConnected$28(DataNetwork.this, (DataNetworkController.DataNetworkControllerCallback) obj);
            }
        });
        IOplusDataNetworkController iOplusDataNetworkController = this.mDataNetworkControllerImpl;
        if (iOplusDataNetworkController != null) {
            iOplusDataNetworkController.onDataNetworkConnected(dataNetwork);
        }
        this.mPreviousConnectedDataNetworkList.add(0, dataNetwork);
        if (this.mPreviousConnectedDataNetworkList.size() > 10) {
            this.mPreviousConnectedDataNetworkList.remove(10);
        }
        if (dataNetwork.isInternetSupported()) {
            updateOverallInternetDataState();
        }
        if (dataNetwork.getNetworkCapabilities().hasCapability(4)) {
            logl("IMS data state changed from " + TelephonyUtils.dataStateToString(this.mImsDataNetworkState) + " to CONNECTED.");
            this.mImsDataNetworkState = 2;
        }
        if (isEsimBootStrapProvisioningActivated()) {
            sendMessageDelayed(obtainMessage(16, DataEvaluation.DataEvaluationReason.CHECK_DATA_USAGE), this.mDataConfigManager.getReevaluateBootstrapSimDataUsageMillis());
        }
        ApnSetting apnSetting = dataNetwork.getDataProfile().getApnSetting();
        if (apnSetting == null || !apnSetting.getApnTypes().contains(17)) {
            return;
        }
        this.mDataNetworkControllerImpl.setNeedDataStallFlag(apnSetting);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onDataNetworkConnected$28(final DataNetwork dataNetwork, final DataNetworkControllerCallback dataNetworkControllerCallback) {
        dataNetworkControllerCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda74
            @Override // java.lang.Runnable
            public final void run() {
                DataNetworkController.lambda$onDataNetworkConnected$27(DataNetworkController.DataNetworkControllerCallback.this, dataNetwork);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onDataNetworkConnected$27(DataNetworkControllerCallback dataNetworkControllerCallback, DataNetwork dataNetwork) {
        dataNetworkControllerCallback.onDataNetworkConnected(dataNetwork.getTransport(), dataNetwork.getDataProfile());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDataNetworkSetupRetry(@NonNull DataRetryManager.DataSetupRetryEntry dataSetupRetryEntry) {
        final NetworkRequestList networkRequestList = new NetworkRequestList(dataSetupRetryEntry.networkRequestList);
        networkRequestList.removeIf(new Predicate() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda39
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$onDataNetworkSetupRetry$29;
                lambda$onDataNetworkSetupRetry$29 = DataNetworkController.this.lambda$onDataNetworkSetupRetry$29((TelephonyNetworkRequest) obj);
                return lambda$onDataNetworkSetupRetry$29;
            }
        });
        if (networkRequestList.isEmpty()) {
            final List<NetworkRequestList> groupedUnsatisfiedNetworkRequests = getGroupedUnsatisfiedNetworkRequests();
            dataSetupRetryEntry.networkRequestList.stream().filter(new Predicate() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda40
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    boolean lambda$onDataNetworkSetupRetry$31;
                    lambda$onDataNetworkSetupRetry$31 = DataNetworkController.lambda$onDataNetworkSetupRetry$31(groupedUnsatisfiedNetworkRequests, (TelephonyNetworkRequest) obj);
                    return lambda$onDataNetworkSetupRetry$31;
                }
            }).forEach(new Consumer() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda41
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    DataNetworkController.NetworkRequestList.this.add((TelephonyNetworkRequest) obj);
                }
            });
        }
        if (networkRequestList.isEmpty()) {
            loge("onDataNetworkSetupRetry: Request list is empty. Abort retry.");
            dataSetupRetryEntry.setState(4);
            return;
        }
        log("onDataNetworkSetupRetry: Request list:" + networkRequestList);
        TelephonyNetworkRequest telephonyNetworkRequest = networkRequestList.get(0);
        int preferredTransportByNetworkCapability = this.mAccessNetworksManager.getPreferredTransportByNetworkCapability(telephonyNetworkRequest.getApnTypeNetworkCapability());
        if (preferredTransportByNetworkCapability != dataSetupRetryEntry.transport) {
            log("Cannot re-satisfy " + telephonyNetworkRequest + " on " + AccessNetworkConstants.transportTypeToString(dataSetupRetryEntry.transport) + ". The preferred transport has switched to " + AccessNetworkConstants.transportTypeToString(preferredTransportByNetworkCapability) + ". " + dataSetupRetryEntry);
            dataSetupRetryEntry.setState(4);
            sendMessage(obtainMessage(5, DataEvaluation.DataEvaluationReason.PREFERRED_TRANSPORT_CHANGED));
            return;
        }
        DataEvaluation.DataEvaluationReason dataEvaluationReason = DataEvaluation.DataEvaluationReason.DATA_RETRY;
        DataEvaluation evaluateNetworkRequest = evaluateNetworkRequest(telephonyNetworkRequest, dataEvaluationReason);
        IOplusDataNetworkController iOplusDataNetworkController = this.mDataNetworkControllerImpl;
        if (iOplusDataNetworkController != null && !iOplusDataNetworkController.isShareSlaveDevice()) {
            this.mDataNetworkControllerImpl.oplusEvaluateNetworkRequest(evaluateNetworkRequest, telephonyNetworkRequest, dataEvaluationReason, preferredTransportByNetworkCapability);
        }
        this.mDataNetworkControllerImpl.noDataIconErrorDetect(telephonyNetworkRequest, !evaluateNetworkRequest.containsDisallowedReasons(), evaluateNetworkRequest.getDataDisallowedReasons());
        if (!evaluateNetworkRequest.containsDisallowedReasons()) {
            DataProfile dataProfile = dataSetupRetryEntry.dataProfile;
            DataProfile candidateDataProfile = evaluateNetworkRequest.getCandidateDataProfile();
            if (dataProfile == null || !dataProfile.equals(candidateDataProfile)) {
                dataProfile = candidateDataProfile;
            }
            if (dataProfile != null) {
                this.mDataNetworkControllerImpl.recordNecInfo(telephonyNetworkRequest);
                setupDataNetwork(dataProfile, dataSetupRetryEntry, evaluateNetworkRequest.getDataAllowedReason());
                return;
            } else {
                loge("onDataNetworkSetupRetry: Not able to find a suitable data profile to retry.");
                dataSetupRetryEntry.setState(2);
                return;
            }
        }
        dataSetupRetryEntry.setState(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onDataNetworkSetupRetry$29(TelephonyNetworkRequest telephonyNetworkRequest) {
        return !this.mAllNetworkRequestList.contains(telephonyNetworkRequest);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$onDataNetworkSetupRetry$31(List list, final TelephonyNetworkRequest telephonyNetworkRequest) {
        return list.stream().anyMatch(new Predicate() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda69
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$onDataNetworkSetupRetry$30;
                lambda$onDataNetworkSetupRetry$30 = DataNetworkController.lambda$onDataNetworkSetupRetry$30(TelephonyNetworkRequest.this, (DataNetworkController.NetworkRequestList) obj);
                return lambda$onDataNetworkSetupRetry$30;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$onDataNetworkSetupRetry$30(TelephonyNetworkRequest telephonyNetworkRequest, NetworkRequestList networkRequestList) {
        if (networkRequestList.get(telephonyNetworkRequest.getCapabilities()) == null) {
            return false;
        }
        final TelephonyNetworkRequest first = networkRequestList.getFirst();
        return first.getTransportTypes().length == 0 || telephonyNetworkRequest.getTransportTypes().length == 0 || Arrays.stream(telephonyNetworkRequest.getTransportTypes()).allMatch(new IntPredicate() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda77
            @Override // java.util.function.IntPredicate
            public final boolean test(int i) {
                return TelephonyNetworkRequest.this.hasTransport(i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDataNetworkHandoverRetry(@NonNull DataRetryManager.DataHandoverRetryEntry dataHandoverRetryEntry) {
        DataNetwork dataNetwork = dataHandoverRetryEntry.dataNetwork;
        if (!this.mDataNetworkList.contains(dataNetwork)) {
            log("onDataNetworkHandoverRetry: " + dataNetwork + " no longer exists.");
            dataHandoverRetryEntry.setState(4);
            return;
        }
        if (!dataNetwork.isConnected()) {
            log("onDataNetworkHandoverRetry: " + dataNetwork + " is not in the right state.");
            dataHandoverRetryEntry.setState(4);
            return;
        }
        int preferredTransportByNetworkCapability = this.mAccessNetworksManager.getPreferredTransportByNetworkCapability(dataNetwork.getApnTypeNetworkCapability());
        if (dataNetwork.getTransport() == preferredTransportByNetworkCapability) {
            log("onDataNetworkHandoverRetry: " + dataNetwork + " is already on the preferred transport " + AccessNetworkConstants.transportTypeToString(preferredTransportByNetworkCapability) + ".");
            dataHandoverRetryEntry.setState(4);
            return;
        }
        logl("onDataNetworkHandoverRetry: Start handover " + dataNetwork + " to " + AccessNetworkConstants.transportTypeToString(preferredTransportByNetworkCapability) + ", " + dataHandoverRetryEntry);
        tryHandoverDataNetwork(dataNetwork, preferredTransportByNetworkCapability, dataHandoverRetryEntry);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDataNetworkHandoverRetryStopped(@NonNull DataNetwork dataNetwork) {
        int preferredTransportByNetworkCapability = this.mAccessNetworksManager.getPreferredTransportByNetworkCapability(dataNetwork.getApnTypeNetworkCapability());
        if (dataNetwork.getTransport() == preferredTransportByNetworkCapability) {
            log("onDataNetworkHandoverRetryStopped: " + dataNetwork + " is already on the preferred transport " + AccessNetworkConstants.transportTypeToString(preferredTransportByNetworkCapability));
            return;
        }
        if (dataNetwork.shouldDelayImsTearDownDueToInCall()) {
            log("onDataNetworkHandoverRetryStopped: Delay IMS tear down until call ends. " + dataNetwork);
            return;
        }
        tearDownGracefully(dataNetwork, 13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDataNetworkValidationStatusChanged(@NonNull DataNetwork dataNetwork, final int i, @Nullable Uri uri) {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("onDataNetworkValidationStatusChanged: ");
        sb.append(dataNetwork);
        sb.append(", validation status=");
        sb.append(DataUtils.validationStatusToString(i));
        if (uri != null) {
            str = ", " + uri;
        } else {
            str = PhoneConfigurationManager.SSSS;
        }
        sb.append(str);
        log(sb.toString());
        if (!TextUtils.isEmpty(uri.toString())) {
            Intent intent = new Intent("android.telephony.action.CARRIER_SIGNAL_REDIRECTED");
            intent.putExtra("android.telephony.extra.REDIRECTION_URL", uri);
            this.mPhone.getCarrierSignalAgent().notifyCarrierSignalReceivers(intent);
            log("Notify carrier signal receivers with redirectUri: " + uri);
        }
        if (i != 1 && i != 2) {
            loge("Invalid validation status " + i + " received.");
            return;
        }
        if (!this.mDataSettingsManager.isRecoveryOnBadNetworkEnabled()) {
            log("Ignore data network validation status changed because data stall recovery is disabled.");
            return;
        }
        NetworkCapabilities networkCapabilities = dataNetwork.getNetworkCapabilities();
        if (networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(13) && networkCapabilities.hasCapability(14) && networkCapabilities.hasCapability(15)) {
            if (i == 2 && (dataNetwork.getCurrentState() == null || dataNetwork.isDisconnected())) {
                log("Ignoring invalid validation status for disconnected DataNetwork");
            } else {
                this.mDataNetworkControllerCallbacks.forEach(new Consumer() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda29
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        DataNetworkController.lambda$onDataNetworkValidationStatusChanged$33(i, (DataNetworkController.DataNetworkControllerCallback) obj);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onDataNetworkValidationStatusChanged$33(final int i, final DataNetworkControllerCallback dataNetworkControllerCallback) {
        dataNetworkControllerCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda65
            @Override // java.lang.Runnable
            public final void run() {
                DataNetworkController.DataNetworkControllerCallback.this.onInternetDataNetworkValidationStatusChanged(i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDataNetworkSuspendedStateChanged(@NonNull DataNetwork dataNetwork, boolean z) {
        if (dataNetwork.isInternetSupported()) {
            updateOverallInternetDataState();
        }
        if (dataNetwork.getNetworkCapabilities().hasCapability(4)) {
            StringBuilder sb = new StringBuilder();
            sb.append("IMS data state changed from ");
            sb.append(TelephonyUtils.dataStateToString(this.mImsDataNetworkState));
            sb.append(" to ");
            sb.append(z ? "SUSPENDED" : "CONNECTED");
            logl(sb.toString());
            this.mImsDataNetworkState = z ? 3 : 2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDataNetworkDisconnected(@NonNull DataNetwork dataNetwork, int i, @DataNetwork.TearDownReason int i2) {
        logl("onDataNetworkDisconnected: " + dataNetwork + ", cause=" + DataFailCause.toString(i) + "(" + i + "), tearDownReason=" + DataNetwork.tearDownReasonToString(i2));
        this.mDataNetworkControllerImpl.onDataNetworkDisconnected(dataNetwork, i);
        this.mDataNetworkList.remove(dataNetwork);
        this.mPendingImsDeregDataNetworks.remove(dataNetwork);
        this.mDataRetryManager.cancelPendingHandoverRetry(dataNetwork);
        if (dataNetwork.isInternetSupported()) {
            updateOverallInternetDataState();
        }
        if (dataNetwork.getNetworkCapabilities().hasCapability(4)) {
            logl("IMS data state changed from " + TelephonyUtils.dataStateToString(this.mImsDataNetworkState) + " to DISCONNECTED.");
            this.mImsDataNetworkState = 0;
        }
        if (this.mAnyDataNetworkExisting && this.mDataNetworkList.isEmpty()) {
            log("All data networks disconnected now.");
            this.mAnyDataNetworkExisting = false;
            this.mDataNetworkControllerCallbacks.forEach(new Consumer() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda32
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    DataNetworkController.this.lambda$onDataNetworkDisconnected$35((DataNetworkController.DataNetworkControllerCallback) obj);
                }
            });
        }
        if (isMtkImsDataSupport()) {
            boolean anyMatch = this.mDataNetworkList.stream().anyMatch(new Predicate() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda33
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    boolean lambda$onDataNetworkDisconnected$36;
                    lambda$onDataNetworkDisconnected$36 = DataNetworkController.lambda$onDataNetworkDisconnected$36((DataNetwork) obj);
                    return lambda$onDataNetworkDisconnected$36;
                }
            });
            if (!this.mDataNetworkList.isEmpty()) {
                log("data network exist " + this.mAnyDataNetworkExisting + " has ims " + anyMatch + " mDataNetworkList.size " + this.mDataNetworkList.size());
            }
            if (anyMatch && this.mDataNetworkList.size() == 1) {
                log("all data disconnect except ims, power off radio immediately");
                this.mDataNetworkControllerCallbacks.forEach(new Consumer() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda34
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        DataNetworkController.lambda$onDataNetworkDisconnected$38((DataNetworkController.DataNetworkControllerCallback) obj);
                    }
                });
            }
        }
        long retrySetupAfterDisconnectMillis = i2 == 14 ? 0L : this.mDataConfigManager.getRetrySetupAfterDisconnectMillis();
        ApnSetting apnSetting = dataNetwork.getDataProfile().getApnSetting();
        IOplusDataManager iOplusDataManager = (IOplusDataManager) OplusTelephonyFactory.getInstance().getFeature(IOplusDataManager.DEFAULT, new Object[0]);
        if (apnSetting == null || !apnSetting.getApnTypes().contains(17)) {
            if (i2 != 14) {
                retrySetupAfterDisconnectMillis = this.mDataNetworkControllerImpl.getRetrySetupAfterDisconnectMillis(dataNetwork, i, retrySetupAfterDisconnectMillis);
            }
        } else {
            if (i2 == 29) {
                log("do not retry when ban data network");
                return;
            }
            retrySetupAfterDisconnectMillis = iOplusDataManager.oemSetRetryTimer(retrySetupAfterDisconnectMillis, i);
        }
        sendMessageDelayed(obtainMessage(5, DataEvaluation.DataEvaluationReason.RETRY_AFTER_DISCONNECTED), retrySetupAfterDisconnectMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDataNetworkDisconnected$35(final DataNetworkControllerCallback dataNetworkControllerCallback) {
        dataNetworkControllerCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda62
            @Override // java.lang.Runnable
            public final void run() {
                DataNetworkController.this.lambda$onDataNetworkDisconnected$34(dataNetworkControllerCallback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDataNetworkDisconnected$34(DataNetworkControllerCallback dataNetworkControllerCallback) {
        dataNetworkControllerCallback.onAnyDataNetworkExistingChanged(this.mAnyDataNetworkExisting);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$onDataNetworkDisconnected$36(DataNetwork dataNetwork) {
        return dataNetwork.getNetworkCapabilities().hasCapability(4) && dataNetwork.isConnected();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onDataNetworkDisconnected$38(final DataNetworkControllerCallback dataNetworkControllerCallback) {
        dataNetworkControllerCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda76
            @Override // java.lang.Runnable
            public final void run() {
                DataNetworkController.DataNetworkControllerCallback.this.onAnyDataNetworkExistingChanged(false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDataNetworkHandoverSucceeded(@NonNull DataNetwork dataNetwork) {
        logl("Handover successfully. " + dataNetwork + " to " + AccessNetworkConstants.transportTypeToString(dataNetwork.getTransport()));
        sendMessage(obtainMessage(21, dataNetwork.getApnTypeNetworkCapability(), 0));
        sendMessage(obtainMessage(16, DataEvaluation.DataEvaluationReason.DATA_HANDOVER));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDataNetworkHandoverFailed(@NonNull DataNetwork dataNetwork, int i, long j, int i2) {
        logl("Handover failed. " + dataNetwork + ", cause=" + DataFailCause.toString(i) + ", retryDelayMillis=" + j + "ms, handoverFailureMode=" + DataCallResponse.failureModeToString(i2));
        sendMessage(obtainMessage(16, DataEvaluation.DataEvaluationReason.DATA_HANDOVER));
        if (dataNetwork.getAttachedNetworkRequestList().isEmpty()) {
            log("onDataNetworkHandoverFailed: No network requests attached to " + dataNetwork + ". No need to retry since the network will be torn down soon.");
            return;
        }
        if (i2 == 1 || (i2 == 0 && i == 2251)) {
            sendMessageDelayed(obtainMessage(21, dataNetwork.getApnTypeNetworkCapability(), 0), REEVALUATE_PREFERRED_TRANSPORT_DELAY_MILLIS);
            return;
        }
        if (i2 == 3 || i2 == 0) {
            int preferredTransportByNetworkCapability = this.mAccessNetworksManager.getPreferredTransportByNetworkCapability(dataNetwork.getApnTypeNetworkCapability());
            if (dataNetwork.getTransport() == preferredTransportByNetworkCapability) {
                log("onDataNetworkHandoverFailed: Already on preferred transport " + AccessNetworkConstants.transportTypeToString(preferredTransportByNetworkCapability) + ". No further actions needed.");
                return;
            }
            this.mDataRetryManager.evaluateDataSetupRetry(dataNetwork.getDataProfile(), DataUtils.getTargetTransport(dataNetwork.getTransport()), dataNetwork.getAttachedNetworkRequestList(), i, j);
            tearDownGracefully(dataNetwork, 13);
            return;
        }
        this.mDataRetryManager.evaluateDataHandoverRetry(dataNetwork, i, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onAttachNetworkRequestsFailed(@NonNull DataNetwork dataNetwork, @NonNull NetworkRequestList networkRequestList) {
        log("Failed to attach " + networkRequestList + " to " + dataNetwork);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onRetryUnsatisfiedNetworkRequest(@NonNull TelephonyNetworkRequest telephonyNetworkRequest) {
        if (this.mAllNetworkRequestList.contains(telephonyNetworkRequest)) {
            sendMessageDelayed(obtainMessage(5, DataEvaluation.DataEvaluationReason.UNSATISFIED_REQUEST_DETACHED), REEVALUATE_UNSATISFIED_NETWORK_REQUESTS_AFTER_DETACHED_DELAY_MILLIS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDataStallReestablishInternet() {
        log("onDataStallReestablishInternet: Tear down data networks that support internet.");
        this.mDataNetworkList.stream().filter(new DataNetworkController$$ExternalSyntheticLambda22()).forEach(new Consumer() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda28
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((DataNetwork) obj).lambda$tearDownWhenConditionMet$10(12);
            }
        });
    }

    private void onSrvccStateChanged(@NonNull int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            return;
        }
        log("onSrvccStateChanged: " + TelephonyManager.srvccStateToString(iArr[0]));
        boolean z = iArr[0] == 0;
        this.mIsSrvccHandoverInProcess = z;
        if (z || hasMessages(16)) {
            return;
        }
        sendMessage(obtainMessage(16, DataEvaluation.DataEvaluationReason.SRVCC_STATE_CHANGED));
    }

    private void onDataServiceBindingChanged(final int i, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("onDataServiceBindingChanged: ");
        sb.append(AccessNetworkConstants.transportTypeToString(i));
        sb.append(" data service is ");
        sb.append(z ? "bound." : "unbound.");
        log(sb.toString());
        if (z) {
            this.mDataNetworkControllerCallbacks.forEach(new Consumer() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda38
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    DataNetworkController.lambda$onDataServiceBindingChanged$41(i, (DataNetworkController.DataNetworkControllerCallback) obj);
                }
            });
        }
        this.mDataServiceBound.put(i, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onDataServiceBindingChanged$41(final int i, final DataNetworkControllerCallback dataNetworkControllerCallback) {
        dataNetworkControllerCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda73
            @Override // java.lang.Runnable
            public final void run() {
                DataNetworkController.DataNetworkControllerCallback.this.onDataServiceBound(i);
            }
        });
    }

    private void onSimAbsent() {
        log("onSimAbsent");
        sendMessage(obtainMessage(16, DataEvaluation.DataEvaluationReason.SIM_REMOVAL));
    }

    private void onSimStateChanged(int i) {
        log("onSimStateChanged: state=" + TelephonyManager.simStateToString(i));
        if (this.mSimState != i) {
            this.mSimState = i;
            if (i == 1) {
                onSimAbsent();
            } else if (i == 10) {
                sendMessage(obtainMessage(5, DataEvaluation.DataEvaluationReason.SIM_LOADED));
            }
            this.mDataNetworkControllerCallbacks.forEach(new Consumer() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda60
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    DataNetworkController.this.lambda$onSimStateChanged$43((DataNetworkController.DataNetworkControllerCallback) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onSimStateChanged$43(final DataNetworkControllerCallback dataNetworkControllerCallback) {
        dataNetworkControllerCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda67
            @Override // java.lang.Runnable
            public final void run() {
                DataNetworkController.this.lambda$onSimStateChanged$42(dataNetworkControllerCallback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onSimStateChanged$42(DataNetworkControllerCallback dataNetworkControllerCallback) {
        dataNetworkControllerCallback.onSimStateChanged(this.mSimState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onEvaluatePreferredTransport(int i, boolean z) {
        int preferredTransportByNetworkCapability = this.mAccessNetworksManager.getPreferredTransportByNetworkCapability(i);
        log("onEvaluatePreferredTransport: " + DataUtils.networkCapabilityToString(i) + " preferred on " + AccessNetworkConstants.transportTypeToString(preferredTransportByNetworkCapability));
        for (DataNetwork dataNetwork : this.mDataNetworkList) {
            if (dataNetwork.getApnTypeNetworkCapability() == i) {
                if (Build.isMtkPlatform() && dataNetwork.getDataProfile().canSatisfy(12)) {
                    log("ignore handover for " + dataNetwork);
                } else if (dataNetwork.getTransport() == preferredTransportByNetworkCapability) {
                    log("onEvaluatePreferredTransport:" + dataNetwork + " already on " + AccessNetworkConstants.transportTypeToString(preferredTransportByNetworkCapability));
                } else if (dataNetwork.isHandoverInProgress()) {
                    log("onEvaluatePreferredTransport: " + dataNetwork + " handover in progress.");
                } else if (z) {
                    tearDownGracefully(dataNetwork, 14);
                } else {
                    tryHandoverDataNetwork(dataNetwork, preferredTransportByNetworkCapability, null);
                }
            }
        }
    }

    private void tryHandoverDataNetwork(@NonNull DataNetwork dataNetwork, int i, @Nullable DataRetryManager.DataHandoverRetryEntry dataHandoverRetryEntry) {
        if (dataHandoverRetryEntry == null && this.mDataRetryManager.isAnyHandoverRetryScheduled(dataNetwork)) {
            log("tryHandoverDataNetwork: retry scheduled for" + dataNetwork + ", ignore this attempt");
            return;
        }
        DataEvaluation evaluateDataNetworkHandover = evaluateDataNetworkHandover(dataNetwork);
        log("tryHandoverDataNetwork: " + evaluateDataNetworkHandover + ", " + dataNetwork);
        if (!evaluateDataNetworkHandover.containsDisallowedReasons()) {
            logl("Start handover " + dataNetwork + " to " + AccessNetworkConstants.transportTypeToString(i));
            dataNetwork.startHandover(i, dataHandoverRetryEntry);
            return;
        }
        if (dataNetwork.shouldDelayImsTearDownDueToInCall()) {
            DataEvaluation.DataDisallowedReason dataDisallowedReason = DataEvaluation.DataDisallowedReason.NOT_IN_SERVICE;
            if (evaluateDataNetworkHandover.containsOnly(dataDisallowedReason) || (this.mFeatureFlags.relaxHoTeardown() && evaluateDataNetworkHandover.isSubsetOf(dataDisallowedReason, DataEvaluation.DataDisallowedReason.NOT_ALLOWED_BY_POLICY))) {
                if (dataHandoverRetryEntry != null) {
                    dataHandoverRetryEntry.setState(2);
                }
                this.mDataRetryManager.evaluateDataHandoverRetry(dataNetwork, 65542, -1L);
                logl("tryHandoverDataNetwork: Scheduled retry due to in voice call and target OOS");
                return;
            }
        }
        if (evaluateDataNetworkHandover.containsAny(DataEvaluation.DataDisallowedReason.NOT_ALLOWED_BY_POLICY, DataEvaluation.DataDisallowedReason.NOT_IN_SERVICE, DataEvaluation.DataDisallowedReason.VOPS_NOT_SUPPORTED)) {
            logl("tryHandoverDataNetwork: Handover not allowed. Tear down" + dataNetwork + " so a new network can be setup on " + AccessNetworkConstants.transportTypeToString(i));
            tearDownGracefully(dataNetwork, 14);
            return;
        }
        if (evaluateDataNetworkHandover.containsAny(DataEvaluation.DataDisallowedReason.ILLEGAL_STATE, DataEvaluation.DataDisallowedReason.RETRY_SCHEDULED)) {
            logl("tryHandoverDataNetwork: Handover not allowed. " + dataNetwork + " will remain on " + AccessNetworkConstants.transportTypeToString(dataNetwork.getTransport()));
            return;
        }
        loge("tryHandoverDataNetwork: Unexpected handover evaluation result.");
    }

    private void updateSubscriptionPlans() {
        SubscriptionPlan[] subscriptionPlans = this.mNetworkPolicyManager.getSubscriptionPlans(this.mSubId, this.mPhone.getContext().getOpPackageName());
        this.mSubscriptionPlans.clear();
        this.mSubscriptionPlans.addAll(subscriptionPlans != null ? Arrays.asList(subscriptionPlans) : Collections.emptyList());
        this.mCongestedOverrideNetworkTypes.clear();
        this.mUnmeteredOverrideNetworkTypes.clear();
        log("Subscription plans initialized: " + this.mSubscriptionPlans);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onLinkStatusChanged(@NonNull DataNetwork dataNetwork, int i) {
        int i2;
        if (this.mDataNetworkList.stream().anyMatch(new Predicate() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda35
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$onLinkStatusChanged$44;
                lambda$onLinkStatusChanged$44 = DataNetworkController.lambda$onLinkStatusChanged$44((DataNetwork) obj);
                return lambda$onLinkStatusChanged$44;
            }
        })) {
            i2 = this.mDataNetworkList.stream().anyMatch(new Predicate() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda36
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    boolean lambda$onLinkStatusChanged$45;
                    lambda$onLinkStatusChanged$45 = DataNetworkController.lambda$onLinkStatusChanged$45((DataNetwork) obj);
                    return lambda$onLinkStatusChanged$45;
                }
            }) ? 2 : 1;
        } else {
            i2 = 0;
        }
        if (this.mInternetLinkStatus != i2) {
            log("Internet link status changed to " + DataUtils.linkStatusToString(i2));
            this.mInternetLinkStatus = i2;
            this.mDataNetworkControllerCallbacks.forEach(new Consumer() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda37
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    DataNetworkController.this.lambda$onLinkStatusChanged$47((DataNetworkController.DataNetworkControllerCallback) obj);
                }
            });
        }
        updateDataActivity();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$onLinkStatusChanged$44(DataNetwork dataNetwork) {
        return dataNetwork.isInternetSupported() && dataNetwork.isConnected();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$onLinkStatusChanged$45(DataNetwork dataNetwork) {
        return dataNetwork.isInternetSupported() && dataNetwork.isConnected() && dataNetwork.getLinkStatus() == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onLinkStatusChanged$47(final DataNetworkControllerCallback dataNetworkControllerCallback) {
        dataNetworkControllerCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda66
            @Override // java.lang.Runnable
            public final void run() {
                DataNetworkController.this.lambda$onLinkStatusChanged$46(dataNetworkControllerCallback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onLinkStatusChanged$46(DataNetworkControllerCallback dataNetworkControllerCallback) {
        dataNetworkControllerCallback.onPhysicalLinkStatusChanged(this.mInternetLinkStatus);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onPcoDataChanged(@NonNull DataNetwork dataNetwork) {
        boolean z;
        int nrAdvancedCapablePcoId = this.mDataConfigManager.getNrAdvancedCapablePcoId();
        if (nrAdvancedCapablePcoId != 0) {
            Iterator<DataNetwork> it = this.mDataNetworkList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                PcoData pcoData = it.next().getPcoData().get(Integer.valueOf(nrAdvancedCapablePcoId));
                if (pcoData != null) {
                    byte[] bArr = pcoData.contents;
                    if (bArr.length > 0) {
                        z = true;
                        if (bArr[bArr.length - 1] == 1) {
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
            if (z != this.mNrAdvancedCapableByPco) {
                log("onPcoDataChanged: mNrAdvancedCapableByPco = " + z);
                this.mNrAdvancedCapableByPco = z;
                this.mDataNetworkControllerCallbacks.forEach(new Consumer() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda59
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        DataNetworkController.this.lambda$onPcoDataChanged$49((DataNetworkController.DataNetworkControllerCallback) obj);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onPcoDataChanged$49(final DataNetworkControllerCallback dataNetworkControllerCallback) {
        dataNetworkControllerCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda75
            @Override // java.lang.Runnable
            public final void run() {
                DataNetworkController.this.lambda$onPcoDataChanged$48(dataNetworkControllerCallback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onPcoDataChanged$48(DataNetworkControllerCallback dataNetworkControllerCallback) {
        dataNetworkControllerCallback.onNrAdvancedCapableByPcoChanged(this.mNrAdvancedCapableByPco);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onNetworkCapabilitiesChanged(@NonNull DataNetwork dataNetwork) {
        NetworkRequestList networkRequestList = new NetworkRequestList();
        Iterator<TelephonyNetworkRequest> it = this.mAllNetworkRequestList.iterator();
        while (it.hasNext()) {
            TelephonyNetworkRequest next = it.next();
            if (next.getState() == 0 && next.canBeSatisfiedBy(dataNetwork.getNetworkCapabilities())) {
                networkRequestList.add(next);
            }
        }
        if (!networkRequestList.isEmpty()) {
            log("Found more network requests that can be satisfied. " + networkRequestList);
            dataNetwork.attachNetworkRequests(networkRequestList);
        }
        if (dataNetwork.isInternetSupported()) {
            updateOverallInternetDataState();
        }
    }

    private boolean shouldReevaluateDataNetworks(@Nullable NetworkRegistrationInfo networkRegistrationInfo, @Nullable NetworkRegistrationInfo networkRegistrationInfo2) {
        if (networkRegistrationInfo == null || networkRegistrationInfo2 == null || networkRegistrationInfo2.getAccessNetworkTechnology() == 0) {
            return false;
        }
        if (networkRegistrationInfo.getAccessNetworkTechnology() != networkRegistrationInfo2.getAccessNetworkTechnology() || networkRegistrationInfo.isRoaming() != networkRegistrationInfo2.isRoaming() || networkRegistrationInfo.isNonTerrestrialNetwork() != networkRegistrationInfo2.isNonTerrestrialNetwork()) {
            return true;
        }
        DataSpecificRegistrationInfo dataSpecificInfo = networkRegistrationInfo.getDataSpecificInfo();
        DataSpecificRegistrationInfo dataSpecificInfo2 = networkRegistrationInfo2.getDataSpecificInfo();
        if (dataSpecificInfo2 == null) {
            return false;
        }
        return ((dataSpecificInfo != null && dataSpecificInfo.getVopsSupportInfo() != null && !dataSpecificInfo.getVopsSupportInfo().isVopsSupported()) || dataSpecificInfo2.getVopsSupportInfo() == null || dataSpecificInfo2.getVopsSupportInfo().isVopsSupported()) ? false : true;
    }

    private boolean shouldReevaluateNetworkRequests(@NonNull ServiceState serviceState, @NonNull ServiceState serviceState2, int i) {
        NetworkRegistrationInfo networkRegistrationInfo = serviceState.getNetworkRegistrationInfo(2, i);
        NetworkRegistrationInfo networkRegistrationInfo2 = serviceState2.getNetworkRegistrationInfo(2, i);
        if (networkRegistrationInfo2 == null || networkRegistrationInfo2.getAccessNetworkTechnology() == 0) {
            return false;
        }
        if (networkRegistrationInfo == null || networkRegistrationInfo.getAccessNetworkTechnology() != networkRegistrationInfo2.getAccessNetworkTechnology() || ((!networkRegistrationInfo.isInService() && networkRegistrationInfo2.isInService()) || networkRegistrationInfo.isRoaming() != networkRegistrationInfo2.isRoaming())) {
            return true;
        }
        if ((!serviceStateAllowsPSAttach(serviceState, i) && serviceStateAllowsPSAttach(serviceState2, i)) || serviceState.isUsingNonTerrestrialNetwork() != serviceState2.isUsingNonTerrestrialNetwork()) {
            return true;
        }
        DataSpecificRegistrationInfo dataSpecificInfo = networkRegistrationInfo.getDataSpecificInfo();
        DataSpecificRegistrationInfo dataSpecificInfo2 = networkRegistrationInfo2.getDataSpecificInfo();
        if (dataSpecificInfo == null) {
            return false;
        }
        return ((dataSpecificInfo2 != null && dataSpecificInfo2.getVopsSupportInfo() != null && !dataSpecificInfo2.getVopsSupportInfo().isVopsSupported()) || dataSpecificInfo.getVopsSupportInfo() == null || dataSpecificInfo.getVopsSupportInfo().isVopsSupported()) ? false : true;
    }

    private void onServiceStateChanged() {
        boolean z;
        ServiceState serviceState = this.mPhone.getServiceStateTracker().getServiceState();
        StringBuilder sb = new StringBuilder("onServiceStateChanged: ");
        IOplusDataNetworkController iOplusDataNetworkController = this.mDataNetworkControllerImpl;
        if (iOplusDataNetworkController != null) {
            iOplusDataNetworkController.onServiceStateChanged(this.mServiceState);
        }
        int i = 0;
        if (!this.mServiceState.equals(serviceState)) {
            log("onServiceStateChanged: changed to " + serviceState);
            int[] availableTransports = this.mAccessNetworksManager.getAvailableTransports();
            int length = availableTransports.length;
            int i2 = 0;
            z = false;
            while (i < length) {
                int i3 = availableTransports[i];
                NetworkRegistrationInfo networkRegistrationInfo = this.mServiceState.getNetworkRegistrationInfo(2, i3);
                NetworkRegistrationInfo networkRegistrationInfo2 = serviceState.getNetworkRegistrationInfo(2, i3);
                sb.append("[");
                sb.append(AccessNetworkConstants.transportTypeToString(i3));
                sb.append(": ");
                sb.append(networkRegistrationInfo != null ? TelephonyManager.getNetworkTypeName(networkRegistrationInfo.getAccessNetworkTechnology()) : null);
                sb.append("->");
                sb.append(networkRegistrationInfo2 != null ? TelephonyManager.getNetworkTypeName(networkRegistrationInfo2.getAccessNetworkTechnology()) : null);
                sb.append(", ");
                sb.append(networkRegistrationInfo != null ? NetworkRegistrationInfo.registrationStateToString(networkRegistrationInfo.getRegistrationState()) : null);
                sb.append("->");
                sb.append(networkRegistrationInfo2 != null ? NetworkRegistrationInfo.registrationStateToString(networkRegistrationInfo2.getRegistrationState()) : null);
                sb.append(", ");
                sb.append(networkRegistrationInfo != null ? NetworkRegistrationInfo.isNonTerrestrialNetworkToString(networkRegistrationInfo.isNonTerrestrialNetwork()) : null);
                sb.append("->");
                sb.append(networkRegistrationInfo2 != null ? NetworkRegistrationInfo.isNonTerrestrialNetworkToString(networkRegistrationInfo2.isNonTerrestrialNetwork()) : null);
                sb.append("] ");
                NetworkRegistrationInfo networkRegistrationInfo3 = this.mServiceState.getNetworkRegistrationInfo(1, i3);
                NetworkRegistrationInfo networkRegistrationInfo4 = serviceState.getNetworkRegistrationInfo(1, i3);
                if ((shouldReevaluateDataNetworks(networkRegistrationInfo, networkRegistrationInfo2) || (networkRegistrationInfo3 != null && networkRegistrationInfo4 != null && !networkRegistrationInfo3.isInService() && networkRegistrationInfo4.isInService())) && !hasMessages(16)) {
                    sendMessage(obtainMessage(16, DataEvaluation.DataEvaluationReason.DATA_SERVICE_STATE_CHANGED));
                    z = true;
                }
                if ((shouldReevaluateNetworkRequests(this.mServiceState, serviceState, i3) || (networkRegistrationInfo3 != null && networkRegistrationInfo4 != null && !networkRegistrationInfo3.isInService() && networkRegistrationInfo4.isInService())) && !hasMessages(5)) {
                    sendMessage(obtainMessage(5, DataEvaluation.DataEvaluationReason.DATA_SERVICE_STATE_CHANGED));
                    i2 = 1;
                }
                i++;
            }
            this.mServiceState = serviceState;
            i = i2;
        } else {
            sb.append("not changed");
            z = false;
        }
        sb.append(". Evaluating network requests is ");
        sb.append(i != 0 ? PhoneConfigurationManager.SSSS : "not ");
        sb.append("needed, evaluating existing data networks is ");
        sb.append(z ? PhoneConfigurationManager.SSSS : "not ");
        sb.append("needed.");
        log(sb.toString());
    }

    private void updateOverallInternetDataState() {
        boolean anyMatch = this.mDataNetworkList.stream().anyMatch(new Predicate() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda42
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$updateOverallInternetDataState$50;
                lambda$updateOverallInternetDataState$50 = DataNetworkController.lambda$updateOverallInternetDataState$50((DataNetwork) obj);
                return lambda$updateOverallInternetDataState$50;
            }
        });
        final Set<DataNetwork> set = (Set) this.mDataNetworkList.stream().filter(new DataNetworkController$$ExternalSyntheticLambda22()).filter(new Predicate() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda43
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$updateOverallInternetDataState$51;
                lambda$updateOverallInternetDataState$51 = DataNetworkController.lambda$updateOverallInternetDataState$51((DataNetwork) obj);
                return lambda$updateOverallInternetDataState$51;
            }
        }).collect(Collectors.toSet());
        int i = 0;
        boolean z = !set.isEmpty() && set.stream().allMatch(new Predicate() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda44
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((DataNetwork) obj).isSuspended();
            }
        });
        logv("isSuspended=" + z + ", anyInternetConnected=" + anyMatch + ", mDataNetworkList=" + this.mDataNetworkList);
        if (z) {
            i = 3;
        } else if (anyMatch) {
            i = 2;
        }
        if (this.mInternetDataNetworkState != i) {
            logl("Internet data state changed from " + TelephonyUtils.dataStateToString(this.mInternetDataNetworkState) + " to " + TelephonyUtils.dataStateToString(i) + ".");
            this.mInternetDataNetworkState = i;
        }
        if (this.mConnectedInternetNetworks.equals(set)) {
            return;
        }
        this.mConnectedInternetNetworks = set;
        this.mDataNetworkControllerCallbacks.forEach(new Consumer() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda45
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                DataNetworkController.lambda$updateOverallInternetDataState$53(set, (DataNetworkController.DataNetworkControllerCallback) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$updateOverallInternetDataState$50(DataNetwork dataNetwork) {
        return dataNetwork.isInternetSupported() && (dataNetwork.isConnected() || dataNetwork.isHandoverInProgress());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$updateOverallInternetDataState$51(DataNetwork dataNetwork) {
        return dataNetwork.isConnected() || dataNetwork.isHandoverInProgress();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateOverallInternetDataState$53(final Set set, final DataNetworkControllerCallback dataNetworkControllerCallback) {
        dataNetworkControllerCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda71
            @Override // java.lang.Runnable
            public final void run() {
                DataNetworkController.DataNetworkControllerCallback.this.onConnectedInternetDataNetworksChanged(set);
            }
        });
    }

    @NonNull
    public DataConfigManager getDataConfigManager() {
        return this.mDataConfigManager;
    }

    @NonNull
    public DataProfileManager getDataProfileManager() {
        return this.mDataProfileManager;
    }

    @NonNull
    public DataSettingsManager getDataSettingsManager() {
        return this.mDataSettingsManager;
    }

    @NonNull
    public DataRetryManager getDataRetryManager() {
        return this.mDataRetryManager;
    }

    @NonNull
    @VisibleForTesting
    public List<SubscriptionPlan> getSubscriptionPlans() {
        return this.mSubscriptionPlans;
    }

    @NonNull
    @VisibleForTesting
    public Set<Integer> getUnmeteredOverrideNetworkTypes() {
        return this.mUnmeteredOverrideNetworkTypes;
    }

    @NonNull
    @VisibleForTesting
    public Set<Integer> getCongestedOverrideNetworkTypes() {
        return this.mCongestedOverrideNetworkTypes;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getDataNetworkType(int i) {
        NetworkRegistrationInfo networkRegistrationInfo;
        IOplusDataNetworkController iOplusDataNetworkController = this.mDataNetworkControllerImpl;
        if (iOplusDataNetworkController != null) {
            ServiceState turboSS = iOplusDataNetworkController.getTurboSS();
            if (i == 1 && turboSS != null && (networkRegistrationInfo = turboSS.getNetworkRegistrationInfo(2, i)) != null) {
                int accessNetworkTechnology = networkRegistrationInfo.getAccessNetworkTechnology();
                log("getTurboSS network type: " + accessNetworkTechnology);
                return accessNetworkTechnology;
            }
        }
        NetworkRegistrationInfo networkRegistrationInfo2 = this.mServiceState.getNetworkRegistrationInfo(2, i);
        if (networkRegistrationInfo2 != null) {
            return networkRegistrationInfo2.getAccessNetworkTechnology();
        }
        return 0;
    }

    private int getDataRegistrationState(@NonNull ServiceState serviceState, int i) {
        NetworkRegistrationInfo networkRegistrationInfo;
        IOplusDataNetworkController iOplusDataNetworkController = this.mDataNetworkControllerImpl;
        if (iOplusDataNetworkController != null) {
            ServiceState turboSS = iOplusDataNetworkController.getTurboSS();
            if (i == 1 && turboSS != null && (networkRegistrationInfo = turboSS.getNetworkRegistrationInfo(2, i)) != null) {
                int registrationState = networkRegistrationInfo.getRegistrationState();
                log("getTurboSS reg state: " + registrationState);
                return registrationState;
            }
        }
        NetworkRegistrationInfo networkRegistrationInfo2 = serviceState.getNetworkRegistrationInfo(2, i);
        if (networkRegistrationInfo2 != null) {
            return networkRegistrationInfo2.getRegistrationState();
        }
        return 4;
    }

    public int getDataActivity() {
        return this.mDataActivity;
    }

    public void registerDataNetworkControllerCallback(@NonNull DataNetworkControllerCallback dataNetworkControllerCallback) {
        sendMessage(obtainMessage(13, dataNetworkControllerCallback));
    }

    public void unregisterDataNetworkControllerCallback(@NonNull DataNetworkControllerCallback dataNetworkControllerCallback) {
        sendMessage(obtainMessage(14, dataNetworkControllerCallback));
    }

    public void tearDownAllDataNetworks(@DataNetwork.TearDownReason int i) {
        sendMessage(obtainMessage(12, i, 0));
    }

    private void onTearDownAllDataNetworks(@DataNetwork.TearDownReason int i) {
        log("onTearDownAllDataNetworks: reason=" + DataNetwork.tearDownReasonToString(i));
        if (this.mDataNetworkList.isEmpty()) {
            log("tearDownAllDataNetworks: No pending networks. All disconnected now.");
            return;
        }
        for (DataNetwork dataNetwork : this.mDataNetworkList) {
            if (isMtkImsDataSupport() && i == 3 && dataNetwork.getNetworkCapabilities().hasCapability(4)) {
                log("onTearDownAllDataNetworks: ignore ims reason=" + DataNetwork.tearDownReasonToString(i));
                if (this.mDataNetworkList.size() == 1) {
                    log("all data disconnect except ims, power off radio immediately");
                    this.mDataNetworkControllerCallbacks.forEach(new Consumer() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda56
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            DataNetworkController.lambda$onTearDownAllDataNetworks$55((DataNetworkController.DataNetworkControllerCallback) obj);
                        }
                    });
                }
            } else if (!dataNetwork.isDisconnecting()) {
                tearDownGracefully(dataNetwork, i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onTearDownAllDataNetworks$55(final DataNetworkControllerCallback dataNetworkControllerCallback) {
        dataNetworkControllerCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda68
            @Override // java.lang.Runnable
            public final void run() {
                DataNetworkController.DataNetworkControllerCallback.this.onAnyDataNetworkExistingChanged(false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void evaluatePendingImsDeregDataNetworks() {
        Iterator<Map.Entry<DataNetwork, Runnable>> it = this.mPendingImsDeregDataNetworks.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<DataNetwork, Runnable> next = it.next();
            if (isSafeToTearDown(next.getKey())) {
                log("evaluatePendingImsDeregDataNetworks: Safe to tear down data network " + next.getKey() + " now.");
                next.getValue().run();
                it.remove();
            } else {
                log("Still not safe to tear down " + next.getKey() + ".");
            }
        }
    }

    private boolean isSafeToTearDown(@NonNull DataNetwork dataNetwork) {
        if (dataNetwork.hasNetworkCapabilityInNetworkRequests(10)) {
            return true;
        }
        for (Integer num : SUPPORTED_IMS_FEATURES) {
            String str = this.mImsFeaturePackageName.get(num.intValue());
            if (str != null && dataNetwork.getAttachedNetworkRequestList().hasNetworkRequestsFromPackage(str) && this.mRegisteredImsFeatures.contains(num)) {
                return false;
            }
        }
        return true;
    }

    private boolean isImsGracefulTearDownSupported() {
        return this.mDataConfigManager.getImsDeregistrationDelay() > 0;
    }

    private void tearDownGracefully(@NonNull DataNetwork dataNetwork, @DataNetwork.TearDownReason int i) {
        long imsDeregistrationDelay = this.mDataConfigManager.getImsDeregistrationDelay();
        if (isImsGracefulTearDownSupported() && !isSafeToTearDown(dataNetwork)) {
            StringBuilder sb = new StringBuilder();
            sb.append("tearDownGracefully: Not safe to tear down ");
            sb.append(dataNetwork);
            sb.append(" at this point. Wait for IMS de-registration or timeout. MMTEL=");
            sb.append(this.mRegisteredImsFeatures.contains(1) ? "registered" : "not registered");
            sb.append(", RCS=");
            sb.append(this.mRegisteredImsFeatures.contains(2) ? "registered" : "not registered");
            log(sb.toString());
            Runnable tearDownWhenConditionMet = dataNetwork.tearDownWhenConditionMet(i, imsDeregistrationDelay);
            if (tearDownWhenConditionMet != null) {
                this.mPendingImsDeregDataNetworks.put(dataNetwork, tearDownWhenConditionMet);
                return;
            }
            log(dataNetwork + " is being torn down already.");
            return;
        }
        log("tearDownGracefully: Safe to tear down " + dataNetwork);
        dataNetwork.lambda$tearDownWhenConditionMet$10(i);
    }

    public int getInternetDataNetworkState() {
        return this.mInternetDataNetworkState;
    }

    @NonNull
    public List<String> getDataServicePackages() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.mDataServiceManagers.size(); i++) {
            arrayList.add(this.mDataServiceManagers.valueAt(i).getDataServicePackageName());
        }
        return arrayList;
    }

    public void requestNetworkValidation(final int i, @NonNull final Consumer<Integer> consumer) {
        if (DataUtils.networkCapabilityToApnType(i) == 0) {
            loge("requestNetworkValidation: the capability is not an apn type based. capability:" + i);
            Objects.requireNonNull(consumer);
            FunctionalUtils.ignoreRemoteException(new DataNetwork$$ExternalSyntheticLambda8(consumer)).accept(2);
            return;
        }
        List<DataNetwork> list = this.mDataNetworkList.stream().filter(new Predicate() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda15
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$requestNetworkValidation$56;
                lambda$requestNetworkValidation$56 = DataNetworkController.lambda$requestNetworkValidation$56(i, (DataNetwork) obj);
                return lambda$requestNetworkValidation$56;
            }
        }).toList();
        if (!list.isEmpty()) {
            list.forEach(new Consumer() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda16
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    ((DataNetwork) obj).requestNetworkValidation(consumer);
                }
            });
            return;
        }
        loge("requestNetworkValidation: No matching DataNetwork was found");
        Objects.requireNonNull(consumer);
        FunctionalUtils.ignoreRemoteException(new DataNetwork$$ExternalSyntheticLambda8(consumer)).accept(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$requestNetworkValidation$56(int i, DataNetwork dataNetwork) {
        return dataNetwork.getNetworkCapabilities().hasCapability(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void log(@NonNull String str) {
        Rlog.d(this.mLogTag, str);
    }

    private void loge(@NonNull String str) {
        Rlog.e(this.mLogTag, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logl(@NonNull String str) {
        log(str);
        this.mLocalLog.log(str);
    }

    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        final AndroidUtilIndentingPrintWriter androidUtilIndentingPrintWriter = new AndroidUtilIndentingPrintWriter(printWriter, "  ");
        androidUtilIndentingPrintWriter.println(DataNetworkController.class.getSimpleName() + "-" + this.mPhone.getPhoneId() + ":");
        androidUtilIndentingPrintWriter.increaseIndent();
        androidUtilIndentingPrintWriter.println("Current data networks:");
        androidUtilIndentingPrintWriter.increaseIndent();
        Iterator<DataNetwork> it = this.mDataNetworkList.iterator();
        while (it.hasNext()) {
            it.next().dump(fileDescriptor, androidUtilIndentingPrintWriter, strArr);
        }
        androidUtilIndentingPrintWriter.decreaseIndent();
        androidUtilIndentingPrintWriter.println("Pending tear down data networks:");
        androidUtilIndentingPrintWriter.increaseIndent();
        Iterator<DataNetwork> it2 = this.mPendingImsDeregDataNetworks.keySet().iterator();
        while (it2.hasNext()) {
            it2.next().dump(fileDescriptor, androidUtilIndentingPrintWriter, strArr);
        }
        androidUtilIndentingPrintWriter.decreaseIndent();
        androidUtilIndentingPrintWriter.println("Previously connected data networks: (up to 10)");
        androidUtilIndentingPrintWriter.increaseIndent();
        for (DataNetwork dataNetwork : this.mPreviousConnectedDataNetworkList) {
            if (!this.mDataNetworkList.contains(dataNetwork)) {
                dataNetwork.dump(fileDescriptor, androidUtilIndentingPrintWriter, strArr);
            }
        }
        androidUtilIndentingPrintWriter.decreaseIndent();
        androidUtilIndentingPrintWriter.println("All telephony network requests:");
        androidUtilIndentingPrintWriter.increaseIndent();
        Iterator<TelephonyNetworkRequest> it3 = this.mAllNetworkRequestList.iterator();
        while (it3.hasNext()) {
            androidUtilIndentingPrintWriter.println(it3.next());
        }
        androidUtilIndentingPrintWriter.decreaseIndent();
        StringBuilder sb = new StringBuilder();
        sb.append("IMS features registration state: MMTEL=");
        sb.append(this.mRegisteredImsFeatures.contains(1) ? "registered" : "not registered");
        sb.append(", RCS=");
        sb.append(this.mRegisteredImsFeatures.contains(2) ? "registered" : "not registered");
        androidUtilIndentingPrintWriter.println(sb.toString());
        androidUtilIndentingPrintWriter.println("mServiceState=" + this.mServiceState);
        androidUtilIndentingPrintWriter.println("mPsRestricted=" + this.mPsRestricted);
        androidUtilIndentingPrintWriter.println("mAnyDataNetworkExisting=" + this.mAnyDataNetworkExisting);
        androidUtilIndentingPrintWriter.println("mInternetDataNetworkState=" + TelephonyUtils.dataStateToString(this.mInternetDataNetworkState));
        androidUtilIndentingPrintWriter.println("mImsDataNetworkState=" + TelephonyUtils.dataStateToString(this.mImsDataNetworkState));
        androidUtilIndentingPrintWriter.println("mDataServiceBound=" + this.mDataServiceBound);
        androidUtilIndentingPrintWriter.println("mIsSrvccHandoverInProcess=" + this.mIsSrvccHandoverInProcess);
        androidUtilIndentingPrintWriter.println("mSimState=" + TelephonyManager.simStateToString(this.mSimState));
        androidUtilIndentingPrintWriter.println("mDataNetworkControllerCallbacks=" + this.mDataNetworkControllerCallbacks);
        androidUtilIndentingPrintWriter.println("Subscription plans:");
        androidUtilIndentingPrintWriter.increaseIndent();
        this.mSubscriptionPlans.forEach(new Consumer() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda2
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                AndroidUtilIndentingPrintWriter.this.println((SubscriptionPlan) obj);
            }
        });
        androidUtilIndentingPrintWriter.decreaseIndent();
        androidUtilIndentingPrintWriter.println("Unmetered override network types=" + ((String) this.mUnmeteredOverrideNetworkTypes.stream().map(new DataConfigManager$$ExternalSyntheticLambda8()).collect(Collectors.joining(","))));
        androidUtilIndentingPrintWriter.println("Congested override network types=" + ((String) this.mCongestedOverrideNetworkTypes.stream().map(new DataConfigManager$$ExternalSyntheticLambda8()).collect(Collectors.joining(","))));
        androidUtilIndentingPrintWriter.println("mImsThrottleCounter=" + this.mImsThrottleCounter);
        androidUtilIndentingPrintWriter.println("mNetworkUnwantedCounter=" + this.mNetworkUnwantedCounter);
        androidUtilIndentingPrintWriter.println("mBootStrapSimTotalDataUsageBytes=" + this.mBootStrapSimTotalDataUsageBytes);
        androidUtilIndentingPrintWriter.println("Local logs:");
        androidUtilIndentingPrintWriter.increaseIndent();
        this.mLocalLog.dump(fileDescriptor, androidUtilIndentingPrintWriter, strArr);
        androidUtilIndentingPrintWriter.decreaseIndent();
        androidUtilIndentingPrintWriter.println("-------------------------------------");
        this.mDataProfileManager.dump(fileDescriptor, androidUtilIndentingPrintWriter, strArr);
        androidUtilIndentingPrintWriter.println("-------------------------------------");
        this.mDataRetryManager.dump(fileDescriptor, androidUtilIndentingPrintWriter, strArr);
        androidUtilIndentingPrintWriter.println("-------------------------------------");
        this.mDataSettingsManager.dump(fileDescriptor, androidUtilIndentingPrintWriter, strArr);
        androidUtilIndentingPrintWriter.println("-------------------------------------");
        this.mDataStallRecoveryManager.dump(fileDescriptor, androidUtilIndentingPrintWriter, strArr);
        androidUtilIndentingPrintWriter.println("-------------------------------------");
        this.mDataConfigManager.dump(fileDescriptor, androidUtilIndentingPrintWriter, strArr);
        androidUtilIndentingPrintWriter.decreaseIndent();
    }

    private boolean isMtkImsDataSupport() {
        return Build.isMtkPlatform() && ("0".equals(SystemProperties.get("ro.vendor.mtk_telephony_add_on_policy", "0")) || "1".equals(SystemProperties.get("ro.mtk.ims.data.feature_support")));
    }

    public IDataNetworkCWrapper getWrapper() {
        return this.mDnWrapper;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    private class DataNetworkCWrapper implements IDataNetworkCWrapper {
        private DataNetworkCWrapper() {
        }

        @Override // com.android.internal.telephony.data.IDataNetworkCWrapper
        public DataServiceManager getWwanDataServiceManager() {
            return (DataServiceManager) DataNetworkController.this.mDataServiceManagers.get(1);
        }

        @Override // com.android.internal.telephony.data.IDataNetworkCWrapper
        public boolean onlyHasImsCap() {
            if (DataNetworkController.this.mDataNetworkList.size() > 1) {
                DataNetworkController.this.log("non dds not only ims:" + DataNetworkController.this.mDataNetworkList);
            }
            for (DataNetwork dataNetwork : DataNetworkController.this.mDataNetworkList) {
                if (dataNetwork.isConnected() && dataNetwork.getNetworkCapabilities() != null && dataNetwork.getNetworkCapabilities().hasCapability(4)) {
                    NetworkCapabilities networkCapabilities = dataNetwork.getNetworkCapabilities();
                    if (networkCapabilities == null) {
                        DataNetworkController.this.log("cap:nc null");
                        return false;
                    }
                    if (!networkCapabilities.hasCapability(4) || (!networkCapabilities.hasCapability(12) && !networkCapabilities.hasCapability(0) && !networkCapabilities.hasCapability(1) && !networkCapabilities.hasCapability(3) && !networkCapabilities.hasCapability(5) && !networkCapabilities.hasCapability(7) && !networkCapabilities.hasCapability(2))) {
                        return true;
                    }
                    DataNetworkController.this.log("cap:ims with internet");
                    return false;
                }
            }
            return false;
        }

        @Override // com.android.internal.telephony.data.IDataNetworkCWrapper
        public String getInterfaceName() {
            String str = PhoneConfigurationManager.SSSS;
            for (DataNetwork dataNetwork : DataNetworkController.this.mDataNetworkList) {
                if (dataNetwork.isConnected() && dataNetwork.getNetworkCapabilities() != null && dataNetwork.getNetworkCapabilities().hasCapability(12) && !dataNetwork.getNetworkCapabilities().hasCapability(4)) {
                    str = dataNetwork.getLinkProperties().getInterfaceName();
                }
            }
            DataNetworkController.this.log("ifname:" + str);
            return str;
        }

        @Override // com.android.internal.telephony.data.IDataNetworkCWrapper
        public void onReevaluateUnsatisfiedNetworkRequests(DataEvaluation.DataEvaluationReason dataEvaluationReason) {
            DataNetworkController.this.onReevaluateUnsatisfiedNetworkRequests(dataEvaluationReason);
        }

        @Override // com.android.internal.telephony.data.IDataNetworkCWrapper
        public void onReevaluateExistingDataNetworks(DataEvaluation.DataEvaluationReason dataEvaluationReason) {
            DataNetworkController.this.onReevaluateExistingDataNetworks(dataEvaluationReason);
        }

        @Override // com.android.internal.telephony.data.IDataNetworkCWrapper
        public DataSettingsManager getDataSettingsManager() {
            return DataNetworkController.this.getDataSettingsManager();
        }

        @Override // com.android.internal.telephony.data.IDataNetworkCWrapper
        public void notifyActiveDefaultDataNetwork() {
            for (DataNetwork dataNetwork : DataNetworkController.this.mDataNetworkList) {
                ApnSetting apnSetting = dataNetwork.getDataProfile().getApnSetting();
                if (apnSetting != null) {
                    if (apnSetting.getApnTypes().contains(17)) {
                        dataNetwork.notifyPreciseDataConnectionState();
                    }
                    DataNetworkController.this.log("notifyActiveDefaultDataNetwork update apn:" + apnSetting);
                }
            }
        }

        @Override // com.android.internal.telephony.data.IDataNetworkCWrapper
        public void cleanConnectingState(int i) {
            DataNetworkController.this.log("cleanConnectingState timer " + i);
            for (DataNetwork dataNetwork : DataNetworkController.this.mDataNetworkList) {
                ApnSetting apnSetting = dataNetwork.getDataProfile().getApnSetting();
                if (apnSetting != null && apnSetting.getApnTypes().contains(17) && dataNetwork.isConnecting()) {
                    dataNetwork.sendMessage(20, 88, i);
                }
            }
        }

        @Override // com.android.internal.telephony.data.IDataNetworkCWrapper
        public boolean isAnyDataNetworkConnected() {
            if (DataNetworkController.this.mDataNetworkList.isEmpty()) {
                return false;
            }
            Iterator it = DataNetworkController.this.mDataNetworkList.iterator();
            while (it.hasNext()) {
                if (((DataNetwork) it.next()).isConnected()) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.android.internal.telephony.data.IDataNetworkCWrapper
        public List<DataNetwork> getDataNetworkList() {
            return DataNetworkController.this.mDataNetworkList;
        }

        @Override // com.android.internal.telephony.data.IDataNetworkCWrapper
        public NetworkRequestList getAllNetworkRequestList() {
            return DataNetworkController.this.mAllNetworkRequestList;
        }

        @Override // com.android.internal.telephony.data.IDataNetworkCWrapper
        public void syncCapabilityReleaseRequest(int i) {
            int profileID = DataNetworkController.this.getProfileID(i);
            DataNetworkController.this.log("syncCapabilityReleaseRequest profileId=" + profileID);
            ((DataServiceManager) DataNetworkController.this.mDataServiceManagers.get(1)).deactivateDataCall(profileID * (-1), 1, null);
        }

        @Override // com.android.internal.telephony.data.IDataNetworkCWrapper
        public int getDataNetworkType(int i) {
            return DataNetworkController.this.getDataNetworkType(i);
        }

        @Override // com.android.internal.telephony.data.IDataNetworkCWrapper
        public void requestDataStallReestablishInternet() {
            DataNetworkController.this.onDataStallReestablishInternet();
        }

        @Override // com.android.internal.telephony.data.IDataNetworkCWrapper
        public void notifyVoiceCallEnd() {
            DataNetworkController.this.sendEmptyMessage(18);
        }
    }

    public int getInternetNetworkCid() {
        for (DataNetwork dataNetwork : this.mDataNetworkList) {
            if (dataNetwork.isConnected() && dataNetwork.getNetworkCapabilities().hasCapability(12)) {
                log("getInternetNetworkCid return " + dataNetwork.getId());
                return dataNetwork.getId();
            }
        }
        log("getInternetNetworkCid return -1");
        return -1;
    }

    public List<String> getAllActiveCellularInterfaces() {
        List<String> list = (List) this.mDataNetworkList.stream().filter(new Predicate() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda11
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$getAllActiveCellularInterfaces$58;
                lambda$getAllActiveCellularInterfaces$58 = DataNetworkController.lambda$getAllActiveCellularInterfaces$58((DataNetwork) obj);
                return lambda$getAllActiveCellularInterfaces$58;
            }
        }).filter(new Predicate() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda12
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean isConnected;
                isConnected = ((DataNetwork) obj).isConnected();
                return isConnected;
            }
        }).map(new Function() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda13
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DataNetwork) obj).getLinkProperties();
            }
        }).map(new Function() { // from class: com.android.internal.telephony.data.DataNetworkController$$ExternalSyntheticLambda14
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((LinkProperties) obj).getInterfaceName();
            }
        }).collect(Collectors.toList());
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            log("getAllActiveCellularInterfaces All Interfaces: " + it.next());
        }
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getAllActiveCellularInterfaces$58(DataNetwork dataNetwork) {
        return dataNetwork.getTransport() == 1;
    }
}
