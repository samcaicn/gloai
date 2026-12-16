package com.bytedance.android.livesdk.open.utils;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.AppOpsManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.media.AudioManager;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.PowerManager;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.SystemHookUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class DeviceUtil {
    private static final int CONCAVE_SCREEN = 1;
    private static final int NORMAL_SCREEN = 0;
    private static int cpuCores = -1;
    private static int cpuMaxFreqKHZ = -1;
    private static final Pattern cpu_nums_pattern = Pattern.compile("^0-([\\d]+)$");
    public static boolean sIsMiui = false;
    public static boolean sIsInited = false;
    private static int mScreenType = -1;
    private static int sSamsungPunchHoleScreenState = -1;

    private DeviceUtil() {
    }

    public static int getCpuCoreNumbers() {
        int i = cpuCores;
        if (i > 0) {
            return i;
        }
        int cpuCoreNumberFromFile = getCpuCoreNumberFromFile("/sys/devices/system/cpu/possible");
        if (cpuCoreNumberFromFile < 0) {
            cpuCoreNumberFromFile = getCpuCoreNumberFromFile("/sys/devices/system/cpu/present");
        }
        if (cpuCoreNumberFromFile < 0) {
            cpuCoreNumberFromFile = getCpuCoreNumberFromCpuFiles("/sys/devices/system/cpu/");
        }
        if (cpuCoreNumberFromFile < 0) {
            cpuCoreNumberFromFile = Runtime.getRuntime().availableProcessors();
        }
        cpuCores = cpuCoreNumberFromFile;
        return cpuCoreNumberFromFile;
    }

    private static int getCpuCoreNumberFromFile(String str) {
        BufferedReader bufferedReader;
        String readLine;
        BufferedReader bufferedReader2 = null;
        try {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(str)));
                try {
                    readLine = bufferedReader.readLine();
                } catch (Throwable unused) {
                    bufferedReader2 = bufferedReader;
                    if (bufferedReader2 == null) {
                        return -1;
                    }
                    bufferedReader2.close();
                    return -1;
                }
            } catch (IOException unused2) {
                return -1;
            }
        } catch (Throwable unused3) {
        }
        if (readLine == null) {
            bufferedReader.close();
            return -1;
        }
        int cpuCoreNumberFromString = getCpuCoreNumberFromString(readLine);
        try {
            bufferedReader.close();
        } catch (IOException unused4) {
        }
        return cpuCoreNumberFromString;
    }

    private static int getCpuCoreNumberFromString(String str) {
        Matcher matcher = cpu_nums_pattern.matcher(str);
        if (matcher.matches()) {
            try {
                return Integer.parseInt(matcher.group(1)) + 1;
            } catch (NumberFormatException unused) {
            }
        }
        return -1;
    }

    private static int getCpuCoreNumberFromCpuFiles(String str) {
        try {
            File[] listFiles = new File(str).listFiles(new FilenameFilter() { // from class: com.bytedance.android.livesdk.open.utils.DeviceUtil.1
                private final Pattern cpuFilePattern = Pattern.compile("^cpu[\\d]+$");

                @Override // java.io.FilenameFilter
                public boolean accept(File file, String str2) {
                    return this.cpuFilePattern.matcher(str2).matches();
                }
            });
            if (listFiles == null || listFiles.length <= 0) {
                return -1;
            }
            return listFiles.length;
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static int getCpuMaxFreqKHZ() {
        int i;
        int i2 = cpuMaxFreqKHZ;
        if (i2 > 0) {
            return i2;
        }
        int cpuCoreNumbers = getCpuCoreNumbers();
        int i3 = -1;
        for (int i4 = 0; i4 < cpuCoreNumbers; i4++) {
            BufferedReader bufferedReader = null;
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new FileInputStream("/sys/devices/system/cpu/cpu" + i4 + "/cpufreq/cpuinfo_max_freq")));
                try {
                    String readLine = bufferedReader2.readLine();
                    if (readLine != null) {
                        try {
                            i = Integer.parseInt(readLine);
                        } catch (NumberFormatException unused) {
                            i = -1;
                        }
                        i3 = Math.max(i3, i);
                    }
                    try {
                        bufferedReader2.close();
                    } catch (IOException unused2) {
                    }
                } catch (Throwable unused3) {
                    bufferedReader = bufferedReader2;
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                }
            } catch (Throwable unused4) {
            }
        }
        cpuMaxFreqKHZ = i3;
        return i3;
    }

    public static Pair<Long, Boolean> getMemoryMsg(Context context) {
        ActivityManager activityManager = (ActivityManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getSystemService("activity"), ActivityManager.class, "com.byted.broadcast.lite");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return Pair.create(Long.valueOf(memoryInfo.availMem), Boolean.valueOf(memoryInfo.lowMemory));
    }

    public static PowerManager.WakeLock acquireWakeLock(Context context, int i, String str) {
        return acquireWakeLock((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), i, str, 0L);
    }

    public static PowerManager.WakeLock acquireWakeLock(Context context, int i, String str, long j) {
        try {
            PowerManager.WakeLock newWakeLock = ((PowerManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSystemService("power"), PowerManager.class, "com.byted.broadcast.lite")).newWakeLock(i, str);
            newWakeLock.setReferenceCounted(false);
            if (j > 0) {
                newWakeLock.acquire(j);
            } else {
                newWakeLock.acquire();
            }
            return newWakeLock;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public static WifiManager.WifiLock acquireWifiLock(Context context, String str) {
        try {
            WifiManager.WifiLock createWifiLock = ((WifiManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSystemService("wifi"), WifiManager.class, "com.byted.broadcast.lite")).createWifiLock(str);
            createWifiLock.setReferenceCounted(false);
            createWifiLock.acquire();
            return createWifiLock;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public static void releaseWakeLock(PowerManager.WakeLock wakeLock) {
        if (wakeLock != null) {
            try {
                wakeLock.release();
            } catch (Throwable unused) {
            }
        }
    }

    public static void releaseWifiLock(WifiManager.WifiLock wifiLock) {
        if (wifiLock != null) {
            try {
                wifiLock.release();
            } catch (Throwable unused) {
            }
        }
    }

    public static boolean isMiui() {
        if (!sIsInited) {
            try {
                if (ZeusTransformUtils.forName("miui.os.Build", "com.byted.broadcast.lite") != null) {
                    sIsMiui = true;
                    sIsInited = true;
                    return true;
                }
            } catch (Exception unused) {
            }
            sIsInited = true;
        }
        return sIsMiui;
    }

    public static boolean isFlyme() {
        return "flyme".equalsIgnoreCase(Build.USER) || (!TextUtils.isEmpty(Build.DISPLAY) && Build.DISPLAY.toLowerCase().contains("flyme"));
    }

    public static boolean canDrawOverlays(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (Build.VERSION.SDK_INT < 19) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                return Settings.canDrawOverlays(context2);
            } catch (Throwable unused) {
            }
        }
        try {
            return ((Integer) ZeusTransformUtils.preCheckCast(AppOpsManager.class.getMethod("checkOpNoThrow", Integer.TYPE, Integer.TYPE, String.class).invoke((AppOpsManager) ZeusTransformUtils.preCheckCast(context2.getSystemService("appops"), AppOpsManager.class, "com.byted.broadcast.lite"), Integer.valueOf(AppOpsManager.class.getField("OP_SYSTEM_ALERT_WINDOW").getInt(null)), Integer.valueOf(context2.getApplicationInfo().uid), context2.getPackageName()), Integer.class, "com.byted.broadcast.lite")).intValue() == 0;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public static boolean isScreenInteractive(Context context) {
        try {
            PowerManager powerManager = (PowerManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getSystemService("power"), PowerManager.class, "com.byted.broadcast.lite");
            if (Build.VERSION.SDK_INT < 20 || !powerManager.isInteractive()) {
                if (!powerManager.isScreenOn()) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public static void turnScreenOn(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        try {
            PowerManager powerManager = (PowerManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSystemService("power"), PowerManager.class, "com.byted.broadcast.lite");
            if (isScreenInteractive(context2)) {
                return;
            }
            powerManager.newWakeLock(268435466, "DeviceUtil").acquire(2000L);
        } catch (Throwable unused) {
        }
    }

    public static long tryGetSystemAlarmTime(Context context) {
        AlarmManager.AlarmClockInfo nextAlarmClock;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return 0L;
        }
        try {
            if (Build.VERSION.SDK_INT >= 21 && (nextAlarmClock = ((AlarmManager) ZeusTransformUtils.preCheckCast(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(context2.getApplicationContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getSystemService("alarm"), AlarmManager.class, "com.byted.broadcast.lite")).getNextAlarmClock()) != null) {
                return nextAlarmClock.getTriggerTime();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return 0L;
    }

    public static boolean isAppForeground(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return false;
        }
        try {
            return isApplicationForeground(context2, context2.getPackageName());
        } catch (Throwable unused) {
            return false;
        }
    }

    private static boolean isApplicationForeground(Context context, String str) {
        ComponentName componentName;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null || TextUtils.isEmpty(str)) {
            return false;
        }
        ActivityManager activityManager = (ActivityManager) ZeusTransformUtils.preCheckCast(context2.getSystemService("activity"), ActivityManager.class, "com.byted.broadcast.lite");
        if (Build.VERSION.SDK_INT < 21) {
            List<ActivityManager.RunningTaskInfo> runningTasks = activityManager.getRunningTasks(1);
            return (runningTasks.isEmpty() || (componentName = ((ActivityManager.RunningTaskInfo) ZeusTransformUtils.preCheckCast(runningTasks.get(0), ActivityManager.RunningTaskInfo.class, "com.byted.broadcast.lite")).topActivity) == null || !str.equals(componentName.getPackageName())) ? false : true;
        }
        Iterator it = SystemHookUtils.getRunningAppProcesses(activityManager, "com.byted.broadcast.lite").iterator();
        while (it.hasNext()) {
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) ZeusTransformUtils.preCheckCast(it.next(), ActivityManager.RunningAppProcessInfo.class, "com.byted.broadcast.lite");
            if (str.equals(runningAppProcessInfo.processName)) {
                return (runningAppProcessInfo.importance != 100 || runningAppProcessInfo.importanceReasonCode == 2 || runningAppProcessInfo.importanceReasonCode == 1) ? false : true;
            }
        }
        return false;
    }

    public static int getRingerMode(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null) {
            return Integer.MIN_VALUE;
        }
        try {
            return ((AudioManager) ZeusTransformUtils.preCheckCast(context2.getSystemService("audio"), AudioManager.class, "com.byted.broadcast.lite")).getRingerMode();
        } catch (Throwable unused) {
            return Integer.MIN_VALUE;
        }
    }

    public static boolean isVibratableRingerMode(Context context) {
        int ringerMode = getRingerMode((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
        return ringerMode == 2 || ringerMode == 1;
    }

    public static boolean isConcaveScreen(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (mScreenType == -1) {
            String str = null;
            try {
                str = Build.MODEL;
            } catch (Exception unused) {
            }
            if (str == null) {
                str = "";
            }
            mScreenType = (isOppoHaveBangs(context2) || isVivoConcaveScreen() || isHuaweiNotchScreen() || "ONEPLUS A6000".equalsIgnoreCase(str) || isXiaomiConcaveScreen() || isSamsungPunchHoleScreen(context2)) ? 1 : 0;
        }
        return mScreenType == 1;
    }

    public static boolean isSamsungPunchHoleScreen(Context context) {
        int i;
        String string;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (sSamsungPunchHoleScreenState == -1) {
            try {
                Resources resources = ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite");
                int identifier = ZeusTransformUtils.getIdentifier(resources, "config_mainBuiltInDisplayCutout", "string", "android", "com.byted.broadcast.lite");
                string = identifier > 0 ? resources.getString(identifier) : null;
            } catch (Throwable th) {
                Log.d("XGUIUtils", "Can not update hasDisplayCutout. " + th.toString());
            }
            if (string != null) {
                if (!TextUtils.isEmpty(string)) {
                    i = 1;
                    sSamsungPunchHoleScreenState = i;
                }
            }
            i = 0;
            sSamsungPunchHoleScreenState = i;
        }
        return sSamsungPunchHoleScreenState >= 1;
    }

    public static boolean isXiaomiConcaveScreen() {
        Method declaredMethod;
        try {
            Class forName = ZeusTransformUtils.forName("android.os.SystemProperties", "com.byted.broadcast.lite");
            if (forName == null || (declaredMethod = forName.getDeclaredMethod("getInt", String.class, Integer.TYPE)) == null) {
                return false;
            }
            return ((Integer) ZeusTransformUtils.preCheckCast(declaredMethod.invoke(forName, "ro.miui.notch", 0), Integer.class, "com.byted.broadcast.lite")).intValue() == 1;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static boolean isOppoHaveBangs(Context context) {
        PackageManager packageManager;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        String str = Build.BRAND;
        if (!TextUtils.isEmpty(str)) {
            str = str.toLowerCase();
        }
        if (context2 == null || !TextUtils.equals("oppo", str) || (packageManager = context2.getPackageManager()) == null) {
            return false;
        }
        return packageManager.hasSystemFeature("com.oppo.feature.screen.heteromorphism");
    }

    private static boolean isVivoConcaveScreen() {
        Method declaredMethod;
        try {
            Class forName = ZeusTransformUtils.forName("android.util.FtFeature", "com.byted.broadcast.lite");
            if (forName != null && (declaredMethod = forName.getDeclaredMethod("isFeatureSupport", Integer.TYPE)) != null) {
                return ((Boolean) ZeusTransformUtils.preCheckCast(declaredMethod.invoke(forName, 32), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static boolean isHuaweiNotchScreen() {
        Method method;
        try {
            Class forName = ZeusTransformUtils.forName("com.huawei.android.util.HwNotchSizeUtil", "com.byted.broadcast.lite");
            if (forName == null || (method = forName.getMethod("hasNotchInScreen", new Class[0])) == null) {
                return false;
            }
            return ((Boolean) ZeusTransformUtils.preCheckCast(method.invoke(forName, new Object[0]), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }
}
