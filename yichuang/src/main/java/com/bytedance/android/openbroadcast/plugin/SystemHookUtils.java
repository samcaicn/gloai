package com.bytedance.android.openbroadcast.plugin;

import android.app.ActivityManager;
import android.content.ContentResolver;
import android.content.Context;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import com.bytedance.android.live.base.api.IHostPermissionWrapper;
import com.bytedance.android.live.m.e;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class SystemHookUtils {
    private static final long BSSID_INFO_EXPIRED_TIME_MS = 60000;
    private static final long NET_EXTRA_INFO_EXPIRED_TIME_MS = 30000;
    private static final long RUNNING_APP_INFO_EXPIRED_TIME_MS = 5000;
    private static final long SSID_INFO_EXPIRED_TIME_MS = 60000;
    private static String androidID;
    private static String bssid;
    private static long bssidUpdateTimeMS;
    private static String deviceID;
    private static byte[] hardwareAddress;
    private static String iccId;
    private static String imei;
    private static SparseArray<String> imeiArray;
    private static String macAddress;
    private static SparseArray<String> meidArray;
    private static String netExtraInfo;
    private static long netExtraInfoUpdateTimeMS;
    private static String osSerial;
    public static Context pluginContext;
    private static long runningAppInfoUpdateTimeMS;
    private static List<ActivityManager.RunningAppProcessInfo> runningAppProcessInfoList;
    private static String ssid;
    private static long ssidUpdateTimeMS;

    public static String getSettingsSecureString(ContentResolver contentResolver, String str, String str2) {
        if ("android_id".equals(str)) {
            IHostPermissionWrapper a = e.a(IHostPermissionWrapper.class);
            if (a != null && !a.isCanGetAndUseAndroidID()) {
                return "";
            }
            if (androidID == null) {
                try {
                    Log.d("SystemHookUtils", "really get system android_id");
                    androidID = Settings.Secure.getString(contentResolver, "android_id");
                } catch (Throwable unused) {
                    androidID = "";
                }
            }
            return androidID;
        }
        return Settings.Secure.getString(contentResolver, str);
    }

    public static byte[] getHardwareAddress(NetworkInterface networkInterface, String str) throws SocketException {
        IHostPermissionWrapper a = e.a(IHostPermissionWrapper.class);
        if (a != null && !a.isCanUseWifiState()) {
            return null;
        }
        if (hardwareAddress == null) {
            Log.d("SystemHookUtils", "really get getHardwareAddress : " + hardwareAddress);
            hardwareAddress = networkInterface.getHardwareAddress();
        }
        return hardwareAddress;
    }

    public static String getMacAddress(WifiInfo wifiInfo, String str) {
        IHostPermissionWrapper a = e.a(IHostPermissionWrapper.class);
        if (a != null && (!a.isCanUseWifiState() || wifiInfo == null)) {
            return !TextUtils.isEmpty(a.getMacAddress()) ? a.getMacAddress() : "";
        }
        if (macAddress == null) {
            try {
                Log.d("SystemHookUtils", "WifiInfo really getMacAddress : " + macAddress);
                String macAddress2 = wifiInfo.getMacAddress();
                macAddress = macAddress2;
                if (TextUtils.isEmpty(macAddress2)) {
                    macAddress = "";
                }
            } catch (Throwable unused) {
                macAddress = "";
            }
        }
        return macAddress;
    }

    public static String getDeviceID(TelephonyManager telephonyManager, String str) {
        if (telephonyManager == null) {
            return null;
        }
        IHostPermissionWrapper a = e.a(IHostPermissionWrapper.class);
        if (a != null && !a.isCanUsePhoneState()) {
            return !TextUtils.isEmpty(a.getDevImei()) ? a.getDevImei() : "";
        }
        if (!checkReadPhoneStatePermission(pluginContext)) {
            Log.d("SystemHookUtils", "Has not READ_PHONE_STATE permission !!!");
            return null;
        }
        if (deviceID == null) {
            try {
                String deviceId = telephonyManager.getDeviceId();
                deviceID = deviceId;
                if (deviceId == null) {
                    deviceID = "";
                }
                Log.d("SystemHookUtils", "TelephonyManager really getDeviceId : " + deviceID);
            } catch (Throwable unused) {
                deviceID = "";
            }
        }
        return deviceID;
    }

    public static String getIccId(SubscriptionInfo subscriptionInfo, String str) {
        Context context;
        if (subscriptionInfo == null) {
            return null;
        }
        IHostPermissionWrapper a = e.a(IHostPermissionWrapper.class);
        if (a != null && !a.isCanUsePhoneState()) {
            return "";
        }
        if (!checkReadPhoneStatePermission(pluginContext)) {
            Log.d("SystemHookUtils", "Has not READ_PHONE_STATE permission !!!");
            return null;
        }
        if (iccId == null) {
            if (Build.VERSION.SDK_INT >= 22 && (context = pluginContext) != null && context.getApplicationInfo().targetSdkVersion >= 22) {
                try {
                    String iccId2 = subscriptionInfo.getIccId();
                    iccId = iccId2;
                    if (iccId2 == null) {
                        iccId = "";
                    }
                    Log.d("SystemHookUtils", "SubscriptionInfo really ICCID : " + iccId);
                } catch (Throwable unused) {
                    iccId = "";
                }
            } else {
                iccId = "";
            }
        }
        return iccId;
    }

    public static String getImei(TelephonyManager telephonyManager, String str) {
        Context context;
        if (telephonyManager == null) {
            return null;
        }
        IHostPermissionWrapper a = e.a(IHostPermissionWrapper.class);
        if (a != null && !a.isCanUsePhoneState()) {
            return !TextUtils.isEmpty(a.getDevImei()) ? a.getDevImei() : "";
        }
        if (!checkReadPhoneStatePermission(pluginContext)) {
            Log.d("SystemHookUtils", "Has not READ_PHONE_STATE permission !!!");
            return null;
        }
        if (imei == null) {
            if (Build.VERSION.SDK_INT >= 26 && (context = pluginContext) != null && context.getApplicationInfo().targetSdkVersion >= 26) {
                try {
                    String imei2 = telephonyManager.getImei();
                    imei = imei2;
                    if (imei2 == null) {
                        imei = "";
                    }
                    Log.d("SystemHookUtils", "TelephonyManager really IMEI : " + imei);
                } catch (Throwable unused) {
                    imei = "";
                }
            } else {
                imei = "";
            }
        }
        return imei;
    }

    public static String getImeiBySlot(TelephonyManager telephonyManager, int i, String str) {
        Context context;
        if (telephonyManager == null) {
            return null;
        }
        IHostPermissionWrapper a = e.a(IHostPermissionWrapper.class);
        if (a != null && !a.isCanUsePhoneState()) {
            return "";
        }
        if (!checkReadPhoneStatePermission(pluginContext)) {
            Log.d("SystemHookUtils", "Has not READ_PHONE_STATE permission !!!");
            return null;
        }
        if (imeiArray == null) {
            imeiArray = new SparseArray<>();
        }
        String str2 = imeiArray.get(i);
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        if (Build.VERSION.SDK_INT < 26 || (context = pluginContext) == null || context.getApplicationInfo().targetSdkVersion < 26) {
            return "";
        }
        try {
            String imei2 = telephonyManager.getImei(i);
            if (imei2 != null) {
                imeiArray.put(i, imei2);
            }
            Log.d("SystemHookUtils", "TelephonyManager really IMEI : " + imei2);
            return imei2;
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String getMeidBySlot(TelephonyManager telephonyManager, int i, String str) {
        if (telephonyManager == null) {
            return null;
        }
        if (!checkReadPhoneStatePermission(pluginContext)) {
            Log.d("SystemHookUtils", "Has not READ_PHONE_STATE permission !!!");
            return null;
        }
        IHostPermissionWrapper a = e.a(IHostPermissionWrapper.class);
        if (a != null && !a.isCanUsePhoneState()) {
            return "";
        }
        if (meidArray == null) {
            meidArray = new SparseArray<>();
        }
        String str2 = meidArray.get(i);
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        try {
            String meid = telephonyManager.getMeid(i);
            if (meid != null) {
                meidArray.put(i, meid);
            }
            Log.d("SystemHookUtils", "TelephonyManager really MEID : " + meid);
            return meid;
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String getMeid(TelephonyManager telephonyManager, String str) {
        if (telephonyManager == null) {
            return null;
        }
        if (!checkReadPhoneStatePermission(pluginContext)) {
            Log.d("SystemHookUtils", "Has not READ_PHONE_STATE permission !!!");
            return null;
        }
        IHostPermissionWrapper a = e.a(IHostPermissionWrapper.class);
        if (a != null && !a.isCanUsePhoneState()) {
            return "";
        }
        try {
            if (telephonyManager.getMeid() == null) {
                Log.d("SystemHookUtils", "TelephonyManager really MEID : ");
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    public static String getSSID(WifiInfo wifiInfo, String str) {
        IHostPermissionWrapper a = e.a(IHostPermissionWrapper.class);
        if (a != null && (!a.isCanUseWifiState() || wifiInfo == null)) {
            return "00";
        }
        if (ssid == null || SystemClock.uptimeMillis() - ssidUpdateTimeMS > 60000) {
            try {
                Log.d("SystemHookUtils", "WifiInfo really getSSID : " + ssid);
                ssid = wifiInfo.getSSID();
                ssidUpdateTimeMS = SystemClock.uptimeMillis();
                if (TextUtils.isEmpty(ssid)) {
                    ssid = "00";
                }
            } catch (Throwable unused) {
                ssid = "00";
            }
        }
        return ssid;
    }

    public static String getNetExtraInfo(NetworkInfo networkInfo, String str) {
        if (networkInfo == null) {
            return "";
        }
        IHostPermissionWrapper a = e.a(IHostPermissionWrapper.class);
        if (a != null && !a.isCanUseWifiState()) {
            return "00";
        }
        if (SystemClock.uptimeMillis() - netExtraInfoUpdateTimeMS > NET_EXTRA_INFO_EXPIRED_TIME_MS) {
            try {
                netExtraInfo = networkInfo.getExtraInfo();
                netExtraInfoUpdateTimeMS = SystemClock.uptimeMillis();
            } catch (Throwable unused) {
            }
        }
        return netExtraInfo;
    }

    public static String getBSSID(WifiInfo wifiInfo, String str) {
        IHostPermissionWrapper a = e.a(IHostPermissionWrapper.class);
        if (a != null && (!a.isCanUseWifiState() || wifiInfo == null)) {
            return "00";
        }
        if (bssid == null || SystemClock.uptimeMillis() - bssidUpdateTimeMS > 60000) {
            try {
                Log.d("SystemHookUtils", "WifiInfo really getBSSID : " + bssid);
                bssid = wifiInfo.getBSSID();
                bssidUpdateTimeMS = SystemClock.uptimeMillis();
                if (TextUtils.isEmpty(bssid)) {
                    bssid = "00";
                }
            } catch (Throwable unused) {
                bssid = "00";
            }
        }
        return bssid;
    }

    public static String getSerial(String str) {
        Context context;
        IHostPermissionWrapper a = e.a(IHostPermissionWrapper.class);
        if (a != null && !a.isCanUsePhoneState()) {
            return null;
        }
        if (!checkReadPhoneStatePermission(pluginContext)) {
            Log.d("SystemHookUtils", "Has not READ_PHONE_STATE permission !!!");
            return null;
        }
        if (osSerial == null) {
            if (Build.VERSION.SDK_INT >= 26 && (context = pluginContext) != null && context.getApplicationInfo().targetSdkVersion >= 26) {
                try {
                    Log.d("SystemHookUtils", "really getSerial : " + osSerial);
                    String serial = Build.getSerial();
                    osSerial = serial;
                    if (TextUtils.isEmpty(serial)) {
                        osSerial = "";
                    }
                } catch (Throwable unused) {
                    osSerial = "";
                }
            } else {
                osSerial = "";
            }
        }
        return osSerial;
    }

    public static void clearSSIDCache() {
        ssid = null;
    }

    public static void clearBSSIDCache() {
        bssid = null;
    }

    public static boolean checkReadPhoneStatePermission(Context context) {
        return checkPermission(context, "android.permission.READ_PHONE_STATE");
    }

    private static boolean checkPermission(Context context, String str) {
        if (Build.VERSION.SDK_INT < 23) {
            return true;
        }
        try {
            return context.checkSelfPermission(str) == 0;
        } catch (Exception unused) {
            return false;
        }
    }

    public static List<SubscriptionInfo> getActiveSubscriptionInfoList(SubscriptionManager subscriptionManager, String str) {
        IHostPermissionWrapper a;
        if (subscriptionManager != null && checkReadPhoneStatePermission(pluginContext) && (a = e.a(IHostPermissionWrapper.class)) != null && a.isCanUsePhoneState() && Build.VERSION.SDK_INT >= 22) {
            try {
                return subscriptionManager.getActiveSubscriptionInfoList();
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static List<ActivityManager.RunningAppProcessInfo> getRunningAppProcesses(ActivityManager activityManager, String str) {
        if (activityManager == null) {
            return null;
        }
        if (SystemClock.uptimeMillis() - runningAppInfoUpdateTimeMS > RUNNING_APP_INFO_EXPIRED_TIME_MS) {
            try {
                runningAppInfoUpdateTimeMS = SystemClock.uptimeMillis();
                runningAppProcessInfoList = activityManager.getRunningAppProcesses();
            } catch (Throwable unused) {
            }
        }
        return runningAppProcessInfoList;
    }

    public static WifiInfo getConnectionInfo(WifiManager wifiManager, String str) {
        IHostPermissionWrapper a;
        if (wifiManager != null && (a = e.a(IHostPermissionWrapper.class)) != null && a.isCanUseWifiState() && a.isCanUseLocation()) {
            return wifiManager.getConnectionInfo();
        }
        return null;
    }

    public static int getFrequency(WifiInfo wifiInfo, String str) {
        if (wifiInfo == null) {
            return -1;
        }
        return wifiInfo.getFrequency();
    }
}
