package com.android.internal.telephony.data;

import android.R;
import androidx.annotation.NonNull;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.PersistableBundle;
import android.provider.DeviceConfig;
import android.telephony.CarrierConfigManager;
import android.telephony.ServiceState;
import android.telephony.SignalStrength;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.data.ApnSetting;
import android.text.TextUtils;
import android.util.ArraySet;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.AndroidUtilIndentingPrintWriter;
import com.android.internal.telephony.DisplayInfoController$$ExternalSyntheticLambda0;
import com.android.internal.telephony.NetworkTypeController$$ExternalSyntheticLambda1;
import com.android.internal.telephony.OplusTelephonyFactory;
import com.android.internal.telephony.Phone;
import com.android.internal.telephony.PhoneConfigurationManager;
import com.android.internal.telephony.data.DataConfigManager;
import com.android.internal.telephony.data.DataNetwork;
import com.android.internal.telephony.data.DataNetworkController;
import com.android.internal.telephony.data.DataRetryManager;
import com.android.internal.telephony.flags.FeatureFlags;
import com.android.telephony.Rlog;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class DataConfigManager extends Handler {
    private static final long REEVALUATE_BOOTSTRAP_SIM_DATA_USAGE_MILLIS = TimeUnit.SECONDS.toMillis(60);

    @NonNull
    private final Map<String, int[]> mAutoDataSwitchNetworkTypeSignalMap;

    @NonNull
    private final Map<String, DataNetwork.NetworkBandwidth> mBandwidthMap;

    @NonNull
    private final Set<Integer> mCapabilitiesExemptFromSingleDataList;

    @NonNull
    private PersistableBundle mCarrierConfig;

    @NonNull
    private final CarrierConfigManager mCarrierConfigManager;

    @NonNull
    private final Set<DataConfigManagerCallback> mDataConfigManagerCallbacks;

    @NonNull
    private final List<DataRetryManager.DataHandoverRetryRule> mDataHandoverRetryRules;

    @NonNull
    private final List<DataRetryManager.DataSetupRetryRule> mDataSetupRetryRules;

    @NonNull
    @CarrierConfigManager.Ims.NetworkType
    private final List<Integer> mEnabledVopsNetworkTypesInNonVops;

    @NonNull
    private final FeatureFlags mFeatureFlags;

    @NonNull
    private final List<DataNetworkController.HandoverRule> mHandoverRuleList;
    private EventFrequency mImsReleaseRequestAnomalyReportThreshold;
    private boolean mIsApnConfigAnomalyReportEnabled;
    private boolean mIsInvalidQnsParamAnomalyReportEnabled;

    @NonNull
    private final String mLogTag;

    @NonNull
    private final Set<Integer> mMeteredApnTypes;

    @NonNull
    private final Map<Integer, Integer> mNetworkCapabilityPriorityMap;
    private int mNetworkConnectingTimeout;
    private int mNetworkDisconnectingTimeout;
    private int mNetworkHandoverTimeout;
    private EventFrequency mNetworkUnwantedAnomalyReportThreshold;

    @NonNull
    private final Phone mPhone;

    @NonNull
    private Resources mResources;

    @NonNull
    private final Set<Integer> mRoamingMeteredApnTypes;

    @NonNull
    private final Set<String> mRoamingUnmeteredNetworkTypes;
    private EventFrequency mSetupDataCallAnomalyReportThreshold;
    private boolean mShouldKeepNetworkUpInNonVops;

    @NonNull
    private final List<Integer> mSingleDataNetworkTypeList;

    @NonNull
    private final Map<String, String> mTcpBufferSizeMap;

    @NonNull
    private final Set<String> mUnmeteredNetworkTypes;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    private @interface DataConfigNetworkType {
    }

    public DataConfigManager(@NonNull Phone phone, @NonNull Looper looper, @NonNull FeatureFlags featureFlags) {
        super(looper);
        this.mDataConfigManagerCallbacks = new ArraySet();
        this.mCarrierConfig = null;
        this.mResources = null;
        this.mNetworkCapabilityPriorityMap = new ConcurrentHashMap();
        this.mDataSetupRetryRules = new ArrayList();
        this.mDataHandoverRetryRules = new ArrayList();
        this.mMeteredApnTypes = new HashSet();
        this.mRoamingMeteredApnTypes = new HashSet();
        this.mSingleDataNetworkTypeList = new ArrayList();
        this.mCapabilitiesExemptFromSingleDataList = new HashSet();
        this.mUnmeteredNetworkTypes = new HashSet();
        this.mRoamingUnmeteredNetworkTypes = new HashSet();
        this.mBandwidthMap = new ConcurrentHashMap();
        this.mTcpBufferSizeMap = new ConcurrentHashMap();
        this.mHandoverRuleList = new ArrayList();
        this.mShouldKeepNetworkUpInNonVops = false;
        this.mEnabledVopsNetworkTypesInNonVops = new ArrayList();
        this.mAutoDataSwitchNetworkTypeSignalMap = new ConcurrentHashMap();
        this.mPhone = phone;
        this.mFeatureFlags = featureFlags;
        this.mLogTag = "DCM-" + phone.getPhoneId();
        log("DataConfigManager created.");
        CarrierConfigManager carrierConfigManager = (CarrierConfigManager) phone.getContext().getSystemService(CarrierConfigManager.class);
        this.mCarrierConfigManager = carrierConfigManager;
        carrierConfigManager.registerCarrierConfigChangeListener(new DisplayInfoController$$ExternalSyntheticLambda0(), new CarrierConfigManager.CarrierConfigChangeListener() { // from class: com.android.internal.telephony.data.DataConfigManager$$ExternalSyntheticLambda0
            @Override // android.telephony.CarrierConfigManager.CarrierConfigChangeListener
            public final void onCarrierConfigChanged(int i, int i2, int i3, int i4) {
                DataConfigManager.this.lambda$new$0(i, i2, i3, i4);
            }
        });
        DeviceConfig.addOnPropertiesChangedListener("telephony", new DisplayInfoController$$ExternalSyntheticLambda0(), new DeviceConfig.OnPropertiesChangedListener() { // from class: com.android.internal.telephony.data.DataConfigManager$$ExternalSyntheticLambda1
            public final void onPropertiesChanged(DeviceConfig.Properties properties) {
                DataConfigManager.this.lambda$new$1(properties);
            }
        });
        updateCarrierConfig();
        updateDeviceConfig();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(int i, int i2, int i3, int i4) {
        if (i == this.mPhone.getPhoneId()) {
            sendEmptyMessage(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(DeviceConfig.Properties properties) {
        if (TextUtils.equals("telephony", properties.getNamespace())) {
            sendEmptyMessage(2);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static class DataConfigManagerCallback extends DataCallback {
        public void onCarrierConfigChanged() {
        }

        public void onDeviceConfigChanged() {
        }

        public DataConfigManagerCallback(@NonNull Executor executor) {
            super(executor);
        }
    }

    public void registerCallback(@NonNull DataConfigManagerCallback dataConfigManagerCallback) {
        this.mDataConfigManagerCallbacks.add(dataConfigManagerCallback);
    }

    public void unregisterCallback(@NonNull DataConfigManagerCallback dataConfigManagerCallback) {
        this.mDataConfigManagerCallbacks.remove(dataConfigManagerCallback);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            log("EVENT_CARRIER_CONFIG_CHANGED");
            updateCarrierConfig();
            this.mDataConfigManagerCallbacks.forEach(new Consumer() { // from class: com.android.internal.telephony.data.DataConfigManager$$ExternalSyntheticLambda11
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    DataConfigManager.lambda$handleMessage$2((DataConfigManager.DataConfigManagerCallback) obj);
                }
            });
        } else if (i == 2) {
            log("EVENT_DEVICE_CONFIG_CHANGED");
            updateDeviceConfig();
            this.mDataConfigManagerCallbacks.forEach(new Consumer() { // from class: com.android.internal.telephony.data.DataConfigManager$$ExternalSyntheticLambda12
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    DataConfigManager.lambda$handleMessage$3((DataConfigManager.DataConfigManagerCallback) obj);
                }
            });
        } else {
            loge("Unexpected message " + message.what);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$handleMessage$2(final DataConfigManagerCallback dataConfigManagerCallback) {
        Objects.requireNonNull(dataConfigManagerCallback);
        dataConfigManagerCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataConfigManager$$ExternalSyntheticLambda20
            @Override // java.lang.Runnable
            public final void run() {
                DataConfigManager.DataConfigManagerCallback.this.onCarrierConfigChanged();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$handleMessage$3(final DataConfigManagerCallback dataConfigManagerCallback) {
        Objects.requireNonNull(dataConfigManagerCallback);
        dataConfigManagerCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataConfigManager$$ExternalSyntheticLambda22
            @Override // java.lang.Runnable
            public final void run() {
                DataConfigManager.DataConfigManagerCallback.this.onDeviceConfigChanged();
            }
        });
    }

    private void updateDeviceConfig() {
        DeviceConfig.Properties properties = DeviceConfig.getProperties("telephony", new String[0]);
        this.mImsReleaseRequestAnomalyReportThreshold = parseSlidingWindowCounterThreshold(properties.getString("anomaly_ims_release_request", (String) null), 0L, 2);
        this.mNetworkUnwantedAnomalyReportThreshold = parseSlidingWindowCounterThreshold(properties.getString("anomaly_network_unwanted", (String) null), 0L, 12);
        this.mSetupDataCallAnomalyReportThreshold = parseSlidingWindowCounterThreshold(properties.getString("anomaly_setup_data_call_failure", (String) null), 0L, 12);
        this.mIsInvalidQnsParamAnomalyReportEnabled = properties.getBoolean("anomaly_qns_param", false);
        this.mNetworkConnectingTimeout = properties.getInt("anomaly_network_connecting_timeout", 300000);
        this.mNetworkDisconnectingTimeout = properties.getInt("anomaly_network_disconnecting_timeout", 300000);
        this.mNetworkHandoverTimeout = properties.getInt("anomaly_network_handover_timeout", 300000);
        this.mIsApnConfigAnomalyReportEnabled = properties.getBoolean("anomaly_apn_config_enabled", false);
    }

    public boolean isConfigCarrierSpecific() {
        return this.mCarrierConfig.getBoolean("carrier_config_applied_bool");
    }

    private void updateCarrierConfig() {
        CarrierConfigManager carrierConfigManager = this.mCarrierConfigManager;
        if (carrierConfigManager != null) {
            this.mCarrierConfig = carrierConfigManager.getConfigForSubId(this.mPhone.getSubId());
        }
        if (this.mCarrierConfig == null) {
            this.mCarrierConfig = CarrierConfigManager.getDefaultConfig();
        }
        this.mResources = SubscriptionManager.getResourcesForSubId(this.mPhone.getContext(), this.mPhone.getSubId());
        updateNetworkCapabilityPriority();
        updateDataRetryRules();
        updateMeteredApnTypes();
        updateSingleDataNetworkTypeAndCapabilityExemption();
        updateVopsConfig();
        updateUnmeteredNetworkTypes();
        updateBandwidths();
        updateTcpBuffers();
        updateHandoverRules();
        updateAutoDataSwitchConfig();
        ((IOplusDataConfigManager) OplusTelephonyFactory.getFeatureFromCache(this.mPhone.getPhoneId(), IOplusDataConfigManager.DEFAULT)).updateExtendConfig(this.mCarrierConfig);
        StringBuilder sb = new StringBuilder();
        sb.append("Carrier config updated. Config is ");
        sb.append(isConfigCarrierSpecific() ? PhoneConfigurationManager.SSSS : "not ");
        sb.append("carrier specific.");
        log(sb.toString());
    }

    private void updateNetworkCapabilityPriority() {
        synchronized (this) {
            try {
                this.mNetworkCapabilityPriorityMap.clear();
                String[] stringArray = this.mCarrierConfig.getStringArray("telephony_network_capability_priorities_string_array");
                if (stringArray != null) {
                    for (String str : stringArray) {
                        String upperCase = str.trim().toUpperCase(Locale.ROOT);
                        String[] split = upperCase.split(":");
                        if (split.length != 2) {
                            loge("Invalid config \"" + upperCase + "\"");
                        } else {
                            int networkCapabilityFromString = DataUtils.getNetworkCapabilityFromString(split[0]);
                            if (networkCapabilityFromString < 0) {
                                loge("Invalid config \"" + upperCase + "\"");
                            } else {
                                this.mNetworkCapabilityPriorityMap.put(Integer.valueOf(networkCapabilityFromString), Integer.valueOf(Integer.parseInt(split[1])));
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int getNetworkCapabilityPriority(int i) {
        if (this.mNetworkCapabilityPriorityMap.containsKey(Integer.valueOf(i))) {
            return this.mNetworkCapabilityPriorityMap.get(Integer.valueOf(i)).intValue();
        }
        return 0;
    }

    private void updateDataRetryRules() {
        synchronized (this) {
            this.mDataSetupRetryRules.clear();
            String[] stringArray = this.mCarrierConfig.getStringArray("telephony_data_setup_retry_rules_string_array");
            if (stringArray != null) {
                for (String str : stringArray) {
                    try {
                        this.mDataSetupRetryRules.add(new DataRetryManager.DataSetupRetryRule(str));
                    } catch (IllegalArgumentException e) {
                        loge("updateDataRetryRules: " + e.getMessage());
                    }
                }
            }
            this.mDataHandoverRetryRules.clear();
            String[] stringArray2 = this.mCarrierConfig.getStringArray("telephony_data_handover_retry_rules_string_array");
            if (stringArray2 != null) {
                for (String str2 : stringArray2) {
                    try {
                        this.mDataHandoverRetryRules.add(new DataRetryManager.DataHandoverRetryRule(str2));
                    } catch (IllegalArgumentException e2) {
                        loge("updateDataRetryRules: " + e2.getMessage());
                    }
                }
            }
        }
    }

    @NonNull
    public List<DataRetryManager.DataSetupRetryRule> getDataSetupRetryRules() {
        return Collections.unmodifiableList(this.mDataSetupRetryRules);
    }

    @NonNull
    public List<DataRetryManager.DataHandoverRetryRule> getDataHandoverRetryRules() {
        return Collections.unmodifiableList(this.mDataHandoverRetryRules);
    }

    public boolean isDataRoamingEnabledByDefault() {
        return this.mCarrierConfig.getBoolean("carrier_default_data_roaming_enabled_bool");
    }

    private void updateMeteredApnTypes() {
        synchronized (this) {
            try {
                this.mMeteredApnTypes.clear();
                String[] stringArray = this.mCarrierConfig.getStringArray("carrier_metered_apn_types_strings");
                if (stringArray != null) {
                    Stream map = Arrays.stream(stringArray).map(new Function() { // from class: com.android.internal.telephony.data.DataConfigManager$$ExternalSyntheticLambda18
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return Integer.valueOf(ApnSetting.getApnTypeInt((String) obj));
                        }
                    });
                    final Set<Integer> set = this.mMeteredApnTypes;
                    Objects.requireNonNull(set);
                    map.forEach(new Consumer() { // from class: com.android.internal.telephony.data.DataConfigManager$$ExternalSyntheticLambda19
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            set.add((Integer) obj);
                        }
                    });
                }
                this.mRoamingMeteredApnTypes.clear();
                String[] stringArray2 = this.mCarrierConfig.getStringArray("carrier_metered_roaming_apn_types_strings");
                if (stringArray2 != null) {
                    Stream map2 = Arrays.stream(stringArray2).map(new Function() { // from class: com.android.internal.telephony.data.DataConfigManager$$ExternalSyntheticLambda18
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return Integer.valueOf(ApnSetting.getApnTypeInt((String) obj));
                        }
                    });
                    final Set<Integer> set2 = this.mRoamingMeteredApnTypes;
                    Objects.requireNonNull(set2);
                    map2.forEach(new Consumer() { // from class: com.android.internal.telephony.data.DataConfigManager$$ExternalSyntheticLambda19
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            set2.add((Integer) obj);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NonNull
    public Set<Integer> getMeteredNetworkCapabilities(boolean z) {
        Set set = (Set) (z ? this.mRoamingMeteredApnTypes : this.mMeteredApnTypes).stream().map(new DataConfigManager$$ExternalSyntheticLambda14()).filter(new Predicate() { // from class: com.android.internal.telephony.data.DataConfigManager$$ExternalSyntheticLambda15
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$getMeteredNetworkCapabilities$4;
                lambda$getMeteredNetworkCapabilities$4 = DataConfigManager.lambda$getMeteredNetworkCapabilities$4((Integer) obj);
                return lambda$getMeteredNetworkCapabilities$4;
            }
        }).collect(Collectors.toSet());
        if (this.mFeatureFlags.meteredEmbbUrlcc()) {
            set.add(35);
            set.add(34);
        }
        return Collections.unmodifiableSet(set);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getMeteredNetworkCapabilities$4(Integer num) {
        return num.intValue() >= 0;
    }

    public boolean isTetheringProfileDisabledForRoaming() {
        return this.mCarrierConfig.getBoolean("disable_dun_apn_while_roaming_with_preset_apn_bool");
    }

    public boolean isMeteredCapability(int i, boolean z) {
        return getMeteredNetworkCapabilities(z).contains(Integer.valueOf(i));
    }

    public boolean isAnyMeteredCapability(@NonNull int[] iArr, final boolean z) {
        return Arrays.stream(iArr).boxed().anyMatch(new Predicate() { // from class: com.android.internal.telephony.data.DataConfigManager$$ExternalSyntheticLambda13
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$isAnyMeteredCapability$5;
                lambda$isAnyMeteredCapability$5 = DataConfigManager.this.lambda$isAnyMeteredCapability$5(z, (Integer) obj);
                return lambda$isAnyMeteredCapability$5;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$isAnyMeteredCapability$5(boolean z, Integer num) {
        return isMeteredCapability(num.intValue(), z);
    }

    public boolean shouldUseDataActivityForRrcDetection() {
        return this.mCarrierConfig.getBoolean("lte_endc_using_user_data_for_rrc_detection_bool");
    }

    private void updateSingleDataNetworkTypeAndCapabilityExemption() {
        synchronized (this) {
            try {
                this.mSingleDataNetworkTypeList.clear();
                this.mCapabilitiesExemptFromSingleDataList.clear();
                int[] intArray = this.mCarrierConfig.getIntArray("only_single_dc_allowed_int_array");
                if (intArray != null) {
                    IntStream stream = Arrays.stream(intArray);
                    List<Integer> list = this.mSingleDataNetworkTypeList;
                    Objects.requireNonNull(list);
                    stream.forEach(new DataConfigManager$$ExternalSyntheticLambda21(list));
                }
                int[] intArray2 = this.mCarrierConfig.getIntArray("capabilities_exempt_from_single_dc_check_int_array");
                if (intArray2 != null) {
                    IntStream stream2 = Arrays.stream(intArray2);
                    Set<Integer> set = this.mCapabilitiesExemptFromSingleDataList;
                    Objects.requireNonNull(set);
                    stream2.forEach(new NetworkTypeController$$ExternalSyntheticLambda1(set));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private synchronized void updateVopsConfig() {
        this.mShouldKeepNetworkUpInNonVops = this.mCarrierConfig.getBoolean("ims.keep_pdn_up_in_no_vops_bool");
        int[] intArray = this.mCarrierConfig.getIntArray("ims.ims_pdn_enabled_in_no_vops_support_int_array");
        if (intArray != null) {
            IntStream stream = Arrays.stream(intArray);
            List<Integer> list = this.mEnabledVopsNetworkTypesInNonVops;
            Objects.requireNonNull(list);
            stream.forEach(new DataConfigManager$$ExternalSyntheticLambda21(list));
        }
    }

    @NonNull
    public List<Integer> getNetworkTypesOnlySupportSingleDataNetwork() {
        return Collections.unmodifiableList(this.mSingleDataNetworkTypeList);
    }

    @NonNull
    public Set<Integer> getCapabilitiesExemptFromSingleDataNetwork() {
        return Collections.unmodifiableSet(this.mCapabilitiesExemptFromSingleDataList);
    }

    public boolean shouldKeepNetworkUpInNonVops(int i) {
        return this.mShouldKeepNetworkUpInNonVops || allowBringUpNetworkInNonVops(i);
    }

    public boolean allowBringUpNetworkInNonVops(int i) {
        if (this.mFeatureFlags.allowMmtelInNonVops()) {
            return this.mEnabledVopsNetworkTypesInNonVops.contains(Integer.valueOf(i != 1 ? i == 5 ? 1 : -1 : 0));
        }
        return false;
    }

    public boolean isPingTestBeforeAutoDataSwitchRequired() {
        return this.mResources.getBoolean(R.bool.config_allowSeamlessRotationDespiteNavBarMoving);
    }

    public boolean isTempNotMeteredSupportedByCarrier() {
        return this.mCarrierConfig.getBoolean("network_temp_not_metered_supported_bool");
    }

    private void updateUnmeteredNetworkTypes() {
        synchronized (this) {
            try {
                this.mUnmeteredNetworkTypes.clear();
                String[] stringArray = this.mCarrierConfig.getStringArray("unmetered_network_types_string_array");
                if (stringArray != null) {
                    this.mUnmeteredNetworkTypes.addAll(Arrays.asList(stringArray));
                }
                this.mRoamingUnmeteredNetworkTypes.clear();
                String[] stringArray2 = this.mCarrierConfig.getStringArray("roaming_unmetered_network_types_string_array");
                if (stringArray2 != null) {
                    this.mRoamingUnmeteredNetworkTypes.addAll(Arrays.asList(stringArray2));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean isNetworkTypeUnmetered(@NonNull TelephonyDisplayInfo telephonyDisplayInfo, @NonNull ServiceState serviceState) {
        String dataConfigNetworkType = getDataConfigNetworkType(telephonyDisplayInfo);
        if (serviceState.getDataRoaming()) {
            return this.mRoamingUnmeteredNetworkTypes.contains(dataConfigNetworkType);
        }
        return this.mUnmeteredNetworkTypes.contains(dataConfigNetworkType);
    }

    private void updateBandwidths() {
        synchronized (this) {
            try {
                this.mBandwidthMap.clear();
                String[] stringArray = this.mCarrierConfig.getStringArray("bandwidth_string_array");
                boolean z = this.mCarrierConfig.getBoolean("bandwidth_nr_nsa_use_lte_value_for_uplink_bool");
                if (stringArray != null) {
                    for (String str : stringArray) {
                        String[] split = str.split(":");
                        if (split.length != 2) {
                            loge("Invalid bandwidth: " + str);
                        } else {
                            String[] split2 = split[1].split(",");
                            if (split2.length != 2) {
                                loge("Invalid bandwidth values: " + Arrays.toString(split2));
                            } else {
                                try {
                                    int parseInt = Integer.parseInt(split2[0]);
                                    int parseInt2 = Integer.parseInt(split2[1]);
                                    if (z && split[0].startsWith("NR")) {
                                        parseInt2 = this.mBandwidthMap.get("LTE").uplinkBandwidthKbps;
                                    }
                                    this.mBandwidthMap.put(split[0], new DataNetwork.NetworkBandwidth(parseInt, parseInt2));
                                } catch (NumberFormatException e) {
                                    loge("Exception parsing bandwidth values for network type " + split[0] + ": " + e);
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NonNull
    public DataNetwork.NetworkBandwidth getBandwidthForNetworkType(@NonNull TelephonyDisplayInfo telephonyDisplayInfo) {
        DataNetwork.NetworkBandwidth networkBandwidth = this.mBandwidthMap.get(getDataConfigNetworkType(telephonyDisplayInfo));
        return networkBandwidth != null ? networkBandwidth : new DataNetwork.NetworkBandwidth(14, 14);
    }

    @CarrierConfigManager.SATELLITE_DATA_SUPPORT_MODE
    public int getSatelliteDataSupportMode() {
        return this.mCarrierConfig.getInt("satellite_data_support_mode_int");
    }

    public boolean shouldResetDataThrottlingWhenTacChanges() {
        return this.mCarrierConfig.getBoolean("unthrottle_data_retry_when_tac_changes_bool");
    }

    public String getDataServicePackageName() {
        return this.mCarrierConfig.getString("carrier_data_service_wwan_package_override_string");
    }

    public int getDefaultMtu() {
        return this.mCarrierConfig.getInt("default_mtu_int");
    }

    public long getEsimBootStrapMaxDataLimitBytes() {
        return this.mResources.getInteger(R.integer.config_nightDisplayColorTemperatureMax);
    }

    public long getReevaluateBootstrapSimDataUsageMillis() {
        long integer = this.mResources.getInteger(R.integer.kg_selector_gravity);
        return integer <= 0 ? REEVALUATE_BOOTSTRAP_SIM_DATA_USAGE_MILLIS : integer;
    }

    private void updateTcpBuffers() {
        synchronized (this) {
            try {
                this.mTcpBufferSizeMap.clear();
                String[] stringArray = this.mResources.getStringArray(R.array.required_apps_managed_user);
                if (stringArray != null) {
                    for (String str : stringArray) {
                        String[] split = str.split(":");
                        if (split.length != 2) {
                            loge("Invalid TCP buffer sizes entry: " + str);
                        } else if (split[1].split(",").length != 6) {
                            loge("Invalid TCP buffer sizes for " + split[0] + ": " + split[1]);
                        } else {
                            this.mTcpBufferSizeMap.put(split[0], split[1]);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NonNull
    public EventFrequency getAnomalySetupDataCallThreshold() {
        return this.mSetupDataCallAnomalyReportThreshold;
    }

    @NonNull
    public EventFrequency getAnomalyNetworkUnwantedThreshold() {
        return this.mNetworkUnwantedAnomalyReportThreshold;
    }

    @NonNull
    public EventFrequency getAnomalyImsReleaseRequestThreshold() {
        return this.mImsReleaseRequestAnomalyReportThreshold;
    }

    public boolean isInvalidQnsParamAnomalyReportEnabled() {
        return this.mIsInvalidQnsParamAnomalyReportEnabled;
    }

    public int getAnomalyNetworkConnectingTimeoutMs() {
        return this.mNetworkConnectingTimeout;
    }

    public int getAnomalyNetworkDisconnectingTimeoutMs() {
        return this.mNetworkDisconnectingTimeout;
    }

    public int getNetworkHandoverTimeoutMs() {
        return this.mNetworkHandoverTimeout;
    }

    public boolean isApnConfigAnomalyReportEnabled() {
        return this.mIsApnConfigAnomalyReportEnabled;
    }

    private void updateAutoDataSwitchConfig() {
        synchronized (this) {
            try {
                this.mAutoDataSwitchNetworkTypeSignalMap.clear();
                PersistableBundle persistableBundle = this.mCarrierConfig.getPersistableBundle("auto_data_switch_rat_signal_score_string_bundle");
                String[] strArr = {"GPRS", "EDGE", "UMTS", "CDMA", "1xRTT", "EvDo_0", "EvDo_A", "HSDPA", "HSUPA", "HSPA", "EvDo_B", "eHRPD", "iDEN", "LTE", "LTE_CA", "HSPA+", "GSM", "TD_SCDMA", "NR_NSA", "NR_NSA_MMWAVE", "NR_SA", "NR_SA_MMWAVE"};
                if (persistableBundle != null) {
                    for (int i = 0; i < 22; i++) {
                        String str = strArr[i];
                        int[] intArray = persistableBundle.getIntArray(str);
                        if (intArray == null || intArray.length != 5) {
                            loge("Auto switch score table should specify 5 signal strength for network type " + str);
                        } else {
                            int i2 = 0;
                            while (true) {
                                if (i2 >= intArray.length) {
                                    break;
                                }
                                if (intArray[i2] < 0) {
                                    loge("Auto switch score must not < 0 for network type " + str);
                                    break;
                                }
                                if (i2 == intArray.length - 1) {
                                    this.mAutoDataSwitchNetworkTypeSignalMap.put(str, intArray);
                                }
                                i2++;
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int getAutoDataSwitchScore(@NonNull TelephonyDisplayInfo telephonyDisplayInfo, @NonNull SignalStrength signalStrength) {
        int[] iArr = this.mAutoDataSwitchNetworkTypeSignalMap.get(getDataConfigNetworkType(telephonyDisplayInfo));
        if (iArr != null) {
            return iArr[signalStrength.getLevel()];
        }
        return 0;
    }

    public int getAutoDataSwitchScoreTolerance() {
        return this.mResources.getInteger(R.integer.button_pressed_animation_duration);
    }

    public boolean doesAutoDataSwitchAllowRoaming() {
        return this.mResources.getBoolean(R.bool.config_allowPriorityVibrationsInLowPowerMode);
    }

    public int getAutoDataSwitchValidationMaxRetry() {
        return this.mResources.getInteger(R.integer.config_MaxConcurrentDownloadsAllowed);
    }

    public long getAutoDataSwitchAvailabilityStabilityTimeThreshold() {
        return ((IOplusDataConfigManager) OplusTelephonyFactory.getFeatureFromCache(this.mPhone.getPhoneId(), IOplusDataConfigManager.DEFAULT)).getAutoDataSwitchAvailabilityStabilityTimeThreshold();
    }

    public long getAutoDataSwitchPerformanceStabilityTimeThreshold() {
        return this.mResources.getInteger(R.integer.button_pressed_animation_delay);
    }

    @NonNull
    public String getTcpConfigString(@NonNull TelephonyDisplayInfo telephonyDisplayInfo) {
        String str = this.mTcpBufferSizeMap.get(getDataConfigNetworkType(telephonyDisplayInfo));
        return TextUtils.isEmpty(str) ? getDefaultTcpConfigString() : str;
    }

    @NonNull
    public String getDefaultTcpConfigString() {
        return this.mResources.getString(R.string.expires_on);
    }

    public long getImsDeregistrationDelay() {
        return this.mResources.getInteger(R.integer.config_lidOpenRotation);
    }

    public boolean shouldPersistIwlanDataNetworksWhenDataServiceRestarted() {
        return this.mResources.getBoolean(17891992);
    }

    public boolean isIwlanHandoverPolicyEnabled() {
        return this.mResources.getBoolean(17891728);
    }

    public boolean isImsDelayTearDownUntilVoiceCallEndEnabled() {
        return this.mCarrierConfig.getBoolean("delay_ims_tear_down_until_call_end_bool");
    }

    @DataNetwork.BandwidthEstimationSource
    public int getBandwidthEstimateSource() {
        char c;
        String string = this.mResources.getString(R.string.config_dozeLongPressSensorType);
        int hashCode = string.hashCode();
        if (hashCode == -1217242519) {
            if (string.equals("carrier_config")) {
                c = 1;
            }
            c = 65535;
        } else if (hashCode != 104069930) {
            if (hashCode == 203019122 && string.equals("bandwidth_estimator")) {
                c = 2;
            }
            c = 65535;
        } else {
            if (string.equals("modem")) {
                c = 0;
            }
            c = 65535;
        }
        if (c == 0) {
            return 1;
        }
        if (c == 1) {
            return 2;
        }
        if (c == 2) {
            return 3;
        }
        loge("Invalid bandwidth estimation source config: " + string);
        return 0;
    }

    @NonNull
    private static String getDataConfigNetworkType(@NonNull TelephonyDisplayInfo telephonyDisplayInfo) {
        int networkType = telephonyDisplayInfo.getNetworkType();
        int overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
        if (overrideNetworkType == 1 || overrideNetworkType == 2) {
            return "LTE_CA";
        }
        if (overrideNetworkType == 3) {
            return "NR_NSA";
        }
        if (overrideNetworkType != 5) {
            return networkTypeToDataConfigNetworkType(networkType);
        }
        if (networkType == 20) {
            return "NR_SA_MMWAVE";
        }
        return "NR_NSA_MMWAVE";
    }

    private void updateHandoverRules() {
        synchronized (this) {
            this.mHandoverRuleList.clear();
            String[] stringArray = this.mCarrierConfig.getStringArray("iwlan_handover_policy_string_array");
            if (stringArray != null) {
                for (String str : stringArray) {
                    try {
                        this.mHandoverRuleList.add(new DataNetworkController.HandoverRule(str));
                    } catch (IllegalArgumentException e) {
                        loge("updateHandoverRules: " + e.getMessage());
                    }
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static class EventFrequency {
        public final int eventNumOccurrence;
        public final long timeWindow;

        public EventFrequency(long j, int i) {
            this.timeWindow = j;
            this.eventNumOccurrence = i;
        }

        public String toString() {
            return String.format("EventFrequency=[timeWindow=%d, eventNumOccurrence=%d]", Long.valueOf(this.timeWindow), Integer.valueOf(this.eventNumOccurrence));
        }
    }

    @VisibleForTesting
    public EventFrequency parseSlidingWindowCounterThreshold(String str, long j, int i) {
        EventFrequency eventFrequency = new EventFrequency(j, i);
        if (TextUtils.isEmpty(str)) {
            return eventFrequency;
        }
        String[] split = str.split(",");
        if (split.length != 2) {
            loge("Invalid format: " + str + "Format should be in \"time window in ms,occurrences\". Using default instead.");
            return eventFrequency;
        }
        try {
            try {
                return new EventFrequency(Long.parseLong(split[0].trim()), Integer.parseInt(split[1].trim()));
            } catch (NumberFormatException e) {
                this.loge("Exception parsing SlidingWindow occurrence as integer " + split[1] + ": " + e);
                return eventFrequency;
            }
        } catch (NumberFormatException e2) {
            loge("Exception parsing SlidingWindow window span " + split[0] + ": " + e2);
            return eventFrequency;
        }
    }

    @NonNull
    public List<DataNetworkController.HandoverRule> getHandoverRules() {
        return Collections.unmodifiableList(this.mHandoverRuleList);
    }

    public long getRetrySetupAfterDisconnectMillis() {
        return this.mCarrierConfig.getLong("carrier_data_call_apn_retry_after_disconnect_long");
    }

    @NonNull
    private static String networkTypeToDataConfigNetworkType(int i) {
        switch (i) {
            case 1:
                return "GPRS";
            case 2:
                return "EDGE";
            case 3:
                return "UMTS";
            case 4:
                return "CDMA";
            case 5:
                return "EvDo_0";
            case 6:
                return "EvDo_A";
            case 7:
                return "1xRTT";
            case 8:
                return "HSDPA";
            case 9:
                return "HSUPA";
            case 10:
                return "HSPA";
            case 11:
                return "iDEN";
            case 12:
                return "EvDo_B";
            case 13:
                return "LTE";
            case 14:
                return "eHRPD";
            case 15:
                return "HSPA+";
            case 16:
                return "GSM";
            case 17:
                return "TD_SCDMA";
            case 18:
                return "IWLAN";
            case 19:
                return "LTE_CA";
            case 20:
                return "NR_SA";
            default:
                return PhoneConfigurationManager.SSSS;
        }
    }

    @NonNull
    public long[] getDataStallRecoveryDelayMillis() {
        return this.mCarrierConfig.getLongArray("data_stall_recovery_timers_long_array");
    }

    @NonNull
    public boolean[] getDataStallRecoveryShouldSkipArray() {
        return this.mCarrierConfig.getBooleanArray("data_stall_recovery_should_skip_bool_array");
    }

    @NonNull
    public String getDefaultPreferredApn() {
        return TextUtils.emptyIfNull(this.mCarrierConfig.getString("default_preferred_apn_name_string"));
    }

    public int getNrAdvancedCapablePcoId() {
        return this.mCarrierConfig.getInt("nr_advanced_capable_pco_id_int");
    }

    @NonNull
    public List<Integer> getAllowedInitialAttachApnTypes() {
        String[] stringArray = this.mCarrierConfig.getStringArray("allowed_initial_attach_apn_types_string_array");
        if (stringArray != null) {
            return (List) Arrays.stream(stringArray).map(new Function() { // from class: com.android.internal.telephony.data.DataConfigManager$$ExternalSyntheticLambda16
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return Integer.valueOf(ApnSetting.getApnTypesBitmaskFromString((String) obj));
                }
            }).collect(Collectors.toList());
        }
        return Collections.emptyList();
    }

    public boolean isEnhancedIwlanHandoverCheckEnabled() {
        return this.mResources.getBoolean(17891731);
    }

    public boolean allowClearInitialAttachDataProfile() {
        return this.mResources.getBoolean(R.bool.config_allowDisablingAssistDisclosure);
    }

    public boolean shouldHonorRetryTimerForEmergencyNetworkRequest() {
        return this.mResources.getBoolean(17891759);
    }

    public Set<Integer> getForcedCellularTransportCapabilities() {
        return (Set) Arrays.stream(this.mResources.getStringArray(R.array.config_toastCrossUserPackages)).map(new DataConfigManager$$ExternalSyntheticLambda17()).collect(Collectors.toSet());
    }

    public boolean isForceIwlanMmsFeatureEnabled() {
        return this.mResources.getBoolean(17891999);
    }

    private void log(@NonNull String str) {
        Rlog.d(this.mLogTag, str);
    }

    private void loge(@NonNull String str) {
        Rlog.e(this.mLogTag, str);
    }

    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        final AndroidUtilIndentingPrintWriter androidUtilIndentingPrintWriter = new AndroidUtilIndentingPrintWriter(printWriter, "  ");
        androidUtilIndentingPrintWriter.println(DataConfigManager.class.getSimpleName() + "-" + this.mPhone.getPhoneId() + ":");
        androidUtilIndentingPrintWriter.increaseIndent();
        StringBuilder sb = new StringBuilder();
        sb.append("isConfigCarrierSpecific=");
        sb.append(isConfigCarrierSpecific());
        androidUtilIndentingPrintWriter.println(sb.toString());
        androidUtilIndentingPrintWriter.println("Network capability priority:");
        androidUtilIndentingPrintWriter.increaseIndent();
        this.mNetworkCapabilityPriorityMap.forEach(new BiConsumer() { // from class: com.android.internal.telephony.data.DataConfigManager$$ExternalSyntheticLambda2
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                DataConfigManager.lambda$dump$6(AndroidUtilIndentingPrintWriter.this, (Integer) obj, (Integer) obj2);
            }
        });
        androidUtilIndentingPrintWriter.decreaseIndent();
        androidUtilIndentingPrintWriter.println();
        androidUtilIndentingPrintWriter.println("Data setup retry rules:");
        androidUtilIndentingPrintWriter.increaseIndent();
        this.mDataSetupRetryRules.forEach(new DataConfigManager$$ExternalSyntheticLambda4(androidUtilIndentingPrintWriter));
        androidUtilIndentingPrintWriter.decreaseIndent();
        androidUtilIndentingPrintWriter.println("isIwlanHandoverPolicyEnabled=" + isIwlanHandoverPolicyEnabled());
        androidUtilIndentingPrintWriter.println("Data handover retry rules:");
        androidUtilIndentingPrintWriter.increaseIndent();
        this.mDataHandoverRetryRules.forEach(new DataConfigManager$$ExternalSyntheticLambda5(androidUtilIndentingPrintWriter));
        androidUtilIndentingPrintWriter.decreaseIndent();
        androidUtilIndentingPrintWriter.println("shouldHonorRetryTimerForEmergencyNetworkRequest=" + shouldHonorRetryTimerForEmergencyNetworkRequest());
        androidUtilIndentingPrintWriter.println("mSetupDataCallAnomalyReport=" + this.mSetupDataCallAnomalyReportThreshold);
        androidUtilIndentingPrintWriter.println("mNetworkUnwantedAnomalyReport=" + this.mNetworkUnwantedAnomalyReportThreshold);
        androidUtilIndentingPrintWriter.println("mImsReleaseRequestAnomalyReport=" + this.mImsReleaseRequestAnomalyReportThreshold);
        androidUtilIndentingPrintWriter.println("mIsInvalidQnsParamAnomalyReportEnabled=" + this.mIsInvalidQnsParamAnomalyReportEnabled);
        androidUtilIndentingPrintWriter.println("mNetworkConnectingTimeout=" + this.mNetworkConnectingTimeout);
        androidUtilIndentingPrintWriter.println("mNetworkDisconnectingTimeout=" + this.mNetworkDisconnectingTimeout);
        androidUtilIndentingPrintWriter.println("mNetworkHandoverTimeout=" + this.mNetworkHandoverTimeout);
        androidUtilIndentingPrintWriter.println("mIsApnConfigAnomalyReportEnabled=" + this.mIsApnConfigAnomalyReportEnabled);
        androidUtilIndentingPrintWriter.println("Auto data switch:");
        androidUtilIndentingPrintWriter.increaseIndent();
        androidUtilIndentingPrintWriter.println("getAutoDataSwitchScoreTolerance=" + getAutoDataSwitchScoreTolerance());
        this.mAutoDataSwitchNetworkTypeSignalMap.forEach(new BiConsumer() { // from class: com.android.internal.telephony.data.DataConfigManager$$ExternalSyntheticLambda6
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                DataConfigManager.lambda$dump$7(AndroidUtilIndentingPrintWriter.this, (String) obj, (int[]) obj2);
            }
        });
        androidUtilIndentingPrintWriter.println("getAutoDataSwitchAvailabilityStabilityTimeThreshold=" + getAutoDataSwitchAvailabilityStabilityTimeThreshold());
        androidUtilIndentingPrintWriter.println("getAutoDataSwitchPerformanceStabilityTimeThreshold=" + getAutoDataSwitchPerformanceStabilityTimeThreshold());
        androidUtilIndentingPrintWriter.println("getAutoDataSwitchValidationMaxRetry=" + getAutoDataSwitchValidationMaxRetry());
        androidUtilIndentingPrintWriter.decreaseIndent();
        androidUtilIndentingPrintWriter.println("Metered APN types=" + ((String) this.mMeteredApnTypes.stream().map(new Function() { // from class: com.android.internal.telephony.data.DataConfigManager$$ExternalSyntheticLambda7
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ApnSetting.getApnTypeString(((Integer) obj).intValue());
            }
        }).collect(Collectors.joining(","))));
        androidUtilIndentingPrintWriter.println("Roaming metered APN types=" + ((String) this.mRoamingMeteredApnTypes.stream().map(new Function() { // from class: com.android.internal.telephony.data.DataConfigManager$$ExternalSyntheticLambda7
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ApnSetting.getApnTypeString(((Integer) obj).intValue());
            }
        }).collect(Collectors.joining(","))));
        androidUtilIndentingPrintWriter.println("Single data network types=" + ((String) this.mSingleDataNetworkTypeList.stream().map(new DataConfigManager$$ExternalSyntheticLambda8()).collect(Collectors.joining(","))));
        androidUtilIndentingPrintWriter.println("Capabilities exempt from single PDN=" + ((String) this.mCapabilitiesExemptFromSingleDataList.stream().map(new DataConfigManager$$ExternalSyntheticLambda3()).collect(Collectors.joining(","))));
        androidUtilIndentingPrintWriter.println("mShouldKeepNetworkUpInNonVops=" + this.mShouldKeepNetworkUpInNonVops);
        androidUtilIndentingPrintWriter.println("mEnabledVopsNetworkTypesInNonVops=" + this.mEnabledVopsNetworkTypesInNonVops);
        androidUtilIndentingPrintWriter.println("isPingTestBeforeAutoDataSwitchRequired=" + isPingTestBeforeAutoDataSwitchRequired());
        androidUtilIndentingPrintWriter.println("Unmetered network types=" + String.join(",", this.mUnmeteredNetworkTypes));
        androidUtilIndentingPrintWriter.println("Roaming unmetered network types=" + String.join(",", this.mRoamingUnmeteredNetworkTypes));
        androidUtilIndentingPrintWriter.println("Bandwidths:");
        androidUtilIndentingPrintWriter.increaseIndent();
        this.mBandwidthMap.forEach(new BiConsumer() { // from class: com.android.internal.telephony.data.DataConfigManager$$ExternalSyntheticLambda9
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                DataConfigManager.lambda$dump$8(AndroidUtilIndentingPrintWriter.this, (String) obj, (DataNetwork.NetworkBandwidth) obj2);
            }
        });
        androidUtilIndentingPrintWriter.decreaseIndent();
        androidUtilIndentingPrintWriter.println("shouldUseDataActivityForRrcDetection=" + shouldUseDataActivityForRrcDetection());
        androidUtilIndentingPrintWriter.println("isTempNotMeteredSupportedByCarrier=" + isTempNotMeteredSupportedByCarrier());
        androidUtilIndentingPrintWriter.println("shouldResetDataThrottlingWhenTacChanges=" + shouldResetDataThrottlingWhenTacChanges());
        androidUtilIndentingPrintWriter.println("Data service package name=" + getDataServicePackageName());
        androidUtilIndentingPrintWriter.println("Default MTU=" + getDefaultMtu());
        androidUtilIndentingPrintWriter.println("TCP buffer sizes by RAT:");
        androidUtilIndentingPrintWriter.increaseIndent();
        this.mTcpBufferSizeMap.forEach(new BiConsumer() { // from class: com.android.internal.telephony.data.DataConfigManager$$ExternalSyntheticLambda10
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                DataConfigManager.lambda$dump$9(AndroidUtilIndentingPrintWriter.this, (String) obj, (String) obj2);
            }
        });
        androidUtilIndentingPrintWriter.decreaseIndent();
        androidUtilIndentingPrintWriter.println("Default TCP buffer sizes=" + getDefaultTcpConfigString());
        androidUtilIndentingPrintWriter.println("getImsDeregistrationDelay=" + getImsDeregistrationDelay());
        androidUtilIndentingPrintWriter.println("shouldPersistIwlanDataNetworksWhenDataServiceRestarted=" + shouldPersistIwlanDataNetworksWhenDataServiceRestarted());
        androidUtilIndentingPrintWriter.println("Bandwidth estimation source=" + this.mResources.getString(R.string.config_dozeLongPressSensorType));
        androidUtilIndentingPrintWriter.println("isImsDelayTearDownUntilVoiceCallEndEnabled=" + isImsDelayTearDownUntilVoiceCallEndEnabled());
        androidUtilIndentingPrintWriter.println("isEnhancedIwlanHandoverCheckEnabled=" + isEnhancedIwlanHandoverCheckEnabled());
        androidUtilIndentingPrintWriter.println("isTetheringProfileDisabledForRoaming=" + isTetheringProfileDisabledForRoaming());
        androidUtilIndentingPrintWriter.println("allowClearInitialAttachDataProfile=" + allowClearInitialAttachDataProfile());
        androidUtilIndentingPrintWriter.println("forcedCellularTransportCapabilities=" + ((String) getForcedCellularTransportCapabilities().stream().map(new DataConfigManager$$ExternalSyntheticLambda3()).collect(Collectors.joining(","))));
        androidUtilIndentingPrintWriter.decreaseIndent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$dump$6(AndroidUtilIndentingPrintWriter androidUtilIndentingPrintWriter, Integer num, Integer num2) {
        androidUtilIndentingPrintWriter.print(DataUtils.networkCapabilityToString(num.intValue()) + ":" + num2 + " ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$dump$7(AndroidUtilIndentingPrintWriter androidUtilIndentingPrintWriter, String str, int[] iArr) {
        androidUtilIndentingPrintWriter.println(str + ":" + Arrays.toString(iArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$dump$8(AndroidUtilIndentingPrintWriter androidUtilIndentingPrintWriter, String str, DataNetwork.NetworkBandwidth networkBandwidth) {
        androidUtilIndentingPrintWriter.println(str + ":" + networkBandwidth);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$dump$9(AndroidUtilIndentingPrintWriter androidUtilIndentingPrintWriter, String str, String str2) {
        androidUtilIndentingPrintWriter.println(str + ":" + str2);
    }
}
