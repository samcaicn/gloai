package com.android.internal.telephony.data;

import androidx.annotation.NonNull;
import android.content.ContentResolver;
import android.content.SharedPreferences;
import android.database.ContentObserver;
import android.internal.telephony.sysprop.TelephonyProperties;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemProperties;
import android.preference.PreferenceManager;
import android.provider.Settings;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.telephony.TelephonyRegistryManager;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.ArraySet;
import com.android.internal.telephony.AndroidUtilIndentingPrintWriter;
import com.android.internal.telephony.GlobalSettingsHelper;
import com.android.internal.telephony.IOplusDataManager;
import com.android.internal.telephony.LocalLog;
import com.android.internal.telephony.OplusTelephonyFactory;
import com.android.internal.telephony.Phone;
import com.android.internal.telephony.PhoneConfigurationManager;
import com.android.internal.telephony.PhoneConstants;
import com.android.internal.telephony.PhoneFactory;
import com.android.internal.telephony.SettingsObserver;
import com.android.internal.telephony.SimultaneousCallingTracker$$ExternalSyntheticLambda0;
import com.android.internal.telephony.TelephonyCapabilities;
import com.android.internal.telephony.data.DataConfigManager;
import com.android.internal.telephony.data.DataSettingsManager;
import com.android.internal.telephony.flags.FeatureFlags;
import com.android.internal.telephony.metrics.DeviceTelephonyPropertiesStats;
import com.android.internal.telephony.satellite.SatelliteSessionController;
import com.android.internal.telephony.subscription.SubscriptionInfoInternal;
import com.android.internal.telephony.subscription.SubscriptionManagerService;
import com.android.internal.telephony.util.TelephonyUtils;
import com.android.telephony.Rlog;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class DataSettingsManager extends Handler {

    @NonNull
    private final DataConfigManager mDataConfigManager;
    private final Map<Integer, Boolean> mDataEnabledSettings;

    @NonNull
    private final Set<DataSettingsManagerCallback> mDataSettingsManagerCallbacks;
    private DataSettingsManagerWrapper mDsmWrapper;
    private Set<Integer> mEnabledMobileDataPolicy;

    @NonNull
    private final FeatureFlags mFeatureFlags;
    private Handler mHandler;
    private boolean mInitialized;
    private boolean mIsDataEnabled;
    private final LocalLog mLocalLog;
    private final String mLogTag;
    private final Phone mPhone;
    private final ContentResolver mResolver;
    private final SettingsObserver mSettingsObserver;
    private int mSubId;
    private Runnable mUpdatePolicyRunnable;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static class DataSettingsManagerCallback extends DataCallback {
        public void onDataEnabledChanged(boolean z, int i, @NonNull String str) {
        }

        public void onDataEnabledOverrideChanged(boolean z, int i) {
        }

        public void onDataRoamingEnabledChanged(boolean z) {
        }

        public void onUserDataEnabledChanged(boolean z, @NonNull String str) {
        }

        public DataSettingsManagerCallback(@NonNull Executor executor) {
            super(executor);
        }
    }

    public DataSettingsManager(@NonNull Phone phone, @NonNull DataNetworkController dataNetworkController, @NonNull FeatureFlags featureFlags, @NonNull Looper looper, @NonNull DataSettingsManagerCallback dataSettingsManagerCallback) {
        super(looper);
        this.mLocalLog = new LocalLog(128);
        this.mEnabledMobileDataPolicy = new HashSet();
        this.mDataSettingsManagerCallbacks = new ArraySet();
        ArrayMap arrayMap = new ArrayMap();
        this.mDataEnabledSettings = arrayMap;
        this.mInitialized = false;
        this.mHandler = new Handler() { // from class: com.android.internal.telephony.data.DataSettingsManager.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                DataSettingsManager.this.log("mHandler: " + message.what);
                if (message.what != 1) {
                    return;
                }
                DataSettingsManager.this.updateDataEnabledAndNotify(0);
            }
        };
        this.mDsmWrapper = new DataSettingsManagerWrapper();
        this.mUpdatePolicyRunnable = new Runnable() { // from class: com.android.internal.telephony.data.DataSettingsManager.5
            @Override // java.lang.Runnable
            public void run() {
                boolean z = SystemProperties.getBoolean("persist.sys.oplus.radio.data_enable_temp_dds", false);
                String str = (String) DataSettingsManager.this.mEnabledMobileDataPolicy.stream().map(new SimultaneousCallingTracker$$ExternalSyntheticLambda0()).collect(Collectors.joining(","));
                SubscriptionManagerService.getInstance().setEnabledMobileDataPolicies(DataSettingsManager.this.mSubId, str);
                DataSettingsManager.this.logl("syncMobileDataPoliciesWithTempDds enabledMobileDataPolicies: " + str);
                DataSettingsManager.this.notifyDataEnabledOverrideChanged(z, 1);
            }
        };
        this.mPhone = phone;
        Objects.requireNonNull(featureFlags);
        this.mFeatureFlags = featureFlags;
        this.mLogTag = "DSMGR-" + phone.getPhoneId();
        log("DataSettingsManager created.");
        this.mSubId = phone.getSubId();
        ContentResolver contentResolver = phone.getContext().getContentResolver();
        this.mResolver = contentResolver;
        registerCallback(dataSettingsManagerCallback);
        this.mDataConfigManager = dataNetworkController.getDataConfigManager();
        refreshEnabledMobileDataPolicy();
        this.mSettingsObserver = new SettingsObserver(phone.getContext(), this);
        Boolean bool = Boolean.TRUE;
        arrayMap.put(1, bool);
        arrayMap.put(2, bool);
        arrayMap.put(3, bool);
        PhoneConfigurationManager.registerForMultiSimConfigChange(this.mHandler, 1, null);
        contentResolver.registerContentObserver(Settings.Global.getUriFor("mobile_data"), true, new DataEnabledSwitchObserver(this));
        sendEmptyMessage(11);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        if (i == 2) {
            updateDataEnabledAndNotify(4);
            return;
        }
        if (i == 100) {
            sendDataDuringCall("EVENT_ACTIVE_PHONE_SWITCH");
            return;
        }
        if (i == 4) {
            this.mSubId = ((Integer) message.obj).intValue();
            refreshEnabledMobileDataPolicy();
            updateDataEnabledAndNotify(0, this.mPhone.getContext().getOpPackageName(), SubscriptionManager.isValidSubscriptionId(this.mSubId));
            this.mPhone.notifyUserMobileDataStateChanged(isUserDataEnabled());
            sendDataDuringCall("EVENT_SUBSCRIPTIONS_CHANGED");
            return;
        }
        if (i != 5) {
            if (i == 6) {
                setDataRoamingEnabledInternal(((Boolean) message.obj).booleanValue());
                setDataRoamingFromUserAction();
                return;
            }
            if (i == 7) {
                onSetMobileDataPolicy(message.arg1, message.arg2 == 1);
                return;
            }
            switch (i) {
                case 9:
                case 10:
                    updateDataEnabledAndNotify(-1);
                    return;
                case 11:
                    onInitialize();
                    return;
                default:
                    loge("Unknown msg.what: " + message.what);
                    return;
            }
        }
        String str = (String) message.obj;
        boolean z = message.arg2 == 1;
        int i2 = message.arg1;
        if (i2 == 0) {
            setUserDataEnabled(z, str);
            return;
        }
        if (i2 == 1) {
            setPolicyDataEnabled(z, str);
            return;
        }
        if (i2 == 2) {
            setCarrierDataEnabled(z, str);
            return;
        }
        if (i2 == 3) {
            setThermalDataEnabled(z, str);
            return;
        }
        log("Cannot set data enabled for reason: " + dataEnabledChangedReasonToString(message.arg1));
    }

    private boolean hasCalling() {
        if (TelephonyCapabilities.minimalTelephonyCdmCheck(this.mFeatureFlags)) {
            return this.mPhone.getContext().getPackageManager().hasSystemFeature("android.hardware.telephony.calling");
        }
        return true;
    }

    private void onInitialize() {
        this.mDataConfigManager.registerCallback(new DataConfigManager.DataConfigManagerCallback(new Executor() { // from class: com.android.internal.telephony.data.DataSettingsManager$$ExternalSyntheticLambda5
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                DataSettingsManager.this.post(runnable);
            }
        }) { // from class: com.android.internal.telephony.data.DataSettingsManager.2
            @Override // com.android.internal.telephony.data.DataConfigManager.DataConfigManagerCallback
            public void onCarrierConfigChanged() {
                if (DataSettingsManager.this.mDataConfigManager.isConfigCarrierSpecific()) {
                    DataSettingsManager.this.setDefaultDataRoamingEnabled();
                }
            }
        });
        this.mSettingsObserver.observe(Settings.Global.getUriFor("device_provisioned"), 9);
        this.mSettingsObserver.observe(Settings.Global.getUriFor("device_provisioning_mobile_data"), 10);
        if (hasCalling()) {
            this.mPhone.getCallTracker().registerForVoiceCallStarted(this, 2, null);
            this.mPhone.getCallTracker().registerForVoiceCallEnded(this, 2, null);
        }
        if (hasCalling() && this.mPhone.getImsPhone() != null) {
            this.mPhone.getImsPhone().getCallTracker().registerForVoiceCallStarted(this, 2, null);
            this.mPhone.getImsPhone().getCallTracker().registerForVoiceCallEnded(this, 2, null);
        }
        ((TelephonyRegistryManager) this.mPhone.getContext().getSystemService(TelephonyRegistryManager.class)).addOnSubscriptionsChangedListener(new SubscriptionManager.OnSubscriptionsChangedListener() { // from class: com.android.internal.telephony.data.DataSettingsManager.3
            @Override // android.telephony.SubscriptionManager.OnSubscriptionsChangedListener
            public void onSubscriptionsChanged() {
                if (DataSettingsManager.this.mSubId != DataSettingsManager.this.mPhone.getSubId()) {
                    DataSettingsManager.this.log("onSubscriptionsChanged: " + DataSettingsManager.this.mSubId + " to " + DataSettingsManager.this.mPhone.getSubId());
                    DataSettingsManager dataSettingsManager = DataSettingsManager.this;
                    dataSettingsManager.obtainMessage(4, Integer.valueOf(dataSettingsManager.mPhone.getSubId())).sendToTarget();
                }
            }
        }, new Executor() { // from class: com.android.internal.telephony.data.DataSettingsManager$$ExternalSyntheticLambda5
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                DataSettingsManager.this.post(runnable);
            }
        });
        for (final Phone phone : PhoneFactory.getPhones()) {
            if (phone.getPhoneId() != this.mPhone.getPhoneId()) {
                phone.getDataSettingsManager().registerCallback(new DataSettingsManagerCallback(new Executor() { // from class: com.android.internal.telephony.data.DataSettingsManager$$ExternalSyntheticLambda5
                    @Override // java.util.concurrent.Executor
                    public final void execute(Runnable runnable) {
                        DataSettingsManager.this.post(runnable);
                    }
                }) { // from class: com.android.internal.telephony.data.DataSettingsManager.4
                    @Override // com.android.internal.telephony.data.DataSettingsManager.DataSettingsManagerCallback
                    public void onUserDataEnabledChanged(boolean z, @NonNull String str) {
                        DataSettingsManager.this.log("phone" + phone.getPhoneId() + " onUserDataEnabledChanged " + z + " by " + str + ", reevaluating mobile data policies");
                        DataSettingsManager.this.updateDataEnabledAndNotify(4);
                    }
                });
            }
        }
        updateDataEnabledAndNotify(-1);
        if (Build.isQcomPlatform()) {
            PhoneSwitcher.getInstance().registerForActivePhoneSwitch(this, 100, null);
        }
    }

    public void setDataEnabled(int i, boolean z, String str) {
        obtainMessage(5, i, z ? 1 : 0, str).sendToTarget();
    }

    public boolean isDataEnabledForReason(int i) {
        if (i == 0) {
            return isUserDataEnabled();
        }
        return this.mDataEnabledSettings.get(Integer.valueOf(i)).booleanValue();
    }

    public void updateDataEnabledAndNotify(int i) {
        updateDataEnabledAndNotify(i, this.mPhone.getContext().getOpPackageName(), false);
    }

    private void updateDataEnabledAndNotify(int i, @NonNull String str, boolean z) {
        boolean z2 = this.mIsDataEnabled;
        this.mIsDataEnabled = isDataEnabled(255);
        log("mIsDataEnabled=" + this.mIsDataEnabled + ", prevDataEnabled=" + z2);
        boolean z3 = this.mInitialized;
        if (z3 && !z && z2 == this.mIsDataEnabled) {
            return;
        }
        if (!z3) {
            this.mInitialized = true;
        }
        notifyDataEnabledChanged(this.mIsDataEnabled, i, str);
    }

    private boolean isProvisioningDataEnabled() {
        String str = SystemProperties.get("ro.com.android.prov_mobiledata", "false");
        int i = Settings.Global.getInt(this.mResolver, "device_provisioning_mobile_data", "true".equalsIgnoreCase(str) ? 1 : 0);
        boolean z = i != 0;
        log("getDataEnabled during provisioning retVal=" + z + " - (" + str + ", " + i + ")");
        return z;
    }

    public boolean isDataEnabled() {
        return this.mIsDataEnabled;
    }

    public boolean isDataInitialized() {
        return this.mInitialized;
    }

    public boolean isDataEnabled(int i) {
        if (Settings.Global.getInt(this.mResolver, "device_provisioned", 0) == 0) {
            return isProvisioningDataEnabled();
        }
        return (isUserDataEnabled() || isDataEnabledOverriddenForApn(i)) && this.mDataEnabledSettings.get(1).booleanValue() && this.mDataEnabledSettings.get(2).booleanValue() && this.mDataEnabledSettings.get(3).booleanValue();
    }

    private boolean isStandAloneOpportunistic(int i) {
        SubscriptionInfoInternal subscriptionInfoInternal = SubscriptionManagerService.getInstance().getSubscriptionInfoInternal(i);
        return subscriptionInfoInternal != null && subscriptionInfoInternal.isOpportunistic() && TextUtils.isEmpty(subscriptionInfoInternal.getGroupUuid());
    }

    private void setUserDataEnabled(final boolean z, final String str) {
        IOplusDataManager iOplusDataManager = (IOplusDataManager) OplusTelephonyFactory.getInstance().getFeature(IOplusDataManager.DEFAULT, new Object[0]);
        if (iOplusDataManager != null && iOplusDataManager.handleDataBlockControl(this.mPhone, z)) {
            log("setUserDataEnabled  handleDataBlockControl enabled by Policy");
            return;
        }
        if (!isStandAloneOpportunistic(this.mSubId) || z) {
            boolean z2 = GlobalSettingsHelper.setInt(this.mPhone.getContext(), "mobile_data", this.mSubId, z ? 1 : 0);
            log("Set user data enabled to " + z + ", changed=" + z2 + ", callingPackage=" + str);
            if (z2) {
                logl("UserDataEnabled changed to " + z);
                this.mPhone.notifyUserMobileDataStateChanged(z);
                this.mDataSettingsManagerCallbacks.forEach(new Consumer() { // from class: com.android.internal.telephony.data.DataSettingsManager$$ExternalSyntheticLambda3
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        DataSettingsManager.lambda$setUserDataEnabled$1(z, str, (DataSettingsManager.DataSettingsManagerCallback) obj);
                    }
                });
                updateDataEnabledAndNotify(0, str, false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setUserDataEnabled$1(final boolean z, final String str, final DataSettingsManagerCallback dataSettingsManagerCallback) {
        dataSettingsManagerCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataSettingsManager$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                DataSettingsManager.DataSettingsManagerCallback.this.onUserDataEnabledChanged(z, str);
            }
        });
    }

    private boolean isUserDataEnabled() {
        if (Settings.Global.getInt(this.mResolver, "device_provisioned", 0) == 0) {
            return isProvisioningDataEnabled();
        }
        if (isStandAloneOpportunistic(this.mSubId)) {
            return true;
        }
        return GlobalSettingsHelper.getBoolean(this.mPhone.getContext(), "mobile_data", this.mSubId, TelephonyProperties.mobile_data().orElse(Boolean.TRUE).booleanValue());
    }

    private void setPolicyDataEnabled(boolean z, String str) {
        if (this.mDataEnabledSettings.get(1).booleanValue() != z) {
            logl("PolicyDataEnabled changed to " + z + ", callingPackage=" + str);
            this.mDataEnabledSettings.put(1, Boolean.valueOf(z));
            updateDataEnabledAndNotify(1, str, false);
        }
    }

    private void setCarrierDataEnabled(boolean z, String str) {
        if (this.mDataEnabledSettings.get(2).booleanValue() != z) {
            logl("CarrierDataEnabled changed to " + z + ", callingPackage=" + str);
            this.mDataEnabledSettings.put(2, Boolean.valueOf(z));
            updateDataEnabledAndNotify(2, str, false);
        }
    }

    private void setThermalDataEnabled(boolean z, String str) {
        if (this.mDataEnabledSettings.get(3).booleanValue() != z) {
            logl("ThermalDataEnabled changed to " + z + ", callingPackage=" + str);
            this.mDataEnabledSettings.put(3, Boolean.valueOf(z));
            updateDataEnabledAndNotify(3, str, false);
        }
    }

    public void setDataRoamingEnabled(boolean z) {
        IOplusDataManager iOplusDataManager = (IOplusDataManager) OplusTelephonyFactory.getInstance().getFeature(IOplusDataManager.DEFAULT, new Object[0]);
        if (z && iOplusDataManager != null && iOplusDataManager.isDataRoamingBlockedByPolicy(this.mPhone)) {
            log("setDataRoamingEnabled  DataRoaming Blocked by Policy");
        } else {
            obtainMessage(6, Boolean.valueOf(z)).sendToTarget();
        }
    }

    private void setDataRoamingEnabledInternal(final boolean z) {
        SubscriptionInfoInternal subscriptionInfoInternal;
        boolean z2 = GlobalSettingsHelper.setBoolean(this.mPhone.getContext(), "data_roaming", this.mSubId, z);
        if (!z2 && TelephonyManager.getDefault().getActiveModemCount() == 1 && (subscriptionInfoInternal = SubscriptionManagerService.getInstance().getSubscriptionInfoInternal(this.mSubId)) != null) {
            if (z != (subscriptionInfoInternal.getDataRoaming() == 1)) {
                logl("DataRoamingEnabled values in Settings and subInfo are different");
                z2 = true;
            }
        }
        if (z2) {
            logl("DataRoamingEnabled changed to " + z);
            this.mDataSettingsManagerCallbacks.forEach(new Consumer() { // from class: com.android.internal.telephony.data.DataSettingsManager$$ExternalSyntheticLambda2
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    DataSettingsManager.lambda$setDataRoamingEnabledInternal$3(z, (DataSettingsManager.DataSettingsManagerCallback) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setDataRoamingEnabledInternal$3(final boolean z, final DataSettingsManagerCallback dataSettingsManagerCallback) {
        dataSettingsManagerCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataSettingsManager$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                DataSettingsManager.DataSettingsManagerCallback.this.onDataRoamingEnabledChanged(z);
            }
        });
    }

    public boolean isDataRoamingEnabled() {
        return GlobalSettingsHelper.getBoolean(this.mPhone.getContext(), "data_roaming", this.mSubId, isDefaultDataRoamingEnabled());
    }

    public boolean isDefaultDataRoamingEnabled() {
        return "true".equalsIgnoreCase(SystemProperties.get("ro.com.android.dataroaming", "false")) || this.mPhone.getDataNetworkController().getDataConfigManager().isDataRoamingEnabledByDefault();
    }

    public void setDefaultDataRoamingEnabled() {
        if (isDataRoamingFromUserAction()) {
            return;
        }
        setDataRoamingEnabledInternal(isDefaultDataRoamingEnabled());
    }

    private boolean isDataRoamingFromUserAction() {
        String str = Phone.DATA_ROAMING_IS_USER_SETTING_KEY + this.mPhone.getSubId();
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.mPhone.getContext());
        if (!defaultSharedPreferences.contains(str)) {
            if (defaultSharedPreferences.contains(Phone.DATA_ROAMING_IS_USER_SETTING_KEY)) {
                log("Reusing previous roaming from user action value for backwards compatibility.");
                defaultSharedPreferences.edit().putBoolean(str, true).commit();
            } else {
                log("Clearing roaming from user action value for new or upgrading devices.");
                defaultSharedPreferences.edit().putBoolean(str, false).commit();
            }
        }
        boolean z = defaultSharedPreferences.getBoolean(str, true);
        log("isDataRoamingFromUserAction: key=" + str + ", isUserSetting=" + z);
        return z;
    }

    private void setDataRoamingFromUserAction() {
        String str = Phone.DATA_ROAMING_IS_USER_SETTING_KEY + this.mPhone.getSubId();
        log("setDataRoamingFromUserAction: key=" + str);
        PreferenceManager.getDefaultSharedPreferences(this.mPhone.getContext()).edit().putBoolean(str, true).commit();
    }

    private void refreshEnabledMobileDataPolicy() {
        SubscriptionInfoInternal subscriptionInfoInternal = SubscriptionManagerService.getInstance().getSubscriptionInfoInternal(this.mSubId);
        if (subscriptionInfoInternal != null) {
            this.mEnabledMobileDataPolicy = getMobileDataPolicyEnabled(subscriptionInfoInternal.getEnabledMobileDataPolicies());
        }
    }

    public boolean isMobileDataPolicyEnabled(int i) {
        return this.mEnabledMobileDataPolicy.contains(Integer.valueOf(i));
    }

    public void setMobileDataPolicy(int i, boolean z) {
        obtainMessage(7, i, z ? 1 : 0).sendToTarget();
    }

    private void onSetMobileDataPolicy(int i, boolean z) {
        if (z == isMobileDataPolicyEnabled(i)) {
            return;
        }
        metricsRecordSetMobileDataPolicy(i);
        if (z) {
            this.mEnabledMobileDataPolicy.add(Integer.valueOf(i));
        } else {
            this.mEnabledMobileDataPolicy.remove(Integer.valueOf(i));
        }
        SubscriptionManagerService.getInstance().setEnabledMobileDataPolicies(this.mSubId, (String) this.mEnabledMobileDataPolicy.stream().map(new SimultaneousCallingTracker$$ExternalSyntheticLambda0()).collect(Collectors.joining(",")));
        logl(TelephonyUtils.mobileDataPolicyToString(i) + " changed to " + z);
        updateDataEnabledAndNotify(4);
        notifyDataEnabledOverrideChanged(z, i);
    }

    private void metricsRecordSetMobileDataPolicy(int i) {
        if (i == 3) {
            DeviceTelephonyPropertiesStats.recordAutoDataSwitchFeatureToggle();
        }
    }

    public boolean isRecoveryOnBadNetworkEnabled() {
        return Settings.Global.getInt(this.mResolver, "data_stall_recovery_on_bad_network", 1) == 1;
    }

    private void notifyDataEnabledChanged(final boolean z, final int i, @NonNull final String str) {
        logl("notifyDataEnabledChanged: enabled=" + z + ", reason=" + dataEnabledChangedReasonToString(i) + ", callingPackage=" + str);
        this.mDataSettingsManagerCallbacks.forEach(new Consumer() { // from class: com.android.internal.telephony.data.DataSettingsManager$$ExternalSyntheticLambda4
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                DataSettingsManager.lambda$notifyDataEnabledChanged$5(z, i, str, (DataSettingsManager.DataSettingsManagerCallback) obj);
            }
        });
        this.mPhone.notifyDataEnabled(z, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$notifyDataEnabledChanged$5(final boolean z, final int i, final String str, final DataSettingsManagerCallback dataSettingsManagerCallback) {
        dataSettingsManagerCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataSettingsManager$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                DataSettingsManager.DataSettingsManagerCallback.this.onDataEnabledChanged(z, i, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyDataEnabledOverrideChanged(final boolean z, final int i) {
        logl("notifyDataEnabledOverrideChanged: enabled=" + z);
        this.mDataSettingsManagerCallbacks.forEach(new Consumer() { // from class: com.android.internal.telephony.data.DataSettingsManager$$ExternalSyntheticLambda6
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                DataSettingsManager.lambda$notifyDataEnabledOverrideChanged$7(z, i, (DataSettingsManager.DataSettingsManagerCallback) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$notifyDataEnabledOverrideChanged$7(final boolean z, final int i, final DataSettingsManagerCallback dataSettingsManagerCallback) {
        dataSettingsManagerCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataSettingsManager$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                DataSettingsManager.DataSettingsManagerCallback.this.onDataEnabledOverrideChanged(z, i);
            }
        });
    }

    @NonNull
    public Set<Integer> getMobileDataPolicyEnabled(@NonNull String str) {
        int parsePolicyFrom;
        HashSet hashSet = new HashSet();
        for (String str2 : str.trim().split("\\s*,\\s*")) {
            if (!TextUtils.isEmpty(str2) && (parsePolicyFrom = parsePolicyFrom(str2)) != -1) {
                hashSet.add(Integer.valueOf(parsePolicyFrom));
            }
        }
        return hashSet;
    }

    private int parsePolicyFrom(@NonNull String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            this.loge("parsePolicyFrom: invalid mobile data policy format: " + str);
            return -1;
        }
    }

    private boolean isDataEnabledOverriddenForApn(int i) {
        boolean z = isMobileDataPolicyEnabled(2) && i == 2;
        boolean z2 = this.mPhone.getSubId() != SubscriptionManagerService.getInstance().getDefaultDataSubId();
        Phone phone = PhoneFactory.getPhone(SubscriptionManagerService.getInstance().getPhoneId(SubscriptionManagerService.getInstance().getDefaultDataSubId()));
        boolean z3 = phone != null && phone.isUserDataEnabled();
        if (isMobileDataPolicyEnabled(1)) {
            z |= z2 && z3 && this.mPhone.getState() != PhoneConstants.State.IDLE;
        }
        if (isMobileDataPolicyEnabled(3)) {
            return z | (z2 && z3);
        }
        return z;
    }

    public void registerCallback(@NonNull DataSettingsManagerCallback dataSettingsManagerCallback) {
        this.mDataSettingsManagerCallbacks.add(dataSettingsManagerCallback);
    }

    public void unregisterCallback(@NonNull DataSettingsManagerCallback dataSettingsManagerCallback) {
        this.mDataSettingsManagerCallbacks.remove(dataSettingsManagerCallback);
    }

    private static String dataEnabledChangedReasonToString(int i) {
        if (i == 0) {
            return "USER";
        }
        if (i == 1) {
            return "POLICY";
        }
        if (i == 2) {
            return "CARRIER";
        }
        if (i == 3) {
            return "THERMAL";
        }
        if (i == 4) {
            return "OVERRIDE";
        }
        return "UNKNOWN";
    }

    @Override // android.os.Handler
    public String toString() {
        return "[isUserDataEnabled=" + isUserDataEnabled() + ", isProvisioningDataEnabled=" + isProvisioningDataEnabled() + ", mIsDataEnabled=" + this.mIsDataEnabled + ", mDataEnabledSettings=" + this.mDataEnabledSettings + ", mEnabledMobileDataPolicy=" + ((String) this.mEnabledMobileDataPolicy.stream().map(new DataSettingsManager$$ExternalSyntheticLambda1()).collect(Collectors.joining(","))) + "]";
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
        androidUtilIndentingPrintWriter.println(DataSettingsManager.class.getSimpleName() + "-" + this.mPhone.getPhoneId() + ":");
        androidUtilIndentingPrintWriter.increaseIndent();
        StringBuilder sb = new StringBuilder();
        sb.append("mIsDataEnabled=");
        sb.append(this.mIsDataEnabled);
        androidUtilIndentingPrintWriter.println(sb.toString());
        androidUtilIndentingPrintWriter.println("isDataEnabled(internet)=" + isDataEnabled(17));
        androidUtilIndentingPrintWriter.println("isDataEnabled(mms)=" + isDataEnabled(2));
        androidUtilIndentingPrintWriter.println("isUserDataEnabled=" + isUserDataEnabled());
        androidUtilIndentingPrintWriter.println("isDataRoamingEnabled=" + isDataRoamingEnabled());
        androidUtilIndentingPrintWriter.println("isDefaultDataRoamingEnabled=" + isDefaultDataRoamingEnabled());
        androidUtilIndentingPrintWriter.println("isDataRoamingFromUserAction=" + isDataRoamingFromUserAction());
        androidUtilIndentingPrintWriter.println("device_provisioned=" + Settings.Global.getInt(this.mResolver, "device_provisioned", 0));
        androidUtilIndentingPrintWriter.println("isProvisioningDataEnabled=" + isProvisioningDataEnabled());
        androidUtilIndentingPrintWriter.println("data_stall_recovery_on_bad_network=" + Settings.Global.getInt(this.mResolver, "data_stall_recovery_on_bad_network", 1));
        androidUtilIndentingPrintWriter.println("mDataEnabledSettings=" + ((String) this.mDataEnabledSettings.entrySet().stream().map(new Function() { // from class: com.android.internal.telephony.data.DataSettingsManager$$ExternalSyntheticLambda0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                String lambda$dump$8;
                lambda$dump$8 = DataSettingsManager.lambda$dump$8((Map.Entry) obj);
                return lambda$dump$8;
            }
        }).collect(Collectors.joining(", "))));
        androidUtilIndentingPrintWriter.println("mEnabledMobileDataPolicy=" + ((String) this.mEnabledMobileDataPolicy.stream().map(new DataSettingsManager$$ExternalSyntheticLambda1()).collect(Collectors.joining(","))));
        androidUtilIndentingPrintWriter.println("Local logs:");
        androidUtilIndentingPrintWriter.increaseIndent();
        this.mLocalLog.dump(fileDescriptor, androidUtilIndentingPrintWriter, strArr);
        androidUtilIndentingPrintWriter.decreaseIndent();
        androidUtilIndentingPrintWriter.decreaseIndent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$dump$8(Map.Entry entry) {
        return dataEnabledChangedReasonToString(((Integer) entry.getKey()).intValue()) + "=" + entry.getValue();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    private class DataEnabledSwitchObserver extends ContentObserver {
        public DataEnabledSwitchObserver(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            boolean z2 = Settings.Global.getInt(DataSettingsManager.this.mResolver, "mobile_data", 0) == 1;
            if ((!z2 || DataSettingsManager.this.isDataEnabled()) && (z2 || !DataSettingsManager.this.isDataEnabled())) {
                return;
            }
            DataSettingsManager.this.log("mobileDataEnable change to " + z2 + ", notifyDataEnabledChanged");
            DataSettingsManager.this.mPhone.notifyUserMobileDataStateChanged(z2);
            DataSettingsManager.this.updateDataEnabledAndNotify(0);
        }
    }

    private void sendDataDuringCall(String str) {
        if (Build.isQcomPlatform()) {
            if (!SubscriptionManager.isValidSubscriptionId(this.mSubId)) {
                log("sendDataDuringCall SUB ID is invalid");
                return;
            }
            IOplusDataNetworkController iOplusDataNetworkController = (IOplusDataNetworkController) OplusTelephonyFactory.getFeatureFromCache(this.mPhone.getPhoneId(), IOplusDataNetworkController.DEFAULT);
            if (iOplusDataNetworkController != null) {
                log("sendDataDuringCall mPhoneId = " + this.mPhone.getPhoneId() + " + mSubId = " + this.mSubId);
                iOplusDataNetworkController.evaluateAndSendDataDuringVoiceCallInfo(this.mPhone.getPhoneId(), str);
            }
        }
    }

    public IDataSettingsManagerWrapper getWrapper() {
        return this.mDsmWrapper;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class DataSettingsManagerWrapper implements IDataSettingsManagerWrapper {
        private DataSettingsManagerWrapper() {
        }

        @Override // com.android.internal.telephony.data.IDataSettingsManagerWrapper
        public void syncMobileDataPoliciesWithTempDds() {
            DataSettingsManager.this.post(new Runnable() { // from class: com.android.internal.telephony.data.DataSettingsManager$DataSettingsManagerWrapper$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    DataSettingsManager.DataSettingsManagerWrapper.this.lambda$syncMobileDataPoliciesWithTempDds$0();
                }
            });
            DataSettingsManager dataSettingsManager = DataSettingsManager.this;
            dataSettingsManager.removeCallbacks(dataSettingsManager.mUpdatePolicyRunnable);
            DataSettingsManager dataSettingsManager2 = DataSettingsManager.this;
            dataSettingsManager2.postDelayed(dataSettingsManager2.mUpdatePolicyRunnable, SatelliteSessionController.DEMO_MODE_SATELLITE_STAY_AT_LISTENING_MILLIS);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$syncMobileDataPoliciesWithTempDds$0() {
            if (SystemProperties.getBoolean("persist.sys.oplus.radio.data_enable_temp_dds", false)) {
                DataSettingsManager.this.mEnabledMobileDataPolicy.add(3);
                DataSettingsManager.this.mEnabledMobileDataPolicy.add(1);
            } else {
                DataSettingsManager.this.mEnabledMobileDataPolicy.remove(3);
                DataSettingsManager.this.mEnabledMobileDataPolicy.remove(1);
            }
            DataSettingsManager.this.updateDataEnabledAndNotify(4);
        }
    }
}
