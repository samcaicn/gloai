package com.android.internal.telephony.metrics;

import android.R;
import androidx.annotation.NonNull;
import android.app.StatsManager;
import android.content.Context;
import android.telephony.SubscriptionManager;
import android.util.StatsEvent;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.Phone;
import com.android.internal.telephony.PhoneFactory;
import com.android.internal.telephony.TelephonyStatsLog;
import com.android.internal.telephony.emergency.EmergencyNumberTracker;
import com.android.internal.telephony.flags.FeatureFlags;
import com.android.internal.telephony.imsphone.ImsPhone;
import com.android.internal.telephony.nano.PersistAtomsProto;
import com.android.internal.telephony.uicc.UiccController;
import com.android.internal.telephony.uicc.UiccSlot;
import com.android.internal.telephony.util.TelephonyUtils;
import com.android.internal.util.ConcurrentUtils;
import com.android.telephony.Rlog;
import java.time.Duration;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.ToLongFunction;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class MetricsCollector implements StatsManager.StatsPullAtomCallback {
    private static final long CELL_SERVICE_DURATION_BUCKET_MILLIS;
    private static final long DURATION_BUCKET_MILLIS;
    private static final long MILLIS_PER_HOUR;
    private static final long MILLIS_PER_MINUTE;
    private static final long MILLIS_PER_SECOND;
    private static final long MIN_COOLDOWN_MILLIS;
    private static final String TAG = MetricsCollector.class.getSimpleName();
    private static final Random sRandom;
    private final AirplaneModeStats mAirplaneModeStats;
    private final DefaultNetworkMonitor mDefaultNetworkMonitor;
    private final DeviceStateHelper mDeviceStateHelper;
    private final Set<DataCallSessionStats> mOngoingDataCallStats;
    private final long mPowerCorrelatedMinCooldownMillis;
    private final StatsManager mStatsManager;
    private final PersistAtomsStorage mStorage;
    private final VonrHelper mVonrHelper;

    static {
        long millis = Duration.ofHours(1L).toMillis();
        MILLIS_PER_HOUR = millis;
        long millis2 = Duration.ofMinutes(1L).toMillis();
        MILLIS_PER_MINUTE = millis2;
        long millis3 = Duration.ofSeconds(1L).toMillis();
        MILLIS_PER_SECOND = millis3;
        MIN_COOLDOWN_MILLIS = millis * 23;
        DURATION_BUCKET_MILLIS = millis2 * 5;
        CELL_SERVICE_DURATION_BUCKET_MILLIS = TelephonyUtils.IS_DEBUGGABLE ? millis3 * 2 : millis2 * 5;
        sRandom = new Random();
    }

    public MetricsCollector(Context context, @NonNull FeatureFlags featureFlags) {
        this(context, new PersistAtomsStorage(context), new DeviceStateHelper(context), new VonrHelper(featureFlags), new DefaultNetworkMonitor(context, featureFlags), featureFlags);
    }

    @VisibleForTesting
    public MetricsCollector(Context context, PersistAtomsStorage persistAtomsStorage, DeviceStateHelper deviceStateHelper, VonrHelper vonrHelper, DefaultNetworkMonitor defaultNetworkMonitor, @NonNull FeatureFlags featureFlags) {
        this.mOngoingDataCallStats = ConcurrentHashMap.newKeySet();
        this.mStorage = persistAtomsStorage;
        this.mDeviceStateHelper = deviceStateHelper;
        StatsManager statsManager = (StatsManager) context.getSystemService("stats");
        this.mStatsManager = statsManager;
        this.mVonrHelper = vonrHelper;
        if (statsManager != null) {
            registerAtom(10091);
            registerAtom(10090);
            registerAtom(10078);
            registerAtom(10079);
            registerAtom(10077);
            registerAtom(10076);
            registerAtom(10086);
            registerAtom(10087);
            registerAtom(10088);
            registerAtom(10089);
            registerAtom(10094);
            registerAtom(10093);
            registerAtom(10153);
            registerAtom(10133);
            registerAtom(10134);
            registerAtom(10135);
            registerAtom(10136);
            registerAtom(10137);
            registerAtom(10138);
            registerAtom(10139);
            registerAtom(10154);
            registerAtom(10140);
            registerAtom(10141);
            registerAtom(10142);
            registerAtom(10143);
            registerAtom(10144);
            registerAtom(10145);
            registerAtom(10146);
            registerAtom(10162);
            registerAtom(10180);
            registerAtom(10182);
            registerAtom(10183);
            registerAtom(10184);
            registerAtom(10185);
            registerAtom(10186);
            registerAtom(10187);
            registerAtom(10207);
            registerAtom(10211);
            registerAtom(10212);
            registerAtom(10214);
            registerAtom(10215);
            registerAtom(10219);
            Rlog.d(TAG, "registered");
        } else {
            Rlog.e(TAG, "could not get StatsManager, atoms not registered");
        }
        this.mAirplaneModeStats = new AirplaneModeStats(context);
        this.mDefaultNetworkMonitor = new DefaultNetworkMonitor(context, featureFlags);
        this.mPowerCorrelatedMinCooldownMillis = TelephonyUtils.IS_DEBUGGABLE ? MILLIS_PER_MINUTE * 4 : context.getResources().getInteger(R.integer.config_valid_wappush_index);
    }

    public int onPullAtom(int i, List<StatsEvent> list) {
        if (i == 10093) {
            return pullImsRegistrationTermination(list);
        }
        if (i == 10094) {
            return pullImsRegistrationStats(list);
        }
        if (i == 10153) {
            return pullTelephonyNetworkRequestsV2(list);
        }
        if (i == 10154) {
            return pullDeviceTelephonyProperties(list);
        }
        if (i == 10162) {
            return pullOutgoingShortCodeSms(list);
        }
        if (i == 10180) {
            return pullEmergencyNumbersInfo(list);
        }
        if (i == 10207) {
            return pullDataNetworkValidation(list);
        }
        if (i == 10219) {
            return pullSatelliteAccessController(list);
        }
        if (i == 10211) {
            return pullCarrierRoamingSatelliteSession(list);
        }
        if (i == 10212) {
            return pullCarrierRoamingSatelliteControllerStats(list);
        }
        if (i == 10214) {
            return pullSatelliteEntitlement(list);
        }
        if (i != 10215) {
            switch (i) {
                case 10076:
                    return pullVoiceCallSessions(list);
                case 10077:
                    return pullVoiceCallRatUsages(list);
                case 10078:
                    return pullSimSlotState(list);
                case 10079:
                    return pullSupportedRadioAccessFamily(list);
                default:
                    switch (i) {
                        case 10086:
                            return pullIncomingSms(list);
                        case 10087:
                            return pullOutgoingSms(list);
                        case 10088:
                            return pullCarrierIdTableVersion(list);
                        case 10089:
                            return pullDataCallSession(list);
                        case 10090:
                            return pullCellularServiceState(list);
                        case 10091:
                            return pullCellularDataServiceSwitch(list);
                        default:
                            switch (i) {
                                case 10133:
                                    return pullImsRegistrationFeatureTagStats(list);
                                case 10134:
                                    return pullRcsClientProvisioningStats(list);
                                case 10135:
                                    return pullRcsAcsProvisioningStats(list);
                                case 10136:
                                    return pullSipDelegateStats(list);
                                case 10137:
                                    return pullSipTransportFeatureTagStats(list);
                                case 10138:
                                    return pullSipMessageResponse(list);
                                case 10139:
                                    return pullSipTransportSession(list);
                                case 10140:
                                    return pullImsDedicatedBearerListenerEvent(list);
                                case 10141:
                                    return pullImsDedicatedBearerEvent(list);
                                case 10142:
                                    return pullImsRegistrationServiceDescStats(list);
                                case 10143:
                                    return pullUceEventStats(list);
                                case 10144:
                                    return pullPresenceNotifyEvent(list);
                                case 10145:
                                    return pullGbaEvent(list);
                                case 10146:
                                    return pullPerSimStatus(list);
                                default:
                                    switch (i) {
                                        case 10182:
                                            return pullSatelliteController(list);
                                        case 10183:
                                            return pullSatelliteSession(list);
                                        case 10184:
                                            return pullSatelliteIncomingDatagram(list);
                                        case 10185:
                                            return pullSatelliteOutgoingDatagram(list);
                                        case 10186:
                                            return pullSatelliteProvision(list);
                                        case 10187:
                                            return pullSatelliteSosMessageRecommender(list);
                                        default:
                                            Rlog.e(TAG, String.format("unexpected atom ID %d", Integer.valueOf(i)));
                                            return 1;
                                    }
                            }
                    }
            }
        }
        return pullSatelliteConfigUpdater(list);
    }

    public PersistAtomsStorage getAtomsStorage() {
        return this.mStorage;
    }

    public DeviceStateHelper getDeviceStateHelper() {
        return this.mDeviceStateHelper;
    }

    public VonrHelper getVonrHelper() {
        return this.mVonrHelper;
    }

    public void flushAtomsStorage() {
        concludeAll();
        this.mStorage.flushAtoms();
    }

    public void clearAtomsStorage() {
        concludeAll();
        this.mStorage.clearAtoms();
    }

    public void registerOngoingDataCallStat(DataCallSessionStats dataCallSessionStats) {
        this.mOngoingDataCallStats.add(dataCallSessionStats);
    }

    public void unregisterOngoingDataCallStat(DataCallSessionStats dataCallSessionStats) {
        this.mOngoingDataCallStats.remove(dataCallSessionStats);
    }

    public DefaultNetworkMonitor getDefaultNetworkMonitor() {
        return this.mDefaultNetworkMonitor;
    }

    private void concludeDataCallSessionStats() {
        Iterator<DataCallSessionStats> it = this.mOngoingDataCallStats.iterator();
        while (it.hasNext()) {
            it.next().conclude();
        }
    }

    private void concludeImsStats() {
        for (Phone phone : getPhonesIfAny()) {
            ImsPhone imsPhone = (ImsPhone) phone.getImsPhone();
            if (imsPhone != null) {
                imsPhone.getImsStats().conclude();
            }
        }
    }

    private void concludeServiceStateStats() {
        for (Phone phone : getPhonesIfAny()) {
            phone.getServiceStateTracker().getServiceStateStats().conclude();
        }
    }

    private void concludeRcsStats() {
        RcsStats rcsStats = RcsStats.getInstance();
        if (rcsStats != null) {
            rcsStats.concludeSipTransportFeatureTagsStat();
            rcsStats.onFlushIncompleteRcsAcsProvisioningStats();
            rcsStats.onFlushIncompleteImsRegistrationServiceDescStats();
            rcsStats.onFlushIncompleteImsRegistrationFeatureTagStats();
        }
    }

    private void concludeAll() {
        concludeDataCallSessionStats();
        concludeImsStats();
        concludeServiceStateStats();
        concludeRcsStats();
    }

    private static int pullSimSlotState(List<StatsEvent> list) {
        try {
            SimSlotState currentState = SimSlotState.getCurrentState();
            list.add(TelephonyStatsLog.buildStatsEvent(10078, currentState.numActiveSlots, currentState.numActiveSims, currentState.numActiveEsims, currentState.numActiveEsimSlots, currentState.numActiveMepSlots));
            return 0;
        } catch (RuntimeException unused) {
            return 1;
        }
    }

    private static int pullSupportedRadioAccessFamily(List<StatsEvent> list) {
        if (getPhonesIfAny().length == 0) {
            return 1;
        }
        long j = 0;
        for (int i = 0; i < PhoneFactory.getPhones().length; i++) {
            j |= r0[i].getRadioAccessFamily();
        }
        list.add(TelephonyStatsLog.buildStatsEvent(10079, j));
        return 0;
    }

    private static int pullCarrierIdTableVersion(List<StatsEvent> list) {
        Phone[] phonesIfAny = getPhonesIfAny();
        if (phonesIfAny.length == 0) {
            return 1;
        }
        list.add(TelephonyStatsLog.buildStatsEvent(10088, phonesIfAny[0].getCarrierIdListVersion()));
        return 0;
    }

    private int pullVoiceCallRatUsages(final List<StatsEvent> list) {
        PersistAtomsProto.VoiceCallRatUsage[] voiceCallRatUsages = this.mStorage.getVoiceCallRatUsages(MIN_COOLDOWN_MILLIS);
        if (voiceCallRatUsages != null) {
            Arrays.stream(voiceCallRatUsages).sorted(Comparator.comparingLong(new ToLongFunction() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda27
                @Override // java.util.function.ToLongFunction
                public final long applyAsLong(Object obj) {
                    long lambda$pullVoiceCallRatUsages$0;
                    lambda$pullVoiceCallRatUsages$0 = MetricsCollector.lambda$pullVoiceCallRatUsages$0((PersistAtomsProto.VoiceCallRatUsage) obj);
                    return lambda$pullVoiceCallRatUsages$0;
                }
            })).filter(new Predicate() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda28
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    boolean lambda$pullVoiceCallRatUsages$1;
                    lambda$pullVoiceCallRatUsages$1 = MetricsCollector.lambda$pullVoiceCallRatUsages$1((PersistAtomsProto.VoiceCallRatUsage) obj);
                    return lambda$pullVoiceCallRatUsages$1;
                }
            }).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda29
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    MetricsCollector.lambda$pullVoiceCallRatUsages$2(list, (PersistAtomsProto.VoiceCallRatUsage) obj);
                }
            });
            Rlog.d(TAG, String.format("%d out of %d VOICE_CALL_RAT_USAGE pulled", Integer.valueOf(list.size()), Integer.valueOf(voiceCallRatUsages.length)));
            return 0;
        }
        Rlog.w(TAG, "VOICE_CALL_RAT_USAGE pull too frequent, skipping");
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ long lambda$pullVoiceCallRatUsages$0(PersistAtomsProto.VoiceCallRatUsage voiceCallRatUsage) {
        return (voiceCallRatUsage.carrierId << 32) | voiceCallRatUsage.rat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$pullVoiceCallRatUsages$1(PersistAtomsProto.VoiceCallRatUsage voiceCallRatUsage) {
        return voiceCallRatUsage.callCount >= 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$pullVoiceCallRatUsages$2(List list, PersistAtomsProto.VoiceCallRatUsage voiceCallRatUsage) {
        list.add(buildStatsEvent(voiceCallRatUsage));
    }

    private int pullVoiceCallSessions(final List<StatsEvent> list) {
        PersistAtomsProto.VoiceCallSession[] voiceCallSessions = this.mStorage.getVoiceCallSessions(MIN_COOLDOWN_MILLIS);
        if (voiceCallSessions != null) {
            Arrays.stream(voiceCallSessions).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda6
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    MetricsCollector.lambda$pullVoiceCallSessions$3(list, (PersistAtomsProto.VoiceCallSession) obj);
                }
            });
            return 0;
        }
        Rlog.w(TAG, "VOICE_CALL_SESSION pull too frequent, skipping");
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$pullVoiceCallSessions$3(List list, PersistAtomsProto.VoiceCallSession voiceCallSession) {
        list.add(buildStatsEvent(voiceCallSession));
    }

    private int pullIncomingSms(final List<StatsEvent> list) {
        PersistAtomsProto.IncomingSms[] incomingSms = this.mStorage.getIncomingSms(MIN_COOLDOWN_MILLIS);
        if (incomingSms != null) {
            Arrays.stream(incomingSms).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda15
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    MetricsCollector.lambda$pullIncomingSms$4(list, (PersistAtomsProto.IncomingSms) obj);
                }
            });
            return 0;
        }
        Rlog.w(TAG, "INCOMING_SMS pull too frequent, skipping");
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$pullIncomingSms$4(List list, PersistAtomsProto.IncomingSms incomingSms) {
        list.add(buildStatsEvent(incomingSms));
    }

    private int pullOutgoingSms(final List<StatsEvent> list) {
        PersistAtomsProto.OutgoingSms[] outgoingSms = this.mStorage.getOutgoingSms(MIN_COOLDOWN_MILLIS);
        if (outgoingSms != null) {
            Arrays.stream(outgoingSms).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda14
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    MetricsCollector.lambda$pullOutgoingSms$5(list, (PersistAtomsProto.OutgoingSms) obj);
                }
            });
            return 0;
        }
        Rlog.w(TAG, "OUTGOING_SMS pull too frequent, skipping");
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$pullOutgoingSms$5(List list, PersistAtomsProto.OutgoingSms outgoingSms) {
        list.add(buildStatsEvent(outgoingSms));
    }

    private int pullDataCallSession(final List<StatsEvent> list) {
        concludeDataCallSessionStats();
        PersistAtomsProto.DataCallSession[] dataCallSessions = this.mStorage.getDataCallSessions(this.mPowerCorrelatedMinCooldownMillis);
        if (dataCallSessions != null) {
            Arrays.stream(dataCallSessions).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda9
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    MetricsCollector.lambda$pullDataCallSession$6(list, (PersistAtomsProto.DataCallSession) obj);
                }
            });
            return 0;
        }
        Rlog.w(TAG, "DATA_CALL_SESSION pull too frequent, skipping");
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$pullDataCallSession$6(List list, PersistAtomsProto.DataCallSession dataCallSession) {
        list.add(buildStatsEvent(dataCallSession));
    }

    private int pullCellularDataServiceSwitch(final List<StatsEvent> list) {
        PersistAtomsProto.CellularDataServiceSwitch[] cellularDataServiceSwitches = this.mStorage.getCellularDataServiceSwitches(MIN_COOLDOWN_MILLIS);
        if (cellularDataServiceSwitches != null) {
            Arrays.stream(cellularDataServiceSwitches).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda33
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    MetricsCollector.lambda$pullCellularDataServiceSwitch$7(list, (PersistAtomsProto.CellularDataServiceSwitch) obj);
                }
            });
            return 0;
        }
        Rlog.w(TAG, "CELLULAR_DATA_SERVICE_SWITCH pull too frequent, skipping");
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$pullCellularDataServiceSwitch$7(List list, PersistAtomsProto.CellularDataServiceSwitch cellularDataServiceSwitch) {
        list.add(buildStatsEvent(cellularDataServiceSwitch));
    }

    private int pullCellularServiceState(final List<StatsEvent> list) {
        concludeServiceStateStats();
        PersistAtomsProto.CellularServiceState[] cellularServiceStates = this.mStorage.getCellularServiceStates(this.mPowerCorrelatedMinCooldownMillis);
        if (cellularServiceStates != null) {
            Arrays.stream(cellularServiceStates).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda20
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    MetricsCollector.lambda$pullCellularServiceState$8(list, (PersistAtomsProto.CellularServiceState) obj);
                }
            });
            return 0;
        }
        Rlog.w(TAG, "CELLULAR_SERVICE_STATE pull too frequent, skipping");
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$pullCellularServiceState$8(List list, PersistAtomsProto.CellularServiceState cellularServiceState) {
        list.add(buildStatsEvent(cellularServiceState));
    }

    private int pullImsRegistrationStats(final List<StatsEvent> list) {
        concludeImsStats();
        PersistAtomsProto.ImsRegistrationStats[] imsRegistrationStats = this.mStorage.getImsRegistrationStats(MIN_COOLDOWN_MILLIS);
        if (imsRegistrationStats != null) {
            Arrays.stream(imsRegistrationStats).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda34
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    MetricsCollector.lambda$pullImsRegistrationStats$9(list, (PersistAtomsProto.ImsRegistrationStats) obj);
                }
            });
            return 0;
        }
        Rlog.w(TAG, "IMS_REGISTRATION_STATS pull too frequent, skipping");
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$pullImsRegistrationStats$9(List list, PersistAtomsProto.ImsRegistrationStats imsRegistrationStats) {
        list.add(buildStatsEvent(imsRegistrationStats));
    }

    private int pullImsRegistrationTermination(final List<StatsEvent> list) {
        PersistAtomsProto.ImsRegistrationTermination[] imsRegistrationTerminations = this.mStorage.getImsRegistrationTerminations(this.mPowerCorrelatedMinCooldownMillis);
        if (imsRegistrationTerminations != null) {
            Arrays.stream(imsRegistrationTerminations).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda4
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    MetricsCollector.lambda$pullImsRegistrationTermination$10(list, (PersistAtomsProto.ImsRegistrationTermination) obj);
                }
            });
            return 0;
        }
        Rlog.w(TAG, "IMS_REGISTRATION_TERMINATION pull too frequent, skipping");
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$pullImsRegistrationTermination$10(List list, PersistAtomsProto.ImsRegistrationTermination imsRegistrationTermination) {
        list.add(buildStatsEvent(imsRegistrationTermination));
    }

    private int pullTelephonyNetworkRequestsV2(final List<StatsEvent> list) {
        PersistAtomsProto.NetworkRequestsV2[] networkRequestsV2 = this.mStorage.getNetworkRequestsV2(MIN_COOLDOWN_MILLIS);
        if (networkRequestsV2 != null) {
            Arrays.stream(networkRequestsV2).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda32
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    MetricsCollector.lambda$pullTelephonyNetworkRequestsV2$11(list, (PersistAtomsProto.NetworkRequestsV2) obj);
                }
            });
            return 0;
        }
        Rlog.w(TAG, "TELEPHONY_NETWORK_REQUESTS_V2 pull too frequent, skipping");
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$pullTelephonyNetworkRequestsV2$11(List list, PersistAtomsProto.NetworkRequestsV2 networkRequestsV2) {
        list.add(buildStatsEvent(networkRequestsV2));
    }

    private int pullDeviceTelephonyProperties(List<StatsEvent> list) {
        Phone[] phonesIfAny = getPhonesIfAny();
        if (phonesIfAny.length == 0) {
            return 1;
        }
        list.add(TelephonyStatsLog.buildStatsEvent(10154, true, Arrays.stream(phonesIfAny).anyMatch(new Predicate() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda10
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$pullDeviceTelephonyProperties$12;
                lambda$pullDeviceTelephonyProperties$12 = MetricsCollector.lambda$pullDeviceTelephonyProperties$12((Phone) obj);
                return lambda$pullDeviceTelephonyProperties$12;
            }
        }), this.mStorage.getAutoDataSwitchToggleCount(), Arrays.stream(phonesIfAny).anyMatch(new Predicate() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda11
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((Phone) obj).isManagedProfile();
            }
        }), (int) Arrays.stream(UiccController.getInstance().getUiccSlots()).filter(new Predicate() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda12
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((UiccSlot) obj).isMultipleEnabledProfileSupported();
            }
        }).count()));
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$pullDeviceTelephonyProperties$12(Phone phone) {
        return phone.getSubId() != SubscriptionManager.getDefaultDataSubscriptionId() && phone.getDataSettingsManager().isMobileDataPolicyEnabled(3);
    }

    private int pullImsRegistrationFeatureTagStats(final List<StatsEvent> list) {
        RcsStats.getInstance().onFlushIncompleteImsRegistrationFeatureTagStats();
        PersistAtomsProto.ImsRegistrationFeatureTagStats[] imsRegistrationFeatureTagStats = this.mStorage.getImsRegistrationFeatureTagStats(MIN_COOLDOWN_MILLIS);
        if (imsRegistrationFeatureTagStats != null) {
            Arrays.stream(imsRegistrationFeatureTagStats).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda24
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    MetricsCollector.lambda$pullImsRegistrationFeatureTagStats$13(list, (PersistAtomsProto.ImsRegistrationFeatureTagStats) obj);
                }
            });
            return 0;
        }
        Rlog.w(TAG, "IMS_REGISTRATION_FEATURE_TAG_STATS pull too frequent, skipping");
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$pullImsRegistrationFeatureTagStats$13(List list, PersistAtomsProto.ImsRegistrationFeatureTagStats imsRegistrationFeatureTagStats) {
        list.add(buildStatsEvent(imsRegistrationFeatureTagStats));
    }

    private int pullRcsClientProvisioningStats(final List<StatsEvent> list) {
        PersistAtomsProto.RcsClientProvisioningStats[] rcsClientProvisioningStats = this.mStorage.getRcsClientProvisioningStats(MIN_COOLDOWN_MILLIS);
        if (rcsClientProvisioningStats != null) {
            Arrays.stream(rcsClientProvisioningStats).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda8
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    MetricsCollector.lambda$pullRcsClientProvisioningStats$14(list, (PersistAtomsProto.RcsClientProvisioningStats) obj);
                }
            });
            return 0;
        }
        Rlog.w(TAG, "RCS_CLIENT_PROVISIONING_STATS pull too frequent, skipping");
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$pullRcsClientProvisioningStats$14(List list, PersistAtomsProto.RcsClientProvisioningStats rcsClientProvisioningStats) {
        list.add(buildStatsEvent(rcsClientProvisioningStats));
    }

    private int pullRcsAcsProvisioningStats(final List<StatsEvent> list) {
        RcsStats.getInstance().onFlushIncompleteRcsAcsProvisioningStats();
        PersistAtomsProto.RcsAcsProvisioningStats[] rcsAcsProvisioningStats = this.mStorage.getRcsAcsProvisioningStats(MIN_COOLDOWN_MILLIS);
        if (rcsAcsProvisioningStats != null) {
            Arrays.stream(rcsAcsProvisioningStats).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda16
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    MetricsCollector.lambda$pullRcsAcsProvisioningStats$15(list, (PersistAtomsProto.RcsAcsProvisioningStats) obj);
                }
            });
            return 0;
        }
        Rlog.w(TAG, "RCS_ACS_PROVISIONING_STATS pull too frequent, skipping");
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$pullRcsAcsProvisioningStats$15(List list, PersistAtomsProto.RcsAcsProvisioningStats rcsAcsProvisioningStats) {
        list.add(buildStatsEvent(rcsAcsProvisioningStats));
    }

    private int pullSipDelegateStats(final List<StatsEvent> list) {
        PersistAtomsProto.SipDelegateStats[] sipDelegateStats = this.mStorage.getSipDelegateStats(MIN_COOLDOWN_MILLIS);
        if (sipDelegateStats != null) {
            Arrays.stream(sipDelegateStats).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda31
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    MetricsCollector.lambda$pullSipDelegateStats$16(list, (PersistAtomsProto.SipDelegateStats) obj);
                }
            });
            return 0;
        }
        Rlog.w(TAG, "SIP_DELEGATE_STATS pull too frequent, skipping");
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$pullSipDelegateStats$16(List list, PersistAtomsProto.SipDelegateStats sipDelegateStats) {
        list.add(buildStatsEvent(sipDelegateStats));
    }

    private int pullSipTransportFeatureTagStats(final List<StatsEvent> list) {
        RcsStats.getInstance().concludeSipTransportFeatureTagsStat();
        PersistAtomsProto.SipTransportFeatureTagStats[] sipTransportFeatureTagStats = this.mStorage.getSipTransportFeatureTagStats(MIN_COOLDOWN_MILLIS);
        if (sipTransportFeatureTagStats != null) {
            Arrays.stream(sipTransportFeatureTagStats).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda37
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    MetricsCollector.lambda$pullSipTransportFeatureTagStats$17(list, (PersistAtomsProto.SipTransportFeatureTagStats) obj);
                }
            });
            return 0;
        }
        Rlog.w(TAG, "SIP_DELEGATE_STATS pull too frequent, skipping");
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$pullSipTransportFeatureTagStats$17(List list, PersistAtomsProto.SipTransportFeatureTagStats sipTransportFeatureTagStats) {
        list.add(buildStatsEvent(sipTransportFeatureTagStats));
    }

    private int pullSipMessageResponse(final List<StatsEvent> list) {
        PersistAtomsProto.SipMessageResponse[] sipMessageResponse = this.mStorage.getSipMessageResponse(MIN_COOLDOWN_MILLIS);
        if (sipMessageResponse != null) {
            Arrays.stream(sipMessageResponse).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda18
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    MetricsCollector.lambda$pullSipMessageResponse$18(list, (PersistAtomsProto.SipMessageResponse) obj);
                }
            });
            return 0;
        }
        Rlog.w(TAG, "RCS_SIP_MESSAGE_RESPONSE pull too frequent, skipping");
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$pullSipMessageResponse$18(List list, PersistAtomsProto.SipMessageResponse sipMessageResponse) {
        list.add(buildStatsEvent(sipMessageResponse));
    }

    private int pullSipTransportSession(final List<StatsEvent> list) {
        PersistAtomsProto.SipTransportSession[] sipTransportSession = this.mStorage.getSipTransportSession(MIN_COOLDOWN_MILLIS);
        if (sipTransportSession != null) {
            Arrays.stream(sipTransportSession).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda7
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    MetricsCollector.lambda$pullSipTransportSession$19(list, (PersistAtomsProto.SipTransportSession) obj);
                }
            });
            return 0;
        }
        Rlog.w(TAG, "RCS_SIP_TRANSPORT_SESSION pull too frequent, skipping");
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$pullSipTransportSession$19(List list, PersistAtomsProto.SipTransportSession sipTransportSession) {
        list.add(buildStatsEvent(sipTransportSession));
    }

    private int pullImsDedicatedBearerListenerEvent(final List<StatsEvent> list) {
        PersistAtomsProto.ImsDedicatedBearerListenerEvent[] imsDedicatedBearerListenerEvent = this.mStorage.getImsDedicatedBearerListenerEvent(MIN_COOLDOWN_MILLIS);
        if (imsDedicatedBearerListenerEvent != null) {
            Arrays.stream(imsDedicatedBearerListenerEvent).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda41
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    MetricsCollector.lambda$pullImsDedicatedBearerListenerEvent$20(list, (PersistAtomsProto.ImsDedicatedBearerListenerEvent) obj);
                }
            });
            return 0;
        }
        Rlog.w(TAG, "IMS_DEDICATED_BEARER_LISTENER_EVENT pull too frequent, skipping");
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$pullImsDedicatedBearerListenerEvent$20(List list, PersistAtomsProto.ImsDedicatedBearerListenerEvent imsDedicatedBearerListenerEvent) {
        list.add(buildStatsEvent(imsDedicatedBearerListenerEvent));
    }

    private int pullImsDedicatedBearerEvent(final List<StatsEvent> list) {
        PersistAtomsProto.ImsDedicatedBearerEvent[] imsDedicatedBearerEvent = this.mStorage.getImsDedicatedBearerEvent(MIN_COOLDOWN_MILLIS);
        if (imsDedicatedBearerEvent != null) {
            Arrays.stream(imsDedicatedBearerEvent).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda36
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    MetricsCollector.lambda$pullImsDedicatedBearerEvent$21(list, (PersistAtomsProto.ImsDedicatedBearerEvent) obj);
                }
            });
            return 0;
        }
        Rlog.w(TAG, "IMS_DEDICATED_BEARER_EVENT pull too frequent, skipping");
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$pullImsDedicatedBearerEvent$21(List list, PersistAtomsProto.ImsDedicatedBearerEvent imsDedicatedBearerEvent) {
        list.add(buildStatsEvent(imsDedicatedBearerEvent));
    }

    private int pullImsRegistrationServiceDescStats(final List<StatsEvent> list) {
        RcsStats.getInstance().onFlushIncompleteImsRegistrationServiceDescStats();
        PersistAtomsProto.ImsRegistrationServiceDescStats[] imsRegistrationServiceDescStats = this.mStorage.getImsRegistrationServiceDescStats(MIN_COOLDOWN_MILLIS);
        if (imsRegistrationServiceDescStats != null) {
            Arrays.stream(imsRegistrationServiceDescStats).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda22
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    MetricsCollector.lambda$pullImsRegistrationServiceDescStats$22(list, (PersistAtomsProto.ImsRegistrationServiceDescStats) obj);
                }
            });
            return 0;
        }
        Rlog.w(TAG, "IMS_REGISTRATION_SERVICE_DESC_STATS pull too frequent, skipping");
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$pullImsRegistrationServiceDescStats$22(List list, PersistAtomsProto.ImsRegistrationServiceDescStats imsRegistrationServiceDescStats) {
        list.add(buildStatsEvent(imsRegistrationServiceDescStats));
    }

    private int pullUceEventStats(final List<StatsEvent> list) {
        PersistAtomsProto.UceEventStats[] uceEventStats = this.mStorage.getUceEventStats(MIN_COOLDOWN_MILLIS);
        if (uceEventStats != null) {
            Arrays.stream(uceEventStats).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda1
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    MetricsCollector.lambda$pullUceEventStats$23(list, (PersistAtomsProto.UceEventStats) obj);
                }
            });
            return 0;
        }
        Rlog.w(TAG, "UCE_EVENT_STATS pull too frequent, skipping");
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$pullUceEventStats$23(List list, PersistAtomsProto.UceEventStats uceEventStats) {
        list.add(buildStatsEvent(uceEventStats));
    }

    private int pullPresenceNotifyEvent(final List<StatsEvent> list) {
        PersistAtomsProto.PresenceNotifyEvent[] presenceNotifyEvent = this.mStorage.getPresenceNotifyEvent(MIN_COOLDOWN_MILLIS);
        if (presenceNotifyEvent != null) {
            Arrays.stream(presenceNotifyEvent).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda30
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    MetricsCollector.lambda$pullPresenceNotifyEvent$24(list, (PersistAtomsProto.PresenceNotifyEvent) obj);
                }
            });
            return 0;
        }
        Rlog.w(TAG, "PRESENCE_NOTIFY_EVENT pull too frequent, skipping");
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$pullPresenceNotifyEvent$24(List list, PersistAtomsProto.PresenceNotifyEvent presenceNotifyEvent) {
        list.add(buildStatsEvent(presenceNotifyEvent));
    }

    private int pullGbaEvent(final List<StatsEvent> list) {
        PersistAtomsProto.GbaEvent[] gbaEvent = this.mStorage.getGbaEvent(MIN_COOLDOWN_MILLIS);
        if (gbaEvent != null) {
            Arrays.stream(gbaEvent).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda38
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    MetricsCollector.lambda$pullGbaEvent$25(list, (PersistAtomsProto.GbaEvent) obj);
                }
            });
            return 0;
        }
        Rlog.w(TAG, "GBA_EVENT pull too frequent, skipping");
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$pullGbaEvent$25(List list, PersistAtomsProto.GbaEvent gbaEvent) {
        list.add(buildStatsEvent(gbaEvent));
    }

    private int pullPerSimStatus(List<StatsEvent> list) {
        int i;
        Phone[] phonesIfAny = getPhonesIfAny();
        int length = phonesIfAny.length;
        int i2 = 1;
        int i3 = 0;
        while (i3 < length) {
            Phone phone = phonesIfAny[i3];
            PerSimStatus currentState = PerSimStatus.getCurrentState(phone);
            if (currentState == null) {
                i = i3;
            } else {
                i = i3;
                list.add(TelephonyStatsLog.buildStatsEvent(10146, phone.getPhoneId(), currentState.carrierId, currentState.phoneNumberSourceUicc, currentState.phoneNumberSourceCarrier, currentState.phoneNumberSourceIms, currentState.advancedCallingSettingEnabled, currentState.voWiFiSettingEnabled, currentState.voWiFiModeSetting, currentState.voWiFiRoamingModeSetting, currentState.vtSettingEnabled, currentState.dataRoamingEnabled, currentState.preferredNetworkType, currentState.disabled2g, currentState.pin1Enabled, currentState.minimumVoltageClass, currentState.userModifiedApnTypes, currentState.unmeteredNetworks, currentState.vonrEnabled, currentState.crossSimCallingEnabled));
                i2 = 0;
            }
            i3 = i + 1;
        }
        return i2;
    }

    private int pullOutgoingShortCodeSms(final List<StatsEvent> list) {
        PersistAtomsProto.OutgoingShortCodeSms[] outgoingShortCodeSms = this.mStorage.getOutgoingShortCodeSms(MIN_COOLDOWN_MILLIS);
        if (outgoingShortCodeSms != null) {
            Arrays.stream(outgoingShortCodeSms).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda35
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    MetricsCollector.lambda$pullOutgoingShortCodeSms$26(list, (PersistAtomsProto.OutgoingShortCodeSms) obj);
                }
            });
            return 0;
        }
        Rlog.w(TAG, "OUTGOING_SHORT_CODE_SMS pull too frequent, skipping");
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$pullOutgoingShortCodeSms$26(List list, PersistAtomsProto.OutgoingShortCodeSms outgoingShortCodeSms) {
        list.add(buildStatsEvent(outgoingShortCodeSms));
    }

    private int pullEmergencyNumbersInfo(final List<StatsEvent> list) {
        EmergencyNumberTracker emergencyNumberTracker;
        int i = 0;
        for (Phone phone : getPhonesIfAny()) {
            if (phone != null && (emergencyNumberTracker = phone.getEmergencyNumberTracker()) != null) {
                Arrays.stream(emergencyNumberTracker.getEmergencyNumbersProtoArray()).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda39
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        MetricsCollector.lambda$pullEmergencyNumbersInfo$27(list, (PersistAtomsProto.EmergencyNumbersInfo) obj);
                    }
                });
                i = 1;
            }
        }
        return i ^ 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$pullEmergencyNumbersInfo$27(List list, PersistAtomsProto.EmergencyNumbersInfo emergencyNumbersInfo) {
        list.add(buildStatsEvent(emergencyNumbersInfo));
    }

    private int pullSatelliteController(final List<StatsEvent> list) {
        PersistAtomsProto.SatelliteController[] satelliteControllerStats = this.mStorage.getSatelliteControllerStats(MIN_COOLDOWN_MILLIS);
        if (satelliteControllerStats != null) {
            Arrays.stream(satelliteControllerStats).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda5
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    MetricsCollector.lambda$pullSatelliteController$28(list, (PersistAtomsProto.SatelliteController) obj);
                }
            });
            return 0;
        }
        Rlog.w(TAG, "SATELLITE_CONTROLLER pull too frequent, skipping");
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$pullSatelliteController$28(List list, PersistAtomsProto.SatelliteController satelliteController) {
        list.add(buildStatsEvent(satelliteController));
    }

    private int pullSatelliteSession(final List<StatsEvent> list) {
        PersistAtomsProto.SatelliteSession[] satelliteSessionStats = this.mStorage.getSatelliteSessionStats(MIN_COOLDOWN_MILLIS);
        if (satelliteSessionStats != null) {
            Arrays.stream(satelliteSessionStats).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda40
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    MetricsCollector.lambda$pullSatelliteSession$29(list, (PersistAtomsProto.SatelliteSession) obj);
                }
            });
            return 0;
        }
        Rlog.w(TAG, "SATELLITE_SESSION pull too frequent, skipping");
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$pullSatelliteSession$29(List list, PersistAtomsProto.SatelliteSession satelliteSession) {
        list.add(buildStatsEvent(satelliteSession));
    }

    private int pullSatelliteIncomingDatagram(final List<StatsEvent> list) {
        PersistAtomsProto.SatelliteIncomingDatagram[] satelliteIncomingDatagramStats = this.mStorage.getSatelliteIncomingDatagramStats(MIN_COOLDOWN_MILLIS);
        if (satelliteIncomingDatagramStats != null) {
            Arrays.stream(satelliteIncomingDatagramStats).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda3
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    MetricsCollector.lambda$pullSatelliteIncomingDatagram$30(list, (PersistAtomsProto.SatelliteIncomingDatagram) obj);
                }
            });
            return 0;
        }
        Rlog.w(TAG, "SATELLITE_INCOMING_DATAGRAM pull too frequent, skipping");
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$pullSatelliteIncomingDatagram$30(List list, PersistAtomsProto.SatelliteIncomingDatagram satelliteIncomingDatagram) {
        list.add(buildStatsEvent(satelliteIncomingDatagram));
    }

    private int pullSatelliteOutgoingDatagram(final List<StatsEvent> list) {
        PersistAtomsProto.SatelliteOutgoingDatagram[] satelliteOutgoingDatagramStats = this.mStorage.getSatelliteOutgoingDatagramStats(MIN_COOLDOWN_MILLIS);
        if (satelliteOutgoingDatagramStats != null) {
            Arrays.stream(satelliteOutgoingDatagramStats).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda19
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    MetricsCollector.lambda$pullSatelliteOutgoingDatagram$31(list, (PersistAtomsProto.SatelliteOutgoingDatagram) obj);
                }
            });
            return 0;
        }
        Rlog.w(TAG, "SATELLITE_OUTGOING_DATAGRAM pull too frequent, skipping");
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$pullSatelliteOutgoingDatagram$31(List list, PersistAtomsProto.SatelliteOutgoingDatagram satelliteOutgoingDatagram) {
        list.add(buildStatsEvent(satelliteOutgoingDatagram));
    }

    private int pullSatelliteProvision(final List<StatsEvent> list) {
        PersistAtomsProto.SatelliteProvision[] satelliteProvisionStats = this.mStorage.getSatelliteProvisionStats(MIN_COOLDOWN_MILLIS);
        if (satelliteProvisionStats != null) {
            Arrays.stream(satelliteProvisionStats).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda13
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    MetricsCollector.lambda$pullSatelliteProvision$32(list, (PersistAtomsProto.SatelliteProvision) obj);
                }
            });
            return 0;
        }
        Rlog.w(TAG, "SATELLITE_PROVISION pull too frequent, skipping");
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$pullSatelliteProvision$32(List list, PersistAtomsProto.SatelliteProvision satelliteProvision) {
        list.add(buildStatsEvent(satelliteProvision));
    }

    private int pullSatelliteSosMessageRecommender(final List<StatsEvent> list) {
        PersistAtomsProto.SatelliteSosMessageRecommender[] satelliteSosMessageRecommenderStats = this.mStorage.getSatelliteSosMessageRecommenderStats(MIN_COOLDOWN_MILLIS);
        if (satelliteSosMessageRecommenderStats != null) {
            Arrays.stream(satelliteSosMessageRecommenderStats).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda25
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    MetricsCollector.lambda$pullSatelliteSosMessageRecommender$33(list, (PersistAtomsProto.SatelliteSosMessageRecommender) obj);
                }
            });
            return 0;
        }
        Rlog.w(TAG, "SATELLITE_SOS_MESSAGE_RECOMMENDER pull too frequent, skipping");
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$pullSatelliteSosMessageRecommender$33(List list, PersistAtomsProto.SatelliteSosMessageRecommender satelliteSosMessageRecommender) {
        list.add(buildStatsEvent(satelliteSosMessageRecommender));
    }

    private int pullDataNetworkValidation(@NonNull final List<StatsEvent> list) {
        PersistAtomsProto.DataNetworkValidation[] dataNetworkValidation = this.mStorage.getDataNetworkValidation(this.mPowerCorrelatedMinCooldownMillis);
        if (dataNetworkValidation != null) {
            Arrays.stream(dataNetworkValidation).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda0
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    MetricsCollector.lambda$pullDataNetworkValidation$34(list, (PersistAtomsProto.DataNetworkValidation) obj);
                }
            });
            return 0;
        }
        Rlog.w(TAG, "DATA_NETWORK_VALIDATION pull too frequent, skipping");
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$pullDataNetworkValidation$34(List list, PersistAtomsProto.DataNetworkValidation dataNetworkValidation) {
        list.add(buildStatsEvent(dataNetworkValidation));
    }

    private int pullCarrierRoamingSatelliteSession(final List<StatsEvent> list) {
        PersistAtomsProto.CarrierRoamingSatelliteSession[] carrierRoamingSatelliteSessionStats = this.mStorage.getCarrierRoamingSatelliteSessionStats(MIN_COOLDOWN_MILLIS);
        if (carrierRoamingSatelliteSessionStats != null) {
            Arrays.stream(carrierRoamingSatelliteSessionStats).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda26
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    MetricsCollector.lambda$pullCarrierRoamingSatelliteSession$35(list, (PersistAtomsProto.CarrierRoamingSatelliteSession) obj);
                }
            });
            return 0;
        }
        Rlog.w(TAG, "CARRIER_ROAMING_SATELLITE_SESSION pull too frequent, skipping");
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$pullCarrierRoamingSatelliteSession$35(List list, PersistAtomsProto.CarrierRoamingSatelliteSession carrierRoamingSatelliteSession) {
        list.add(buildStatsEvent(carrierRoamingSatelliteSession));
    }

    private int pullCarrierRoamingSatelliteControllerStats(final List<StatsEvent> list) {
        PersistAtomsProto.CarrierRoamingSatelliteControllerStats[] carrierRoamingSatelliteControllerStats = this.mStorage.getCarrierRoamingSatelliteControllerStats(MIN_COOLDOWN_MILLIS);
        if (carrierRoamingSatelliteControllerStats != null) {
            Arrays.stream(carrierRoamingSatelliteControllerStats).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda21
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    MetricsCollector.lambda$pullCarrierRoamingSatelliteControllerStats$36(list, (PersistAtomsProto.CarrierRoamingSatelliteControllerStats) obj);
                }
            });
            return 0;
        }
        Rlog.w(TAG, "CARRIER_ROAMING_SATELLITE_CONTROLLER_STATS pull too frequent, skipping");
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$pullCarrierRoamingSatelliteControllerStats$36(List list, PersistAtomsProto.CarrierRoamingSatelliteControllerStats carrierRoamingSatelliteControllerStats) {
        list.add(buildStatsEvent(carrierRoamingSatelliteControllerStats));
    }

    private int pullSatelliteEntitlement(final List<StatsEvent> list) {
        PersistAtomsProto.SatelliteEntitlement[] satelliteEntitlementStats = this.mStorage.getSatelliteEntitlementStats(MIN_COOLDOWN_MILLIS);
        if (satelliteEntitlementStats != null) {
            Arrays.stream(satelliteEntitlementStats).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda2
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    MetricsCollector.lambda$pullSatelliteEntitlement$37(list, (PersistAtomsProto.SatelliteEntitlement) obj);
                }
            });
            return 0;
        }
        Rlog.w(TAG, "SATELLITE_ENTITLEMENT pull too frequent, skipping");
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$pullSatelliteEntitlement$37(List list, PersistAtomsProto.SatelliteEntitlement satelliteEntitlement) {
        list.add(buildStatsEvent(satelliteEntitlement));
    }

    private int pullSatelliteConfigUpdater(final List<StatsEvent> list) {
        PersistAtomsProto.SatelliteConfigUpdater[] satelliteConfigUpdaterStats = this.mStorage.getSatelliteConfigUpdaterStats(MIN_COOLDOWN_MILLIS);
        if (satelliteConfigUpdaterStats != null) {
            Arrays.stream(satelliteConfigUpdaterStats).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda23
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    MetricsCollector.lambda$pullSatelliteConfigUpdater$38(list, (PersistAtomsProto.SatelliteConfigUpdater) obj);
                }
            });
            return 0;
        }
        Rlog.w(TAG, "SATELLITE_CONFIG_UPDATER pull too frequent, skipping");
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$pullSatelliteConfigUpdater$38(List list, PersistAtomsProto.SatelliteConfigUpdater satelliteConfigUpdater) {
        list.add(buildStatsEvent(satelliteConfigUpdater));
    }

    private int pullSatelliteAccessController(final List<StatsEvent> list) {
        PersistAtomsProto.SatelliteAccessController[] satelliteAccessControllerStats = this.mStorage.getSatelliteAccessControllerStats(MIN_COOLDOWN_MILLIS);
        if (satelliteAccessControllerStats != null) {
            Arrays.stream(satelliteAccessControllerStats).forEach(new Consumer() { // from class: com.android.internal.telephony.metrics.MetricsCollector$$ExternalSyntheticLambda17
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    MetricsCollector.lambda$pullSatelliteAccessController$39(list, (PersistAtomsProto.SatelliteAccessController) obj);
                }
            });
            return 0;
        }
        Rlog.w(TAG, "SATELLITE_ACCESS_CONTROLLER pull too frequent, skipping");
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$pullSatelliteAccessController$39(List list, PersistAtomsProto.SatelliteAccessController satelliteAccessController) {
        list.add(buildStatsEvent(satelliteAccessController));
    }

    private void registerAtom(int i) {
        this.mStatsManager.setPullAtomCallback(i, (StatsManager.PullAtomMetadata) null, ConcurrentUtils.DIRECT_EXECUTOR, this);
    }

    private static StatsEvent buildStatsEvent(PersistAtomsProto.CellularDataServiceSwitch cellularDataServiceSwitch) {
        return TelephonyStatsLog.buildStatsEvent(10091, cellularDataServiceSwitch.ratFrom, cellularDataServiceSwitch.ratTo, cellularDataServiceSwitch.simSlotIndex, cellularDataServiceSwitch.isMultiSim, cellularDataServiceSwitch.carrierId, cellularDataServiceSwitch.switchCount);
    }

    private static StatsEvent buildStatsEvent(PersistAtomsProto.CellularServiceState cellularServiceState) {
        return TelephonyStatsLog.buildStatsEvent(10090, cellularServiceState.voiceRat, cellularServiceState.dataRat, cellularServiceState.voiceRoamingType, cellularServiceState.dataRoamingType, cellularServiceState.isEndc, cellularServiceState.simSlotIndex, cellularServiceState.isMultiSim, cellularServiceState.carrierId, roundAndConvertMillisToSeconds(cellularServiceState.totalTimeMillis, CELL_SERVICE_DURATION_BUCKET_MILLIS), cellularServiceState.isEmergencyOnly, cellularServiceState.isInternetPdnUp, cellularServiceState.foldState, cellularServiceState.overrideVoiceService, cellularServiceState.isDataEnabled, cellularServiceState.isIwlanCrossSim, cellularServiceState.isNtn);
    }

    private static StatsEvent buildStatsEvent(PersistAtomsProto.VoiceCallRatUsage voiceCallRatUsage) {
        return TelephonyStatsLog.buildStatsEvent(10077, voiceCallRatUsage.carrierId, voiceCallRatUsage.rat, roundAndConvertMillisToSeconds(voiceCallRatUsage.totalDurationMillis), voiceCallRatUsage.callCount);
    }

    private static StatsEvent buildStatsEvent(PersistAtomsProto.VoiceCallSession voiceCallSession) {
        return TelephonyStatsLog.buildStatsEvent(10076, voiceCallSession.bearerAtStart, voiceCallSession.bearerAtEnd, voiceCallSession.direction, 0, voiceCallSession.setupFailed, voiceCallSession.disconnectReasonCode, voiceCallSession.disconnectExtraCode, voiceCallSession.disconnectExtraMessage, voiceCallSession.ratAtStart, voiceCallSession.ratAtEnd, voiceCallSession.ratSwitchCount, voiceCallSession.codecBitmask, voiceCallSession.concurrentCallCountAtStart, voiceCallSession.concurrentCallCountAtEnd, voiceCallSession.simSlotIndex, voiceCallSession.isMultiSim, voiceCallSession.isEsim, voiceCallSession.carrierId, voiceCallSession.srvccCompleted, voiceCallSession.srvccFailureCount, voiceCallSession.srvccCancellationCount, voiceCallSession.rttEnabled, voiceCallSession.isEmergency, voiceCallSession.isRoaming, sRandom.nextInt(), voiceCallSession.signalStrengthAtEnd, voiceCallSession.bandAtEnd, voiceCallSession.setupDurationMillis, voiceCallSession.mainCodecQuality, voiceCallSession.videoEnabled, voiceCallSession.ratAtConnected, voiceCallSession.isMultiparty, voiceCallSession.callDuration, voiceCallSession.lastKnownRat, voiceCallSession.foldState, voiceCallSession.ratSwitchCountAfterConnected, voiceCallSession.handoverInProgress, voiceCallSession.isIwlanCrossSimAtStart, voiceCallSession.isIwlanCrossSimAtEnd, voiceCallSession.isIwlanCrossSimAtConnected, voiceCallSession.vonrEnabled, voiceCallSession.isNtn, voiceCallSession.supportsBusinessCallComposer, voiceCallSession.callComposerStatus);
    }

    private static StatsEvent buildStatsEvent(PersistAtomsProto.IncomingSms incomingSms) {
        return TelephonyStatsLog.buildStatsEvent(10086, incomingSms.smsFormat, incomingSms.smsTech, incomingSms.rat, incomingSms.smsType, incomingSms.totalParts, incomingSms.receivedParts, incomingSms.blocked, incomingSms.error, incomingSms.isRoaming, incomingSms.simSlotIndex, incomingSms.isMultiSim, incomingSms.isEsim, incomingSms.carrierId, incomingSms.messageId, incomingSms.count, incomingSms.isManagedProfile, incomingSms.isNtn, incomingSms.isEmergency);
    }

    private static StatsEvent buildStatsEvent(PersistAtomsProto.OutgoingSms outgoingSms) {
        return TelephonyStatsLog.buildStatsEvent(10087, outgoingSms.smsFormat, outgoingSms.smsTech, outgoingSms.rat, outgoingSms.sendResult, outgoingSms.errorCode, outgoingSms.isRoaming, outgoingSms.isFromDefaultApp, outgoingSms.simSlotIndex, outgoingSms.isMultiSim, outgoingSms.isEsim, outgoingSms.carrierId, outgoingSms.messageId, outgoingSms.retryId, outgoingSms.intervalMillis, outgoingSms.count, outgoingSms.sendErrorCode, outgoingSms.networkErrorCode, outgoingSms.isManagedProfile, outgoingSms.isEmergency, outgoingSms.isNtn);
    }

    private static StatsEvent buildStatsEvent(PersistAtomsProto.DataCallSession dataCallSession) {
        return TelephonyStatsLog.buildStatsEvent(10089, dataCallSession.dimension, dataCallSession.isMultiSim, dataCallSession.isEsim, 0, dataCallSession.apnTypeBitmask, dataCallSession.carrierId, dataCallSession.isRoaming, dataCallSession.ratAtEnd, dataCallSession.oosAtEnd, dataCallSession.ratSwitchCount, dataCallSession.isOpportunistic, dataCallSession.ipType, dataCallSession.setupFailed, dataCallSession.failureCause, dataCallSession.suggestedRetryMillis, dataCallSession.deactivateReason, roundAndConvertMillisToMinutes(dataCallSession.durationMinutes * MILLIS_PER_MINUTE), dataCallSession.ongoing, dataCallSession.bandAtEnd, dataCallSession.handoverFailureCauses, dataCallSession.handoverFailureRat, dataCallSession.isNonDds, dataCallSession.isIwlanCrossSim, dataCallSession.isNtn, dataCallSession.isSatelliteTransport, dataCallSession.isProvisioningProfile);
    }

    private static StatsEvent buildStatsEvent(PersistAtomsProto.ImsRegistrationStats imsRegistrationStats) {
        return TelephonyStatsLog.buildStatsEvent(10094, imsRegistrationStats.carrierId, imsRegistrationStats.simSlotIndex, imsRegistrationStats.rat, roundAndConvertMillisToSeconds(imsRegistrationStats.registeredMillis), roundAndConvertMillisToSeconds(imsRegistrationStats.voiceCapableMillis), roundAndConvertMillisToSeconds(imsRegistrationStats.voiceAvailableMillis), roundAndConvertMillisToSeconds(imsRegistrationStats.smsCapableMillis), roundAndConvertMillisToSeconds(imsRegistrationStats.smsAvailableMillis), roundAndConvertMillisToSeconds(imsRegistrationStats.videoCapableMillis), roundAndConvertMillisToSeconds(imsRegistrationStats.videoAvailableMillis), roundAndConvertMillisToSeconds(imsRegistrationStats.utCapableMillis), roundAndConvertMillisToSeconds(imsRegistrationStats.utAvailableMillis), roundAndConvertMillisToSeconds(imsRegistrationStats.registeringMillis), roundAndConvertMillisToSeconds(imsRegistrationStats.unregisteredMillis), imsRegistrationStats.isIwlanCrossSim, imsRegistrationStats.registeredTimes);
    }

    private static StatsEvent buildStatsEvent(PersistAtomsProto.ImsRegistrationTermination imsRegistrationTermination) {
        return TelephonyStatsLog.buildStatsEvent(10093, imsRegistrationTermination.carrierId, imsRegistrationTermination.isMultiSim, imsRegistrationTermination.ratAtEnd, imsRegistrationTermination.setupFailed, imsRegistrationTermination.reasonCode, imsRegistrationTermination.extraCode, imsRegistrationTermination.extraMessage, imsRegistrationTermination.count, imsRegistrationTermination.isIwlanCrossSim);
    }

    private static StatsEvent buildStatsEvent(PersistAtomsProto.NetworkRequestsV2 networkRequestsV2) {
        return TelephonyStatsLog.buildStatsEvent(10153, networkRequestsV2.carrierId, networkRequestsV2.capability, networkRequestsV2.requestCount);
    }

    private static StatsEvent buildStatsEvent(PersistAtomsProto.ImsRegistrationFeatureTagStats imsRegistrationFeatureTagStats) {
        return TelephonyStatsLog.buildStatsEvent(10133, imsRegistrationFeatureTagStats.carrierId, imsRegistrationFeatureTagStats.slotId, imsRegistrationFeatureTagStats.featureTagName, imsRegistrationFeatureTagStats.registrationTech, roundAndConvertMillisToSeconds(imsRegistrationFeatureTagStats.registeredMillis));
    }

    private static StatsEvent buildStatsEvent(PersistAtomsProto.RcsClientProvisioningStats rcsClientProvisioningStats) {
        return TelephonyStatsLog.buildStatsEvent(10134, rcsClientProvisioningStats.carrierId, rcsClientProvisioningStats.slotId, rcsClientProvisioningStats.event, rcsClientProvisioningStats.count);
    }

    private static StatsEvent buildStatsEvent(PersistAtomsProto.RcsAcsProvisioningStats rcsAcsProvisioningStats) {
        return TelephonyStatsLog.buildStatsEvent(10135, rcsAcsProvisioningStats.carrierId, rcsAcsProvisioningStats.slotId, rcsAcsProvisioningStats.responseCode, rcsAcsProvisioningStats.responseType, rcsAcsProvisioningStats.isSingleRegistrationEnabled, rcsAcsProvisioningStats.count, roundAndConvertMillisToSeconds(rcsAcsProvisioningStats.stateTimerMillis));
    }

    private static StatsEvent buildStatsEvent(PersistAtomsProto.SipDelegateStats sipDelegateStats) {
        return TelephonyStatsLog.buildStatsEvent(10136, sipDelegateStats.dimension, sipDelegateStats.carrierId, sipDelegateStats.slotId, roundAndConvertMillisToSeconds(sipDelegateStats.uptimeMillis), sipDelegateStats.destroyReason);
    }

    private static StatsEvent buildStatsEvent(PersistAtomsProto.SipTransportFeatureTagStats sipTransportFeatureTagStats) {
        return TelephonyStatsLog.buildStatsEvent(10137, sipTransportFeatureTagStats.carrierId, sipTransportFeatureTagStats.slotId, sipTransportFeatureTagStats.featureTagName, sipTransportFeatureTagStats.sipTransportDeniedReason, sipTransportFeatureTagStats.sipTransportDeregisteredReason, roundAndConvertMillisToSeconds(sipTransportFeatureTagStats.associatedMillis));
    }

    private static StatsEvent buildStatsEvent(PersistAtomsProto.SipMessageResponse sipMessageResponse) {
        return TelephonyStatsLog.buildStatsEvent(10138, sipMessageResponse.carrierId, sipMessageResponse.slotId, sipMessageResponse.sipMessageMethod, sipMessageResponse.sipMessageResponse, sipMessageResponse.sipMessageDirection, sipMessageResponse.messageError, sipMessageResponse.count);
    }

    private static StatsEvent buildStatsEvent(PersistAtomsProto.SipTransportSession sipTransportSession) {
        return TelephonyStatsLog.buildStatsEvent(10139, sipTransportSession.carrierId, sipTransportSession.slotId, sipTransportSession.sessionMethod, sipTransportSession.sipMessageDirection, sipTransportSession.sipResponse, sipTransportSession.sessionCount, sipTransportSession.endedGracefullyCount);
    }

    private static StatsEvent buildStatsEvent(PersistAtomsProto.ImsDedicatedBearerListenerEvent imsDedicatedBearerListenerEvent) {
        return TelephonyStatsLog.buildStatsEvent(10140, imsDedicatedBearerListenerEvent.carrierId, imsDedicatedBearerListenerEvent.slotId, imsDedicatedBearerListenerEvent.ratAtEnd, imsDedicatedBearerListenerEvent.qci, imsDedicatedBearerListenerEvent.dedicatedBearerEstablished, imsDedicatedBearerListenerEvent.eventCount);
    }

    private static StatsEvent buildStatsEvent(PersistAtomsProto.ImsDedicatedBearerEvent imsDedicatedBearerEvent) {
        return TelephonyStatsLog.buildStatsEvent(10141, imsDedicatedBearerEvent.carrierId, imsDedicatedBearerEvent.slotId, imsDedicatedBearerEvent.ratAtEnd, imsDedicatedBearerEvent.qci, imsDedicatedBearerEvent.bearerState, imsDedicatedBearerEvent.localConnectionInfoReceived, imsDedicatedBearerEvent.remoteConnectionInfoReceived, imsDedicatedBearerEvent.hasListeners, imsDedicatedBearerEvent.count);
    }

    private static StatsEvent buildStatsEvent(PersistAtomsProto.ImsRegistrationServiceDescStats imsRegistrationServiceDescStats) {
        return TelephonyStatsLog.buildStatsEvent(10142, imsRegistrationServiceDescStats.carrierId, imsRegistrationServiceDescStats.slotId, imsRegistrationServiceDescStats.serviceIdName, imsRegistrationServiceDescStats.serviceIdVersion, imsRegistrationServiceDescStats.registrationTech, roundAndConvertMillisToSeconds(imsRegistrationServiceDescStats.publishedMillis));
    }

    private static StatsEvent buildStatsEvent(PersistAtomsProto.UceEventStats uceEventStats) {
        return TelephonyStatsLog.buildStatsEvent(10143, uceEventStats.carrierId, uceEventStats.slotId, uceEventStats.type, uceEventStats.successful, uceEventStats.commandCode, uceEventStats.networkResponse, uceEventStats.count);
    }

    private static StatsEvent buildStatsEvent(PersistAtomsProto.PresenceNotifyEvent presenceNotifyEvent) {
        return TelephonyStatsLog.buildStatsEvent(10144, presenceNotifyEvent.carrierId, presenceNotifyEvent.slotId, presenceNotifyEvent.reason, presenceNotifyEvent.contentBodyReceived, presenceNotifyEvent.rcsCapsCount, presenceNotifyEvent.mmtelCapsCount, presenceNotifyEvent.noCapsCount, presenceNotifyEvent.count);
    }

    private static StatsEvent buildStatsEvent(PersistAtomsProto.GbaEvent gbaEvent) {
        return TelephonyStatsLog.buildStatsEvent(10145, gbaEvent.carrierId, gbaEvent.slotId, gbaEvent.successful, gbaEvent.failedReason, gbaEvent.count);
    }

    private static StatsEvent buildStatsEvent(PersistAtomsProto.OutgoingShortCodeSms outgoingShortCodeSms) {
        return TelephonyStatsLog.buildStatsEvent(10162, outgoingShortCodeSms.category, outgoingShortCodeSms.xmlVersion, outgoingShortCodeSms.shortCodeSmsCount);
    }

    private static StatsEvent buildStatsEvent(PersistAtomsProto.EmergencyNumbersInfo emergencyNumbersInfo) {
        return TelephonyStatsLog.buildStatsEvent(10180, emergencyNumbersInfo.isDbVersionIgnored, emergencyNumbersInfo.assetVersion, emergencyNumbersInfo.otaVersion, emergencyNumbersInfo.number, emergencyNumbersInfo.countryIso, emergencyNumbersInfo.mnc, emergencyNumbersInfo.route, emergencyNumbersInfo.urns, emergencyNumbersInfo.serviceCategories, emergencyNumbersInfo.sources);
    }

    private static StatsEvent buildStatsEvent(PersistAtomsProto.SatelliteController satelliteController) {
        return TelephonyStatsLog.buildStatsEvent(10182, satelliteController.countOfSatelliteServiceEnablementsSuccess, satelliteController.countOfSatelliteServiceEnablementsFail, satelliteController.countOfOutgoingDatagramSuccess, satelliteController.countOfOutgoingDatagramFail, satelliteController.countOfIncomingDatagramSuccess, satelliteController.countOfIncomingDatagramFail, satelliteController.countOfDatagramTypeSosSmsSuccess, satelliteController.countOfDatagramTypeSosSmsFail, satelliteController.countOfDatagramTypeLocationSharingSuccess, satelliteController.countOfDatagramTypeLocationSharingFail, satelliteController.countOfProvisionSuccess, satelliteController.countOfProvisionFail, satelliteController.countOfDeprovisionSuccess, satelliteController.countOfDeprovisionFail, satelliteController.totalServiceUptimeSec, satelliteController.totalBatteryConsumptionPercent, satelliteController.totalBatteryChargedTimeSec, satelliteController.countOfDemoModeSatelliteServiceEnablementsSuccess, satelliteController.countOfDemoModeSatelliteServiceEnablementsFail, satelliteController.countOfDemoModeOutgoingDatagramSuccess, satelliteController.countOfDemoModeOutgoingDatagramFail, satelliteController.countOfDemoModeIncomingDatagramSuccess, satelliteController.countOfDemoModeIncomingDatagramFail, satelliteController.countOfDatagramTypeKeepAliveSuccess, satelliteController.countOfDatagramTypeKeepAliveFail, satelliteController.countOfAllowedSatelliteAccess, satelliteController.countOfDisallowedSatelliteAccess, satelliteController.countOfSatelliteAccessCheckFail);
    }

    private static StatsEvent buildStatsEvent(PersistAtomsProto.SatelliteSession satelliteSession) {
        return TelephonyStatsLog.buildStatsEvent(10183, satelliteSession.satelliteServiceInitializationResult, satelliteSession.satelliteTechnology, satelliteSession.count, satelliteSession.satelliteServiceTerminationResult, satelliteSession.initializationProcessingTimeMillis, satelliteSession.terminationProcessingTimeMillis, satelliteSession.sessionDurationSeconds, satelliteSession.countOfOutgoingDatagramSuccess, satelliteSession.countOfOutgoingDatagramFailed, satelliteSession.countOfIncomingDatagramSuccess, satelliteSession.countOfIncomingDatagramFailed, satelliteSession.isDemoMode, satelliteSession.maxNtnSignalStrengthLevel);
    }

    private static StatsEvent buildStatsEvent(PersistAtomsProto.SatelliteIncomingDatagram satelliteIncomingDatagram) {
        return TelephonyStatsLog.buildStatsEvent(10184, satelliteIncomingDatagram.resultCode, satelliteIncomingDatagram.datagramSizeBytes, satelliteIncomingDatagram.datagramTransferTimeMillis, satelliteIncomingDatagram.isDemoMode);
    }

    private static StatsEvent buildStatsEvent(PersistAtomsProto.SatelliteOutgoingDatagram satelliteOutgoingDatagram) {
        return TelephonyStatsLog.buildStatsEvent(10185, satelliteOutgoingDatagram.datagramType, satelliteOutgoingDatagram.resultCode, satelliteOutgoingDatagram.datagramSizeBytes, satelliteOutgoingDatagram.datagramTransferTimeMillis, satelliteOutgoingDatagram.isDemoMode);
    }

    private static StatsEvent buildStatsEvent(PersistAtomsProto.SatelliteProvision satelliteProvision) {
        return TelephonyStatsLog.buildStatsEvent(10186, satelliteProvision.resultCode, satelliteProvision.provisioningTimeSec, satelliteProvision.isProvisionRequest, satelliteProvision.isCanceled);
    }

    private static StatsEvent buildStatsEvent(PersistAtomsProto.SatelliteSosMessageRecommender satelliteSosMessageRecommender) {
        return TelephonyStatsLog.buildStatsEvent(10187, satelliteSosMessageRecommender.isDisplaySosMessageSent, satelliteSosMessageRecommender.countOfTimerStarted, satelliteSosMessageRecommender.isImsRegistered, satelliteSosMessageRecommender.cellularServiceState, satelliteSosMessageRecommender.count, satelliteSosMessageRecommender.isMultiSim, satelliteSosMessageRecommender.recommendingHandoverType, satelliteSosMessageRecommender.isSatelliteAllowedInCurrentLocation);
    }

    private static StatsEvent buildStatsEvent(PersistAtomsProto.DataNetworkValidation dataNetworkValidation) {
        return TelephonyStatsLog.buildStatsEvent(10207, dataNetworkValidation.networkType, dataNetworkValidation.apnTypeBitmask, dataNetworkValidation.signalStrength, dataNetworkValidation.validationResult, dataNetworkValidation.elapsedTimeInMillis, dataNetworkValidation.handoverAttempted, dataNetworkValidation.networkValidationCount);
    }

    private static StatsEvent buildStatsEvent(PersistAtomsProto.CarrierRoamingSatelliteSession carrierRoamingSatelliteSession) {
        return TelephonyStatsLog.buildStatsEvent(10211, carrierRoamingSatelliteSession.carrierId, carrierRoamingSatelliteSession.isNtnRoamingInHomeCountry, carrierRoamingSatelliteSession.totalSatelliteModeTimeSec, carrierRoamingSatelliteSession.numberOfSatelliteConnections, carrierRoamingSatelliteSession.avgDurationOfSatelliteConnectionSec, carrierRoamingSatelliteSession.satelliteConnectionGapMinSec, carrierRoamingSatelliteSession.satelliteConnectionGapAvgSec, carrierRoamingSatelliteSession.satelliteConnectionGapMaxSec, carrierRoamingSatelliteSession.rsrpAvg, carrierRoamingSatelliteSession.rsrpMedian, carrierRoamingSatelliteSession.rssnrAvg, carrierRoamingSatelliteSession.rssnrMedian, carrierRoamingSatelliteSession.countOfIncomingSms, carrierRoamingSatelliteSession.countOfOutgoingSms, carrierRoamingSatelliteSession.countOfIncomingMms, carrierRoamingSatelliteSession.countOfOutgoingMms);
    }

    private static StatsEvent buildStatsEvent(PersistAtomsProto.CarrierRoamingSatelliteControllerStats carrierRoamingSatelliteControllerStats) {
        return TelephonyStatsLog.buildStatsEvent(10212, carrierRoamingSatelliteControllerStats.configDataSource, carrierRoamingSatelliteControllerStats.countOfEntitlementStatusQueryRequest, carrierRoamingSatelliteControllerStats.countOfSatelliteConfigUpdateRequest, carrierRoamingSatelliteControllerStats.countOfSatelliteNotificationDisplayed, carrierRoamingSatelliteControllerStats.satelliteSessionGapMinSec, carrierRoamingSatelliteControllerStats.satelliteSessionGapAvgSec, carrierRoamingSatelliteControllerStats.satelliteSessionGapMaxSec);
    }

    private static StatsEvent buildStatsEvent(PersistAtomsProto.SatelliteEntitlement satelliteEntitlement) {
        return TelephonyStatsLog.buildStatsEvent(10214, satelliteEntitlement.carrierId, satelliteEntitlement.result, satelliteEntitlement.entitlementStatus, satelliteEntitlement.isRetry, satelliteEntitlement.count);
    }

    private static StatsEvent buildStatsEvent(PersistAtomsProto.SatelliteConfigUpdater satelliteConfigUpdater) {
        return TelephonyStatsLog.buildStatsEvent(10215, satelliteConfigUpdater.configVersion, satelliteConfigUpdater.oemConfigResult, satelliteConfigUpdater.carrierConfigResult, satelliteConfigUpdater.count);
    }

    private static StatsEvent buildStatsEvent(PersistAtomsProto.SatelliteAccessController satelliteAccessController) {
        return TelephonyStatsLog.buildStatsEvent(10219, satelliteAccessController.accessControlType, satelliteAccessController.locationQueryTimeMillis, satelliteAccessController.onDeviceLookupTimeMillis, satelliteAccessController.totalCheckingTimeMillis, satelliteAccessController.isAllowed, satelliteAccessController.isEmergency, satelliteAccessController.resultCode, satelliteAccessController.countryCodes, satelliteAccessController.configDataSource);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Phone[] getPhonesIfAny() {
        try {
            return PhoneFactory.getPhones();
        } catch (IllegalStateException unused) {
            return new Phone[0];
        }
    }

    private static int roundAndConvertMillisToSeconds(long j) {
        return roundAndConvertMillisToSeconds(j, DURATION_BUCKET_MILLIS);
    }

    private static int roundAndConvertMillisToSeconds(long j, long j2) {
        return (int) ((Math.round(j / j2) * j2) / MILLIS_PER_SECOND);
    }

    private static int roundAndConvertMillisToMinutes(long j) {
        long j2 = DURATION_BUCKET_MILLIS;
        return (int) ((Math.round(j / j2) * j2) / MILLIS_PER_MINUTE);
    }
}
