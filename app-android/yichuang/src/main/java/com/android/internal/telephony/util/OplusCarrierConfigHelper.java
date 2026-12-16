package com.android.internal.telephony.util;

import android.content.Context;
import android.os.PersistableBundle;
import android.telephony.CarrierConfigManager;
import android.telephony.Rlog;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusCarrierConfigHelper {
    public static final String KEY_OPLUS_CARRIER_IS_SUPPORT_ECHOLOCATE = "oplus_carrier_is_support_echolocate";
    public static final String KEY_OPLUS_CARRIER_IS_SUPPORT_UST_CARRIER_CONFIG = "oplus_carrier_is_support_ust_carrier_config";
    public static final String KEY_OPLUS_CARRIER_IS_USA = "oplus_carrier_is_usa";
    public static final String KEY_OPLUS_CARRIER_IS_UST = "oplus_carrier_is_ust";
    public static final String KEY_OPLUS_CARRIER_IS_USV = "oplus_carrier_is_usv";
    public static final String KEY_OPLUS_CARRIER_NAME = "oplus_carrier_name";
    private static final String TAG = "OplusCarrierConfigHelper";
    private final CarrierConfigManager.CarrierConfigChangeListener mCarrierConfigChangeListener;
    private CarrierConfigManager mCarrierConfigManager;
    private Map<Integer, PersistableBundle> mConfigsMap;
    private Context mContext;
    private Executor mExecutor;
    private CopyOnWriteArrayList<CarrierConfigManager.CarrierConfigChangeListener> mExternalListeners;
    private AtomicBoolean mInitialized;
    private int mPhoneCount;
    private SubscriptionManager mSubscriptionManager;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    private static class SingletonHolder {
        public static final OplusCarrierConfigHelper INSTANCE = new OplusCarrierConfigHelper();

        private SingletonHolder() {
        }
    }

    private OplusCarrierConfigHelper() {
        this.mCarrierConfigChangeListener = new CarrierConfigManager.CarrierConfigChangeListener() { // from class: com.android.internal.telephony.util.OplusCarrierConfigHelper$$ExternalSyntheticLambda0
            @Override // android.telephony.CarrierConfigManager.CarrierConfigChangeListener
            public final void onCarrierConfigChanged(int i, int i2, int i3, int i4) {
                OplusCarrierConfigHelper.this.lambda$new$0(i, i2, i3, i4);
            }
        };
        this.mConfigsMap = new ConcurrentHashMap();
        this.mInitialized = new AtomicBoolean(false);
        this.mExternalListeners = new CopyOnWriteArrayList<>();
    }

    public static OplusCarrierConfigHelper getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public void setup(Context context) {
        setup(context, context.getMainExecutor());
    }

    public void setup(Context context, Executor executor) {
        if (!this.mInitialized.compareAndSet(false, true)) {
            Rlog.e(TAG, "already initialized exiting");
            return;
        }
        this.mContext = context;
        this.mExecutor = executor;
        this.mPhoneCount = TelephonyManager.getDefault().getPhoneCount();
        this.mSubscriptionManager = (SubscriptionManager) this.mContext.getSystemService("telephony_subscription_service");
        this.mCarrierConfigManager = (CarrierConfigManager) this.mContext.getSystemService("carrier_config");
        List<SubscriptionInfo> subInfos = this.mSubscriptionManager.getActiveSubscriptionInfoList();
        if (subInfos != null) {
            for (SubscriptionInfo subInfo : subInfos) {
                loadConfigsForSubInfo(subInfo);
            }
        }
        this.mCarrierConfigManager.registerCarrierConfigChangeListener(executor, this.mCarrierConfigChangeListener);
    }

    public void registerCarrierConfigChanged(CarrierConfigManager.CarrierConfigChangeListener listener) {
        if (!this.mExternalListeners.contains(listener)) {
            Rlog.d(TAG, "registerCarrierConfigChanged: " + listener);
            this.mExternalListeners.add(listener);
        }
    }

    public void unregisterCarrierConfigChanged(CarrierConfigManager.CarrierConfigChangeListener listener) {
        if (this.mExternalListeners.contains(listener)) {
            Rlog.d(TAG, "unregisterCarrierConfigChanged: " + listener);
            this.mExternalListeners.remove(listener);
        }
    }

    private void notifyCarrierConfigChanged(int logicalSlotIndex, int subscriptionId, int carrierId, int specificCarrierId) {
        Rlog.d(TAG, String.format("notifyCarrierConfigChanged(%d - %d - %d - %d): ", Integer.valueOf(logicalSlotIndex), Integer.valueOf(subscriptionId), Integer.valueOf(carrierId), Integer.valueOf(specificCarrierId)));
        Iterator<CarrierConfigManager.CarrierConfigChangeListener> it = this.mExternalListeners.iterator();
        while (it.hasNext()) {
            CarrierConfigManager.CarrierConfigChangeListener listener = it.next();
            listener.onCarrierConfigChanged(logicalSlotIndex, subscriptionId, carrierId, specificCarrierId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: onCarrierConfigurationChanged, reason: merged with bridge method [inline-methods] */
    public void lambda$new$0(int slotIndex, int subscriptionId, int carrierId, int specificCarrierId) {
        if (!SubscriptionManager.isValidSlotIndex(slotIndex)) {
            Rlog.e(TAG, "invalid slot Id");
            return;
        }
        SubscriptionInfo subInfo = this.mSubscriptionManager.getActiveSubscriptionInfoForSimSlotIndex(slotIndex);
        if (subInfo != null) {
            loadConfigsForSubInfo(subInfo);
        } else {
            this.mConfigsMap.remove(Integer.valueOf(slotIndex));
        }
        notifyCarrierConfigChanged(slotIndex, subscriptionId, carrierId, specificCarrierId);
    }

    private void loadConfigsForSubInfo(SubscriptionInfo subInfo) {
        if (subInfo != null && this.mCarrierConfigManager != null) {
            PersistableBundle pb = this.mCarrierConfigManager.getConfigForSubId(subInfo.getSubscriptionId());
            if (pb == null) {
                Rlog.d(TAG, "No configs on sub Id: " + subInfo.getSubscriptionId());
                this.mConfigsMap.put(Integer.valueOf(subInfo.getSimSlotIndex()), PersistableBundle.EMPTY);
            } else {
                Rlog.d(TAG, "Load carrier configs on sub Id: " + subInfo.getSubscriptionId() + " slot Id: " + subInfo.getSimSlotIndex());
                this.mConfigsMap.put(Integer.valueOf(subInfo.getSimSlotIndex()), pb);
            }
        }
    }

    public void teardown() {
        Rlog.d(TAG, "teardown mInitialized - " + this.mInitialized.get());
        if (!this.mInitialized.compareAndSet(true, false)) {
            Rlog.e(TAG, "WARNING, Not set up yet or already torn down.");
            return;
        }
        this.mConfigsMap.clear();
        if (this.mCarrierConfigManager != null) {
            this.mCarrierConfigManager.unregisterCarrierConfigChangeListener(this.mCarrierConfigChangeListener);
        }
    }

    private void sanityCheckConfigsLoaded(Context context) {
        setup(context);
    }

    public PersistableBundle getConfigForSlotId(Context context, int slotId) {
        if (!SubscriptionManager.isValidSlotIndex(slotId)) {
            Rlog.e(TAG, "Invalid slot: " + slotId);
            return PersistableBundle.EMPTY;
        }
        sanityCheckConfigsLoaded(context);
        return this.mConfigsMap.getOrDefault(Integer.valueOf(slotId), PersistableBundle.EMPTY);
    }

    public boolean getBooleanForSlot(Context context, int slotId, String key, boolean defaultValue) {
        return getConfigForSlotId(context, slotId).getBoolean(key, defaultValue);
    }

    public boolean getBooleanForSlot(Context context, int slotId, String key) {
        return getBooleanForSlot(context, slotId, key, false);
    }

    public int getIntForSlot(Context context, int slotId, String key, int defaultValue) {
        return getConfigForSlotId(context, slotId).getInt(key, defaultValue);
    }

    public int getIntForSlot(Context context, int slotId, String key) {
        return getIntForSlot(context, slotId, key, -1);
    }

    public static PersistableBundle getCarrierConfigBundle(Context context, int phoneId) {
        CarrierConfigManager carrierConfigManager;
        int[] subIds = SubscriptionManager.getSubId(phoneId);
        if (subIds != null && subIds.length > 0 && (carrierConfigManager = (CarrierConfigManager) context.getSystemService("carrier_config")) != null) {
            return carrierConfigManager.getConfigForSubId(subIds[0]);
        }
        return null;
    }

    public static boolean getBoolean(Context context, int phoneId, String key) {
        return getBoolean(context, phoneId, key, false);
    }

    public static boolean getBoolean(Context context, int phoneId, String key, boolean defaultValue) {
        PersistableBundle bundle = getCarrierConfigBundle(context, phoneId);
        if (bundle != null) {
            return bundle.getBoolean(key, defaultValue);
        }
        return defaultValue;
    }

    public static int getInt(Context context, int phoneId, String key) {
        return getInt(context, phoneId, key, 0);
    }

    public static int getInt(Context context, int phoneId, String key, int defaultValue) {
        PersistableBundle bundle = getCarrierConfigBundle(context, phoneId);
        if (bundle != null) {
            return bundle.getInt(key, defaultValue);
        }
        return defaultValue;
    }

    public static String getString(Context context, int phoneId, String key) {
        return getString(context, phoneId, key, null);
    }

    public static String getString(Context context, int phoneId, String key, String defaultValue) {
        PersistableBundle bundle = getCarrierConfigBundle(context, phoneId);
        if (bundle != null) {
            return bundle.getString(key, defaultValue);
        }
        return defaultValue;
    }

    public static boolean isUsvCard(Context context, int phoneId) {
        return getBoolean(context, phoneId, KEY_OPLUS_CARRIER_IS_USV);
    }

    public static boolean isUstCard(Context context, int phoneId) {
        return getBoolean(context, phoneId, KEY_OPLUS_CARRIER_IS_UST);
    }

    public static boolean isUsaCard(Context context, int phoneId) {
        return getBoolean(context, phoneId, KEY_OPLUS_CARRIER_IS_USA);
    }

    public static boolean isSupportEcholocate(Context context, int phoneId) {
        return getBoolean(context, phoneId, KEY_OPLUS_CARRIER_IS_SUPPORT_ECHOLOCATE);
    }

    public static boolean isSupportUstCarrierConfig(Context context, int phoneId) {
        return getBoolean(context, phoneId, KEY_OPLUS_CARRIER_IS_SUPPORT_UST_CARRIER_CONFIG);
    }
}
