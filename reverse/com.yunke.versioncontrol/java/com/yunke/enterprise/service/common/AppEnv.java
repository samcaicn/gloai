package com.yunke.enterprise.service.common;
public class AppEnv {
    private static final String TAG = "AppEnv";
    private static final android.os.Handler mainHandler;
    private static android.content.Context sAppContext;
    private static android.content.Context sEnterpriseAppContext;
    private static String sSelfPackageName;

    static AppEnv()
    {
        com.yunke.enterprise.service.common.AppEnv.mainHandler = new android.os.Handler(android.os.Looper.getMainLooper());
        return;
    }

    public AppEnv()
    {
        return;
    }

    public static String getCPUABI()
    {
        return android.os.Build.CPU_ABI;
    }

    public static String getCPUMaxFrequencyPath()
    {
        return "/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq";
    }

    public static android.content.Context getContext()
    {
        return com.yunke.enterprise.service.common.AppEnv.sAppContext;
    }

    public static android.content.Context getEnterpriseAppContext()
    {
        return com.yunke.enterprise.service.common.AppEnv.sEnterpriseAppContext;
    }

    public static android.os.Handler getMainHandler()
    {
        return com.yunke.enterprise.service.common.AppEnv.mainHandler;
    }

    public static String getPackageName()
    {
        if (com.yunke.enterprise.service.common.AppEnv.sSelfPackageName == null) {
            com.yunke.enterprise.service.common.AppEnv.sSelfPackageName = com.yunke.enterprise.service.common.AppEnv.getContext().getPackageName();
        }
        return com.yunke.enterprise.service.common.AppEnv.sSelfPackageName;
    }

    public static boolean isHonor()
    {
        return android.os.Build.MANUFACTURER.equalsIgnoreCase("honor");
    }

    public static boolean isHuawei()
    {
        return android.os.Build.MANUFACTURER.equalsIgnoreCase("huawei");
    }

    public static boolean isMoto()
    {
        return android.os.Build.MANUFACTURER.equalsIgnoreCase("motorola");
    }

    public static boolean isOppo()
    {
        return android.os.Build.MANUFACTURER.equalsIgnoreCase("oppo");
    }

    public static boolean isRealMe()
    {
        return android.os.Build.MANUFACTURER.equalsIgnoreCase("realme");
    }

    public static boolean isVivo()
    {
        return android.os.Build.MANUFACTURER.equalsIgnoreCase("vivo");
    }

    public static boolean isXiaomi()
    {
        return android.os.Build.MANUFACTURER.equalsIgnoreCase("xiaomi");
    }

    public static void setAppContext(android.content.Context p0)
    {
        com.yunke.enterprise.service.common.AppEnv.sAppContext = p0;
        return;
    }

    public static void setEnterpriseAppContext(android.content.Context p0)
    {
        com.yunke.enterprise.service.common.AppEnv.sEnterpriseAppContext = p0;
        return;
    }
}
