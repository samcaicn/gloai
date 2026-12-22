package com.android.internal.telephony.data;

import android.R;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.NetworkCapabilities;
import android.os.AsyncResult;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.telephony.NetworkRegistrationInfo;
import android.telephony.ServiceState;
import android.telephony.SignalStrength;
import android.telephony.SubscriptionInfo;
import android.telephony.TelephonyDisplayInfo;
import com.android.internal.telephony.AndroidUtilIndentingPrintWriter;
import com.android.internal.telephony.LocalLog;
import com.android.internal.telephony.OplusTelephonyFactory;
import com.android.internal.telephony.Phone;
import com.android.internal.telephony.PhoneConfigurationManager;
import com.android.internal.telephony.PhoneFactory;
import com.android.internal.telephony.data.DataEvaluation;
import com.android.internal.telephony.flags.FeatureFlags;
import com.android.internal.telephony.flags.FeatureFlagsImpl;
import com.android.internal.telephony.subscription.SubscriptionInfoInternal;
import com.android.internal.telephony.subscription.SubscriptionManagerService;
import com.android.internal.telephony.util.NotificationChannelController;
import com.android.telephony.Rlog;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.ObjectMethods;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.function.IntUnaryOperator;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class AutoDataSwitchController extends Handler {
    public static final int EVALUATION_REASON_DATA_SETTINGS_CHANGED = 5;
    public static final int EVALUATION_REASON_DEFAULT_NETWORK_CHANGED = 4;
    public static final int EVALUATION_REASON_DISPLAY_INFO_CHANGED = 2;
    public static final int EVALUATION_REASON_REGISTRATION_STATE_CHANGED = 1;
    public static final int EVALUATION_REASON_RETRY_VALIDATION = 6;
    public static final int EVALUATION_REASON_SIGNAL_STRENGTH_CHANGED = 3;
    public static final int EVALUATION_REASON_SIM_LOADED = 7;
    public static final int EVALUATION_REASON_VOICE_CALL_END = 8;
    private static final long RETRY_LONG_DELAY_TIMER_THRESHOLD_MILLIS = TimeUnit.MINUTES.toMillis(1);

    @NonNull
    private static FeatureFlags sFeatureFlags = new FeatureFlagsImpl();

    @NonNull
    private final AlarmManager mAlarmManager;
    private boolean mAllowNddsRoaming;
    private long mAutoDataSwitchAvailabilityStabilityTimeThreshold;
    private long mAutoDataSwitchPerformanceStabilityTimeThreshold;
    private int mAutoDataSwitchValidationMaxRetry;
    private int mAutoSwitchValidationFailedCount;

    @NonNull
    private final Context mContext;
    private boolean mDefaultNetworkIsOnNonCellular;
    private boolean mDisplayedNotification;

    @NonNull
    private final Map<Integer, AlarmManager.OnAlarmListener> mEventsToAlarmListener;

    @NonNull
    private final LocalLog mLocalLog;
    private IOplusPhoneSwitcher mOplusPhoneSwitcher;

    @NonNull
    private final PhoneSwitcher mPhoneSwitcher;

    @NonNull
    private final AutoDataSwitchControllerCallback mPhoneSwitcherCallback;

    @NonNull
    private PhoneSignalStatus[] mPhonesSignalStatus;
    private boolean mRequirePingTestBeforeSwitch;

    @NonNull
    private final Map<Integer, Object> mScheduledEventsToExtras;
    private int mScoreTolerance;
    private int mSelectedTargetPhoneId;

    @NonNull
    private final SubscriptionManagerService mSubscriptionManagerService;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static abstract class AutoDataSwitchControllerCallback {
        public abstract void onRequireCancelAnyPendingAutoSwitchValidation();

        public abstract void onRequireImmediatelySwitchToPhone(int i, int i2);

        public abstract void onRequireValidation(int i, boolean z);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public @interface AutoDataSwitchEvaluationReason {
    }

    private static boolean isHomeService(int i) {
        return i == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isInService(int i) {
        return i == 1 || i == 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class StabilityEventExtra extends Record {
        private final boolean isForPerformance;
        private final boolean needValidation;
        private final int targetPhoneId;

        private StabilityEventExtra(int targetPhoneId, boolean isForPerformance, boolean needValidation) {
            this.targetPhoneId = targetPhoneId;
            this.isForPerformance = isForPerformance;
            this.needValidation = needValidation;
        }

        @Override // java.lang.Record
        public final boolean equals(Object obj) {
            return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, StabilityEventExtra.class, Object.class), StabilityEventExtra.class, "targetPhoneId;isForPerformance;needValidation", "FIELD:Lcom/android/internal/telephony/data/AutoDataSwitchController$StabilityEventExtra;->targetPhoneId:I", "FIELD:Lcom/android/internal/telephony/data/AutoDataSwitchController$StabilityEventExtra;->isForPerformance:Z", "FIELD:Lcom/android/internal/telephony/data/AutoDataSwitchController$StabilityEventExtra;->needValidation:Z").dynamicInvoker().invoke(this, obj) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final int hashCode() {
            return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, StabilityEventExtra.class), StabilityEventExtra.class, "targetPhoneId;isForPerformance;needValidation", "FIELD:Lcom/android/internal/telephony/data/AutoDataSwitchController$StabilityEventExtra;->targetPhoneId:I", "FIELD:Lcom/android/internal/telephony/data/AutoDataSwitchController$StabilityEventExtra;->isForPerformance:Z", "FIELD:Lcom/android/internal/telephony/data/AutoDataSwitchController$StabilityEventExtra;->needValidation:Z").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        public boolean isForPerformance() {
            return this.isForPerformance;
        }

        public boolean needValidation() {
            return this.needValidation;
        }

        public int targetPhoneId() {
            return this.targetPhoneId;
        }

        @Override // java.lang.Record
        public final String toString() {
            return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, StabilityEventExtra.class), StabilityEventExtra.class, "targetPhoneId;isForPerformance;needValidation", "FIELD:Lcom/android/internal/telephony/data/AutoDataSwitchController$StabilityEventExtra;->targetPhoneId:I", "FIELD:Lcom/android/internal/telephony/data/AutoDataSwitchController$StabilityEventExtra;->isForPerformance:Z", "FIELD:Lcom/android/internal/telephony/data/AutoDataSwitchController$StabilityEventExtra;->needValidation:Z").dynamicInvoker().invoke(this) /* invoke-custom */;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static final class EvaluateEventExtra extends Record {
        private final int evaluateReason;

        private EvaluateEventExtra(int evaluateReason) {
            this.evaluateReason = evaluateReason;
        }

        @Override // java.lang.Record
        public final boolean equals(Object obj) {
            return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, EvaluateEventExtra.class, Object.class), EvaluateEventExtra.class, "evaluateReason", "FIELD:Lcom/android/internal/telephony/data/AutoDataSwitchController$EvaluateEventExtra;->evaluateReason:I").dynamicInvoker().invoke(this, obj) /* invoke-custom */;
        }

        public int evaluateReason() {
            return this.evaluateReason;
        }

        @Override // java.lang.Record
        public final int hashCode() {
            return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, EvaluateEventExtra.class), EvaluateEventExtra.class, "evaluateReason", "FIELD:Lcom/android/internal/telephony/data/AutoDataSwitchController$EvaluateEventExtra;->evaluateReason:I").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final String toString() {
            return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, EvaluateEventExtra.class), EvaluateEventExtra.class, "evaluateReason", "FIELD:Lcom/android/internal/telephony/data/AutoDataSwitchController$EvaluateEventExtra;->evaluateReason:I").dynamicInvoker().invoke(this) /* invoke-custom */;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static class PhoneSignalStatus {
        private int mDataRegState;

        @NonNull
        private TelephonyDisplayInfo mDisplayInfo;
        private boolean mListeningForEvents;

        @NonNull
        private final Phone mPhone;

        @NonNull
        private SignalStrength mSignalStrength;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
        public enum UsableState {
            HOME(2),
            ROAMING_ENABLED(1),
            NON_TERRESTRIAL(0),
            NOT_USABLE(-1);

            final int mScore;

            UsableState(int i) {
                this.mScore = i;
            }
        }

        private PhoneSignalStatus(@NonNull Phone phone) {
            this.mPhone = phone;
            this.mDataRegState = phone.getServiceState().getNetworkRegistrationInfo(2, 1).getRegistrationState();
            this.mDisplayInfo = phone.getDisplayInfoController().getTelephonyDisplayInfo();
            this.mSignalStrength = phone.getSignalStrength();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int getRatSignalScore() {
            if (AutoDataSwitchController.isInService(this.mDataRegState)) {
                return this.mPhone.getDataNetworkController().getDataConfigManager().getAutoDataSwitchScore(this.mDisplayInfo, this.mSignalStrength);
            }
            return 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public UsableState getUsableState() {
            ServiceState serviceState = this.mPhone.getServiceState();
            boolean z = AutoDataSwitchController.sFeatureFlags.carrierEnabledSatelliteFlag() && serviceState != null && serviceState.isUsingNonTerrestrialNetwork();
            int i = this.mDataRegState;
            if (i == 1) {
                if (z) {
                    return UsableState.NON_TERRESTRIAL;
                }
                return UsableState.HOME;
            }
            if (i == 5) {
                if (!this.mPhone.getDataRoamingEnabled()) {
                    return UsableState.NOT_USABLE;
                }
                if (z) {
                    return UsableState.NON_TERRESTRIAL;
                }
                return UsableState.ROAMING_ENABLED;
            }
            return UsableState.NOT_USABLE;
        }

        public String toString() {
            return "{phone " + this.mPhone.getPhoneId() + " score=" + getRatSignalScore() + " dataRegState=" + NetworkRegistrationInfo.registrationStateToString(this.mDataRegState) + " " + getUsableState() + " " + this.mDisplayInfo + " signalStrength=" + this.mSignalStrength.getLevel() + " listeningForEvents=" + this.mListeningForEvents + "}";
        }
    }

    public AutoDataSwitchController(@NonNull Context context, @NonNull Looper looper, @NonNull PhoneSwitcher phoneSwitcher, @NonNull FeatureFlags featureFlags, @NonNull AutoDataSwitchControllerCallback autoDataSwitchControllerCallback) {
        super(looper);
        this.mLocalLog = new LocalLog(128);
        this.mDefaultNetworkIsOnNonCellular = false;
        this.mDisplayedNotification = false;
        this.mAutoDataSwitchAvailabilityStabilityTimeThreshold = -1L;
        this.mAutoDataSwitchPerformanceStabilityTimeThreshold = -1L;
        this.mScoreTolerance = -1;
        this.mRequirePingTestBeforeSwitch = true;
        this.mAllowNddsRoaming = true;
        this.mAutoSwitchValidationFailedCount = 0;
        this.mSelectedTargetPhoneId = -1;
        this.mContext = context;
        sFeatureFlags = featureFlags;
        this.mPhoneSwitcherCallback = autoDataSwitchControllerCallback;
        this.mAlarmManager = (AlarmManager) context.getSystemService(AlarmManager.class);
        this.mScheduledEventsToExtras = new HashMap();
        this.mEventsToAlarmListener = new HashMap();
        this.mSubscriptionManagerService = SubscriptionManagerService.getInstance();
        this.mPhoneSwitcher = phoneSwitcher;
        readDeviceResourceConfig();
        int length = PhoneFactory.getPhones().length;
        this.mPhonesSignalStatus = new PhoneSignalStatus[length];
        for (int i = 0; i < length; i++) {
            registerAllEventsForPhone(i);
        }
        this.mOplusPhoneSwitcher = (IOplusPhoneSwitcher) OplusTelephonyFactory.getInstance().getFeature(IOplusPhoneSwitcher.DEFAULT, context);
    }

    public synchronized void onMultiSimConfigChanged(int i) {
        try {
            int length = this.mPhonesSignalStatus.length;
            if (length == i) {
                return;
            }
            for (int i2 = i; i2 < length; i2++) {
                unregisterAllEventsForPhone(i2);
            }
            this.mPhonesSignalStatus = (PhoneSignalStatus[]) Arrays.copyOf(this.mPhonesSignalStatus, i);
            while (length < i) {
                registerAllEventsForPhone(length);
                length++;
            }
            logl("onMultiSimConfigChanged: " + Arrays.toString(this.mPhonesSignalStatus));
        } catch (Throwable th) {
            throw th;
        }
    }

    public void notifySubscriptionsMappingChanged() {
        sendEmptyMessage(6);
    }

    private void onSubscriptionsChanged() {
        IntStream stream = Arrays.stream(this.mSubscriptionManagerService.getActiveSubIdList(true));
        final SubscriptionManagerService subscriptionManagerService = this.mSubscriptionManagerService;
        Objects.requireNonNull(subscriptionManagerService);
        Set set = (Set) stream.map(new IntUnaryOperator() { // from class: com.android.internal.telephony.data.AutoDataSwitchController$$ExternalSyntheticLambda1
            @Override // java.util.function.IntUnaryOperator
            public final int applyAsInt(int i) {
                return SubscriptionManagerService.this.getPhoneId(i);
            }
        }).boxed().collect(Collectors.toSet());
        if (set.size() < 2) {
            set.clear();
        }
        boolean z = false;
        for (int i = 0; i < this.mPhonesSignalStatus.length; i++) {
            if (set.contains(Integer.valueOf(i)) && !this.mPhonesSignalStatus[i].mListeningForEvents) {
                registerAllEventsForPhone(i);
            } else {
                if (!set.contains(Integer.valueOf(i)) && this.mPhonesSignalStatus[i].mListeningForEvents) {
                    unregisterAllEventsForPhone(i);
                }
            }
            z = true;
        }
        if (z) {
            logl("onSubscriptionChanged: " + Arrays.toString(this.mPhonesSignalStatus));
        }
    }

    private void registerAllEventsForPhone(int i) {
        Phone phone = PhoneFactory.getPhone(i);
        if (phone != null && isActiveModemPhone(i)) {
            this.mPhonesSignalStatus[i] = new PhoneSignalStatus(phone);
            phone.getDisplayInfoController().registerForTelephonyDisplayInfoChanged(this, 2, Integer.valueOf(i));
            phone.getSignalStrengthController().registerForSignalStrengthChanged(this, 4, Integer.valueOf(i));
            phone.getServiceStateTracker().registerForServiceStateChanged(this, 1, Integer.valueOf(i));
            this.mPhonesSignalStatus[i].mListeningForEvents = true;
            return;
        }
        loge("Unexpected null phone " + i + " when register all events");
    }

    private void unregisterAllEventsForPhone(int i) {
        if (isActiveModemPhone(i)) {
            Phone phone = this.mPhonesSignalStatus[i].mPhone;
            phone.getDisplayInfoController().unregisterForTelephonyDisplayInfoChanged(this);
            phone.getSignalStrengthController().unregisterForSignalStrengthChanged(this);
            phone.getServiceStateTracker().unregisterForServiceStateChanged(this);
            this.mPhonesSignalStatus[i].mListeningForEvents = false;
            return;
        }
        loge("Unexpected out of bound phone " + i + " when unregister all events");
    }

    private void readDeviceResourceConfig() {
        DataConfigManager dataConfigManager = PhoneFactory.getDefaultPhone().getDataNetworkController().getDataConfigManager();
        this.mScoreTolerance = dataConfigManager.getAutoDataSwitchScoreTolerance();
        this.mRequirePingTestBeforeSwitch = dataConfigManager.isPingTestBeforeAutoDataSwitchRequired();
        this.mAllowNddsRoaming = dataConfigManager.doesAutoDataSwitchAllowRoaming();
        this.mAutoDataSwitchAvailabilityStabilityTimeThreshold = dataConfigManager.getAutoDataSwitchAvailabilityStabilityTimeThreshold();
        this.mAutoDataSwitchPerformanceStabilityTimeThreshold = dataConfigManager.getAutoDataSwitchPerformanceStabilityTimeThreshold();
        this.mAutoDataSwitchValidationMaxRetry = dataConfigManager.getAutoDataSwitchValidationMaxRetry();
    }

    @Override // android.os.Handler
    public void handleMessage(@NonNull Message message) {
        switch (message.what) {
            case 1:
                onServiceStateChanged(((Integer) ((AsyncResult) message.obj).userObj).intValue());
                return;
            case 2:
                onDisplayInfoChanged(((Integer) ((AsyncResult) message.obj).userObj).intValue());
                return;
            case 3:
                Object obj = this.mScheduledEventsToExtras.get(3);
                if (obj instanceof EvaluateEventExtra) {
                    this.mScheduledEventsToExtras.remove(3);
                    onEvaluateAutoDataSwitch(((EvaluateEventExtra) obj).evaluateReason);
                    return;
                }
                return;
            case 4:
                onSignalStrengthChanged(((Integer) ((AsyncResult) message.obj).userObj).intValue());
                return;
            case 5:
                Object obj2 = this.mScheduledEventsToExtras.get(5);
                if (obj2 instanceof StabilityEventExtra) {
                    StabilityEventExtra stabilityEventExtra = (StabilityEventExtra) obj2;
                    int i = stabilityEventExtra.targetPhoneId;
                    boolean z = stabilityEventExtra.needValidation;
                    StringBuilder sb = new StringBuilder();
                    sb.append("require validation on phone ");
                    sb.append(i);
                    sb.append(z ? PhoneConfigurationManager.SSSS : " no");
                    sb.append(" need to pass");
                    log(sb.toString());
                    this.mScheduledEventsToExtras.remove(5);
                    this.mPhoneSwitcherCallback.onRequireValidation(i, z);
                    return;
                }
                return;
            case 6:
                onSubscriptionsChanged();
                return;
            default:
                loge("Unexpected event " + message.what);
                return;
        }
    }

    private void onServiceStateChanged(int i) {
        Phone phone = PhoneFactory.getPhone(i);
        if (phone != null && isActiveModemPhone(i)) {
            int i2 = this.mPhonesSignalStatus[i].mDataRegState;
            int registrationState = phone.getServiceState().getNetworkRegistrationInfo(2, 1).getRegistrationState();
            if (registrationState != i2) {
                this.mPhonesSignalStatus[i].mDataRegState = registrationState;
                if (isInService(i2) == isInService(registrationState) && isHomeService(i2) == isHomeService(registrationState)) {
                    return;
                }
                log("onServiceStateChanged: phone " + i + " " + NetworkRegistrationInfo.registrationStateToString(i2) + " -> " + NetworkRegistrationInfo.registrationStateToString(registrationState));
                evaluateAutoDataSwitch(1);
                return;
            }
            return;
        }
        loge("Unexpected null phone " + i + " upon its registration state changed");
    }

    private void onDisplayInfoChanged(int i) {
        Phone phone = PhoneFactory.getPhone(i);
        if (phone != null && isActiveModemPhone(i)) {
            TelephonyDisplayInfo telephonyDisplayInfo = phone.getDisplayInfoController().getTelephonyDisplayInfo();
            this.mPhonesSignalStatus[i].mDisplayInfo = telephonyDisplayInfo;
            if (getHigherScoreCandidatePhoneId() != this.mSelectedTargetPhoneId) {
                log("onDisplayInfoChanged: phone " + i + " " + telephonyDisplayInfo);
                evaluateAutoDataSwitch(2);
                return;
            }
            return;
        }
        loge("Unexpected null phone " + i + " upon its display info changed");
    }

    private void onSignalStrengthChanged(int i) {
        Phone phone = PhoneFactory.getPhone(i);
        if (phone != null && isActiveModemPhone(i)) {
            SignalStrength signalStrength = phone.getSignalStrength();
            SignalStrength signalStrength2 = this.mPhonesSignalStatus[i].mSignalStrength;
            if (signalStrength2.getLevel() != signalStrength.getLevel()) {
                this.mPhonesSignalStatus[i].mSignalStrength = signalStrength;
                if (getHigherScoreCandidatePhoneId() != this.mSelectedTargetPhoneId) {
                    log("onSignalStrengthChanged: phone " + i + " " + signalStrength2.getLevel() + "->" + signalStrength.getLevel());
                    evaluateAutoDataSwitch(3);
                    return;
                }
                return;
            }
            return;
        }
        loge("Unexpected null phone " + i + " upon its signal strength changed");
    }

    private int getHigherScoreCandidatePhoneId() {
        int preferredDataPhoneId = this.mPhoneSwitcher.getPreferredDataPhoneId();
        SubscriptionManagerService subscriptionManagerService = this.mSubscriptionManagerService;
        int phoneId = subscriptionManagerService.getPhoneId(subscriptionManagerService.getDefaultDataSubId());
        if (!isActiveModemPhone(preferredDataPhoneId) || !isActiveModemPhone(phoneId)) {
            return -1;
        }
        int ratSignalScore = this.mPhonesSignalStatus[preferredDataPhoneId].getRatSignalScore();
        int i = 0;
        while (true) {
            PhoneSignalStatus[] phoneSignalStatusArr = this.mPhonesSignalStatus;
            if (i >= phoneSignalStatusArr.length) {
                return -1;
            }
            if (i != preferredDataPhoneId) {
                int ratSignalScore2 = phoneSignalStatusArr[i].getRatSignalScore();
                if (ratSignalScore2 - ratSignalScore > this.mScoreTolerance || (ratSignalScore2 >= ratSignalScore && i == phoneId)) {
                    break;
                }
            }
            i++;
        }
        return i;
    }

    public void evaluateAutoDataSwitch(int i) {
        long j = i == 6 ? this.mAutoDataSwitchAvailabilityStabilityTimeThreshold << this.mAutoSwitchValidationFailedCount : 0L;
        if (this.mScheduledEventsToExtras.containsKey(3)) {
            return;
        }
        scheduleEventWithTimer(3, new EvaluateEventExtra(i), j);
    }

    private void onEvaluateAutoDataSwitch(int i) {
        boolean z;
        if (this.mAutoDataSwitchAvailabilityStabilityTimeThreshold < 0) {
            return;
        }
        int defaultDataSubId = this.mSubscriptionManagerService.getDefaultDataSubId();
        boolean z2 = true;
        if (this.mSubscriptionManagerService.getActiveSubIdList(true).length < 2) {
            return;
        }
        int phoneId = this.mSubscriptionManagerService.getPhoneId(defaultDataSubId);
        Phone phone = PhoneFactory.getPhone(phoneId);
        if (phone == null) {
            loge("onEvaluateAutoDataSwitch: cannot find the phone associated with default data subscription " + defaultDataSubId);
            return;
        }
        int preferredDataPhoneId = this.mPhoneSwitcher.getPreferredDataPhoneId();
        StringBuilder sb = new StringBuilder("onEvaluateAutoDataSwitch:");
        sb.append(" defaultPhoneId: ");
        sb.append(phoneId);
        sb.append(" preferredPhoneId: ");
        sb.append(preferredDataPhoneId);
        sb.append(", reason: ");
        sb.append(evaluationReasonToString(i));
        if (preferredDataPhoneId == phoneId) {
            StabilityEventExtra evaluateAnyCandidateToUse = evaluateAnyCandidateToUse(phoneId, sb);
            log(sb.toString());
            if (evaluateAnyCandidateToUse.targetPhoneId != -1) {
                this.mSelectedTargetPhoneId = evaluateAnyCandidateToUse.targetPhoneId;
                startStabilityCheck(evaluateAnyCandidateToUse.targetPhoneId, evaluateAnyCandidateToUse.isForPerformance, evaluateAnyCandidateToUse.needValidation);
                return;
            } else {
                cancelAnyPendingSwitch();
                return;
            }
        }
        Phone phone2 = PhoneFactory.getPhone(preferredDataPhoneId);
        if (phone2 == null || !isActiveModemPhone(preferredDataPhoneId)) {
            sb.append(" Unexpected null phone ");
            sb.append(preferredDataPhoneId);
            sb.append(" as the current active data phone");
            loge(sb.toString());
            return;
        }
        if (this.mOplusPhoneSwitcher.ignoreCheckingAutoSwitchBack()) {
            log("ignoreCheckingAutoSwitchBack");
            return;
        }
        boolean z3 = false;
        if (sFeatureFlags.autoDataSwitchUsesDataEnabled()) {
            if (!phone.isUserDataEnabled()) {
                this.mPhoneSwitcherCallback.onRequireImmediatelySwitchToPhone(KeepaliveStatus.INVALID_HANDLE, 5);
                sb.append(", immediately back to default as user turns off default");
                log(sb.toString());
                return;
            } else {
                DataEvaluation internetEvaluation = phone2.getDataNetworkController().getInternetEvaluation(false);
                if (!internetEvaluation.isSubsetOf(DataEvaluation.DataDisallowedReason.NOT_IN_SERVICE)) {
                    this.mPhoneSwitcherCallback.onRequireImmediatelySwitchToPhone(KeepaliveStatus.INVALID_HANDLE, 5);
                    sb.append(", immediately back to default because backup ");
                    sb.append(internetEvaluation);
                    log(sb.toString());
                    return;
                }
            }
        } else if (!phone.isUserDataEnabled() || !phone2.isDataAllowed()) {
            this.mPhoneSwitcherCallback.onRequireImmediatelySwitchToPhone(KeepaliveStatus.INVALID_HANDLE, 5);
            sb.append(", immediately back to default as user turns off settings");
            log(sb.toString());
            return;
        }
        if (isNddsRoamingEnabled()) {
            if (this.mDefaultNetworkIsOnNonCellular) {
                sb.append(", back to default as default network");
                sb.append(" is active on nonCellular transport");
            } else {
                PhoneSignalStatus.UsableState usableState = this.mPhonesSignalStatus[phoneId].getUsableState();
                PhoneSignalStatus.UsableState usableState2 = this.mPhonesSignalStatus[preferredDataPhoneId].getUsableState();
                int i2 = usableState2.mScore;
                boolean z4 = i2 > PhoneSignalStatus.UsableState.NOT_USABLE.mScore;
                int i3 = usableState.mScore;
                if (i2 < i3) {
                    sb.append(", back to default phone ");
                    sb.append(preferredDataPhoneId);
                    sb.append(" : ");
                    sb.append(usableState);
                    sb.append(" , backup phone: ");
                    sb.append(usableState2);
                    if (z4 && this.mRequirePingTestBeforeSwitch) {
                        z = true;
                    }
                } else {
                    if (i3 == i2) {
                        sb.append(", default phone ");
                        sb.append(preferredDataPhoneId);
                        sb.append(" : ");
                        sb.append(usableState);
                        sb.append(" , backup phone: ");
                        sb.append(usableState2);
                        if (z4) {
                            if (isRatSignalStrengthBasedSwitchEnabled()) {
                                int ratSignalScore = this.mPhonesSignalStatus[phoneId].getRatSignalScore();
                                int ratSignalScore2 = this.mPhonesSignalStatus[preferredDataPhoneId].getRatSignalScore();
                                if (ratSignalScore >= ratSignalScore2) {
                                    sb.append(", back to default for higher or equal score ");
                                    sb.append(ratSignalScore);
                                    sb.append(" versus current ");
                                    sb.append(ratSignalScore2);
                                    z = this.mRequirePingTestBeforeSwitch;
                                    z3 = true;
                                }
                            } else {
                                sb.append(", back to default as it's usable. ");
                                z = this.mRequirePingTestBeforeSwitch;
                            }
                        } else {
                            sb.append(", back to default as both phones are unusable.");
                        }
                    }
                    z = true;
                    z2 = false;
                }
            }
            z = false;
        } else {
            if (this.mDefaultNetworkIsOnNonCellular) {
                sb.append(", back to default as default network");
                sb.append(" is active on nonCellular transport");
            } else if (!isHomeService(this.mPhonesSignalStatus[preferredDataPhoneId].mDataRegState)) {
                sb.append(", back to default as backup phone lost HOME registration");
            } else {
                if (isRatSignalStrengthBasedSwitchEnabled()) {
                    int ratSignalScore3 = this.mPhonesSignalStatus[phoneId].getRatSignalScore();
                    int ratSignalScore4 = this.mPhonesSignalStatus[preferredDataPhoneId].getRatSignalScore();
                    if (ratSignalScore3 >= ratSignalScore4) {
                        sb.append(", back to default as default has higher or equal score ");
                        sb.append(ratSignalScore3);
                        sb.append(" versus current ");
                        sb.append(ratSignalScore4);
                        z = this.mRequirePingTestBeforeSwitch;
                        z3 = true;
                    }
                } else if (isInService(this.mPhonesSignalStatus[phoneId].mDataRegState)) {
                    sb.append(", back to default as the default is back to service ");
                    z = this.mRequirePingTestBeforeSwitch;
                }
                z = true;
                z2 = false;
            }
            z = false;
        }
        if (z2) {
            log(sb.toString());
            this.mSelectedTargetPhoneId = phoneId;
            startStabilityCheck(KeepaliveStatus.INVALID_HANDLE, z3, z);
            return;
        }
        cancelAnyPendingSwitch();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0189 A[SYNTHETIC] */
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.android.internal.telephony.data.AutoDataSwitchController.StabilityEventExtra evaluateAnyCandidateToUse(int r13, @androidx.annotation.NonNull java.lang.StringBuilder r14) {
        /*
            Method dump skipped, instructions count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.data.AutoDataSwitchController.evaluateAnyCandidateToUse(int, java.lang.StringBuilder):com.android.internal.telephony.data.AutoDataSwitchController$StabilityEventExtra");
    }

    private boolean isRatSignalStrengthBasedSwitchEnabled() {
        return this.mScoreTolerance >= 0 && this.mAutoDataSwitchPerformanceStabilityTimeThreshold >= 0;
    }

    private boolean isNddsRoamingEnabled() {
        return sFeatureFlags.autoDataSwitchAllowRoaming() && this.mAllowNddsRoaming;
    }

    private void startStabilityCheck(int i, boolean z, boolean z2) {
        long j;
        boolean z3 = false;
        StabilityEventExtra stabilityEventExtra = (StabilityEventExtra) this.mScheduledEventsToExtras.getOrDefault(5, new StabilityEventExtra(-1, z3, z3));
        if (stabilityEventExtra.targetPhoneId == i && stabilityEventExtra.needValidation == z2 && stabilityEventExtra.isForPerformance == z) {
            j = -1;
        } else {
            stabilityEventExtra = new StabilityEventExtra(i, z, z2);
            if (z) {
                j = this.mAutoDataSwitchPerformanceStabilityTimeThreshold;
            } else {
                j = this.mAutoDataSwitchAvailabilityStabilityTimeThreshold;
            }
            scheduleEventWithTimer(5, stabilityEventExtra, j);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("startStabilityCheck: ");
        sb.append(j != -1 ? "scheduling " : "already scheduled ");
        sb.append(stabilityEventExtra);
        log(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$scheduleEventWithTimer$0(int i) {
        sendEmptyMessage(i);
    }

    private void scheduleEventWithTimer(final int i, @NonNull Object obj, long j) {
        this.mEventsToAlarmListener.putIfAbsent(Integer.valueOf(i), new AlarmManager.OnAlarmListener() { // from class: com.android.internal.telephony.data.AutoDataSwitchController$$ExternalSyntheticLambda0
            @Override // android.app.AlarmManager.OnAlarmListener
            public final void onAlarm() {
                AutoDataSwitchController.this.lambda$scheduleEventWithTimer$0(i);
            }
        });
        AlarmManager.OnAlarmListener onAlarmListener = this.mEventsToAlarmListener.get(Integer.valueOf(i));
        removeMessages(i);
        this.mAlarmManager.cancel(onAlarmListener);
        this.mScheduledEventsToExtras.put(Integer.valueOf(i), obj);
        if (j <= RETRY_LONG_DELAY_TIMER_THRESHOLD_MILLIS) {
            sendEmptyMessageDelayed(i, j);
        } else {
            this.mAlarmManager.setExact(3, SystemClock.elapsedRealtime() + j, "ADSC", onAlarmListener, this);
        }
    }

    @NonNull
    public static String evaluationReasonToString(int i) {
        switch (i) {
            case 1:
                return "REGISTRATION_STATE_CHANGED";
            case 2:
                return "DISPLAY_INFO_CHANGED";
            case 3:
                return "SIGNAL_STRENGTH_CHANGED";
            case 4:
                return "DEFAULT_NETWORK_CHANGED";
            case 5:
                return "DATA_SETTINGS_CHANGED";
            case 6:
                return "RETRY_VALIDATION";
            case 7:
                return "SIM_LOADED";
            case 8:
                return "VOICE_CALL_END";
            default:
                return "Unknown(" + i + ")";
        }
    }

    private boolean isActiveSubId(int i) {
        SubscriptionInfoInternal subscriptionInfoInternal = this.mSubscriptionManagerService.getSubscriptionInfoInternal(i);
        return subscriptionInfoInternal != null && subscriptionInfoInternal.isActive();
    }

    public void updateDefaultNetworkCapabilities(@Nullable NetworkCapabilities networkCapabilities) {
        if (networkCapabilities != null) {
            boolean z = !networkCapabilities.hasTransport(0);
            this.mDefaultNetworkIsOnNonCellular = z;
            if (z && isActiveSubId(this.mPhoneSwitcher.getAutoSelectedDataSubId())) {
                log("default network is active on non cellular, switch back to default");
                evaluateAutoDataSwitch(4);
                return;
            }
            return;
        }
        log("default network is lost, try to find another active sub to switch to");
        this.mDefaultNetworkIsOnNonCellular = false;
        evaluateAutoDataSwitch(4);
    }

    private void cancelAnyPendingSwitch() {
        this.mSelectedTargetPhoneId = -1;
        resetFailedCount();
        if (this.mScheduledEventsToExtras.containsKey(5)) {
            if (this.mEventsToAlarmListener.containsKey(5)) {
                this.mAlarmManager.cancel(this.mEventsToAlarmListener.get(5));
            } else {
                loge("cancelAnyPendingSwitch: EVENT_STABILITY_CHECK_PASSED listener is null");
            }
            removeMessages(5);
            this.mScheduledEventsToExtras.remove(5);
        }
        this.mPhoneSwitcherCallback.onRequireCancelAnyPendingAutoSwitchValidation();
    }

    public void displayAutoDataSwitchNotification(int i, boolean z) {
        NotificationManager notificationManager = (NotificationManager) this.mContext.getSystemService(NotificationManager.class);
        if (notificationManager == null) {
            return;
        }
        if (this.mDisplayedNotification) {
            notificationManager.cancel("auto_data_switch", 1);
            return;
        }
        if (z) {
            SubscriptionManagerService subscriptionManagerService = this.mSubscriptionManagerService;
            SubscriptionInfo subscriptionInfo = subscriptionManagerService.getSubscriptionInfo(subscriptionManagerService.getSubId(i));
            if (subscriptionInfo == null || subscriptionInfo.isOpportunistic()) {
                loge("displayAutoDataSwitchNotification: phoneId=" + i + " unexpected subInfo " + subscriptionInfo);
                return;
            }
            int subscriptionId = subscriptionInfo.getSubscriptionId();
            logl("displayAutoDataSwitchNotification: display for subId=" + subscriptionId);
            Intent intent = new Intent("android.settings.NETWORK_OPERATOR_SETTINGS");
            Bundle bundle = new Bundle();
            bundle.putString(":settings:fragment_args_key", "auto_data_switch");
            intent.putExtra("android.provider.extra.SUB_ID", subscriptionId);
            intent.putExtra(":settings:show_fragment_args", bundle);
            PendingIntent activity = PendingIntent.getActivity(this.mContext, subscriptionId, intent, 67108864);
            String string = this.mContext.getString(R.string.autofill_save_type_email_address, subscriptionInfo.getDisplayName());
            CharSequence text = this.mContext.getText(R.string.autofill_save_type_debit_card);
            notificationManager.notify("auto_data_switch", 1, new Notification.Builder(this.mContext).setContentTitle(string).setContentText(text).setSmallIcon(R.drawable.stat_sys_warning).setColor(this.mContext.getResources().getColor(R.color.system_notification_accent_color)).setChannelId(NotificationChannelController.CHANNEL_ID_MOBILE_DATA_STATUS).setContentIntent(activity).setStyle(new Notification.BigTextStyle().bigText(text)).build());
            this.mDisplayedNotification = true;
        }
    }

    public void resetFailedCount() {
        this.mAutoSwitchValidationFailedCount = 0;
    }

    public void evaluateRetryOnValidationFailed() {
        if (this.mAutoSwitchValidationFailedCount < this.mAutoDataSwitchValidationMaxRetry) {
            evaluateAutoDataSwitch(6);
            this.mAutoSwitchValidationFailedCount++;
            return;
        }
        logl("evaluateRetryOnValidationFailed: reached max auto switch retry count " + this.mAutoDataSwitchValidationMaxRetry);
        this.mAutoSwitchValidationFailedCount = 0;
    }

    private boolean isActiveModemPhone(int i) {
        return i >= 0 && i < this.mPhonesSignalStatus.length;
    }

    private void log(@NonNull String str) {
        Rlog.d("ADSC", str);
    }

    private void loge(@NonNull String str) {
        Rlog.e("ADSC", str);
    }

    private void logl(@NonNull String str) {
        log(str);
        this.mLocalLog.log(str);
    }

    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        AndroidUtilIndentingPrintWriter androidUtilIndentingPrintWriter = new AndroidUtilIndentingPrintWriter(printWriter, "  ");
        androidUtilIndentingPrintWriter.println("AutoDataSwitchController:");
        androidUtilIndentingPrintWriter.increaseIndent();
        androidUtilIndentingPrintWriter.println("mScoreTolerance=" + this.mScoreTolerance);
        androidUtilIndentingPrintWriter.println("mAutoDataSwitchValidationMaxRetry=" + this.mAutoDataSwitchValidationMaxRetry + " mAutoSwitchValidationFailedCount=" + this.mAutoSwitchValidationFailedCount);
        StringBuilder sb = new StringBuilder();
        sb.append("mRequirePingTestBeforeDataSwitch=");
        sb.append(this.mRequirePingTestBeforeSwitch);
        androidUtilIndentingPrintWriter.println(sb.toString());
        androidUtilIndentingPrintWriter.println("mAutoDataSwitchAvailabilityStabilityTimeThreshold=" + this.mAutoDataSwitchAvailabilityStabilityTimeThreshold);
        androidUtilIndentingPrintWriter.println("mSelectedTargetPhoneId=" + this.mSelectedTargetPhoneId);
        androidUtilIndentingPrintWriter.increaseIndent();
        for (PhoneSignalStatus phoneSignalStatus : this.mPhonesSignalStatus) {
            androidUtilIndentingPrintWriter.println(phoneSignalStatus);
        }
        androidUtilIndentingPrintWriter.decreaseIndent();
        this.mLocalLog.dump(fileDescriptor, androidUtilIndentingPrintWriter, strArr);
        androidUtilIndentingPrintWriter.decreaseIndent();
    }
}
