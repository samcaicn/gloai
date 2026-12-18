package com.android.internal.telephony.subscription;

import android.R;
import android.annotation.EnforcePermission;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.annotation.RequiresPermission;
import android.app.AppOpsManager;
import android.app.PendingIntent;
import android.app.compat.CompatChanges;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.ParcelUuid;
import android.os.PersistableBundle;
import android.os.RemoteException;
import android.os.SystemProperties;
import android.os.TelephonyServiceManager;
import android.os.UserHandle;
import android.os.UserManager;
import android.provider.DeviceConfig;
import android.provider.Settings;
import android.provider.Telephony;
import android.telecom.PhoneAccountHandle;
import android.telecom.TelecomManager;
import android.telephony.AnomalyReporter;
import android.telephony.RadioAccessFamily;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyFrameworkInitializer;
import android.telephony.TelephonyManager;
import android.telephony.TelephonyRegistryManager;
import android.telephony.UiccAccessRule;
import android.telephony.euicc.EuiccManager;
import android.text.TextUtils;
import android.util.ArraySet;
import android.util.Base64;
import android.util.EventLog;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.AndroidUtilIndentingPrintWriter;
import com.android.internal.telephony.IOplusSubscriptionManagerService;
import com.android.internal.telephony.IOplusUiccManager;
import com.android.internal.telephony.ISetOpportunisticDataCallback;
import com.android.internal.telephony.ISub;
import com.android.internal.telephony.ISubscriptionManagerServiceWrapper;
import com.android.internal.telephony.IccCard;
import com.android.internal.telephony.IccProvider;
import com.android.internal.telephony.LocalLog;
import com.android.internal.telephony.MccTable;
import com.android.internal.telephony.MultiSimSettingController;
import com.android.internal.telephony.NetworkTypeController$$ExternalSyntheticLambda0;
import com.android.internal.telephony.OplusTelephonyFactory;
import com.android.internal.telephony.Phone;
import com.android.internal.telephony.PhoneConfigurationManager;
import com.android.internal.telephony.PhoneFactory;
import com.android.internal.telephony.ProxyController;
import com.android.internal.telephony.RILConstants;
import com.android.internal.telephony.TelephonyPermissions;
import com.android.internal.telephony.data.IOplusDataNetworkController;
import com.android.internal.telephony.data.KeepaliveStatus;
import com.android.internal.telephony.data.PhoneSwitcher;
import com.android.internal.telephony.euicc.EuiccController;
import com.android.internal.telephony.flags.FeatureFlags;
import com.android.internal.telephony.flags.Flags;
import com.android.internal.telephony.satellite.SatelliteController;
import com.android.internal.telephony.subscription.SubscriptionDatabaseManager;
import com.android.internal.telephony.subscription.SubscriptionInfoInternal;
import com.android.internal.telephony.subscription.SubscriptionManagerService;
import com.android.internal.telephony.uicc.IccRecords;
import com.android.internal.telephony.uicc.IccUtils;
import com.android.internal.telephony.uicc.UiccCard;
import com.android.internal.telephony.uicc.UiccController;
import com.android.internal.telephony.uicc.UiccPort;
import com.android.internal.telephony.uicc.UiccSlot;
import com.android.internal.telephony.util.ArrayUtils;
import com.android.internal.telephony.util.NetworkStackConstants;
import com.android.internal.telephony.util.TelephonyUtils;
import com.android.telephony.Rlog;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntPredicate;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class SubscriptionManagerService extends ISub.Stub {
    public static final long FILTER_ACCESSIBLE_SUBS_BY_USER = 296076674;
    public static final long REQUIRE_DEVICE_IDENTIFIERS_FOR_GROUP_UUID = 213902861;
    private static CountDownTimer bootstrapProvisioningTimer;

    @NonNull
    private static SubscriptionManagerService sInstance;

    @NonNull
    private final AppOpsManager mAppOpsManager;

    @NonNull
    private final Handler mBackgroundHandler;

    @NonNull
    private final Context mContext;

    @NonNull
    private final WatchedInt mDefaultDataSubId;

    @NonNull
    private final WatchedInt mDefaultSmsSubId;

    @NonNull
    private final WatchedInt mDefaultSubId;

    @NonNull
    private final WatchedInt mDefaultVoiceSubId;

    @Nullable
    private EuiccController mEuiccController;

    @Nullable
    private final EuiccManager mEuiccManager;

    @NonNull
    private final FeatureFlags mFeatureFlags;

    @NonNull
    private final Handler mHandler;
    private IOplusSubscriptionManagerService mOplusSubscriptionManagerService;
    private IOplusUiccManager mOplusUiccManagerImpl;

    @NonNull
    private final PackageManager mPackageManager;

    @NonNull
    private final int[] mSimState;

    @NonNull
    private final SubscriptionDatabaseManager mSubscriptionDatabaseManager;

    @NonNull
    private final SubscriptionManager mSubscriptionManager;

    @NonNull
    private final TelephonyManager mTelephonyManager;

    @NonNull
    private final UiccController mUiccController;
    private final int mVendorApiLevel;
    private static final Set<String> DIRECT_ACCESS_SUBSCRIPTION_COLUMNS = Set.of((Object[]) new String[]{"enable_cmas_extreme_threat_alerts", "enable_cmas_severe_threat_alerts", "enable_cmas_amber_alerts", "enable_emergency_alerts", "alert_sound_duration", "alert_reminder_interval", "enable_alert_vibrate", "enable_alert_speech", "enable_etws_test_alerts", "enable_channel_50_alerts", "enable_cmas_test_alerts", "show_cmas_opt_out_dialog", "volte_vt_enabled", "vt_ims_enabled", "wfc_ims_enabled", "wfc_ims_mode", "wfc_ims_roaming_mode", "wfc_ims_roaming_enabled", "enabled_mobile_data_policies", "ims_rcs_uce_enabled", "cross_sim_calling_enabled", "rcs_config", "allowed_network_types_for_reasons", "d2d_sharing_status", "voims_opt_in_status", "d2d_sharing_contacts", "nr_advanced_calling_enabled", "satellite_enabled", "satellite_attach_enabled_for_carrier", "is_ntn", "satellite_entitlement_status", "satellite_entitlement_plmns"});

    @NonNull
    private static final BinderWrapper BINDER_WRAPPER = new BinderWrapper();

    @NonNull
    private final LocalLog mLocalLog = new LocalLog(256);

    @NonNull
    private final SubscriptionMap<Integer, Integer> mSlotIndexToSubId = new SubscriptionMap<>();

    @NonNull
    private final Set<SubscriptionManagerServiceCallback> mSubscriptionManagerServiceCallbacks = new ArraySet();
    private Map<Integer, List<Integer>> mUserIdToAvailableSubs = new ConcurrentHashMap();
    private SubscriptionManagerServiceWrapper mWrapper = new SubscriptionManagerServiceWrapper();

    @VisibleForTesting
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static class SubscriptionMap<K, V> extends ConcurrentHashMap<K, V> {
        @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
        public void clear() {
            super.clear();
            SubscriptionManager.invalidateSubscriptionManagerServiceCaches();
        }

        @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
        public V put(K k, V v) {
            V v2 = (V) super.put(k, v);
            if (!Objects.equals(v2, v)) {
                SubscriptionManager.invalidateSubscriptionManagerServiceCaches();
            }
            return v2;
        }

        @Override // java.util.concurrent.ConcurrentHashMap, java.util.AbstractMap, java.util.Map
        public V remove(Object obj) {
            V v = (V) super.remove(obj);
            if (v != null) {
                SubscriptionManager.invalidateSubscriptionManagerServiceCaches();
            }
            return v;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static class WatchedInt {
        protected int mValue;

        public WatchedInt(int i) {
            this.mValue = i;
        }

        public int get() {
            return this.mValue;
        }

        public boolean set(int i) {
            if (this.mValue == i) {
                return false;
            }
            this.mValue = i;
            SubscriptionManager.invalidateSubscriptionManagerServiceCaches();
            return true;
        }
    }

    @VisibleForTesting
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static class BinderWrapper {
        @NonNull
        public UserHandle getCallingUserHandle() {
            return Binder.getCallingUserHandle();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static class SubscriptionManagerServiceCallback {

        @NonNull
        private final Executor mExecutor;

        public void onSubscriptionChanged(int i) {
        }

        public void onUiccApplicationsEnabledChanged(int i) {
        }

        public SubscriptionManagerServiceCallback(@NonNull Executor executor) {
            this.mExecutor = executor;
        }

        @NonNull
        @VisibleForTesting
        public Executor getExecutor() {
            return this.mExecutor;
        }

        public void invokeFromExecutor(@NonNull Runnable runnable) {
            this.mExecutor.execute(runnable);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SubscriptionManagerService(@NonNull Context context, @NonNull Looper looper, @NonNull FeatureFlags featureFlags) {
        logl("Created SubscriptionManagerService");
        sInstance = this;
        this.mContext = context;
        this.mFeatureFlags = featureFlags;
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(TelephonyManager.class);
        this.mTelephonyManager = telephonyManager;
        this.mSubscriptionManager = (SubscriptionManager) context.getSystemService(SubscriptionManager.class);
        this.mEuiccManager = (EuiccManager) context.getSystemService(EuiccManager.class);
        this.mAppOpsManager = (AppOpsManager) context.getSystemService(AppOpsManager.class);
        this.mPackageManager = context.getPackageManager();
        this.mVendorApiLevel = SystemProperties.getInt("ro.vendor.api_level", Build.VERSION.DEVICE_INITIAL_SDK_INT);
        this.mUiccController = UiccController.getInstance();
        this.mOplusSubscriptionManagerService = (IOplusSubscriptionManagerService) OplusTelephonyFactory.getInstance().getFeature(IOplusSubscriptionManagerService.DEFAULT, new Object[0]);
        this.mOplusUiccManagerImpl = (IOplusUiccManager) OplusTelephonyFactory.getInstance().getFeature(IOplusUiccManager.DEFAULT, new Object[0]);
        Handler handler = new Handler(looper);
        this.mHandler = handler;
        HandlerThread handlerThread = new HandlerThread("SMSVC");
        handlerThread.start();
        this.mBackgroundHandler = new Handler(handlerThread.getLooper());
        this.mDefaultVoiceSubId = new WatchedInt(Settings.Global.getInt(context.getContentResolver(), "multi_sim_voice_call", -1)) { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService.1
            @Override // com.android.internal.telephony.subscription.SubscriptionManagerService.WatchedInt
            public boolean set(int i) {
                int i2 = this.mValue;
                if (!super.set(i)) {
                    return false;
                }
                SubscriptionManagerService.this.logl("Default voice subId changed from " + i2 + " to " + i);
                Settings.Global.putInt(SubscriptionManagerService.this.mContext.getContentResolver(), "multi_sim_voice_call", i);
                return true;
            }
        };
        this.mDefaultDataSubId = new WatchedInt(Settings.Global.getInt(context.getContentResolver(), "multi_sim_data_call", -1)) { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService.2
            @Override // com.android.internal.telephony.subscription.SubscriptionManagerService.WatchedInt
            public boolean set(int i) {
                int i2 = this.mValue;
                if (!super.set(i)) {
                    return false;
                }
                SubscriptionManagerService.this.logl("Default data subId changed from " + i2 + " to " + i);
                Settings.Global.putInt(SubscriptionManagerService.this.mContext.getContentResolver(), "multi_sim_data_call", i);
                return true;
            }
        };
        this.mDefaultSmsSubId = new WatchedInt(Settings.Global.getInt(context.getContentResolver(), "multi_sim_sms", -1)) { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService.3
            @Override // com.android.internal.telephony.subscription.SubscriptionManagerService.WatchedInt
            public boolean set(int i) {
                int i2 = this.mValue;
                if (!super.set(i)) {
                    return false;
                }
                SubscriptionManagerService.this.logl("Default SMS subId changed from " + i2 + " to " + i);
                Settings.Global.putInt(SubscriptionManagerService.this.mContext.getContentResolver(), "multi_sim_sms", i);
                return true;
            }
        };
        this.mDefaultSubId = new WatchedInt(-1);
        int[] iArr = new int[telephonyManager.getSupportedModemCount()];
        this.mSimState = iArr;
        Arrays.fill(iArr, 0);
        HandlerThread handlerThread2 = new HandlerThread("SMSVC");
        handlerThread2.start();
        Looper looper2 = handlerThread2.getLooper();
        Objects.requireNonNull(handler);
        this.mSubscriptionDatabaseManager = new SubscriptionDatabaseManager(context, looper2, featureFlags, new AnonymousClass4(new NetworkTypeController$$ExternalSyntheticLambda0(handler)));
        broadcastSubId("android.intent.action.ACTION_DEFAULT_DATA_SUBSCRIPTION_CHANGED", getDefaultDataSubId());
        broadcastSubId("android.intent.action.ACTION_DEFAULT_VOICE_SUBSCRIPTION_CHANGED", getDefaultVoiceSubId());
        broadcastSubId("android.telephony.action.DEFAULT_SMS_SUBSCRIPTION_CHANGED", getDefaultSmsSubId());
        updateDefaultSubId();
        TelephonyServiceManager.ServiceRegisterer subscriptionServiceRegisterer = TelephonyFrameworkInitializer.getTelephonyServiceManager().getSubscriptionServiceRegisterer();
        if (subscriptionServiceRegisterer.get() == null) {
            subscriptionServiceRegisterer.register(this);
        }
        handler.post(new Runnable() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda28
            @Override // java.lang.Runnable
            public final void run() {
                SubscriptionManagerService.this.lambda$new$0();
            }
        });
        SubscriptionManager.invalidateSubscriptionManagerServiceCaches();
        context.registerReceiver(new BroadcastReceiver() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService.5
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                SubscriptionManagerService.this.updateEmbeddedSubscriptions();
            }
        }, new IntentFilter("android.intent.action.USER_UNLOCKED"));
        logl("Registered iSub service");
    }

    /* renamed from: com.android.internal.telephony.subscription.SubscriptionManagerService$4, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    class AnonymousClass4 extends SubscriptionDatabaseManager.SubscriptionDatabaseManagerCallback {
        AnonymousClass4(Executor executor) {
            super(executor);
        }

        @Override // com.android.internal.telephony.subscription.SubscriptionDatabaseManager.SubscriptionDatabaseManagerCallback
        public void onInitialized() {
            SubscriptionManagerService.this.log("Subscription database has been initialized.");
            for (int i = 0; i < SubscriptionManagerService.this.mTelephonyManager.getSupportedModemCount(); i++) {
                SubscriptionManagerService.this.markSubscriptionsInactive(i);
            }
            if (SubscriptionManagerService.this.mOplusSubscriptionManagerService != null) {
                SubscriptionManagerService.this.mOplusSubscriptionManagerService.onSubscriptionDatabaseManagerInitialized();
                SubscriptionManagerService.this.log("onSubscriptionDatabaseManagerInitialized");
            }
        }

        @Override // com.android.internal.telephony.subscription.SubscriptionDatabaseManager.SubscriptionDatabaseManagerCallback
        public void onSubscriptionChanged(final int i) {
            SubscriptionManagerService.this.updateUserIdToAvailableSubs();
            SubscriptionManagerService.this.mSubscriptionManagerServiceCallbacks.forEach(new Consumer() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$4$$ExternalSyntheticLambda0
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    SubscriptionManagerService.AnonymousClass4.lambda$onSubscriptionChanged$1(i, (SubscriptionManagerService.SubscriptionManagerServiceCallback) obj);
                }
            });
            MultiSimSettingController.getInstance().notifySubscriptionInfoChanged();
            TelephonyRegistryManager telephonyRegistryManager = (TelephonyRegistryManager) SubscriptionManagerService.this.mContext.getSystemService(TelephonyRegistryManager.class);
            if (telephonyRegistryManager != null) {
                telephonyRegistryManager.notifySubscriptionInfoChanged();
            }
            SubscriptionManagerService.this.mOplusSubscriptionManagerService.notifySubscriptionsChanged();
            SubscriptionInfoInternal subscriptionInfoInternal = SubscriptionManagerService.this.mSubscriptionDatabaseManager.getSubscriptionInfoInternal(i);
            if (subscriptionInfoInternal == null || !subscriptionInfoInternal.isOpportunistic() || telephonyRegistryManager == null) {
                return;
            }
            telephonyRegistryManager.notifyOpportunisticSubscriptionInfoChanged();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onSubscriptionChanged$1(final int i, final SubscriptionManagerServiceCallback subscriptionManagerServiceCallback) {
            subscriptionManagerServiceCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$4$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    SubscriptionManagerService.SubscriptionManagerServiceCallback.this.onSubscriptionChanged(i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        if (this.mContext.getPackageManager().hasSystemFeature("android.hardware.telephony.euicc")) {
            this.mEuiccController = EuiccController.get();
        }
    }

    @NonNull
    public static SubscriptionManagerService getInstance() {
        return sInstance;
    }

    private boolean canPackageManageGroup(@NonNull final ParcelUuid parcelUuid, @NonNull String str) {
        if (parcelUuid == null) {
            throw new IllegalArgumentException("Invalid groupUuid");
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Empty callingPackage");
        }
        List list = (List) this.mSubscriptionDatabaseManager.getAllSubscriptions().stream().filter(new Predicate() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda17
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$canPackageManageGroup$1;
                lambda$canPackageManageGroup$1 = SubscriptionManagerService.lambda$canPackageManageGroup$1(parcelUuid, (SubscriptionInfoInternal) obj);
                return lambda$canPackageManageGroup$1;
            }
        }).map(new SubscriptionManagerService$$ExternalSyntheticLambda3()).collect(Collectors.toList());
        if (ArrayUtils.isEmpty(list) || str.equals(((SubscriptionInfo) list.get(0)).getGroupOwner())) {
            return true;
        }
        return checkCarrierPrivilegeOnSubList(list.stream().mapToInt(new ToIntFunction() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda18
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return ((SubscriptionInfo) obj).getSubscriptionId();
            }
        }).toArray(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$canPackageManageGroup$1(ParcelUuid parcelUuid, SubscriptionInfoInternal subscriptionInfoInternal) {
        return subscriptionInfoInternal.getGroupUuid().equals(parcelUuid.toString());
    }

    private boolean checkCarrierPrivilegeOnSubList(@NonNull int[] iArr, @NonNull String str) {
        for (int i : iArr) {
            SubscriptionInfoInternal subscriptionInfoInternal = this.mSubscriptionDatabaseManager.getSubscriptionInfoInternal(i);
            if (subscriptionInfoInternal == null) {
                loge("checkCarrierPrivilegeOnSubList: subId " + i + " does not exist.");
                return false;
            }
            if (subscriptionInfoInternal.isActive()) {
                if (!this.mTelephonyManager.hasCarrierPrivileges(i)) {
                    loge("checkCarrierPrivilegeOnSubList: Does not have carrier privilege on sub " + i);
                    return false;
                }
            } else if (!this.mSubscriptionManager.canManageSubscription(subscriptionInfoInternal.toSubscriptionInfo(), str)) {
                loge("checkCarrierPrivilegeOnSubList: cannot manage sub " + i);
                return false;
            }
        }
        return true;
    }

    public void syncGroupedSetting(final int i) {
        this.mHandler.post(new Runnable() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda16
            @Override // java.lang.Runnable
            public final void run() {
                SubscriptionManagerService.this.lambda$syncGroupedSetting$2(i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$syncGroupedSetting$2(int i) {
        if (this.mSubscriptionDatabaseManager.getSubscriptionInfoInternal(i) == null) {
            loge("syncSettings: Can't find subscription info for sub " + i);
            return;
        }
        this.mSubscriptionDatabaseManager.syncToGroup(i);
    }

    private boolean hasPhoneNumberAccess(int i, @NonNull String str, @Nullable String str2, @Nullable String str3) {
        try {
            return TelephonyPermissions.checkCallingOrSelfReadPhoneNumber(this.mContext, i, str, str2, str3);
        } catch (SecurityException unused) {
            return false;
        }
    }

    private boolean hasSubscriberIdentifierAccess(int i, @NonNull String str, @Nullable String str2, @Nullable String str3, boolean z) {
        try {
            return TelephonyPermissions.checkCallingOrSelfReadSubscriberIdentifiers(this.mContext, i, str, str2, str3, z);
        } catch (SecurityException unused) {
            return false;
        }
    }

    @NonNull
    private SubscriptionInfo conditionallyRemoveIdentifiers(@NonNull SubscriptionInfo subscriptionInfo, @NonNull String str, @Nullable String str2, @Nullable String str3) {
        int subscriptionId = subscriptionInfo.getSubscriptionId();
        if (this.mOplusSubscriptionManagerService.isInWhiteListForIdentityAccess(str)) {
            return subscriptionInfo;
        }
        boolean hasSubscriberIdentifierAccess = hasSubscriberIdentifierAccess(subscriptionId, str, str2, str3, true);
        boolean hasPhoneNumberAccess = hasPhoneNumberAccess(subscriptionId, str, str2, str3);
        if (hasSubscriberIdentifierAccess && hasPhoneNumberAccess) {
            return subscriptionInfo;
        }
        SubscriptionInfo.Builder builder = new SubscriptionInfo.Builder(subscriptionInfo);
        if (!hasSubscriberIdentifierAccess) {
            builder.setIccId((String) null);
            builder.setCardString((String) null);
            builder.setGroupUuid((String) null);
        }
        if (!hasPhoneNumberAccess) {
            builder.setNumber((String) null);
        }
        return builder.build();
    }

    @NonNull
    private List<String> getIccIdsOfInsertedPhysicalSims() {
        ArrayList arrayList = new ArrayList();
        UiccSlot[] uiccSlots = this.mUiccController.getUiccSlots();
        if (uiccSlots == null) {
            return arrayList;
        }
        boolean z = SystemProperties.getInt("persist.vendor.oplus.radio.esim.gpio.status", 0) == 0;
        for (UiccSlot uiccSlot : uiccSlots) {
            if (uiccSlot != null && uiccSlot.getCardState() != null && uiccSlot.getCardState().isCardPresent() && (!uiccSlot.isEuicc() || z)) {
                String iccId = uiccSlot.getIccId(0);
                if (!TextUtils.isEmpty(iccId)) {
                    arrayList.add(IccUtils.stripTrailingFs(iccId));
                }
            }
        }
        return arrayList;
    }

    public void setCarrierId(int i, int i2) {
        try {
            this.mSubscriptionDatabaseManager.setCarrierId(i, i2);
        } catch (IllegalArgumentException unused) {
            loge("setCarrierId: invalid subId=" + i);
        }
    }

    public void setMccMnc(int i, @NonNull String str) {
        try {
            this.mSubscriptionDatabaseManager.setMcc(i, str.substring(0, 3));
            this.mSubscriptionDatabaseManager.setMnc(i, str.substring(3));
        } catch (IllegalArgumentException unused) {
            loge("setMccMnc: invalid subId=" + i);
        }
    }

    public void setNtn(int i, boolean z) {
        if (this.mFeatureFlags.oemEnabledSatelliteFlag()) {
            try {
                this.mSubscriptionDatabaseManager.setNtn(i, z ? 1 : 0);
            } catch (IllegalArgumentException unused) {
                loge("setOnlyNonTerrestrialNetwork: invalid subId=" + i);
            }
        }
    }

    public void setCountryIso(int i, @NonNull String str) {
        try {
            this.mSubscriptionDatabaseManager.setCountryIso(i, str);
        } catch (IllegalArgumentException unused) {
            loge("setCountryIso: invalid subId=" + i);
        }
    }

    public void setCarrierName(int i, @NonNull String str) {
        try {
            this.mSubscriptionDatabaseManager.setCarrierName(i, str);
        } catch (IllegalArgumentException unused) {
            loge("setCarrierName: invalid subId=" + i);
        }
    }

    @RequiresPermission("android.permission.MODIFY_PHONE_STATE")
    public void setGroupOwner(int i, @NonNull String str) {
        enforcePermissions("setGroupOwner", "android.permission.MODIFY_PHONE_STATE");
        try {
            this.mSubscriptionDatabaseManager.setGroupOwner(i, str);
        } catch (IllegalArgumentException unused) {
            loge("setManaged: invalid subId=" + i);
        }
    }

    public void setLastUsedTPMessageReference(int i, int i2) {
        try {
            this.mSubscriptionDatabaseManager.setLastUsedTPMessageReference(i, i2);
        } catch (IllegalArgumentException unused) {
            loge("setLastUsedTPMessageReference: invalid subId=" + i);
        }
    }

    public void setEnabledMobileDataPolicies(int i, @NonNull String str) {
        try {
            this.mSubscriptionDatabaseManager.setEnabledMobileDataPolicies(i, str);
        } catch (IllegalArgumentException unused) {
            loge("setEnabledMobileDataPolicies: invalid subId=" + i);
        }
    }

    public void setNumberFromIms(int i, @NonNull String str) {
        try {
            this.mSubscriptionDatabaseManager.setNumberFromIms(i, str);
        } catch (IllegalArgumentException unused) {
            loge("setNumberFromIms: invalid subId=" + i);
        }
    }

    public void markSubscriptionsInactive(final int i) {
        logl("markSubscriptionsInactive: slot " + i);
        this.mSlotIndexToSubId.remove(Integer.valueOf(i));
        this.mSubscriptionDatabaseManager.getAllSubscriptions().stream().filter(new Predicate() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda31
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$markSubscriptionsInactive$3;
                lambda$markSubscriptionsInactive$3 = SubscriptionManagerService.lambda$markSubscriptionsInactive$3(i, (SubscriptionInfoInternal) obj);
                return lambda$markSubscriptionsInactive$3;
            }
        }).forEach(new Consumer() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda32
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                SubscriptionManagerService.this.lambda$markSubscriptionsInactive$4((SubscriptionInfoInternal) obj);
            }
        });
        updateGroupDisabled();
        logl("markSubscriptionsInactive: current mapping " + slotMappingToString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$markSubscriptionsInactive$3(int i, SubscriptionInfoInternal subscriptionInfoInternal) {
        return subscriptionInfoInternal.getSimSlotIndex() == i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$markSubscriptionsInactive$4(SubscriptionInfoInternal subscriptionInfoInternal) {
        this.mSubscriptionDatabaseManager.setSimSlotIndex(subscriptionInfoInternal.getSubscriptionId(), -1);
        this.mSubscriptionDatabaseManager.setPortIndex(subscriptionInfoInternal.getSubscriptionId(), getPortIndex(subscriptionInfoInternal.getIccId()));
    }

    private static int getNameSourcePriority(int i) {
        return Math.max(0, Arrays.asList(-1, 0, 4, 1, 3, 2).indexOf(Integer.valueOf(i)));
    }

    private int getColor() {
        int[] intArray = this.mContext.getResources().getIntArray(17236231);
        if (intArray.length == 0) {
            return -1;
        }
        return intArray[new Random().nextInt(intArray.length)];
    }

    private int getPortIndex(@NonNull String str) {
        int portIndexFromIccId;
        for (UiccSlot uiccSlot : this.mUiccController.getUiccSlots()) {
            if (uiccSlot != null && (portIndexFromIccId = uiccSlot.getPortIndexFromIccId(str)) != -1) {
                return portIndexFromIccId;
            }
        }
        return -1;
    }

    private int insertSubscriptionInfo(@NonNull String str, int i, @Nullable String str2, int i2) {
        SubscriptionInfoInternal.Builder allowedNetworkTypesForReasons = new SubscriptionInfoInternal.Builder().setIccId(str).setCardString(str).setSimSlotIndex(i).setType(i2).setIconTint(getColor()).setAllowedNetworkTypesForReasons(Phone.convertAllowedNetworkTypeMapIndexToDbName(0) + "=" + RadioAccessFamily.getRafFromNetworkType(RILConstants.PREFERRED_NETWORK_MODE));
        if (str2 != null) {
            allowedNetworkTypesForReasons.setDisplayName(str2);
        }
        int insertSubscriptionInfo = this.mSubscriptionDatabaseManager.insertSubscriptionInfo(allowedNetworkTypesForReasons.build());
        logl("insertSubscriptionInfo: Inserted a new subscription. subId=" + insertSubscriptionInfo + ", slotIndex=" + i + ", iccId=" + SubscriptionInfo.getPrintableId(str) + ", displayName=" + str2 + ", type=" + SubscriptionManager.subscriptionTypeToString(i2));
        return insertSubscriptionInfo;
    }

    public void updateEmbeddedSubscriptions(@NonNull final List<Integer> list, @Nullable final Runnable runnable) {
        this.mBackgroundHandler.post(new Runnable() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda25
            @Override // java.lang.Runnable
            public final void run() {
                SubscriptionManagerService.this.lambda$updateEmbeddedSubscriptions$9(runnable, list);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0215 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ void lambda$updateEmbeddedSubscriptions$9(final java.lang.Runnable r17, java.util.List r18) {
        /*
            Method dump skipped, instructions count: 688
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.subscription.SubscriptionManagerService.lambda$updateEmbeddedSubscriptions$9(java.lang.Runnable, java.util.List):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$updateEmbeddedSubscriptions$5(Set set, SubscriptionInfoInternal subscriptionInfoInternal) {
        return !set.contains(Integer.valueOf(subscriptionInfoInternal.getSubscriptionId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateEmbeddedSubscriptions$6(SubscriptionInfoInternal subscriptionInfoInternal) {
        logl("updateEmbeddedSubscriptions: Mark the deleted sub " + subscriptionInfoInternal.getSubscriptionId() + " as non-embedded.");
        this.mSubscriptionDatabaseManager.setEmbedded(subscriptionInfoInternal.getSubscriptionId(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$updateEmbeddedSubscriptions$7(SubscriptionInfoInternal subscriptionInfoInternal) {
        return subscriptionInfoInternal.isEmbedded() && subscriptionInfoInternal.isActive() && subscriptionInfoInternal.getPortIndex() == -1 && this.mSimState[subscriptionInfoInternal.getSimSlotIndex()] == 10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateEmbeddedSubscriptions$8(Runnable runnable) {
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateEmbeddedSubscriptions() {
        UiccSlot[] uiccSlots = this.mUiccController.getUiccSlots();
        if (uiccSlots != null) {
            ArrayList arrayList = new ArrayList();
            for (UiccSlot uiccSlot : uiccSlots) {
                if (uiccSlot != null && uiccSlot.isEuicc() && uiccSlot.getUiccCard() != null) {
                    arrayList.add(Integer.valueOf(this.mUiccController.convertToPublicCardId(uiccSlot.getUiccCard().getCardId())));
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            updateEmbeddedSubscriptions(arrayList, null);
        }
    }

    public boolean areUiccAppsEnabledOnCard(int i) {
        SubscriptionInfoInternal subscriptionInfoInternalByIccId;
        if (this.mUiccController.getUiccSlotForPhone(i) == null) {
            return false;
        }
        UiccPort uiccPort = this.mUiccController.getUiccPort(i);
        String iccId = uiccPort == null ? null : uiccPort.getIccId();
        IOplusUiccManager iOplusUiccManager = this.mOplusUiccManagerImpl;
        if (iOplusUiccManager != null) {
            iccId = iOplusUiccManager.getIccid(i);
        }
        return (iccId == null || (subscriptionInfoInternalByIccId = this.mSubscriptionDatabaseManager.getSubscriptionInfoInternalByIccId(IccUtils.stripTrailingFs(iccId))) == null || !subscriptionInfoInternalByIccId.areUiccApplicationsEnabled()) ? false : true;
    }

    @NonNull
    private String getIccId(int i) {
        UiccPort uiccPort = this.mUiccController.getUiccPort(i);
        return uiccPort == null ? PhoneConfigurationManager.SSSS : TextUtils.emptyIfNull(IccUtils.stripTrailingFs(uiccPort.getIccId()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean areAllSubscriptionsLoaded() {
        for (int i = 0; i < this.mTelephonyManager.getActiveModemCount(); i++) {
            UiccSlot uiccSlotForPhone = this.mUiccController.getUiccSlotForPhone(i);
            if (uiccSlotForPhone == null) {
                log("areAllSubscriptionsLoaded: slot is null. phoneId=" + i);
                IOplusSubscriptionManagerService iOplusSubscriptionManagerService = this.mOplusSubscriptionManagerService;
                if (iOplusSubscriptionManagerService == null || !iOplusSubscriptionManagerService.onCheckIfSubscriptionLoaded(i)) {
                    return false;
                }
                log("areAllSubscriptionsLoaded: add for mtk to check other phoneId");
            } else {
                if (!uiccSlotForPhone.isActive()) {
                    log("areAllSubscriptionsLoaded: slot is inactive. phoneId=" + i);
                    return false;
                }
                if (uiccSlotForPhone.isEuicc() && this.mUiccController.getUiccPort(i) == null) {
                    log("Wait for port corresponding to phone " + i + " to be active, portIndex is " + uiccSlotForPhone.getPortIndexFromPhoneId(i));
                    return false;
                }
                if (this.mSimState[i] == 6 && !PhoneFactory.getPhone(i).getIccCard().isEmptyProfile() && areUiccAppsEnabledOnCard(i)) {
                    log("areAllSubscriptionsLoaded: NOT_READY is not a final state.");
                    return false;
                }
                if (this.mSimState[i] == 0) {
                    log("areAllSubscriptionsLoaded: SIM " + i + " state is still unknown.");
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSubscription(final int i) {
        int i2;
        String cardId;
        int i3 = this.mSimState[i];
        log("updateSubscription: phoneId=" + i + ", simState=" + TelephonyManager.simStateToString(i3));
        UiccSlot[] uiccSlots = this.mUiccController.getUiccSlots();
        int length = uiccSlots.length;
        for (int i4 = 0; i4 < length; i4++) {
            UiccSlot uiccSlot = uiccSlots[i4];
            if (uiccSlot != null) {
                log("  " + uiccSlot);
            }
        }
        SubscriptionInfoInternal subscriptionInfoInternalByIccId = this.mSubscriptionDatabaseManager.getSubscriptionInfoInternalByIccId(getIccId(i));
        IOplusDataNetworkController iOplusDataNetworkController = (IOplusDataNetworkController) OplusTelephonyFactory.getFeatureFromCache(i, IOplusDataNetworkController.DEFAULT);
        if (i3 == 1) {
            SatelliteController satelliteController = SatelliteController.getInstance();
            if ((satelliteController == null || (!satelliteController.isSatelliteEnabled() && !satelliteController.isSatelliteBeingEnabled())) && !this.mOplusSubscriptionManagerService.isNeedIgnoreReEnableSubinfo()) {
                final List<String> iccIdsOfInsertedPhysicalSims = getIccIdsOfInsertedPhysicalSims();
                this.mSubscriptionDatabaseManager.getAllSubscriptions().stream().filter(new Predicate() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda42
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        boolean lambda$updateSubscription$10;
                        lambda$updateSubscription$10 = SubscriptionManagerService.lambda$updateSubscription$10(iccIdsOfInsertedPhysicalSims, (SubscriptionInfoInternal) obj);
                        return lambda$updateSubscription$10;
                    }
                }).forEach(new Consumer() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda43
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        SubscriptionManagerService.this.lambda$updateSubscription$11((SubscriptionInfoInternal) obj);
                    }
                });
            }
            if (this.mSlotIndexToSubId.containsKey(Integer.valueOf(i))) {
                markSubscriptionsInactive(i);
            }
            if (iOplusDataNetworkController != null) {
                iOplusDataNetworkController.resetPcoState(i);
            }
            this.mOplusSubscriptionManagerService.handleSimAbsentExt(i);
            if (Flags.clearCachedImsPhoneNumberWhenDeviceLostImsRegistration()) {
                setNumberFromIms(getSubId(i), new String(PhoneConfigurationManager.SSSS));
            }
        } else if (i3 == 6) {
            IccCard iccCard = PhoneFactory.getPhone(i).getIccCard();
            if (iccCard.isEmptyProfile()) {
                log("updateSubscription: iccCard has empty profile.");
            }
            if (!iccCard.isEmptyProfile() && (areUiccAppsEnabledOnCard(i) || this.mOplusSubscriptionManagerService.isSubscriptionSwitchedBySimRefresh(i))) {
                log("updateSubscription: SIM_STATE_NOT_READY is not a final state. Will update subscription later.");
                return;
            }
            logl("updateSubscription: UICC app disabled on slot " + i);
            markSubscriptionsInactive(i);
            if (Flags.clearCachedImsPhoneNumberWhenDeviceLostImsRegistration()) {
                setNumberFromIms(getSubId(i), new String(PhoneConfigurationManager.SSSS));
            }
            this.mOplusSubscriptionManagerService.handleSimNotReadyExt(i);
        } else {
            final String iccId = getIccId(i);
            if (i3 == 2 || i3 == 3 || i3 == 4) {
                iccId = this.mOplusSubscriptionManagerService.handleSimLockedExt(i);
            }
            log("updateSubscription: Found iccId=" + SubscriptionInfo.getPrintableId(iccId) + " on phone " + i);
            if (i3 == 10 && TextUtils.isEmpty(iccId)) {
                log("changed iccid to full F");
                iccId = "FFFFFFFFFFFFFFFFFFFF";
            }
            SubscriptionInfoInternal orElse = this.mSubscriptionDatabaseManager.getAllSubscriptions().stream().filter(new Predicate() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda44
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    boolean lambda$updateSubscription$12;
                    lambda$updateSubscription$12 = SubscriptionManagerService.lambda$updateSubscription$12(i, iccId, (SubscriptionInfoInternal) obj);
                    return lambda$updateSubscription$12;
                }
            }).findFirst().orElse(null);
            if (orElse != null) {
                log("updateSubscription: Found previous active sub " + orElse.getSubscriptionId() + " that doesn't match current iccid on slot " + i + ".");
                markSubscriptionsInactive(i);
            }
            if (!TextUtils.isEmpty(iccId)) {
                SubscriptionInfoInternal subscriptionInfoInternalByIccId2 = this.mSubscriptionDatabaseManager.getSubscriptionInfoInternalByIccId(iccId);
                if (subscriptionInfoInternalByIccId2 == null) {
                    i2 = insertSubscriptionInfo(iccId, i, null, 0);
                    subscriptionInfoInternalByIccId2 = this.mSubscriptionDatabaseManager.getSubscriptionInfoInternal(i2);
                    if (subscriptionInfoInternalByIccId2 != null && subscriptionInfoInternalByIccId2.getDisplayName() == null) {
                        this.mSubscriptionDatabaseManager.setDisplayName(i2, this.mContext.getResources().getString(R.string.fingerprint_error_security_update_required, Integer.valueOf(getCardNumber(i2))));
                        subscriptionInfoInternalByIccId2 = this.mSubscriptionDatabaseManager.getSubscriptionInfoInternal(i2);
                    }
                    if (subscriptionInfoInternalByIccId2 != null) {
                        log("updateSubscription: displayName = " + subscriptionInfoInternalByIccId2.getDisplayName());
                    }
                    if (iOplusDataNetworkController != null) {
                        iOplusDataNetworkController.updateMapValue(i, 1);
                        iOplusDataNetworkController.updateWaitloadSimMapValue(i, 1);
                    }
                } else {
                    int subscriptionId = subscriptionInfoInternalByIccId2.getSubscriptionId();
                    log("updateSubscription: Found existing subscription. subId= " + subscriptionId + ", phoneId=" + i);
                    if (iOplusDataNetworkController != null && iOplusDataNetworkController.getWaitLoadSimStatus(i) == 0) {
                        log("Record sim as old sim");
                        iOplusDataNetworkController.updateMapValue(i, 0);
                    }
                    i2 = subscriptionId;
                }
                this.mOplusSubscriptionManagerService.updateSimName(i, iccId, i2, subscriptionInfoInternalByIccId2);
                SubscriptionInfoInternal subscriptionInfoInternal = this.mSubscriptionDatabaseManager.getSubscriptionInfoInternal(i2);
                if (subscriptionInfoInternal != null && subscriptionInfoInternal.areUiccApplicationsEnabled()) {
                    this.mSlotIndexToSubId.put(Integer.valueOf(i), Integer.valueOf(i2));
                    this.mSubscriptionDatabaseManager.setSimSlotIndex(i2, i);
                    logl("updateSubscription: current mapping " + slotMappingToString());
                }
                UiccCard uiccCardForPhone = this.mUiccController.getUiccCardForPhone(i);
                if (uiccCardForPhone != null && (cardId = uiccCardForPhone.getCardId()) != null) {
                    this.mSubscriptionDatabaseManager.setCardString(i2, cardId);
                }
                if (i3 == 5) {
                    this.mOplusSubscriptionManagerService.handleSimReadyExt(i);
                }
                this.mSubscriptionDatabaseManager.setPortIndex(i2, getPortIndex(iccId));
                if (i3 == 10) {
                    String simOperatorNumeric = this.mTelephonyManager.getSimOperatorNumeric(i2);
                    if (!TextUtils.isEmpty(simOperatorNumeric)) {
                        if (i2 == getDefaultSubId()) {
                            MccTable.updateMccMncConfiguration(this.mContext, simOperatorNumeric);
                        }
                        setMccMnc(i2, simOperatorNumeric);
                    } else {
                        loge("updateSubscription: mcc/mnc is empty");
                    }
                    String simCountryIsoForPhone = TelephonyManager.getSimCountryIsoForPhone(i);
                    if (!TextUtils.isEmpty(simCountryIsoForPhone)) {
                        setCountryIso(i2, simCountryIsoForPhone);
                    } else {
                        loge("updateSubscription: sim country iso is null");
                    }
                    String line1Number = PhoneFactory.getPhone(i).getLine1Number();
                    if (!TextUtils.isEmpty(line1Number)) {
                        setDisplayNumber(line1Number, i2);
                    }
                    String subscriberId = this.mTelephonyManager.createForSubscriptionId(i2).getSubscriberId();
                    if (subscriberId != null) {
                        this.mSubscriptionDatabaseManager.setImsi(i2, subscriberId);
                    }
                    IccCard iccCard2 = PhoneFactory.getPhone(i).getIccCard();
                    if (iccCard2 != null) {
                        IccRecords iccRecords = iccCard2.getIccRecords();
                        if (iccRecords != null) {
                            String[] ehplmns = iccRecords.getEhplmns();
                            if (ehplmns != null) {
                                this.mSubscriptionDatabaseManager.setEhplmns(i2, ehplmns);
                            }
                            String[] plmnsFromHplmnActRecord = iccRecords.getPlmnsFromHplmnActRecord();
                            if (plmnsFromHplmnActRecord != null) {
                                this.mSubscriptionDatabaseManager.setHplmns(i2, plmnsFromHplmnActRecord);
                            }
                        } else {
                            loge("updateSubscription: ICC records are not available.");
                        }
                    } else {
                        loge("updateSubscription: ICC card is not available.");
                    }
                    Bundle call = this.mContext.getContentResolver().call(SubscriptionManager.SIM_INFO_BACKUP_AND_RESTORE_CONTENT_URI, "restoreSimSpecificSettings", iccId, (Bundle) null);
                    this.mOplusSubscriptionManagerService.handleSimLoadedExt(i);
                    if (call != null && call.getBoolean("restoreSimSpecificSettingsDatabaseUpdated")) {
                        logl("Sim specific settings changed the database.");
                        this.mSubscriptionDatabaseManager.reloadDatabaseSync();
                        if (this.mFeatureFlags.backupAndRestoreForEnable2g()) {
                            PhoneFactory.getPhone(i).loadAllowedNetworksFromSubscriptionDatabase();
                        }
                    }
                }
                log("updateSubscription: " + this.mSubscriptionDatabaseManager.getSubscriptionInfoInternal(i2));
            } else {
                log("updateSubscription: No ICCID available for phone " + i);
                this.mSlotIndexToSubId.remove(Integer.valueOf(i));
                logl("updateSubscription: current mapping " + slotMappingToString());
            }
        }
        if (areAllSubscriptionsLoaded()) {
            log("Notify all subscriptions loaded.");
            MultiSimSettingController.getInstance().notifyAllSubscriptionLoaded();
            PhoneSwitcher phoneSwitcher = PhoneSwitcher.getInstance();
            if (phoneSwitcher != null) {
                phoneSwitcher.notifySubInfoReady();
            }
        }
        updateGroupDisabled();
        updateDefaultSubId();
        if (this.mOplusSubscriptionManagerService != null) {
            this.mOplusSubscriptionManagerService.updateSubscriptionExt(subscriptionInfoInternalByIccId, i, getSubId(i));
        }
        if (this.mSlotIndexToSubId.containsKey(Integer.valueOf(i)) && isEsimBootStrapProvisioningActiveForSubId(this.mSlotIndexToSubId.get(Integer.valueOf(i)).intValue())) {
            startEsimBootstrapTimer();
        } else {
            cancelEsimBootstrapTimer();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$updateSubscription$10(List list, SubscriptionInfoInternal subscriptionInfoInternal) {
        return (list.contains(subscriptionInfoInternal.getIccId()) || subscriptionInfoInternal.isEmbedded()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateSubscription$11(SubscriptionInfoInternal subscriptionInfoInternal) {
        int subscriptionId = subscriptionInfoInternal.getSubscriptionId();
        log("updateSubscription: Re-enable Uicc application on sub " + subscriptionId);
        this.mSubscriptionDatabaseManager.setUiccApplicationsEnabled(subscriptionId, true);
        this.mSubscriptionDatabaseManager.setPortIndex(subscriptionId, -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$updateSubscription$12(int i, String str, SubscriptionInfoInternal subscriptionInfoInternal) {
        return subscriptionInfoInternal.getSimSlotIndex() == i && !str.equals(subscriptionInfoInternal.getIccId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelEsimBootstrapTimer() {
        CountDownTimer countDownTimer = bootstrapProvisioningTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            bootstrapProvisioningTimer = null;
            log("bootstrapProvisioningTimer timer cancelled.");
        }
    }

    private void startEsimBootstrapTimer() {
        if (bootstrapProvisioningTimer == null) {
            bootstrapProvisioningTimer = new CountDownTimer(1200000L, 1200000L) { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService.6
                @Override // android.os.CountDownTimer
                public void onTick(long j) {
                }

                @Override // android.os.CountDownTimer
                public void onFinish() {
                    AnomalyReporter.reportAnomaly(UUID.fromString("40587b0f-27c9-4b39-b94d-71fc9771f354"), "eSim bootstrap has been active for too long.");
                    SubscriptionManagerService.this.log("bootstrapProvisioningTimer: timer finished esim was not disabled.");
                    SubscriptionManagerService.this.cancelEsimBootstrapTimer();
                }
            }.start();
            log("bootstrapProvisioningTimer timer started.");
        }
    }

    @VisibleForTesting
    public int calculateUsageSetting(int i, int i2) {
        try {
            int[] intArray = this.mContext.getResources().getIntArray(17236170);
            if (intArray != null) {
                if (intArray.length >= 1) {
                    if (i < 0 || i > 2) {
                        log("calculateUsageSetting: Updating usage setting for current subscription");
                        i = 0;
                    }
                    if (i2 >= 0 && i2 <= 2) {
                        if (i2 == 0) {
                            return i2;
                        }
                        for (int i3 : intArray) {
                            if (i2 == i3) {
                                return i2;
                            }
                        }
                        return i;
                    }
                    loge("calculateUsageSetting: Invalid usage setting!" + i2);
                }
            }
            return i;
        } catch (Resources.NotFoundException unused) {
            loge("calculateUsageSetting: Failed to load usage setting resources!");
            return i;
        }
    }

    public void updateSubscriptionByCarrierConfig(final int i, @NonNull final String str, @NonNull final PersistableBundle persistableBundle, @NonNull final Runnable runnable) {
        this.mHandler.post(new Runnable() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda24
            @Override // java.lang.Runnable
            public final void run() {
                SubscriptionManagerService.this.lambda$updateSubscriptionByCarrierConfig$13(i, str, persistableBundle, runnable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateSubscriptionByCarrierConfig$13(int i, String str, PersistableBundle persistableBundle, Runnable runnable) {
        updateSubscriptionByCarrierConfigInternal(i, str, persistableBundle);
        runnable.run();
    }

    private void updateSubscriptionByCarrierConfigInternal(int i, @NonNull String str, @NonNull PersistableBundle persistableBundle) {
        int i2;
        log("updateSubscriptionByCarrierConfig: phoneId=" + i + ", configPackageName=" + str);
        if (!SubscriptionManager.isValidPhoneId(i) || TextUtils.isEmpty(str) || persistableBundle == null) {
            StringBuilder sb = new StringBuilder();
            sb.append("updateSubscriptionByCarrierConfig: Failed to update the subscription. phoneId=");
            sb.append(i);
            sb.append(" configPackageName=");
            sb.append(str);
            sb.append(" config=");
            sb.append(persistableBundle == null ? "null" : Integer.valueOf(persistableBundle.hashCode()));
            loge(sb.toString());
            return;
        }
        if (!this.mSlotIndexToSubId.containsKey(Integer.valueOf(i))) {
            log("updateSubscriptionByCarrierConfig: No subscription is active for phone being updated.");
            return;
        }
        int intValue = this.mSlotIndexToSubId.get(Integer.valueOf(i)).intValue();
        SubscriptionInfoInternal subscriptionInfoInternal = this.mSubscriptionDatabaseManager.getSubscriptionInfoInternal(intValue);
        if (subscriptionInfoInternal == null) {
            loge("updateSubscriptionByCarrierConfig: Couldn't retrieve subscription info for current subscription. subId=" + intValue);
            return;
        }
        UiccAccessRule[] decodeRulesFromCarrierConfig = UiccAccessRule.decodeRulesFromCarrierConfig(persistableBundle.getStringArray("carrier_certificate_string_array"));
        if (decodeRulesFromCarrierConfig != null) {
            this.mSubscriptionDatabaseManager.setCarrierConfigAccessRules(intValue, decodeRulesFromCarrierConfig);
        }
        this.mSubscriptionDatabaseManager.setOpportunistic(intValue, persistableBundle.getBoolean("is_opportunistic_subscription_bool", subscriptionInfoInternal.isOpportunistic()));
        String string = persistableBundle.getString("subscription_group_uuid_string", PhoneConfigurationManager.SSSS);
        String groupUuid = subscriptionInfoInternal.getGroupUuid();
        if (!TextUtils.isEmpty(string)) {
            try {
                ParcelUuid fromString = ParcelUuid.fromString(string);
                if (string.equals("00000000-0000-0000-0000-000000000000")) {
                    this.mSubscriptionDatabaseManager.setGroupUuid(intValue, PhoneConfigurationManager.SSSS);
                } else if (canPackageManageGroup(fromString, str)) {
                    this.mSubscriptionDatabaseManager.setGroupUuid(intValue, string);
                    this.mSubscriptionDatabaseManager.setGroupOwner(intValue, str);
                    log("updateSubscriptionByCarrierConfig: Group added for sub " + intValue);
                } else {
                    loge("updateSubscriptionByCarrierConfig: configPackageName " + str + " doesn't own groupUuid " + fromString);
                }
                if (!string.equals(groupUuid)) {
                    MultiSimSettingController.getInstance().notifySubscriptionGroupChanged(fromString);
                }
            } catch (IllegalArgumentException unused) {
                loge("updateSubscriptionByCarrierConfig: Invalid Group UUID=" + string);
            }
        }
        updateGroupDisabled();
        int i3 = persistableBundle.getInt("cellular_usage_setting_int", -1);
        int calculateUsageSetting = calculateUsageSetting(subscriptionInfoInternal.getUsageSetting(), i3);
        if (calculateUsageSetting != subscriptionInfoInternal.getUsageSetting()) {
            this.mSubscriptionDatabaseManager.setUsageSetting(intValue, calculateUsageSetting);
            log("updateSubscriptionByCarrierConfig: UsageSetting changed, oldSetting=" + SubscriptionManager.usageSettingToString(subscriptionInfoInternal.getUsageSetting()) + " preferredSetting=" + SubscriptionManager.usageSettingToString(i3) + " newSetting=" + SubscriptionManager.usageSettingToString(calculateUsageSetting));
        }
        if (this.mFeatureFlags.dataOnlyCellularService()) {
            int[] intArray = persistableBundle.getIntArray("cellular_service_capabilities_int_array");
            boolean z = false;
            if (intArray != null) {
                int length = intArray.length;
                int i4 = 0;
                i2 = 0;
                while (true) {
                    if (i4 >= length) {
                        z = true;
                        break;
                    }
                    int i5 = intArray[i4];
                    if (i5 < 1 || i5 > 3) {
                        break;
                    }
                    i2 |= SubscriptionManager.serviceCapabilityToBitmask(i5);
                    i4++;
                }
            } else {
                i2 = 0;
            }
            if (!z) {
                i2 = SubscriptionManager.getAllServiceCapabilityBitmasks();
            }
            if (i2 != subscriptionInfoInternal.getServiceCapabilities()) {
                log("updateSubscriptionByCarrierConfig: serviceCapabilities updated from " + subscriptionInfoInternal.getServiceCapabilities() + " to " + i2);
                this.mSubscriptionDatabaseManager.setServiceCapabilities(intValue, i2);
            }
        }
    }

    @NonNull
    @RequiresPermission(anyOf = {"android.permission.READ_PHONE_STATE", "android.permission.READ_PRIVILEGED_PHONE_STATE", "carrier privileges"})
    public List<SubscriptionInfo> getAllSubInfoList(@NonNull final String str, @Nullable final String str2) {
        if (!TelephonyPermissions.checkReadPhoneStateOnAnyActiveSub(this.mContext, Binder.getCallingPid(), Binder.getCallingUid(), str, str2, "getAllSubInfoList")) {
            throw new SecurityException("Need READ_PHONE_STATE, READ_PRIVILEGED_PHONE_STATE, or carrier privilege");
        }
        enforceTelephonyFeatureWithException(str, "getAllSubInfoList");
        return (List) getSubscriptionInfoStreamAsUser(BINDER_WRAPPER.getCallingUserHandle()).filter(new Predicate() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda26
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$getAllSubInfoList$14;
                lambda$getAllSubInfoList$14 = SubscriptionManagerService.this.lambda$getAllSubInfoList$14(str, str2, (SubscriptionInfoInternal) obj);
                return lambda$getAllSubInfoList$14;
            }
        }).map(new Function() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda27
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                SubscriptionInfo lambda$getAllSubInfoList$15;
                lambda$getAllSubInfoList$15 = SubscriptionManagerService.this.lambda$getAllSubInfoList$15(str, str2, (SubscriptionInfoInternal) obj);
                return lambda$getAllSubInfoList$15;
            }
        }).sorted(Comparator.comparing(new SubscriptionManagerService$$ExternalSyntheticLambda22()).thenComparing(new SubscriptionManagerService$$ExternalSyntheticLambda23())).collect(Collectors.toList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$getAllSubInfoList$14(String str, String str2, SubscriptionInfoInternal subscriptionInfoInternal) {
        return TelephonyPermissions.checkCallingOrSelfReadPhoneStateNoThrow(this.mContext, subscriptionInfoInternal.getSubscriptionId(), str, str2, "getAllSubInfoList");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ SubscriptionInfo lambda$getAllSubInfoList$15(String str, String str2, SubscriptionInfoInternal subscriptionInfoInternal) {
        return conditionallyRemoveIdentifiers(subscriptionInfoInternal.toSubscriptionInfo(), str, str2, "getAllSubInfoList");
    }

    @RequiresPermission(anyOf = {"android.permission.READ_PHONE_STATE", "android.permission.READ_PRIVILEGED_PHONE_STATE", "carrier privileges"})
    @Nullable
    public SubscriptionInfo getActiveSubscriptionInfo(int i, @NonNull String str, @Nullable String str2) {
        if (!TelephonyPermissions.checkCallingOrSelfReadPhoneState(this.mContext, i, str, str2, "getActiveSubscriptionInfo")) {
            throw new SecurityException("Need READ_PHONE_STATE, READ_PRIVILEGED_PHONE_STATE, or carrier privilege");
        }
        enforceTelephonyFeatureWithException(str, "getActiveSubscriptionInfo");
        SubscriptionInfoInternal subscriptionInfoInternal = this.mSubscriptionDatabaseManager.getSubscriptionInfoInternal(i);
        if (subscriptionInfoInternal == null || !subscriptionInfoInternal.isActive()) {
            return null;
        }
        return conditionallyRemoveIdentifiers(subscriptionInfoInternal.toSubscriptionInfo(), str, str2, "getActiveSubscriptionInfo");
    }

    @RequiresPermission("android.permission.READ_PRIVILEGED_PHONE_STATE")
    @Nullable
    public SubscriptionInfo getActiveSubscriptionInfoForIccId(@NonNull String str, @NonNull String str2, @Nullable String str3) {
        enforcePermissions("getActiveSubscriptionInfoForIccId", "android.permission.READ_PRIVILEGED_PHONE_STATE");
        enforceTelephonyFeatureWithException(str2, "getActiveSubscriptionInfoForIccId");
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            SubscriptionInfoInternal subscriptionInfoInternalByIccId = this.mSubscriptionDatabaseManager.getSubscriptionInfoInternalByIccId(IccUtils.stripTrailingFs(str));
            return (subscriptionInfoInternalByIccId == null || !subscriptionInfoInternalByIccId.isActive()) ? null : subscriptionInfoInternalByIccId.toSubscriptionInfo();
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    @RequiresPermission(anyOf = {"android.permission.READ_PHONE_STATE", "android.permission.READ_PRIVILEGED_PHONE_STATE", "carrier privileges"})
    @Nullable
    public SubscriptionInfo getActiveSubscriptionInfoForSimSlotIndex(int i, @NonNull String str, @Nullable String str2) {
        int intValue = this.mSlotIndexToSubId.getOrDefault(Integer.valueOf(i), -1).intValue();
        if (!TelephonyPermissions.checkCallingOrSelfReadPhoneState(this.mContext, intValue, str, str2, "getActiveSubscriptionInfoForSimSlotIndex")) {
            throw new SecurityException("Need READ_PHONE_STATE, READ_PRIVILEGED_PHONE_STATE, or carrier privilege");
        }
        enforceTelephonyFeatureWithException(str, "getActiveSubscriptionInfoForSimSlotIndex");
        if (!SubscriptionManager.isValidSlotIndex(i)) {
            throw new IllegalArgumentException("Invalid slot index " + i);
        }
        SubscriptionInfoInternal subscriptionInfoInternal = this.mSubscriptionDatabaseManager.getSubscriptionInfoInternal(intValue);
        if (subscriptionInfoInternal == null || !subscriptionInfoInternal.isActive()) {
            return null;
        }
        return conditionallyRemoveIdentifiers(subscriptionInfoInternal.toSubscriptionInfo(), str, str2, "getActiveSubscriptionInfoForSimSlotIndex");
    }

    @NonNull
    @RequiresPermission(anyOf = {"android.permission.READ_PHONE_STATE", "android.permission.READ_PRIVILEGED_PHONE_STATE", "carrier privileges"})
    public List<SubscriptionInfo> getActiveSubscriptionInfoList(@NonNull final String str, @Nullable final String str2, boolean z) {
        if (!TelephonyPermissions.checkReadPhoneStateOnAnyActiveSub(this.mContext, Binder.getCallingPid(), Binder.getCallingUid(), str, str2, "getActiveSubscriptionInfoList")) {
            loge("getActiveSubscriptionInfoList: " + str + " does not have enough permission. Returning empty list here.");
            return Collections.emptyList();
        }
        enforceTelephonyFeatureWithException(str, "getActiveSubscriptionInfoList");
        if (z) {
            enforcePermissionAccessAllUserProfiles();
        }
        return (List) getSubscriptionInfoStreamAsUser(z ? UserHandle.ALL : BINDER_WRAPPER.getCallingUserHandle()).filter(new SubscriptionManagerService$$ExternalSyntheticLambda2()).map(new Function() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda37
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                SubscriptionInfo lambda$getActiveSubscriptionInfoList$16;
                lambda$getActiveSubscriptionInfoList$16 = SubscriptionManagerService.this.lambda$getActiveSubscriptionInfoList$16(str, str2, (SubscriptionInfoInternal) obj);
                return lambda$getActiveSubscriptionInfoList$16;
            }
        }).sorted(Comparator.comparing(new SubscriptionManagerService$$ExternalSyntheticLambda22()).thenComparing(new SubscriptionManagerService$$ExternalSyntheticLambda23())).collect(Collectors.toList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ SubscriptionInfo lambda$getActiveSubscriptionInfoList$16(String str, String str2, SubscriptionInfoInternal subscriptionInfoInternal) {
        return conditionallyRemoveIdentifiers(subscriptionInfoInternal.toSubscriptionInfo(), str, str2, "getActiveSubscriptionInfoList");
    }

    @RequiresPermission(anyOf = {"android.permission.READ_PHONE_STATE", "android.permission.READ_PRIVILEGED_PHONE_STATE", "carrier privileges"})
    public int getActiveSubInfoCount(@NonNull String str, @Nullable String str2, boolean z) {
        if (!TelephonyPermissions.checkReadPhoneStateOnAnyActiveSub(this.mContext, Binder.getCallingPid(), Binder.getCallingUid(), str, str2, "getAllSubInfoList")) {
            throw new SecurityException("Need READ_PHONE_STATE, READ_PRIVILEGED_PHONE_STATE, or carrier privilege");
        }
        if (z) {
            enforcePermissionAccessAllUserProfiles();
        }
        enforceTelephonyFeatureWithException(str, "getActiveSubInfoCount");
        return getActiveSubIdListAsUser(false, z ? UserHandle.ALL : BINDER_WRAPPER.getCallingUserHandle()).length;
    }

    private void enforcePermissionAccessAllUserProfiles() {
        if (this.mFeatureFlags.enforceSubscriptionUserFilter()) {
            enforcePermissions("To access across profiles", "android.permission.INTERACT_ACROSS_USERS", "android.permission.INTERACT_ACROSS_USERS_FULL", "android.permission.INTERACT_ACROSS_PROFILES");
        }
    }

    public int getActiveSubInfoCountMax() {
        return this.mTelephonyManager.getActiveModemCount();
    }

    @NonNull
    public List<SubscriptionInfo> getAvailableSubscriptionInfoList(@NonNull String str, @Nullable String str2) {
        enforcePermissions("getAvailableSubscriptionInfoList", "android.permission.READ_PRIVILEGED_PHONE_STATE");
        enforceTelephonyFeatureWithException(str, "getAvailableSubscriptionInfoList");
        return (List) getAvailableSubscriptionsInternalStream().sorted(Comparator.comparing(new SubscriptionDatabaseManager$$ExternalSyntheticLambda111()).thenComparing(new SubscriptionDatabaseManager$$ExternalSyntheticLambda56())).map(new SubscriptionManagerService$$ExternalSyntheticLambda3()).collect(Collectors.toList());
    }

    private Stream<SubscriptionInfoInternal> getAvailableSubscriptionsInternalStream() {
        final List<String> iccIdsOfInsertedPhysicalSims = getIccIdsOfInsertedPhysicalSims();
        return this.mSubscriptionDatabaseManager.getAllSubscriptions().stream().filter(new Predicate() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda49
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$getAvailableSubscriptionsInternalStream$17;
                lambda$getAvailableSubscriptionsInternalStream$17 = SubscriptionManagerService.this.lambda$getAvailableSubscriptionsInternalStream$17(iccIdsOfInsertedPhysicalSims, (SubscriptionInfoInternal) obj);
                return lambda$getAvailableSubscriptionsInternalStream$17;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$getAvailableSubscriptionsInternalStream$17(List list, SubscriptionInfoInternal subscriptionInfoInternal) {
        EuiccManager euiccManager;
        return subscriptionInfoInternal.isActive() || list.contains(subscriptionInfoInternal.getIccId()) || ((euiccManager = this.mEuiccManager) != null && euiccManager.isEnabled() && subscriptionInfoInternal.isEmbedded());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateUserIdToAvailableSubs() {
        this.mUserIdToAvailableSubs = (Map) getAvailableSubscriptionsInternalStream().collect(Collectors.groupingBy(new SubscriptionDatabaseManager$$ExternalSyntheticLambda143(), Collectors.mapping(new SubscriptionDatabaseManager$$ExternalSyntheticLambda56(), Collectors.toList())));
        log("updateUserIdToAvailableSubs: " + this.mUserIdToAvailableSubs);
    }

    public List<SubscriptionInfo> getAccessibleSubscriptionInfoList(@NonNull final String str) {
        if (!this.mEuiccManager.isEnabled()) {
            return null;
        }
        this.mAppOpsManager.checkPackage(Binder.getCallingUid(), str);
        return (List) getSubscriptionInfoStreamAsUser(BINDER_WRAPPER.getCallingUserHandle()).map(new SubscriptionManagerService$$ExternalSyntheticLambda3()).filter(new Predicate() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda41
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$getAccessibleSubscriptionInfoList$18;
                lambda$getAccessibleSubscriptionInfoList$18 = SubscriptionManagerService.this.lambda$getAccessibleSubscriptionInfoList$18(str, (SubscriptionInfo) obj);
                return lambda$getAccessibleSubscriptionInfoList$18;
            }
        }).sorted(Comparator.comparing(new SubscriptionManagerService$$ExternalSyntheticLambda22()).thenComparing(new SubscriptionManagerService$$ExternalSyntheticLambda23())).collect(Collectors.toList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$getAccessibleSubscriptionInfoList$18(String str, SubscriptionInfo subscriptionInfo) {
        return subscriptionInfo.isEmbedded() && this.mSubscriptionManager.canManageSubscription(subscriptionInfo, str);
    }

    public void requestEmbeddedSubscriptionInfoListRefresh(int i) {
        enforcePermissions("requestEmbeddedSubscriptionInfoListRefresh", "android.permission.WRITE_EMBEDDED_SUBSCRIPTIONS");
        updateEmbeddedSubscriptions(List.of(Integer.valueOf(i)), null);
    }

    @RequiresPermission("android.permission.MODIFY_PHONE_STATE")
    public int addSubInfo(@NonNull String str, @NonNull String str2, int i, int i2) {
        enforcePermissions("addSubInfo", "android.permission.MODIFY_PHONE_STATE");
        logl("addSubInfo: iccId=" + SubscriptionInfo.getPrintableId(str) + ", slotIndex=" + i + ", displayName=" + str2 + ", type=" + SubscriptionManager.subscriptionTypeToString(i2) + ", " + getCallingPackage());
        enforceTelephonyFeatureWithException(getCurrentPackageName(), "addSubInfo");
        if (!SubscriptionManager.isValidSlotIndex(i) && i != -1) {
            throw new IllegalArgumentException("Invalid slotIndex " + i);
        }
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            if (TextUtils.isEmpty(str)) {
                loge("addSubInfo: null or empty iccId");
                return -1;
            }
            String stripTrailingFs = IccUtils.stripTrailingFs(str);
            if (this.mSubscriptionDatabaseManager.getSubscriptionInfoInternalByIccId(stripTrailingFs) != null) {
                loge("Subscription record already existed.");
                return -1;
            }
            if (this.mSlotIndexToSubId.containsKey(Integer.valueOf(i))) {
                loge("Already a subscription on slot " + i);
                return -1;
            }
            int insertSubscriptionInfo = insertSubscriptionInfo(stripTrailingFs, i, str2, i2);
            updateGroupDisabled();
            this.mSlotIndexToSubId.put(Integer.valueOf(i), Integer.valueOf(insertSubscriptionInfo));
            logl("addSubInfo: current mapping " + slotMappingToString());
            Binder.restoreCallingIdentity(clearCallingIdentity);
            return 0;
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    @RequiresPermission("android.permission.MODIFY_PHONE_STATE")
    public boolean removeSubInfo(@NonNull String str, int i) {
        enforcePermissions("removeSubInfo", "android.permission.MODIFY_PHONE_STATE");
        logl("removeSubInfo: uniqueId=" + SubscriptionInfo.getPrintableId(str) + ", " + SubscriptionManager.subscriptionTypeToString(i) + ", " + getCallingPackage());
        enforceTelephonyFeatureWithException(getCurrentPackageName(), "removeSubInfo");
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            SubscriptionInfoInternal subscriptionInfoInternalByIccId = this.mSubscriptionDatabaseManager.getSubscriptionInfoInternalByIccId(str);
            if (subscriptionInfoInternalByIccId == null) {
                loge("Cannot find subscription with uniqueId " + str);
                return false;
            }
            if (subscriptionInfoInternalByIccId.getSubscriptionType() != i) {
                loge("The subscription type does not match.");
                return false;
            }
            this.mSlotIndexToSubId.remove(Integer.valueOf(subscriptionInfoInternalByIccId.getSimSlotIndex()));
            this.mSubscriptionDatabaseManager.removeSubscriptionInfo(subscriptionInfoInternalByIccId.getSubscriptionId());
            Binder.restoreCallingIdentity(clearCallingIdentity);
            return true;
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    @RequiresPermission("android.permission.MODIFY_PHONE_STATE")
    public int setIconTint(int i, int i2) {
        enforcePermissions("setIconTint", "android.permission.MODIFY_PHONE_STATE");
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            if (!SubscriptionManager.isValidSubscriptionId(i)) {
                throw new IllegalArgumentException("Invalid sub id passed as parameter");
            }
            this.mSubscriptionDatabaseManager.setIconTint(i, i2);
            Binder.restoreCallingIdentity(clearCallingIdentity);
            return 1;
        } catch (Throwable th) {
            Binder.restoreCallingIdentity(clearCallingIdentity);
            throw th;
        }
    }

    @RequiresPermission("android.permission.MODIFY_PHONE_STATE")
    public int setDisplayNameUsingSrc(@NonNull String str, int i, int i2) {
        enforcePermissions("setDisplayNameUsingSrc", "android.permission.MODIFY_PHONE_STATE");
        String callingPackage = getCallingPackage();
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            Objects.requireNonNull(str, "setDisplayNameUsingSrc");
            if (i2 < 0 || i2 > 4) {
                throw new IllegalArgumentException("illegal name source " + i2);
            }
            SubscriptionInfoInternal subscriptionInfoInternal = this.mSubscriptionDatabaseManager.getSubscriptionInfoInternal(i);
            if (subscriptionInfoInternal == null) {
                throw new IllegalArgumentException("Cannot find subscription info with sub id " + i);
            }
            if (getNameSourcePriority(subscriptionInfoInternal.getDisplayNameSource()) <= getNameSourcePriority(i2) && (getNameSourcePriority(subscriptionInfoInternal.getDisplayNameSource()) != getNameSourcePriority(i2) || !TextUtils.equals(str, subscriptionInfoInternal.getDisplayName()))) {
                if (TextUtils.isEmpty(str) || str.trim().length() == 0) {
                    str = this.mTelephonyManager.getSimOperatorName(i);
                    if (TextUtils.isEmpty(str)) {
                        if (i2 == 2 && SubscriptionManager.isValidSlotIndex(getSlotIndex(i))) {
                            str = Resources.getSystem().getString(R.string.fingerprint_error_security_update_required, Integer.valueOf(getSlotIndex(i) + 1));
                        } else {
                            str = this.mContext.getString(R.string.unknownName);
                        }
                    }
                }
                logl("setDisplayNameUsingSrc: subId=" + i + ", name=" + str + ", nameSource=" + SubscriptionManager.displayNameSourceToString(i2) + ", calling package=" + callingPackage);
                this.mSubscriptionDatabaseManager.setDisplayName(i, str);
                this.mSubscriptionDatabaseManager.setDisplayNameSource(i, i2);
                SubscriptionInfo subscriptionInfo = getSubscriptionInfo(i);
                if (subscriptionInfo != null && subscriptionInfo.isEmbedded()) {
                    log("Updating embedded sub nickname on cardId: " + subscriptionInfo.getCardId());
                    this.mEuiccManager.updateSubscriptionNickname(i, str, PendingIntent.getService(this.mContext, 0, new Intent(), 67108864));
                }
                Binder.restoreCallingIdentity(clearCallingIdentity);
                return 1;
            }
            log("No need to update the display name. nameSource=" + SubscriptionManager.displayNameSourceToString(i2) + ", existing name=" + subscriptionInfoInternal.getDisplayName() + ", source=" + SubscriptionManager.displayNameSourceToString(subscriptionInfoInternal.getDisplayNameSource()));
            Binder.restoreCallingIdentity(clearCallingIdentity);
            return 0;
        } catch (Throwable th) {
            Binder.restoreCallingIdentity(clearCallingIdentity);
            throw th;
        }
    }

    @RequiresPermission("android.permission.MODIFY_PHONE_STATE")
    public int setDisplayNumber(@NonNull String str, int i) {
        enforcePermissions("setDisplayNumber", "android.permission.MODIFY_PHONE_STATE");
        logl("setDisplayNumber: subId=" + i + ", number=" + Rlog.pii(TelephonyUtils.IS_DEBUGGABLE, str) + ", calling package=" + getCallingPackage());
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            this.mSubscriptionDatabaseManager.setNumber(i, str);
            Binder.restoreCallingIdentity(clearCallingIdentity);
            return 1;
        } catch (Throwable th) {
            Binder.restoreCallingIdentity(clearCallingIdentity);
            throw th;
        }
    }

    @RequiresPermission("android.permission.MODIFY_PHONE_STATE")
    public int setDataRoaming(int i, int i2) {
        enforcePermissions("setDataRoaming", "android.permission.MODIFY_PHONE_STATE");
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            if (i < 0) {
                throw new IllegalArgumentException("Invalid roaming value " + i);
            }
            this.mSubscriptionDatabaseManager.setDataRoaming(i2, i);
            Binder.restoreCallingIdentity(clearCallingIdentity);
            return 1;
        } catch (Throwable th) {
            Binder.restoreCallingIdentity(clearCallingIdentity);
            throw th;
        }
    }

    @RequiresPermission(anyOf = {"android.permission.MODIFY_PHONE_STATE", "carrier privileges"})
    public int setOpportunistic(boolean z, int i, @NonNull String str) {
        TelephonyPermissions.enforceAnyPermissionGrantedOrCarrierPrivileges(this.mContext, i, Binder.getCallingUid(), true, "setOpportunistic", new String[]{"android.permission.MODIFY_PHONE_STATE"});
        enforceTelephonyFeatureWithException(str, "setOpportunistic");
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            this.mSubscriptionDatabaseManager.setOpportunistic(i, z);
            Binder.restoreCallingIdentity(clearCallingIdentity);
            return 1;
        } catch (Throwable th) {
            Binder.restoreCallingIdentity(clearCallingIdentity);
            throw th;
        }
    }

    @RequiresPermission(anyOf = {"android.permission.MODIFY_PHONE_STATE", "carrier privileges"})
    public ParcelUuid createSubscriptionGroup(@NonNull int[] iArr, @NonNull String str) {
        this.mAppOpsManager.checkPackage(Binder.getCallingUid(), str);
        Objects.requireNonNull(iArr, "createSubscriptionGroup");
        if (iArr.length == 0) {
            throw new IllegalArgumentException("Invalid subIdList " + Arrays.toString(iArr));
        }
        if (this.mContext.checkCallingOrSelfPermission("android.permission.MODIFY_PHONE_STATE") != 0 && !checkCarrierPrivilegeOnSubList(iArr, str)) {
            throw new SecurityException("CreateSubscriptionGroup needs MODIFY_PHONE_STATE or carrier privilege permission on all specified subscriptions");
        }
        enforceTelephonyFeatureWithException(str, "createSubscriptionGroup");
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            ParcelUuid parcelUuid = new ParcelUuid(UUID.randomUUID());
            String parcelUuid2 = parcelUuid.toString();
            for (int i : iArr) {
                this.mSubscriptionDatabaseManager.setGroupUuid(i, parcelUuid2);
                this.mSubscriptionDatabaseManager.setGroupOwner(i, str);
            }
            updateGroupDisabled();
            MultiSimSettingController.getInstance().notifySubscriptionGroupChanged(parcelUuid);
            Binder.restoreCallingIdentity(clearCallingIdentity);
            return parcelUuid;
        } catch (Throwable th) {
            Binder.restoreCallingIdentity(clearCallingIdentity);
            throw th;
        }
    }

    @RequiresPermission("android.permission.MODIFY_PHONE_STATE")
    public void setPreferredDataSubscriptionId(int i, boolean z, @Nullable ISetOpportunisticDataCallback iSetOpportunisticDataCallback) {
        enforcePermissions("setPreferredDataSubscriptionId", "android.permission.MODIFY_PHONE_STATE");
        enforceTelephonyFeatureWithException(getCurrentPackageName(), "setPreferredDataSubscriptionId");
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            PhoneSwitcher phoneSwitcher = PhoneSwitcher.getInstance();
            if (phoneSwitcher == null) {
                loge("Set preferred data sub: phoneSwitcher is null.");
                if (iSetOpportunisticDataCallback != null) {
                    try {
                        iSetOpportunisticDataCallback.onComplete(4);
                    } catch (RemoteException e) {
                        loge("RemoteException " + e);
                    }
                }
                return;
            }
            phoneSwitcher.trySetOpportunisticDataSubscription(i, z, iSetOpportunisticDataCallback);
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    @RequiresPermission("android.permission.READ_PRIVILEGED_PHONE_STATE")
    public int getPreferredDataSubscriptionId() {
        enforcePermissions("getPreferredDataSubscriptionId", "android.permission.READ_PRIVILEGED_PHONE_STATE");
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            PhoneSwitcher phoneSwitcher = PhoneSwitcher.getInstance();
            if (phoneSwitcher == null) {
                loge("getPreferredDataSubscriptionId: PhoneSwitcher not available. Return the default data sub " + getDefaultDataSubId());
                return getDefaultDataSubId();
            }
            return phoneSwitcher.getAutoSelectedDataSubId();
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    @NonNull
    @RequiresPermission(anyOf = {"android.permission.READ_PHONE_STATE", "android.permission.READ_PRIVILEGED_PHONE_STATE", "carrier privileges"})
    public List<SubscriptionInfo> getOpportunisticSubscriptions(@NonNull final String str, @Nullable final String str2) {
        if (!TelephonyPermissions.checkReadPhoneStateOnAnyActiveSub(this.mContext, Binder.getCallingPid(), Binder.getCallingUid(), str, str2, "getOpportunisticSubscriptions")) {
            loge("getOpportunisticSubscriptions: " + str + " does not have enough permission. Returning empty list here.");
            return Collections.emptyList();
        }
        enforceTelephonyFeatureWithException(str, "getOpportunisticSubscriptions");
        return (List) this.mSubscriptionDatabaseManager.getAllSubscriptions().stream().filter(new Predicate() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda20
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$getOpportunisticSubscriptions$19;
                lambda$getOpportunisticSubscriptions$19 = SubscriptionManagerService.this.lambda$getOpportunisticSubscriptions$19(str, str2, (SubscriptionInfoInternal) obj);
                return lambda$getOpportunisticSubscriptions$19;
            }
        }).map(new Function() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda21
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                SubscriptionInfo lambda$getOpportunisticSubscriptions$20;
                lambda$getOpportunisticSubscriptions$20 = SubscriptionManagerService.this.lambda$getOpportunisticSubscriptions$20(str, str2, (SubscriptionInfoInternal) obj);
                return lambda$getOpportunisticSubscriptions$20;
            }
        }).sorted(Comparator.comparing(new SubscriptionManagerService$$ExternalSyntheticLambda22()).thenComparing(new SubscriptionManagerService$$ExternalSyntheticLambda23())).collect(Collectors.toList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$getOpportunisticSubscriptions$19(String str, String str2, SubscriptionInfoInternal subscriptionInfoInternal) {
        return subscriptionInfoInternal.isOpportunistic() && TelephonyPermissions.checkCallingOrSelfReadPhoneStateNoThrow(this.mContext, subscriptionInfoInternal.getSubscriptionId(), str, str2, "getOpportunisticSubscriptions");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ SubscriptionInfo lambda$getOpportunisticSubscriptions$20(String str, String str2, SubscriptionInfoInternal subscriptionInfoInternal) {
        return conditionallyRemoveIdentifiers(subscriptionInfoInternal.toSubscriptionInfo(), str, str2, "getOpportunisticSubscriptions");
    }

    @RequiresPermission("android.permission.MODIFY_PHONE_STATE")
    public void removeSubscriptionsFromGroup(@NonNull int[] iArr, @NonNull ParcelUuid parcelUuid, @NonNull String str) {
        if (this.mContext.checkCallingOrSelfPermission("android.permission.MODIFY_PHONE_STATE") != 0 && (!checkCarrierPrivilegeOnSubList(iArr, str) || !canPackageManageGroup(parcelUuid, str))) {
            throw new SecurityException("removeSubscriptionsFromGroup needs MODIFY_PHONE_STATE or carrier privilege permission on all specified subscriptions.");
        }
        Objects.requireNonNull(iArr);
        Objects.requireNonNull(parcelUuid);
        if (iArr.length == 0) {
            throw new IllegalArgumentException("subIdList is empty.");
        }
        enforceTelephonyFeatureWithException(str, "removeSubscriptionsFromGroup");
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            for (int i : iArr) {
                SubscriptionInfoInternal subscriptionInfoInternal = this.mSubscriptionDatabaseManager.getSubscriptionInfoInternal(i);
                if (subscriptionInfoInternal == null) {
                    throw new IllegalArgumentException("The provided sub id " + i + " is not valid.");
                }
                if (!parcelUuid.toString().equals(subscriptionInfoInternal.getGroupUuid())) {
                    throw new IllegalArgumentException("Subscription " + subscriptionInfoInternal.getSubscriptionId() + " doesn't belong to group " + parcelUuid);
                }
            }
            for (final SubscriptionInfoInternal subscriptionInfoInternal2 : this.mSubscriptionDatabaseManager.getAllSubscriptions()) {
                if (IntStream.of(iArr).anyMatch(new IntPredicate() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda38
                    @Override // java.util.function.IntPredicate
                    public final boolean test(int i2) {
                        boolean lambda$removeSubscriptionsFromGroup$21;
                        lambda$removeSubscriptionsFromGroup$21 = SubscriptionManagerService.lambda$removeSubscriptionsFromGroup$21(SubscriptionInfoInternal.this, i2);
                        return lambda$removeSubscriptionsFromGroup$21;
                    }
                })) {
                    this.mSubscriptionDatabaseManager.setGroupUuid(subscriptionInfoInternal2.getSubscriptionId(), PhoneConfigurationManager.SSSS);
                    this.mSubscriptionDatabaseManager.setGroupOwner(subscriptionInfoInternal2.getSubscriptionId(), PhoneConfigurationManager.SSSS);
                } else if (subscriptionInfoInternal2.getGroupUuid().equals(parcelUuid.toString())) {
                    this.mSubscriptionDatabaseManager.setGroupOwner(subscriptionInfoInternal2.getSubscriptionId(), str);
                }
            }
            updateGroupDisabled();
            Binder.restoreCallingIdentity(clearCallingIdentity);
        } catch (Throwable th) {
            Binder.restoreCallingIdentity(clearCallingIdentity);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$removeSubscriptionsFromGroup$21(SubscriptionInfoInternal subscriptionInfoInternal, int i) {
        return i == subscriptionInfoInternal.getSubscriptionId();
    }

    @RequiresPermission(anyOf = {"android.permission.MODIFY_PHONE_STATE", "carrier privileges"})
    public void addSubscriptionsIntoGroup(@NonNull int[] iArr, @NonNull ParcelUuid parcelUuid, @NonNull String str) {
        Objects.requireNonNull(iArr, "subIdList");
        if (iArr.length == 0) {
            throw new IllegalArgumentException("Invalid subId list");
        }
        Objects.requireNonNull(parcelUuid, "groupUuid");
        String parcelUuid2 = parcelUuid.toString();
        if (parcelUuid2.equals("00000000-0000-0000-0000-000000000000")) {
            throw new IllegalArgumentException("Invalid groupUuid");
        }
        this.mAppOpsManager.checkPackage(Binder.getCallingUid(), str);
        if (this.mContext.checkCallingOrSelfPermission("android.permission.MODIFY_PHONE_STATE") != 0 && (!checkCarrierPrivilegeOnSubList(iArr, str) || !canPackageManageGroup(parcelUuid, str))) {
            throw new SecurityException("Requires MODIFY_PHONE_STATE or carrier privilege permissions on subscriptions and the group.");
        }
        enforceTelephonyFeatureWithException(str, "addSubscriptionsIntoGroup");
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            for (int i : iArr) {
                this.mSubscriptionDatabaseManager.setGroupUuid(i, parcelUuid2);
                this.mSubscriptionDatabaseManager.setGroupOwner(i, str);
            }
            updateGroupDisabled();
            MultiSimSettingController.getInstance().notifySubscriptionGroupChanged(parcelUuid);
            logl("addSubscriptionsIntoGroup: add subs " + Arrays.toString(iArr) + " to the group.");
            Binder.restoreCallingIdentity(clearCallingIdentity);
        } catch (Throwable th) {
            Binder.restoreCallingIdentity(clearCallingIdentity);
            throw th;
        }
    }

    @NonNull
    @RequiresPermission(anyOf = {"android.permission.READ_PHONE_STATE", "android.permission.READ_PRIVILEGED_PHONE_STATE", "carrier privileges"})
    public List<SubscriptionInfo> getSubscriptionsInGroup(@NonNull final ParcelUuid parcelUuid, @NonNull final String str, @Nullable final String str2) {
        if (CompatChanges.isChangeEnabled(REQUIRE_DEVICE_IDENTIFIERS_FOR_GROUP_UUID, Binder.getCallingUid())) {
            try {
                if (!TelephonyPermissions.checkCallingOrSelfReadDeviceIdentifiers(this.mContext, str, str2, "getSubscriptionsInGroup")) {
                    EventLog.writeEvent(1397638484, "213902861", Integer.valueOf(Binder.getCallingUid()));
                    throw new SecurityException("Need to have carrier privileges or access to device identifiers to call getSubscriptionsInGroup");
                }
            } catch (SecurityException e) {
                EventLog.writeEvent(1397638484, "213902861", Integer.valueOf(Binder.getCallingUid()));
                throw e;
            }
        }
        enforceTelephonyFeatureWithException(str, "getSubscriptionsInGroup");
        return (List) this.mSubscriptionDatabaseManager.getAllSubscriptions().stream().map(new SubscriptionManagerService$$ExternalSyntheticLambda3()).filter(new Predicate() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda39
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$getSubscriptionsInGroup$22;
                lambda$getSubscriptionsInGroup$22 = SubscriptionManagerService.this.lambda$getSubscriptionsInGroup$22(parcelUuid, str, str2, (SubscriptionInfo) obj);
                return lambda$getSubscriptionsInGroup$22;
            }
        }).map(new Function() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda40
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                SubscriptionInfo lambda$getSubscriptionsInGroup$23;
                lambda$getSubscriptionsInGroup$23 = SubscriptionManagerService.this.lambda$getSubscriptionsInGroup$23(str, str2, (SubscriptionInfo) obj);
                return lambda$getSubscriptionsInGroup$23;
            }
        }).collect(Collectors.toList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$getSubscriptionsInGroup$22(ParcelUuid parcelUuid, String str, String str2, SubscriptionInfo subscriptionInfo) {
        return parcelUuid.equals(subscriptionInfo.getGroupUuid()) && (this.mSubscriptionManager.canManageSubscription(subscriptionInfo, str) || TelephonyPermissions.checkCallingOrSelfReadPhoneStateNoThrow(this.mContext, subscriptionInfo.getSubscriptionId(), str, str2, "getSubscriptionsInGroup"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ SubscriptionInfo lambda$getSubscriptionsInGroup$23(String str, String str2, SubscriptionInfo subscriptionInfo) {
        return conditionallyRemoveIdentifiers(subscriptionInfo, str, str2, "getSubscriptionsInGroup");
    }

    public int getSlotIndex(int i) {
        if (i == Integer.MAX_VALUE) {
            i = getDefaultSubId();
        }
        for (Map.Entry<Integer, Integer> entry : this.mSlotIndexToSubId.entrySet()) {
            if (entry.getValue().intValue() == i) {
                return entry.getKey().intValue();
            }
        }
        return -1;
    }

    public int getSubId(int i) {
        if (i == Integer.MAX_VALUE) {
            i = getSlotIndex(getDefaultSubId());
        }
        if (SubscriptionManager.isValidSlotIndex(i) || i == -1) {
            return this.mSlotIndexToSubId.getOrDefault(Integer.valueOf(i), -1).intValue();
        }
        return -1;
    }

    private void updateDefaultSubId() {
        int defaultDataSubId;
        if (this.mTelephonyManager.isVoiceCapable()) {
            defaultDataSubId = getDefaultVoiceSubId();
        } else {
            defaultDataSubId = getDefaultDataSubId();
        }
        if (!this.mSlotIndexToSubId.containsValue(Integer.valueOf(defaultDataSubId))) {
            int[] activeSubIdList = getActiveSubIdList(true);
            if (activeSubIdList.length > 0) {
                defaultDataSubId = activeSubIdList[0];
                log("updateDefaultSubId: First available active sub = " + defaultDataSubId);
            } else {
                defaultDataSubId = -1;
            }
        }
        if (this.mDefaultSubId.get() != defaultDataSubId) {
            int phoneId = getPhoneId(defaultDataSubId);
            logl("updateDefaultSubId: Default sub id updated from " + this.mDefaultSubId.get() + " to " + defaultDataSubId + ", phoneId=" + phoneId);
            this.mDefaultSubId.set(defaultDataSubId);
            Intent intent = new Intent("android.telephony.action.DEFAULT_SUBSCRIPTION_CHANGED");
            intent.addFlags(NetworkStackConstants.NEIGHBOR_ADVERTISEMENT_FLAG_OVERRIDE);
            SubscriptionManager.putPhoneIdAndSubIdExtra(intent, phoneId, defaultDataSubId);
            this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
        }
    }

    public int getDefaultSubId() {
        return getDefaultSubIdAsUser(BINDER_WRAPPER.getCallingUserHandle().getIdentifier());
    }

    public int getDefaultSubIdAsUser(int i) {
        enforceTelephonyFeatureWithException(getCurrentPackageName(), "getDefaultVoiceSubIdAsUser");
        return getDefaultAsUser(i, this.mDefaultSubId.get());
    }

    private int getDefaultAsUser(int i, int i2) {
        if (this.mFeatureFlags.workProfileApiSplit()) {
            List<SubscriptionInfoInternal> list = getSubscriptionInfoStreamAsUser(UserHandle.of(i)).filter(new SubscriptionManagerService$$ExternalSyntheticLambda2()).toList();
            if (list.size() == 1) {
                return list.get(0).getSubscriptionId();
            }
        }
        return i2;
    }

    public int getPhoneId(int i) {
        if (i == Integer.MAX_VALUE) {
            i = getDefaultSubId();
        }
        if (!SubscriptionManager.isValidSubscriptionId(i)) {
            return -1;
        }
        int slotIndex = getSlotIndex(i);
        return SubscriptionManager.isValidSlotIndex(slotIndex) ? slotIndex : KeepaliveStatus.INVALID_HANDLE;
    }

    public int getDefaultDataSubId() {
        return this.mDefaultDataSubId.get();
    }

    @RequiresPermission("android.permission.MODIFY_PHONE_STATE")
    public void setDefaultDataSubId(int i) {
        enforcePermissions("setDefaultDataSubId", "android.permission.MODIFY_PHONE_STATE");
        if (i == Integer.MAX_VALUE) {
            throw new RuntimeException("setDefaultDataSubId called with DEFAULT_SUBSCRIPTION_ID");
        }
        enforceTelephonyFeatureWithException(getCurrentPackageName(), "setDefaultDataSubId");
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            if (this.mDefaultDataSubId.set(i)) {
                remapRafIfApplicable();
                MultiSimSettingController.getInstance().notifyDefaultDataSubChanged();
                broadcastSubId("android.intent.action.ACTION_DEFAULT_DATA_SUBSCRIPTION_CHANGED", i);
                updateDefaultSubId();
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    private void remapRafIfApplicable() {
        if (this.mSlotIndexToSubId.containsValue(Integer.valueOf(getDefaultDataSubId()))) {
            ProxyController proxyController = ProxyController.getInstance();
            int activeModemCount = this.mTelephonyManager.getActiveModemCount();
            RadioAccessFamily[] radioAccessFamilyArr = new RadioAccessFamily[activeModemCount];
            for (int i = 0; i < activeModemCount; i++) {
                radioAccessFamilyArr[i] = new RadioAccessFamily(i, this.mSlotIndexToSubId.getOrDefault(Integer.valueOf(i), -1).intValue() == getDefaultDataSubId() ? proxyController.getMaxRafSupported() : proxyController.getMinRafSupported());
            }
            proxyController.setRadioCapability(radioAccessFamilyArr);
        }
    }

    public int getDefaultVoiceSubId() {
        return getDefaultVoiceSubIdAsUser(BINDER_WRAPPER.getCallingUserHandle().getIdentifier());
    }

    public int getDefaultVoiceSubIdAsUser(int i) {
        return getDefaultAsUser(i, this.mDefaultVoiceSubId.get());
    }

    @RequiresPermission("android.permission.MODIFY_PHONE_STATE")
    public void setDefaultVoiceSubId(int i) {
        enforcePermissions("setDefaultVoiceSubId", "android.permission.MODIFY_PHONE_STATE");
        if (i == Integer.MAX_VALUE) {
            throw new RuntimeException("setDefaultVoiceSubId called with DEFAULT_SUB_ID");
        }
        IOplusUiccManager iOplusUiccManager = this.mOplusUiccManagerImpl;
        if (iOplusUiccManager == null || !iOplusUiccManager.isSoftSimSubId(i)) {
            enforceTelephonyFeatureWithException(getCurrentPackageName(), "setDefaultVoiceSubId");
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                if (this.mDefaultVoiceSubId.set(i)) {
                    broadcastSubId("android.intent.action.ACTION_DEFAULT_VOICE_SUBSCRIPTION_CHANGED", i);
                    PhoneAccountHandle phoneAccountHandleForSubscriptionId = i == -1 ? null : this.mTelephonyManager.getPhoneAccountHandleForSubscriptionId(i);
                    TelecomManager telecomManager = (TelecomManager) this.mContext.getSystemService(TelecomManager.class);
                    if (telecomManager != null) {
                        telecomManager.setUserSelectedOutgoingPhoneAccount(phoneAccountHandleForSubscriptionId);
                    }
                    updateDefaultSubId();
                }
                Binder.restoreCallingIdentity(clearCallingIdentity);
            } catch (Throwable th) {
                Binder.restoreCallingIdentity(clearCallingIdentity);
                throw th;
            }
        }
    }

    public int getDefaultSmsSubId() {
        return getDefaultSmsSubIdAsUser(BINDER_WRAPPER.getCallingUserHandle().getIdentifier());
    }

    public int getDefaultSmsSubIdAsUser(int i) {
        return getDefaultAsUser(i, this.mDefaultSmsSubId.get());
    }

    @RequiresPermission("android.permission.MODIFY_PHONE_STATE")
    public void setDefaultSmsSubId(int i) {
        enforcePermissions("setDefaultSmsSubId", "android.permission.MODIFY_PHONE_STATE");
        if (i == Integer.MAX_VALUE) {
            throw new RuntimeException("setDefaultSmsSubId called with DEFAULT_SUB_ID");
        }
        if (this.mOplusUiccManagerImpl.isSoftSimSubId(i)) {
            log("[setDefaultSmsSubId]- soft sim,return");
            return;
        }
        enforceTelephonyFeatureWithException(getCurrentPackageName(), "setDefaultSmsSubId");
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            if (this.mDefaultSmsSubId.set(i)) {
                broadcastSubId("android.telephony.action.DEFAULT_SMS_SUBSCRIPTION_CHANGED", i);
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    private void broadcastSubId(@NonNull String str, int i) {
        Intent intent = new Intent(str);
        intent.addFlags(NetworkStackConstants.NEIGHBOR_ADVERTISEMENT_FLAG_OVERRIDE);
        SubscriptionManager.putSubscriptionIdExtra(intent, i);
        this.mContext.sendBroadcastAsUser(intent, UserHandle.ALL);
        log("broadcastSubId action: " + str + " subId= " + i);
    }

    @RequiresPermission("android.permission.READ_PRIVILEGED_PHONE_STATE")
    public int[] getActiveSubIdList(boolean z) {
        enforcePermissions("getActiveSubIdList", "android.permission.READ_PRIVILEGED_PHONE_STATE");
        enforceTelephonyFeatureWithException(getCurrentPackageName(), "getActiveSubIdList");
        return getActiveSubIdListAsUser(z, UserHandle.ALL);
    }

    private int[] getActiveSubIdListAsUser(final boolean z, @NonNull final UserHandle userHandle) {
        return this.mSlotIndexToSubId.values().stream().filter(new Predicate() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda29
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$getActiveSubIdListAsUser$24;
                lambda$getActiveSubIdListAsUser$24 = SubscriptionManagerService.this.lambda$getActiveSubIdListAsUser$24(z, userHandle, (Integer) obj);
                return lambda$getActiveSubIdListAsUser$24;
            }
        }).mapToInt(new ToIntFunction() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda30
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                int intValue;
                intValue = ((Integer) obj).intValue();
                return intValue;
            }
        }).toArray();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$getActiveSubIdListAsUser$24(boolean z, UserHandle userHandle, Integer num) {
        SubscriptionInfoInternal subscriptionInfoInternal = this.mSubscriptionDatabaseManager.getSubscriptionInfoInternal(num.intValue());
        return subscriptionInfoInternal != null && (!z || subscriptionInfoInternal.isVisible()) && isSubscriptionAssociatedWithUserInternal(subscriptionInfoInternal, userHandle.getIdentifier());
    }

    @RequiresPermission("android.permission.MODIFY_PHONE_STATE")
    public void setSubscriptionProperty(int i, @NonNull String str, @NonNull String str2) {
        enforcePermissions("setSubscriptionProperty", "android.permission.MODIFY_PHONE_STATE");
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            logl("setSubscriptionProperty: subId=" + i + ", columnName=" + str + ", value=" + str2 + ", calling package=" + getCallingPackage());
            if (!Telephony.SimInfo.getAllColumns().contains(str)) {
                throw new IllegalArgumentException("Invalid column name " + str);
            }
            if (!DIRECT_ACCESS_SUBSCRIPTION_COLUMNS.contains(str)) {
                throw new SecurityException("Column " + str + " is not allowed be directly accessed through setSubscriptionProperty.");
            }
            this.mSubscriptionDatabaseManager.setSubscriptionProperty(i, str, str2);
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    @RequiresPermission(anyOf = {"android.permission.READ_PHONE_STATE", "android.permission.READ_PRIVILEGED_PHONE_STATE", "carrier privileges"})
    @Nullable
    public String getSubscriptionProperty(int i, @NonNull String str, @NonNull String str2, @Nullable String str3) {
        Objects.requireNonNull(str);
        if (!TelephonyPermissions.checkCallingOrSelfReadPhoneState(this.mContext, i, str2, str3, "getSubscriptionProperty")) {
            throw new SecurityException("Need READ_PHONE_STATE, READ_PRIVILEGED_PHONE_STATE, or carrier privilege");
        }
        if (!Telephony.SimInfo.getAllColumns().contains(str)) {
            throw new IllegalArgumentException("Invalid column name " + str);
        }
        if (!DIRECT_ACCESS_SUBSCRIPTION_COLUMNS.contains(str)) {
            throw new SecurityException("Column " + str + " is not allowed be directly accessed through getSubscriptionProperty.");
        }
        enforceTelephonyFeatureWithException(str2, "getSubscriptionProperty");
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            try {
                Object subscriptionProperty = this.mSubscriptionDatabaseManager.getSubscriptionProperty(i, str);
                if (subscriptionProperty instanceof Integer) {
                    return String.valueOf(subscriptionProperty);
                }
                if (subscriptionProperty instanceof String) {
                    return (String) subscriptionProperty;
                }
                if (subscriptionProperty instanceof byte[]) {
                    return Base64.encodeToString((byte[]) subscriptionProperty, 0);
                }
                throw new RuntimeException("Unexpected type " + subscriptionProperty.getClass().getTypeName() + " was returned from SubscriptionDatabaseManager for column " + str);
            } catch (IllegalArgumentException unused) {
                loge("getSubscriptionProperty: Invalid subId " + i + ", columnName=" + str);
                Binder.restoreCallingIdentity(clearCallingIdentity);
                return null;
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    @RequiresPermission("android.permission.READ_PRIVILEGED_PHONE_STATE")
    public boolean isSubscriptionEnabled(int i) {
        boolean z;
        enforcePermissions("isSubscriptionEnabled", "android.permission.READ_PRIVILEGED_PHONE_STATE");
        if (!SubscriptionManager.isValidSubscriptionId(i)) {
            throw new IllegalArgumentException("Invalid subscription id " + i);
        }
        enforceTelephonyFeatureWithException(getCurrentPackageName(), "isSubscriptionEnabled");
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            SubscriptionInfoInternal subscriptionInfoInternal = this.mSubscriptionDatabaseManager.getSubscriptionInfoInternal(i);
            if (subscriptionInfoInternal != null) {
                if (subscriptionInfoInternal.isActive()) {
                    z = true;
                    return z;
                }
            }
            z = false;
            return z;
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    @RequiresPermission("android.permission.READ_PRIVILEGED_PHONE_STATE")
    public int getEnabledSubscriptionId(final int i) {
        enforcePermissions("getEnabledSubscriptionId", "android.permission.READ_PRIVILEGED_PHONE_STATE");
        if (!SubscriptionManager.isValidSlotIndex(i)) {
            throw new IllegalArgumentException("Invalid slot index " + i);
        }
        enforceTelephonyFeatureWithException(getCurrentPackageName(), "getEnabledSubscriptionId");
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            return this.mSubscriptionDatabaseManager.getAllSubscriptions().stream().filter(new Predicate() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda0
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    boolean lambda$getEnabledSubscriptionId$26;
                    lambda$getEnabledSubscriptionId$26 = SubscriptionManagerService.lambda$getEnabledSubscriptionId$26(i, (SubscriptionInfoInternal) obj);
                    return lambda$getEnabledSubscriptionId$26;
                }
            }).mapToInt(new ToIntFunction() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda1
                @Override // java.util.function.ToIntFunction
                public final int applyAsInt(Object obj) {
                    return ((SubscriptionInfoInternal) obj).getSubscriptionId();
                }
            }).findFirst().orElse(-1);
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getEnabledSubscriptionId$26(int i, SubscriptionInfoInternal subscriptionInfoInternal) {
        return subscriptionInfoInternal.isActive() && subscriptionInfoInternal.getSimSlotIndex() == i;
    }

    @RequiresPermission(anyOf = {"android.permission.READ_PHONE_STATE", "android.permission.READ_PRIVILEGED_PHONE_STATE", "carrier privileges"})
    public boolean isActiveSubId(int i, @NonNull String str, @Nullable String str2) {
        boolean z;
        if (!TelephonyPermissions.checkCallingOrSelfReadPhoneState(this.mContext, i, str, str2, "isActiveSubId")) {
            throw new SecurityException("Need READ_PHONE_STATE, READ_PRIVILEGED_PHONE_STATE, or carrier privilege");
        }
        enforceTelephonyFeatureWithException(str, "isActiveSubId");
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            SubscriptionInfoInternal subscriptionInfoInternal = this.mSubscriptionDatabaseManager.getSubscriptionInfoInternal(i);
            if (subscriptionInfoInternal != null) {
                if (subscriptionInfoInternal.isActive()) {
                    z = true;
                    return z;
                }
            }
            z = false;
            return z;
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public int getActiveDataSubscriptionId() {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            PhoneSwitcher phoneSwitcher = PhoneSwitcher.getInstance();
            if (phoneSwitcher != null) {
                int activeDataSubId = phoneSwitcher.getActiveDataSubId();
                if (SubscriptionManager.isUsableSubscriptionId(activeDataSubId)) {
                    return activeDataSubId;
                }
            }
            return getDefaultDataSubId();
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    @RequiresPermission("android.permission.READ_PRIVILEGED_PHONE_STATE")
    public boolean canDisablePhysicalSubscription() {
        boolean z;
        enforcePermissions("canDisablePhysicalSubscription", "android.permission.READ_PRIVILEGED_PHONE_STATE");
        enforceTelephonyFeatureWithException(getCurrentPackageName(), "canDisablePhysicalSubscription");
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            Phone defaultPhone = PhoneFactory.getDefaultPhone();
            if (defaultPhone != null) {
                if (defaultPhone.canDisablePhysicalSubscription()) {
                    z = true;
                    return z;
                }
            }
            z = false;
            return z;
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00a2 A[Catch: all -> 0x0097, TryCatch #0 {all -> 0x0097, blocks: (B:8:0x0059, B:10:0x005f, B:12:0x0069, B:14:0x0075, B:16:0x007e, B:17:0x009a, B:19:0x00a2, B:22:0x00aa, B:25:0x00bd, B:26:0x00d3), top: B:7:0x0059 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00bd A[Catch: all -> 0x0097, TRY_ENTER, TryCatch #0 {all -> 0x0097, blocks: (B:8:0x0059, B:10:0x005f, B:12:0x0069, B:14:0x0075, B:16:0x007e, B:17:0x009a, B:19:0x00a2, B:22:0x00aa, B:25:0x00bd, B:26:0x00d3), top: B:7:0x0059 }] */
    @android.annotation.RequiresPermission("android.permission.MODIFY_PHONE_STATE")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setUiccApplicationsEnabled(boolean r6, final int r7) {
        /*
            r5 = this;
            java.lang.String r0 = "android.permission.MODIFY_PHONE_STATE"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            java.lang.String r1 = "setUiccApplicationsEnabled"
            r5.enforcePermissions(r1, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "setUiccApplicationsEnabled: subId="
            r0.append(r2)
            r0.append(r7)
            java.lang.String r2 = ", enabled="
            r0.append(r2)
            r0.append(r6)
            java.lang.String r2 = ", calling package="
            r0.append(r2)
            java.lang.String r2 = r5.getCallingPackage()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r5.logl(r0)
            boolean r0 = android.telephony.SubscriptionManager.isValidSubscriptionId(r7)
            if (r0 != 0) goto L4e
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r0 = "setUiccApplicationsEnabled: Invalid subId="
            r6.append(r0)
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            r5.logl(r6)
            return
        L4e:
            java.lang.String r0 = r5.getCurrentPackageName()
            r5.enforceTelephonyFeatureWithException(r0, r1)
            long r0 = android.os.Binder.clearCallingIdentity()
            boolean r2 = android.os.Build.isQcomPlatform()     // Catch: java.lang.Throwable -> L97
            if (r2 == 0) goto L99
            int r2 = android.telephony.SubscriptionManager.getPhoneId(r7)     // Catch: java.lang.Throwable -> L97
            com.android.internal.telephony.Phone r2 = com.android.internal.telephony.PhoneFactory.getPhone(r2)     // Catch: java.lang.Throwable -> L97
            if (r2 == 0) goto L99
            com.android.internal.telephony.HalVersion r2 = r2.getHalVersion()     // Catch: java.lang.Throwable -> L97
            com.android.internal.telephony.HalVersion r3 = com.android.internal.telephony.RIL.RADIO_HAL_VERSION_1_5     // Catch: java.lang.Throwable -> L97
            boolean r2 = r2.less(r3)     // Catch: java.lang.Throwable -> L97
            if (r2 == 0) goto L99
            java.lang.String r2 = "setUiccApplicationsEnabled, HAL is 1.4 or below"
            r5.log(r2)     // Catch: java.lang.Throwable -> L97
            com.android.internal.telephony.IOplusSubscriptionManagerService r2 = r5.mOplusSubscriptionManagerService     // Catch: java.lang.Throwable -> L97
            if (r2 == 0) goto L99
            int r2 = r2.setUiccApplicationsEnabledExt(r6, r7)     // Catch: java.lang.Throwable -> L97
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L97
            r3.<init>()     // Catch: java.lang.Throwable -> L97
            java.lang.String r4 = "setUiccApplicationsEnabled, result: "
            r3.append(r4)     // Catch: java.lang.Throwable -> L97
            r3.append(r2)     // Catch: java.lang.Throwable -> L97
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L97
            r5.log(r3)     // Catch: java.lang.Throwable -> L97
            goto L9a
        L97:
            r5 = move-exception
            goto Ld4
        L99:
            r2 = 0
        L9a:
            com.android.internal.telephony.subscription.SubscriptionDatabaseManager r3 = r5.mSubscriptionDatabaseManager     // Catch: java.lang.Throwable -> L97
            com.android.internal.telephony.subscription.SubscriptionInfoInternal r3 = r3.getSubscriptionInfoInternal(r7)     // Catch: java.lang.Throwable -> L97
            if (r3 == 0) goto Lbd
            boolean r3 = r3.areUiccApplicationsEnabled()     // Catch: java.lang.Throwable -> L97
            if (r3 == r6) goto Lb9
            if (r2 != 0) goto Lb9
            com.android.internal.telephony.subscription.SubscriptionDatabaseManager r2 = r5.mSubscriptionDatabaseManager     // Catch: java.lang.Throwable -> L97
            r2.setUiccApplicationsEnabled(r7, r6)     // Catch: java.lang.Throwable -> L97
            java.util.Set<com.android.internal.telephony.subscription.SubscriptionManagerService$SubscriptionManagerServiceCallback> r5 = r5.mSubscriptionManagerServiceCallbacks     // Catch: java.lang.Throwable -> L97
            com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda33 r6 = new com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda33     // Catch: java.lang.Throwable -> L97
            r6.<init>()     // Catch: java.lang.Throwable -> L97
            r5.forEach(r6)     // Catch: java.lang.Throwable -> L97
        Lb9:
            android.os.Binder.restoreCallingIdentity(r0)
            return
        Lbd:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L97
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L97
            r6.<init>()     // Catch: java.lang.Throwable -> L97
            java.lang.String r2 = "setUiccApplicationsEnabled: Subscription doesn't exist. subId="
            r6.append(r2)     // Catch: java.lang.Throwable -> L97
            r6.append(r7)     // Catch: java.lang.Throwable -> L97
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L97
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L97
            throw r5     // Catch: java.lang.Throwable -> L97
        Ld4:
            android.os.Binder.restoreCallingIdentity(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.subscription.SubscriptionManagerService.setUiccApplicationsEnabled(boolean, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setUiccApplicationsEnabled$28(final int i, final SubscriptionManagerServiceCallback subscriptionManagerServiceCallback) {
        subscriptionManagerServiceCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda51
            @Override // java.lang.Runnable
            public final void run() {
                SubscriptionManagerService.SubscriptionManagerServiceCallback.this.onUiccApplicationsEnabledChanged(i);
            }
        });
    }

    @RequiresPermission("android.permission.MODIFY_PHONE_STATE")
    public int setDeviceToDeviceStatusSharing(int i, int i2) {
        enforcePermissions("setDeviceToDeviceStatusSharing", "android.permission.MODIFY_PHONE_STATE");
        enforceTelephonyFeatureWithException(getCurrentPackageName(), "setDeviceToDeviceStatusSharing");
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            if (i < 0 || i > 3) {
                throw new IllegalArgumentException("invalid sharing " + i);
            }
            this.mSubscriptionDatabaseManager.setDeviceToDeviceStatusSharingPreference(i2, i);
            Binder.restoreCallingIdentity(clearCallingIdentity);
            return 1;
        } catch (Throwable th) {
            Binder.restoreCallingIdentity(clearCallingIdentity);
            throw th;
        }
    }

    @RequiresPermission("android.permission.MODIFY_PHONE_STATE")
    public int setDeviceToDeviceStatusSharingContacts(@NonNull String str, int i) {
        enforcePermissions("setDeviceToDeviceStatusSharingContacts", "android.permission.MODIFY_PHONE_STATE");
        enforceTelephonyFeatureWithException(getCurrentPackageName(), "setDeviceToDeviceStatusSharingContacts");
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            Objects.requireNonNull(str, "contacts");
            this.mSubscriptionDatabaseManager.setDeviceToDeviceStatusSharingContacts(i, str);
            Binder.restoreCallingIdentity(clearCallingIdentity);
            return 1;
        } catch (Throwable th) {
            Binder.restoreCallingIdentity(clearCallingIdentity);
            throw th;
        }
    }

    @NonNull
    @RequiresPermission(anyOf = {"android.permission.READ_PHONE_NUMBERS", "android.permission.READ_PRIVILEGED_PHONE_STATE", "carrier privileges"})
    public String getPhoneNumber(int i, int i2, @NonNull String str, @Nullable String str2) {
        long clearCallingIdentity;
        TelephonyPermissions.enforceAnyPermissionGrantedOrCarrierPrivileges(this.mContext, i, Binder.getCallingUid(), "getPhoneNumber", new String[]{"android.permission.READ_PHONE_NUMBERS", "android.permission.READ_PRIVILEGED_PHONE_STATE"});
        enforceTelephonyFeatureWithException(str, "getPhoneNumber");
        if (this.mFeatureFlags.saferGetPhoneNumber()) {
            checkPhoneNumberSource(i2);
            int checkAndGetSubId = checkAndGetSubId(i);
            if (checkAndGetSubId == -1) {
                return PhoneConfigurationManager.SSSS;
            }
            clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                return getPhoneNumberFromSourceInternal(checkAndGetSubId, i2);
            } finally {
            }
        }
        clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            SubscriptionInfoInternal subscriptionInfoInternal = this.mSubscriptionDatabaseManager.getSubscriptionInfoInternal(i);
            if (subscriptionInfoInternal == null) {
                loge("Invalid sub id " + i + ", callingPackage=" + str);
                return PhoneConfigurationManager.SSSS;
            }
            if (i2 == 1) {
                Phone phone = PhoneFactory.getPhone(getSlotIndex(i));
                return phone != null ? TextUtils.emptyIfNull(phone.getLine1Number()) : subscriptionInfoInternal.getNumber();
            }
            if (i2 == 2) {
                return subscriptionInfoInternal.getNumberFromCarrier();
            }
            if (i2 == 3) {
                return subscriptionInfoInternal.getNumberFromIms();
            }
            throw new IllegalArgumentException("Invalid number source " + i2);
        } finally {
        }
    }

    private int checkAndGetSubId(int i) {
        if (i == -1) {
            return i;
        }
        if (i == Integer.MAX_VALUE) {
            return getDefaultSubId();
        }
        if (SubscriptionManager.isValidSubscriptionId(i)) {
            return i;
        }
        throw new IllegalArgumentException("Invalid SubId=" + i);
    }

    private void checkPhoneNumberSource(int i) {
        if (i == 1 || i == 2 || i == 3) {
            return;
        }
        throw new IllegalArgumentException("Invalid number source " + i);
    }

    @NonNull
    private String getPhoneNumberFromSourceInternal(int i, int i2) {
        SubscriptionInfoInternal subscriptionInfoInternal = this.mSubscriptionDatabaseManager.getSubscriptionInfoInternal(i);
        if (subscriptionInfoInternal == null) {
            loge("No SubscriptionInfo found for subId=" + i);
            return PhoneConfigurationManager.SSSS;
        }
        if (i2 == 1) {
            Phone phone = PhoneFactory.getPhone(getSlotIndex(i));
            if (phone != null) {
                return TextUtils.emptyIfNull(phone.getLine1Number());
            }
            return subscriptionInfoInternal.getNumber();
        }
        if (i2 == 2) {
            return subscriptionInfoInternal.getNumberFromCarrier();
        }
        if (i2 == 3) {
            return subscriptionInfoInternal.getNumberFromIms();
        }
        loge("No SubscriptionInfo found for subId=" + i);
        return PhoneConfigurationManager.SSSS;
    }

    @NonNull
    @RequiresPermission(anyOf = {"android.permission.READ_PHONE_NUMBERS", "android.permission.READ_PRIVILEGED_PHONE_STATE", "carrier privileges"})
    public String getPhoneNumberFromFirstAvailableSource(int i, @NonNull String str, @Nullable String str2) {
        TelephonyPermissions.enforceAnyPermissionGrantedOrCarrierPrivileges(this.mContext, i, Binder.getCallingUid(), "getPhoneNumberFromFirstAvailableSource", new String[]{"android.permission.READ_PHONE_NUMBERS", "android.permission.READ_PRIVILEGED_PHONE_STATE"});
        enforceTelephonyFeatureWithException(str, "getPhoneNumberFromFirstAvailableSource");
        if (this.mFeatureFlags.saferGetPhoneNumber()) {
            int checkAndGetSubId = checkAndGetSubId(i);
            if (checkAndGetSubId == -1) {
                return PhoneConfigurationManager.SSSS;
            }
            long clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                String phoneNumberFromSourceInternal = getPhoneNumberFromSourceInternal(checkAndGetSubId, 2);
                if (!TextUtils.isEmpty(phoneNumberFromSourceInternal)) {
                    return phoneNumberFromSourceInternal;
                }
                String phoneNumberFromSourceInternal2 = getPhoneNumberFromSourceInternal(checkAndGetSubId, 1);
                return !TextUtils.isEmpty(phoneNumberFromSourceInternal2) ? phoneNumberFromSourceInternal2 : TextUtils.emptyIfNull(getPhoneNumberFromSourceInternal(checkAndGetSubId, 3));
            } finally {
                Binder.restoreCallingIdentity(clearCallingIdentity);
            }
        }
        String phoneNumber = getPhoneNumber(i, 2, str, str2);
        if (!TextUtils.isEmpty(phoneNumber)) {
            return phoneNumber;
        }
        String phoneNumber2 = getPhoneNumber(i, 1, str, str2);
        if (!TextUtils.isEmpty(phoneNumber2)) {
            return phoneNumber2;
        }
        String phoneNumber3 = getPhoneNumber(i, 3, str, str2);
        return !TextUtils.isEmpty(phoneNumber3) ? phoneNumber3 : PhoneConfigurationManager.SSSS;
    }

    @RequiresPermission("carrier privileges")
    public void setPhoneNumber(int i, int i2, @NonNull String str, @NonNull String str2, @Nullable String str3) {
        if (!TelephonyPermissions.checkCarrierPrivilegeForSubId(this.mContext, i)) {
            throw new SecurityException("setPhoneNumber for CARRIER needs carrier privilege.");
        }
        if (i2 != 2) {
            throw new IllegalArgumentException("setPhoneNumber doesn't accept source " + SubscriptionManager.phoneNumberSourceToString(i2));
        }
        enforceTelephonyFeatureWithException(str2, "setPhoneNumber");
        Objects.requireNonNull(str, IccProvider.STR_NUMBER);
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            this.mSubscriptionDatabaseManager.setNumberFromCarrier(i, str);
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    @RequiresPermission(anyOf = {"android.permission.MODIFY_PHONE_STATE", "carrier privileges"})
    public int setUsageSetting(int i, int i2, @NonNull String str) {
        TelephonyPermissions.enforceAnyPermissionGrantedOrCarrierPrivileges(this.mContext, Binder.getCallingUid(), i2, true, "setUsageSetting", new String[]{"android.permission.MODIFY_PHONE_STATE"});
        if (i < 0 || i > 2) {
            throw new IllegalArgumentException("setUsageSetting: Invalid usage setting: " + i);
        }
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            this.mSubscriptionDatabaseManager.setUsageSetting(i2, i);
            Binder.restoreCallingIdentity(clearCallingIdentity);
            return 1;
        } catch (Throwable th) {
            Binder.restoreCallingIdentity(clearCallingIdentity);
            throw th;
        }
    }

    @RequiresPermission("android.permission.MANAGE_SUBSCRIPTION_USER_ASSOCIATION")
    public int setSubscriptionUserHandle(@Nullable UserHandle userHandle, int i) {
        enforcePermissions("setSubscriptionUserHandle", "android.permission.MANAGE_SUBSCRIPTION_USER_ASSOCIATION");
        if (userHandle == null) {
            userHandle = UserHandle.of(-10000);
        }
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            this.mSubscriptionDatabaseManager.setUserId(i, userHandle.getIdentifier());
            Binder.restoreCallingIdentity(clearCallingIdentity);
            return 1;
        } catch (Throwable th) {
            Binder.restoreCallingIdentity(clearCallingIdentity);
            throw th;
        }
    }

    @RequiresPermission("android.permission.MANAGE_SUBSCRIPTION_USER_ASSOCIATION")
    @Nullable
    public UserHandle getSubscriptionUserHandle(int i) {
        enforcePermissions("getSubscriptionUserHandle", "android.permission.MANAGE_SUBSCRIPTION_USER_ASSOCIATION");
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            SubscriptionInfoInternal subscriptionInfoInternal = this.mSubscriptionDatabaseManager.getSubscriptionInfoInternal(i);
            if (subscriptionInfoInternal == null) {
                return null;
            }
            UserHandle of = UserHandle.of(subscriptionInfoInternal.getUserId());
            if (of.getIdentifier() == -10000) {
                return null;
            }
            return of;
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public boolean isSubscriptionAssociatedWithCallingUser(int i) {
        enforcePermissions("isSubscriptionAssociatedWithCallingUser", "android.permission.READ_PHONE_STATE");
        return this.mFeatureFlags.subscriptionUserAssociationQuery() && isSubscriptionAssociatedWithUserNoCheck(i, UserHandle.of(UserHandle.getCallingUserId()));
    }

    public boolean isSubscriptionAssociatedWithUser(int i, @NonNull UserHandle userHandle) {
        enforcePermissions("isSubscriptionAssociatedWithUser", "android.permission.MANAGE_SUBSCRIPTION_USER_ASSOCIATION");
        return isSubscriptionAssociatedWithUserNoCheck(i, userHandle);
    }

    private boolean isSubscriptionAssociatedWithUserNoCheck(int i, @NonNull UserHandle userHandle) {
        SubscriptionInfoInternal subscriptionInfoInternal = this.mSubscriptionDatabaseManager.getSubscriptionInfoInternal(i);
        if (subscriptionInfoInternal == null) {
            throw new IllegalArgumentException("[isSubscriptionAssociatedWithUser]: Subscription doesn't exist: " + i);
        }
        if (this.mFeatureFlags.enforceSubscriptionUserFilter()) {
            return isSubscriptionAssociatedWithUserInternal(subscriptionInfoInternal, userHandle.getIdentifier());
        }
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            Iterator<SubscriptionInfo> it = getSubscriptionInfoListAssociatedWithUser(userHandle).iterator();
            while (it.hasNext()) {
                if (it.next().getSubscriptionId() == i) {
                    Binder.restoreCallingIdentity(clearCallingIdentity);
                    return true;
                }
            }
            Binder.restoreCallingIdentity(clearCallingIdentity);
            return false;
        } catch (Throwable th) {
            Binder.restoreCallingIdentity(clearCallingIdentity);
            throw th;
        }
    }

    private boolean isSubscriptionAssociatedWithUserInternal(@NonNull SubscriptionInfoInternal subscriptionInfoInternal, int i) {
        if (this.mFeatureFlags.enforceSubscriptionUserFilter() && CompatChanges.isChangeEnabled(FILTER_ACCESSIBLE_SUBS_BY_USER, Binder.getCallingUid())) {
            return (subscriptionInfoInternal.getUserId() == -10000 && this.mUserIdToAvailableSubs.get(Integer.valueOf(i)) == null) || i == subscriptionInfoInternal.getUserId() || i == -1;
        }
        return true;
    }

    @NonNull
    public List<SubscriptionInfo> getSubscriptionInfoListAssociatedWithUser(@NonNull UserHandle userHandle) {
        enforcePermissions("getSubscriptionInfoListAssociatedWithUser", "android.permission.MANAGE_SUBSCRIPTION_USER_ASSOCIATION");
        if (this.mFeatureFlags.enforceSubscriptionUserFilter()) {
            return (List) getSubscriptionInfoStreamAsUser(userHandle).map(new SubscriptionManagerService$$ExternalSyntheticLambda3()).collect(Collectors.toList());
        }
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            List<SubscriptionInfoInternal> allSubscriptions = this.mSubscriptionDatabaseManager.getAllSubscriptions();
            if (allSubscriptions.isEmpty()) {
                return new ArrayList();
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (SubscriptionInfoInternal subscriptionInfoInternal : allSubscriptions) {
                if (subscriptionInfoInternal.getUserId() == userHandle.getIdentifier()) {
                    arrayList.add(subscriptionInfoInternal.toSubscriptionInfo());
                } else if (subscriptionInfoInternal.getUserId() == -10000) {
                    arrayList2.add(subscriptionInfoInternal.toSubscriptionInfo());
                }
            }
            UserManager userManager = (UserManager) this.mContext.getSystemService(UserManager.class);
            if (userManager != null && userManager.isManagedProfile(userHandle.getIdentifier())) {
                return arrayList;
            }
            if (arrayList.isEmpty()) {
                arrayList = arrayList2;
            }
            return arrayList;
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    @NonNull
    private Stream<SubscriptionInfoInternal> getSubscriptionInfoStreamAsUser(@NonNull final UserHandle userHandle) {
        return this.mSubscriptionDatabaseManager.getAllSubscriptions().stream().filter(new Predicate() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda50
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$getSubscriptionInfoStreamAsUser$29;
                lambda$getSubscriptionInfoStreamAsUser$29 = SubscriptionManagerService.this.lambda$getSubscriptionInfoStreamAsUser$29(userHandle, (SubscriptionInfoInternal) obj);
                return lambda$getSubscriptionInfoStreamAsUser$29;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$getSubscriptionInfoStreamAsUser$29(UserHandle userHandle, SubscriptionInfoInternal subscriptionInfoInternal) {
        return isSubscriptionAssociatedWithUserInternal(subscriptionInfoInternal, userHandle.getIdentifier());
    }

    @RequiresPermission("android.permission.MODIFY_PHONE_STATE")
    public void restoreAllSimSpecificSettingsFromBackup(@NonNull byte[] bArr) {
        enforcePermissions("restoreAllSimSpecificSettingsFromBackup", "android.permission.MODIFY_PHONE_STATE");
        enforceTelephonyFeatureWithException(getCurrentPackageName(), "restoreAllSimSpecificSettingsFromBackup");
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            Bundle bundle = new Bundle();
            bundle.putByteArray("KEY_SIM_SPECIFIC_SETTINGS_DATA", bArr);
            logl("restoreAllSimSpecificSettingsFromBackup");
            Bundle call = this.mContext.getContentResolver().call(SubscriptionManager.SIM_INFO_BACKUP_AND_RESTORE_CONTENT_URI, "restoreSimSpecificSettings", (String) null, bundle);
            if (call != null && call.getBoolean("restoreSimSpecificSettingsDatabaseUpdated")) {
                logl("Sim specific settings changed the database.");
                this.mSubscriptionDatabaseManager.reloadDatabaseSync();
                if (this.mFeatureFlags.backupAndRestoreForEnable2g()) {
                    Arrays.stream(PhoneFactory.getPhones()).forEach(new Consumer() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda6
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            ((Phone) obj).loadAllowedNetworksFromSubscriptionDatabase();
                        }
                    });
                }
            }
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public void registerCallback(@NonNull SubscriptionManagerServiceCallback subscriptionManagerServiceCallback) {
        this.mSubscriptionManagerServiceCallbacks.add(subscriptionManagerServiceCallback);
    }

    public void unregisterCallback(@NonNull SubscriptionManagerServiceCallback subscriptionManagerServiceCallback) {
        this.mSubscriptionManagerServiceCallbacks.remove(subscriptionManagerServiceCallback);
    }

    private void enforcePermissions(@Nullable String str, @NonNull String... strArr) {
        if (hasPermissions(strArr)) {
            return;
        }
        throw new SecurityException(str + ". Does not have any of the following permissions. " + Arrays.toString(strArr));
    }

    private boolean hasPermissions(@NonNull String... strArr) {
        for (String str : strArr) {
            if (this.mContext.checkCallingOrSelfPermission(str) == 0) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    public SubscriptionInfoInternal getSubscriptionInfoInternal(int i) {
        return this.mSubscriptionDatabaseManager.getSubscriptionInfoInternal(i);
    }

    @Nullable
    public SubscriptionInfo getSubscriptionInfo(int i) {
        SubscriptionInfoInternal subscriptionInfoInternal = getSubscriptionInfoInternal(i);
        if (subscriptionInfoInternal != null) {
            return subscriptionInfoInternal.toSubscriptionInfo();
        }
        return null;
    }

    public void updateSimStateForInactivePort(final int i, @NonNull final String str) {
        this.mHandler.post(new Runnable() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda19
            @Override // java.lang.Runnable
            public final void run() {
                SubscriptionManagerService.this.lambda$updateSimStateForInactivePort$30(i, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateSimStateForInactivePort$30(int i, String str) {
        int insertSubscriptionInfo;
        logl("updateSimStateForInactivePort: slotIndex=" + i + ", iccId=" + SubscriptionInfo.getPrintableId(str));
        if (this.mSlotIndexToSubId.containsKey(Integer.valueOf(i))) {
            this.mSubscriptionDatabaseManager.setUiccApplicationsEnabled(this.mSlotIndexToSubId.get(Integer.valueOf(i)).intValue(), true);
            updateSubscription(i);
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SubscriptionInfoInternal subscriptionInfoInternalByIccId = this.mSubscriptionDatabaseManager.getSubscriptionInfoInternalByIccId(IccUtils.stripTrailingFs(str));
        if (subscriptionInfoInternalByIccId != null) {
            insertSubscriptionInfo = subscriptionInfoInternalByIccId.getSubscriptionId();
            log("updateSimStateForInactivePort: Found existing subscription. subId=" + insertSubscriptionInfo);
        } else {
            insertSubscriptionInfo = insertSubscriptionInfo(IccUtils.stripTrailingFs(str), -1, PhoneConfigurationManager.SSSS, 0);
            this.mSubscriptionDatabaseManager.setDisplayName(insertSubscriptionInfo, this.mContext.getResources().getString(R.string.fingerprint_error_security_update_required, Integer.valueOf(insertSubscriptionInfo)));
            log("updateSimStateForInactivePort: Insert a new subscription for inactive SIM. subId=" + insertSubscriptionInfo);
        }
        if (SubscriptionManager.isValidSubscriptionId(insertSubscriptionInfo)) {
            this.mSubscriptionDatabaseManager.setPortIndex(insertSubscriptionInfo, getPortIndex(str));
        }
    }

    public void updateSimState(final int i, final int i2, @Nullable final Executor executor, @Nullable final Runnable runnable) {
        this.mHandler.post(new Runnable() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda36
            @Override // java.lang.Runnable
            public final void run() {
                SubscriptionManagerService.this.lambda$updateSimState$31(i, i2, executor, runnable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateSimState$31(int i, int i2, Executor executor, Runnable runnable) {
        this.mSimState[i] = i2;
        logl("updateSimState: slot " + i + " " + TelephonyManager.simStateToString(i2));
        if (i2 != 10) {
            switch (i2) {
                case 5:
                case 6:
                    updateEmbeddedSubscriptions();
                    updateSubscription(i);
                    break;
            }
            if (executor != null || runnable == null) {
            }
            executor.execute(runnable);
            return;
        }
        updateSubscription(i);
        if (executor != null) {
        }
    }

    @NonNull
    private String getCallingPackage() {
        if (Binder.getCallingUid() == 1001) {
            return "com.android.phone";
        }
        return Arrays.toString(this.mContext.getPackageManager().getPackagesForUid(Binder.getCallingUid()));
    }

    @VisibleForTesting
    public void updateGroupDisabled() {
        List list = (List) this.mSubscriptionDatabaseManager.getAllSubscriptions().stream().filter(new SubscriptionManagerService$$ExternalSyntheticLambda2()).map(new SubscriptionManagerService$$ExternalSyntheticLambda3()).collect(Collectors.toList());
        for (final SubscriptionInfo subscriptionInfo : getOpportunisticSubscriptions(this.mContext.getOpPackageName(), this.mContext.getFeatureId())) {
            this.mSubscriptionDatabaseManager.setGroupDisabled(subscriptionInfo.getSubscriptionId(), list.stream().noneMatch(new Predicate() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda4
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    boolean lambda$updateGroupDisabled$32;
                    lambda$updateGroupDisabled$32 = SubscriptionManagerService.lambda$updateGroupDisabled$32(subscriptionInfo, (SubscriptionInfo) obj);
                    return lambda$updateGroupDisabled$32;
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$updateGroupDisabled$32(SubscriptionInfo subscriptionInfo, SubscriptionInfo subscriptionInfo2) {
        return !subscriptionInfo2.isOpportunistic() && Objects.equals(subscriptionInfo.getGroupUuid(), subscriptionInfo2.getGroupUuid());
    }

    @EnforcePermission("android.permission.WRITE_EMBEDDED_SUBSCRIPTIONS")
    public void setTransferStatus(int i, int i2) {
        setTransferStatus_enforcePermission();
        if (this.mContext.checkCallingOrSelfPermission("android.permission.WRITE_EMBEDDED_SUBSCRIPTIONS") != 0) {
            throw new SecurityException("Must have WRITE_EMBEDDED_SUBSCRIPTIONS tosetTransferStatus");
        }
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            this.mSubscriptionDatabaseManager.setTransferStatus(i, i2);
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public void setSatelliteEntitlementPlmnList(int i, @NonNull List<String> list) {
        try {
            this.mSubscriptionDatabaseManager.setSatelliteEntitlementPlmnList(i, list);
        } catch (IllegalArgumentException unused) {
            loge("setSatelliteEntitlementPlmnList: invalid subId=" + i);
        }
    }

    @NonNull
    public List<String> getSatelliteEntitlementPlmnList(int i) {
        return (List) Optional.ofNullable(this.mSubscriptionDatabaseManager.getSubscriptionInfoInternal(i)).map(new SubscriptionDatabaseManager$$ExternalSyntheticLambda151()).filter(new Predicate() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda34
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$getSatelliteEntitlementPlmnList$33;
                lambda$getSatelliteEntitlementPlmnList$33 = SubscriptionManagerService.lambda$getSatelliteEntitlementPlmnList$33((String) obj);
                return lambda$getSatelliteEntitlementPlmnList$33;
            }
        }).map(new Function() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda35
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                List lambda$getSatelliteEntitlementPlmnList$34;
                lambda$getSatelliteEntitlementPlmnList$34 = SubscriptionManagerService.lambda$getSatelliteEntitlementPlmnList$34((String) obj);
                return lambda$getSatelliteEntitlementPlmnList$34;
            }
        }).orElse(new ArrayList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getSatelliteEntitlementPlmnList$33(String str) {
        return !str.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$getSatelliteEntitlementPlmnList$34(String str) {
        return (List) Arrays.stream(str.split(",")).collect(Collectors.toList());
    }

    public boolean isEsimBootStrapProvisioningActivated() {
        if (this.mFeatureFlags.esimBootstrapProvisioningFlag()) {
            return getActiveSubscriptionInfoList(this.mContext.getOpPackageName(), this.mContext.getAttributionTag(), true).stream().anyMatch(new Predicate() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda7
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    boolean lambda$isEsimBootStrapProvisioningActivated$35;
                    lambda$isEsimBootStrapProvisioningActivated$35 = SubscriptionManagerService.lambda$isEsimBootStrapProvisioningActivated$35((SubscriptionInfo) obj);
                    return lambda$isEsimBootStrapProvisioningActivated$35;
                }
            });
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$isEsimBootStrapProvisioningActivated$35(SubscriptionInfo subscriptionInfo) {
        return subscriptionInfo != null && subscriptionInfo.getProfileClass() == 1;
    }

    public boolean isEsimBootStrapProvisioningActiveForSubId(int i) {
        SubscriptionInfoInternal subscriptionInfoInternal;
        return this.mFeatureFlags.esimBootstrapProvisioningFlag() && (subscriptionInfoInternal = getSubscriptionInfoInternal(i)) != null && subscriptionInfoInternal.getProfileClass() == 1;
    }

    @Nullable
    private String getCurrentPackageName() {
        String[] packagesForUid;
        PackageManager packageManager = this.mPackageManager;
        if (packageManager == null || (packagesForUid = packageManager.getPackagesForUid(Binder.getCallingUid())) == null) {
            return null;
        }
        return packagesForUid[0];
    }

    private void enforceTelephonyFeatureWithException(@Nullable String str, @NonNull String str2) {
        if (str == null || this.mPackageManager == null || !this.mFeatureFlags.enforceTelephonyFeatureMappingForPublicApis() || !CompatChanges.isChangeEnabled(297989574L, str, Binder.getCallingUserHandle()) || this.mVendorApiLevel < 35 || this.mPackageManager.hasSystemFeature("android.hardware.telephony.subscription")) {
            return;
        }
        throw new UnsupportedOperationException(str2 + " is unsupported without android.hardware.telephony.subscription");
    }

    @NonNull
    private String slotMappingToString() {
        return "[" + ((String) this.mSlotIndexToSubId.entrySet().stream().map(new Function() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda5
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                String lambda$slotMappingToString$36;
                lambda$slotMappingToString$36 = SubscriptionManagerService.lambda$slotMappingToString$36((Map.Entry) obj);
                return lambda$slotMappingToString$36;
            }
        }).collect(Collectors.joining(", "))) + "]";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$slotMappingToString$36(Map.Entry entry) {
        return "slot " + entry.getKey() + ": subId=" + entry.getValue();
    }

    private boolean isSatellitePlmn(@NonNull String str) {
        String str2;
        if (!this.mFeatureFlags.oemEnabledSatelliteFlag()) {
            log("isSatellitePlmn: oemEnabledSatelliteFlag is disabled");
            return false;
        }
        try {
            str2 = this.mContext.getResources().getString(R.string.elapsed_time_short_format_h_mm_ss);
        } catch (Resources.NotFoundException e) {
            loge("isSatellitePlmn: id= 17040076, ex=" + e);
            str2 = null;
        }
        if (TextUtils.isEmpty(str2) && isMockModemAllowed()) {
            log("isSatellitePlmn: Read config_satellite_sim_plmn_identifier from device config");
            str2 = DeviceConfig.getString("telephony", "config_satellite_sim_plmn_identifier", PhoneConfigurationManager.SSSS);
        }
        log("isSatellitePlmn: overlayMccMnc=" + str2 + ", mccMnc=" + str);
        return TextUtils.equals(str, str2);
    }

    private boolean isSatelliteSpn(@NonNull String str) {
        String str2;
        if (!this.mFeatureFlags.oemEnabledSatelliteFlag()) {
            log("isSatelliteSpn: oemEnabledSatelliteFlag is disabled");
            return false;
        }
        try {
            str2 = this.mContext.getResources().getString(R.string.elapsed_time_short_format_mm_ss);
        } catch (Resources.NotFoundException e) {
            loge("isSatelliteSpn: id= 17040077, ex=" + e);
            str2 = null;
        }
        if (TextUtils.isEmpty(str2) && isMockModemAllowed()) {
            log("isSatelliteSpn: Read config_satellite_sim_spn_identifier from device config");
            str2 = DeviceConfig.getString("telephony", "config_satellite_sim_spn_identifier", PhoneConfigurationManager.SSSS);
        }
        log("isSatelliteSpn: overlaySpn=" + str2 + ", spn=" + str);
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        return TextUtils.equals(str, str2);
    }

    private boolean isMockModemAllowed() {
        SystemProperties.getBoolean("persist.radio.allow_mock_modem", false);
        return SystemProperties.getBoolean("persist.radio.allow_mock_modem", false) || SystemProperties.getBoolean("ro.boot.radio.allow_mock_modem", false);
    }

    private int getCardNumber(int i) {
        for (int i2 = i - 1; i2 > 0; i2--) {
            SubscriptionInfoInternal subscriptionInfoInternal = getSubscriptionInfoInternal(i2);
            if (subscriptionInfoInternal != null && !subscriptionInfoInternal.isVisible()) {
                i--;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void log(@NonNull String str) {
        Rlog.d("SMSVC", str);
    }

    private void loge(@NonNull String str) {
        Rlog.e("SMSVC", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logl(@NonNull String str) {
        log(str);
        this.mLocalLog.log(str);
    }

    public void dump(@NonNull FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, @NonNull String[] strArr) {
        this.mContext.enforceCallingOrSelfPermission("android.permission.DUMP", "Requires android.Manifest.permission.DUMP");
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            final AndroidUtilIndentingPrintWriter androidUtilIndentingPrintWriter = new AndroidUtilIndentingPrintWriter(printWriter, "  ");
            androidUtilIndentingPrintWriter.println(SubscriptionManagerService.class.getSimpleName() + ":");
            androidUtilIndentingPrintWriter.println("Active modem count=" + this.mTelephonyManager.getActiveModemCount());
            androidUtilIndentingPrintWriter.println("Logical SIM slot sub id mapping:");
            androidUtilIndentingPrintWriter.increaseIndent();
            this.mSlotIndexToSubId.forEach(new BiConsumer() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda8
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    SubscriptionManagerService.lambda$dump$37(AndroidUtilIndentingPrintWriter.this, (Integer) obj, (Integer) obj2);
                }
            });
            androidUtilIndentingPrintWriter.decreaseIndent();
            androidUtilIndentingPrintWriter.println("ICCID:");
            androidUtilIndentingPrintWriter.increaseIndent();
            for (int i = 0; i < this.mTelephonyManager.getActiveModemCount(); i++) {
                androidUtilIndentingPrintWriter.println("slot " + i + ": " + SubscriptionInfo.getPrintableId(getIccId(i)));
            }
            androidUtilIndentingPrintWriter.decreaseIndent();
            androidUtilIndentingPrintWriter.println();
            androidUtilIndentingPrintWriter.println("defaultSubId=" + getDefaultSubId());
            androidUtilIndentingPrintWriter.println("defaultVoiceSubId=" + getDefaultVoiceSubId());
            androidUtilIndentingPrintWriter.println("defaultDataSubId=" + getDefaultDataSubId());
            androidUtilIndentingPrintWriter.println("activeDataSubId=" + getActiveDataSubscriptionId());
            androidUtilIndentingPrintWriter.println("defaultSmsSubId=" + getDefaultSmsSubId());
            androidUtilIndentingPrintWriter.println("areAllSubscriptionsLoaded=" + areAllSubscriptionsLoaded());
            androidUtilIndentingPrintWriter.println("mUserIdToAvailableSubs=" + this.mUserIdToAvailableSubs);
            androidUtilIndentingPrintWriter.println();
            for (int i2 = 0; i2 < this.mSimState.length; i2++) {
                androidUtilIndentingPrintWriter.println("mSimState[" + i2 + "]=" + TelephonyManager.simStateToString(this.mSimState[i2]));
            }
            androidUtilIndentingPrintWriter.println();
            androidUtilIndentingPrintWriter.println("Active subscriptions:");
            androidUtilIndentingPrintWriter.increaseIndent();
            this.mSubscriptionDatabaseManager.getAllSubscriptions().stream().filter(new SubscriptionManagerService$$ExternalSyntheticLambda2()).forEach(new Consumer() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda9
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    AndroidUtilIndentingPrintWriter.this.println((SubscriptionInfoInternal) obj);
                }
            });
            androidUtilIndentingPrintWriter.decreaseIndent();
            androidUtilIndentingPrintWriter.println();
            androidUtilIndentingPrintWriter.println("All subscriptions:");
            androidUtilIndentingPrintWriter.increaseIndent();
            this.mSubscriptionDatabaseManager.getAllSubscriptions().forEach(new Consumer() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda9
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    AndroidUtilIndentingPrintWriter.this.println((SubscriptionInfoInternal) obj);
                }
            });
            androidUtilIndentingPrintWriter.decreaseIndent();
            androidUtilIndentingPrintWriter.println();
            androidUtilIndentingPrintWriter.print("Embedded subscriptions: [");
            androidUtilIndentingPrintWriter.println(((String) this.mSubscriptionDatabaseManager.getAllSubscriptions().stream().filter(new SubscriptionManagerService$$ExternalSyntheticLambda10()).map(new Function() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda11
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    String lambda$dump$38;
                    lambda$dump$38 = SubscriptionManagerService.lambda$dump$38((SubscriptionInfoInternal) obj);
                    return lambda$dump$38;
                }
            }).collect(Collectors.joining(", "))) + "]");
            androidUtilIndentingPrintWriter.print("Opportunistic subscriptions: [");
            androidUtilIndentingPrintWriter.println(((String) this.mSubscriptionDatabaseManager.getAllSubscriptions().stream().filter(new Predicate() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda12
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((SubscriptionInfoInternal) obj).isOpportunistic();
                }
            }).map(new Function() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda13
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    String lambda$dump$39;
                    lambda$dump$39 = SubscriptionManagerService.lambda$dump$39((SubscriptionInfoInternal) obj);
                    return lambda$dump$39;
                }
            }).collect(Collectors.joining(", "))) + "]");
            androidUtilIndentingPrintWriter.print("getAvailableSubscriptionInfoList: [");
            androidUtilIndentingPrintWriter.println(((String) getAvailableSubscriptionInfoList(this.mContext.getOpPackageName(), this.mContext.getFeatureId()).stream().map(new Function() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda14
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    String lambda$dump$40;
                    lambda$dump$40 = SubscriptionManagerService.lambda$dump$40((SubscriptionInfo) obj);
                    return lambda$dump$40;
                }
            }).collect(Collectors.joining(", "))) + "]");
            androidUtilIndentingPrintWriter.print("getSelectableSubscriptionInfoList: [");
            androidUtilIndentingPrintWriter.println(((String) this.mSubscriptionManager.getSelectableSubscriptionInfoList().stream().map(new Function() { // from class: com.android.internal.telephony.subscription.SubscriptionManagerService$$ExternalSyntheticLambda15
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    String lambda$dump$41;
                    lambda$dump$41 = SubscriptionManagerService.lambda$dump$41((SubscriptionInfo) obj);
                    return lambda$dump$41;
                }
            }).collect(Collectors.joining(", "))) + "]");
            if (this.mEuiccManager != null) {
                androidUtilIndentingPrintWriter.println("Euicc enabled=" + this.mEuiccManager.isEnabled());
            }
            androidUtilIndentingPrintWriter.println();
            androidUtilIndentingPrintWriter.println("Local log:");
            androidUtilIndentingPrintWriter.increaseIndent();
            this.mLocalLog.dump(fileDescriptor, androidUtilIndentingPrintWriter, strArr);
            androidUtilIndentingPrintWriter.decreaseIndent();
            androidUtilIndentingPrintWriter.decreaseIndent();
            androidUtilIndentingPrintWriter.println();
            this.mSubscriptionDatabaseManager.dump(fileDescriptor, androidUtilIndentingPrintWriter, strArr);
            Binder.restoreCallingIdentity(clearCallingIdentity);
        } catch (Throwable th) {
            Binder.restoreCallingIdentity(clearCallingIdentity);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$dump$37(AndroidUtilIndentingPrintWriter androidUtilIndentingPrintWriter, Integer num, Integer num2) {
        androidUtilIndentingPrintWriter.println("Logical SIM slot " + num + ": subId=" + num2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$dump$38(SubscriptionInfoInternal subscriptionInfoInternal) {
        return String.valueOf(subscriptionInfoInternal.getSubscriptionId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$dump$39(SubscriptionInfoInternal subscriptionInfoInternal) {
        return String.valueOf(subscriptionInfoInternal.getSubscriptionId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$dump$40(SubscriptionInfo subscriptionInfo) {
        return String.valueOf(subscriptionInfo.getSubscriptionId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$dump$41(SubscriptionInfo subscriptionInfo) {
        return String.valueOf(subscriptionInfo.getSubscriptionId());
    }

    public ISubscriptionManagerServiceWrapper getWrapper() {
        return this.mWrapper;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    private class SubscriptionManagerServiceWrapper implements ISubscriptionManagerServiceWrapper {
        private SubscriptionManagerServiceWrapper() {
        }

        @Override // com.android.internal.telephony.ISubscriptionManagerServiceWrapper
        public boolean areAllSubscriptionsLoaded() {
            return SubscriptionManagerService.this.areAllSubscriptionsLoaded();
        }

        @Override // com.android.internal.telephony.ISubscriptionManagerServiceWrapper
        public void updateSubscription(int i) {
            SubscriptionManagerService.this.updateSubscription(i);
        }
    }
}
