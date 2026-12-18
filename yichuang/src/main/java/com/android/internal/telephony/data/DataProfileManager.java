package com.android.internal.telephony.data;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemProperties;
import android.provider.Telephony;
import android.telephony.AnomalyReporter;
import android.telephony.NetworkRegistrationInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.telephony.data.ApnSetting;
import android.telephony.data.DataProfile;
import android.telephony.data.TrafficDescriptor;
import android.text.TextUtils;
import android.util.ArraySet;
import android.util.LruCache;
import com.android.internal.telephony.AndroidUtilIndentingPrintWriter;
import com.android.internal.telephony.CommandsInterface;
import com.android.internal.telephony.LocalLog;
import com.android.internal.telephony.OplusTelephonyFactory;
import com.android.internal.telephony.Phone;
import com.android.internal.telephony.PhoneConfigurationManager;
import com.android.internal.telephony.data.DataConfigManager;
import com.android.internal.telephony.data.DataNetworkController;
import com.android.internal.telephony.data.DataProfileManager;
import com.android.internal.telephony.flags.FeatureFlags;
import com.android.telephony.Rlog;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToLongFunction;
import java.util.stream.Collectors;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class DataProfileManager extends Handler {

    @NonNull
    private final List<DataProfile> mAllDataProfiles;

    @NonNull
    private final DataConfigManager mDataConfigManager;

    @NonNull
    private final DataNetworkController mDataNetworkController;

    @NonNull
    private final Set<DataProfileManagerCallback> mDataProfileManagerCallbacks;
    private DataProfileManagerWrapper mDpmWrapper;

    @NonNull
    private final FeatureFlags mFeatureFlags;

    @Nullable
    private DataProfile mInitialAttachDataProfile;

    @NonNull
    private final LruCache<Integer, DataProfile> mLastInternetDataProfiles;
    private final LocalLog mLocalLog;
    private final String mLogTag;
    private final Phone mPhone;

    @Nullable
    private DataProfile mPreferredDataProfile;
    private int mPreferredDataProfileSetId;
    private int mSimState;

    @NonNull
    private final DataServiceManager mWwanDataServiceManager;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public static abstract class DataProfileManagerCallback extends DataCallback {
        public abstract void onDataProfilesChanged();

        public DataProfileManagerCallback(@NonNull Executor executor) {
            super(executor);
        }
    }

    public DataProfileManager(@NonNull Phone phone, @NonNull DataNetworkController dataNetworkController, @NonNull DataServiceManager dataServiceManager, @NonNull Looper looper, @NonNull FeatureFlags featureFlags, @NonNull DataProfileManagerCallback dataProfileManagerCallback) {
        super(looper);
        this.mLocalLog = new LocalLog(128);
        this.mAllDataProfiles = new ArrayList();
        this.mInitialAttachDataProfile = null;
        this.mPreferredDataProfile = null;
        this.mLastInternetDataProfiles = new LruCache<>(256);
        this.mPreferredDataProfileSetId = 0;
        ArraySet arraySet = new ArraySet();
        this.mDataProfileManagerCallbacks = arraySet;
        this.mSimState = 0;
        this.mDpmWrapper = new DataProfileManagerWrapper();
        this.mPhone = phone;
        this.mLogTag = "DPM-" + phone.getPhoneId();
        this.mFeatureFlags = featureFlags;
        this.mDataNetworkController = dataNetworkController;
        this.mWwanDataServiceManager = dataServiceManager;
        this.mDataConfigManager = dataNetworkController.getDataConfigManager();
        arraySet.add(dataProfileManagerCallback);
        registerAllEvents();
        ((IOplusDataProfileManager) OplusTelephonyFactory.getFeatureFromCache(phone.getPhoneId(), IOplusDataProfileManager.DEFAULT)).registerEvents(looper);
    }

    private void registerAllEvents() {
        this.mDataNetworkController.registerDataNetworkControllerCallback(new DataNetworkController.DataNetworkControllerCallback(new Executor() { // from class: com.android.internal.telephony.data.DataProfileManager$$ExternalSyntheticLambda23
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                DataProfileManager.this.post(runnable);
            }
        }) { // from class: com.android.internal.telephony.data.DataProfileManager.1
            @Override // com.android.internal.telephony.data.DataNetworkController.DataNetworkControllerCallback
            public void onConnectedInternetDataNetworksChanged(@NonNull Set<DataNetwork> set) {
                if (set.isEmpty()) {
                    return;
                }
                DataProfileManager.this.onInternetDataNetworkConnected(set);
            }

            @Override // com.android.internal.telephony.data.DataNetworkController.DataNetworkControllerCallback
            public void onSimStateChanged(int i) {
                DataProfileManager.this.mSimState = i;
            }
        });
        this.mDataConfigManager.registerCallback(new DataConfigManager.DataConfigManagerCallback(new Executor() { // from class: com.android.internal.telephony.data.DataProfileManager$$ExternalSyntheticLambda23
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                DataProfileManager.this.post(runnable);
            }
        }) { // from class: com.android.internal.telephony.data.DataProfileManager.2
            @Override // com.android.internal.telephony.data.DataConfigManager.DataConfigManagerCallback
            public void onCarrierConfigChanged() {
                DataProfileManager.this.onCarrierConfigUpdated();
            }
        });
        this.mPhone.getContext().getContentResolver().registerContentObserver(Telephony.Carriers.CONTENT_URI, true, new ContentObserver(this) { // from class: com.android.internal.telephony.data.DataProfileManager.3
            @Override // android.database.ContentObserver
            public void onChange(boolean z) {
                super.onChange(z);
                DataProfileManager.this.sendEmptyMessage(2);
            }
        });
        this.mPhone.mCi.registerForIccRefresh(this, 3, null);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        if (i == 2) {
            log("Update data profiles due to APN db updated.");
            updateDataProfiles(false);
        } else if (i == 3) {
            log("Update data profiles due to SIM refresh.");
            updateDataProfiles(!this.mDataConfigManager.allowClearInitialAttachDataProfile());
        } else {
            loge("Unexpected event " + message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onCarrierConfigUpdated() {
        log("Update data profiles due to carrier config updated.");
        updateDataProfiles(!this.mDataConfigManager.allowClearInitialAttachDataProfile());
    }

    @Nullable
    private DataProfile getEnterpriseDataProfile() {
        Cursor query = this.mPhone.getContext().getContentResolver().query(Telephony.Carriers.DPC_URI, null, null, null, null);
        if (query == null) {
            loge("Cannot access APN database through telephony provider.");
            return null;
        }
        DataProfile dataProfile = null;
        while (query.moveToNext()) {
            ApnSetting makeApnSetting = ApnSetting.makeApnSetting(query);
            if (makeApnSetting != null) {
                dataProfile = new DataProfile.Builder().setApnSetting(makeApnSetting).setTrafficDescriptor(new TrafficDescriptor(makeApnSetting.getApnName(), null)).setPreferred(false).build();
                if (dataProfile.canSatisfy(29)) {
                    break;
                }
            }
        }
        query.close();
        return dataProfile;
    }

    protected void updateDataProfiles(boolean z) {
        DataProfile enterpriseDataProfile;
        IOplusDataProfileManager iOplusDataProfileManager;
        IOplusDataProfileManager iOplusDataProfileManager2;
        ArrayList<ApnSetting> arrayList = new ArrayList<>();
        ArrayList arrayList2 = new ArrayList();
        boolean z2 = false;
        if (this.mDataConfigManager.isConfigCarrierSpecific()) {
            Cursor query = this.mPhone.getContext().getContentResolver().query(Uri.withAppendedPath(Telephony.Carriers.SIM_APN_URI, "filtered/subId/" + this.mPhone.getSubId()), null, null, null, "_id");
            if (query == null) {
                loge("Cannot access APN database through telephony provider.");
                return;
            }
            boolean z3 = false;
            while (query.moveToNext()) {
                ApnSetting makeApnSetting = ApnSetting.makeApnSetting(query);
                if (makeApnSetting != null) {
                    arrayList.add(makeApnSetting);
                    z3 |= makeApnSetting.canHandleType(17);
                    if (this.mDataConfigManager.isApnConfigAnomalyReportEnabled() && makeApnSetting.getEditedStatus() == 0) {
                        checkApnSetting(makeApnSetting);
                    }
                }
            }
            query.close();
            if (!arrayList.isEmpty() && (iOplusDataProfileManager2 = (IOplusDataProfileManager) OplusTelephonyFactory.getFeatureFromCache(this.mPhone.getPhoneId(), IOplusDataProfileManager.DEFAULT)) != null) {
                iOplusDataProfileManager2.filterApnSettingsWithRadioCapability(arrayList);
            }
            Iterator<ApnSetting> it = arrayList.iterator();
            while (it.hasNext()) {
                ApnSetting next = it.next();
                DataProfile build = new DataProfile.Builder().setApnSetting(next).setTrafficDescriptor(new TrafficDescriptor(next.getApnName(), null)).setPreferred(false).build();
                arrayList2.add(build);
                log("Added " + build);
            }
            if (!z3 && !arrayList2.isEmpty() && this.mDataConfigManager.isApnConfigAnomalyReportEnabled()) {
                reportAnomaly("Carrier doesn't support internet.", "9af73e18-b523-4dc5-adab-363eb6613305");
            }
        }
        if (!Build.isQcomPlatform() && (iOplusDataProfileManager = (IOplusDataProfileManager) OplusTelephonyFactory.getFeatureFromCache(this.mPhone.getPhoneId(), IOplusDataProfileManager.DEFAULT)) != null && iOplusDataProfileManager.isInstancePrepared()) {
            log("isMtkPlatform clear all and create oplusDPM profiles");
            arrayList2.clear();
            iOplusDataProfileManager.oplusUpdateDataProfiles(arrayList2);
            if (arrayList2.isEmpty() && !SubscriptionManager.isValidSubscriptionId(this.mPhone.getSubId())) {
                log("mtk device can't load any dataprofiles since sim not ready , return");
                return;
            }
        }
        if (TelephonyManager.getSimStateForSlotIndex(this.mPhone.getPhoneId()) == 10 && arrayList2.stream().filter(new Predicate() { // from class: com.android.internal.telephony.data.DataProfileManager$$ExternalSyntheticLambda15
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean canSatisfy;
                canSatisfy = ((DataProfile) obj).canSatisfy(4);
                return canSatisfy;
            }
        }).findFirst().orElse(null) == null) {
            arrayList2.add(new DataProfile.Builder().setApnSetting(buildDefaultApnSetting("DEFAULT IMS", "ims", 64)).setTrafficDescriptor(new TrafficDescriptor("ims", null)).build());
            log("Added default IMS data profile.");
        }
        if (arrayList2.stream().filter(new Predicate() { // from class: com.android.internal.telephony.data.DataProfileManager$$ExternalSyntheticLambda16
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean canSatisfy;
                canSatisfy = ((DataProfile) obj).canSatisfy(29);
                return canSatisfy;
            }
        }).findFirst().orElse(null) == null && (enterpriseDataProfile = getEnterpriseDataProfile()) != null) {
            arrayList2.add(enterpriseDataProfile);
            log("Added enterprise profile " + enterpriseDataProfile);
        }
        if (arrayList2.stream().filter(new Predicate() { // from class: com.android.internal.telephony.data.DataProfileManager$$ExternalSyntheticLambda17
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean canSatisfy;
                canSatisfy = ((DataProfile) obj).canSatisfy(10);
                return canSatisfy;
            }
        }).findFirst().orElse(null) == null) {
            if (isMtkImsDataSupport()) {
                arrayList2.add(new DataProfile.Builder().setApnSetting(buildMTKDefaultApnSetting("DEFAULT EIMS", PhoneConfigurationManager.SSSS, 512)).setTrafficDescriptor(new TrafficDescriptor(PhoneConfigurationManager.SSSS, null)).build());
                log("Added default MTK EIMS data profile.");
            } else {
                arrayList2.add(new DataProfile.Builder().setApnSetting(buildDefaultApnSetting("DEFAULT EIMS", "sos", 512)).setTrafficDescriptor(new TrafficDescriptor("sos", null)).build());
                log("Added default EIMS data profile.");
            }
        }
        dedupeDataProfiles(arrayList2);
        if (this.mDataConfigManager.isApnConfigAnomalyReportEnabled()) {
            checkDataProfiles(arrayList2);
        }
        log("Found " + arrayList2.size() + " data profiles. profiles = " + arrayList2);
        boolean z4 = true;
        if (this.mAllDataProfiles.size() != arrayList2.size() || !this.mAllDataProfiles.containsAll(arrayList2)) {
            log("Data profiles changed.");
            this.mAllDataProfiles.clear();
            this.mAllDataProfiles.addAll(arrayList2);
            z2 = true;
        }
        boolean updatePreferredDataProfile = updatePreferredDataProfile() | z2;
        int preferredDataProfileSetId = getPreferredDataProfileSetId();
        if (preferredDataProfileSetId != this.mPreferredDataProfileSetId) {
            logl("Changed preferred data profile set id to " + preferredDataProfileSetId);
            this.mPreferredDataProfileSetId = preferredDataProfileSetId;
        } else {
            z4 = updatePreferredDataProfile;
        }
        updateDataProfilesAtModem();
        updateInitialAttachDataProfileAtModem(z);
        if (z4) {
            this.mDataProfileManagerCallbacks.forEach(new Consumer() { // from class: com.android.internal.telephony.data.DataProfileManager$$ExternalSyntheticLambda18
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    DataProfileManager.lambda$updateDataProfiles$3((DataProfileManager.DataProfileManagerCallback) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateDataProfiles$3(final DataProfileManagerCallback dataProfileManagerCallback) {
        Objects.requireNonNull(dataProfileManagerCallback);
        dataProfileManagerCallback.invokeFromExecutor(new Runnable() { // from class: com.android.internal.telephony.data.DataProfileManager$$ExternalSyntheticLambda30
            @Override // java.lang.Runnable
            public final void run() {
                DataProfileManager.DataProfileManagerCallback.this.onDataProfilesChanged();
            }
        });
    }

    private int getPreferredDataProfileSetId() {
        Cursor query = this.mPhone.getContext().getContentResolver().query(Uri.withAppendedPath(Telephony.Carriers.PREFERRED_APN_SET_URI, String.valueOf(this.mPhone.getSubId())), new String[]{"apn_set_id"}, null, null, null);
        int i = 0;
        if (query == null) {
            log("getPreferredDataProfileSetId: cursor is null");
            return 0;
        }
        if (query.getCount() < 1) {
            loge("getPreferredDataProfileSetId: no APNs found");
        } else {
            query.moveToFirst();
            i = query.getInt(query.getColumnIndexOrThrow("apn_set_id"));
        }
        query.close();
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onInternetDataNetworkConnected(@NonNull Set<DataNetwork> set) {
        DataProfile dataProfile = null;
        if (this.mFeatureFlags.refinePreferredDataProfileSelection()) {
            dataProfile = (DataProfile) set.stream().filter(new Predicate() { // from class: com.android.internal.telephony.data.DataProfileManager$$ExternalSyntheticLambda25
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    boolean lambda$onInternetDataNetworkConnected$4;
                    lambda$onInternetDataNetworkConnected$4 = DataProfileManager.this.lambda$onInternetDataNetworkConnected$4((DataNetwork) obj);
                    return lambda$onInternetDataNetworkConnected$4;
                }
            }).map(new Function() { // from class: com.android.internal.telephony.data.DataProfileManager$$ExternalSyntheticLambda26
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ((DataNetwork) obj).getDataProfile();
                }
            }).min(Comparator.comparingLong(new ToLongFunction() { // from class: com.android.internal.telephony.data.DataProfileManager$$ExternalSyntheticLambda27
                @Override // java.util.function.ToLongFunction
                public final long applyAsLong(Object obj) {
                    return ((DataProfile) obj).getLastSetupTimestamp();
                }
            })).orElse(null);
        } else if (set.size() == 1) {
            dataProfile = set.stream().findFirst().get().getDataProfile();
        } else if (set.size() > 1) {
            dataProfile = (DataProfile) set.stream().filter(new Predicate() { // from class: com.android.internal.telephony.data.DataProfileManager$$ExternalSyntheticLambda28
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    boolean lambda$onInternetDataNetworkConnected$5;
                    lambda$onInternetDataNetworkConnected$5 = DataProfileManager.this.lambda$onInternetDataNetworkConnected$5((DataNetwork) obj);
                    return lambda$onInternetDataNetworkConnected$5;
                }
            }).map(new Function() { // from class: com.android.internal.telephony.data.DataProfileManager$$ExternalSyntheticLambda26
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ((DataNetwork) obj).getDataProfile();
                }
            }).min(Comparator.comparingLong(new ToLongFunction() { // from class: com.android.internal.telephony.data.DataProfileManager$$ExternalSyntheticLambda27
                @Override // java.util.function.ToLongFunction
                public final long applyAsLong(Object obj) {
                    return ((DataProfile) obj).getLastSetupTimestamp();
                }
            })).orElse(null);
        }
        if (dataProfile != null) {
            this.mLastInternetDataProfiles.put(Integer.valueOf(this.mPhone.getSubId()), dataProfile);
        }
        if (dataProfile == null || dataProfile.equals(this.mPreferredDataProfile)) {
            return;
        }
        logv("onInternetDataNetworkConnected: defaultProfile=" + dataProfile + " previous preferredDataProfile=" + this.mPreferredDataProfile + " internetNetworks=" + set);
        setPreferredDataProfile(dataProfile);
        updateDataProfiles(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onInternetDataNetworkConnected$4(DataNetwork dataNetwork) {
        return this.mPreferredDataProfile == null || canPreferredDataProfileSatisfy(dataNetwork.getAttachedNetworkRequestList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onInternetDataNetworkConnected$5(DataNetwork dataNetwork) {
        return this.mPreferredDataProfile == null || canPreferredDataProfileSatisfy(dataNetwork.getAttachedNetworkRequestList());
    }

    @Nullable
    private DataProfile getPreferredDataProfileFromDb() {
        Cursor query = this.mPhone.getContext().getContentResolver().query(Uri.withAppendedPath(Telephony.Carriers.PREFERRED_APN_URI, String.valueOf(this.mPhone.getSubId())), null, null, null, "name ASC");
        DataProfile dataProfile = null;
        if (query != null) {
            if (query.getCount() > 0) {
                query.moveToFirst();
                final int i = query.getInt(query.getColumnIndexOrThrow("_id"));
                dataProfile = this.mAllDataProfiles.stream().filter(new Predicate() { // from class: com.android.internal.telephony.data.DataProfileManager$$ExternalSyntheticLambda29
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        boolean lambda$getPreferredDataProfileFromDb$6;
                        lambda$getPreferredDataProfileFromDb$6 = DataProfileManager.lambda$getPreferredDataProfileFromDb$6(i, (DataProfile) obj);
                        return lambda$getPreferredDataProfileFromDb$6;
                    }
                }).findFirst().orElse(null);
            }
            query.close();
        }
        log("getPreferredDataProfileFromDb: " + dataProfile);
        return dataProfile;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getPreferredDataProfileFromDb$6(int i, DataProfile dataProfile) {
        return dataProfile.getApnSetting() != null && dataProfile.getApnSetting().getId() == i;
    }

    @Nullable
    private DataProfile getPreferredDataProfileFromConfig() {
        final String defaultPreferredApn = this.mDataConfigManager.getDefaultPreferredApn();
        if (TextUtils.isEmpty(defaultPreferredApn)) {
            return null;
        }
        return this.mAllDataProfiles.stream().filter(new Predicate() { // from class: com.android.internal.telephony.data.DataProfileManager$$ExternalSyntheticLambda24
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$getPreferredDataProfileFromConfig$7;
                lambda$getPreferredDataProfileFromConfig$7 = DataProfileManager.lambda$getPreferredDataProfileFromConfig$7(defaultPreferredApn, (DataProfile) obj);
                return lambda$getPreferredDataProfileFromConfig$7;
            }
        }).findFirst().orElse(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getPreferredDataProfileFromConfig$7(String str, DataProfile dataProfile) {
        return dataProfile.getApnSetting() != null && str.equals(dataProfile.getApnSetting().getApnName());
    }

    private void setPreferredDataProfile(@Nullable DataProfile dataProfile) {
        logl("setPreferredDataProfile: " + dataProfile);
        Uri withAppendedPath = Uri.withAppendedPath(Telephony.Carriers.PREFERRED_APN_URI, Long.toString((long) this.mPhone.getSubId()));
        ContentResolver contentResolver = this.mPhone.getContext().getContentResolver();
        contentResolver.delete(withAppendedPath, null, null);
        if (dataProfile == null || dataProfile.getApnSetting() == null) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("apn_id", Integer.valueOf(dataProfile.getApnSetting().getId()));
        contentResolver.insert(withAppendedPath, contentValues);
    }

    private boolean updatePreferredDataProfile() {
        IOplusDataProfileManager iOplusDataProfileManager = (IOplusDataProfileManager) OplusTelephonyFactory.getFeatureFromCache(this.mPhone.getPhoneId(), IOplusDataProfileManager.DEFAULT);
        final int subId = this.mPhone.getSubId();
        DataProfile dataProfile = null;
        if (SubscriptionManager.isValidSubscriptionId(subId)) {
            DataProfile preferredDataProfileFromDb = getPreferredDataProfileFromDb();
            if (preferredDataProfileFromDb == null) {
                preferredDataProfileFromDb = getPreferredDataProfileFromConfig();
                if (preferredDataProfileFromDb != null) {
                    setPreferredDataProfile(preferredDataProfileFromDb);
                } else if (!iOplusDataProfileManager.softFreeOperatorCheck()) {
                    dataProfile = this.mAllDataProfiles.stream().filter(new Predicate() { // from class: com.android.internal.telephony.data.DataProfileManager$$ExternalSyntheticLambda22
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            boolean lambda$updatePreferredDataProfile$8;
                            lambda$updatePreferredDataProfile$8 = DataProfileManager.this.lambda$updatePreferredDataProfile$8(subId, (DataProfile) obj);
                            return lambda$updatePreferredDataProfile$8;
                        }
                    }).findFirst().orElse(null);
                    if (dataProfile != null) {
                        log("updatePreferredDataProfile: preferredDB is empty and no carrier default configured, setting preferred to be prev internet DP.");
                        setPreferredDataProfile(dataProfile);
                    }
                }
            }
            dataProfile = preferredDataProfileFromDb;
        }
        for (DataProfile dataProfile2 : this.mAllDataProfiles) {
            dataProfile2.setPreferred(dataProfile2.equals(dataProfile));
        }
        if (Objects.equals(this.mPreferredDataProfile, dataProfile)) {
            return false;
        }
        this.mPreferredDataProfile = dataProfile;
        logl("Changed preferred data profile to " + this.mPreferredDataProfile);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$updatePreferredDataProfile$8(int i, DataProfile dataProfile) {
        return lambda$isDataProfileCompatible$19(dataProfile, this.mLastInternetDataProfiles.get(Integer.valueOf(i)));
    }

    protected void updateInitialAttachDataProfileAtModem(boolean z) {
        IOplusDataProfileManager iOplusDataProfileManager = (IOplusDataProfileManager) OplusTelephonyFactory.getFeatureFromCache(this.mPhone.getPhoneId(), IOplusDataProfileManager.DEFAULT);
        if (this.mPreferredDataProfile == null && iOplusDataProfileManager.needToManualSelectApnForOperator(iOplusDataProfileManager.oplusGetOperatorNumeric())) {
            log("updateInitialAttachDataProfileAtModem fail, Japanese MVNO sim need to manual select APN on UI for operater");
            return;
        }
        List<DataProfile> list = this.mAllDataProfiles.stream().sorted(Comparator.comparing(new Function() { // from class: com.android.internal.telephony.data.DataProfileManager$$ExternalSyntheticLambda0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                Boolean lambda$updateInitialAttachDataProfileAtModem$9;
                lambda$updateInitialAttachDataProfileAtModem$9 = DataProfileManager.this.lambda$updateInitialAttachDataProfileAtModem$9((DataProfile) obj);
                return lambda$updateInitialAttachDataProfileAtModem$9;
            }
        })).toList();
        Iterator<Integer> it = this.mDataConfigManager.getAllowedInitialAttachApnTypes().iterator();
        DataProfile dataProfile = null;
        while (it.hasNext()) {
            final int intValue = it.next().intValue();
            dataProfile = list.stream().filter(new Predicate() { // from class: com.android.internal.telephony.data.DataProfileManager$$ExternalSyntheticLambda1
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    boolean lambda$updateInitialAttachDataProfileAtModem$10;
                    lambda$updateInitialAttachDataProfileAtModem$10 = DataProfileManager.lambda$updateInitialAttachDataProfileAtModem$10(intValue, (DataProfile) obj);
                    return lambda$updateInitialAttachDataProfileAtModem$10;
                }
            }).findFirst().orElse(null);
            if (dataProfile != null) {
                break;
            }
        }
        DataProfile needSetPreferredApnAsInitApn = iOplusDataProfileManager.needSetPreferredApnAsInitApn(dataProfile, this.mPreferredDataProfile);
        if (Build.isMtkPlatform()) {
            this.mInitialAttachDataProfile = needSetPreferredApnAsInitApn;
            logl("Initial attach data profile updated as " + this.mInitialAttachDataProfile);
            if (this.mInitialAttachDataProfile != null || this.mDataConfigManager.allowClearInitialAttachDataProfile()) {
                log("updateInitialAttachDataProfileAtModem: invoke RIL interface directly.");
                this.mPhone.mCi.setInitialAttachApn(this.mInitialAttachDataProfile, null);
                return;
            }
            return;
        }
        if (z || !Objects.equals(this.mInitialAttachDataProfile, needSetPreferredApnAsInitApn)) {
            this.mInitialAttachDataProfile = needSetPreferredApnAsInitApn;
            logl("Initial attach data profile updated as " + this.mInitialAttachDataProfile + " or forceUpdateIa= " + z);
            if (this.mInitialAttachDataProfile != null || this.mDataConfigManager.allowClearInitialAttachDataProfile()) {
                this.mWwanDataServiceManager.setInitialAttachApn(this.mInitialAttachDataProfile, this.mPhone.getServiceState().getDataRoamingFromRegistration(), null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$updateInitialAttachDataProfileAtModem$9(DataProfile dataProfile) {
        return Boolean.valueOf(!dataProfile.equals(this.mPreferredDataProfile));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$updateInitialAttachDataProfileAtModem$10(int i, DataProfile dataProfile) {
        return dataProfile.canSatisfy(DataUtils.apnTypeToNetworkCapability(i));
    }

    private void updateDataProfilesAtModem() {
        log("updateDataProfilesAtModem: set " + this.mAllDataProfiles.size() + " data profiles.");
        IOplusDataProfileManager iOplusDataProfileManager = (IOplusDataProfileManager) OplusTelephonyFactory.getFeatureFromCache(this.mPhone.getPhoneId(), IOplusDataProfileManager.DEFAULT);
        iOplusDataProfileManager.needSortPreferedAsFirstToModem(this.mAllDataProfiles, this.mPreferredDataProfile);
        if (iOplusDataProfileManager.isUseDataService()) {
            this.mWwanDataServiceManager.setDataProfile(this.mAllDataProfiles, this.mPhone.getServiceState().getDataRoamingFromRegistration(), null);
            return;
        }
        log("updateDataProfilesAtModem: invoke RIL interface directly.");
        CommandsInterface commandsInterface = this.mPhone.mCi;
        List<DataProfile> list = this.mAllDataProfiles;
        commandsInterface.setDataProfile((DataProfile[]) list.toArray(new DataProfile[list.size()]), null);
    }

    @NonNull
    private ApnSetting buildDefaultApnSetting(@NonNull String str, @NonNull String str2, int i) {
        return new ApnSetting.Builder().setEntryName(str).setProtocol(2).setRoamingProtocol(2).setApnName(str2).setApnTypeBitmask(i).setCarrierEnabled(true).setApnSetId(-1).build();
    }

    @NonNull
    protected ApnSetting buildMTKDefaultApnSetting(@NonNull String str, @NonNull String str2, int i) {
        return new ApnSetting.Builder().setEntryName(str).setProtocol(2).setRoamingProtocol(2).setApnName(str2).setApnTypeBitmask(i).setCarrierEnabled(true).setApnSetId(-1).buildWithoutCheck();
    }

    @Nullable
    public DataProfile getDataProfileForNetworkRequest(@NonNull TelephonyNetworkRequest telephonyNetworkRequest, int i, boolean z, boolean z2, boolean z3) {
        TrafficDescriptor.OsAppId osAppId;
        IOplusDataProfileManager iOplusDataProfileManager = (IOplusDataProfileManager) OplusTelephonyFactory.getFeatureFromCache(this.mPhone.getPhoneId(), IOplusDataProfileManager.DEFAULT);
        if (iOplusDataProfileManager != null && iOplusDataProfileManager.getSliceApnType(telephonyNetworkRequest, 0) != 0) {
            return iOplusDataProfileManager.getDataProfileForSliceNetworkRequest(telephonyNetworkRequest, i);
        }
        ApnSetting apnSettingForNetworkRequest = telephonyNetworkRequest.hasAttribute(1) ? getApnSettingForNetworkRequest(telephonyNetworkRequest, i, z, z2, z3) : null;
        TrafficDescriptor.Builder builder = new TrafficDescriptor.Builder();
        if (telephonyNetworkRequest.hasAttribute(2) && apnSettingForNetworkRequest != null) {
            builder.setDataNetworkName(apnSettingForNetworkRequest.getApnName());
        }
        if (telephonyNetworkRequest.hasAttribute(4) && (osAppId = telephonyNetworkRequest.getOsAppId()) != null) {
            builder.setOsAppId(osAppId.getBytes());
        }
        try {
            TrafficDescriptor build = builder.build();
            for (DataProfile dataProfile : this.mAllDataProfiles) {
                if (Objects.equals(apnSettingForNetworkRequest, dataProfile.getApnSetting()) && build.equals(dataProfile.getTrafficDescriptor())) {
                    return dataProfile;
                }
            }
            DataProfile.Builder builder2 = new DataProfile.Builder();
            if (apnSettingForNetworkRequest != null) {
                builder2.setApnSetting(apnSettingForNetworkRequest);
            }
            builder2.setTrafficDescriptor(build);
            DataProfile build2 = builder2.build();
            log("Added a new data profile " + build2 + " for " + telephonyNetworkRequest);
            this.mAllDataProfiles.add(build2);
            return build2;
        } catch (IllegalArgumentException unused) {
            log("Unable to find a data profile for " + telephonyNetworkRequest);
            return null;
        }
    }

    @Nullable
    private ApnSetting getApnSettingForNetworkRequest(@NonNull final TelephonyNetworkRequest telephonyNetworkRequest, final int i, final boolean z, final boolean z2, final boolean z3) {
        if (!telephonyNetworkRequest.hasAttribute(1)) {
            loge("Network request does not have APN setting attribute.");
            return null;
        }
        IOplusDataProfileManager iOplusDataProfileManager = (IOplusDataProfileManager) OplusTelephonyFactory.getFeatureFromCache(this.mPhone.getPhoneId(), IOplusDataProfileManager.DEFAULT);
        if (!iOplusDataProfileManager.isMmsOverWifiSpecialApnNeed(this.mPhone, telephonyNetworkRequest, i) && !z2) {
            if (this.mFeatureFlags.carrierEnabledSatelliteFlag()) {
                DataProfile dataProfile = this.mPreferredDataProfile;
                if (dataProfile != null && telephonyNetworkRequest.canBeSatisfiedBy(dataProfile) && this.mPreferredDataProfile.getApnSetting() != null && this.mPreferredDataProfile.getApnSetting().canSupportNetworkType(i) && ((z && this.mPreferredDataProfile.getApnSetting().isForInfrastructure(2)) || (!z && this.mPreferredDataProfile.getApnSetting().isForInfrastructure(1)))) {
                    if (z3 || !this.mPreferredDataProfile.getApnSetting().getPermanentFailed()) {
                        return this.mPreferredDataProfile.getApnSetting();
                    }
                    log("The preferred data profile is permanently failed. Only condition based retry can happen.");
                    return null;
                }
            } else {
                DataProfile dataProfile2 = this.mPreferredDataProfile;
                if (dataProfile2 != null && telephonyNetworkRequest.canBeSatisfiedBy(dataProfile2) && this.mPreferredDataProfile.getApnSetting() != null && this.mPreferredDataProfile.getApnSetting().canSupportNetworkType(i)) {
                    if (z3 || !this.mPreferredDataProfile.getApnSetting().getPermanentFailed()) {
                        return this.mPreferredDataProfile.getApnSetting();
                    }
                    log("The preferred data profile is permanently failed. Only condition based retry can happen.");
                    return null;
                }
            }
        }
        List<DataProfile> list = (List) this.mAllDataProfiles.stream().filter(new Predicate() { // from class: com.android.internal.telephony.data.DataProfileManager$$ExternalSyntheticLambda6
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return TelephonyNetworkRequest.this.canBeSatisfiedBy((DataProfile) obj);
            }
        }).sorted(Comparator.comparing(new Function() { // from class: com.android.internal.telephony.data.DataProfileManager$$ExternalSyntheticLambda7
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Long.valueOf(((DataProfile) obj).getLastSetupTimestamp());
            }
        })).collect(Collectors.toList());
        for (DataProfile dataProfile3 : list) {
            logv("Satisfied profile: " + dataProfile3 + ", last setup=" + DataUtils.elapsedTimeToString(dataProfile3.getLastSetupTimestamp()));
        }
        if (list.isEmpty()) {
            log("Can't find any data profile that can satisfy " + telephonyNetworkRequest);
            return null;
        }
        if (isMtkImsDataSupport()) {
            int preferredTransportByNetworkCapability = this.mPhone.getAccessNetworksManager().getPreferredTransportByNetworkCapability(telephonyNetworkRequest.getApnTypeNetworkCapability());
            if (preferredTransportByNetworkCapability == 1) {
                list = (List) list.stream().filter(new Predicate() { // from class: com.android.internal.telephony.data.DataProfileManager$$ExternalSyntheticLambda8
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        boolean lambda$getApnSettingForNetworkRequest$11;
                        lambda$getApnSettingForNetworkRequest$11 = DataProfileManager.lambda$getApnSettingForNetworkRequest$11(i, (DataProfile) obj);
                        return lambda$getApnSettingForNetworkRequest$11;
                    }
                }).collect(Collectors.toList());
            } else if (preferredTransportByNetworkCapability == 2) {
                list = (List) list.stream().filter(new Predicate() { // from class: com.android.internal.telephony.data.DataProfileManager$$ExternalSyntheticLambda9
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        boolean lambda$getApnSettingForNetworkRequest$12;
                        lambda$getApnSettingForNetworkRequest$12 = DataProfileManager.lambda$getApnSettingForNetworkRequest$12(i, (DataProfile) obj);
                        return lambda$getApnSettingForNetworkRequest$12;
                    }
                }).collect(Collectors.toList());
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                log("The final available profile: " + ((DataProfile) it.next()));
            }
        }
        List list2 = (List) list.stream().filter(new Predicate() { // from class: com.android.internal.telephony.data.DataProfileManager$$ExternalSyntheticLambda10
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$getApnSettingForNetworkRequest$13;
                lambda$getApnSettingForNetworkRequest$13 = DataProfileManager.this.lambda$getApnSettingForNetworkRequest$13(i, z2, z, (DataProfile) obj);
                return lambda$getApnSettingForNetworkRequest$13;
            }
        }).collect(Collectors.toList());
        if (list2.isEmpty()) {
            log("Can't find any data profile for network type " + TelephonyManager.getNetworkTypeName(i) + (!this.mFeatureFlags.carrierEnabledSatelliteFlag() ? PhoneConfigurationManager.SSSS : " and infrastructure for " + NetworkRegistrationInfo.isNonTerrestrialNetworkToString(z)));
            return null;
        }
        List list3 = (List) list2.stream().filter(new Predicate() { // from class: com.android.internal.telephony.data.DataProfileManager$$ExternalSyntheticLambda11
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$getApnSettingForNetworkRequest$14;
                lambda$getApnSettingForNetworkRequest$14 = DataProfileManager.this.lambda$getApnSettingForNetworkRequest$14((DataProfile) obj);
                return lambda$getApnSettingForNetworkRequest$14;
            }
        }).collect(Collectors.toList());
        if (list3.isEmpty()) {
            log("Can't find any data profile has APN set id matched. mPreferredDataProfileSetId=" + this.mPreferredDataProfileSetId);
            return null;
        }
        List<DataProfile> list4 = (List) list3.stream().filter(new Predicate() { // from class: com.android.internal.telephony.data.DataProfileManager$$ExternalSyntheticLambda12
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$getApnSettingForNetworkRequest$15;
                lambda$getApnSettingForNetworkRequest$15 = DataProfileManager.lambda$getApnSettingForNetworkRequest$15(z3, (DataProfile) obj);
                return lambda$getApnSettingForNetworkRequest$15;
            }
        }).collect(Collectors.toList());
        if (list4.isEmpty()) {
            log("The suitable data profiles are all in permanent failed state.");
            return null;
        }
        if (z2) {
            log("Found esim bootstrap provisioning data profile for network request: " + list4.get(0).getApnSetting());
        }
        List<DataProfile> handleSpecialDataProfile = iOplusDataProfileManager.handleSpecialDataProfile(list4, telephonyNetworkRequest, i, this.mPreferredDataProfile);
        if (handleSpecialDataProfile.size() == 0) {
            log("Can't find any special data profile");
            return null;
        }
        return handleSpecialDataProfile.get(0).getApnSetting();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getApnSettingForNetworkRequest$11(int i, DataProfile dataProfile) {
        return dataProfile.getApnSetting() != null && (dataProfile.getApnSetting().canSupportNetworkType(i) || (dataProfile.canSatisfy(10) && i == 0 && dataProfile.getApnSetting().canSupportNetworkType(13)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getApnSettingForNetworkRequest$12(int i, DataProfile dataProfile) {
        return dataProfile.getApnSetting() != null && (dataProfile.getApnSetting().canSupportNetworkType(i) || (dataProfile.canSatisfy(10) && i == 0 && dataProfile.getApnSetting().canSupportNetworkType(18)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$getApnSettingForNetworkRequest$13(int i, boolean z, boolean z2, DataProfile dataProfile) {
        if (dataProfile.getApnSetting() == null || !dataProfile.getApnSetting().canSupportNetworkType(i) || z != dataProfile.getApnSetting().isEsimBootstrapProvisioning()) {
            return false;
        }
        if (!this.mFeatureFlags.carrierEnabledSatelliteFlag()) {
            return true;
        }
        if (!z2 || dataProfile.getApnSetting().isForInfrastructure(2)) {
            return z2 || dataProfile.getApnSetting().isForInfrastructure(1);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$getApnSettingForNetworkRequest$14(DataProfile dataProfile) {
        return dataProfile.getApnSetting() != null && (dataProfile.getApnSetting().getApnSetId() == -1 || dataProfile.getApnSetting().getApnSetId() == this.mPreferredDataProfileSetId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getApnSettingForNetworkRequest$15(boolean z, DataProfile dataProfile) {
        return z || !(dataProfile.getApnSetting() == null || dataProfile.getApnSetting().getPermanentFailed());
    }

    public boolean isDataProfilePreferred(@NonNull DataProfile dataProfile) {
        return lambda$isDataProfileCompatible$19(dataProfile, this.mPreferredDataProfile);
    }

    public boolean canPreferredDataProfileSatisfy(@NonNull DataNetworkController.NetworkRequestList networkRequestList) {
        return this.mPreferredDataProfile != null && networkRequestList.stream().allMatch(new Predicate() { // from class: com.android.internal.telephony.data.DataProfileManager$$ExternalSyntheticLambda2
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$canPreferredDataProfileSatisfy$16;
                lambda$canPreferredDataProfileSatisfy$16 = DataProfileManager.this.lambda$canPreferredDataProfileSatisfy$16((TelephonyNetworkRequest) obj);
                return lambda$canPreferredDataProfileSatisfy$16;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$canPreferredDataProfileSatisfy$16(TelephonyNetworkRequest telephonyNetworkRequest) {
        return telephonyNetworkRequest.canBeSatisfiedBy(this.mPreferredDataProfile);
    }

    public boolean isTetheringDataProfileExisting(int i) {
        return ((this.mDataConfigManager.isTetheringProfileDisabledForRoaming() && this.mPhone.getServiceState().getDataRoaming()) || getDataProfileForNetworkRequest(new TelephonyNetworkRequest(new NetworkRequest.Builder().addCapability(2).build(), this.mPhone, this.mFeatureFlags), i, this.mPhone.getServiceState().isUsingNonTerrestrialNetwork(), this.mDataNetworkController.isEsimBootStrapProvisioningActivated(), true) == null) ? false : true;
    }

    private void dedupeDataProfiles(@NonNull List<DataProfile> list) {
        int i = 0;
        while (i < list.size() - 1) {
            DataProfile dataProfile = list.get(i);
            int i2 = i + 1;
            int i3 = i2;
            while (i3 < list.size()) {
                DataProfile dataProfile2 = list.get(i3);
                DataProfile mergeDataProfiles = mergeDataProfiles(dataProfile, dataProfile2);
                if (mergeDataProfiles != null) {
                    log("Created a merged profile " + mergeDataProfiles + " from " + dataProfile + " and " + dataProfile2);
                    StringBuilder sb = new StringBuilder();
                    sb.append("Merging data profiles will not be supported anymore. Please directly configure the merged profile ");
                    sb.append(mergeDataProfiles);
                    sb.append(" in the APN config.");
                    loge(sb.toString());
                    list.set(i, mergeDataProfiles);
                    list.remove(i3);
                } else {
                    i3++;
                }
            }
            i = i2;
        }
    }

    private void checkApnSetting(@NonNull ApnSetting apnSetting) {
        if (apnSetting.canHandleType(2) && apnSetting.getEditedStatus() == 0) {
            if (apnSetting.getMmsc() == null) {
                reportAnomaly("MMS is supported but no MMSC configured " + apnSetting, "9af73e18-b523-4dc5-adab-19d86c6a3685");
            } else if (!apnSetting.getMmsc().toString().matches("^https?:\\/\\/.+")) {
                reportAnomaly("Apn config mmsc should start with http but is " + apnSetting.getMmsc(), "9af73e18-b523-4dc5-adab-ec754d959d4d");
            }
            if (TextUtils.isEmpty(apnSetting.getMmsProxyAddressAsString()) || !apnSetting.getMmsProxyAddressAsString().matches("^https?:\\/\\/.+")) {
                return;
            }
            reportAnomaly("Apn config mmsc_proxy should NOT start with http but is " + apnSetting.getMmsc(), "9af73e18-b523-4dc5-adab-ec754d959d4d");
        }
    }

    private void checkDataProfiles(List<DataProfile> list) {
        for (int i = 0; i < list.size(); i++) {
            ApnSetting apnSetting = list.get(i).getApnSetting();
            if (apnSetting != null && apnSetting.getEditedStatus() == 0 && 0 != apnSetting.getLingeringNetworkTypeBitmask() && (apnSetting.getNetworkTypeBitmask() | apnSetting.getLingeringNetworkTypeBitmask()) != apnSetting.getLingeringNetworkTypeBitmask()) {
                reportAnomaly("Apn[" + apnSetting.getApnName() + "] network " + TelephonyManager.convertNetworkTypeBitmaskToString(apnSetting.getNetworkTypeBitmask()) + " should be a subset of the lingering network " + TelephonyManager.convertNetworkTypeBitmaskToString(apnSetting.getLingeringNetworkTypeBitmask()), "9af73e18-b523-4dc5-adab-4bb24355d838");
            }
        }
    }

    @Nullable
    private static DataProfile mergeDataProfiles(@NonNull DataProfile dataProfile, @NonNull DataProfile dataProfile2) {
        Objects.requireNonNull(dataProfile);
        Objects.requireNonNull(dataProfile2);
        if (!Objects.equals(dataProfile.getTrafficDescriptor(), dataProfile2.getTrafficDescriptor()) || dataProfile.getApnSetting() == null || dataProfile2.getApnSetting() == null || !dataProfile.getApnSetting().similar(dataProfile2.getApnSetting())) {
            return null;
        }
        ApnSetting apnSetting = dataProfile.getApnSetting();
        ApnSetting apnSetting2 = dataProfile2.getApnSetting();
        ApnSetting.Builder builder = new ApnSetting.Builder();
        builder.setId(apnSetting.getId());
        builder.setEntryName(apnSetting.getEntryName());
        if (apnSetting2.canHandleType(17) && !apnSetting.canHandleType(17)) {
            builder.setId(apnSetting2.getId());
            builder.setEntryName(apnSetting2.getEntryName());
        }
        builder.setProxyAddress(TextUtils.isEmpty(apnSetting2.getProxyAddressAsString()) ? apnSetting.getProxyAddressAsString() : apnSetting2.getProxyAddressAsString());
        builder.setProxyPort(apnSetting2.getProxyPort() == -1 ? apnSetting.getProxyPort() : apnSetting2.getProxyPort());
        builder.setMmsc(apnSetting2.getMmsc() == null ? apnSetting.getMmsc() : apnSetting2.getMmsc());
        builder.setMmsProxyAddress(TextUtils.isEmpty(apnSetting2.getMmsProxyAddressAsString()) ? apnSetting.getMmsProxyAddressAsString() : apnSetting2.getMmsProxyAddressAsString());
        builder.setMmsProxyPort(apnSetting2.getMmsProxyPort() == -1 ? apnSetting.getMmsProxyPort() : apnSetting2.getMmsProxyPort());
        builder.setUser(TextUtils.isEmpty(apnSetting2.getUser()) ? apnSetting.getUser() : apnSetting2.getUser());
        builder.setPassword(TextUtils.isEmpty(apnSetting2.getPassword()) ? apnSetting.getPassword() : apnSetting2.getPassword());
        builder.setAuthType(apnSetting2.getAuthType() == -1 ? apnSetting.getAuthType() : apnSetting2.getAuthType());
        builder.setApnTypeBitmask(apnSetting.getApnTypeBitmask() | apnSetting2.getApnTypeBitmask());
        builder.setMtuV4(apnSetting2.getMtuV4() <= 0 ? apnSetting.getMtuV4() : apnSetting2.getMtuV4());
        builder.setMtuV6(apnSetting2.getMtuV6() <= 0 ? apnSetting.getMtuV6() : apnSetting2.getMtuV6());
        builder.setMvnoType(apnSetting.getMvnoType());
        builder.setMvnoMatchData(apnSetting.getMvnoMatchData());
        builder.setApnName(apnSetting.getApnName());
        builder.setOperatorNumeric(apnSetting.getOperatorNumeric());
        builder.setProtocol(apnSetting.getProtocol());
        builder.setRoamingProtocol(apnSetting.getRoamingProtocol());
        builder.setCarrierEnabled(apnSetting.isEnabled());
        builder.setNetworkTypeBitmask(apnSetting.getNetworkTypeBitmask());
        builder.setLingeringNetworkTypeBitmask(apnSetting.getLingeringNetworkTypeBitmask());
        builder.setProfileId(apnSetting.getProfileId());
        builder.setPersistent(apnSetting.isPersistent());
        builder.setMaxConns(apnSetting.getMaxConns());
        builder.setWaitTime(apnSetting.getWaitTime());
        builder.setMaxConnsTime(apnSetting.getMaxConnsTime());
        builder.setApnSetId(apnSetting.getApnSetId());
        builder.setCarrierId(apnSetting.getCarrierId());
        builder.setSkip464Xlat(apnSetting.getSkip464Xlat());
        builder.setAlwaysOn(apnSetting.isAlwaysOn());
        builder.setInfrastructureBitmask(apnSetting.getInfrastructureBitmask());
        builder.setEsimBootstrapProvisioning(apnSetting.isEsimBootstrapProvisioning());
        return new DataProfile.Builder().setApnSetting(builder.build()).setTrafficDescriptor(dataProfile.getTrafficDescriptor()).build();
    }

    public void clearAllDataProfilePermanentFailures() {
        this.mAllDataProfiles.stream().map(new Function() { // from class: com.android.internal.telephony.data.DataProfileManager$$ExternalSyntheticLambda19
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((DataProfile) obj).getApnSetting();
            }
        }).filter(new Predicate() { // from class: com.android.internal.telephony.data.DataProfileManager$$ExternalSyntheticLambda20
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return Objects.nonNull((ApnSetting) obj);
            }
        }).forEach(new Consumer() { // from class: com.android.internal.telephony.data.DataProfileManager$$ExternalSyntheticLambda21
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ((ApnSetting) obj).setPermanentFailed(false);
            }
        });
    }

    public boolean isDataProfileCompatible(@NonNull final DataProfile dataProfile) {
        if (dataProfile.getApnSetting() != null || dataProfile.getTrafficDescriptor() == null) {
            return this.mAllDataProfiles.stream().filter(new Predicate() { // from class: com.android.internal.telephony.data.DataProfileManager$$ExternalSyntheticLambda13
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    boolean lambda$isDataProfileCompatible$18;
                    lambda$isDataProfileCompatible$18 = DataProfileManager.this.lambda$isDataProfileCompatible$18((DataProfile) obj);
                    return lambda$isDataProfileCompatible$18;
                }
            }).anyMatch(new Predicate() { // from class: com.android.internal.telephony.data.DataProfileManager$$ExternalSyntheticLambda14
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    boolean lambda$isDataProfileCompatible$19;
                    lambda$isDataProfileCompatible$19 = DataProfileManager.this.lambda$isDataProfileCompatible$19(dataProfile, (DataProfile) obj);
                    return lambda$isDataProfileCompatible$19;
                }
            });
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$isDataProfileCompatible$18(DataProfile dataProfile) {
        return dataProfile.getApnSetting() != null && (dataProfile.getApnSetting().getApnSetId() == -1 || dataProfile.getApnSetting().getApnSetId() == this.mPreferredDataProfileSetId);
    }

    /* renamed from: areDataProfilesSharingApn, reason: merged with bridge method [inline-methods] */
    public boolean lambda$isDataProfileCompatible$19(@Nullable DataProfile dataProfile, @Nullable DataProfile dataProfile2) {
        return (dataProfile == null || dataProfile2 == null || dataProfile.getApnSetting() == null || !dataProfile.getApnSetting().equals(dataProfile2.getApnSetting(), this.mPhone.getServiceState().getDataRoamingFromRegistration())) ? false : true;
    }

    public void registerCallback(@NonNull DataProfileManagerCallback dataProfileManagerCallback) {
        this.mDataProfileManagerCallbacks.add(dataProfileManagerCallback);
    }

    public void unregisterCallback(@NonNull DataProfileManagerCallback dataProfileManagerCallback) {
        this.mDataProfileManagerCallbacks.remove(dataProfileManagerCallback);
    }

    private void reportAnomaly(@NonNull String str, @NonNull String str2) {
        logl(str);
        AnomalyReporter.reportAnomaly(UUID.fromString(str2), str, this.mPhone.getCarrierId());
    }

    private boolean isMtkImsDataSupport() {
        return Build.isMtkPlatform() && ("0".equals(SystemProperties.get("ro.vendor.mtk_telephony_add_on_policy", "0")) || "1".equals(SystemProperties.get("ro.mtk.ims.data.feature_support")));
    }

    private void log(@NonNull String str) {
        Rlog.d(this.mLogTag, str);
    }

    private void loge(@NonNull String str) {
        Rlog.e(this.mLogTag, str);
    }

    private void logv(@NonNull String str) {
        Rlog.v(this.mLogTag, str);
    }

    private void logl(@NonNull String str) {
        log(str);
        this.mLocalLog.log(str);
    }

    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        final AndroidUtilIndentingPrintWriter androidUtilIndentingPrintWriter = new AndroidUtilIndentingPrintWriter(printWriter, "  ");
        androidUtilIndentingPrintWriter.println(DataProfileManager.class.getSimpleName() + "-" + this.mPhone.getPhoneId() + ":");
        androidUtilIndentingPrintWriter.increaseIndent();
        androidUtilIndentingPrintWriter.println("Data profiles for the current carrier:");
        androidUtilIndentingPrintWriter.increaseIndent();
        for (DataProfile dataProfile : this.mAllDataProfiles) {
            androidUtilIndentingPrintWriter.print(dataProfile);
            androidUtilIndentingPrintWriter.println(", last setup time: " + DataUtils.elapsedTimeToString(dataProfile.getLastSetupTimestamp()));
        }
        androidUtilIndentingPrintWriter.decreaseIndent();
        androidUtilIndentingPrintWriter.println("Preferred data profile=" + this.mPreferredDataProfile);
        androidUtilIndentingPrintWriter.println("Preferred data profile from db=" + getPreferredDataProfileFromDb());
        androidUtilIndentingPrintWriter.println("Preferred data profile from config=" + getPreferredDataProfileFromConfig());
        androidUtilIndentingPrintWriter.println("Preferred data profile set id=" + this.mPreferredDataProfileSetId);
        androidUtilIndentingPrintWriter.println("Last internet data profile for=");
        androidUtilIndentingPrintWriter.increaseIndent();
        this.mLastInternetDataProfiles.snapshot().forEach(new BiConsumer() { // from class: com.android.internal.telephony.data.DataProfileManager$$ExternalSyntheticLambda3
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                DataProfileManager.lambda$dump$20(AndroidUtilIndentingPrintWriter.this, (Integer) obj, (DataProfile) obj2);
            }
        });
        androidUtilIndentingPrintWriter.decreaseIndent();
        androidUtilIndentingPrintWriter.println("Initial attach data profile=" + this.mInitialAttachDataProfile);
        androidUtilIndentingPrintWriter.println("isTetheringDataProfileExisting=" + isTetheringDataProfileExisting(13));
        androidUtilIndentingPrintWriter.println("Permanent failed profiles=");
        androidUtilIndentingPrintWriter.increaseIndent();
        this.mAllDataProfiles.stream().filter(new Predicate() { // from class: com.android.internal.telephony.data.DataProfileManager$$ExternalSyntheticLambda4
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean lambda$dump$21;
                lambda$dump$21 = DataProfileManager.lambda$dump$21((DataProfile) obj);
                return lambda$dump$21;
            }
        }).forEach(new Consumer() { // from class: com.android.internal.telephony.data.DataProfileManager$$ExternalSyntheticLambda5
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                AndroidUtilIndentingPrintWriter.this.println((DataProfile) obj);
            }
        });
        androidUtilIndentingPrintWriter.decreaseIndent();
        androidUtilIndentingPrintWriter.println("Local logs:");
        androidUtilIndentingPrintWriter.increaseIndent();
        this.mLocalLog.dump(fileDescriptor, androidUtilIndentingPrintWriter, strArr);
        androidUtilIndentingPrintWriter.decreaseIndent();
        androidUtilIndentingPrintWriter.decreaseIndent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$dump$20(AndroidUtilIndentingPrintWriter androidUtilIndentingPrintWriter, Integer num, DataProfile dataProfile) {
        androidUtilIndentingPrintWriter.println(num + ":" + dataProfile);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$dump$21(DataProfile dataProfile) {
        return dataProfile.getApnSetting() != null && dataProfile.getApnSetting().getPermanentFailed();
    }

    public IDataProfileManagerWrapper getWrapper() {
        return this.mDpmWrapper;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    private class DataProfileManagerWrapper implements IDataProfileManagerWrapper {
        private DataProfileManagerWrapper() {
        }

        @Override // com.android.internal.telephony.data.IDataProfileManagerWrapper
        public boolean isPreferredDataProfileEmpty() {
            return DataProfileManager.this.mPreferredDataProfile == null;
        }

        @Override // com.android.internal.telephony.data.IDataProfileManagerWrapper
        public void updateDataProfilesExt() {
            DataProfileManager.this.updateDataProfiles(true);
        }

        @Override // com.android.internal.telephony.data.IDataProfileManagerWrapper
        public List<DataProfile> getAllDataProfiles() {
            return DataProfileManager.this.mAllDataProfiles;
        }

        @Override // com.android.internal.telephony.data.IDataProfileManagerWrapper
        public void reset() {
            DataProfileManager.this.mInitialAttachDataProfile = null;
        }
    }
}
