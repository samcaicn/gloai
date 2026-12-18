package com.android.internal.telephony.data;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.AsyncResult;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.telephony.AccessNetworkConstants;
import android.telephony.AnomalyReporter;
import android.telephony.DataFailCause;
import android.telephony.data.DataProfile;
import android.telephony.data.ThrottleStatus;
import android.util.ArraySet;
import android.util.SparseArray;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.AndroidUtilIndentingPrintWriter;
import com.android.internal.telephony.CommandsInterface;
import com.android.internal.telephony.DisplayInfoController$$ExternalSyntheticLambda0;
import com.android.internal.telephony.LocalLog;
import com.android.internal.telephony.OplusTelephonyFactory;
import com.android.internal.telephony.Phone;
import com.android.internal.telephony.data.DataConfigManager;
import com.android.internal.telephony.data.DataNetworkController;
import com.android.internal.telephony.data.DataProfileManager;
import com.android.internal.telephony.data.DataRetryManager;
import com.android.internal.telephony.flags.FeatureFlags;
import com.android.telephony.Rlog;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class DataRetryManager extends Handler {
    private static final long RETRY_LONG_DELAY_TIMER_THRESHOLD_MILLIS = TimeUnit.MINUTES.toMillis(1);

    @NonNull
    private final AlarmManager mAlarmManager;

    @NonNull
    private final DataConfigManager mDataConfigManager;

    @NonNull
    private List<DataHandoverRetryRule> mDataHandoverRetryRuleList;

    @NonNull
    private final DataProfileManager mDataProfileManager;

    @NonNull
    private final List<DataRetryEntry> mDataRetryEntries;

    @NonNull
    private final Set<DataRetryManagerCallback> mDataRetryManagerCallbacks;

    @NonNull
    private final SparseArray<DataServiceManager> mDataServiceManagers;

    @NonNull
    private List<DataSetupRetryRule> mDataSetupRetryRuleList;

    @NonNull
    private final List<DataThrottlingEntry> mDataThrottlingEntries;

    @NonNull
    private final FeatureFlags mFlags;

    @NonNull
    private final LocalLog mLocalLog;

    @NonNull
    private final String mLogTag;

    @NonNull
    private final Phone mPhone;

    @NonNull
    private final CommandsInterface mRil;
    private DataRetryManagerWrapper mWrapper;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public @interface RetryResetReason {
    }

    private void logv(@NonNull String str) {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static class DataThrottlingEntry {

        @Nullable
        public final DataNetwork dataNetwork;

        @NonNull
        public final DataProfile dataProfile;
        public final long expirationTimeMillis;

        @Nullable
        public final DataNetworkController.NetworkRequestList networkRequestList;
        public final int retryType;
        public final int transport;

        public DataThrottlingEntry(@NonNull DataProfile dataProfile, @Nullable DataNetworkController.NetworkRequestList networkRequestList, @Nullable DataNetwork dataNetwork, int i, int i2, long j) {
            this.dataProfile = dataProfile;
            this.networkRequestList = networkRequestList;
            this.dataNetwork = dataNetwork;
            this.transport = i;
            this.retryType = i2;
            this.expirationTimeMillis = j;
        }

        @NonNull
        public String toString() {
            return "[DataThrottlingEntry: dataProfile=" + this.dataProfile + ", request list=" + this.networkRequestList + ", dataNetwork=" + this.dataNetwork + ", transport=" + AccessNetworkConstants.transportTypeToString(this.transport) + ", expiration time=" + DataUtils.elapsedTimeToString(this.expirationTimeMillis) + "]";
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static class DataRetryRule {

        @NonNull
        protected Set<Integer> mFailCauses;
        protected int mMaxRetries;

        @NonNull
        protected Set<Integer> mNetworkCapabilities = new ArraySet();
        protected List<Long> mRetryIntervalsMillis;

        /* JADX WARN: Removed duplicated region for block: B:19:0x009b  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x00ce A[Catch: Exception -> 0x007f, TRY_LEAVE, TryCatch #0 {Exception -> 0x007f, blocks: (B:9:0x0061, B:21:0x00a0, B:25:0x00a7, B:27:0x00ce, B:29:0x0075, B:32:0x0082, B:35:0x008c), top: B:8:0x0061 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public DataRetryRule(@androidx.annotation.NonNull java.lang.String r12) {
            /*
                Method dump skipped, instructions count: 394
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.data.DataRetryManager.DataRetryRule.<init>(java.lang.String):void");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean lambda$new$0(Long l) {
            return l.longValue() <= 0;
        }

        @NonNull
        public List<Long> getRetryIntervalsMillis() {
            return this.mRetryIntervalsMillis;
        }

        public int getMaxRetries() {
            return this.mMaxRetries;
        }

        @NonNull
        @VisibleForTesting
        public Set<Integer> getFailCauses() {
            return this.mFailCauses;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static class DataSetupRetryRule extends DataRetryRule {
        private boolean mIsPermanentFailCauseRule;

        /* JADX WARN: Code restructure failed: missing block: B:14:0x005e, code lost:
        
            if (r4 == 1) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0061, code lost:
        
            r11.mNetworkCapabilities = com.android.internal.telephony.data.DataUtils.getNetworkCapabilitiesFromString(r6);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public DataSetupRetryRule(@androidx.annotation.NonNull java.lang.String r12) {
            /*
                Method dump skipped, instructions count: 258
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.data.DataRetryManager.DataSetupRetryRule.<init>(java.lang.String):void");
        }

        @NonNull
        @VisibleForTesting
        public Set<Integer> getNetworkCapabilities() {
            return this.mNetworkCapabilities;
        }

        public boolean isPermanentFailCauseRule() {
            return this.mIsPermanentFailCauseRule;
        }

        public boolean canBeMatched(int i, int i2) {
            if (this.mFailCauses.isEmpty() || this.mFailCauses.contains(Integer.valueOf(i2))) {
                return this.mNetworkCapabilities.isEmpty() || this.mNetworkCapabilities.contains(Integer.valueOf(i));
            }
            return false;
        }

        public String toString() {
            return "[DataSetupRetryRule: Network capabilities:" + DataUtils.networkCapabilitiesToString(this.mNetworkCapabilities.stream().mapToInt(new ToIntFunction() { // from class: com.android.internal.telephony.data.DataRetryManager$DataSetupRetryRule$$ExternalSyntheticLambda0
                @Override // java.util.function.ToIntFunction
                public final int applyAsInt(Object obj) {
                    return ((Integer) obj).intValue();
                }
            }).toArray()) + ", Fail causes=" + this.mFailCauses + ", Retry intervals=" + this.mRetryIntervalsMillis + ", Maximum retries=" + this.mMaxRetries + "]";
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static class DataHandoverRetryRule extends DataRetryRule {
        public DataHandoverRetryRule(@NonNull String str) {
            super(str);
        }

        public String toString() {
            return "[DataHandoverRetryRule: Retry intervals=" + this.mRetryIntervalsMillis + ", Fail causes=" + this.mFailCauses + ", Maximum retries=" + this.mMaxRetries + "]";
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static class DataRetryEntry {
        public static final int RETRY_STATE_CANCELLED = 4;
        public static final int RETRY_STATE_FAILED = 2;
        public static final int RETRY_STATE_NOT_RETRIED = 1;
        public static final int RETRY_STATE_SUCCEEDED = 3;

        @Nullable
        public final DataRetryRule appliedDataRetryRule;
        protected int mRetryState = 1;
        protected long mRetryStateTimestamp;
        public final long retryDelayMillis;
        public final long retryElapsedTime;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
        public @interface DataRetryState {
        }

        public DataRetryEntry(@Nullable DataRetryRule dataRetryRule, long j) {
            this.appliedDataRetryRule = dataRetryRule;
            this.retryDelayMillis = j;
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.mRetryStateTimestamp = elapsedRealtime;
            this.retryElapsedTime = elapsedRealtime + j;
        }

        public void setState(@DataRetryState int i) {
            this.mRetryState = i;
            this.mRetryStateTimestamp = SystemClock.elapsedRealtime();
        }

        @DataRetryState
        public int getState() {
            return this.mRetryState;
        }

        public static String retryStateToString(@DataRetryState int i) {
            if (i == 1) {
                return "NOT_RETRIED";
            }
            if (i == 2) {
                return "FAILED";
            }
            if (i == 3) {
                return "SUCCEEDED";
            }
            if (i == 4) {
                return "CANCELLED";
            }
            return "Unknown(" + i + ")";
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
        public static class Builder<T extends Builder<T>> {

            @Nullable
            protected DataRetryRule mAppliedDataRetryRule;
            protected long mRetryDelayMillis = TimeUnit.SECONDS.toMillis(5);

            @NonNull
            public T setRetryDelay(long j) {
                this.mRetryDelayMillis = j;
                return this;
            }

            @NonNull
            public T setAppliedRetryRule(@NonNull DataRetryRule dataRetryRule) {
                this.mAppliedDataRetryRule = dataRetryRule;
                return this;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static class DataSetupRetryEntry extends DataRetryEntry {
        public static final int RETRY_TYPE_DATA_PROFILE = 1;
        public static final int RETRY_TYPE_NETWORK_REQUESTS = 2;
        public static final int RETRY_TYPE_UNKNOWN = 0;

        @Nullable
        public final DataProfile dataProfile;

        @NonNull
        public final DataNetworkController.NetworkRequestList networkRequestList;

        @SetupRetryType
        public final int setupRetryType;
        public final int transport;

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
        public @interface SetupRetryType {
        }

        private DataSetupRetryEntry(@SetupRetryType int i, @Nullable DataNetworkController.NetworkRequestList networkRequestList, @NonNull DataProfile dataProfile, int i2, @Nullable DataSetupRetryRule dataSetupRetryRule, long j) {
            super(dataSetupRetryRule, j);
            this.setupRetryType = i;
            this.networkRequestList = networkRequestList;
            this.dataProfile = dataProfile;
            this.transport = i2;
        }

        private static String retryTypeToString(@SetupRetryType int i) {
            if (i == 0) {
                return "UNKNOWN";
            }
            if (i == 1) {
                return "BY_PROFILE";
            }
            if (i == 2) {
                return "BY_NETWORK_REQUESTS";
            }
            return "Unknown(" + i + ")";
        }

        public String toString() {
            return "[DataSetupRetryEntry: delay=" + this.retryDelayMillis + "ms, retry time:" + DataUtils.elapsedTimeToString(this.retryElapsedTime) + ", " + this.dataProfile + ", transport=" + AccessNetworkConstants.transportTypeToString(this.transport) + ", retry type=" + retryTypeToString(this.setupRetryType) + ", retry requests=" + this.networkRequestList + ", applied rule=" + this.appliedDataRetryRule + ", state=" + DataRetryEntry.retryStateToString(this.mRetryState) + ", timestamp=" + DataUtils.elapsedTimeToString(this.mRetryStateTimestamp) + "]";
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
        public static class Builder<T extends Builder<T>> extends DataRetryEntry.Builder<T> {

            @Nullable
            private DataProfile mDataProfile;

            @NonNull
            private DataNetworkController.NetworkRequestList mNetworkRequestList;

            @SetupRetryType
            private int mSetupRetryType = 0;
            private int mTransport = -1;

            @NonNull
            public Builder<T> setSetupRetryType(@SetupRetryType int i) {
                this.mSetupRetryType = i;
                return this;
            }

            @NonNull
            public Builder<T> setNetworkRequestList(@NonNull DataNetworkController.NetworkRequestList networkRequestList) {
                this.mNetworkRequestList = networkRequestList;
                return this;
            }

            @NonNull
            public Builder<T> setDataProfile(@NonNull DataProfile dataProfile) {
                this.mDataProfile = dataProfile;
                return this;
            }

            @NonNull
            public Builder<T> setTransport(int i) {
                this.mTransport = i;
                return this;
            }

            @NonNull
            public DataSetupRetryEntry build() {
                DataNetworkController.NetworkRequestList networkRequestList = this.mNetworkRequestList;
                if (networkRequestList == null) {
                    throw new IllegalArgumentException("network request list is not specified.");
                }
                int i = this.mTransport;
                if (i != 1 && i != 2) {
                    throw new IllegalArgumentException("Invalid transport type " + this.mTransport);
                }
                int i2 = this.mSetupRetryType;
                if (i2 != 1 && i2 != 2) {
                    throw new IllegalArgumentException("Invalid setup retry type " + this.mSetupRetryType);
                }
                return new DataSetupRetryEntry(i2, networkRequestList, this.mDataProfile, i, (DataSetupRetryRule) this.mAppliedDataRetryRule, this.mRetryDelayMillis);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static class DataHandoverRetryEntry extends DataRetryEntry {

        @NonNull
        public final DataNetwork dataNetwork;

        public DataHandoverRetryEntry(@NonNull DataNetwork dataNetwork, @Nullable DataHandoverRetryRule dataHandoverRetryRule, long j) {
            super(dataHandoverRetryRule, j);
            this.dataNetwork = dataNetwork;
        }

        public String toString() {
            return "[DataHandoverRetryEntry: delay=" + this.retryDelayMillis + "ms, retry time:" + DataUtils.elapsedTimeToString(this.retryElapsedTime) + ", " + this.dataNetwork + ", applied rule=" + this.appliedDataRetryRule + ", state=" + DataRetryEntry.retryStateToString(this.mRetryState) + ", timestamp=" + DataUtils.elapsedTimeToString(this.mRetryStateTimestamp) + "]";
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
        public static class Builder<T extends Builder<T>> extends DataRetryEntry.Builder<T> {

            @NonNull
            public DataNetwork mDataNetwork;

            @NonNull
            public Builder<T> setDataNetwork(@NonNull DataNetwork dataNetwork) {
                this.mDataNetwork = dataNetwork;
                return this;
            }

            @NonNull
            public DataHandoverRetryEntry build() {
                return new DataHandoverRetryEntry(this.mDataNetwork, (DataHandoverRetryRule) this.mAppliedDataRetryRule, this.mRetryDelayMillis);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static class DataRetryManagerCallback extends DataCallback {
        public void onDataNetworkHandoverRetry(@NonNull DataHandoverRetryEntry dataHandoverRetryEntry) {
        }

        public void onDataNetworkHandoverRetryStopped(@NonNull DataNetwork dataNetwork) {
        }

        public void onDataNetworkSetupRetry(@NonNull DataSetupRetryEntry dataSetupRetryEntry) {
        }

        public void onThrottleStatusChanged(@NonNull List<ThrottleStatus> list) {
        }

        public DataRetryManagerCallback(@NonNull Executor executor) {
            super(executor);
        }
    }

    public DataRetryManager(@NonNull Phone phone, @NonNull DataNetworkController dataNetworkController, @NonNull SparseArray<DataServiceManager> sparseArray, @NonNull Looper looper, @NonNull FeatureFlags featureFlags, @NonNull DataRetryManagerCallback dataRetryManagerCallback) {
        super(looper);
        this.mLocalLog = new LocalLog(128);
        ArraySet arraySet = new ArraySet();
        this.mDataRetryManagerCallbacks = arraySet;
        this.mDataSetupRetryRuleList = new ArrayList();
        this.mDataHandoverRetryRuleList = new ArrayList();
        this.mDataRetryEntries = new ArrayList();
        this.mDataThrottlingEntries = new ArrayList();
        this.mWrapper = new DataRetryManagerWrapper();
        this.mPhone = phone;
        this.mRil = phone.mCi;
        this.mFlags = featureFlags;
        this.mLogTag = "DRM-" + phone.getPhoneId();
        arraySet.add(dataRetryManagerCallback);
        this.mDataServiceManagers = sparseArray;
        DataConfigManager dataConfigManager = dataNetworkController.getDataConfigManager();
        this.mDataConfigManager = dataConfigManager;
        this.mDataProfileManager = dataNetworkController.getDataProfileManager();
        this.mAlarmManager = (AlarmManager) phone.getContext().getSystemService(AlarmManager.class);
        dataConfigManager.registerCallback(new DataConfigManager.DataConfigManagerCallback(new Executor() { // from class: com.android.internal.telephony.data.DataRetryManager$$ExternalSyntheticLambda10
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                DataRetryManager.this.post(runnable);
            }
        }) { // from class: com.android.internal.telephony.data.DataRetryManager.1
            @Override // com.android.internal.telephony.data.DataConfigManager.DataConfigManagerCallback
            public void onCarrierConfigChanged() {
                DataRetryManager.this.onCarrierConfigUpdated();
            }
        });
        for (int i : phone.getAccessNetworksManager().getAvailableTransports()) {
            this.mDataServiceManagers.get(i).registerForApnUnthrottled(this, 6);
        }
        this.mDataProfileManager.registerCallback(new DataProfileManager.DataProfileManagerCallback(new Executor() { // from class: com.android.internal.telephony.data.DataRetryManager$$ExternalSyntheticLambda10
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                DataRetryManager.this.post(runnable);
            }
        }) { // from class: com.android.internal.telephony.data.DataRetryManager.2
            @Override // com.android.internal.telephony.data.DataProfileManager.DataProfileManagerCallback
            public void onDataProfilesChanged() {
                DataRetryManager.this.onReset(1);
            }
        });
        dataNetworkController.registerDataNetworkControllerCallback(new DataNetworkController.DataNetworkControllerCallback(new Executor() { // from class: com.android.internal.telephony.data.DataRetryManager$$ExternalSyntheticLambda10
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                DataRetryManager.this.post(runnable);
            }
        }) { // from class: com.android.internal.telephony.data.DataRetryManager.3
            @Override // com.android.internal.telephony.data.DataNetworkController.DataNetworkControllerCallback
            public void onDataServiceBound(int i2) {
                DataRetryManager.this.onReset(4);
            }

            @Override // com.android.internal.telephony.data.DataNetworkController.DataNetworkControllerCallback
            public void onDataNetworkConnected(int i2, @NonNull DataProfile dataProfile) {
                DataRetryManager.this.onDataNetworkConnected(i2, dataProfile);
            }
        });
        this.mRil.registerForOn(this, 8, null);
        this.mRil.registerForModemReset(this, 9, null);
        if (!this.mFlags.useAlarmCallback()) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.android.internal.telephony.data.ACTION_RETRY");
            this.mPhone.getContext().registerReceiver(new BroadcastReceiver() { // from class: com.android.internal.telephony.data.DataRetryManager.4
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    if ("com.android.internal.telephony.data.ACTION_RETRY".equals(intent.getAction())) {
                        DataRetryManager.this.onAlarmIntentRetry(intent.getIntExtra("extra_retry_hashcode", -1));
                    }
                }
            }, intentFilter);
        }
        if (this.mDataConfigManager.shouldResetDataThrottlingWhenTacChanges()) {
            this.mPhone.getServiceStateTracker().registerForAreaCodeChanged(this, 10, null);
        }
        IOplusDataRetryManager iOplusDataRetryManager = (IOplusDataRetryManager) OplusTelephonyFactory.getFeatureFromCache(this.mPhone.getPhoneId(), IOplusDataRetryManager.DEFAULT);
        iOplusDataRetryManager.addNoResetReason(1);
        iOplusDataRetryManager.addNoResetReason(5);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        DataProfile dataProfile;
        String str;
        switch (message.what) {
            case 3:
                final DataSetupRetryEntry dataSetupRetryEntry = (DataSetupRetryEntry) message.obj;
                if (isRetryCancelled(dataSetupRetryEntry)) {
                    return;
                }
                this.mDataRetryManagerCallbacks.forEach(new Consumer() { // from class: com.android.internal.telephony.data.DataRetryManager$$ExternalSyntheticLambda2
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        DataRetryManager.lambda$handleMessage$1(DataRetryManager.DataSetupRetryEntry.this, (DataRetryManager.DataRetryManagerCallback) obj);
                    }
                });
                return;
            case 4:
                final DataHandoverRetryEntry dataHandoverRetryEntry = (DataHandoverRetryEntry) message.obj;
                if (isRetryCancelled(dataHandoverRetryEntry)) {
                    return;
                }
                this.mDataRetryManagerCallbacks.forEach(new Consumer() { // from class: com.android.internal.telephony.data.DataRetryManager$$ExternalSyntheticLambda3
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        DataRetryManager.lambda$handleMessage$3(DataRetryManager.DataHandoverRetryEntry.this, (DataRetryManager.DataRetryManagerCallback) obj);
                    }
                });
                return;
            case 5:
            default:
                loge("Unexpected message " + message.what);
                return;
            case 6:
                AsyncResult asyncResult = (AsyncResult) message.obj;
                int intValue = ((Integer) asyncResult.userObj).intValue();
                Object obj = asyncResult.result;
                if (obj instanceof String) {
                    str = (String) obj;
                    dataProfile = null;
                } else if (obj instanceof DataProfile) {
                    dataProfile = (DataProfile) obj;
                    str = null;
                } else {
                    dataProfile = null;
                    str = null;
                }
                onDataProfileUnthrottled(dataProfile, str, intValue, true, true);
                return;
            case 7:
                onCancelPendingHandoverRetry((DataNetwork) message.obj);
                return;
            case 8:
                onReset(2);
                return;
            case 9:
                onReset(3);
                return;
            case 10:
                onReset(6);
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$handleMessage$1(final DataSetupRetryEntry dataSetupRetryEntry, final DataRetryManagerCallback dataRetryManagerCallback) {
        dataRetryManagerCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataRetryManager$$ExternalSyntheticLambda18
            @Override // java.lang.Runnable
            public final void run() {
                DataRetryManager.DataRetryManagerCallback.this.onDataNetworkSetupRetry(dataSetupRetryEntry);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$handleMessage$3(final DataHandoverRetryEntry dataHandoverRetryEntry, final DataRetryManagerCallback dataRetryManagerCallback) {
        dataRetryManagerCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataRetryManager$$ExternalSyntheticLambda22
            @Override // java.lang.Runnable
            public final void run() {
                DataRetryManager.DataRetryManagerCallback.this.onDataNetworkHandoverRetry(dataHandoverRetryEntry);
            }
        });
    }

    private boolean isRetryCancelled(@Nullable DataRetryEntry dataRetryEntry) {
        if (dataRetryEntry != null && dataRetryEntry.getState() == 1) {
            return false;
        }
        log("Retry was removed earlier. " + dataRetryEntry);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onCarrierConfigUpdated() {
        onReset(5);
        this.mDataSetupRetryRuleList = this.mDataConfigManager.getDataSetupRetryRules();
        this.mDataHandoverRetryRuleList = this.mDataConfigManager.getDataHandoverRetryRules();
        log("onDataConfigUpdated: mDataSetupRetryRuleList=" + this.mDataSetupRetryRuleList + ", mDataHandoverRetryRuleList=" + this.mDataHandoverRetryRuleList);
    }

    public void onDataNetworkConnected(int i, @NonNull DataProfile dataProfile) {
        if (dataProfile.getApnSetting() != null) {
            dataProfile.getApnSetting().setPermanentFailed(false);
        }
        onDataProfileUnthrottled(dataProfile, null, i, true, false);
    }

    public void evaluateDataSetupRetry(@NonNull final DataProfile dataProfile, final int i, @NonNull final DataNetworkController.NetworkRequestList networkRequestList, final int i2, final long j) {
        post(new Runnable() { // from class: com.android.internal.telephony.data.DataRetryManager$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                DataRetryManager.this.lambda$evaluateDataSetupRetry$4(dataProfile, i, networkRequestList, i2, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: onEvaluateDataSetupRetry, reason: merged with bridge method [inline-methods] */
    public void lambda$evaluateDataSetupRetry$4(@NonNull DataProfile dataProfile, int i, @NonNull DataNetworkController.NetworkRequestList networkRequestList, int i2, long j) {
        logl("onEvaluateDataSetupRetry: " + dataProfile + ", transport=" + AccessNetworkConstants.transportTypeToString(i) + ", cause=" + DataFailCause.toString(i2) + ", retryDelayMillis=" + j + "ms, " + networkRequestList);
        IOplusDataRetryManager iOplusDataRetryManager = (IOplusDataRetryManager) OplusTelephonyFactory.getFeatureFromCache(this.mPhone.getPhoneId(), IOplusDataRetryManager.DEFAULT);
        if (iOplusDataRetryManager != null) {
            j = iOplusDataRetryManager.oplusEvaluateDataSetupRetry(dataProfile, i, networkRequestList, i2, j);
        }
        if (j == Long.MAX_VALUE || j == 2147483647L) {
            logl("Network suggested never retry for " + dataProfile);
            throttleDataProfile(dataProfile, networkRequestList, null, 2, i, Long.MAX_VALUE);
            return;
        }
        if (j != -1) {
            DataSetupRetryEntry build = ((DataSetupRetryEntry.Builder) new DataSetupRetryEntry.Builder().setRetryDelay(j)).setSetupRetryType(1).setNetworkRequestList(networkRequestList).setDataProfile(dataProfile).setTransport(i).build();
            throttleDataProfile(dataProfile, networkRequestList, null, 2, i, build.retryElapsedTime);
            schedule(build);
            return;
        }
        logv("mDataSetupRetryRuleList=" + this.mDataSetupRetryRuleList);
        List<DataNetworkController.NetworkRequestList> groupedNetworkRequestList = DataUtils.getGroupedNetworkRequestList(networkRequestList, this.mFlags);
        boolean z = false;
        for (DataSetupRetryRule dataSetupRetryRule : this.mDataSetupRetryRuleList) {
            if (dataSetupRetryRule.isPermanentFailCauseRule() && dataSetupRetryRule.getFailCauses().contains(Integer.valueOf(i2))) {
                if (dataProfile.getApnSetting() != null) {
                    dataProfile.getApnSetting().setPermanentFailed(true);
                    log("Marked " + dataProfile.getApnSetting().getApnName() + " permanently failed, but still schedule retry to see if another data profile can be used for setup data.");
                    schedule(((DataSetupRetryEntry.Builder) ((DataSetupRetryEntry.Builder) new DataSetupRetryEntry.Builder().setRetryDelay(dataSetupRetryRule.getRetryIntervalsMillis().get(0).longValue())).setAppliedRetryRule(dataSetupRetryRule)).setSetupRetryType(2).setTransport(i).setNetworkRequestList(networkRequestList).build());
                    return;
                }
                log("Stopped timer-based retry for TD-based data profile. Will retry only when environment changes.");
                return;
            }
            Iterator<DataNetworkController.NetworkRequestList> it = groupedNetworkRequestList.iterator();
            while (true) {
                if (it.hasNext()) {
                    DataNetworkController.NetworkRequestList next = it.next();
                    int apnTypeNetworkCapability = next.get(0).getApnTypeNetworkCapability();
                    if (dataSetupRetryRule.canBeMatched(apnTypeNetworkCapability, i2)) {
                        if (isSimilarNetworkRequestRetryScheduled(next.get(0), i)) {
                            log(next.get(0) + " already had similar retry scheduled.");
                            return;
                        }
                        int retryFailedCount = getRetryFailedCount(apnTypeNetworkCapability, dataSetupRetryRule, i);
                        log("For capability " + DataUtils.networkCapabilityToString(apnTypeNetworkCapability) + ", found matching rule " + dataSetupRetryRule + ", failed count=" + retryFailedCount);
                        if (retryFailedCount == dataSetupRetryRule.getMaxRetries()) {
                            log("Data retry failed for " + retryFailedCount + " times on " + AccessNetworkConstants.transportTypeToString(i) + ". Stopped timer-based data retry for " + DataUtils.networkCapabilityToString(apnTypeNetworkCapability) + ". Condition-based retry will still happen when condition changes.");
                            return;
                        }
                        schedule(((DataSetupRetryEntry.Builder) ((DataSetupRetryEntry.Builder) new DataSetupRetryEntry.Builder().setRetryDelay(dataSetupRetryRule.getRetryIntervalsMillis().get(Math.min(retryFailedCount, dataSetupRetryRule.getRetryIntervalsMillis().size() - 1)).longValue())).setAppliedRetryRule(dataSetupRetryRule)).setSetupRetryType(2).setTransport(i).setNetworkRequestList(next).build());
                        z = true;
                    }
                }
            }
        }
        if (z) {
            return;
        }
        log("onEvaluateDataSetupRetry: Did not match any retry rule. Stop timer-based retry.");
    }

    public void evaluateDataHandoverRetry(@NonNull final DataNetwork dataNetwork, final int i, final long j) {
        post(new Runnable() { // from class: com.android.internal.telephony.data.DataRetryManager$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                DataRetryManager.this.lambda$evaluateDataHandoverRetry$5(dataNetwork, i, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: onEvaluateDataHandoverRetry, reason: merged with bridge method [inline-methods] */
    public void lambda$evaluateDataHandoverRetry$5(@NonNull final DataNetwork dataNetwork, int i, long j) {
        logl("onEvaluateDataHandoverRetry: " + dataNetwork + ", cause=" + DataFailCause.toString(i) + ", retryDelayMillis=" + j + "ms");
        int targetTransport = DataUtils.getTargetTransport(dataNetwork.getTransport());
        if (j == Long.MAX_VALUE || j == 2147483647L) {
            logl("Network suggested never retry handover for " + dataNetwork);
            throttleDataProfile(dataNetwork.getDataProfile(), dataNetwork.getAttachedNetworkRequestList(), dataNetwork, 3, targetTransport, Long.MAX_VALUE);
            return;
        }
        if (j != -1) {
            DataHandoverRetryEntry build = ((DataHandoverRetryEntry.Builder) new DataHandoverRetryEntry.Builder().setRetryDelay(j)).setDataNetwork(dataNetwork).build();
            throttleDataProfile(dataNetwork.getDataProfile(), dataNetwork.getAttachedNetworkRequestList(), dataNetwork, 3, targetTransport, build.retryElapsedTime);
            schedule(build);
            return;
        }
        for (DataHandoverRetryRule dataHandoverRetryRule : this.mDataHandoverRetryRuleList) {
            if (dataHandoverRetryRule.getFailCauses().isEmpty() || dataHandoverRetryRule.getFailCauses().contains(Integer.valueOf(i))) {
                int retryFailedCount = getRetryFailedCount(dataNetwork, dataHandoverRetryRule);
                log("Found matching rule " + dataHandoverRetryRule + ", failed count=" + retryFailedCount);
                if (retryFailedCount == dataHandoverRetryRule.getMaxRetries()) {
                    log("Data handover retry failed for " + retryFailedCount + " times. Stopped handover retry.");
                    this.mDataRetryManagerCallbacks.forEach(new Consumer() { // from class: com.android.internal.telephony.data.DataRetryManager$$ExternalSyntheticLambda21
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            DataRetryManager.lambda$onEvaluateDataHandoverRetry$7(DataNetwork.this, (DataRetryManager.DataRetryManagerCallback) obj);
                        }
                    });
                    return;
                }
                schedule(((DataHandoverRetryEntry.Builder) ((DataHandoverRetryEntry.Builder) new DataHandoverRetryEntry.Builder().setRetryDelay(dataHandoverRetryRule.getRetryIntervalsMillis().get(Math.min(retryFailedCount, dataHandoverRetryRule.getRetryIntervalsMillis().size() - 1)).longValue())).setDataNetwork(dataNetwork).setAppliedRetryRule(dataHandoverRetryRule)).build());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onEvaluateDataHandoverRetry$7(final DataNetwork dataNetwork, final DataRetryManagerCallback dataRetryManagerCallback) {
        dataRetryManagerCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataRetryManager$$ExternalSyntheticLambda31
            @Override // java.lang.Runnable
            public final void run() {
                DataRetryManager.DataRetryManagerCallback.this.onDataNetworkHandoverRetryStopped(dataNetwork);
            }
        });
    }

    public boolean isDataNetworkHandoverRetryStopped(@NonNull DataNetwork dataNetwork) {
        for (DataHandoverRetryRule dataHandoverRetryRule : this.mDataHandoverRetryRuleList) {
            int retryFailedCount = getRetryFailedCount(dataNetwork, dataHandoverRetryRule);
            if (retryFailedCount == dataHandoverRetryRule.getMaxRetries()) {
                log("Data handover retry failed for " + retryFailedCount + " times. Stopped handover retry.");
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onReset(@RetryResetReason int i) {
        IOplusDataRetryManager iOplusDataRetryManager = (IOplusDataRetryManager) OplusTelephonyFactory.getFeatureFromCache(this.mPhone.getPhoneId(), IOplusDataRetryManager.DEFAULT);
        if (iOplusDataRetryManager != null && iOplusDataRetryManager.shouldSkipReset(i)) {
            log("Skipping reset for " + resetReasonToString(i));
            return;
        }
        logl("Remove all retry and throttling entries, reason=" + resetReasonToString(i));
        removeMessages(3);
        removeMessages(4);
        this.mDataProfileManager.clearAllDataProfilePermanentFailures();
        this.mDataRetryEntries.stream().filter(new Predicate() { // from class: com.android.internal.telephony.data.DataRetryManager$$ExternalSyntheticLambda27
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$onReset$8;
                lambda$onReset$8 = DataRetryManager.lambda$onReset$8((DataRetryManager.DataRetryEntry) obj);
                return lambda$onReset$8;
            }
        }).forEach(new Consumer() { // from class: com.android.internal.telephony.data.DataRetryManager$$ExternalSyntheticLambda28
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((DataRetryManager.DataRetryEntry) obj).setState(4);
            }
        });
        for (DataThrottlingEntry dataThrottlingEntry : this.mDataThrottlingEntries) {
            DataProfile dataProfile = dataThrottlingEntry.dataProfile;
            onDataProfileUnthrottled(dataProfile, dataProfile.getApnSetting() != null ? dataProfile.getApnSetting().getApnName() : null, dataThrottlingEntry.transport, false, true);
        }
        this.mDataThrottlingEntries.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$onReset$8(DataRetryEntry dataRetryEntry) {
        return dataRetryEntry.getState() == 1;
    }

    private int getRetryFailedCount(@NonNull DataNetwork dataNetwork, @NonNull DataHandoverRetryRule dataHandoverRetryRule) {
        int i = 0;
        for (int size = this.mDataRetryEntries.size() - 1; size >= 0; size--) {
            if (this.mDataRetryEntries.get(size) instanceof DataHandoverRetryEntry) {
                DataHandoverRetryEntry dataHandoverRetryEntry = (DataHandoverRetryEntry) this.mDataRetryEntries.get(size);
                if (dataHandoverRetryEntry.dataNetwork == dataNetwork && dataHandoverRetryRule.equals(dataHandoverRetryEntry.appliedDataRetryRule)) {
                    if (dataHandoverRetryEntry.getState() == 3 || dataHandoverRetryEntry.getState() == 4) {
                        break;
                    }
                    i++;
                }
            }
        }
        return i;
    }

    private int getRetryFailedCount(int i, @NonNull DataSetupRetryRule dataSetupRetryRule, int i2) {
        int i3 = 0;
        for (int size = this.mDataRetryEntries.size() - 1; size >= 0; size--) {
            if (this.mDataRetryEntries.get(size) instanceof DataSetupRetryEntry) {
                DataSetupRetryEntry dataSetupRetryEntry = (DataSetupRetryEntry) this.mDataRetryEntries.get(size);
                if (!dataSetupRetryEntry.networkRequestList.isEmpty() && dataSetupRetryEntry.setupRetryType == 2 && dataSetupRetryEntry.transport == i2) {
                    if (dataSetupRetryEntry.networkRequestList.isEmpty()) {
                        logl("Invalid data retry entry detected");
                        loge("mDataRetryEntries=" + this.mDataRetryEntries);
                        AnomalyReporter.reportAnomaly(UUID.fromString("afeab78c-c0b0-49fc-a51f-f766814d7aa6"), "Invalid data retry entry detected", this.mPhone.getCarrierId());
                    } else if (dataSetupRetryEntry.networkRequestList.get(0).getApnTypeNetworkCapability() == i && dataSetupRetryEntry.appliedDataRetryRule.equals(dataSetupRetryRule)) {
                        if (dataSetupRetryEntry.getState() == 3 || dataSetupRetryEntry.getState() == 4) {
                            break;
                        }
                        i3++;
                    }
                }
            }
        }
        return i3;
    }

    private void schedule(@NonNull final DataRetryEntry dataRetryEntry) {
        logl("Scheduled data retry " + dataRetryEntry + " hashcode=" + dataRetryEntry.hashCode());
        this.mDataRetryEntries.add(dataRetryEntry);
        if (this.mDataRetryEntries.size() >= 100) {
            this.mDataRetryEntries.remove(0);
        }
        if (dataRetryEntry.retryDelayMillis <= RETRY_LONG_DELAY_TIMER_THRESHOLD_MILLIS) {
            sendMessageDelayed(obtainMessage(dataRetryEntry instanceof DataSetupRetryEntry ? 3 : 4, dataRetryEntry), dataRetryEntry.retryDelayMillis);
            return;
        }
        if (this.mFlags.useAlarmCallback()) {
            this.mAlarmManager.setExactAndAllowWhileIdle(3, dataRetryEntry.retryElapsedTime, "dataRetryHash-" + dataRetryEntry.hashCode(), new DisplayInfoController$$ExternalSyntheticLambda0(), null, new AlarmManager.OnAlarmListener() { // from class: com.android.internal.telephony.data.DataRetryManager$$ExternalSyntheticLambda23
                @Override // android.app.AlarmManager.OnAlarmListener
                public final void onAlarm() {
                    DataRetryManager.this.lambda$schedule$10(dataRetryEntry);
                }
            });
            return;
        }
        Intent intent = new Intent("com.android.internal.telephony.data.ACTION_RETRY");
        intent.putExtra("extra_retry_hashcode", dataRetryEntry.hashCode());
        this.mAlarmManager.setExactAndAllowWhileIdle(3, dataRetryEntry.retryElapsedTime, PendingIntent.getBroadcast(this.mPhone.getContext(), dataRetryEntry.hashCode(), intent, 67108864));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$schedule$10(DataRetryEntry dataRetryEntry) {
        logl("onAlarm retry " + dataRetryEntry);
        sendMessage(obtainMessage(dataRetryEntry instanceof DataSetupRetryEntry ? 3 : 4, dataRetryEntry));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onAlarmIntentRetry(final int i) {
        DataRetryEntry orElse = this.mDataRetryEntries.stream().filter(new Predicate() { // from class: com.android.internal.telephony.data.DataRetryManager$$ExternalSyntheticLambda26
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$onAlarmIntentRetry$11;
                lambda$onAlarmIntentRetry$11 = DataRetryManager.lambda$onAlarmIntentRetry$11(i, (DataRetryManager.DataRetryEntry) obj);
                return lambda$onAlarmIntentRetry$11;
            }
        }).findAny().orElse(null);
        logl("onAlarmIntentRetry: found " + orElse + " with hashcode " + i);
        if (orElse != null) {
            sendMessage(obtainMessage(orElse instanceof DataSetupRetryEntry ? 3 : 4, orElse));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$onAlarmIntentRetry$11(int i, DataRetryEntry dataRetryEntry) {
        return dataRetryEntry.hashCode() == i;
    }

    private void throttleDataProfile(@NonNull final DataProfile dataProfile, @Nullable DataNetworkController.NetworkRequestList networkRequestList, @Nullable DataNetwork dataNetwork, int i, final int i2, long j) {
        DataThrottlingEntry dataThrottlingEntry = new DataThrottlingEntry(dataProfile, networkRequestList, dataNetwork, i2, i, j);
        this.mDataThrottlingEntries.removeIf(new Predicate() { // from class: com.android.internal.telephony.data.DataRetryManager$$ExternalSyntheticLambda29
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$throttleDataProfile$12;
                lambda$throttleDataProfile$12 = DataRetryManager.this.lambda$throttleDataProfile$12(dataProfile, i2, (DataRetryManager.DataThrottlingEntry) obj);
                return lambda$throttleDataProfile$12;
            }
        });
        if (this.mDataThrottlingEntries.size() >= 100) {
            AnomalyReporter.reportAnomaly(UUID.fromString("24fd4d46-1d0f-4b13-b7d6-7bad70b8289b"), "DataRetryManager throttling more than 100 data profiles", this.mPhone.getCarrierId());
            this.mDataThrottlingEntries.remove(0);
        }
        logl("Add throttling entry " + dataThrottlingEntry);
        this.mDataThrottlingEntries.add(dataThrottlingEntry);
        notifyThrottleStatus(dataProfile, j, j == Long.MAX_VALUE ? 1 : i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$throttleDataProfile$12(DataProfile dataProfile, int i, DataThrottlingEntry dataThrottlingEntry) {
        return dataProfile.equals(dataThrottlingEntry.dataProfile) && (!this.mFlags.unthrottleCheckTransport() || dataThrottlingEntry.transport == i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void onDataProfileUnthrottled(@Nullable final DataProfile dataProfile, @Nullable final String str, final int i, boolean z, boolean z2) {
        DataProfile dataProfile2;
        int i2;
        log("onDataProfileUnthrottled: dataProfile=" + dataProfile + ", apn=" + str + ", transport=" + AccessNetworkConstants.transportTypeToString(i) + ", remove=" + z);
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        List<DataThrottlingEntry> arrayList = new ArrayList();
        if (dataProfile != null) {
            Stream<DataThrottlingEntry> filter = this.mDataThrottlingEntries.stream().filter(new Predicate() { // from class: com.android.internal.telephony.data.DataRetryManager$$ExternalSyntheticLambda4
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    boolean lambda$onDataProfileUnthrottled$13;
                    lambda$onDataProfileUnthrottled$13 = DataRetryManager.this.lambda$onDataProfileUnthrottled$13(elapsedRealtime, i, (DataRetryManager.DataThrottlingEntry) obj);
                    return lambda$onDataProfileUnthrottled$13;
                }
            });
            if (dataProfile.getApnSetting() != null) {
                filter = filter.filter(new Predicate() { // from class: com.android.internal.telephony.data.DataRetryManager$$ExternalSyntheticLambda5
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        boolean lambda$onDataProfileUnthrottled$14;
                        lambda$onDataProfileUnthrottled$14 = DataRetryManager.lambda$onDataProfileUnthrottled$14((DataRetryManager.DataThrottlingEntry) obj);
                        return lambda$onDataProfileUnthrottled$14;
                    }
                }).filter(new Predicate() { // from class: com.android.internal.telephony.data.DataRetryManager$$ExternalSyntheticLambda6
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        boolean lambda$onDataProfileUnthrottled$15;
                        lambda$onDataProfileUnthrottled$15 = DataRetryManager.lambda$onDataProfileUnthrottled$15(dataProfile, (DataRetryManager.DataThrottlingEntry) obj);
                        return lambda$onDataProfileUnthrottled$15;
                    }
                });
            }
            arrayList = (List) filter.filter(new Predicate() { // from class: com.android.internal.telephony.data.DataRetryManager$$ExternalSyntheticLambda7
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    boolean lambda$onDataProfileUnthrottled$16;
                    lambda$onDataProfileUnthrottled$16 = DataRetryManager.lambda$onDataProfileUnthrottled$16(dataProfile, (DataRetryManager.DataThrottlingEntry) obj);
                    return lambda$onDataProfileUnthrottled$16;
                }
            }).collect(Collectors.toList());
        } else if (str != null) {
            arrayList = (List) this.mDataThrottlingEntries.stream().filter(new Predicate() { // from class: com.android.internal.telephony.data.DataRetryManager$$ExternalSyntheticLambda8
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    boolean lambda$onDataProfileUnthrottled$17;
                    lambda$onDataProfileUnthrottled$17 = DataRetryManager.lambda$onDataProfileUnthrottled$17(elapsedRealtime, str, i, (DataRetryManager.DataThrottlingEntry) obj);
                    return lambda$onDataProfileUnthrottled$17;
                }
            }).collect(Collectors.toList());
        }
        if (arrayList.isEmpty()) {
            log("onDataProfileUnthrottled: Nothing to unthrottle.");
            return;
        }
        new ArrayList();
        if (((DataThrottlingEntry) arrayList.get(0)).retryType == 2) {
            dataProfile2 = ((DataThrottlingEntry) arrayList.get(0)).dataProfile;
            i2 = 2;
        } else if (((DataThrottlingEntry) arrayList.get(0)).retryType == 3) {
            dataProfile2 = ((DataThrottlingEntry) arrayList.get(0)).dataNetwork.getDataProfile();
            i2 = 3;
        } else {
            dataProfile2 = null;
            i2 = 1;
        }
        if (dataProfile2 != null) {
            notifyThrottleStatus(dataProfile2, -1L, i2, i);
            cancelRetriesForDataProfile(dataProfile2, i);
        }
        logl("onDataProfileUnthrottled: Removing the following throttling entries. " + arrayList);
        if (z2) {
            for (DataThrottlingEntry dataThrottlingEntry : arrayList) {
                int i3 = dataThrottlingEntry.retryType;
                if (i3 == 2) {
                    schedule(((DataSetupRetryEntry.Builder) new DataSetupRetryEntry.Builder().setDataProfile(dataThrottlingEntry.dataProfile).setTransport(dataThrottlingEntry.transport).setSetupRetryType(1).setNetworkRequestList(dataThrottlingEntry.networkRequestList).setRetryDelay(0L)).build());
                } else if (i3 == 3) {
                    schedule(((DataHandoverRetryEntry.Builder) new DataHandoverRetryEntry.Builder().setDataNetwork(dataThrottlingEntry.dataNetwork).setRetryDelay(0L)).build());
                }
            }
        }
        if (z) {
            this.mDataThrottlingEntries.removeAll(arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onDataProfileUnthrottled$13(long j, int i, DataThrottlingEntry dataThrottlingEntry) {
        return dataThrottlingEntry.expirationTimeMillis > j && (!this.mFlags.unthrottleCheckTransport() || dataThrottlingEntry.transport == i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$onDataProfileUnthrottled$14(DataThrottlingEntry dataThrottlingEntry) {
        return dataThrottlingEntry.dataProfile.getApnSetting() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$onDataProfileUnthrottled$15(DataProfile dataProfile, DataThrottlingEntry dataThrottlingEntry) {
        return dataThrottlingEntry.dataProfile.getApnSetting().getApnName().equalsIgnoreCase(dataProfile.getApnSetting().getApnName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$onDataProfileUnthrottled$16(DataProfile dataProfile, DataThrottlingEntry dataThrottlingEntry) {
        return Objects.equals(dataThrottlingEntry.dataProfile.getTrafficDescriptor(), dataProfile.getTrafficDescriptor());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$onDataProfileUnthrottled$17(long j, String str, int i, DataThrottlingEntry dataThrottlingEntry) {
        return dataThrottlingEntry.expirationTimeMillis > j && dataThrottlingEntry.dataProfile.getApnSetting() != null && str.equals(dataThrottlingEntry.dataProfile.getApnSetting().getApnName()) && dataThrottlingEntry.transport == i;
    }

    private void cancelRetriesForDataProfile(@NonNull final DataProfile dataProfile, final int i) {
        logl("cancelRetriesForDataProfile: Canceling pending retries for " + dataProfile);
        this.mDataRetryEntries.stream().filter(new Predicate() { // from class: com.android.internal.telephony.data.DataRetryManager$$ExternalSyntheticLambda19
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$cancelRetriesForDataProfile$18;
                lambda$cancelRetriesForDataProfile$18 = DataRetryManager.lambda$cancelRetriesForDataProfile$18(dataProfile, i, (DataRetryManager.DataRetryEntry) obj);
                return lambda$cancelRetriesForDataProfile$18;
            }
        }).forEach(new Consumer() { // from class: com.android.internal.telephony.data.DataRetryManager$$ExternalSyntheticLambda20
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((DataRetryManager.DataRetryEntry) obj).setState(4);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$cancelRetriesForDataProfile$18(DataProfile dataProfile, int i, DataRetryEntry dataRetryEntry) {
        if (dataRetryEntry.getState() == 1) {
            if (dataRetryEntry instanceof DataSetupRetryEntry) {
                DataSetupRetryEntry dataSetupRetryEntry = (DataSetupRetryEntry) dataRetryEntry;
                return dataProfile.equals(dataSetupRetryEntry.dataProfile) && i == dataSetupRetryEntry.transport;
            }
            if (dataRetryEntry instanceof DataHandoverRetryEntry) {
                return dataProfile.equals(((DataHandoverRetryEntry) dataRetryEntry).dataNetwork.getDataProfile());
            }
        }
        return false;
    }

    public boolean isSimilarNetworkRequestRetryScheduled(@NonNull TelephonyNetworkRequest telephonyNetworkRequest, int i) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int size = this.mDataRetryEntries.size() - 1; size >= 0; size--) {
            if (this.mDataRetryEntries.get(size) instanceof DataSetupRetryEntry) {
                DataSetupRetryEntry dataSetupRetryEntry = (DataSetupRetryEntry) this.mDataRetryEntries.get(size);
                if (!dataSetupRetryEntry.networkRequestList.isEmpty() && dataSetupRetryEntry.getState() == 1 && dataSetupRetryEntry.setupRetryType == 2 && dataSetupRetryEntry.retryElapsedTime > elapsedRealtime) {
                    if (dataSetupRetryEntry.networkRequestList.isEmpty()) {
                        logl("Invalid data retry entry detected");
                        loge("mDataRetryEntries=" + this.mDataRetryEntries);
                        AnomalyReporter.reportAnomaly(UUID.fromString("781af571-f55d-476d-b510-7a5381f633dc"), "Invalid data retry entry detected", this.mPhone.getCarrierId());
                    } else if (dataSetupRetryEntry.networkRequestList.get(0).getApnTypeNetworkCapability() == telephonyNetworkRequest.getApnTypeNetworkCapability() && dataSetupRetryEntry.transport == i) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean isDataProfileThrottled(@NonNull final DataProfile dataProfile, final int i) {
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        return this.mDataThrottlingEntries.stream().anyMatch(new Predicate() { // from class: com.android.internal.telephony.data.DataRetryManager$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$isDataProfileThrottled$20;
                lambda$isDataProfileThrottled$20 = DataRetryManager.lambda$isDataProfileThrottled$20(dataProfile, elapsedRealtime, i, (DataRetryManager.DataThrottlingEntry) obj);
                return lambda$isDataProfileThrottled$20;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$isDataProfileThrottled$20(DataProfile dataProfile, long j, int i, DataThrottlingEntry dataThrottlingEntry) {
        return dataThrottlingEntry.dataProfile.equals(dataProfile) && dataThrottlingEntry.expirationTimeMillis > j && dataThrottlingEntry.transport == i;
    }

    public void cancelPendingHandoverRetry(@NonNull DataNetwork dataNetwork) {
        sendMessage(obtainMessage(7, dataNetwork));
    }

    private void onCancelPendingHandoverRetry(@NonNull final DataNetwork dataNetwork) {
        this.mDataRetryEntries.stream().filter(new Predicate() { // from class: com.android.internal.telephony.data.DataRetryManager$$ExternalSyntheticLambda14
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$onCancelPendingHandoverRetry$21;
                lambda$onCancelPendingHandoverRetry$21 = DataRetryManager.lambda$onCancelPendingHandoverRetry$21(DataNetwork.this, (DataRetryManager.DataRetryEntry) obj);
                return lambda$onCancelPendingHandoverRetry$21;
            }
        }).forEach(new Consumer() { // from class: com.android.internal.telephony.data.DataRetryManager$$ExternalSyntheticLambda15
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((DataRetryManager.DataRetryEntry) obj).setState(4);
            }
        });
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        DataThrottlingEntry orElse = this.mDataThrottlingEntries.stream().filter(new Predicate() { // from class: com.android.internal.telephony.data.DataRetryManager$$ExternalSyntheticLambda16
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$onCancelPendingHandoverRetry$23;
                lambda$onCancelPendingHandoverRetry$23 = DataRetryManager.lambda$onCancelPendingHandoverRetry$23(DataNetwork.this, elapsedRealtime, (DataRetryManager.DataThrottlingEntry) obj);
                return lambda$onCancelPendingHandoverRetry$23;
            }
        }).findAny().orElse(null);
        if (orElse == null) {
            return;
        }
        log("onCancelPendingHandoverRetry removed throttling entry:" + orElse);
        notifyThrottleStatus(orElse.dataNetwork.getDataProfile(), -1L, 3, orElse.transport);
        this.mDataThrottlingEntries.removeIf(new Predicate() { // from class: com.android.internal.telephony.data.DataRetryManager$$ExternalSyntheticLambda17
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$onCancelPendingHandoverRetry$24;
                lambda$onCancelPendingHandoverRetry$24 = DataRetryManager.lambda$onCancelPendingHandoverRetry$24(DataNetwork.this, (DataRetryManager.DataThrottlingEntry) obj);
                return lambda$onCancelPendingHandoverRetry$24;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$onCancelPendingHandoverRetry$21(DataNetwork dataNetwork, DataRetryEntry dataRetryEntry) {
        return (dataRetryEntry instanceof DataHandoverRetryEntry) && ((DataHandoverRetryEntry) dataRetryEntry).dataNetwork == dataNetwork && dataRetryEntry.getState() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$onCancelPendingHandoverRetry$23(DataNetwork dataNetwork, long j, DataThrottlingEntry dataThrottlingEntry) {
        return dataNetwork == dataThrottlingEntry.dataNetwork && dataThrottlingEntry.expirationTimeMillis > j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$onCancelPendingHandoverRetry$24(DataNetwork dataNetwork, DataThrottlingEntry dataThrottlingEntry) {
        return dataNetwork == dataThrottlingEntry.dataNetwork;
    }

    private void notifyThrottleStatus(@NonNull DataProfile dataProfile, final long j, final int i, final int i2) {
        if (dataProfile.getApnSetting() != null) {
            final boolean z = j == -1;
            if (z) {
                dataProfile.getApnSetting().setPermanentFailed(false);
            }
            final ArrayList arrayList = new ArrayList(dataProfile.getApnSetting().getApnTypes().stream().map(new Function() { // from class: com.android.internal.telephony.data.DataRetryManager$$ExternalSyntheticLambda24
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    ThrottleStatus lambda$notifyThrottleStatus$25;
                    lambda$notifyThrottleStatus$25 = DataRetryManager.this.lambda$notifyThrottleStatus$25(i, i2, z, j, (Integer) obj);
                    return lambda$notifyThrottleStatus$25;
                }
            }).toList());
            this.mDataRetryManagerCallbacks.forEach(new Consumer() { // from class: com.android.internal.telephony.data.DataRetryManager$$ExternalSyntheticLambda25
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    DataRetryManager.lambda$notifyThrottleStatus$27(arrayList, (DataRetryManager.DataRetryManagerCallback) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ThrottleStatus lambda$notifyThrottleStatus$25(int i, int i2, boolean z, long j, Integer num) {
        ThrottleStatus.Builder transportType = new ThrottleStatus.Builder().setApnType(num.intValue()).setSlotIndex(this.mPhone.getPhoneId()).setRetryType(i).setTransportType(i2);
        if (z) {
            transportType.setNoThrottle();
        } else {
            transportType.setThrottleExpiryTimeMillis(j);
        }
        return transportType.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$notifyThrottleStatus$27(final List list, final DataRetryManagerCallback dataRetryManagerCallback) {
        dataRetryManagerCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataRetryManager$$ExternalSyntheticLambda30
            @Override // java.lang.Runnable
            public final void run() {
                DataRetryManager.DataRetryManagerCallback.this.onThrottleStatusChanged(list);
            }
        });
    }

    public boolean isAnyHandoverRetryScheduled(@NonNull final DataNetwork dataNetwork) {
        final Class<DataHandoverRetryEntry> cls = DataHandoverRetryEntry.class;
        return this.mDataRetryEntries.stream().filter(new Predicate() { // from class: com.android.internal.telephony.data.DataRetryManager$$ExternalSyntheticLambda11
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return cls.isInstance((DataRetryManager.DataRetryEntry) obj);
            }
        }).map(new Function() { // from class: com.android.internal.telephony.data.DataRetryManager$$ExternalSyntheticLambda12
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return (DataRetryManager.DataHandoverRetryEntry) cls.cast((DataRetryManager.DataRetryEntry) obj);
            }
        }).anyMatch(new Predicate() { // from class: com.android.internal.telephony.data.DataRetryManager$$ExternalSyntheticLambda13
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$isAnyHandoverRetryScheduled$28;
                lambda$isAnyHandoverRetryScheduled$28 = DataRetryManager.lambda$isAnyHandoverRetryScheduled$28(DataNetwork.this, (DataRetryManager.DataHandoverRetryEntry) obj);
                return lambda$isAnyHandoverRetryScheduled$28;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$isAnyHandoverRetryScheduled$28(DataNetwork dataNetwork, DataHandoverRetryEntry dataHandoverRetryEntry) {
        return dataHandoverRetryEntry.getState() == 1 && dataHandoverRetryEntry.dataNetwork == dataNetwork;
    }

    public void registerCallback(@NonNull DataRetryManagerCallback dataRetryManagerCallback) {
        this.mDataRetryManagerCallbacks.add(dataRetryManagerCallback);
    }

    public void unregisterCallback(@NonNull DataRetryManagerCallback dataRetryManagerCallback) {
        this.mDataRetryManagerCallbacks.remove(dataRetryManagerCallback);
    }

    @NonNull
    private static String resetReasonToString(int i) {
        switch (i) {
            case 1:
                return "DATA_PROFILES_CHANGED";
            case 2:
                return "RADIO_ON";
            case 3:
                return "MODEM_RESTART";
            case 4:
                return "DATA_SERVICE_BOUND";
            case 5:
                return "DATA_CONFIG_CHANGED";
            case 6:
                return "TAC_CHANGED";
            case 7:
                return "DATA_ENABLED_CHANGED";
            default:
                return "UNKNOWN(" + i + ")";
        }
    }

    private void log(@NonNull String str) {
        Rlog.d(this.mLogTag, str);
    }

    private void loge(@NonNull String str) {
        Rlog.e(this.mLogTag, str);
    }

    private void logl(@NonNull String str) {
        log(str);
        this.mLocalLog.log(str);
    }

    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        AndroidUtilIndentingPrintWriter androidUtilIndentingPrintWriter = new AndroidUtilIndentingPrintWriter(printWriter, "  ");
        androidUtilIndentingPrintWriter.println(DataRetryManager.class.getSimpleName() + "-" + this.mPhone.getPhoneId() + ":");
        androidUtilIndentingPrintWriter.increaseIndent();
        androidUtilIndentingPrintWriter.println("Data Setup Retry rules:");
        androidUtilIndentingPrintWriter.increaseIndent();
        this.mDataSetupRetryRuleList.forEach(new DataConfigManager$$ExternalSyntheticLambda4(androidUtilIndentingPrintWriter));
        androidUtilIndentingPrintWriter.decreaseIndent();
        androidUtilIndentingPrintWriter.println("Data Handover Retry rules:");
        androidUtilIndentingPrintWriter.increaseIndent();
        this.mDataHandoverRetryRuleList.forEach(new DataConfigManager$$ExternalSyntheticLambda5(androidUtilIndentingPrintWriter));
        androidUtilIndentingPrintWriter.decreaseIndent();
        androidUtilIndentingPrintWriter.println("Retry entries:");
        androidUtilIndentingPrintWriter.increaseIndent();
        Iterator<DataRetryEntry> it = this.mDataRetryEntries.iterator();
        while (it.hasNext()) {
            androidUtilIndentingPrintWriter.println(it.next());
        }
        androidUtilIndentingPrintWriter.decreaseIndent();
        androidUtilIndentingPrintWriter.println("Throttling entries:");
        androidUtilIndentingPrintWriter.increaseIndent();
        Iterator<DataThrottlingEntry> it2 = this.mDataThrottlingEntries.iterator();
        while (it2.hasNext()) {
            androidUtilIndentingPrintWriter.println(it2.next());
        }
        androidUtilIndentingPrintWriter.decreaseIndent();
        androidUtilIndentingPrintWriter.println("Local logs:");
        androidUtilIndentingPrintWriter.increaseIndent();
        this.mLocalLog.dump(fileDescriptor, androidUtilIndentingPrintWriter, strArr);
        androidUtilIndentingPrintWriter.decreaseIndent();
        androidUtilIndentingPrintWriter.decreaseIndent();
    }

    public IDataRetryManagerWrapper getWrapper() {
        return this.mWrapper;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    private class DataRetryManagerWrapper implements IDataRetryManagerWrapper {
        private DataRetryManagerWrapper() {
        }

        @Override // com.android.internal.telephony.data.IDataRetryManagerWrapper
        public void modemDataRetryCountReset() {
            DataRetryManager.this.onReset(3);
        }

        @Override // com.android.internal.telephony.data.IDataRetryManagerWrapper
        public void dataEnableChangedReset() {
            DataRetryManager.this.onReset(7);
        }
    }
}
