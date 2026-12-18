package com.android.internal.telephony;

import androidx.annotation.NonNull;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.internal.telephony.sysprop.TelephonyProperties;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.PowerManager;
import android.os.SystemProperties;
import android.provider.DeviceConfig;
import android.telephony.PhoneCapability;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.telephony.TelephonyRegistryManager;
import android.text.TextUtils;
import android.util.Log;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.flags.FeatureFlags;
import com.android.internal.telephony.subscription.SubscriptionManagerService;
import com.android.telephony.Rlog;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class PhoneConfigurationManager {
    public static final String DSDA = "dsda";
    public static final String DSDS = "dsds";
    public static final String SSSS = "";
    public static final String TSTS = "tsts";
    private static PhoneConfigurationManager sInstance;
    private final Context mContext;

    @NonNull
    private final FeatureFlags mFeatureFlags;
    private final DefaultPhoneNotifier mNotifier;
    private Phone[] mPhones;
    private TelephonyManager mTelephonyManager;
    private static final RegistrantList sMultiSimConfigChangeRegistrants = new RegistrantList();
    private static final boolean DEBUG = !"user".equals(Build.TYPE);
    private PhoneCapability mStaticCapability = null;
    private final Set<Integer> mSlotsSupportingSimultaneousCellularCalls = new HashSet(3);
    private final Set<Integer> mSubIdsSupportingSimultaneousCellularCalls = new HashSet(3);
    private final HashSet<Consumer<Set<Integer>>> mSimultaneousCellularCallingListeners = new HashSet<>(1);
    private MockableInterface mMi = new MockableInterface();
    public Set<Listener> mListeners = new CopyOnWriteArraySet();
    private final String ACTION_MSIM_VOICE_CAPABILITY = "org.codeaurora.intent.action.MSIM_VOICE_CAPABILITY";
    private final String PERMISSION_MSIM_VOICE_CAPABILITY = "com.qti.permission.RECEIVE_MSIM_VOICE_CAPABILITY";
    private final String EXTRAS_MSIM_VOICE_CAPABILITY = "MsimVoiceCapability";
    private final String EXTRAS_DSDS_TRANSITION_SUPPORTED = "DsdsTransitionSupported";
    private BroadcastReceiver mConcurrentCallsReceiver = new BroadcastReceiver() { // from class: com.android.internal.telephony.PhoneConfigurationManager.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int intExtra = intent.getIntExtra("MsimVoiceCapability", 0);
            boolean booleanExtra = intent.getBooleanExtra("DsdsTransitionSupported", false);
            PhoneConfigurationManager.log(" mConcurrentCallsReceiver: voiceCapability : " + intExtra + " + isDsdsTransitionSupported : " + booleanExtra);
            TelephonyProperties.multi_sim_voice_capability(Integer.valueOf(intExtra));
            TelephonyProperties.dsds_transition_supported(Boolean.valueOf(booleanExtra));
            PhoneConfigurationManager.this.broadcastMsimVoiceCapabilityChanged();
        }
    };
    private final RadioConfig mRadioConfig = RadioConfig.getInstance();
    private final Handler mHandler = new ConfigManagerHandler();
    private final Map<Integer, Boolean> mPhoneStatusMap = new HashMap();
    private boolean mVirtualDsdaEnabled = DeviceConfig.getBoolean("telephony", "enable_virtual_dsda", false);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public interface Listener {
        void onDeviceConfigChanged();

        void onPhoneCapabilityChanged();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static abstract class ListenerBase implements Listener {
        @Override // com.android.internal.telephony.PhoneConfigurationManager.Listener
        public void onDeviceConfigChanged() {
        }

        @Override // com.android.internal.telephony.PhoneConfigurationManager.Listener
        public void onPhoneCapabilityChanged() {
        }
    }

    public static PhoneConfigurationManager init(Context context, @NonNull FeatureFlags featureFlags) {
        PhoneConfigurationManager phoneConfigurationManager;
        synchronized (PhoneConfigurationManager.class) {
            try {
                if (sInstance == null) {
                    sInstance = new PhoneConfigurationManager(context, featureFlags);
                } else {
                    Log.wtf("PhoneCfgMgr", "init() called multiple times!  sInstance = " + sInstance);
                }
                phoneConfigurationManager = sInstance;
            } catch (Throwable th) {
                throw th;
            }
        }
        return phoneConfigurationManager;
    }

    private PhoneConfigurationManager(Context context, @NonNull FeatureFlags featureFlags) {
        this.mContext = context;
        this.mFeatureFlags = featureFlags;
        this.mTelephonyManager = (TelephonyManager) context.getSystemService("phone");
        this.mNotifier = new DefaultPhoneNotifier(context, featureFlags);
        DeviceConfig.addOnPropertiesChangedListener("telephony", new DisplayInfoController$$ExternalSyntheticLambda0(), new DeviceConfig.OnPropertiesChangedListener() { // from class: com.android.internal.telephony.PhoneConfigurationManager$$ExternalSyntheticLambda0
            public final void onPropertiesChanged(DeviceConfig.Properties properties) {
                PhoneConfigurationManager.this.lambda$new$0(properties);
            }
        });
        notifyCapabilityChanged();
        Phone[] phones = PhoneFactory.getPhones();
        this.mPhones = phones;
        for (Phone phone : phones) {
            registerForRadioState(phone);
        }
        this.mContext.registerReceiver(this.mConcurrentCallsReceiver, new IntentFilter("org.codeaurora.intent.action.MSIM_VOICE_CAPABILITY"), "com.qti.permission.RECEIVE_MSIM_VOICE_CAPABILITY", null, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(DeviceConfig.Properties properties) {
        if (TextUtils.equals("telephony", properties.getNamespace())) {
            this.mHandler.sendEmptyMessage(104);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void broadcastMsimVoiceCapabilityChanged() {
        log("broadcastMsimVoiceCapabilityChanged");
        this.mContext.sendBroadcast(new Intent("org.codeaurora.intent.action.MSIM_VOICE_CAPABILITY_CHANGED"), "com.qti.permission.RECEIVE_MSIM_VOICE_CAPABILITY_CHANGED");
    }

    public void addListener(Listener listener) {
        this.mListeners.add(listener);
    }

    public final void removeListener(Listener listener) {
        this.mListeners.remove(listener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSimultaneousSubIdsFromPhoneIdMappingAndNotify() {
        if (this.mFeatureFlags.simultaneousCallingIndications()) {
            Set set = (Set) this.mSlotsSupportingSimultaneousCellularCalls.stream().map(new Function() { // from class: com.android.internal.telephony.PhoneConfigurationManager$$ExternalSyntheticLambda1
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    Integer lambda$updateSimultaneousSubIdsFromPhoneIdMappingAndNotify$1;
                    lambda$updateSimultaneousSubIdsFromPhoneIdMappingAndNotify$1 = PhoneConfigurationManager.this.lambda$updateSimultaneousSubIdsFromPhoneIdMappingAndNotify$1((Integer) obj);
                    return lambda$updateSimultaneousSubIdsFromPhoneIdMappingAndNotify$1;
                }
            }).filter(new Predicate() { // from class: com.android.internal.telephony.PhoneConfigurationManager$$ExternalSyntheticLambda2
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    boolean lambda$updateSimultaneousSubIdsFromPhoneIdMappingAndNotify$2;
                    lambda$updateSimultaneousSubIdsFromPhoneIdMappingAndNotify$2 = PhoneConfigurationManager.lambda$updateSimultaneousSubIdsFromPhoneIdMappingAndNotify$2((Integer) obj);
                    return lambda$updateSimultaneousSubIdsFromPhoneIdMappingAndNotify$2;
                }
            }).collect(Collectors.toSet());
            if (this.mSubIdsSupportingSimultaneousCellularCalls.equals(set)) {
                return;
            }
            log("updateSimultaneousSubIdsFromPhoneIdMapping update: " + this.mSubIdsSupportingSimultaneousCellularCalls + " -> " + set);
            this.mSubIdsSupportingSimultaneousCellularCalls.clear();
            this.mSubIdsSupportingSimultaneousCellularCalls.addAll(set);
            this.mNotifier.notifySimultaneousCellularCallingSubscriptionsChanged(this.mSubIdsSupportingSimultaneousCellularCalls);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Integer lambda$updateSimultaneousSubIdsFromPhoneIdMappingAndNotify$1(Integer num) {
        return Integer.valueOf(this.mPhones[num.intValue()].getSubId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$updateSimultaneousSubIdsFromPhoneIdMappingAndNotify$2(Integer num) {
        return num.intValue() > -1;
    }

    private void registerForRadioState(Phone phone) {
        phone.mCi.registerForAvailable(this.mHandler, 1, phone);
    }

    private PhoneCapability getDefaultCapability() {
        if (getPhoneCount() > 1) {
            return PhoneCapability.DEFAULT_DSDS_CAPABILITY;
        }
        return PhoneCapability.DEFAULT_SSSS_CAPABILITY;
    }

    private PhoneCapability maybeOverrideMaxActiveVoiceSubscriptions(PhoneCapability phoneCapability) {
        boolean z = false;
        boolean z2 = phoneCapability.getLogicalModemList().size() > 1 && this.mVirtualDsdaEnabled;
        if (this.mFeatureFlags.simultaneousCallingIndications() && this.mMi.getMultiSimProperty().orElse(SSSS).equals(DSDA)) {
            z = true;
        }
        if (z2 || z) {
            return new PhoneCapability.Builder(phoneCapability).setMaxActiveVoiceSubscriptions(Math.max(phoneCapability.getMaxActiveVoiceSubscriptions(), 2)).build();
        }
        return phoneCapability;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeEnableCellularDSDASupport() {
        boolean z = this.mFeatureFlags.simultaneousCallingIndications() && getPhoneCount() > 1 && this.mMi.getMultiSimProperty().orElse(SSSS).equals(DSDA);
        RadioConfig radioConfig = this.mRadioConfig;
        boolean z2 = radioConfig != null && radioConfig.getRadioConfigProxy(null).getVersion().greaterOrEqual(RIL.RADIO_HAL_VERSION_2_2) && getPhoneCount() > 1 && getCellularStaticPhoneCapability().getMaxActiveVoiceSubscriptions() > 1;
        if (z2) {
            updateSimultaneousCallingSupport();
            this.mRadioConfig.registerForSimultaneousCallingSupportStatusChanged(this.mHandler, 106, null);
        } else if (z) {
            log("DSDA modem config detected - setting DSDA enabled");
            for (Phone phone : this.mPhones) {
                this.mSlotsSupportingSimultaneousCellularCalls.add(Integer.valueOf(phone.getPhoneId()));
            }
            updateSimultaneousSubIdsFromPhoneIdMappingAndNotify();
            notifySimultaneousCellularCallingSlotsChanged();
        }
        if (this.mFeatureFlags.simultaneousCallingIndications()) {
            if (z || z2) {
                TelephonyRegistryManager telephonyRegistryManager = (TelephonyRegistryManager) this.mContext.getSystemService(TelephonyRegistryManager.class);
                SubscriptionManager.OnSubscriptionsChangedListener onSubscriptionsChangedListener = new SubscriptionManager.OnSubscriptionsChangedListener() { // from class: com.android.internal.telephony.PhoneConfigurationManager.2
                    @Override // android.telephony.SubscriptionManager.OnSubscriptionsChangedListener
                    public void onSubscriptionsChanged() {
                        PhoneConfigurationManager.this.updateSimultaneousSubIdsFromPhoneIdMappingAndNotify();
                    }
                };
                Handler handler = this.mHandler;
                Objects.requireNonNull(handler);
                telephonyRegistryManager.addOnSubscriptionsChangedListener(onSubscriptionsChangedListener, new NetworkTypeController$$ExternalSyntheticLambda0(handler));
            }
        }
    }

    public static PhoneConfigurationManager getInstance() {
        if (sInstance == null) {
            Log.wtf("PhoneCfgMgr", "getInstance null");
        }
        return sInstance;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    private final class ConfigManagerHandler extends Handler {
        private ConfigManagerHandler() {
        }

        /* JADX WARN: Removed duplicated region for block: B:36:0x00cd  */
        @Override // android.os.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void handleMessage(android.os.Message r4) {
            /*
                Method dump skipped, instructions count: 612
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.PhoneConfigurationManager.ConfigManagerHandler.handleMessage(android.os.Message):void");
        }
    }

    public void enablePhone(Phone phone, boolean z, Message message) {
        if (phone == null) {
            log("enablePhone failed phone is null");
        } else {
            phone.mCi.enableModem(z, message);
        }
    }

    public boolean getPhoneStatus(Phone phone) {
        if (phone == null) {
            log("getPhoneStatus failed phone is null");
            return false;
        }
        try {
            boolean phoneStatusFromCache = getPhoneStatusFromCache(phone.getPhoneId());
            updatePhoneStatus(phone);
            return phoneStatusFromCache;
        } catch (NoSuchElementException unused) {
            updatePhoneStatus(phone);
            return true;
        } catch (Throwable th) {
            updatePhoneStatus(phone);
            throw th;
        }
    }

    public void getPhoneStatusFromModem(Phone phone, Message message) {
        if (phone == null) {
            log("getPhoneStatus failed phone is null");
        }
        phone.mCi.getModemStatus(message);
    }

    public boolean getPhoneStatusFromCache(int i) throws NoSuchElementException {
        if (this.mPhoneStatusMap.containsKey(Integer.valueOf(i))) {
            return this.mPhoneStatusMap.get(Integer.valueOf(i)).booleanValue();
        }
        throw new NoSuchElementException("phoneId not found: " + i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePhoneStatus(Phone phone) {
        phone.mCi.getModemStatus(Message.obtain(this.mHandler, 102, phone.getPhoneId(), 0));
    }

    public void addToPhoneStatusCache(int i, boolean z) {
        this.mPhoneStatusMap.put(Integer.valueOf(i), Boolean.valueOf(z));
    }

    public int getPhoneCount() {
        return this.mTelephonyManager.getActiveModemCount();
    }

    public Set<Integer> getSlotsSupportingSimultaneousCellularCalls() {
        return this.mSlotsSupportingSimultaneousCellularCalls;
    }

    @VisibleForTesting
    public void updateSimultaneousCallingSupport() {
        log("updateSimultaneousCallingSupport: sending the request for getting the list of logical slots supporting simultaneous cellular calling");
        this.mRadioConfig.updateSimultaneousCallingSupport(Message.obtain(this.mHandler, 105));
        log("updateSimultaneousCallingSupport: mSlotsSupportingSimultaneousCellularCalls = " + this.mSlotsSupportingSimultaneousCellularCalls);
    }

    public synchronized PhoneCapability getStaticPhoneCapability() {
        PhoneCapability maybeOverrideMaxActiveVoiceSubscriptions;
        try {
            PhoneCapability phoneCapability = this.mStaticCapability;
            boolean z = phoneCapability == null;
            if (z) {
                phoneCapability = getDefaultCapability();
            }
            maybeOverrideMaxActiveVoiceSubscriptions = maybeOverrideMaxActiveVoiceSubscriptions(phoneCapability);
            log("getStaticPhoneCapability: isDefault=" + z + ", caps=" + maybeOverrideMaxActiveVoiceSubscriptions);
        } catch (Throwable th) {
            throw th;
        }
        return maybeOverrideMaxActiveVoiceSubscriptions;
    }

    private synchronized PhoneCapability getCellularStaticPhoneCapability() {
        log("getCellularStaticPhoneCapability: mStaticCapability " + this.mStaticCapability);
        return this.mStaticCapability;
    }

    public synchronized void setStaticPhoneCapability(PhoneCapability phoneCapability) {
        log("setStaticPhoneCapability: mStaticCapability " + phoneCapability);
        this.mStaticCapability = phoneCapability;
    }

    @VisibleForTesting
    public void updateRadioCapability() {
        log("updateRadioCapability: sending the request for getting PhoneCapability");
        this.mRadioConfig.getPhoneCapability(Message.obtain(this.mHandler, IOplusGsmCdmaCallTracker.EVENT_ACCEPT_COMPLETE));
    }

    public PhoneCapability getCurrentPhoneCapability() {
        return getStaticPhoneCapability();
    }

    public int getNumberOfModemsWithSimultaneousDataConnections() {
        return getStaticPhoneCapability().getMaxActiveDataSubscriptions();
    }

    public int getNumberOfModemsWithSimultaneousVoiceConnections() {
        return getStaticPhoneCapability().getMaxActiveVoiceSubscriptions();
    }

    public boolean isVirtualDsdaEnabled() {
        return this.mVirtualDsdaEnabled;
    }

    public void registerForSimultaneousCellularCallingSlotsChanged(Consumer<Set<Integer>> consumer) {
        this.mSimultaneousCellularCallingListeners.add(consumer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifySimultaneousCellularCallingSlotsChanged() {
        log("notifying listeners of changes to simultaneous cellular calling - new state:" + this.mSlotsSupportingSimultaneousCellularCalls);
        Iterator<Consumer<Set<Integer>>> it = this.mSimultaneousCellularCallingListeners.iterator();
        while (it.hasNext()) {
            try {
                it.next().accept(new HashSet(this.mSlotsSupportingSimultaneousCellularCalls));
            } catch (Exception e) {
                log("Unexpected Exception encountered when notifying listener: " + e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyCapabilityChanged() {
        this.mNotifier.notifyPhoneCapabilityChanged(getStaticPhoneCapability());
    }

    public void switchMultiSimConfig(int i) {
        log("switchMultiSimConfig: with numOfSims = " + i);
        if (getStaticPhoneCapability().getLogicalModemList().size() < i) {
            log("switchMultiSimConfig: Phone is not capable of enabling " + i + " sims, exiting!");
            return;
        }
        if (getPhoneCount() != i) {
            log("switchMultiSimConfig: sending the request for switching");
            this.mRadioConfig.setNumOfLiveModems(i, Message.obtain(this.mHandler, 100, i, 0));
        } else {
            log("switchMultiSimConfig: No need to switch. getNumOfActiveSims is already " + i);
        }
    }

    public boolean isRebootRequiredForModemConfigChange() {
        return this.mMi.isRebootRequiredForModemConfigChange();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onMultiSimConfigChanged(int i) {
        int phoneCount = getPhoneCount();
        setMultiSimProperties(i);
        if (isRebootRequiredForModemConfigChange()) {
            log("onMultiSimConfigChanged: Rebooting.");
            ((PowerManager) this.mContext.getSystemService("power")).reboot("Multi-SIM config changed.");
            return;
        }
        log("onMultiSimConfigChanged: Rebooting is not required.");
        this.mMi.notifyPhoneFactoryOnMultiSimConfigChanged(this.mContext, i);
        broadcastMultiSimConfigChange(i);
        boolean z = false;
        int i2 = i;
        while (i2 < phoneCount) {
            SubscriptionManagerService.getInstance().markSubscriptionsInactive(i2);
            this.mPhones[i2].mCi.onSlotActiveStatusChange(SubscriptionManager.isValidPhoneId(i2));
            i2++;
            z = true;
        }
        if (z) {
            MultiSimSettingController.getInstance().onPhoneRemoved();
        }
        this.mPhones = PhoneFactory.getPhones();
        for (int i3 = phoneCount; i3 < i; i3++) {
            Phone phone = this.mPhones[i3];
            registerForRadioState(phone);
            phone.mCi.onSlotActiveStatusChange(SubscriptionManager.isValidPhoneId(i3));
        }
        if (i > 1) {
            maybeEnableCellularDSDASupport();
        } else {
            this.mSlotsSupportingSimultaneousCellularCalls.clear();
            if (this.mFeatureFlags.simultaneousCallingIndications()) {
                updateSimultaneousSubIdsFromPhoneIdMappingAndNotify();
                notifySimultaneousCellularCallingSlotsChanged();
            }
        }
        if (i <= phoneCount || i != 2) {
            Log.i("PhoneCfgMgr", "onMultiSimConfigChanged: DSDS mode NOT detected.  NOT setting the default VOICE and SMS subId to -1 (No Preference)");
        } else {
            Log.i("PhoneCfgMgr", " onMultiSimConfigChanged: DSDS mode enabled; setting VOICE & SMS subId to -1 (No Preference)");
            SubscriptionManagerService.getInstance().setDefaultVoiceSubId(-1);
        }
    }

    private void setMultiSimProperties(int i) {
        this.mMi.setMultiSimProperties(i);
    }

    @VisibleForTesting
    public static void notifyMultiSimConfigChange(int i) {
        sMultiSimConfigChangeRegistrants.notifyResult(Integer.valueOf(i));
    }

    public static void registerForMultiSimConfigChange(Handler handler, int i, Object obj) {
        sMultiSimConfigChangeRegistrants.addUnique(handler, i, obj);
    }

    public static void unregisterForMultiSimConfigChange(Handler handler) {
        sMultiSimConfigChangeRegistrants.remove(handler);
    }

    public static void unregisterAllMultiSimConfigChangeRegistrants() {
        sMultiSimConfigChangeRegistrants.removeAll();
    }

    private void broadcastMultiSimConfigChange(int i) {
        log("broadcastSimSlotNumChange numOfActiveModems" + i);
        notifyMultiSimConfigChange(i);
        Intent intent = new Intent("android.telephony.action.MULTI_SIM_CONFIG_CHANGED");
        intent.putExtra("android.telephony.extra.ACTIVE_SIM_SUPPORTED_COUNT", i);
        this.mContext.sendBroadcast(intent);
    }

    public boolean setModemService(String str) {
        log("setModemService: " + str);
        boolean z = SystemProperties.getBoolean("persist.radio.allow_mock_modem", false);
        boolean z2 = SystemProperties.getBoolean("ro.boot.radio.allow_mock_modem", false);
        if (z || z2 || DEBUG) {
            RadioConfig radioConfig = this.mRadioConfig;
            if (!(radioConfig != null ? radioConfig.setModemService(str) : false)) {
                loge("setModemService: switching modem service for radioconfig fail");
                return false;
            }
            boolean z3 = false;
            for (int i = 0; i < getPhoneCount(); i++) {
                Phone phone = this.mPhones[i];
                if (phone != null) {
                    z3 = phone.mCi.setModemService(str);
                }
                if (!z3) {
                    loge("setModemService: switch modem for radio " + i + " fail");
                    this.mRadioConfig.setModemService(null);
                    for (int i2 = 0; i2 < i; i2++) {
                        this.mPhones[i2].mCi.setModemService(null);
                    }
                    return false;
                }
            }
            return true;
        }
        loge("setModemService is not allowed");
        return false;
    }

    public String getModemService() {
        Phone phone = this.mPhones[0];
        if (phone == null) {
            return SSSS;
        }
        return phone.mCi.getModemService();
    }

    @VisibleForTesting
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static class MockableInterface {
        @VisibleForTesting
        public boolean isRebootRequiredForModemConfigChange() {
            boolean booleanValue = TelephonyProperties.reboot_on_modem_change().orElse(Boolean.FALSE).booleanValue();
            PhoneConfigurationManager.log("isRebootRequiredForModemConfigChange: isRebootRequired = " + booleanValue);
            return booleanValue;
        }

        @VisibleForTesting
        public void setMultiSimProperties(int i) {
            String str;
            if (i == 2) {
                str = PhoneConfigurationManager.DSDS;
            } else if (i == 3) {
                str = PhoneConfigurationManager.TSTS;
            } else {
                str = PhoneConfigurationManager.SSSS;
            }
            PhoneConfigurationManager.log("setMultiSimProperties to " + str);
            TelephonyProperties.multi_sim_config(str);
        }

        @VisibleForTesting
        public void notifyPhoneFactoryOnMultiSimConfigChanged(Context context, int i) {
            PhoneFactory.onMultiSimConfigChanged(context, i);
        }

        public Optional<String> getMultiSimProperty() {
            return TelephonyProperties.multi_sim_config();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void log(String str) {
        Rlog.d("PhoneCfgMgr", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void loge(String str) {
        Rlog.e("PhoneCfgMgr", str);
    }
}
