package com.yunke.oppo.voip;
public class SharedPreferenceUtil {
    private static final String TAG = "SharedPreferenceUtil";

    public SharedPreferenceUtil()
    {
        return;
    }

    public static void clearSharepreference(android.content.Context p0, int p1, String p2)
    {
        android.content.SharedPreferences$Editor v0_2 = p0.getSharedPreferences(p2, p1).edit();
        v0_2.clear();
        v0_2.commit();
        return;
    }

    public static boolean getSharedPreferencesBoolean(android.content.Context p0, int p1, String p2, String p3, boolean p4)
    {
        return p0.getSharedPreferences(p2, p1).getBoolean(p3, p4);
    }

    public static int getSharedPreferencesInt(android.content.Context p0, int p1, String p2, String p3, int p4)
    {
        return p0.getSharedPreferences(p2, p1).getInt(p3, p4);
    }

    public static long getSharedPreferencesLong(android.content.Context p0, int p1, String p2, String p3, long p4)
    {
        return p0.getSharedPreferences(p2, p1).getLong(p3, p4);
    }

    public static String getSharedPreferencesString(android.content.Context p0, int p1, String p2, String p3)
    {
        return p0.getSharedPreferences(p2, p1).getString(p3, "");
    }

    public static void saveSharedpreferenceInt(android.content.Context p0, int p1, String p2, String p3, int p4)
    {
        android.content.SharedPreferences$Editor v0_2 = p0.getSharedPreferences(p2, p1).edit();
        v0_2.putInt(p3, p4);
        v0_2.commit();
        return;
    }

    public static void saveSharedpreferenceLong(android.content.Context p0, int p1, String p2, String p3, long p4)
    {
        android.content.SharedPreferences$Editor v0_2 = p0.getSharedPreferences(p2, p1).edit();
        v0_2.putLong(p3, p4);
        v0_2.commit();
        return;
    }

    public static void saveSharepreferenceBoolean(android.content.Context p0, int p1, String p2, String p3, Boolean p4)
    {
        android.content.SharedPreferences$Editor v0_2 = p0.getSharedPreferences(p2, p1).edit();
        v0_2.putBoolean(p3, p4.booleanValue());
        v0_2.commit();
        return;
    }

    public static void saveSharepreferenceString(android.content.Context p0, int p1, String p2, String p3, String p4)
    {
        android.content.SharedPreferences$Editor v0_2 = p0.getSharedPreferences(p2, p1).edit();
        v0_2.putString(p3, p4);
        v0_2.commit();
        return;
    }
}
