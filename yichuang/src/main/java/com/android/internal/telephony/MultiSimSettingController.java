package com.android.internal.telephony;

import androidx.annotation.NonNull;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncResult;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.ParcelUuid;
import android.provider.Settings;
import android.telecom.TelecomManager;
import android.telephony.CarrierConfigManager;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.telephony.euicc.EuiccManager;
import android.text.TextUtils;
import android.util.Log;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.telephony.data.DataSettingsManager;
import com.android.internal.telephony.flags.FeatureFlags;
import com.android.internal.telephony.satellite.SatelliteController;
import com.android.internal.telephony.subscription.SubscriptionInfoInternal;
import com.android.internal.telephony.subscription.SubscriptionManagerService;
import com.android.internal.telephony.util.ArrayUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class MultiSimSettingController extends Handler {

    @VisibleForTesting
    public static final int EVENT_MULTI_SIM_CONFIG_CHANGED = 8;

    @VisibleForTesting
    public static final int EVENT_RADIO_STATE_CHANGED = 9;
    protected static MultiSimSettingController sInstance;
    private int mActiveModemCount;
    private int mCallbacksCount;
    private int[] mCarrierConfigLoadedSubIds;
    protected final Context mContext;
    private int mConvertedPsimSubId;

    @NonNull
    private final FeatureFlags mFeatureFlags;
    private final boolean mIsAskEverytimeSupportedForSms;
    private boolean mNeedSetDefaultData;
    private boolean mNeedSetDefaultSms;
    private boolean mNeedSetDefaultVoice;

    @NonNull
    private List<Integer> mPrimarySubList = new ArrayList();
    private boolean mSubInfoInitialized = false;
    private boolean mInitialHandling = true;
    private final SubscriptionManagerService mSubscriptionManagerService = SubscriptionManagerService.getInstance();

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    private @interface PrimarySubChangeType {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public interface UpdateDefaultAction {
        void update(int i);
    }

    private boolean isUserVisibleChange(int i) {
        return i == 1 || i == 2 || i == 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static class DataSettingsControllerCallback extends DataSettingsManager.DataSettingsManagerCallback {
        private final Phone mPhone;

        DataSettingsControllerCallback(@NonNull Phone phone, @NonNull Executor executor) {
            super(executor);
            this.mPhone = phone;
        }

        @Override // com.android.internal.telephony.data.DataSettingsManager.DataSettingsManagerCallback
        public void onUserDataEnabledChanged(boolean z, @NonNull String str) {
            int subId = this.mPhone.getSubId();
            if (!SubscriptionManager.isValidSubscriptionId(subId) || MultiSimSettingController.getInstance().mContext.getOpPackageName().equals(str)) {
                return;
            }
            MultiSimSettingController.getInstance().notifyUserDataEnabled(subId, z);
        }

        @Override // com.android.internal.telephony.data.DataSettingsManager.DataSettingsManagerCallback
        public void onDataRoamingEnabledChanged(boolean z) {
            if (SubscriptionManager.isValidSubscriptionId(this.mPhone.getSubId())) {
                MultiSimSettingController.getInstance().notifyRoamingDataEnabled(this.mPhone.getSubId(), z);
            }
        }
    }

    public static MultiSimSettingController getInstance() {
        MultiSimSettingController multiSimSettingController;
        synchronized (MultiSimSettingController.class) {
            try {
                if (sInstance == null) {
                    Log.wtf("MultiSimSettingController", "getInstance null");
                }
                multiSimSettingController = sInstance;
            } catch (Throwable th) {
                throw th;
            }
        }
        return multiSimSettingController;
    }

    public static MultiSimSettingController init(Context context, @NonNull FeatureFlags featureFlags) {
        MultiSimSettingController multiSimSettingController;
        synchronized (MultiSimSettingController.class) {
            try {
                if (sInstance == null) {
                    sInstance = new MultiSimSettingController(context, featureFlags);
                } else {
                    Log.wtf("MultiSimSettingController", "init() called multiple times!  sInstance = " + sInstance);
                }
                multiSimSettingController = sInstance;
            } catch (Throwable th) {
                throw th;
            }
        }
        return multiSimSettingController;
    }

    @VisibleForTesting
    public MultiSimSettingController(Context context, @NonNull FeatureFlags featureFlags) {
        this.mContext = context;
        this.mFeatureFlags = featureFlags;
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(TelephonyManager.class);
        int[] iArr = new int[telephonyManager.getSupportedModemCount()];
        this.mCarrierConfigLoadedSubIds = iArr;
        Arrays.fill(iArr, -1);
        this.mActiveModemCount = telephonyManager.getActiveModemCount();
        PhoneConfigurationManager.registerForMultiSimConfigChange(this, 8, null);
        this.mIsAskEverytimeSupportedForSms = context.getResources().getBoolean(17891886);
        ((CarrierConfigManager) context.getSystemService(CarrierConfigManager.class)).registerCarrierConfigChangeListener(new MultiSimSettingController$$ExternalSyntheticLambda4(this), new CarrierConfigManager.CarrierConfigChangeListener() { // from class: com.android.internal.telephony.MultiSimSettingController$$ExternalSyntheticLambda5
            @Override // android.telephony.CarrierConfigManager.CarrierConfigChangeListener
            public final void onCarrierConfigChanged(int i, int i2, int i3, int i4) {
                MultiSimSettingController.this.lambda$new$0(i, i2, i3, i4);
            }
        });
        this.mConvertedPsimSubId = getConvertedPsimSubscriptionId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(int i, int i2, int i3, int i4) {
        onCarrierConfigChanged(i, i2);
    }

    private boolean hasCalling() {
        if (TelephonyCapabilities.minimalTelephonyCdmCheck(this.mFeatureFlags)) {
            return this.mContext.getPackageManager().hasSystemFeature("android.hardware.telephony.calling");
        }
        return true;
    }

    private boolean hasData() {
        if (TelephonyCapabilities.minimalTelephonyCdmCheck(this.mFeatureFlags)) {
            return this.mContext.getPackageManager().hasSystemFeature("android.hardware.telephony.data");
        }
        return true;
    }

    private boolean hasMessaging() {
        if (TelephonyCapabilities.minimalTelephonyCdmCheck(this.mFeatureFlags)) {
            return this.mContext.getPackageManager().hasSystemFeature("android.hardware.telephony.messaging");
        }
        return true;
    }

    public void notifyUserDataEnabled(int i, boolean z) {
        if (SubscriptionManager.isValidSubscriptionId(i)) {
            obtainMessage(1, i, z ? 1 : 0).sendToTarget();
        }
    }

    public void notifyRoamingDataEnabled(int i, boolean z) {
        if (SubscriptionManager.isValidSubscriptionId(i)) {
            obtainMessage(2, i, z ? 1 : 0).sendToTarget();
        }
    }

    public void notifyAllSubscriptionLoaded() {
        obtainMessage(3).sendToTarget();
    }

    public void notifySubscriptionInfoChanged() {
        log("notifySubscriptionInfoChanged");
        obtainMessage(4).sendToTarget();
    }

    public void notifySubscriptionGroupChanged(ParcelUuid parcelUuid) {
        obtainMessage(5, parcelUuid).sendToTarget();
    }

    public void notifyDefaultDataSubChanged() {
        obtainMessage(6).sendToTarget();
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        switch (message.what) {
            case 1:
                onUserDataEnabled(message.arg1, message.arg2 != 0, true);
                return;
            case 2:
                onRoamingDataEnabled(message.arg1, message.arg2 != 0);
                return;
            case 3:
                onAllSubscriptionsLoaded();
                return;
            case 4:
                onSubscriptionsChanged();
                return;
            case 5:
                onSubscriptionGroupChanged((ParcelUuid) message.obj);
                return;
            case 6:
                onDefaultDataSettingChanged();
                return;
            case 7:
            default:
                return;
            case 8:
                onMultiSimConfigChanged(((Integer) ((AsyncResult) message.obj).result).intValue());
                return;
            case 9:
                for (int i = 0; i < this.mActiveModemCount; i++) {
                    Phone phone = PhoneFactory.getPhone(i);
                    if (phone != null && phone.mCi.getRadioState() == 2) {
                        log("Radio unavailable on phone " + i + ", clearing sub info initialized flag");
                        this.mSubInfoInitialized = false;
                        return;
                    }
                }
                return;
        }
    }

    private void onUserDataEnabled(int i, boolean z, boolean z2) {
        log("[onUserDataEnabled] subId=" + i + " enable=" + z + " setDefaultData=" + z2);
        setUserDataEnabledForGroup(i, z);
        if (OplusTelephonyUtils.isMTKPlatform() || this.mContext.getResources().getBoolean(17891968)) {
            return;
        }
        SubscriptionInfo subscriptionInfo = this.mSubscriptionManagerService.getSubscriptionInfo(i);
        if (this.mSubscriptionManagerService.getDefaultDataSubId() == i || subscriptionInfo == null || subscriptionInfo.isOpportunistic() || !z || !subscriptionInfo.isActive() || !z2) {
            return;
        }
        Settings.Global.putInt(this.mContext.getContentResolver(), "user_preferred_data_sub", i);
        this.mSubscriptionManagerService.setDefaultDataSubId(i);
    }

    private void onRoamingDataEnabled(int i, boolean z) {
        log("onRoamingDataEnabled");
        setRoamingDataEnabledForGroup(i, z);
        this.mSubscriptionManagerService.setDataRoaming(z ? 1 : 0, i);
    }

    private void onAllSubscriptionsLoaded() {
        log("onAllSubscriptionsLoaded: mSubInfoInitialized=" + this.mSubInfoInitialized);
        if (!this.mSubInfoInitialized) {
            this.mSubInfoInitialized = true;
            this.mConvertedPsimSubId = getConvertedPsimSubscriptionId();
            for (Phone phone : PhoneFactory.getPhones()) {
                phone.mCi.registerForRadioStateChanged(this, 9, null);
            }
            reEvaluateAll();
        }
        registerDataSettingsControllerCallbackAsNeeded();
    }

    private void onSubscriptionsChanged() {
        log("onSubscriptionsChanged");
        reEvaluateAll();
    }

    public void onPhoneRemoved() {
        log("onPhoneRemoved");
        if (Looper.myLooper() != getLooper()) {
            throw new RuntimeException("This method must be called from the same looper as MultiSimSettingController.");
        }
        reEvaluateAll();
    }

    private void onCarrierConfigChanged(int i, int i2) {
        CarrierConfigManager carrierConfigManager;
        log("onCarrierConfigChanged phoneId " + i + " subId " + i2);
        if (!SubscriptionManager.isValidPhoneId(i)) {
            loge("Carrier config change with invalid phoneId " + i);
            return;
        }
        if (!SubscriptionManager.isValidSubscriptionId(i2) || ((carrierConfigManager = (CarrierConfigManager) this.mContext.getSystemService(CarrierConfigManager.class)) != null && CarrierConfigManager.isConfigForIdentifiedCarrier(carrierConfigManager.getConfigForSubId(i2)))) {
            this.mCarrierConfigLoadedSubIds[i] = i2;
            reEvaluateAll();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0017, code lost:
    
        r3 = r3 + 1;
     */
    @com.android.internal.annotations.VisibleForTesting
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean isCarrierConfigLoadedForAllSub() {
        /*
            r9 = this;
            com.android.internal.telephony.subscription.SubscriptionManagerService r0 = r9.mSubscriptionManagerService
            r1 = 0
            int[] r0 = r0.getActiveSubIdList(r1)
            int r2 = r0.length
            r3 = r1
        L9:
            if (r3 >= r2) goto L37
            r4 = r0[r3]
            int[] r5 = r9.mCarrierConfigLoadedSubIds
            int r6 = r5.length
            r7 = r1
        L11:
            if (r7 >= r6) goto L1d
            r8 = r5[r7]
            if (r8 != r4) goto L1a
            int r3 = r3 + 1
            goto L9
        L1a:
            int r7 = r7 + 1
            goto L11
        L1d:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "Carrier config subId "
            r0.append(r2)
            r0.append(r4)
            java.lang.String r2 = " is not loaded."
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r9.log(r0)
            return r1
        L37:
            r9 = 1
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.MultiSimSettingController.isCarrierConfigLoadedForAllSub():boolean");
    }

    private void onMultiSimConfigChanged(int i) {
        this.mActiveModemCount = i;
        log("onMultiSimConfigChanged: current ActiveModemCount=" + this.mActiveModemCount);
        while (true) {
            int[] iArr = this.mCarrierConfigLoadedSubIds;
            if (i >= iArr.length) {
                break;
            }
            iArr[i] = -1;
            i++;
        }
        for (Phone phone : PhoneFactory.getPhones()) {
            phone.mCi.registerForRadioStateChanged(this, 9, null);
        }
        registerDataSettingsControllerCallbackAsNeeded();
    }

    private boolean isReadyToReevaluate() {
        boolean isCarrierConfigLoadedForAllSub = isCarrierConfigLoadedForAllSub();
        SatelliteController satelliteController = SatelliteController.getInstance();
        boolean z = satelliteController != null && (satelliteController.isSatelliteEnabled() || satelliteController.isSatelliteBeingEnabled());
        log("isReadyToReevaluate: subInfoInitialized=" + this.mSubInfoInitialized + ", carrierConfigsLoaded=" + isCarrierConfigLoadedForAllSub + ", satelliteEnabledOrBeingEnabled=" + z);
        return this.mSubInfoInitialized && isCarrierConfigLoadedForAllSub && !z;
    }

    private void reEvaluateAll() {
        if (isReadyToReevaluate()) {
            updateDefaults();
            disableDataForNonDefaultNonOpportunisticSubscriptions();
            deactivateGroupedOpportunisticSubscriptionIfNeeded();
        }
    }

    private void onDefaultDataSettingChanged() {
        log("onDefaultDataSettingChanged");
        disableDataForNonDefaultNonOpportunisticSubscriptions();
    }

    private void onSubscriptionGroupChanged(ParcelUuid parcelUuid) {
        boolean z;
        log("onSubscriptionGroupChanged");
        List<SubscriptionInfo> subscriptionsInGroup = this.mSubscriptionManagerService.getSubscriptionsInGroup(parcelUuid, this.mContext.getOpPackageName(), this.mContext.getAttributionTag());
        if (subscriptionsInGroup == null || subscriptionsInGroup.isEmpty()) {
            return;
        }
        boolean z2 = false;
        int subscriptionId = subscriptionsInGroup.get(0).getSubscriptionId();
        Iterator<SubscriptionInfo> it = subscriptionsInGroup.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            SubscriptionInfo next = it.next();
            int subscriptionId2 = next.getSubscriptionId();
            if (next.isActive() && !next.isOpportunistic()) {
                subscriptionId = subscriptionId2;
                break;
            }
        }
        log("refSubId is " + subscriptionId);
        try {
            z = GlobalSettingsHelper.getBoolean(this.mContext, "mobile_data", subscriptionId);
        } catch (Settings.SettingNotFoundException unused) {
            z = GlobalSettingsHelper.getBoolean(this.mContext, "mobile_data", -1, false);
        }
        boolean z3 = true;
        Iterator<SubscriptionInfo> it2 = this.mSubscriptionManagerService.getActiveSubscriptionInfoList(this.mContext.getOpPackageName(), this.mContext.getAttributionTag(), true).iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            } else if (!parcelUuid.equals(it2.next().getGroupUuid())) {
                z3 = false;
                break;
            }
        }
        onUserDataEnabled(subscriptionId, z, z3);
        try {
            z2 = GlobalSettingsHelper.getBoolean(this.mContext, "data_roaming", subscriptionId);
            onRoamingDataEnabled(subscriptionId, z2);
        } catch (Settings.SettingNotFoundException unused2) {
            onRoamingDataEnabled(subscriptionId, GlobalSettingsHelper.getBoolean(this.mContext, "data_roaming", -1, z2));
        }
        this.mSubscriptionManagerService.syncGroupedSetting(subscriptionId);
    }

    protected void updateDefaults() {
        boolean z;
        boolean z2;
        log("updateDefaults");
        if (isReadyToReevaluate()) {
            List<SubscriptionInfo> activeSubscriptionInfoList = this.mSubscriptionManagerService.getActiveSubscriptionInfoList(this.mContext.getOpPackageName(), this.mContext.getAttributionTag(), true);
            if (ArrayUtils.isEmpty(activeSubscriptionInfoList)) {
                this.mPrimarySubList.clear();
                log("updateDefaults: No active sub. Setting default to INVALID sub.");
                this.mSubscriptionManagerService.setDefaultDataSubId(-1);
                this.mSubscriptionManagerService.setDefaultVoiceSubId(-1);
                this.mSubscriptionManagerService.setDefaultSmsSubId(-1);
                return;
            }
            int updatePrimarySubListAndGetChangeType = updatePrimarySubListAndGetChangeType(activeSubscriptionInfoList);
            log("updateDefaultValues: change: " + updatePrimarySubListAndGetChangeType);
            if (updatePrimarySubListAndGetChangeType == 0) {
                return;
            }
            boolean z3 = false;
            if (!this.mFeatureFlags.resetPrimarySimDefaultValues() ? !(this.mPrimarySubList.size() != 1 || (!OplusTelephonyUtils.isMTKPlatform() && updatePrimarySubListAndGetChangeType == 2 && this.mActiveModemCount != 1)) : this.mPrimarySubList.size() == 1) {
                int intValue = this.mPrimarySubList.get(0).intValue();
                log("updateDefaultValues: to only primary sub " + intValue);
                if (hasData()) {
                    this.mSubscriptionManagerService.setDefaultDataSubId(intValue);
                }
                if (hasCalling()) {
                    this.mSubscriptionManagerService.setDefaultVoiceSubId(intValue);
                }
                if (hasMessaging()) {
                    this.mSubscriptionManagerService.setDefaultSmsSubId(intValue);
                }
                if (this.mSubscriptionManagerService.isEsimBootStrapProvisioningActivated()) {
                    return;
                }
                sendDefaultSubConfirmedNotification(intValue);
                return;
            }
            log("updateDefaultValues: records: " + this.mPrimarySubList);
            if (hasData()) {
                log("updateDefaultValues: Update default data subscription");
                List<Integer> list = this.mPrimarySubList;
                int defaultDataSubId = this.mSubscriptionManagerService.getDefaultDataSubId();
                final SubscriptionManagerService subscriptionManagerService = this.mSubscriptionManagerService;
                Objects.requireNonNull(subscriptionManagerService);
                z = updateDefaultValue(list, defaultDataSubId, new UpdateDefaultAction() { // from class: com.android.internal.telephony.MultiSimSettingController$$ExternalSyntheticLambda1
                    @Override // com.android.internal.telephony.MultiSimSettingController.UpdateDefaultAction
                    public final void update(int i) {
                        SubscriptionManagerService.this.setDefaultDataSubId(i);
                    }
                });
            } else {
                z = false;
            }
            if (hasCalling()) {
                log("updateDefaultValues: Update default voice subscription");
                List<Integer> list2 = this.mPrimarySubList;
                int defaultVoiceSubId = this.mSubscriptionManagerService.getDefaultVoiceSubId();
                final SubscriptionManagerService subscriptionManagerService2 = this.mSubscriptionManagerService;
                Objects.requireNonNull(subscriptionManagerService2);
                z2 = updateDefaultValue(list2, defaultVoiceSubId, new UpdateDefaultAction() { // from class: com.android.internal.telephony.MultiSimSettingController$$ExternalSyntheticLambda2
                    @Override // com.android.internal.telephony.MultiSimSettingController.UpdateDefaultAction
                    public final void update(int i) {
                        SubscriptionManagerService.this.setDefaultVoiceSubId(i);
                    }
                });
            } else {
                z2 = false;
            }
            if (hasMessaging()) {
                log("updateDefaultValues: Update default sms subscription");
                List<Integer> list3 = this.mPrimarySubList;
                int defaultSmsSubId = this.mSubscriptionManagerService.getDefaultSmsSubId();
                final SubscriptionManagerService subscriptionManagerService3 = this.mSubscriptionManagerService;
                Objects.requireNonNull(subscriptionManagerService3);
                z3 = updateDefaultValue(list3, defaultSmsSubId, new UpdateDefaultAction() { // from class: com.android.internal.telephony.MultiSimSettingController$$ExternalSyntheticLambda3
                    @Override // com.android.internal.telephony.MultiSimSettingController.UpdateDefaultAction
                    public final void update(int i) {
                        SubscriptionManagerService.this.setDefaultSmsSubId(i);
                    }
                }, this.mIsAskEverytimeSupportedForSms);
            }
            if (!this.mContext.getResources().getBoolean(17891968)) {
                if (setDefaultForPsimConversionChanged(updatePrimarySubListAndGetChangeType, z, z2, z3)) {
                    return;
                }
                sendSubChangeNotificationIfNeeded(updatePrimarySubListAndGetChangeType, z, z2, z3);
                return;
            }
            updateUserPreferences(this.mPrimarySubList, z, z2, z3);
        }
    }

    private int updatePrimarySubListAndGetChangeType(List<SubscriptionInfo> list) {
        List<Integer> list2 = this.mPrimarySubList;
        List<Integer> list3 = (List) list.stream().filter(new Predicate() { // from class: com.android.internal.telephony.MultiSimSettingController$$ExternalSyntheticLambda6
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$updatePrimarySubListAndGetChangeType$1;
                lambda$updatePrimarySubListAndGetChangeType$1 = MultiSimSettingController.lambda$updatePrimarySubListAndGetChangeType$1((SubscriptionInfo) obj);
                return lambda$updatePrimarySubListAndGetChangeType$1;
            }
        }).filter(new Predicate() { // from class: com.android.internal.telephony.MultiSimSettingController$$ExternalSyntheticLambda7
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$updatePrimarySubListAndGetChangeType$2;
                lambda$updatePrimarySubListAndGetChangeType$2 = MultiSimSettingController.lambda$updatePrimarySubListAndGetChangeType$2((SubscriptionInfo) obj);
                return lambda$updatePrimarySubListAndGetChangeType$2;
            }
        }).map(new Function() { // from class: com.android.internal.telephony.MultiSimSettingController$$ExternalSyntheticLambda8
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                Integer lambda$updatePrimarySubListAndGetChangeType$3;
                lambda$updatePrimarySubListAndGetChangeType$3 = MultiSimSettingController.lambda$updatePrimarySubListAndGetChangeType$3((SubscriptionInfo) obj);
                return lambda$updatePrimarySubListAndGetChangeType$3;
            }
        }).collect(Collectors.toList());
        this.mPrimarySubList = list3;
        if (this.mInitialHandling) {
            this.mInitialHandling = false;
            return 6;
        }
        if (list3.equals(list2)) {
            return 0;
        }
        if (this.mPrimarySubList.size() > list2.size()) {
            return 1;
        }
        if (this.mPrimarySubList.size() == list2.size()) {
            Iterator<Integer> it = this.mPrimarySubList.iterator();
            while (it.hasNext()) {
                int intValue = it.next().intValue();
                Iterator<Integer> it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (areSubscriptionsInSameGroup(intValue, it2.next().intValue())) {
                        break;
                    }
                }
                return 3;
            }
            return 4;
        }
        for (Integer num : list2) {
            int intValue2 = num.intValue();
            if (!this.mPrimarySubList.contains(num)) {
                SubscriptionInfo subscriptionInfo = this.mSubscriptionManagerService.getSubscriptionInfo(intValue2);
                if (subscriptionInfo == null || !subscriptionInfo.isActive()) {
                    Iterator<Integer> it3 = this.mPrimarySubList.iterator();
                    while (it3.hasNext()) {
                        if (areSubscriptionsInSameGroup(it3.next().intValue(), intValue2)) {
                            return 7;
                        }
                    }
                    return 2;
                }
                if (!subscriptionInfo.isOpportunistic()) {
                    loge("[updatePrimarySubListAndGetChangeType]: missing active primary subId " + intValue2);
                }
            }
        }
        return 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$updatePrimarySubListAndGetChangeType$1(SubscriptionInfo subscriptionInfo) {
        return !subscriptionInfo.isOpportunistic();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$updatePrimarySubListAndGetChangeType$2(SubscriptionInfo subscriptionInfo) {
        return subscriptionInfo.getProfileClass() != 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$updatePrimarySubListAndGetChangeType$3(SubscriptionInfo subscriptionInfo) {
        return Integer.valueOf(subscriptionInfo.getSubscriptionId());
    }

    private void sendDefaultSubConfirmedNotification(int i) {
        Intent intent = new Intent();
        intent.setAction("android.telephony.action.PRIMARY_SUBSCRIPTION_LIST_CHANGED");
        intent.setClassName("com.android.settings", "com.android.settings.sim.SimSelectNotification");
        intent.putExtra("android.telephony.extra.DEFAULT_SUBSCRIPTION_SELECT_TYPE", 5);
        intent.putExtra("android.telephony.extra.SUBSCRIPTION_ID", i);
        this.mContext.sendBroadcast(intent);
    }

    private void sendSubChangeNotificationIfNeeded(int i, boolean z, boolean z2, boolean z3) {
        if (this.mSubscriptionManagerService.isEsimBootStrapProvisioningActivated()) {
            log("esim bootstrap activation in progress, skip notification");
            return;
        }
        int simSelectDialogType = getSimSelectDialogType(i, z, z2, z3);
        log("sendSubChangeNotificationIfNeeded: simSelectDialogType=" + simSelectDialogType);
        SimCombinationWarningParams simCombinationWarningParams = getSimCombinationWarningParams(i);
        if (simSelectDialogType == 0 && simCombinationWarningParams.mWarningType == 0) {
            return;
        }
        log("[sendSubChangeNotificationIfNeeded] showing dialog type " + simSelectDialogType);
        log("[sendSubChangeNotificationIfNeeded] showing sim warning " + simCombinationWarningParams.mWarningType);
        Intent intent = new Intent();
        intent.setAction("android.telephony.action.PRIMARY_SUBSCRIPTION_LIST_CHANGED");
        intent.setClassName("com.android.settings", "com.android.settings.sim.SimSelectNotification");
        intent.addFlags(268435456);
        intent.putExtra("android.telephony.extra.DEFAULT_SUBSCRIPTION_SELECT_TYPE", simSelectDialogType);
        if (simSelectDialogType == 4) {
            intent.putExtra("android.telephony.extra.SUBSCRIPTION_ID", this.mPrimarySubList.get(0));
        }
        intent.putExtra("android.telephony.extra.SIM_COMBINATION_WARNING_TYPE", simCombinationWarningParams.mWarningType);
        if (simCombinationWarningParams.mWarningType == 1) {
            intent.putExtra("android.telephony.extra.SIM_COMBINATION_NAMES", simCombinationWarningParams.mSimNames);
        }
        this.mContext.sendBroadcast(intent);
    }

    private boolean setDefaultForPsimConversionChanged(int i, boolean z, boolean z2, boolean z3) {
        if (!this.mFeatureFlags.supportPsimToEsimConversion()) {
            log("pSIM to eSIM conversion is not supported");
            return false;
        }
        if (this.mSubscriptionManagerService.isEsimBootStrapProvisioningActivated()) {
            log("esim bootstrap activation in progress, skip notification");
            return false;
        }
        int simSelectDialogType = getSimSelectDialogType(i, z, z2, z3);
        SimCombinationWarningParams simCombinationWarningParams = getSimCombinationWarningParams(i);
        log("[setDefaultForPsimConversionChanged]showing dialog type:" + simSelectDialogType);
        if (simSelectDialogType != 0 || simCombinationWarningParams.mWarningType != 0) {
            log("[setDefaultForPsimConversionChanged]Converted pSIM:" + this.mConvertedPsimSubId);
            int convertedPsimSubscriptionId = getConvertedPsimSubscriptionId();
            if (convertedPsimSubscriptionId != -1 && convertedPsimSubscriptionId != this.mConvertedPsimSubId) {
                if (simSelectDialogType == 4) {
                    if (this.mSubscriptionManagerService.getDefaultVoiceSubId() == -1) {
                        this.mNeedSetDefaultVoice = true;
                    }
                    if (this.mSubscriptionManagerService.getDefaultSmsSubId() == -1) {
                        this.mNeedSetDefaultSms = true;
                    }
                    if (this.mSubscriptionManagerService.getDefaultDataSubId() == -1) {
                        this.mNeedSetDefaultData = true;
                    }
                    log("select type all, set preferred SIM :" + this.mPrimarySubList.get(0));
                    this.mSubscriptionManagerService.setDefaultVoiceSubId(this.mPrimarySubList.get(0).intValue());
                    this.mSubscriptionManagerService.setDefaultSmsSubId(this.mPrimarySubList.get(0).intValue());
                    this.mSubscriptionManagerService.setDefaultDataSubId(this.mPrimarySubList.get(0).intValue());
                    return true;
                }
                if (simSelectDialogType == 1) {
                    int intValue = this.mPrimarySubList.get(0).intValue();
                    log("need to set voice:" + this.mNeedSetDefaultVoice + ", sms:" + this.mNeedSetDefaultSms + ", data:" + this.mNeedSetDefaultData);
                    if (this.mNeedSetDefaultVoice) {
                        log("set preferred call, subId:" + intValue);
                        this.mSubscriptionManagerService.setDefaultVoiceSubId(intValue);
                        this.mNeedSetDefaultVoice = false;
                    }
                    if (this.mNeedSetDefaultSms) {
                        log("set preferred sms, subId:" + intValue);
                        this.mSubscriptionManagerService.setDefaultSmsSubId(intValue);
                        this.mNeedSetDefaultSms = false;
                    }
                    if (this.mNeedSetDefaultData) {
                        log("set preferred data, subId:" + intValue);
                        this.mSubscriptionManagerService.setDefaultDataSubId(intValue);
                        this.mNeedSetDefaultData = false;
                    }
                    this.mConvertedPsimSubId = convertedPsimSubscriptionId;
                    log("set converted pSIM subId:" + this.mConvertedPsimSubId);
                    return true;
                }
            }
        }
        return false;
    }

    private int getConvertedPsimSubscriptionId() {
        int i = -1;
        if (this.mFeatureFlags.supportPsimToEsimConversion()) {
            for (SubscriptionInfo subscriptionInfo : this.mSubscriptionManagerService.getAvailableSubscriptionInfoList(this.mContext.getOpPackageName(), this.mContext.getAttributionTag())) {
                if (!subscriptionInfo.isEmbedded() && subscriptionInfo.getTransferStatus() == 2) {
                    i = subscriptionInfo.getSubscriptionId();
                }
            }
        }
        log("getConvertedPsimSubscriptionId: convertedSubId=" + i);
        return i;
    }

    private int getSimSelectDialogType(int i, boolean z, boolean z2, boolean z3) {
        if (Settings.Global.getInt(this.mContext.getContentResolver(), "device_provisioned", 0) == 0) {
            return 0;
        }
        if (this.mPrimarySubList.size() == 1 && i == 2 && (!z || !z3 || !z2)) {
            return 4;
        }
        if (this.mPrimarySubList.size() > 1) {
            return (isUserVisibleChange(i) || (i == 6 && !z)) ? 1 : 0;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public class SimCombinationWarningParams {
        String mSimNames;
        int mWarningType;

        private SimCombinationWarningParams() {
            this.mWarningType = 0;
        }
    }

    private SimCombinationWarningParams getSimCombinationWarningParams(int i) {
        SimCombinationWarningParams simCombinationWarningParams = new SimCombinationWarningParams();
        if (this.mPrimarySubList.size() <= 1 || !isUserVisibleChange(i)) {
            return simCombinationWarningParams;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = this.mPrimarySubList.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            int intValue = it.next().intValue();
            Phone phone = PhoneFactory.getPhone(SubscriptionManager.getPhoneId(intValue));
            if (phone != null && phone.isCdmaSubscriptionAppPresent()) {
                i2++;
                SubscriptionInfoInternal subscriptionInfoInternal = this.mSubscriptionManagerService.getSubscriptionInfoInternal(intValue);
                String displayName = subscriptionInfoInternal != null ? subscriptionInfoInternal.getDisplayName() : null;
                if (TextUtils.isEmpty(displayName)) {
                    displayName = phone.getCarrierName();
                }
                arrayList.add(displayName);
            }
        }
        if (i2 > 1) {
            simCombinationWarningParams.mWarningType = 1;
            simCombinationWarningParams.mSimNames = String.join(" & ", arrayList);
        }
        return simCombinationWarningParams;
    }

    private void disableDataForNonDefaultNonOpportunisticSubscriptions() {
        log("disableDataForNonDefaultNonOpportunisticSubscriptions triggered, return directly");
    }

    private boolean areSubscriptionsInSameGroup(int i, int i2) {
        if (!SubscriptionManager.isUsableSubscriptionId(i) || !SubscriptionManager.isUsableSubscriptionId(i2)) {
            return false;
        }
        if (i == i2) {
            return true;
        }
        SubscriptionInfoInternal subscriptionInfoInternal = this.mSubscriptionManagerService.getSubscriptionInfoInternal(i);
        SubscriptionInfoInternal subscriptionInfoInternal2 = this.mSubscriptionManagerService.getSubscriptionInfoInternal(i2);
        return (subscriptionInfoInternal == null || subscriptionInfoInternal2 == null || TextUtils.isEmpty(subscriptionInfoInternal.getGroupUuid()) || !subscriptionInfoInternal.getGroupUuid().equals(subscriptionInfoInternal2.getGroupUuid())) ? false : true;
    }

    protected void setUserDataEnabledForGroup(int i, boolean z) {
        log("setUserDataEnabledForGroup subId " + i + " enable " + z);
        SubscriptionInfoInternal subscriptionInfoInternal = this.mSubscriptionManagerService.getSubscriptionInfoInternal(i);
        List<SubscriptionInfo> subscriptionsInGroup = (subscriptionInfoInternal == null || subscriptionInfoInternal.getGroupUuid().isEmpty()) ? null : this.mSubscriptionManagerService.getSubscriptionsInGroup(ParcelUuid.fromString(subscriptionInfoInternal.getGroupUuid()), this.mContext.getOpPackageName(), this.mContext.getAttributionTag());
        if (subscriptionsInGroup == null) {
            return;
        }
        for (SubscriptionInfo subscriptionInfo : subscriptionsInGroup) {
            int subscriptionId = subscriptionInfo.getSubscriptionId();
            if (subscriptionInfo.isActive()) {
                Phone phone = PhoneFactory.getPhone(this.mSubscriptionManagerService.getPhoneId(subscriptionId));
                if (phone != null) {
                    phone.getDataSettingsManager().setDataEnabled(0, z, this.mContext.getOpPackageName());
                }
            } else {
                GlobalSettingsHelper.setBoolean(this.mContext, "mobile_data", subscriptionId, z);
            }
        }
    }

    private void setRoamingDataEnabledForGroup(int i, boolean z) {
        List<SubscriptionInfo> subscriptionsInGroup;
        SubscriptionInfoInternal subscriptionInfoInternal = this.mSubscriptionManagerService.getSubscriptionInfoInternal(i);
        if (subscriptionInfoInternal == null || subscriptionInfoInternal.getGroupUuid().isEmpty() || (subscriptionsInGroup = SubscriptionManagerService.getInstance().getSubscriptionsInGroup(ParcelUuid.fromString(subscriptionInfoInternal.getGroupUuid()), this.mContext.getOpPackageName(), this.mContext.getAttributionTag())) == null) {
            return;
        }
        Iterator<SubscriptionInfo> it = subscriptionsInGroup.iterator();
        while (it.hasNext()) {
            GlobalSettingsHelper.setBoolean(this.mContext, "data_roaming", it.next().getSubscriptionId(), z);
        }
    }

    private boolean updateDefaultValue(List<Integer> list, int i, UpdateDefaultAction updateDefaultAction) {
        return updateDefaultValue(list, i, updateDefaultAction, true);
    }

    private boolean updateDefaultValue(List<Integer> list, int i, UpdateDefaultAction updateDefaultAction, boolean z) {
        int i2 = -1;
        if (list.size() > 0) {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int intValue = it.next().intValue();
                log("[updateDefaultValue] Record.id: " + intValue);
                if (areSubscriptionsInSameGroup(intValue, i) || (!z && i == -1)) {
                    log("[updateDefaultValue] updates to subId=" + intValue);
                    i2 = intValue;
                    break;
                }
            }
        }
        if (i != i2) {
            log("[updateDefaultValue: subId] from " + i + " to " + i2);
            updateDefaultAction.update(i2);
        }
        return SubscriptionManager.isValidSubscriptionId(i2);
    }

    private void deactivateGroupedOpportunisticSubscriptionIfNeeded() {
        List<SubscriptionInfo> list = (List) this.mSubscriptionManagerService.getAllSubInfoList(this.mContext.getOpPackageName(), this.mContext.getAttributionTag()).stream().filter(new Predicate() { // from class: com.android.internal.telephony.MultiSimSettingController$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((SubscriptionInfo) obj).isOpportunistic();
            }
        }).collect(Collectors.toList());
        if (ArrayUtils.isEmpty(list)) {
            return;
        }
        for (SubscriptionInfo subscriptionInfo : list) {
            if (subscriptionInfo.isGroupDisabled() && subscriptionInfo.isActive()) {
                log("deactivateGroupedOpportunisticSubscriptionIfNeeded: Deactivating grouped opportunistic subscription " + subscriptionInfo.getSubscriptionId());
                deactivateSubscription(subscriptionInfo);
            }
        }
    }

    private void deactivateSubscription(SubscriptionInfo subscriptionInfo) {
        if (subscriptionInfo.isEmbedded()) {
            log("[deactivateSubscription] eSIM profile " + subscriptionInfo.getSubscriptionId());
            ((EuiccManager) this.mContext.getSystemService("euicc")).switchToSubscription(-1, subscriptionInfo.getPortIndex(), PendingIntent.getService(this.mContext, 0, new Intent(), 67108864));
        }
    }

    private void updateUserPreferences(List<Integer> list, boolean z, boolean z2, boolean z3) {
        if (list.isEmpty() || this.mSubscriptionManagerService.getActiveSubInfoCountMax() == 1) {
            return;
        }
        if (!isRadioAvailableOnAllSubs()) {
            log("Radio is in Invalid state, Ignore Updating User Preference!!!");
            return;
        }
        int defaultDataSubId = this.mSubscriptionManagerService.getDefaultDataSubId();
        log("updateUserPreferences:  dds = " + defaultDataSubId + " voice = " + this.mSubscriptionManagerService.getDefaultVoiceSubId() + " sms = " + this.mSubscriptionManagerService.getDefaultSmsSubId());
        int intValue = list.get(0).intValue();
        if (hasMessaging() && list.size() == 1 && !z3) {
            this.mSubscriptionManagerService.setDefaultSmsSubId(intValue);
        }
        if (hasCalling() && list.size() == 1 && !z2) {
            this.mSubscriptionManagerService.setDefaultVoiceSubId(intValue);
        } else if (!z2) {
            int defaultVoiceSubId = this.mSubscriptionManagerService.getDefaultVoiceSubId();
            int subscriptionId = ((TelephonyManager) this.mContext.getSystemService(TelephonyManager.class)).getSubscriptionId(((TelecomManager) this.mContext.getSystemService(TelecomManager.class)).getUserSelectedOutgoingPhoneAccount());
            log("defalutVoiceSubId = " + defaultVoiceSubId + " currentVoiceSubId = " + subscriptionId);
            if (defaultVoiceSubId != subscriptionId) {
                if (list.contains(Integer.valueOf(subscriptionId))) {
                    this.mSubscriptionManagerService.setDefaultVoiceSubId(subscriptionId);
                } else {
                    this.mSubscriptionManagerService.setDefaultVoiceSubId(defaultVoiceSubId);
                }
            }
        }
        int userPrefDataSubIdFromDB = getUserPrefDataSubIdFromDB();
        log("User pref subId = " + userPrefDataSubIdFromDB + " current dds " + defaultDataSubId + " next active subId " + intValue);
        if (hasData()) {
            if (list.contains(Integer.valueOf(userPrefDataSubIdFromDB)) && SubscriptionManager.isValidSubscriptionId(userPrefDataSubIdFromDB) && defaultDataSubId != userPrefDataSubIdFromDB) {
                if (!this.mContext.getResources().getBoolean(17891968)) {
                    this.mSubscriptionManagerService.setDefaultDataSubId(userPrefDataSubIdFromDB);
                }
            } else if (!z) {
                this.mSubscriptionManagerService.setDefaultDataSubId(intValue);
            }
        }
        log("updateUserPreferences: after dds = " + this.mSubscriptionManagerService.getDefaultDataSubId() + " voice = " + this.mSubscriptionManagerService.getDefaultVoiceSubId() + " sms = " + this.mSubscriptionManagerService.getDefaultSmsSubId());
    }

    private int getUserPrefDataSubIdFromDB() {
        return Settings.Global.getInt(this.mContext.getContentResolver(), "user_preferred_data_sub", -1);
    }

    private boolean isRadioAvailableOnAllSubs() {
        for (int i = 0; i < this.mActiveModemCount; i++) {
            Phone phone = PhoneFactory.getPhone(i);
            if (phone != null && (phone.mCi.getRadioState() == 2 || phone.isShuttingDown())) {
                return false;
            }
        }
        return true;
    }

    private void registerDataSettingsControllerCallbackAsNeeded() {
        Phone[] phones = PhoneFactory.getPhones();
        for (int i = this.mCallbacksCount; i < phones.length; i++) {
            phones[i].getDataSettingsManager().registerCallback(new DataSettingsControllerCallback(phones[i], new MultiSimSettingController$$ExternalSyntheticLambda4(this)));
        }
        this.mCallbacksCount = phones.length;
    }

    private void log(String str) {
        Log.d("MultiSimSettingController", str);
    }

    private void loge(String str) {
        Log.e("MultiSimSettingController", str);
    }
}
