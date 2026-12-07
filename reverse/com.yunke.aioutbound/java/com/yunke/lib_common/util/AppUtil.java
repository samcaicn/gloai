package com.yunke.lib_common.util;
public final class AppUtil {
    public static final com.yunke.lib_common.util.AppUtil INSTANCE;
    private static com.yunke.lib_common.bean.PhoneBrandEnum cachedPhoneType;
    private static long inAppNavUntil;
    private static android.os.PowerManager mPowerManager;
    private static final android.os.PowerManager$WakeLock mWakeLock;
    private static kotlin.jvm.functions.Function0 userLeaveListener;

    static AppUtil()
    {
        com.yunke.lib_common.util.AppUtil.INSTANCE = new com.yunke.lib_common.util.AppUtil();
        return;
    }

    private AppUtil()
    {
        return;
    }

    public static synthetic void a(android.os.PowerManager$WakeLock p0)
    {
        com.yunke.lib_common.util.AppUtil.setWakeLock$lambda$0(p0);
        return;
    }

    public static synthetic void b()
    {
        com.yunke.lib_common.util.AppUtil.checkScreenOffAndDelayOn$lambda$0();
        return;
    }

    private static final void checkScreenOffAndDelayOn$lambda$0()
    {
        return;
    }

    public static final String getAndroidID(android.content.Context p1)
    {
        p1.getClass();
        return android.provider.Settings$Secure.getString(p1.getContentResolver(), "android_id");
    }

    public static final String getDevice()
    {
        return android.os.Build.DEVICE;
    }

    public static final String getDeviceAndroidVersion()
    {
        return android.os.Build$VERSION.RELEASE;
    }

    public static final String getDeviceBoard()
    {
        return android.os.Build.BOARD;
    }

    public static final String getDeviceBrand()
    {
        return android.os.Build.BRAND;
    }

    public static final String getDeviceInfo()
    {
        String v0_1 = new StringBuilder("设备信息 ：\n");
        String v1_1 = com.yunke.lib_common.util.AppUtil.getDeviceManufacturer();
        String v2_13 = new StringBuilder("DeviceManufacturer=");
        v2_13.append(v1_1);
        v2_13.append("\n");
        v0_1.append(v2_13.toString());
        String v2_1 = com.yunke.lib_common.util.AppUtil.getDeviceProduct();
        StringBuilder v3_1 = new StringBuilder("DeviceProduct=");
        v3_1.append(v2_1);
        v3_1.append("\n");
        v0_1.append(v3_1.toString());
        String v2_3 = com.yunke.lib_common.util.AppUtil.getDeviceBrand();
        StringBuilder v3_3 = new StringBuilder("DeviceBrand=");
        v3_3.append(v2_3);
        v3_3.append("\n");
        v0_1.append(v3_3.toString());
        String v2_5 = com.yunke.lib_common.util.AppUtil.getDevice();
        StringBuilder v3_5 = new StringBuilder("Device=");
        v3_5.append(v2_5);
        v3_5.append("\n");
        v0_1.append(v3_5.toString());
        String v2_7 = com.yunke.lib_common.util.AppUtil.getDeviceModel();
        StringBuilder v3_7 = new StringBuilder("DeviceModel=");
        v3_7.append(v2_7);
        v3_7.append("\n");
        v0_1.append(v3_7.toString());
        String v2_10 = com.yunke.lib_common.util.AppUtil.getDeviceBoard();
        StringBuilder v3_9 = new StringBuilder("DeviceBoard=");
        v3_9.append(v2_10);
        v3_9.append("\n");
        v0_1.append(v3_9.toString());
        String v2_12 = com.yunke.lib_common.util.AppUtil.getDeviceSDK();
        StringBuilder v3_12 = new StringBuilder("DeviceSDK=");
        v3_12.append(v2_12);
        v3_12.append("\n");
        v0_1.append(v3_12.toString());
        String v2_15 = com.yunke.lib_common.util.AppUtil.getDeviceAndroidVersion();
        StringBuilder v3_14 = new StringBuilder("DeviceAndroidVersion=");
        v3_14.append(v2_15);
        v3_14.append("\n");
        v0_1.append(v3_14.toString());
        return v0_1.toString();
    }

    public static final String getDeviceManufacturer()
    {
        return android.os.Build.MANUFACTURER;
    }

    public static final String getDeviceModel()
    {
        return android.os.Build.MODEL;
    }

    public static final String getDeviceProduct()
    {
        return android.os.Build.PRODUCT;
    }

    public static final int getDeviceSDK()
    {
        return android.os.Build$VERSION.SDK_INT;
    }

    public static final String getDeviceUUid(android.content.Context p5)
    {
        p5.getClass();
        String v5_4 = com.yunke.lib_common.util.AppUtil.getAndroidID(p5);
        if (v5_4 == null) {
            v5_4 = "";
        }
        return new java.util.UUID(((long) v5_4.hashCode()), (((long) v5_4.hashCode()) << 32)).toString();
    }

    public static final String getIpAddressString()
    {
        try {
            String v0_0 = java.net.NetworkInterface.getNetworkInterfaces();
            v0_0.getClass();
            String v0_4 = kotlin.collections.CollectionsKt.iterator(v0_0);
        } catch (String v0_1) {
            v0_1.printStackTrace();
            return "0.0.0.0";
        }
        while (v0_4.hasNext()) {
            java.util.Iterator v1_1 = ((java.net.NetworkInterface) v0_4.next()).getInetAddresses();
            v1_1.getClass();
            java.util.Iterator v1_2 = kotlin.collections.CollectionsKt.iterator(v1_1);
            while (v1_2.hasNext()) {
                java.net.Inet4Address v2_2 = ((java.net.InetAddress) v1_2.next());
                if (((v2_2 instanceof java.net.Inet4Address)) && (!((java.net.Inet4Address) v2_2).isLoopbackAddress())) {
                    String v0_3 = ((java.net.Inet4Address) v2_2).getHostAddress();
                    v0_3.getClass();
                    return v0_3;
                }
            }
        }
        return "0.0.0.0";
    }

    public static final int getNavigationBarHeight(android.content.Context p4)
    {
        p4.getClass();
        android.content.res.Resources v0 = p4.getResources();
        v0.getClass();
        int v1_1 = v0.getIdentifier("navigation_bar_height", "dimen", "android");
        if ((v1_1 <= 0) || (!com.yunke.lib_common.util.AppUtil.INSTANCE.hasNavigationBar(p4))) {
            return 0;
        } else {
            return v0.getDimensionPixelSize(v1_1);
        }
    }

    public static final String getNetIp()
    {
        String v0 = "";
        String v1_0 = 0;
        try {
            int v2_3 = new java.net.URL("http://pv.sohu.com/cityjson?ie=utf-8").openConnection();
            v2_3.getClass();
            int v2_0 = ((java.net.HttpURLConnection) v2_3);
        } catch (String v3_1) {
            v2_0 = 0;
            v3_1.printStackTrace();
            if (v1_0 != null) {
                v1_0.close();
            }
            v2_0.getClass();
            v2_0.disconnect();
            com.yunke.lib_common.util.LogUtil.e("getNetIp", v0);
            return v0;
        } catch (String v3_0) {
            v2_0 = 0;
            v3_0.printStackTrace();
            if (v1_0 != null) {
                v1_0.close();
            }
            v2_0.getClass();
        } catch (String v0) {
            v2_0 = 0;
            if (v1_0 == null) {
                v2_0.getClass();
                v2_0.disconnect();
            } else {
                v1_0.close();
            }
            throw v0;
        }
        if (v2_0.getResponseCode() == 200) {
            v1_0 = v2_0.getInputStream();
            String v3_4 = new java.io.BufferedReader(new java.io.InputStreamReader(v1_0, "utf-8"));
            boolean v4_4 = new StringBuilder();
            while(true) {
                String v5_1 = v3_4.readLine();
                if (v5_1 == null) {
                    break;
                }
                StringBuilder v6_1 = new StringBuilder();
                v6_1.append("\n                            ");
                v6_1.append(v5_1);
                v6_1.append("\n                            \n                            ");
                v4_4.append(kotlin.text.StringsKt.trimIndent(v6_1.toString()));
            }
            String v3_7 = java.util.regex.Pattern.compile("((?:(?:25[0-5]|2[0-4]\\d|((1\\d{2})|([1-9]?\\d)))\\.){3}(?:25[0-5]|2[0-4]\\d|((1\\d{2})|([1-9]?\\d))))");
            v3_7.getClass();
            String v3_8 = v3_7.matcher(v4_4.toString());
            v3_8.getClass();
            if (v3_8.find()) {
                String v3_9 = v3_8.group();
                v3_9.getClass();
                v0 = v3_9;
            }
        }
        if (v1_0 == null) {
        } else {
            v1_0.close();
        }
    }

    public static final String getPhoneIMEI(android.content.Context p6)
    {
        p6.getClass();
        if (af2.m(p6, "android.permission.READ_PHONE_STATE") == 0) {
            boolean v2_0 = p6.getSystemService("phone");
            if ((v2_0 instanceof android.telephony.TelephonyManager)) {
                if (android.os.Build$VERSION.SDK_INT < 29) {
                    int v4_4 = ((android.telephony.TelephonyManager) v2_0).getImei();
                    if (v4_4 == 0) {
                        v4_4 = ((android.telephony.TelephonyManager) v2_0).getDeviceId();
                        if (v4_4 == 0) {
                            v4_4 = "";
                        }
                    }
                    if (!android.text.TextUtils.isEmpty(v4_4)) {
                        return v4_4;
                    }
                } else {
                    return android.provider.Settings$System.getString(p6.getContentResolver(), "android_id");
                }
            }
        }
        String v0_3 = Class.forName("android.os.SystemProperties").getMethod("get", new Class[] {String, String})).invoke(0, new Object[] {"ril.gsm.imei", ""}));
        v0_3.getClass();
        String v0_4 = ((String) v0_3);
        if (android.text.TextUtils.isEmpty(v0_4)) {
            return android.provider.Settings$System.getString(p6.getContentResolver(), "android_id");
        } else {
            java.util.List v6_6;
            java.util.List v6_5 = new kotlin.text.Regex(",").split(v0_4, 0);
            if (v6_5.isEmpty()) {
                v6_6 = kotlin.collections.CollectionsKt.emptyList();
            } else {
                int v3_3 = v6_5.listIterator(v6_5.size());
                while (v3_3.hasPrevious()) {
                    if (((String) v3_3.previous()).length() != 0) {
                        v6_6 = kotlin.collections.CollectionsKt.take(((Iterable) v6_5), (v3_3.nextIndex() + 1));
                    } else {
                    }
                }
            }
            int v3_6 = new String[0];
            java.util.List v6_10 = ((String[]) ((java.util.Collection) v6_6).toArray(v3_6));
            if (v6_10.length <= 0) {
                return v0_4;
            } else {
                return v6_10[0];
            }
        }
    }

    public static final com.yunke.lib_common.bean.PhoneBrandEnum getPhoneType()
    {
        String v0_0 = com.yunke.lib_common.util.AppUtil.cachedPhoneType;
        if (v0_0 == null) {
            String v0_1 = android.os.Build.BRAND;
            String v1_0 = "";
            if (v0_1 == null) {
                v0_1 = "";
            }
            String v0_5 = kotlin.text.StringsKt.trim(v0_1).toString();
            String v2_0 = android.os.Build.MANUFACTURER;
            if (v2_0 != null) {
                v1_0 = v2_0;
            }
            String v1_2 = kotlin.text.StringsKt.trim(v1_0).toString();
            String v2_1 = com.yunke.lib_common.util.AppUtil.INSTANCE;
            com.yunke.lib_common.bean.PhoneBrandEnum v3_0 = v2_1.resolveBrand(v0_5);
            if (v3_0 == null) {
                v3_0 = v2_1.resolveBrand(v1_2);
            }
            if (v3_0 == null) {
                com.yunke.lib_common.util.LogUtil.w("PhoneBrandEnum", s12.k("★ 未识别品牌 brand=", v0_5, ", manufacturer=", v1_2, ", fallback=OPPO"));
                v3_0 = com.yunke.lib_common.bean.PhoneBrandEnum.OPPO;
            }
            String v0_2 = qq0.m("手机品牌识别: brand=", v0_5, ", manufacturer=", v1_2, " → ");
            v0_2.append(v3_0);
            com.yunke.lib_common.util.LogUtil.w("PhoneBrandEnum", v0_2.toString());
            com.yunke.lib_common.util.AppUtil.cachedPhoneType = v3_0;
            return v3_0;
        } else {
            return v0_0;
        }
    }

    public static final int getStatusBarHeight()
    {
        int v0_0 = android.content.res.Resources.getSystem();
        v0_0.getClass();
        return v0_0.getDimensionPixelSize(v0_0.getIdentifier("status_bar_height", "dimen", "android"));
    }

    public static final String getTopActivity(android.content.Context p1)
    {
        p1.getClass();
        String v1_5 = p1.getSystemService("activity");
        v1_5.getClass();
        String v1_3 = p2.d(((android.app.ActivityManager$RunningTaskInfo) ((android.app.ActivityManager) v1_5).getRunningTasks(1).get(0)));
        v1_3.getClass();
        return v1_3.getClassName();
    }

    private final boolean hasNavigationBar(android.content.Context p4)
    {
        int v3_1;
        int v3_0 = p4.getResources();
        v3_0.getClass();
        boolean v4_7 = v3_0.getIdentifier("config_showNavigationBar", "bool", "android");
        if (v4_7) {
            v3_1 = 0;
        } else {
            v3_1 = v3_0.getBoolean(v4_7);
        }
        try {
            boolean v4_2 = Class.forName("android.os.SystemProperties");
            boolean v4_3 = v4_2.getMethod("get", new Class[] {String})).invoke(v4_2, new Object[] {"qemu.hw.mainkeys"}));
            v4_3.getClass();
            boolean v4_4 = ((String) v4_3);
        } catch (Exception) {
            return v3_1;
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual("1", v4_4)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual("0", v4_4)) {
                return v3_1;
            } else {
                v3_1 = 1;
                return v3_1;
            }
        } else {
            return 0;
        }
    }

    public static final boolean isSimInserted(android.content.Context p2)
    {
        p2.getClass();
        try {
            int v2_3 = p2.getSystemService("phone");
        } catch (int v2_4) {
            v2_4.printStackTrace();
            return 0;
        }
        if (!(v2_3 instanceof android.telephony.TelephonyManager)) {
            return 0;
        } else {
            int v2_2 = ((android.telephony.TelephonyManager) v2_3).getSimState();
            if ((v2_2 == 1) || (v2_2 == 0)) {
                return 0;
            } else {
                return 1;
            }
        }
    }

    private final com.yunke.lib_common.bean.PhoneBrandEnum resolveBrand(String p3)
    {
        if (p3.length() != 0) {
            com.yunke.lib_common.bean.PhoneBrandEnum v2_2 = p3.toLowerCase(java.util.Locale.ROOT);
            v2_2.getClass();
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v2_2, "xiaomi")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v2_2, "mi")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v2_2, "redmi")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v2_2, "poco")) && ((!kotlin.text.StringsKt.Y(v2_2, "xiaomi")) && (!kotlin.text.StringsKt.Y(v2_2, "redmi"))))))) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_2, "oppo")) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_2, "realme")) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_2, "meizu")) {
                            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v2_2, "motorola")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v2_2, "moto"))) {
                                if ((!kotlin.jvm.internal.Intrinsics.areEqual(v2_2, "huawei")) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v2_2, "hinova")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v2_2, "ptac")))) {
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_2, "honor")) {
                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_2, "lenovo")) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(v2_2, "vivo")) {
                                                return com.yunke.lib_common.bean.PhoneBrandEnum.VIVO;
                                            }
                                        } else {
                                            return com.yunke.lib_common.bean.PhoneBrandEnum.LENOVO;
                                        }
                                    } else {
                                        return com.yunke.lib_common.bean.PhoneBrandEnum.HONOR;
                                    }
                                } else {
                                    return com.yunke.lib_common.bean.PhoneBrandEnum.HUAWEI;
                                }
                            } else {
                                return com.yunke.lib_common.bean.PhoneBrandEnum.MOTOROLA;
                            }
                        } else {
                            return com.yunke.lib_common.bean.PhoneBrandEnum.MEIZU;
                        }
                    } else {
                        return com.yunke.lib_common.bean.PhoneBrandEnum.REALME;
                    }
                } else {
                    return com.yunke.lib_common.bean.PhoneBrandEnum.OPPO;
                }
            } else {
                return com.yunke.lib_common.bean.PhoneBrandEnum.XIAOMI;
            }
        }
        return 0;
    }

    private static final void setWakeLock$lambda$0(android.os.PowerManager$WakeLock p2)
    {
        try {
            if (p2.isHeld()) {
                p2.release();
            }
        } catch (String v2_2) {
            String v0_3 = new StringBuilder("WakeLock release error: ");
            v0_3.append(v2_2);
            com.yunke.lib_common.util.LogUtil.e("testTAGG", v0_3.toString());
            return;
        }
        return;
    }

    public final void checkScreenOffAndDelayOn(android.content.Context p8)
    {
        p8.getClass();
        int v7_4 = p8.getSystemService("power");
        v7_4.getClass();
        com.yunke.lib_common.util.AppUtil.mPowerManager = ((android.os.PowerManager) v7_4);
        int v7_7 = p8.getSystemService("device_policy");
        v7_7.getClass();
        int v7_1 = ((android.app.admin.DevicePolicyManager) v7_7);
        if (!v7_1.isAdminActive(new android.content.ComponentName(p8, android.app.admin.DeviceAdminReceiver))) {
            com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, p8, p8.getString(com.yunke.lib_common.R$string.no_device_admin_permission), 0, 4, 0);
            return;
        } else {
            v7_1.lockNow();
            int v7_3 = new android.os.Handler;
            v7_3();
            v7_3.post(new sb(29));
            return;
        }
    }

    public final void copyText(String p7, android.content.Context p8)
    {
        p7.getClass();
        p8.getClass();
        int v6_2 = p8.getSystemService("clipboard");
        v6_2.getClass();
        ((android.content.ClipboardManager) v6_2).setPrimaryClip(android.content.ClipData.newPlainText("", p7));
        com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, p8, p8.getString(com.yunke.lib_common.R$string.copy_success), 0, 4, 0);
        return;
    }

    public final void displayMetrics(android.app.Activity p6)
    {
        p6.getClass();
        String v0_1 = new android.util.DisplayMetrics();
        try {
            String v6_6 = p6.getWindow().getWindowManager().getDefaultDisplay();
            v6_6.getClass();
            v6_6.getMetrics(v0_1);
            String v1_1 = new android.graphics.Point();
            android.view.Display.getMethod("getRealSize", new Class[] {android.graphics.Point})).invoke(v6_6, new Object[] {new Object[] {v1_1})}));
            String v6_1 = v1_1.x;
            String v1_2 = v1_1.y;
            StringBuilder v2_3 = new StringBuilder();
            v2_3.append(v6_1);
            v2_3.append(" x ");
            v2_3.append(v1_2);
            String v6_3 = v2_3.toString();
            String v0_3 = String.valueOf(v0_1.densityDpi);
            String v1_4 = new StringBuilder();
            v1_4.append(v0_3);
            v1_4.append(" dpi");
            String v0_5 = v1_4.toString();
            StringBuilder v2_5 = new StringBuilder("分辨率为:");
            v2_5.append(v6_3);
            v2_5.append("-----像素密度为:-+-");
            v2_5.append(v0_5);
            com.yunke.lib_common.util.LogUtil.i("displayMetrics", v2_5.toString());
            return;
        } catch (Exception v5_3) {
            v5_3.printStackTrace();
            return;
        }
    }

    public final android.net.wifi.WifiInfo fetchSSIDInfo(android.content.Context p1)
    {
        if (p1 != null) {
            android.net.wifi.WifiInfo v0_1 = p1.getSystemService("wifi");
            v0_1.getClass();
            return ((android.net.wifi.WifiManager) v0_1).getConnectionInfo();
        } else {
            return 0;
        }
    }

    public final String getAppName(android.content.Context p4)
    {
        this = 0;
        if (p4 != null) {
            int v2 = 0;
            android.content.pm.ApplicationInfo v0_2 = p4.getPackageManager().getPackageInfo(p4.getPackageName(), 0);
            v0_2.getClass();
            android.content.pm.ApplicationInfo v0_0 = v0_2.applicationInfo;
            if (v0_0 != null) {
                v2 = v0_0.labelRes;
            }
            if (v2 == 0) {
                if (v0_0 != null) {
                    CharSequence v4_1 = v0_0.nonLocalizedLabel;
                    if (v4_1 != null) {
                        this = v4_1.toString();
                    }
                }
                return this;
            } else {
                this = p4.getResources().getString(v2);
                return this;
            }
        }
        return this;
    }

    public final int getDormant(android.content.Context p1)
    {
        p1.getClass();
        try {
            return android.provider.Settings$System.getInt(p1.getContentResolver(), "screen_off_timeout");
        } catch (int v0_2) {
            v0_2.printStackTrace();
            return 0;
        }
    }

    public final String getMacAddress()
    {
        try {
            java.net.SocketException v0_1 = new StringBuffer();
        } catch (String v7_2) {
            v7_2.printStackTrace();
            return "";
        }
        int v1_5 = java.net.NetworkInterface.getByName("eth1");
        if (v1_5 == 0) {
            v1_5 = java.net.NetworkInterface.getByName("wlan0");
        }
        if (v1_5 != 0) {
            int v1_0 = v1_5.getHardwareAddress();
            v1_0.getClass();
            int v2 = v1_0.length;
            int v3 = 0;
            while (v3 < v2) {
                v0_1.append(String.format("%02X:", java.util.Arrays.copyOf(new Object[] {Byte.valueOf(v1_0[v3])}), 1)));
                v3++;
            }
            if (v0_1.length() > 0) {
                v0_1.deleteCharAt((v0_1.length() - 1));
            }
            return v0_1.toString();
        } else {
            return "02:00:00:00:00:02";
        }
    }

    public final int getVersionCode(android.content.Context p2)
    {
        p2.getClass();
        String v0 = p2.getPackageName();
        v0.getClass();
        return this.getVersionCode(p2, v0);
    }

    public final int getVersionCode(android.content.Context p1, String p2)
    {
        p1.getClass();
        p2.getClass();
        try {
            android.content.pm.PackageManager$NameNotFoundException v0_2 = p1.getPackageManager().getPackageInfo(p2, 0);
            v0_2.getClass();
            return v0_2.versionCode;
        } catch (android.content.pm.PackageManager$NameNotFoundException v0_0) {
            v0_0.printStackTrace();
            return 0;
        }
    }

    public final String getVersionName(android.content.Context p3)
    {
        p3.getClass();
        try {
            android.content.pm.PackageManager$NameNotFoundException v3_4 = p3.getPackageManager().getPackageInfo(p3.getPackageName(), 0);
            v3_4.getClass();
            android.content.pm.PackageManager$NameNotFoundException v3_1 = v3_4.versionName;
        } catch (android.content.pm.PackageManager$NameNotFoundException v3_2) {
            v3_2.printStackTrace();
            return "";
        }
        if (v3_1 != null) {
            return v3_1;
        } else {
            return "";
        }
    }

    public final boolean isAndroid15OrAbove()
    {
        if (android.os.Build$VERSION.SDK_INT < 35) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean isAppInstalled(android.content.Context p1, String p2)
    {
        p1.getClass();
        p2.getClass();
        try {
            p1.getPackageManager().getApplicationInfo(p2, 1);
            return 1;
        } catch (android.content.pm.PackageManager$NameNotFoundException) {
            return 0;
        }
    }

    public final void markInAppNavigation()
    {
        com.yunke.lib_common.util.AppUtil.inAppNavUntil = (android.os.SystemClock.uptimeMillis() + 1000);
        return;
    }

    public final void markInAppNavigation(android.content.Context p3, android.content.Intent p4)
    {
        String v2_2;
        p3.getClass();
        p4.getClass();
        String v2_1 = p4.getComponent();
        if (v2_1 == null) {
            v2_2 = p4.getPackage();
            if (v2_2 == null) {
                String v2_0 = 0;
                Object v4_2;
                Object v4_1 = p4.resolveActivity(p3.getPackageManager());
                if (v4_1 == null) {
                    v4_2 = 0;
                } else {
                    v4_2 = v4_1.getPackageName();
                }
                Object v4_5 = kotlin.Result.constructor-impl(v4_2);
                if (!kotlin.Result.isFailure-impl(v4_5)) {
                    v2_0 = v4_5;
                }
                v2_2 = ((String) v2_0);
            }
        } else {
            v2_2 = v2_1.getPackageName();
            if (v2_2 == null) {
            }
        }
        if ((v2_2 == null) || (kotlin.jvm.internal.Intrinsics.areEqual(v2_2, p3.getPackageName()))) {
            com.yunke.lib_common.util.AppUtil.inAppNavUntil = (android.os.SystemClock.uptimeMillis() + 1000);
            return;
        } else {
            return;
        }
    }

    public final void notifyUserLeaving()
    {
        if (android.os.SystemClock.uptimeMillis() >= com.yunke.lib_common.util.AppUtil.inAppNavUntil) {
            kotlin.jvm.functions.Function0 v4_1 = com.yunke.lib_common.util.AppUtil.userLeaveListener;
            if (v4_1 != null) {
                v4_1.invoke();
            }
        }
        return;
    }

    public final void setDormant(int p2, android.content.Context p3)
    {
        p3.getClass();
        android.net.Uri v1_0 = new StringBuilder;
        v1_0("-----休眠时间 time  ");
        v1_0.append(p2);
        com.yunke.lib_common.util.LogUtil.i("testTEst", v1_0.toString());
        android.provider.Settings$System.putInt(p3.getContentResolver(), "screen_off_timeout", p2);
        android.net.Uri v1_2 = android.provider.Settings$System.getUriFor("screen_off_timeout");
        v1_2.getClass();
        p3.getContentResolver().notifyChange(v1_2, 0);
        return;
    }

    public final void setUserLeaveListener(kotlin.jvm.functions.Function0 p1)
    {
        com.yunke.lib_common.util.AppUtil.userLeaveListener = p1;
        return;
    }

    public final void setWakeLock(android.content.Context p4)
    {
        p4.getClass();
        try {
            String v3_3 = p4.getSystemService("power");
            v3_3.getClass();
            String v3_5 = ((android.os.PowerManager) v3_3).newWakeLock(6, "TAG");
            v3_5.acquire();
            new android.os.Handler().postDelayed(new g4(v3_5, 2), 3000);
            return;
        } catch (String v3_1) {
            v3_1.printStackTrace();
            com.yunke.lib_common.util.LogUtil.e("testTAGG", String.valueOf(v3_1));
            return;
        }
    }
}
