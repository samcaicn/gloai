package com.android.internal.telephony;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.AsyncResult;
import android.os.Handler;
import android.os.Message;
import android.os.PersistableBundle;
import android.os.SystemClock;
import android.telephony.CarrierConfigManager;
import android.telephony.NetworkRegistrationInfo;
import android.telephony.PhysicalChannelConfig;
import android.telephony.ServiceState;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import android.telephony.data.QosBearerSession;
import android.text.TextUtils;
import com.android.internal.telephony.data.DataNetworkController;
import com.android.internal.telephony.data.DataUtils;
import com.android.internal.telephony.flags.FeatureFlags;
import com.android.telephony.Rlog;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.stream.IntStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class NetworkTypeController extends StateMachine {
    private static final String[] ALL_STATES = {"connected_mmwave", PhoneInternalInterface.REASON_CONNECTED, "connected_rrc_idle", "not_restricted_rrc_idle", "not_restricted_rrc_con", "restricted", "legacy"};
    public static final int EVENT_UPDATE = 0;
    private static final String[] sEvents;

    @NonNull
    private final Set<Integer> mAdditionalNrAdvancedBands;

    @NonNull
    private final CarrierConfigManager.CarrierConfigChangeListener mCarrierConfigChangeListener;

    @NonNull
    private final DataNetworkController.DataNetworkControllerCallback mDataNetworkControllerCallback;

    @NonNull
    private final DisplayInfoController mDisplayInfoController;
    private boolean mDoesPccListIndicateIdle;
    private boolean mEnableNrAdvancedWhileRoaming;

    @NonNull
    private final FeatureFlags mFeatureFlags;
    private final IdleState mIdleState;
    private boolean mIncludeLteForNrAdvancedThresholdBandwidth;

    @NonNull
    private final BroadcastReceiver mIntentReceiver;
    private boolean mIsDeviceIdleMode;
    private boolean mIsNrAdvancedAllowedByPco;
    private boolean mIsPhysicalChannelConfig16Supported;
    private boolean mIsPhysicalChannelConfigOn;
    private boolean mIsPrimaryTimerActive;
    private boolean mIsSecondaryTimerActive;
    private boolean mIsTimerResetEnabledForLegacyStateRrcIdle;
    private boolean mIsTimerResetEnabledOnPlmnChanges;
    private boolean mIsTimerResetEnabledOnVoiceQos;
    private boolean mIsUsingUserDataForRrcDetection;
    private int mLastAnchorNrCellId;
    private boolean mLastShownNrDueToAdvancedBand;
    private final LegacyState mLegacyState;
    private final LteConnectedState mLteConnectedState;

    @NonNull
    private String mLteEnhancedPattern;
    private int mLtePlusThresholdBandwidth;
    private int mNrAdvancedBandsSecondaryTimer;
    private int mNrAdvancedCapablePcoId;
    private int mNrAdvancedThresholdBandwidth;
    private final NrConnectedAdvancedState mNrConnectedAdvancedState;
    private final NrConnectedState mNrConnectedState;
    private final NrIdleState mNrIdleState;
    private int mOverrideNetworkType;

    @NonNull
    private Map<String, OverrideTimerRule> mOverrideTimerRules;

    @NonNull
    private final Phone mPhone;

    @Nullable
    private List<PhysicalChannelConfig> mPhysicalChannelConfigs;
    private int mPhysicalLinkStatus;

    @NonNull
    private String mPreviousState;
    private boolean mPrimaryCellChangedWhileIdle;

    @NonNull
    private String mPrimaryTimerState;
    private boolean mRatchetPccFieldsForSameAnchorNrCell;

    @NonNull
    private Set<Integer> mRatchetedNrBands;
    private int mRatchetedNrBandwidths;
    private long mSecondaryTimerExpireTimestamp;

    @NonNull
    private String mSecondaryTimerState;

    @NonNull
    private ServiceState mServiceState;

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isLte(int i) {
        return i == 13 || i == 19;
    }

    static {
        sEvents = r0;
        String[] strArr = {"EVENT_UPDATE", "EVENT_QUIT", "EVENT_INITIALIZE", "EVENT_SERVICE_STATE_CHANGED", "EVENT_PHYSICAL_LINK_STATUS_CHANGED", "EVENT_PHYSICAL_CHANNEL_CONFIG_NOTIF_CHANGED", "EVENT_CARRIER_CONFIG_CHANGED", "EVENT_PRIMARY_TIMER_EXPIRED", "EVENT_SECONDARY_TIMER_EXPIRED", "EVENT_RADIO_OFF_OR_UNAVAILABLE", "EVENT_PREFERRED_NETWORK_MODE_CHANGED", "EVENT_PHYSICAL_CHANNEL_CONFIGS_CHANGED", "EVENT_DEVICE_IDLE_MODE_CHANGED", "EVENT_QOS_SESSION_CHANGED"};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NetworkTypeController(Phone phone, DisplayInfoController displayInfoController, FeatureFlags featureFlags) {
        super("NetworkTypeController", displayInfoController);
        this.mIntentReceiver = new BroadcastReceiver() { // from class: com.android.internal.telephony.NetworkTypeController.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                String action = intent.getAction();
                if (action.hashCode() == 870701415 && action.equals("android.os.action.DEVICE_IDLE_MODE_CHANGED")) {
                    NetworkTypeController.this.sendMessage(12);
                }
            }
        };
        this.mCarrierConfigChangeListener = new CarrierConfigManager.CarrierConfigChangeListener() { // from class: com.android.internal.telephony.NetworkTypeController.2
            @Override // android.telephony.CarrierConfigManager.CarrierConfigChangeListener
            public void onCarrierConfigChanged(int i, int i2, int i3, int i4) {
                if (i == NetworkTypeController.this.mPhone.getPhoneId()) {
                    NetworkTypeController.this.sendMessage(6);
                }
            }
        };
        Handler handler = getHandler();
        Objects.requireNonNull(handler);
        this.mDataNetworkControllerCallback = new DataNetworkController.DataNetworkControllerCallback(new NetworkTypeController$$ExternalSyntheticLambda0(handler)) { // from class: com.android.internal.telephony.NetworkTypeController.3
            @Override // com.android.internal.telephony.data.DataNetworkController.DataNetworkControllerCallback
            public void onQosSessionsChanged(@NonNull List<QosBearerSession> list) {
                if (NetworkTypeController.this.mIsTimerResetEnabledOnVoiceQos) {
                    NetworkTypeController networkTypeController = NetworkTypeController.this;
                    networkTypeController.sendMessage(networkTypeController.obtainMessage(13, list));
                }
            }

            @Override // com.android.internal.telephony.data.DataNetworkController.DataNetworkControllerCallback
            public void onNrAdvancedCapableByPcoChanged(boolean z) {
                if (NetworkTypeController.this.mNrAdvancedCapablePcoId <= 0) {
                    return;
                }
                NetworkTypeController.this.log("mIsNrAdvancedAllowedByPco=" + z);
                NetworkTypeController.this.mIsNrAdvancedAllowedByPco = z;
                NetworkTypeController.this.sendMessage(0);
            }

            @Override // com.android.internal.telephony.data.DataNetworkController.DataNetworkControllerCallback
            public void onPhysicalLinkStatusChanged(int i) {
                if (NetworkTypeController.this.isUsingPhysicalChannelConfigForRrcDetection()) {
                    return;
                }
                NetworkTypeController networkTypeController = NetworkTypeController.this;
                networkTypeController.sendMessage(networkTypeController.obtainMessage(4, i));
            }
        };
        this.mOverrideTimerRules = new HashMap();
        this.mLteEnhancedPattern = PhoneConfigurationManager.SSSS;
        this.mAdditionalNrAdvancedBands = new HashSet();
        this.mIsNrAdvancedAllowedByPco = false;
        this.mNrAdvancedCapablePcoId = 0;
        this.mIsUsingUserDataForRrcDetection = false;
        this.mEnableNrAdvancedWhileRoaming = true;
        this.mIsDeviceIdleMode = false;
        this.mPrimaryCellChangedWhileIdle = false;
        this.mRatchetedNrBands = new HashSet();
        this.mLastShownNrDueToAdvancedBand = false;
        this.mRatchetedNrBandwidths = 0;
        this.mLastAnchorNrCellId = -1;
        this.mDoesPccListIndicateIdle = false;
        LegacyState legacyState = new LegacyState();
        this.mLegacyState = legacyState;
        IdleState idleState = new IdleState();
        this.mIdleState = idleState;
        LteConnectedState lteConnectedState = new LteConnectedState();
        this.mLteConnectedState = lteConnectedState;
        NrIdleState nrIdleState = new NrIdleState();
        this.mNrIdleState = nrIdleState;
        NrConnectedState nrConnectedState = new NrConnectedState();
        this.mNrConnectedState = nrConnectedState;
        NrConnectedAdvancedState nrConnectedAdvancedState = new NrConnectedAdvancedState();
        this.mNrConnectedAdvancedState = nrConnectedAdvancedState;
        this.mPhone = phone;
        this.mFeatureFlags = featureFlags;
        this.mDisplayInfoController = displayInfoController;
        this.mOverrideNetworkType = 0;
        this.mIsPhysicalChannelConfigOn = true;
        this.mPrimaryTimerState = PhoneConfigurationManager.SSSS;
        this.mSecondaryTimerState = PhoneConfigurationManager.SSSS;
        this.mPreviousState = PhoneConfigurationManager.SSSS;
        State defaultState = new DefaultState();
        addState(defaultState);
        addState(legacyState, defaultState);
        addState(idleState, defaultState);
        addState(lteConnectedState, defaultState);
        addState(nrIdleState, defaultState);
        addState(nrConnectedState, defaultState);
        addState(nrConnectedAdvancedState, defaultState);
        setInitialState(defaultState);
        start();
        this.mServiceState = phone.getServiceStateTracker().getServiceState();
        this.mPhysicalChannelConfigs = phone.getServiceStateTracker().getPhysicalChannelConfigList();
        sendMessage(2);
    }

    public int getOverrideNetworkType() {
        return this.mOverrideNetworkType;
    }

    public int getDataNetworkType() {
        NetworkRegistrationInfo networkRegistrationInfo = this.mServiceState.getNetworkRegistrationInfo(2, 1);
        if (networkRegistrationInfo == null) {
            return 0;
        }
        return networkRegistrationInfo.getAccessNetworkTechnology();
    }

    public boolean areAnyTimersActive() {
        return this.mIsPrimaryTimerActive || this.mIsSecondaryTimerActive;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void registerForAllEvents() {
        this.mPhone.registerForRadioOffOrNotAvailable(getHandler(), 9, null);
        this.mPhone.registerForPreferredNetworkTypeChanged(getHandler(), 10, null);
        this.mPhone.registerForPhysicalChannelConfig(getHandler(), 11, null);
        this.mPhone.getServiceStateTracker().registerForServiceStateChanged(getHandler(), 3, null);
        this.mIsPhysicalChannelConfig16Supported = ((TelephonyManager) this.mPhone.getContext().getSystemService(TelephonyManager.class)).isRadioInterfaceCapabilitySupported("CAPABILITY_PHYSICAL_CHANNEL_CONFIG_1_6_SUPPORTED");
        this.mPhone.getDeviceStateMonitor().registerForPhysicalChannelConfigNotifChanged(getHandler(), 5, null);
        this.mPhone.getDataNetworkController().registerDataNetworkControllerCallback(this.mDataNetworkControllerCallback);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.os.action.DEVICE_IDLE_MODE_CHANGED");
        this.mPhone.getContext().registerReceiver(this.mIntentReceiver, intentFilter, null, this.mPhone);
        ((CarrierConfigManager) this.mPhone.getContext().getSystemService(CarrierConfigManager.class)).registerCarrierConfigChangeListener(new DisplayInfoController$$ExternalSyntheticLambda0(), this.mCarrierConfigChangeListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unRegisterForAllEvents() {
        this.mPhone.unregisterForRadioOffOrNotAvailable(getHandler());
        this.mPhone.unregisterForPreferredNetworkTypeChanged(getHandler());
        this.mPhone.getServiceStateTracker().unregisterForServiceStateChanged(getHandler());
        this.mPhone.getDeviceStateMonitor().unregisterForPhysicalChannelConfigNotifChanged(getHandler());
        this.mPhone.getDataNetworkController().unregisterDataNetworkControllerCallback(this.mDataNetworkControllerCallback);
        this.mPhone.getContext().unregisterReceiver(this.mIntentReceiver);
        CarrierConfigManager carrierConfigManager = (CarrierConfigManager) this.mPhone.getContext().getSystemService(CarrierConfigManager.class);
        CarrierConfigManager.CarrierConfigChangeListener carrierConfigChangeListener = this.mCarrierConfigChangeListener;
        if (carrierConfigChangeListener != null) {
            carrierConfigManager.unregisterCarrierConfigChangeListener(carrierConfigChangeListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void parseCarrierConfigs() {
        PersistableBundle configForSubId;
        PersistableBundle defaultConfig = CarrierConfigManager.getDefaultConfig();
        CarrierConfigManager carrierConfigManager = (CarrierConfigManager) this.mPhone.getContext().getSystemService(CarrierConfigManager.class);
        if (carrierConfigManager != null && (configForSubId = carrierConfigManager.getConfigForSubId(this.mPhone.getSubId())) != null) {
            defaultConfig = configForSubId;
        }
        this.mLteEnhancedPattern = defaultConfig.getString("show_carrier_data_icon_pattern_string");
        this.mIsTimerResetEnabledForLegacyStateRrcIdle = defaultConfig.getBoolean("nr_timers_reset_if_non_endc_and_rrc_idle_bool");
        this.mIsTimerResetEnabledOnPlmnChanges = defaultConfig.getBoolean("nr_timers_reset_on_plmn_change_bool");
        this.mIsTimerResetEnabledOnVoiceQos = defaultConfig.getBoolean("nr_timers_reset_on_voice_qos_bool");
        this.mLtePlusThresholdBandwidth = defaultConfig.getInt("lte_plus_threshold_bandwidth_khz_int");
        this.mNrAdvancedThresholdBandwidth = defaultConfig.getInt("nr_advanced_threshold_bandwidth_khz_int");
        this.mIncludeLteForNrAdvancedThresholdBandwidth = defaultConfig.getBoolean("include_lte_for_nr_advanced_threshold_bandwidth_bool");
        this.mRatchetPccFieldsForSameAnchorNrCell = defaultConfig.getBoolean("ratchet_nr_advanced_bandwidth_if_rrc_idle_bool");
        this.mEnableNrAdvancedWhileRoaming = defaultConfig.getBoolean("enable_nr_advanced_for_roaming_bool");
        this.mAdditionalNrAdvancedBands.clear();
        int[] intArray = defaultConfig.getIntArray("additional_nr_advanced_bands_int_array");
        if (intArray != null) {
            IntStream stream = Arrays.stream(intArray);
            Set<Integer> set = this.mAdditionalNrAdvancedBands;
            Objects.requireNonNull(set);
            stream.forEach(new NetworkTypeController$$ExternalSyntheticLambda1(set));
        }
        this.mNrAdvancedCapablePcoId = defaultConfig.getInt("nr_advanced_capable_pco_id_int");
        this.mIsUsingUserDataForRrcDetection = defaultConfig.getBoolean("lte_endc_using_user_data_for_rrc_detection_bool");
        this.mNrAdvancedBandsSecondaryTimer = defaultConfig.getInt("nr_advanced_bands_secondary_timer_seconds_int");
        createTimerRules(defaultConfig.getString("5g_icon_configuration_string"), defaultConfig.getString("5g_icon_display_grace_period_string"), defaultConfig.getString("5g_icon_display_secondary_grace_period_string"));
        updatePhysicalChannelConfigs(this.mPhone.getServiceStateTracker().getPhysicalChannelConfigList());
        if (isUsingPhysicalChannelConfigForRrcDetection()) {
            this.mPhysicalLinkStatus = getPhysicalLinkStatusFromPhysicalChannelConfig();
        }
    }

    private void createTimerRules(String str, String str2, String str3) {
        int parseInt;
        String[] strArr;
        String[] strArr2;
        boolean z;
        int i;
        HashMap hashMap = new HashMap();
        int i2 = 3;
        char c = 2;
        boolean z2 = true;
        int i3 = 0;
        if (!TextUtils.isEmpty(str)) {
            for (String str4 : str.trim().split(",")) {
                String[] split = str4.trim().toLowerCase(Locale.ROOT).split(":");
                if (split.length != 2) {
                    loge("Invalid 5G icon configuration, config = " + str4);
                } else if (this.mFeatureFlags.supportNrSaRrcIdle() || !split[0].equals("connected_rrc_idle")) {
                    if (split[1].equals("5g")) {
                        i = 3;
                    } else if (split[1].equals("5g_plus")) {
                        i = 5;
                    } else {
                        loge("Invalid 5G icon = " + split[1]);
                        i = 0;
                    }
                    String str5 = split[0];
                    hashMap.put(str5, new OverrideTimerRule(str5, i));
                }
            }
        }
        for (String str6 : ALL_STATES) {
            if (!hashMap.containsKey(str6)) {
                hashMap.put(str6, new OverrideTimerRule(str6, 0));
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            String[] split2 = str2.trim().split(";");
            int length = split2.length;
            int i4 = 0;
            while (i4 < length) {
                String str7 = split2[i4];
                String[] split3 = str7.trim().toLowerCase(Locale.ROOT).split(",");
                if (split3.length != i2) {
                    loge("Invalid 5G icon timer configuration, config = " + str7);
                } else if (this.mFeatureFlags.supportNrSaRrcIdle() || !split3[i3].equals("connected_rrc_idle")) {
                    try {
                        parseInt = Integer.parseInt(split3[c]);
                    } catch (NumberFormatException unused) {
                    }
                    if (split3[i3].equals("any")) {
                        Object[] objArr = ALL_STATES;
                        int length2 = objArr.length;
                        int i5 = i3;
                        while (i5 < length2) {
                            Object obj = objArr[i5];
                            if (this.mFeatureFlags.supportNrSaRrcIdle() || !obj.equals("connected_rrc_idle")) {
                                OverrideTimerRule overrideTimerRule = (OverrideTimerRule) hashMap.get(obj);
                                strArr2 = split2;
                                z = true;
                                overrideTimerRule.addTimer(split3[1], parseInt);
                            } else {
                                strArr2 = split2;
                                z = true;
                            }
                            i5++;
                            split2 = strArr2;
                        }
                    } else {
                        strArr = split2;
                        ((OverrideTimerRule) hashMap.get(split3[i3])).addTimer(split3[z2 ? 1 : 0], parseInt);
                        i4++;
                        split2 = strArr;
                        i2 = 3;
                        c = 2;
                        z2 = true;
                        i3 = 0;
                    }
                }
                strArr = split2;
                i4++;
                split2 = strArr;
                i2 = 3;
                c = 2;
                z2 = true;
                i3 = 0;
            }
        }
        if (!TextUtils.isEmpty(str3)) {
            for (String str8 : str3.trim().split(";")) {
                String[] split4 = str8.trim().toLowerCase(Locale.ROOT).split(",");
                if (split4.length != 3) {
                    loge("Invalid 5G icon secondary timer configuration, config = " + str8);
                } else if (!split4[0].equals("connected_rrc_idle") || this.mFeatureFlags.supportNrSaRrcIdle()) {
                    try {
                        int parseInt2 = Integer.parseInt(split4[2]);
                        if (split4[0].equals("any")) {
                            for (Object obj2 : ALL_STATES) {
                                if (!obj2.equals("connected_rrc_idle") || this.mFeatureFlags.supportNrSaRrcIdle()) {
                                    ((OverrideTimerRule) hashMap.get(obj2)).addSecondaryTimer(split4[1], parseInt2);
                                }
                            }
                        } else {
                            ((OverrideTimerRule) hashMap.get(split4[0])).addSecondaryTimer(split4[1], parseInt2);
                        }
                    } catch (NumberFormatException unused2) {
                    }
                }
            }
        }
        if (this.mFeatureFlags.supportNrSaRrcIdle()) {
            OverrideTimerRule overrideTimerRule2 = (OverrideTimerRule) hashMap.get(PhoneInternalInterface.REASON_CONNECTED);
            if (!((OverrideTimerRule) hashMap.get("connected_rrc_idle")).isDefined() && overrideTimerRule2.isDefined()) {
                OverrideTimerRule overrideTimerRule3 = new OverrideTimerRule("connected_rrc_idle", overrideTimerRule2.mOverrideType);
                for (Map.Entry<String, Integer> entry : overrideTimerRule3.mPrimaryTimers.entrySet()) {
                    overrideTimerRule3.addTimer(entry.getKey(), entry.getValue().intValue());
                }
                for (Map.Entry<String, Integer> entry2 : overrideTimerRule3.mSecondaryTimers.entrySet()) {
                    overrideTimerRule3.addSecondaryTimer(entry2.getKey(), entry2.getValue().intValue());
                }
                hashMap.put("connected_rrc_idle", overrideTimerRule3);
            }
        }
        this.mOverrideTimerRules = hashMap;
        log("mOverrideTimerRules: " + this.mOverrideTimerRules);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateOverrideNetworkType() {
        if (this.mIsPrimaryTimerActive || this.mIsSecondaryTimerActive) {
            log("Skip updating override network type since timer is active.");
        } else {
            this.mOverrideNetworkType = getCurrentOverrideNetworkType();
            this.mDisplayInfoController.updateTelephonyDisplayInfo();
        }
    }

    private int getCurrentOverrideNetworkType() {
        int dataNetworkType = getDataNetworkType();
        boolean z = isLte(dataNetworkType) && this.mServiceState.getNrState() != 0;
        boolean z2 = dataNetworkType == 20;
        if (this.mIsPhysicalChannelConfigOn && (z || z2)) {
            int nrDisplayType = getNrDisplayType(z2);
            return (nrDisplayType != 0 || z2) ? nrDisplayType : getLteDisplayType();
        }
        if (isLte(dataNetworkType)) {
            return getLteDisplayType();
        }
        return 0;
    }

    private int getNrDisplayType(boolean z) {
        int i;
        if ((this.mPhone.getCachedAllowedNetworkTypesBitmask() & 524288) == 0) {
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        if (z) {
            if (isNrAdvanced()) {
                arrayList.add("connected_mmwave");
            }
        } else {
            int nrState = this.mServiceState.getNrState();
            if (nrState == 1) {
                arrayList.add("restricted");
            } else if (nrState == 2) {
                arrayList.add(isPhysicalLinkActive() ? "not_restricted_rrc_con" : "not_restricted_rrc_idle");
            } else if (nrState == 3) {
                if (isNrAdvanced()) {
                    arrayList.add("connected_mmwave");
                }
                arrayList.add(PhoneInternalInterface.REASON_CONNECTED);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            OverrideTimerRule overrideTimerRule = this.mOverrideTimerRules.get((String) it.next());
            if (overrideTimerRule != null && (i = overrideTimerRule.mOverrideType) != 0) {
                return i;
            }
        }
        return 0;
    }

    private int getLteDisplayType() {
        int i = ((getDataNetworkType() == 19 || this.mServiceState.isUsingCarrierAggregation()) && IntStream.of(this.mServiceState.getCellBandwidths()).sum() > this.mLtePlusThresholdBandwidth) ? 1 : 0;
        if (isLteEnhancedAvailable()) {
            return 2;
        }
        return i;
    }

    private boolean isLteEnhancedAvailable() {
        if (TextUtils.isEmpty(this.mLteEnhancedPattern)) {
            return false;
        }
        Pattern compile = Pattern.compile(this.mLteEnhancedPattern);
        String[] strArr = {this.mServiceState.getOperatorAlphaLongRaw(), this.mServiceState.getOperatorAlphaShortRaw()};
        for (int i = 0; i < 2; i++) {
            String str = strArr[i];
            if (!TextUtils.isEmpty(str) && compile.matcher(str).find()) {
                return true;
            }
        }
        return false;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    private final class DefaultState extends State {
        private DefaultState() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x0061, code lost:
        
            if (r4.getQci() == 1) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0063, code lost:
        
            r0 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0065, code lost:
        
            r0 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0075, code lost:
        
            if (r3.get5Qi() == 1) goto L13;
         */
        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean processMessage(android.os.Message r7) {
            /*
                Method dump skipped, instructions count: 628
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.NetworkTypeController.DefaultState.processMessage(android.os.Message):boolean");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public final class LegacyState extends State {
        private boolean mIsNrRestricted;

        private LegacyState() {
            this.mIsNrRestricted = false;
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public void enter() {
            NetworkTypeController.this.log("Entering LegacyState");
            NetworkTypeController.this.updateTimers();
            NetworkTypeController.this.updateOverrideNetworkType();
            if (NetworkTypeController.this.mIsPrimaryTimerActive || NetworkTypeController.this.mIsSecondaryTimerActive) {
                return;
            }
            this.mIsNrRestricted = NetworkTypeController.this.isNrRestricted();
            NetworkTypeController.this.mPreviousState = getName();
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public boolean processMessage(Message message) {
            NetworkTypeController.this.log("LegacyState: process " + NetworkTypeController.this.getEventName(message.what));
            NetworkTypeController.this.updateTimers();
            int i = message.what;
            if (i != 0) {
                if (i == 11) {
                    NetworkTypeController.this.updatePhysicalChannelConfigs((List) ((AsyncResult) message.obj).result);
                    if (NetworkTypeController.this.isUsingPhysicalChannelConfigForRrcDetection()) {
                        NetworkTypeController networkTypeController = NetworkTypeController.this;
                        networkTypeController.mPhysicalLinkStatus = networkTypeController.getPhysicalLinkStatusFromPhysicalChannelConfig();
                        if (NetworkTypeController.this.mIsTimerResetEnabledForLegacyStateRrcIdle && !NetworkTypeController.this.isPhysicalLinkActive()) {
                            NetworkTypeController.this.log("Reset timers since timer reset is enabled for RRC idle.");
                            NetworkTypeController.this.resetAllTimers();
                            NetworkTypeController.this.updateOverrideNetworkType();
                        }
                    }
                } else if (i == 3) {
                    NetworkTypeController.this.onServiceStateChanged();
                } else {
                    if (i != 4) {
                        return false;
                    }
                    NetworkTypeController.this.mPhysicalLinkStatus = message.arg1;
                    if (NetworkTypeController.this.mIsTimerResetEnabledForLegacyStateRrcIdle && !NetworkTypeController.this.isPhysicalLinkActive()) {
                        NetworkTypeController.this.log("Reset timers since timer reset is enabled for RRC idle.");
                        NetworkTypeController.this.resetAllTimers();
                        NetworkTypeController.this.updateOverrideNetworkType();
                    }
                }
                if (NetworkTypeController.this.mIsPrimaryTimerActive && !NetworkTypeController.this.mIsSecondaryTimerActive) {
                    NetworkTypeController.this.mPreviousState = getName();
                    return true;
                }
            }
            int dataNetworkType = NetworkTypeController.this.getDataNetworkType();
            if (dataNetworkType == 20 || (NetworkTypeController.this.isLte(dataNetworkType) && NetworkTypeController.this.isNrConnected())) {
                if (NetworkTypeController.this.isNrAdvanced()) {
                    NetworkTypeController networkTypeController2 = NetworkTypeController.this;
                    networkTypeController2.transitionTo(networkTypeController2.mNrConnectedAdvancedState);
                } else {
                    NetworkTypeController networkTypeController3 = NetworkTypeController.this;
                    networkTypeController3.transitionTo((networkTypeController3.isPhysicalLinkActive() || !NetworkTypeController.this.mFeatureFlags.supportNrSaRrcIdle()) ? NetworkTypeController.this.mNrConnectedState : NetworkTypeController.this.mNrIdleState);
                }
            } else if (NetworkTypeController.this.isLte(dataNetworkType) && NetworkTypeController.this.isNrNotRestricted()) {
                NetworkTypeController networkTypeController4 = NetworkTypeController.this;
                networkTypeController4.transitionWithTimerTo(networkTypeController4.isPhysicalLinkActive() ? NetworkTypeController.this.mLteConnectedState : NetworkTypeController.this.mIdleState);
            } else {
                if (!NetworkTypeController.this.isLte(dataNetworkType)) {
                    NetworkTypeController.this.log("Reset timers since 2G and 3G don't need NR timers.");
                    NetworkTypeController.this.resetAllTimers();
                }
                NetworkTypeController.this.updateOverrideNetworkType();
            }
            this.mIsNrRestricted = NetworkTypeController.this.isNrRestricted();
            return NetworkTypeController.this.mIsPrimaryTimerActive ? true : true;
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public String getName() {
            return this.mIsNrRestricted ? "restricted" : "legacy";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public final class IdleState extends State {
        private IdleState() {
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public void enter() {
            NetworkTypeController.this.log("Entering IdleState");
            NetworkTypeController.this.updateTimers();
            NetworkTypeController.this.updateOverrideNetworkType();
            if (NetworkTypeController.this.mIsPrimaryTimerActive || NetworkTypeController.this.mIsSecondaryTimerActive) {
                return;
            }
            NetworkTypeController.this.mPreviousState = getName();
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public boolean processMessage(Message message) {
            NetworkTypeController.this.log("IdleState: process " + NetworkTypeController.this.getEventName(message.what));
            NetworkTypeController.this.updateTimers();
            int i = message.what;
            if (i != 0) {
                if (i == 11) {
                    NetworkTypeController.this.updatePhysicalChannelConfigs((List) ((AsyncResult) message.obj).result);
                    if (NetworkTypeController.this.isUsingPhysicalChannelConfigForRrcDetection()) {
                        NetworkTypeController networkTypeController = NetworkTypeController.this;
                        networkTypeController.mPhysicalLinkStatus = networkTypeController.getPhysicalLinkStatusFromPhysicalChannelConfig();
                        if (NetworkTypeController.this.isPhysicalLinkActive()) {
                            NetworkTypeController networkTypeController2 = NetworkTypeController.this;
                            networkTypeController2.transitionWithTimerTo(networkTypeController2.mLteConnectedState);
                        } else {
                            NetworkTypeController.this.log("Reevaluating state due to link status changed.");
                            NetworkTypeController.this.sendMessage(0);
                        }
                    }
                } else if (i == 3) {
                    NetworkTypeController.this.onServiceStateChanged();
                } else {
                    if (i != 4) {
                        return false;
                    }
                    NetworkTypeController.this.mPhysicalLinkStatus = message.arg1;
                    if (NetworkTypeController.this.isPhysicalLinkActive()) {
                        NetworkTypeController networkTypeController3 = NetworkTypeController.this;
                        networkTypeController3.transitionWithTimerTo(networkTypeController3.mLteConnectedState);
                    } else {
                        NetworkTypeController.this.log("Reevaluating state due to link status changed.");
                        NetworkTypeController.this.sendMessage(0);
                    }
                }
                if (NetworkTypeController.this.mIsPrimaryTimerActive && !NetworkTypeController.this.mIsSecondaryTimerActive) {
                    NetworkTypeController.this.mPreviousState = getName();
                    return true;
                }
            }
            int dataNetworkType = NetworkTypeController.this.getDataNetworkType();
            if (dataNetworkType == 20 || (NetworkTypeController.this.isLte(dataNetworkType) && NetworkTypeController.this.isNrConnected())) {
                if (NetworkTypeController.this.isNrAdvanced()) {
                    NetworkTypeController networkTypeController4 = NetworkTypeController.this;
                    networkTypeController4.transitionTo(networkTypeController4.mNrConnectedAdvancedState);
                } else {
                    NetworkTypeController networkTypeController5 = NetworkTypeController.this;
                    networkTypeController5.transitionTo((networkTypeController5.isPhysicalLinkActive() || !NetworkTypeController.this.mFeatureFlags.supportNrSaRrcIdle()) ? NetworkTypeController.this.mNrConnectedState : NetworkTypeController.this.mNrIdleState);
                }
            } else if (!NetworkTypeController.this.isLte(dataNetworkType) || !NetworkTypeController.this.isNrNotRestricted()) {
                NetworkTypeController networkTypeController6 = NetworkTypeController.this;
                networkTypeController6.transitionWithTimerTo(networkTypeController6.mLegacyState);
            } else if (NetworkTypeController.this.isPhysicalLinkActive()) {
                NetworkTypeController networkTypeController7 = NetworkTypeController.this;
                networkTypeController7.transitionWithTimerTo(networkTypeController7.mLteConnectedState);
            } else {
                NetworkTypeController.this.updateOverrideNetworkType();
            }
            return NetworkTypeController.this.mIsPrimaryTimerActive ? true : true;
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public String getName() {
            return "not_restricted_rrc_idle";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public final class LteConnectedState extends State {
        private LteConnectedState() {
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public void enter() {
            NetworkTypeController.this.log("Entering LteConnectedState");
            NetworkTypeController.this.updateTimers();
            NetworkTypeController.this.updateOverrideNetworkType();
            if (NetworkTypeController.this.mIsPrimaryTimerActive || NetworkTypeController.this.mIsSecondaryTimerActive) {
                return;
            }
            NetworkTypeController.this.mPreviousState = getName();
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public boolean processMessage(Message message) {
            NetworkTypeController.this.log("LteConnectedState: process " + NetworkTypeController.this.getEventName(message.what));
            NetworkTypeController.this.updateTimers();
            int i = message.what;
            if (i != 0) {
                if (i == 11) {
                    NetworkTypeController.this.updatePhysicalChannelConfigs((List) ((AsyncResult) message.obj).result);
                    if (NetworkTypeController.this.isUsingPhysicalChannelConfigForRrcDetection()) {
                        NetworkTypeController networkTypeController = NetworkTypeController.this;
                        networkTypeController.mPhysicalLinkStatus = networkTypeController.getPhysicalLinkStatusFromPhysicalChannelConfig();
                        if (!NetworkTypeController.this.isPhysicalLinkActive()) {
                            NetworkTypeController networkTypeController2 = NetworkTypeController.this;
                            networkTypeController2.transitionWithTimerTo(networkTypeController2.mIdleState);
                        } else {
                            NetworkTypeController.this.log("Reevaluating state due to link status changed.");
                            NetworkTypeController.this.sendMessage(0);
                        }
                    }
                } else if (i == 3) {
                    NetworkTypeController.this.onServiceStateChanged();
                } else {
                    if (i != 4) {
                        return false;
                    }
                    NetworkTypeController.this.mPhysicalLinkStatus = message.arg1;
                    if (!NetworkTypeController.this.isPhysicalLinkActive()) {
                        NetworkTypeController networkTypeController3 = NetworkTypeController.this;
                        networkTypeController3.transitionWithTimerTo(networkTypeController3.mIdleState);
                    } else {
                        NetworkTypeController.this.log("Reevaluating state due to link status changed.");
                        NetworkTypeController.this.sendMessage(0);
                    }
                }
                if (NetworkTypeController.this.mIsPrimaryTimerActive && !NetworkTypeController.this.mIsSecondaryTimerActive) {
                    NetworkTypeController.this.mPreviousState = getName();
                    return true;
                }
            }
            int dataNetworkType = NetworkTypeController.this.getDataNetworkType();
            if (dataNetworkType == 20 || (NetworkTypeController.this.isLte(dataNetworkType) && NetworkTypeController.this.isNrConnected())) {
                if (NetworkTypeController.this.isNrAdvanced()) {
                    NetworkTypeController networkTypeController4 = NetworkTypeController.this;
                    networkTypeController4.transitionTo(networkTypeController4.mNrConnectedAdvancedState);
                } else {
                    NetworkTypeController networkTypeController5 = NetworkTypeController.this;
                    networkTypeController5.transitionTo((networkTypeController5.isPhysicalLinkActive() || !NetworkTypeController.this.mFeatureFlags.supportNrSaRrcIdle()) ? NetworkTypeController.this.mNrConnectedState : NetworkTypeController.this.mNrIdleState);
                }
            } else if (!NetworkTypeController.this.isLte(dataNetworkType) || !NetworkTypeController.this.isNrNotRestricted()) {
                NetworkTypeController networkTypeController6 = NetworkTypeController.this;
                networkTypeController6.transitionWithTimerTo(networkTypeController6.mLegacyState);
            } else if (!NetworkTypeController.this.isPhysicalLinkActive()) {
                NetworkTypeController networkTypeController7 = NetworkTypeController.this;
                networkTypeController7.transitionWithTimerTo(networkTypeController7.mIdleState);
            } else {
                NetworkTypeController.this.updateOverrideNetworkType();
            }
            return NetworkTypeController.this.mIsPrimaryTimerActive ? true : true;
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public String getName() {
            return "not_restricted_rrc_con";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public final class NrIdleState extends State {
        private NrIdleState() {
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public void enter() {
            NetworkTypeController.this.log("Entering NrIdleState");
            NetworkTypeController.this.updateTimers();
            NetworkTypeController.this.updateOverrideNetworkType();
            if (NetworkTypeController.this.mIsPrimaryTimerActive || NetworkTypeController.this.mIsSecondaryTimerActive) {
                return;
            }
            NetworkTypeController.this.mPreviousState = getName();
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public boolean processMessage(Message message) {
            NetworkTypeController.this.log("NrIdleState: process " + NetworkTypeController.this.getEventName(message.what));
            NetworkTypeController.this.updateTimers();
            int i = message.what;
            if (i != 0) {
                if (i == 11) {
                    NetworkTypeController.this.updatePhysicalChannelConfigs((List) ((AsyncResult) message.obj).result);
                    if (NetworkTypeController.this.isUsingPhysicalChannelConfigForRrcDetection()) {
                        NetworkTypeController networkTypeController = NetworkTypeController.this;
                        networkTypeController.mPhysicalLinkStatus = networkTypeController.getPhysicalLinkStatusFromPhysicalChannelConfig();
                    }
                    if (NetworkTypeController.this.isPhysicalLinkActive()) {
                        if (NetworkTypeController.this.isNrAdvanced()) {
                            NetworkTypeController networkTypeController2 = NetworkTypeController.this;
                            networkTypeController2.transitionTo(networkTypeController2.mNrConnectedAdvancedState);
                        } else {
                            NetworkTypeController networkTypeController3 = NetworkTypeController.this;
                            networkTypeController3.transitionWithTimerTo(networkTypeController3.mNrConnectedState);
                        }
                    } else {
                        NetworkTypeController.this.updateOverrideNetworkType();
                    }
                } else if (i == 3) {
                    NetworkTypeController.this.onServiceStateChanged();
                } else {
                    if (i != 4) {
                        return false;
                    }
                    NetworkTypeController.this.mPhysicalLinkStatus = message.arg1;
                    if (NetworkTypeController.this.isPhysicalLinkActive()) {
                        NetworkTypeController networkTypeController4 = NetworkTypeController.this;
                        networkTypeController4.transitionWithTimerTo(networkTypeController4.mNrConnectedState);
                    }
                }
                if (NetworkTypeController.this.mIsPrimaryTimerActive && !NetworkTypeController.this.mIsSecondaryTimerActive) {
                    NetworkTypeController.this.mPreviousState = getName();
                    return true;
                }
            }
            int dataNetworkType = NetworkTypeController.this.getDataNetworkType();
            if (dataNetworkType == 20 || (NetworkTypeController.this.isLte(dataNetworkType) && NetworkTypeController.this.isNrConnected())) {
                if (NetworkTypeController.this.isNrAdvanced()) {
                    NetworkTypeController networkTypeController5 = NetworkTypeController.this;
                    networkTypeController5.transitionTo(networkTypeController5.mNrConnectedAdvancedState);
                } else if (NetworkTypeController.this.isPhysicalLinkActive()) {
                    NetworkTypeController networkTypeController6 = NetworkTypeController.this;
                    networkTypeController6.transitionWithTimerTo(networkTypeController6.mNrConnectedState);
                } else {
                    NetworkTypeController.this.updateOverrideNetworkType();
                }
            } else if (NetworkTypeController.this.isLte(dataNetworkType) && NetworkTypeController.this.isNrNotRestricted()) {
                NetworkTypeController networkTypeController7 = NetworkTypeController.this;
                networkTypeController7.transitionWithTimerTo(networkTypeController7.isPhysicalLinkActive() ? NetworkTypeController.this.mLteConnectedState : NetworkTypeController.this.mIdleState);
            } else {
                NetworkTypeController networkTypeController8 = NetworkTypeController.this;
                networkTypeController8.transitionWithTimerTo(networkTypeController8.mLegacyState);
            }
            return NetworkTypeController.this.mIsPrimaryTimerActive ? true : true;
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public String getName() {
            return NetworkTypeController.this.mFeatureFlags.supportNrSaRrcIdle() ? "connected_rrc_idle" : PhoneInternalInterface.REASON_CONNECTED;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public final class NrConnectedState extends State {
        private NrConnectedState() {
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public void enter() {
            NetworkTypeController.this.log("Entering NrConnectedState");
            NetworkTypeController.this.updateTimers();
            NetworkTypeController.this.updateOverrideNetworkType();
            if (NetworkTypeController.this.mIsPrimaryTimerActive || NetworkTypeController.this.mIsSecondaryTimerActive) {
                return;
            }
            NetworkTypeController.this.mPreviousState = getName();
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public boolean processMessage(Message message) {
            NetworkTypeController.this.log("NrConnectedState: process " + NetworkTypeController.this.getEventName(message.what));
            NetworkTypeController.this.updateTimers();
            int i = message.what;
            if (i != 0) {
                if (i == 11) {
                    NetworkTypeController.this.updatePhysicalChannelConfigs((List) ((AsyncResult) message.obj).result);
                    if (NetworkTypeController.this.isUsingPhysicalChannelConfigForRrcDetection()) {
                        NetworkTypeController networkTypeController = NetworkTypeController.this;
                        networkTypeController.mPhysicalLinkStatus = networkTypeController.getPhysicalLinkStatusFromPhysicalChannelConfig();
                    }
                    if (!NetworkTypeController.this.isPhysicalLinkActive() && NetworkTypeController.this.mFeatureFlags.supportNrSaRrcIdle()) {
                        NetworkTypeController networkTypeController2 = NetworkTypeController.this;
                        networkTypeController2.transitionWithTimerTo(networkTypeController2.mNrIdleState);
                    } else if (NetworkTypeController.this.isNrAdvanced()) {
                        NetworkTypeController networkTypeController3 = NetworkTypeController.this;
                        networkTypeController3.transitionTo(networkTypeController3.mNrConnectedAdvancedState);
                    }
                } else if (i == 3) {
                    NetworkTypeController.this.onServiceStateChanged();
                } else {
                    if (i != 4) {
                        return false;
                    }
                    NetworkTypeController.this.mPhysicalLinkStatus = message.arg1;
                    if (!NetworkTypeController.this.isPhysicalLinkActive() && NetworkTypeController.this.mFeatureFlags.supportNrSaRrcIdle()) {
                        NetworkTypeController networkTypeController4 = NetworkTypeController.this;
                        networkTypeController4.transitionWithTimerTo(networkTypeController4.mNrIdleState);
                    }
                }
                if (NetworkTypeController.this.mIsPrimaryTimerActive && !NetworkTypeController.this.mIsSecondaryTimerActive) {
                    NetworkTypeController.this.mPreviousState = getName();
                    return true;
                }
            }
            int dataNetworkType = NetworkTypeController.this.getDataNetworkType();
            if (dataNetworkType == 20 || (NetworkTypeController.this.isLte(dataNetworkType) && NetworkTypeController.this.isNrConnected())) {
                if (NetworkTypeController.this.isNrAdvanced()) {
                    NetworkTypeController networkTypeController5 = NetworkTypeController.this;
                    networkTypeController5.transitionTo(networkTypeController5.mNrConnectedAdvancedState);
                } else if (!NetworkTypeController.this.isPhysicalLinkActive() && NetworkTypeController.this.mFeatureFlags.supportNrSaRrcIdle()) {
                    NetworkTypeController networkTypeController6 = NetworkTypeController.this;
                    networkTypeController6.transitionWithTimerTo(networkTypeController6.mNrIdleState);
                } else {
                    NetworkTypeController.this.updateOverrideNetworkType();
                }
            } else if (NetworkTypeController.this.isLte(dataNetworkType) && NetworkTypeController.this.isNrNotRestricted()) {
                NetworkTypeController networkTypeController7 = NetworkTypeController.this;
                networkTypeController7.transitionWithTimerTo(networkTypeController7.isPhysicalLinkActive() ? NetworkTypeController.this.mLteConnectedState : NetworkTypeController.this.mIdleState);
            } else {
                NetworkTypeController networkTypeController8 = NetworkTypeController.this;
                networkTypeController8.transitionWithTimerTo(networkTypeController8.mLegacyState);
            }
            return NetworkTypeController.this.mIsPrimaryTimerActive ? true : true;
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public String getName() {
            return PhoneInternalInterface.REASON_CONNECTED;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public final class NrConnectedAdvancedState extends State {
        private NrConnectedAdvancedState() {
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public void enter() {
            NetworkTypeController.this.log("Entering NrConnectedAdvancedState");
            NetworkTypeController.this.updateTimers();
            NetworkTypeController.this.updateOverrideNetworkType();
            if (NetworkTypeController.this.mIsPrimaryTimerActive || NetworkTypeController.this.mIsSecondaryTimerActive) {
                return;
            }
            NetworkTypeController.this.mPreviousState = getName();
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public boolean processMessage(Message message) {
            NetworkTypeController networkTypeController = NetworkTypeController.this;
            networkTypeController.mLastShownNrDueToAdvancedBand = networkTypeController.isAdditionalNrAdvancedBand(networkTypeController.mRatchetedNrBands);
            NetworkTypeController.this.log("NrConnectedAdvancedState: process " + NetworkTypeController.this.getEventName(message.what) + ", been using advanced band is " + NetworkTypeController.this.mLastShownNrDueToAdvancedBand);
            NetworkTypeController.this.updateTimers();
            int i = message.what;
            if (i != 0) {
                if (i == 11) {
                    NetworkTypeController.this.updatePhysicalChannelConfigs((List) ((AsyncResult) message.obj).result);
                    if (NetworkTypeController.this.isUsingPhysicalChannelConfigForRrcDetection()) {
                        NetworkTypeController networkTypeController2 = NetworkTypeController.this;
                        networkTypeController2.mPhysicalLinkStatus = networkTypeController2.getPhysicalLinkStatusFromPhysicalChannelConfig();
                    }
                    if (!NetworkTypeController.this.isPhysicalLinkActive() && NetworkTypeController.this.mFeatureFlags.supportNrSaRrcIdle()) {
                        NetworkTypeController networkTypeController3 = NetworkTypeController.this;
                        networkTypeController3.transitionWithTimerTo(networkTypeController3.mNrIdleState);
                    } else if (!NetworkTypeController.this.isNrAdvanced()) {
                        NetworkTypeController networkTypeController4 = NetworkTypeController.this;
                        networkTypeController4.transitionWithTimerTo(networkTypeController4.mNrConnectedState);
                    }
                } else if (i == 3) {
                    NetworkTypeController.this.onServiceStateChanged();
                } else {
                    if (i != 4) {
                        return false;
                    }
                    NetworkTypeController.this.mPhysicalLinkStatus = message.arg1;
                }
                if (NetworkTypeController.this.mIsPrimaryTimerActive && !NetworkTypeController.this.mIsSecondaryTimerActive) {
                    NetworkTypeController.this.mPreviousState = getName();
                    return true;
                }
            }
            int dataNetworkType = NetworkTypeController.this.getDataNetworkType();
            if (dataNetworkType == 20 || (NetworkTypeController.this.isLte(dataNetworkType) && NetworkTypeController.this.isNrConnected())) {
                if (NetworkTypeController.this.isNrAdvanced()) {
                    NetworkTypeController.this.updateOverrideNetworkType();
                } else {
                    if (dataNetworkType == 20 && NetworkTypeController.this.mOverrideNetworkType != 5) {
                        NetworkTypeController.this.mOverrideNetworkType = 0;
                    }
                    NetworkTypeController networkTypeController5 = NetworkTypeController.this;
                    networkTypeController5.transitionWithTimerTo((networkTypeController5.isPhysicalLinkActive() || !NetworkTypeController.this.mFeatureFlags.supportNrSaRrcIdle()) ? NetworkTypeController.this.mNrConnectedState : NetworkTypeController.this.mNrIdleState);
                }
            } else if (NetworkTypeController.this.isLte(dataNetworkType) && NetworkTypeController.this.isNrNotRestricted()) {
                NetworkTypeController networkTypeController6 = NetworkTypeController.this;
                networkTypeController6.transitionWithTimerTo(networkTypeController6.isPhysicalLinkActive() ? NetworkTypeController.this.mLteConnectedState : NetworkTypeController.this.mIdleState);
            } else {
                NetworkTypeController networkTypeController7 = NetworkTypeController.this;
                networkTypeController7.transitionWithTimerTo(networkTypeController7.mLegacyState);
            }
            return NetworkTypeController.this.mIsPrimaryTimerActive ? true : true;
        }

        @Override // com.android.internal.telephony.State, com.android.internal.telephony.IState
        public String getName() {
            return "connected_mmwave";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onServiceStateChanged() {
        ServiceState serviceState = this.mPhone.getServiceStateTracker().getServiceState();
        if (this.mIsTimerResetEnabledOnPlmnChanges && !TextUtils.equals(this.mServiceState.getOperatorNumeric(), serviceState.getOperatorNumeric())) {
            log("Reset any timers due to nr_timers_reset_on_plmn_change_bool");
            resetAllTimers();
        }
        this.mServiceState = serviceState;
        log("ServiceState updated: " + this.mServiceState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePhysicalChannelConfigs(List<PhysicalChannelConfig> list) {
        int i;
        int i2;
        int i3;
        boolean z = list == null || list.isEmpty();
        if (z && isUsingPhysicalChannelConfigForRrcDetection()) {
            log("Physical channel configs updated: not updating PCC fields for empty PCC list indicating RRC idle.");
            this.mPrimaryCellChangedWhileIdle = false;
            this.mPhysicalChannelConfigs = list;
            this.mDoesPccListIndicateIdle = true;
            return;
        }
        HashSet hashSet = new HashSet();
        if (list != null) {
            i = 0;
            i2 = -1;
            i3 = -1;
            for (PhysicalChannelConfig physicalChannelConfig : list) {
                if (physicalChannelConfig.getNetworkType() == 20) {
                    if (physicalChannelConfig.getConnectionStatus() == 1 && i2 == -1) {
                        i2 = physicalChannelConfig.getPhysicalCellId();
                    }
                    i += physicalChannelConfig.getCellBandwidthDownlinkKhz();
                    hashSet.add(Integer.valueOf(physicalChannelConfig.getBand()));
                } else if (physicalChannelConfig.getNetworkType() == 13) {
                    if (physicalChannelConfig.getConnectionStatus() == 1 && i3 == -1) {
                        i3 = physicalChannelConfig.getPhysicalCellId();
                    }
                    if (this.mIncludeLteForNrAdvancedThresholdBandwidth) {
                        i += physicalChannelConfig.getCellBandwidthDownlinkKhz();
                    }
                }
            }
        } else {
            i = 0;
            i2 = -1;
            i3 = -1;
        }
        if (i2 == -1 && i3 != -1) {
            i2 = i3;
        }
        if (i2 == -1) {
            if (!z) {
                log("Ignoring physical channel config fields without an anchor NR cell, either due to LTE-only configs or an unspecified cell ID.");
            }
            this.mRatchetedNrBandwidths = 0;
            this.mRatchetedNrBands.clear();
        } else if (i2 == this.mLastAnchorNrCellId && this.mRatchetPccFieldsForSameAnchorNrCell) {
            log("Ratchet physical channel config fields since anchor NR cell is the same.");
            this.mRatchetedNrBandwidths = Math.max(this.mRatchetedNrBandwidths, i);
            this.mRatchetedNrBands.addAll(hashSet);
        } else {
            if (this.mFeatureFlags.supportNrSaRrcIdle() && this.mDoesPccListIndicateIdle && isUsingPhysicalChannelConfigForRrcDetection() && !this.mPrimaryCellChangedWhileIdle && !isNrAdvancedForPccFields(i, hashSet)) {
                log("Allow primary cell change once during RRC idle without changing state: " + this.mLastAnchorNrCellId + " -> " + i2);
                this.mPrimaryCellChangedWhileIdle = true;
                this.mLastAnchorNrCellId = i2;
                reduceSecondaryTimerIfNeeded();
                return;
            }
            if (this.mRatchetPccFieldsForSameAnchorNrCell) {
                log("Not ratcheting physical channel config fields since anchor NR cell changed: " + this.mLastAnchorNrCellId + " -> " + i2);
            }
            this.mRatchetedNrBandwidths = i;
            this.mRatchetedNrBands = hashSet;
        }
        this.mLastAnchorNrCellId = i2;
        this.mPhysicalChannelConfigs = list;
        this.mDoesPccListIndicateIdle = false;
        log("Physical channel configs updated: anchorNrCell=" + this.mLastAnchorNrCellId + ", nrBandwidths=" + this.mRatchetedNrBandwidths + ", nrBands=" + this.mRatchetedNrBands + ", configs=" + this.mPhysicalChannelConfigs);
    }

    private void reduceSecondaryTimerIfNeeded() {
        if (!this.mIsSecondaryTimerActive || this.mNrAdvancedBandsSecondaryTimer <= 0) {
            return;
        }
        if (this.mOverrideTimerRules.get(this.mPrimaryTimerState) != null) {
            long secondaryTimer = r0.getSecondaryTimer(this.mSecondaryTimerState) * 1000;
            if (this.mSecondaryTimerExpireTimestamp - SystemClock.uptimeMillis() > secondaryTimer) {
                log("Due to PCI change, reduce the secondary timer to " + secondaryTimer);
                removeMessages(8);
                sendMessageDelayed(8, this.mSecondaryTimerState, secondaryTimer);
                return;
            }
            return;
        }
        loge("!! Secondary timer is active, but found no rule for " + this.mPrimaryTimerState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void transitionWithTimerTo(IState iState) {
        String name = iState.getName();
        if (this.mIsPrimaryTimerActive) {
            log("Transition without timer from " + getCurrentState().getName() + " to " + name + " due to existing " + this.mPrimaryTimerState + " primary timer.");
        } else {
            log("Transition with primary timer from " + this.mPreviousState + " to " + name);
            OverrideTimerRule overrideTimerRule = this.mOverrideTimerRules.get(this.mPreviousState);
            if (!this.mIsDeviceIdleMode && overrideTimerRule != null && overrideTimerRule.getTimer(name) > 0) {
                int timer = overrideTimerRule.getTimer(name);
                log(timer + "s primary timer started for state: " + this.mPreviousState);
                this.mPrimaryTimerState = this.mPreviousState;
                this.mPreviousState = getCurrentState().getName();
                this.mIsPrimaryTimerActive = true;
                sendMessageDelayed(7, iState, ((long) timer) * 1000);
            }
        }
        transitionTo(iState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void transitionWithSecondaryTimerTo(IState iState) {
        int i;
        String name = getCurrentState().getName();
        OverrideTimerRule overrideTimerRule = this.mOverrideTimerRules.get(this.mPrimaryTimerState);
        log("Transition with secondary timer from " + name + " to " + iState.getName());
        if (!this.mIsDeviceIdleMode && overrideTimerRule != null && overrideTimerRule.getSecondaryTimer(name) > 0) {
            int secondaryTimer = overrideTimerRule.getSecondaryTimer(name);
            if (this.mLastShownNrDueToAdvancedBand && (i = this.mNrAdvancedBandsSecondaryTimer) > 0) {
                log("timer adjusted by nr_advanced_bands_secondary_timer_seconds_int");
                secondaryTimer = i;
            }
            log(secondaryTimer + "s secondary timer started for state: " + name);
            this.mSecondaryTimerState = name;
            this.mPreviousState = name;
            this.mIsSecondaryTimerActive = true;
            long j = ((long) secondaryTimer) * 1000;
            this.mSecondaryTimerExpireTimestamp = SystemClock.uptimeMillis() + j;
            sendMessageDelayed(8, iState, j);
        }
        this.mIsPrimaryTimerActive = false;
        transitionTo(getCurrentState());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void transitionToCurrentState() {
        IState iState;
        int dataNetworkType = getDataNetworkType();
        if (dataNetworkType == 20 || (isLte(dataNetworkType) && isNrConnected())) {
            if (!isPhysicalLinkActive() && this.mFeatureFlags.supportNrSaRrcIdle()) {
                iState = this.mNrIdleState;
            } else if (isNrAdvanced()) {
                iState = this.mNrConnectedAdvancedState;
            } else {
                iState = this.mNrConnectedState;
            }
        } else if (isLte(dataNetworkType) && isNrNotRestricted()) {
            if (isPhysicalLinkActive()) {
                iState = this.mLteConnectedState;
            } else {
                iState = this.mIdleState;
            }
        } else {
            iState = this.mLegacyState;
        }
        if (!iState.equals(getCurrentState())) {
            this.mPreviousState = getCurrentState().getName();
            transitionTo(iState);
        } else {
            updateOverrideNetworkType();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTimers() {
        boolean equals;
        if ((this.mPhone.getCachedAllowedNetworkTypesBitmask() & 524288) == 0) {
            log("Reset timers since NR is not allowed.");
            resetAllTimers();
            return;
        }
        String name = getCurrentState().getName();
        IOplusNetworkManager iOplusNetworkManager = (IOplusNetworkManager) OplusTelephonyFactory.getInstance().getFeature(IOplusNetworkManager.DEFAULT, new Object[0]);
        if (iOplusNetworkManager != null && iOplusNetworkManager.isNeedUseNetworktype()) {
            equals = getOverrideNetworkType() == getCurrentOverrideNetworkType();
        } else {
            equals = this.mPrimaryTimerState.equals(name);
        }
        if (this.mIsPrimaryTimerActive && equals) {
            log("Remove primary timer since primary timer state (" + this.mPrimaryTimerState + ") was reestablished.");
            removeMessages(7);
            this.mIsPrimaryTimerActive = false;
            this.mPrimaryTimerState = PhoneConfigurationManager.SSSS;
            transitionToCurrentState();
            return;
        }
        if (this.mIsSecondaryTimerActive && !this.mSecondaryTimerState.equals(name)) {
            log("Remove secondary timer since current state (" + name + ") is no longer secondary timer state (" + this.mSecondaryTimerState + ").");
            removeMessages(8);
            this.mIsSecondaryTimerActive = false;
            this.mSecondaryTimerExpireTimestamp = 0L;
            this.mSecondaryTimerState = PhoneConfigurationManager.SSSS;
            transitionToCurrentState();
            return;
        }
        if (this.mIsPrimaryTimerActive || this.mIsSecondaryTimerActive) {
            if (name.equals("connected_mmwave")) {
                log("Reset timers since state is NR_ADVANCED.");
                resetAllTimers();
                return;
            }
            if ((name.equals(PhoneInternalInterface.REASON_CONNECTED) || name.equals("connected_rrc_idle")) && !this.mPrimaryTimerState.equals("connected_mmwave") && !this.mSecondaryTimerState.equals("connected_mmwave")) {
                log("Reset non-NR advanced timers since state is NR connected/idle");
                resetAllTimers();
                return;
            }
            int dataNetworkType = getDataNetworkType();
            if (isLte(dataNetworkType) || dataNetworkType == 20) {
                return;
            }
            log("Reset timers since 2G and 3G don't need NR timers.");
            resetAllTimers();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetAllTimers() {
        removeMessages(7);
        removeMessages(8);
        this.mIsPrimaryTimerActive = false;
        this.mIsSecondaryTimerActive = false;
        this.mSecondaryTimerExpireTimestamp = 0L;
        this.mPrimaryTimerState = PhoneConfigurationManager.SSSS;
        this.mSecondaryTimerState = PhoneConfigurationManager.SSSS;
        this.mLastShownNrDueToAdvancedBand = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static class OverrideTimerRule {
        final int mOverrideType;
        final Map<String, Integer> mPrimaryTimers = new HashMap();
        final Map<String, Integer> mSecondaryTimers = new HashMap();
        final String mState;

        OverrideTimerRule(String str, int i) {
            this.mState = str;
            this.mOverrideType = i;
        }

        public void addTimer(String str, int i) {
            this.mPrimaryTimers.put(str, Integer.valueOf(i));
        }

        public void addSecondaryTimer(String str, int i) {
            this.mSecondaryTimers.put(str, Integer.valueOf(i));
        }

        public int getTimer(String str) {
            Integer num = this.mPrimaryTimers.get(str);
            if (num == null) {
                num = this.mPrimaryTimers.get("any");
            }
            if (num == null) {
                return 0;
            }
            return num.intValue();
        }

        public int getSecondaryTimer(String str) {
            Integer num = this.mSecondaryTimers.get(str);
            if (num == null) {
                num = this.mSecondaryTimers.get("any");
            }
            if (num == null) {
                return 0;
            }
            return num.intValue();
        }

        public boolean isDefined() {
            return (this.mOverrideType == 0 && this.mPrimaryTimers.isEmpty() && this.mSecondaryTimers.isEmpty()) ? false : true;
        }

        public String toString() {
            return "{mState=" + this.mState + ", mOverrideType=" + TelephonyDisplayInfo.overrideNetworkTypeToString(this.mOverrideType) + ", mPrimaryTimers=" + this.mPrimaryTimers + ", mSecondaryTimers=" + this.mSecondaryTimers + "}";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isNrConnected() {
        return this.mServiceState.getNrState() == 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isNrNotRestricted() {
        return this.mServiceState.getNrState() == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isNrRestricted() {
        return this.mServiceState.getNrState() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isNrAdvanced() {
        return isNrAdvancedForPccFields(this.mRatchetedNrBandwidths, this.mRatchetedNrBands);
    }

    private boolean isNrAdvancedForPccFields(int i, Set<Integer> set) {
        if (this.mNrAdvancedCapablePcoId > 0 && !this.mIsNrAdvancedAllowedByPco) {
            log("isNrAdvanced: not allowed by PCO for PCO ID " + this.mNrAdvancedCapablePcoId);
            return false;
        }
        if (this.mServiceState.getDataRoaming() && !this.mEnableNrAdvancedWhileRoaming) {
            log("isNrAdvanced: false because NR advanced is unavailable while roaming.");
            return false;
        }
        int i2 = this.mNrAdvancedThresholdBandwidth;
        if (i2 <= 0 || i >= i2) {
            return isNrMmwave() || isAdditionalNrAdvancedBand(set);
        }
        log("isNrAdvanced: false because bandwidths=" + i + " does not meet the threshold=" + this.mNrAdvancedThresholdBandwidth);
        return false;
    }

    private boolean isNrMmwave() {
        return this.mServiceState.getNrFrequencyRange() == 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isAdditionalNrAdvancedBand(Set<Integer> set) {
        if (this.mAdditionalNrAdvancedBands.isEmpty() || set.isEmpty()) {
            if (this.mAdditionalNrAdvancedBands.isEmpty()) {
                return false;
            }
            log("isAdditionalNrAdvancedBand: false because bands are empty; configs=" + this.mAdditionalNrAdvancedBands + ", bands=" + set);
            return false;
        }
        new HashSet(this.mAdditionalNrAdvancedBands).retainAll(set);
        return !r0.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isPhysicalLinkActive() {
        return this.mPhysicalLinkStatus == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getPhysicalLinkStatusFromPhysicalChannelConfig() {
        List<PhysicalChannelConfig> list = this.mPhysicalChannelConfigs;
        return (list == null || list.isEmpty() || this.mDoesPccListIndicateIdle) ? 1 : 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getEventName(int i) {
        try {
            return sEvents[i];
        } catch (ArrayIndexOutOfBoundsException unused) {
            return "EVENT_NOT_DEFINED";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isUsingPhysicalChannelConfigForRrcDetection() {
        return this.mIsPhysicalChannelConfig16Supported && !this.mIsUsingUserDataForRrcDetection;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.android.internal.telephony.StateMachine
    public void log(String str) {
        Rlog.d("NetworkTypeController", "[" + this.mPhone.getPhoneId() + "] " + str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.android.internal.telephony.StateMachine
    public void loge(String str) {
        Rlog.e("NetworkTypeController", "[" + this.mPhone.getPhoneId() + "] " + str);
    }

    @Override // com.android.internal.telephony.StateMachine
    public String toString() {
        return "mOverrideTimerRules=" + this.mOverrideTimerRules.toString() + ", mLteEnhancedPattern=" + this.mLteEnhancedPattern + ", mIsPhysicalChannelConfigOn=" + this.mIsPhysicalChannelConfigOn + ", mIsPrimaryTimerActive=" + this.mIsPrimaryTimerActive + ", mIsSecondaryTimerActive=" + this.mIsSecondaryTimerActive + ", mPrimaryTimerState=" + this.mPrimaryTimerState + ", mSecondaryTimerState=" + this.mSecondaryTimerState + ", mPreviousState=" + this.mPreviousState + ", mIsNrAdvanced=" + isNrAdvanced();
    }

    @Override // com.android.internal.telephony.StateMachine
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter, " ");
        indentingPrintWriter.print("NetworkTypeController: ");
        super.dump(fileDescriptor, indentingPrintWriter, strArr);
        indentingPrintWriter.flush();
        indentingPrintWriter.increaseIndent();
        indentingPrintWriter.println("mSubId=" + this.mPhone.getSubId());
        indentingPrintWriter.println("supportNrSaRrcIdle=" + this.mFeatureFlags.supportNrSaRrcIdle());
        indentingPrintWriter.println("mOverrideTimerRules=" + this.mOverrideTimerRules.toString());
        indentingPrintWriter.println("mLteEnhancedPattern=" + this.mLteEnhancedPattern);
        indentingPrintWriter.println("mIsPhysicalChannelConfigOn=" + this.mIsPhysicalChannelConfigOn);
        indentingPrintWriter.println("mIsPrimaryTimerActive=" + this.mIsPrimaryTimerActive);
        indentingPrintWriter.println("mIsSecondaryTimerActive=" + this.mIsSecondaryTimerActive);
        indentingPrintWriter.println("mIsTimerResetEnabledForLegacyStateRrcIdle=" + this.mIsTimerResetEnabledForLegacyStateRrcIdle);
        indentingPrintWriter.println("mLtePlusThresholdBandwidth=" + this.mLtePlusThresholdBandwidth);
        indentingPrintWriter.println("mNrAdvancedThresholdBandwidth=" + this.mNrAdvancedThresholdBandwidth);
        indentingPrintWriter.println("mIncludeLteForNrAdvancedThresholdBandwidth=" + this.mIncludeLteForNrAdvancedThresholdBandwidth);
        indentingPrintWriter.println("mRatchetPccFieldsForSameAnchorNrCell=" + this.mRatchetPccFieldsForSameAnchorNrCell);
        indentingPrintWriter.println("mRatchetedNrBandwidths=" + this.mRatchetedNrBandwidths);
        indentingPrintWriter.println("mAdditionalNrAdvancedBandsList=" + this.mAdditionalNrAdvancedBands);
        indentingPrintWriter.println("mRatchetedNrBands=" + this.mRatchetedNrBands);
        indentingPrintWriter.println("mLastAnchorNrCellId=" + this.mLastAnchorNrCellId);
        indentingPrintWriter.println("mDoesPccListIndicateIdle=" + this.mDoesPccListIndicateIdle);
        indentingPrintWriter.println("mPrimaryTimerState=" + this.mPrimaryTimerState);
        indentingPrintWriter.println("mSecondaryTimerState=" + this.mSecondaryTimerState);
        indentingPrintWriter.println("mPreviousState=" + this.mPreviousState);
        indentingPrintWriter.println("mPhysicalLinkStatus=" + DataUtils.linkStatusToString(this.mPhysicalLinkStatus));
        indentingPrintWriter.println("mIsPhysicalChannelConfig16Supported=" + this.mIsPhysicalChannelConfig16Supported);
        indentingPrintWriter.println("mIsNrAdvancedAllowedByPco=" + this.mIsNrAdvancedAllowedByPco);
        indentingPrintWriter.println("mNrAdvancedCapablePcoId=" + this.mNrAdvancedCapablePcoId);
        indentingPrintWriter.println("mIsUsingUserDataForRrcDetection=" + this.mIsUsingUserDataForRrcDetection);
        indentingPrintWriter.println("mPrimaryCellChangedWhileIdle=" + this.mPrimaryCellChangedWhileIdle);
        indentingPrintWriter.println("mEnableNrAdvancedWhileRoaming=" + this.mEnableNrAdvancedWhileRoaming);
        indentingPrintWriter.println("mIsDeviceIdleMode=" + this.mIsDeviceIdleMode);
        indentingPrintWriter.decreaseIndent();
        indentingPrintWriter.flush();
    }
}
