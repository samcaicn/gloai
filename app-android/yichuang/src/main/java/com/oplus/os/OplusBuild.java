package com.oplus.os;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.net.wifi.WifiManager;
import android.net.wifi.p2p.WifiP2pManager;
import android.os.Build;
import android.os.OplusPropertyList;
import android.os.SystemProperties;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.oplus.framework.flags.Flags;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusBuild {
    private static final int FLAG_RET_VAL_FAIL = 2;
    private static final int FLAG_RET_VAL_INVALID = 0;
    private static final int FLAG_RET_VAL_OK = 1;
    public static final int OplusOS_11_0 = 19;
    public static final int OplusOS_11_1 = 20;
    public static final int OplusOS_11_2 = 21;
    public static final int OplusOS_11_3 = 22;
    public static final int OplusOS_12_0 = 23;
    public static final int OplusOS_12_1 = 24;
    public static final int OplusOS_12_2 = 25;

    @Deprecated
    public static final int OplusOS_13_0 = 26;

    @Deprecated
    public static final int OplusOS_13_1 = 27;
    public static final int OplusOS_1_0 = 1;
    public static final int OplusOS_1_2 = 2;
    public static final int OplusOS_1_4 = 3;
    public static final int OplusOS_2_0 = 4;
    public static final int OplusOS_2_1 = 5;
    public static final int OplusOS_3_0 = 6;
    public static final int OplusOS_3_1 = 7;
    public static final int OplusOS_3_2 = 8;
    public static final int OplusOS_5_0 = 9;
    public static final int OplusOS_5_1 = 10;
    public static final int OplusOS_5_2 = 11;
    public static final int OplusOS_6_0 = 12;
    public static final int OplusOS_6_1 = 13;
    public static final int OplusOS_6_2 = 14;
    public static final int OplusOS_6_7 = 15;
    public static final int OplusOS_7_0 = 16;
    public static final int OplusOS_7_1 = 17;
    public static final int OplusOS_7_2 = 18;
    private static final String REVISE_DEVICE_NAME = "revise_device_name";
    private static final String SECURE_SETTINGS_BLUETOOTH_NAME = "bluetooth_name";
    private static final String TAG = "com.oplus.os";
    public static final int UNKNOWN = 0;
    public static final String MARKET = getString(OplusPropertyList.PROPERTY_OPLUS_VENDOR_MARKET_NAME);
    private static final String[] VERSIONS = {"V1.0", "V1.2", "V1.4", "V2.0", "V2.1", "V3.0", "V3.1", "V3.2", "V5.0", "V5.1", "V5.2", "V6.0", "V6.1", "V6.2", "V6.7", "V7", "V7.1", "V7.2", "V11", "V11.1", "V11.2", "V11.3", "V12", "V12.1", "V12.2", "V13", "V13.1", "V13.1.1", "V13.2", "V14.0", "V14.0.1", "V14.0.2", "V14.1.0", "V15.0.0", null};

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static final class OsdkVersionCodes {
        public static final int OS_13_0 = 26;
        public static final int OS_13_1 = 27;
        public static final int OS_13_1_1 = 28;
        public static final int OS_13_2 = 29;
        public static final int OS_14_0 = 30;
        public static final int OS_14_0_1 = 31;
        public static final int OS_14_0_2 = 32;
        public static final int OS_14_1_0 = 33;
        public static final int OS_15_0_0 = 34;
        public static final int OS_15_0_1 = 35;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class VERSION {
        public static final String RELEASE = OplusBuild.getVersionProp("ro.build.version.oplusrom");
        public static final int SDK_VERSION = SystemProperties.getInt("ro.build.version.oplus.api", OplusBuild.m1053$$Nest$smgetOsVersion());
        public static final int SDK_SUB_VERSION = SystemProperties.getInt("ro.build.version.oplus.sub_api", 1);
    }

    /* renamed from: -$$Nest$smgetOsVersion, reason: not valid java name */
    static /* bridge */ /* synthetic */ int m1053$$Nest$smgetOsVersion() {
        return getOsVersion();
    }

    public static int getOplusOSVERSION() {
        int osVersion = VERSION.SDK_VERSION;
        if (osVersion != 0 && osVersion > 33) {
            return osVersion;
        }
        return getOsVersion();
    }

    private static int getOsVersion() {
        String release = VERSION.RELEASE;
        String osVersion = "V" + release;
        for (int i = VERSIONS.length - 2; i >= 0; i--) {
            if (!TextUtils.isEmpty(release) && (release.startsWith(VERSIONS[i]) || osVersion.startsWith(VERSIONS[i]))) {
                return i + 1;
            }
        }
        return 24;
    }

    @Deprecated
    public static boolean setDeviceName(String name) {
        return true;
    }

    @Deprecated
    public static String getDeviceName() {
        return null;
    }

    public static String getDeviceName(Context context) {
        String name = Settings.Global.getString(context.getContentResolver(), REVISE_DEVICE_NAME);
        if (name != null && name.length() != 0 && !name.trim().isEmpty()) {
            return name;
        }
        String name2 = Settings.Global.getString(context.getContentResolver(), "device_name");
        if (name2 != null && name2.length() != 0 && !name2.trim().isEmpty()) {
            return name2;
        }
        String name3 = SystemProperties.get(OplusPropertyList.PROPERTY_OPLUS_VENDOR_MARKET_NAME, "");
        if (!TextUtils.isEmpty(name3)) {
            putDeviceName(context, name3);
            return name3;
        }
        return Build.MODEL;
    }

    public static void putDeviceName(Context context, String deviceName) {
        if (deviceName != null) {
            String oldDeviceName = Settings.Global.getString(context.getContentResolver(), REVISE_DEVICE_NAME);
            if (oldDeviceName != null && oldDeviceName.length() != 0 && !oldDeviceName.trim().isEmpty()) {
                Settings.Global.putString(context.getContentResolver(), REVISE_DEVICE_NAME, deviceName);
            } else {
                Settings.Global.putString(context.getContentResolver(), "device_name", deviceName);
            }
        }
    }

    @Deprecated
    public static void setDeviceName(Context context, String deviceName) {
        WifiP2pManager wifiP2pManager;
        WifiP2pManager.Channel channel;
        if (deviceName != null && !deviceName.trim().isEmpty()) {
            putDeviceName(context, deviceName);
            WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
            if (wifiManager.isWifiEnabled() && (wifiP2pManager = (WifiP2pManager) context.getSystemService("wifip2p")) != null && (channel = wifiP2pManager.initialize(context, context.getMainLooper(), null)) != null) {
                wifiP2pManager.setDeviceName(channel, deviceName, null);
            }
            BluetoothAdapter adapter = BluetoothAdapter.getDefaultAdapter();
            if (adapter != null && adapter.isEnabled()) {
                adapter.setName(deviceName);
            }
        }
    }

    public static int getCurrentOSFlag(int sdkVersion, int subSdkVersion) {
        if (sdkVersion < 34) {
            return 0;
        }
        switch (sdkVersion) {
            case 34:
                return checkOS1500flag();
            default:
                Log.e(TAG, "INVALID api level");
                return 0;
        }
    }

    private static int checkOS1500flag() {
        if (Flags.coloros1500Toggle()) {
            Log.i(TAG, "getCurrentOSFlag 15 flag return true");
            return 1;
        }
        Log.i(TAG, "getCurrentOSFlag 15 flag return false");
        return 2;
    }

    private static String getString(String property) {
        return SystemProperties.get(property, OplusPropertyList.UNKNOWN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getVersionProp(String property) {
        if ((OplusPropertyList.VERSION_CONFIDENTIAL.equals("true") || OplusPropertyList.VERSION_SOFTWARECONFIDENTIAL.equals("true")) && !OplusPropertyList.BUILD_VERSION_OPLUSROM_CONFIDENTIAL.equals("")) {
            return OplusPropertyList.BUILD_VERSION_OPLUSROM_CONFIDENTIAL;
        }
        if (OplusPropertyList.VERSION_CONFIDENTIAL.equals("false") && !OplusPropertyList.BUILD_VERSION_OPLUSROM_CONFIDENTIAL.equals("") && OplusPropertyList.VERSION_UPGRADE_DECRYPT_CONFIG.equals("true")) {
            return OplusPropertyList.BUILD_VERSION_OPLUSROM_CONFIDENTIAL;
        }
        return SystemProperties.get(property, OplusPropertyList.UNKNOWN);
    }
}
