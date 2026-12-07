package com.yunke.phonebridge.sdk.inject;
public class a {

    public a()
    {
        return;
    }

    public static boolean a()
    {
        return android.os.Build.MANUFACTURER.equalsIgnoreCase("honor");
    }

    public static boolean b()
    {
        return android.os.Build.MANUFACTURER.equalsIgnoreCase("huawei");
    }

    public static boolean c()
    {
        return android.os.Build.MANUFACTURER.equalsIgnoreCase("motorola");
    }

    public static boolean d(android.content.Context p2)
    {
        int v2_3 = ((android.telephony.TelephonyManager) p2.getSystemService("phone"));
        if (v2_3 != 0) {
            if (v2_3.getCallState() != 2) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public static boolean e()
    {
        return android.os.Build.MANUFACTURER.equalsIgnoreCase("oppo");
    }

    public static boolean f()
    {
        return android.os.Build.MANUFACTURER.equalsIgnoreCase("realme");
    }

    public static boolean g()
    {
        return android.os.Build.MANUFACTURER.equalsIgnoreCase("vivo");
    }

    public static boolean h()
    {
        return android.os.Build.MANUFACTURER.equalsIgnoreCase("xiaomi");
    }
}
