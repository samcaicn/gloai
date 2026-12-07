package com.yunke.enterprise.service.common;
public class AppEnv {
    private static final String TAG = "AppEnv";
    private static final android.os.Handler mainHandler;
    private static android.content.Context sAppContext;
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

    public static void setAppContext(android.content.Context p0)
    {
        com.yunke.enterprise.service.common.AppEnv.sAppContext = p0;
        return;
    }
}
