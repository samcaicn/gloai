package com.android.internal.telephony.data;

import androidx.annotation.NonNull;
import android.content.Intent;
import android.database.ContentObserver;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.SubscriptionManager;
import android.text.TextUtils;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.AndroidUtilIndentingPrintWriter;
import com.android.internal.telephony.LocalLog;
import com.android.internal.telephony.OplusTelephonyFactory;
import com.android.internal.telephony.Phone;
import com.android.internal.telephony.PhoneConfigurationManager;
import com.android.internal.telephony.PhoneConstants;
import com.android.internal.telephony.data.DataConfigManager;
import com.android.internal.telephony.data.DataNetworkController;
import com.android.internal.telephony.data.DataSettingsManager;
import com.android.internal.telephony.data.DataStallRecoveryManager;
import com.android.internal.telephony.flags.FeatureFlags;
import com.android.internal.telephony.metrics.DataStallRecoveryStats;
import com.android.internal.telephony.metrics.TelephonyMetrics;
import com.android.telephony.Rlog;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.function.Predicate;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class DataStallRecoveryManager extends Handler {
    public static final int RECOVERY_ACTION_CLEANUP = 1;
    public static final int RECOVERY_ACTION_GET_DATA_CALL_LIST = 0;
    public static final int RECOVERY_ACTION_RADIO_RESTART = 3;
    public static final int RECOVERY_ACTION_RESET_MODEM = 4;
    private int mActionValidationCount;
    private final ContentObserver mContentObserver;

    @NonNull
    private final DataConfigManager mDataConfigManager;

    @NonNull
    private final DataNetworkController mDataNetworkController;

    @NonNull
    private long[] mDataStallRecoveryDelayMillisArray;
    private final DataStallRecoveryManagerCallback mDataStallRecoveryManagerCallback;

    @VisibleForTesting
    public long mDataStallStartMs;
    private boolean mDataStalled;

    @NonNull
    private final FeatureFlags mFeatureFlags;
    private boolean mIsAirPlaneModeEnableDuringDataStall;
    private boolean mIsAttemptedAllSteps;
    private boolean mIsInternetNetworkConnected;
    private boolean mIsValidNetwork;
    private int mLastAction;
    private boolean mLastActionReported;

    @NonNull
    private final LocalLog mLocalLog;

    @NonNull
    private final String mLogTag;
    private boolean mMobileDataChangedToEnabledDuringDataStall;
    private boolean mNetworkCheckTimerStarted;

    @NonNull
    private final Phone mPhone;
    private long mPredictWaitingMillis;
    private int mRadioPowerState;
    private boolean mRadioStateChangedDuringDataStall;
    private int mRecoveryAction;
    private boolean mRecoveryTriggered;

    @NonNull
    private boolean[] mSkipRecoveryActionArray;
    private final DataStallRecoveryStats mStats;
    private long mTimeElapsedOfCurrentAction;
    private long mTimeLastRecoveryStartMs;
    private int mValidationCount;

    @NonNull
    private final DataServiceManager mWwanDataServiceManager;
    private static final Uri CONTENT_URL_DSRM_ENABLED_ACTIONS = Settings.Global.getUriFor("dsrm_enabled_actions");
    private static final Uri CONTENT_URL_DSRM_DURATION_MILLIS = Settings.Global.getUriFor("dsrm_duration_millis");

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public @interface RecoveredReason {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public @interface RecoveryAction {
    }

    private void logv(@NonNull String str) {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static abstract class DataStallRecoveryManagerCallback extends DataCallback {
        public abstract void onDataStallReestablishInternet();

        public DataStallRecoveryManagerCallback(@NonNull Executor executor) {
            super(executor);
        }
    }

    public DataStallRecoveryManager(@NonNull Phone phone, @NonNull DataNetworkController dataNetworkController, @NonNull DataServiceManager dataServiceManager, @NonNull FeatureFlags featureFlags, @NonNull Looper looper, @NonNull DataStallRecoveryManagerCallback dataStallRecoveryManagerCallback) {
        super(looper);
        this.mLocalLog = new LocalLog(128);
        this.mRecoveryTriggered = false;
        this.mNetworkCheckTimerStarted = false;
        this.mPredictWaitingMillis = 0L;
        this.mContentObserver = new ContentObserver(this) { // from class: com.android.internal.telephony.data.DataStallRecoveryManager.4
            @Override // android.database.ContentObserver
            public void onChange(boolean z, Uri uri) {
                super.onChange(z, uri);
                if (DataStallRecoveryManager.CONTENT_URL_DSRM_ENABLED_ACTIONS.equals(uri)) {
                    DataStallRecoveryManager.this.log("onChange URI: " + uri);
                    DataStallRecoveryManager dataStallRecoveryManager = DataStallRecoveryManager.this;
                    dataStallRecoveryManager.sendMessage(dataStallRecoveryManager.obtainMessage(4));
                    return;
                }
                if (DataStallRecoveryManager.CONTENT_URL_DSRM_DURATION_MILLIS.equals(uri)) {
                    DataStallRecoveryManager.this.log("onChange URI: " + uri);
                    DataStallRecoveryManager dataStallRecoveryManager2 = DataStallRecoveryManager.this;
                    dataStallRecoveryManager2.sendMessage(dataStallRecoveryManager2.obtainMessage(5));
                }
            }
        };
        this.mPhone = phone;
        this.mLogTag = "DSRM-" + phone.getPhoneId();
        log("DataStallRecoveryManager created.");
        this.mDataNetworkController = dataNetworkController;
        this.mWwanDataServiceManager = dataServiceManager;
        this.mFeatureFlags = featureFlags;
        this.mDataConfigManager = dataNetworkController.getDataConfigManager();
        dataNetworkController.getDataSettingsManager().registerCallback(new DataSettingsManager.DataSettingsManagerCallback(new DataStallRecoveryManager$$ExternalSyntheticLambda0(this)) { // from class: com.android.internal.telephony.data.DataStallRecoveryManager.1
            @Override // com.android.internal.telephony.data.DataSettingsManager.DataSettingsManagerCallback
            public void onDataEnabledChanged(boolean z, int i, @NonNull String str) {
                DataStallRecoveryManager.this.onMobileDataEnabledChanged(z);
            }
        });
        this.mDataStallRecoveryManagerCallback = dataStallRecoveryManagerCallback;
        this.mRadioPowerState = phone.getRadioPowerState();
        updateDataStallRecoveryConfigs();
        registerAllEvents();
        this.mStats = new DataStallRecoveryStats(phone, featureFlags, dataNetworkController);
    }

    private void registerAllEvents() {
        this.mDataConfigManager.registerCallback(new DataConfigManager.DataConfigManagerCallback(new DataStallRecoveryManager$$ExternalSyntheticLambda0(this)) { // from class: com.android.internal.telephony.data.DataStallRecoveryManager.2
            @Override // com.android.internal.telephony.data.DataConfigManager.DataConfigManagerCallback
            public void onCarrierConfigChanged() {
                DataStallRecoveryManager.this.onCarrierConfigUpdated();
            }
        });
        this.mDataNetworkController.registerDataNetworkControllerCallback(new AnonymousClass3(new DataStallRecoveryManager$$ExternalSyntheticLambda0(this)));
        this.mPhone.mCi.registerForRadioStateChanged(this, 3, null);
        this.mPhone.getContext().getContentResolver().registerContentObserver(CONTENT_URL_DSRM_ENABLED_ACTIONS, false, this.mContentObserver);
        this.mPhone.getContext().getContentResolver().registerContentObserver(CONTENT_URL_DSRM_DURATION_MILLIS, false, this.mContentObserver);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.android.internal.telephony.data.DataStallRecoveryManager$3, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class AnonymousClass3 extends DataNetworkController.DataNetworkControllerCallback {
        AnonymousClass3(Executor executor) {
            super(executor);
        }

        @Override // com.android.internal.telephony.data.DataNetworkController.DataNetworkControllerCallback
        public void onInternetDataNetworkValidationStatusChanged(int i) {
            DataStallRecoveryManager.this.onInternetValidationStatusChanged(i);
        }

        @Override // com.android.internal.telephony.data.DataNetworkController.DataNetworkControllerCallback
        public void onConnectedInternetDataNetworksChanged(@NonNull Set<DataNetwork> set) {
            String str;
            boolean anyMatch = set.stream().anyMatch(new Predicate() { // from class: com.android.internal.telephony.data.DataStallRecoveryManager$3$$ExternalSyntheticLambda0
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    boolean lambda$onConnectedInternetDataNetworksChanged$0;
                    lambda$onConnectedInternetDataNetworksChanged$0 = DataStallRecoveryManager.AnonymousClass3.lambda$onConnectedInternetDataNetworksChanged$0((DataNetwork) obj);
                    return lambda$onConnectedInternetDataNetworksChanged$0;
                }
            });
            if (DataStallRecoveryManager.this.mIsInternetNetworkConnected != anyMatch) {
                DataStallRecoveryManager.this.mIsInternetNetworkConnected = anyMatch;
                DataStallRecoveryManager dataStallRecoveryManager = DataStallRecoveryManager.this;
                if (dataStallRecoveryManager.mIsInternetNetworkConnected) {
                    str = "At Least One InternetDataNetwork Connected";
                } else {
                    str = "All InternetDataNetwork Disconnected";
                }
                dataStallRecoveryManager.logl(str);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ boolean lambda$onConnectedInternetDataNetworksChanged$0(DataNetwork dataNetwork) {
            NetworkCapabilities networkCapabilities = dataNetwork.getNetworkCapabilities();
            return networkCapabilities.hasCapability(13) && networkCapabilities.hasCapability(14) && networkCapabilities.hasCapability(15);
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        logv("handleMessage = " + message);
        int i = message.what;
        if (i == 1) {
            this.mRecoveryTriggered = true;
            if (!isRecoveryNeeded(false)) {
                cancelNetworkCheckTimer();
                startNetworkCheckTimer(getRecoveryAction());
                return;
            } else {
                broadcastDataStallDetected(getRecoveryAction());
                sendMessageDelayed(obtainMessage(2), this.mPredictWaitingMillis);
                return;
            }
        }
        if (i == 2) {
            doRecovery();
            return;
        }
        if (i == 3) {
            this.mRadioPowerState = this.mPhone.getRadioPowerState();
            if (this.mDataStalled) {
                this.mRadioStateChangedDuringDataStall = true;
                if (Settings.Global.getInt(this.mPhone.getContext().getContentResolver(), "airplane_mode_on", 0) != 0) {
                    this.mIsAirPlaneModeEnableDuringDataStall = true;
                }
                setRecoveryAction(this.mLastAction);
                return;
            }
            return;
        }
        if (i == 4) {
            updateGlobalConfigActions();
            return;
        }
        if (i == 5) {
            updateGlobalConfigDurations();
            return;
        }
        loge("Unexpected message = " + message);
    }

    @VisibleForTesting
    public ContentObserver getContentObserver() {
        return this.mContentObserver;
    }

    private void updateGlobalConfigActions() {
        String string = Settings.Global.getString(this.mPhone.getContext().getContentResolver(), "dsrm_enabled_actions");
        if (!TextUtils.isEmpty(string)) {
            String[] split = string.split(",");
            int length = split.length;
            boolean[] zArr = new boolean[length];
            for (int i = 0; i < length; i++) {
                zArr[i] = Boolean.parseBoolean(split[i].trim());
            }
            int min = Math.min(length, this.mSkipRecoveryActionArray.length);
            for (int i2 = 0; i2 < min; i2++) {
                this.mSkipRecoveryActionArray[i2] = !zArr[i2];
            }
            log("SkipRecoveryAction: " + Arrays.toString(this.mSkipRecoveryActionArray));
            this.mPredictWaitingMillis = 1000L;
            return;
        }
        this.mPredictWaitingMillis = 0L;
        log("Enabled actions is null");
    }

    private void updateGlobalConfigDurations() {
        String string = Settings.Global.getString(this.mPhone.getContext().getContentResolver(), "dsrm_duration_millis");
        if (!TextUtils.isEmpty(string)) {
            String[] split = string.split(",");
            int length = split.length;
            long[] jArr = new long[length];
            for (int i = 0; i < length; i++) {
                try {
                    jArr[i] = Long.parseLong(split[i].trim());
                } catch (NumberFormatException unused) {
                    this.mPredictWaitingMillis = 0L;
                    loge("Parsing duration millis error");
                    return;
                }
            }
            System.arraycopy(jArr, 0, this.mDataStallRecoveryDelayMillisArray, 0, Math.min(length, this.mDataStallRecoveryDelayMillisArray.length));
            log("DataStallRecoveryDelayMillis: " + Arrays.toString(this.mDataStallRecoveryDelayMillisArray));
            this.mPredictWaitingMillis = 1000L;
            return;
        }
        this.mPredictWaitingMillis = 0L;
        log("Duration millis is null");
    }

    private void updateDataStallRecoveryConfigs() {
        this.mDataStallRecoveryDelayMillisArray = this.mDataConfigManager.getDataStallRecoveryDelayMillis();
        this.mSkipRecoveryActionArray = this.mDataConfigManager.getDataStallRecoveryShouldSkipArray();
        updateGlobalConfigActions();
        updateGlobalConfigDurations();
    }

    @VisibleForTesting
    public long getDataStallRecoveryDelayMillis(int i) {
        return this.mDataStallRecoveryDelayMillisArray[i];
    }

    @VisibleForTesting
    public boolean shouldSkipRecoveryAction(int i) {
        return this.mSkipRecoveryActionArray[i];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onCarrierConfigUpdated() {
        updateDataStallRecoveryConfigs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onMobileDataEnabledChanged(boolean z) {
        logl("onMobileDataEnabledChanged: DataEnabled:" + z + ",DataStalled:" + this.mDataStalled);
        if (this.mDataStalled && z) {
            this.mMobileDataChangedToEnabledDuringDataStall = true;
            setRecoveryAction(this.mLastAction);
        }
    }

    private void reset() {
        this.mIsValidNetwork = true;
        this.mRecoveryTriggered = false;
        this.mIsAttemptedAllSteps = false;
        this.mRadioStateChangedDuringDataStall = false;
        this.mIsAirPlaneModeEnableDuringDataStall = false;
        this.mMobileDataChangedToEnabledDuringDataStall = false;
        cancelNetworkCheckTimer();
        this.mTimeLastRecoveryStartMs = 0L;
        this.mLastAction = 0;
        this.mRecoveryAction = 0;
        this.mValidationCount = 0;
        this.mActionValidationCount = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onInternetValidationStatusChanged(int i) {
        logl("onInternetValidationStatusChanged: " + DataUtils.validationStatusToString(i));
        boolean z = i == 1;
        if (this.mFeatureFlags.dsrsDiagnosticsEnabled()) {
            this.mValidationCount++;
            this.mActionValidationCount++;
        }
        setNetworkValidationState(z);
        if (z) {
            if (this.mFeatureFlags.dsrsDiagnosticsEnabled()) {
                broadcastDataStallDetected(this.mLastAction);
            }
            reset();
        } else if (isRecoveryNeeded(true)) {
            this.mIsValidNetwork = false;
            log("trigger data stall recovery");
            this.mTimeLastRecoveryStartMs = SystemClock.elapsedRealtime();
            sendMessage(obtainMessage(1));
        }
    }

    private void resetAction() {
        this.mTimeLastRecoveryStartMs = 0L;
        this.mMobileDataChangedToEnabledDuringDataStall = false;
        this.mRadioStateChangedDuringDataStall = false;
        this.mIsAirPlaneModeEnableDuringDataStall = false;
        setRecoveryAction(0);
    }

    @VisibleForTesting
    public int getRecoveryAction() {
        log("getRecoveryAction: " + recoveryActionToString(this.mRecoveryAction));
        return this.mRecoveryAction;
    }

    @VisibleForTesting
    public void setRecoveryAction(int i) {
        if (this.mFeatureFlags.dsrsDiagnosticsEnabled() && this.mRecoveryAction != i) {
            this.mActionValidationCount = 0;
        }
        this.mRecoveryAction = i;
        if (this.mMobileDataChangedToEnabledDuringDataStall && i < 3 && isRecoveryAlreadyStarted()) {
            this.mRecoveryAction = 3;
        }
        if (this.mRadioStateChangedDuringDataStall && this.mRadioPowerState == 1 && isRecoveryAlreadyStarted()) {
            this.mRecoveryAction = 4;
        }
        if (shouldSkipRecoveryAction(this.mRecoveryAction)) {
            int i2 = this.mRecoveryAction;
            if (i2 == 0) {
                setRecoveryAction(1);
            } else if (i2 == 1) {
                setRecoveryAction(3);
            } else if (i2 == 3) {
                setRecoveryAction(4);
            } else if (i2 == 4) {
                resetAction();
            }
        }
        log("setRecoveryAction: " + recoveryActionToString(this.mRecoveryAction));
    }

    private boolean isRecoveryAlreadyStarted() {
        return getRecoveryAction() != 0 || this.mRecoveryTriggered;
    }

    private long getElapsedTimeSinceRecoveryMs() {
        return SystemClock.elapsedRealtime() - this.mTimeLastRecoveryStartMs;
    }

    private long getDurationOfCurrentRecoveryMs() {
        return SystemClock.elapsedRealtime() - this.mTimeElapsedOfCurrentAction;
    }

    private void broadcastDataStallDetected(int i) {
        log("broadcastDataStallDetected recoveryAction: " + i);
        Intent intent = new Intent("android.intent.action.DATA_STALL_DETECTED");
        SubscriptionManager.putPhoneIdAndSubIdExtra(intent, this.mPhone.getPhoneId());
        intent.putExtra("recoveryAction", i);
        boolean z = !this.mDataStalled;
        int elapsedRealtime = (int) (SystemClock.elapsedRealtime() - this.mDataStallStartMs);
        int recoveredReason = getRecoveredReason(this.mIsValidNetwork);
        int durationOfCurrentRecoveryMs = (int) getDurationOfCurrentRecoveryMs();
        if (this.mFeatureFlags.dsrsDiagnosticsEnabled()) {
            log("mValidationCount=" + this.mValidationCount + ", mActionValidationCount=" + this.mActionValidationCount);
        }
        intent.putExtra("EXTRA_DSRS_STATS_BUNDLE", this.mStats.getDataStallRecoveryMetricsData(i, z, elapsedRealtime, recoveredReason, this.mValidationCount, this.mActionValidationCount, durationOfCurrentRecoveryMs));
        this.mPhone.getContext().sendBroadcast(intent, "android.permission.READ_PRIVILEGED_PHONE_STATE");
    }

    private void getDataCallList() {
        log("getDataCallList: request data call list");
        this.mWwanDataServiceManager.requestDataCallList(null);
    }

    private void cleanUpDataNetwork() {
        log("cleanUpDataNetwork: notify clean up data network");
        final DataStallRecoveryManagerCallback dataStallRecoveryManagerCallback = this.mDataStallRecoveryManagerCallback;
        Objects.requireNonNull(dataStallRecoveryManagerCallback);
        dataStallRecoveryManagerCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataStallRecoveryManager$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                DataStallRecoveryManager.DataStallRecoveryManagerCallback.this.onDataStallReestablishInternet();
            }
        });
    }

    private void powerOffRadio() {
        log("powerOffRadio: Restart radio");
        this.mPhone.getServiceStateTracker().powerOffRadioSafely();
    }

    private void rebootModem() {
        log("rebootModem: reboot modem");
        this.mPhone.rebootModem(null);
    }

    private void startNetworkCheckTimer(int i) {
        if (i == 4) {
            return;
        }
        log("startNetworkCheckTimer(): " + getDataStallRecoveryDelayMillis(i) + "ms");
        if (this.mNetworkCheckTimerStarted) {
            return;
        }
        this.mNetworkCheckTimerStarted = true;
        this.mTimeLastRecoveryStartMs = SystemClock.elapsedRealtime();
        sendMessageDelayed(obtainMessage(1), getDataStallRecoveryDelayMillis(i));
    }

    private void cancelNetworkCheckTimer() {
        log("cancelNetworkCheckTimer()");
        if (this.mNetworkCheckTimerStarted) {
            this.mNetworkCheckTimerStarted = false;
            removeMessages(1);
        }
    }

    private boolean isRecoveryNeeded(boolean z) {
        logv("enter: isRecoveryNeeded()");
        if (!this.mIsValidNetwork && !isRecoveryAlreadyStarted()) {
            logl("skip when network still remains invalid and recovery was not started yet");
            return false;
        }
        if (this.mIsAttemptedAllSteps) {
            logl("skip retrying continue recovery action");
            return false;
        }
        if (getElapsedTimeSinceRecoveryMs() < getDataStallRecoveryDelayMillis(this.mLastAction) && z) {
            logl("skip back to back data stall recovery");
            return false;
        }
        if (this.mPhone.getState() != PhoneConstants.State.IDLE && getRecoveryAction() > 1) {
            logl("skip data stall recovery as there is an active call");
            return false;
        }
        if (this.mPhone.getSignalStrength().getLevel() <= 1) {
            logl("skip data stall recovery as in poor signal condition");
            return false;
        }
        if (!this.mDataNetworkController.isInternetDataAllowed(true)) {
            logl("skip data stall recovery as data not allowed.");
            return false;
        }
        if (!this.mIsInternetNetworkConnected) {
            logl("skip data stall recovery as data not connected");
            return false;
        }
        OplusTelephonyFactory.getInstance();
        IOplusDataNetworkController iOplusDataNetworkController = (IOplusDataNetworkController) OplusTelephonyFactory.getFeatureFromCache(this.mPhone.getPhoneId(), IOplusDataNetworkController.DEFAULT);
        if (iOplusDataNetworkController == null || iOplusDataNetworkController.checkIfNeedDataStall()) {
            return true;
        }
        logl("Skip data stall recovery on customized APN");
        return false;
    }

    private void setNetworkValidationState(boolean z) {
        int i;
        boolean z2;
        boolean z3;
        boolean z4;
        int i2;
        String str;
        int recoveredReason = getRecoveredReason(z);
        if (!z || this.mDataStalled) {
            boolean z5 = true;
            if (!this.mDataStalled) {
                this.mDataStalled = true;
                this.mDataStallStartMs = SystemClock.elapsedRealtime();
                logl("data stall: start time = " + DataUtils.elapsedTimeToString(this.mDataStallStartMs));
                z2 = true;
                z4 = true;
                i = 0;
                z3 = false;
            } else if (this.mLastActionReported) {
                i = 0;
                z2 = false;
                z3 = false;
                z4 = false;
            } else {
                i = (int) (SystemClock.elapsedRealtime() - this.mDataStallStartMs);
                this.mLastActionReported = true;
                z2 = true;
                z3 = true;
                z4 = false;
            }
            if (z) {
                int elapsedRealtime = (int) (SystemClock.elapsedRealtime() - this.mDataStallStartMs);
                this.mLastActionReported = false;
                this.mDataStalled = false;
                i2 = elapsedRealtime;
            } else {
                i2 = i;
                z5 = z2;
            }
            if (z5) {
                int durationOfCurrentRecoveryMs = ((getRecoveryAction() > 0 && !this.mIsAttemptedAllSteps) || this.mLastAction == 4) ? (int) getDurationOfCurrentRecoveryMs() : 0;
                this.mStats.uploadMetrics(this.mLastAction, z, i2, recoveredReason, z3, durationOfCurrentRecoveryMs);
                StringBuilder sb = new StringBuilder();
                sb.append("data stall: ");
                if (z4) {
                    str = "start";
                } else {
                    str = !z ? "in process" : "end";
                }
                sb.append(str);
                sb.append(", lastaction=");
                sb.append(recoveryActionToString(this.mLastAction));
                sb.append(", isRecovered=");
                sb.append(z);
                sb.append(", reason=");
                sb.append(recoveredReasonToString(recoveredReason));
                sb.append(", isFirstValidationAfterDoRecovery=");
                sb.append(z3);
                sb.append(", TimeDuration=");
                sb.append(i2);
                sb.append(", TimeDurationForCurrentRecoveryAction=");
                sb.append(durationOfCurrentRecoveryMs);
                logl(sb.toString());
            }
        }
    }

    private int getRecoveredReason(boolean z) {
        if (!z) {
            return 0;
        }
        if (this.mRadioStateChangedDuringDataStall) {
            r1 = this.mLastAction <= 1 ? 2 : 1;
            if (this.mIsAirPlaneModeEnableDuringDataStall) {
                return 3;
            }
        } else if (this.mMobileDataChangedToEnabledDuringDataStall) {
            return 3;
        }
        return r1;
    }

    private void doRecovery() {
        int recoveryAction = getRecoveryAction();
        TelephonyMetrics.getInstance().writeSignalStrengthEvent(this.mPhone.getPhoneId(), this.mPhone.getSignalStrength().getLevel());
        TelephonyMetrics.getInstance().writeDataStallEvent(this.mPhone.getPhoneId(), recoveryAction);
        this.mLastAction = recoveryAction;
        this.mLastActionReported = false;
        this.mNetworkCheckTimerStarted = false;
        this.mTimeElapsedOfCurrentAction = SystemClock.elapsedRealtime();
        if (recoveryAction == 0) {
            logl("doRecovery(): get data call list");
            getDataCallList();
            setRecoveryAction(1);
        } else if (recoveryAction == 1) {
            logl("doRecovery(): cleanup all connections");
            cleanUpDataNetwork();
            setRecoveryAction(3);
        } else if (recoveryAction == 3) {
            logl("doRecovery(): restarting radio");
            setRecoveryAction(4);
            powerOffRadio();
        } else if (recoveryAction == 4) {
            logl("doRecovery(): modem reset");
            rebootModem();
            resetAction();
            this.mIsAttemptedAllSteps = true;
        } else {
            throw new RuntimeException("doRecovery: Invalid recoveryAction = " + recoveryActionToString(recoveryAction));
        }
        startNetworkCheckTimer(this.mLastAction);
    }

    @NonNull
    private static String recoveredReasonToString(int i) {
        if (i == 0) {
            return "RECOVERED_REASON_NONE";
        }
        if (i == 1) {
            return "RECOVERED_REASON_DSRM";
        }
        if (i == 2) {
            return "RECOVERED_REASON_MODEM";
        }
        if (i == 3) {
            return "RECOVERED_REASON_USER";
        }
        return "Unknown(" + i + ")";
    }

    @NonNull
    private static String radioPowerStateToString(int i) {
        if (i == 0) {
            return "RADIO_POWER_OFF";
        }
        if (i == 1) {
            return "RADIO_POWER_ON";
        }
        if (i == 2) {
            return "RADIO_POWER_UNAVAILABLE";
        }
        return "Unknown(" + i + ")";
    }

    @NonNull
    private static String recoveryActionToString(int i) {
        if (i == 0) {
            return "RECOVERY_ACTION_GET_DATA_CALL_LIST";
        }
        if (i == 1) {
            return "RECOVERY_ACTION_CLEANUP";
        }
        if (i == 3) {
            return "RECOVERY_ACTION_RADIO_RESTART";
        }
        if (i == 4) {
            return "RECOVERY_ACTION_RESET_MODEM";
        }
        return "Unknown(" + i + ")";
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
        AndroidUtilIndentingPrintWriter androidUtilIndentingPrintWriter = new AndroidUtilIndentingPrintWriter(printWriter, "  ");
        androidUtilIndentingPrintWriter.println(DataStallRecoveryManager.class.getSimpleName() + "-" + this.mPhone.getPhoneId() + ":");
        androidUtilIndentingPrintWriter.increaseIndent();
        StringBuilder sb = new StringBuilder();
        sb.append("mIsValidNetwork=");
        sb.append(this.mIsValidNetwork);
        androidUtilIndentingPrintWriter.println(sb.toString());
        androidUtilIndentingPrintWriter.println("mIsInternetNetworkConnected=" + this.mIsInternetNetworkConnected);
        androidUtilIndentingPrintWriter.println("mIsAirPlaneModeEnableDuringDataStall=" + this.mIsAirPlaneModeEnableDuringDataStall);
        androidUtilIndentingPrintWriter.println("mDataStalled=" + this.mDataStalled);
        androidUtilIndentingPrintWriter.println("mLastAction=" + recoveryActionToString(this.mLastAction));
        androidUtilIndentingPrintWriter.println("mIsAttemptedAllSteps=" + this.mIsAttemptedAllSteps);
        androidUtilIndentingPrintWriter.println("mDataStallStartMs=" + DataUtils.elapsedTimeToString(this.mDataStallStartMs));
        androidUtilIndentingPrintWriter.println("mRadioPowerState=" + radioPowerStateToString(this.mRadioPowerState));
        androidUtilIndentingPrintWriter.println("mLastActionReported=" + this.mLastActionReported);
        androidUtilIndentingPrintWriter.println("mTimeLastRecoveryStartMs=" + DataUtils.elapsedTimeToString(this.mTimeLastRecoveryStartMs));
        androidUtilIndentingPrintWriter.println("getRecoveryAction()=" + recoveryActionToString(getRecoveryAction()));
        androidUtilIndentingPrintWriter.println("mRadioStateChangedDuringDataStall=" + this.mRadioStateChangedDuringDataStall);
        androidUtilIndentingPrintWriter.println("mMobileDataChangedToEnabledDuringDataStall=" + this.mMobileDataChangedToEnabledDuringDataStall);
        androidUtilIndentingPrintWriter.println("mPredictWaitingMillis=" + this.mPredictWaitingMillis);
        androidUtilIndentingPrintWriter.println("DataStallRecoveryDelayMillisArray=" + Arrays.toString(this.mDataStallRecoveryDelayMillisArray));
        androidUtilIndentingPrintWriter.println("SkipRecoveryActionArray=" + Arrays.toString(this.mSkipRecoveryActionArray));
        androidUtilIndentingPrintWriter.decreaseIndent();
        androidUtilIndentingPrintWriter.println(PhoneConfigurationManager.SSSS);
        androidUtilIndentingPrintWriter.println("Local logs:");
        androidUtilIndentingPrintWriter.increaseIndent();
        this.mLocalLog.dump(fileDescriptor, androidUtilIndentingPrintWriter, strArr);
        androidUtilIndentingPrintWriter.decreaseIndent();
        androidUtilIndentingPrintWriter.decreaseIndent();
    }
}
