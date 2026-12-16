package com.tmobile.echolocate;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.PersistableBundle;
import android.telephony.CarrierConfigManager;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.telephony.ims.ImsMmTelManager;
import android.util.Log;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class DataMetricsPhoneStateUtils {
    private static final int API_INDEX_5GSA_BASE = 100;
    private static final int API_INDEX_GET_API_VERSION = 104;
    private static final int API_INDEX_GET_DL_CARRIER_LOG = 100;
    private static final int API_INDEX_GET_NETWORK_LOG = 103;
    private static final int API_INDEX_GET_RRC_LOG = 102;
    private static final int API_INDEX_GET_UL_CARRIER_LOG = 101;
    private static Context CONTEXT_INSTANCE = null;
    private static final String ERROR_CODE = "-2";
    public static final String KEY_OPLUS_CARRIER_IS_SUPPORT_ECHOLOCATE = "oplus_carrier_is_support_echolocate";
    private static final int OPERATION_MODE_DURING_CALLS = 0;
    private static final String SETTINGS_RTT_OPERATION_MODE = "settings_rtt_operation_mode";
    private static final String SETTINGS_RTT_TRANSCRIPT = "settings_rtt_transcript";
    private static final String SETTINGS_VONR_TOGGLE_STATUS = "vonr_voice_on_nr_setting";
    private static final String SETTINGS_VONR_TOGGLE_VISIBLE = "vonr_voice_on_nr_toggle_visible";
    private static final String TAG = "DataMetricsPhoneStateUtils";
    public static final String TRAFFIC_AUTHORITY = "com.tmobile.oem.echolocate.system.provider";
    private static final String UST_CARRIER_CONFIG_SA5G_BAND_KEY = "StandaloneBands5G";
    private static final String UST_CARRIER_CONFIG_VERSION_KEY = "version";
    private static DataMetricsPhoneStateUtils instance;
    private static Context mContext;
    private ImsMmTelManager mImsMmTelManager;
    private int mPhoneId;
    public TelephonyManager mTelephonyManager;

    private DataMetricsPhoneStateUtils(Context context) {
        Log.e(TAG, TAG);
        mContext = context;
        this.mTelephonyManager = (TelephonyManager) mContext.getSystemService("phone");
        this.mPhoneId = SubscriptionManager.getDefaultVoicePhoneId();
    }

    public static DataMetricsPhoneStateUtils getInstance(Context context) {
        DataMetricsPhoneStateUtils dataMetricsPhoneStateUtils;
        synchronized (DataMetricsPhoneStateUtils.class) {
            if (instance == null) {
                instance = new DataMetricsPhoneStateUtils(context);
            }
            dataMetricsPhoneStateUtils = instance;
        }
        return dataMetricsPhoneStateUtils;
    }

    public static Context getContext() {
        Context context;
        synchronized (DataMetricsPhoneStateUtils.class) {
            if (CONTEXT_INSTANCE == null) {
                try {
                    Class<?> ActivityThread = Class.forName("android.app.ActivityThread");
                    Method method = ActivityThread.getMethod("currentActivityThread", new Class[0]);
                    Object currentActivityThread = method.invoke(ActivityThread, new Object[0]);
                    Method method2 = currentActivityThread.getClass().getMethod("getApplication", new Class[0]);
                    CONTEXT_INSTANCE = (Context) method2.invoke(currentActivityThread, new Object[0]);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            context = CONTEXT_INSTANCE;
        }
        return context;
    }

    public String getPackageName(Context c) {
        int uid = Binder.getCallingUid();
        return c.getPackageManager().getNameForUid(uid);
    }

    public boolean isPermissionApplication(Context context, String pkgName) {
        ApplicationInfo applicationInfo;
        PackageManager pm = context.getPackageManager();
        try {
            if (!isSupportEcholocate(mContext, this.mPhoneId) || pkgName == null || pkgName.length() <= 0 || pm == null) {
                return false;
            }
            if ((!pkgName.startsWith("com.tmobile") && !pkgName.startsWith("com.sprint")) || (applicationInfo = pm.getApplicationInfo(pkgName, 0)) == null) {
                return false;
            }
            if (!applicationInfo.isPrivilegedApp() && !applicationInfo.isSystemApp()) {
                return false;
            }
            Log.e(TAG, "isPermissionApplication - pkgName: " + pkgName + ", isPrivilegedApp: " + applicationInfo.isPrivilegedApp() + ", isSystemApp: " + applicationInfo.isSystemApp());
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            return false;
        }
    }

    private boolean isSupportEcholocate(Context context, int phoneId) {
        CarrierConfigManager carrierConfigManager;
        PersistableBundle bundle = null;
        int[] subIds = SubscriptionManager.getSubId(phoneId);
        if (subIds != null && subIds.length > 0 && (carrierConfigManager = (CarrierConfigManager) context.getSystemService("carrier_config")) != null) {
            bundle = carrierConfigManager.getConfigForSubId(subIds[0]);
        }
        if (bundle == null) {
            return false;
        }
        boolean isSupportEl = bundle.getBoolean(KEY_OPLUS_CARRIER_IS_SUPPORT_ECHOLOCATE, false);
        Log.d(TAG, "key of El: " + isSupportEl);
        return isSupportEl;
    }

    public float stringToFloat(String s) {
        return Float.parseFloat(s.replaceAll("\"", ""));
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static final class ProviderInfo {
        public List<String> authorities = new ArrayList();
        public boolean directBootAware;
        public boolean enabled;
        public boolean exported;
        public boolean grantUriPermissions;
        public int initOrder;
        public String label;
        public boolean multiprocess;
        public String name;
        public String permission;
        public String process;
        public String protectionLevel;
        public String readPermission;
        public boolean syncable;
        public String writePermission;

        public ProviderInfo(Context context) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                Log.e(DataMetricsPhoneStateUtils.TAG, "pm null, cannot get any provider info!");
                return;
            }
            android.content.pm.ProviderInfo providerInfo = packageManager.resolveContentProvider(DataMetricsPhoneStateUtils.TRAFFIC_AUTHORITY, 0);
            if (providerInfo == null) {
                Log.e(DataMetricsPhoneStateUtils.TAG, "providerInfo null, cannot get any provider info!");
                return;
            }
            this.authorities.add(providerInfo.authority);
            this.directBootAware = providerInfo.directBootAware;
            this.enabled = providerInfo.enabled;
            this.exported = providerInfo.exported;
            this.grantUriPermissions = providerInfo.grantUriPermissions;
            this.label = "Echolocate System TrafficStats Provider";
            this.multiprocess = providerInfo.multiprocess;
            this.name = providerInfo.name;
            this.permission = "";
            this.initOrder = providerInfo.initOrder;
            this.process = providerInfo.processName;
            this.readPermission = providerInfo.readPermission;
            this.syncable = providerInfo.isSyncable;
            this.writePermission = providerInfo.writePermission;
            try {
                int protectionLevelFlag = packageManager.getPermissionInfo(this.readPermission, 0).getProtection();
                this.protectionLevel = DataMetricsPhoneStateUtils.mapFlagtoString(protectionLevelFlag);
            } catch (PackageManager.NameNotFoundException e) {
                Log.e(DataMetricsPhoneStateUtils.TAG, "Cannot get pm name" + e.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String mapFlagtoString(int protectionLevelFlag) {
        switch (protectionLevelFlag) {
            case 0:
                return "normal";
            case 1:
                return "dangerous";
            case 2:
                return "signature";
            case 3:
                return "signatureOrSystem";
            case 4:
                return "internal";
            default:
                return "";
        }
    }

    private void log(String info) {
        Log.i(TAG, info + " ");
    }

    private void logd(String info) {
        Log.d(TAG, info + " ");
    }

    private void loge(String info) {
        Log.e(TAG, "ERR: " + info + " ");
    }
}
