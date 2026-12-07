package com.yunke.shenlanvoice.http;
public class SPUtils {

    public SPUtils()
    {
        return;
    }

    public static String getPhoneIMEI(android.content.Context p2, String p3, String p4)
    {
        return p2.getSharedPreferences("ShenLanData", 0).getString(p3, p4);
    }

    public static boolean getSharePreBool(android.content.Context p2, String p3, boolean p4)
    {
        return p2.getSharedPreferences("ShenLanData", 0).getBoolean(p3, p4);
    }

    public static String getSharePreString(android.content.Context p2, String p3, String p4)
    {
        return p2.getSharedPreferences("ShenLanData", 0).getString(p3, p4);
    }

    public static void putPhoneIMEI(android.content.Context p2, String p3, String p4)
    {
        try {
            android.content.SharedPreferences$Editor v2_2 = p2.getSharedPreferences("ShenLanData", 0).edit();
            v2_2.putString(p3, p4);
            v2_2.apply();
        } catch (NullPointerException) {
        }
        return;
    }

    public static void putSharePreBool(android.content.Context p2, String p3, boolean p4)
    {
        try {
            android.content.SharedPreferences$Editor v2_2 = p2.getSharedPreferences("ShenLanData", 0).edit();
            v2_2.putBoolean(p3, p4);
            v2_2.apply();
        } catch (NullPointerException) {
        }
        return;
    }

    public static void putSharePreString(android.content.Context p2, String p3, String p4)
    {
        try {
            android.content.SharedPreferences$Editor v2_2 = p2.getSharedPreferences("ShenLanData", 0).edit();
            v2_2.putString(p3, p4);
            v2_2.apply();
        } catch (NullPointerException) {
        }
        return;
    }
}
