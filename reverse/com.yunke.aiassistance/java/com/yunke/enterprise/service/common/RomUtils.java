package com.yunke.enterprise.service.common;
public class RomUtils {

    public RomUtils()
    {
        return;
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

    public static boolean isRealme()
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
}
