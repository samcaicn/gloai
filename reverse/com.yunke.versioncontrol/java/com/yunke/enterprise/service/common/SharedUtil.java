package com.yunke.enterprise.service.common;
public class SharedUtil {
    private static final String TAG = "SharedUtil";
    private static final com.yunke.enterprise.service.common.Singleton sMdmPreferences;
    private static final com.yunke.enterprise.service.common.Singleton sProductOpenPreferences;

    static SharedUtil()
    {
        com.yunke.enterprise.service.common.SharedUtil.sProductOpenPreferences = new com.yunke.enterprise.service.common.SharedUtil$1();
        com.yunke.enterprise.service.common.SharedUtil.sMdmPreferences = new com.yunke.enterprise.service.common.SharedUtil$2();
        return;
    }

    public SharedUtil()
    {
        return;
    }

    public static bridge synthetic com.yunke.enterprise.service.common.Singleton a()
    {
        return com.yunke.enterprise.service.common.SharedUtil.sMdmPreferences;
    }

    public static bridge synthetic com.yunke.enterprise.service.common.Singleton b()
    {
        return com.yunke.enterprise.service.common.SharedUtil.sProductOpenPreferences;
    }

    public static void clearShared(android.content.Context p0, int p1, String p2)
    {
        android.content.SharedPreferences$Editor v0_2 = p0.getSharedPreferences(p2, p1).edit();
        v0_2.clear();
        v0_2.apply();
        return;
    }

    public static android.content.SharedPreferences createSharedPreferences(String p4)
    {
        String v0_0 = com.yunke.enterprise.service.common.AppEnv.getEnterpriseAppContext();
        if (v0_0 != null) {
            try {
                String v4_2 = v0_0.getSharedPreferences(p4, 0);
                return v4_2;
            } catch (String v0_3) {
                StringBuilder v2_0 = new StringBuilder("createSharedPreferences e: ");
                v2_0.append(v0_3);
                v2_0.append(" name: ");
                v2_0.append(v4_2);
                com.yunke.enterprise.service.common.YLog.e("SharedUtil", v2_0.toString());
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static boolean getBoolean(android.content.Context p0, int p1, String p2, String p3, boolean p4)
    {
        return p0.getSharedPreferences(p2, p1).getBoolean(p3, p4);
    }

    public static int getInt(android.content.Context p0, int p1, String p2, String p3, int p4)
    {
        return p0.getSharedPreferences(p2, p1).getInt(p3, p4);
    }

    public static long getLong(android.content.Context p0, int p1, String p2, String p3, long p4)
    {
        return p0.getSharedPreferences(p2, p1).getLong(p3, p4);
    }

    public static String getString(android.content.Context p0, int p1, String p2, String p3)
    {
        return p0.getSharedPreferences(p2, p1).getString(p3, "");
    }

    public static String getString(android.content.SharedPreferences p3, String p4)
    {
        if (p3 != null) {
            try {
                return p3.getString(p4, "");
            } catch (String v3_4) {
                StringBuilder v4_2 = new StringBuilder("getString e: ");
                v4_2.append(v3_4);
                com.yunke.enterprise.service.common.YLog.e("SharedUtil", v4_2.toString());
                return "";
            }
        } else {
            com.yunke.enterprise.service.common.YLog.e("SharedUtil", "getString sharedPreferences is null");
            return "";
        }
    }

    public static void saveBoolean(android.content.Context p0, int p1, String p2, String p3, Boolean p4)
    {
        android.content.SharedPreferences$Editor v0_2 = p0.getSharedPreferences(p2, p1).edit();
        v0_2.putBoolean(p3, p4.booleanValue());
        v0_2.apply();
        return;
    }

    public static boolean saveBooleanCommit(android.content.Context p0, int p1, String p2, String p3, Boolean p4)
    {
        boolean v0_2 = p0.getSharedPreferences(p2, p1).edit();
        v0_2.putBoolean(p3, p4.booleanValue());
        return v0_2.commit();
    }

    public static void saveInt(android.content.Context p0, int p1, String p2, String p3, int p4)
    {
        android.content.SharedPreferences$Editor v0_2 = p0.getSharedPreferences(p2, p1).edit();
        v0_2.putInt(p3, p4);
        v0_2.apply();
        return;
    }

    public static void saveLong(android.content.Context p0, int p1, String p2, String p3, long p4)
    {
        android.content.SharedPreferences$Editor v0_2 = p0.getSharedPreferences(p2, p1).edit();
        v0_2.putLong(p3, p4);
        v0_2.apply();
        return;
    }

    public static void saveString(android.content.Context p0, int p1, String p2, String p3, String p4)
    {
        android.content.SharedPreferences$Editor v0_2 = p0.getSharedPreferences(p2, p1).edit();
        v0_2.putString(p3, p4);
        v0_2.apply();
        return;
    }

    public static boolean saveString(android.content.SharedPreferences p1, String p2, String p3)
    {
        if (p1 != null) {
            try {
                return p1.edit().putString(p2, p3).commit();
            } catch (String v1_5) {
                String v2_2 = new StringBuilder("saveString e: ");
                v2_2.append(v1_5);
                com.yunke.enterprise.service.common.YLog.e("SharedUtil", v2_2.toString());
                return 0;
            }
        } else {
            return 0;
        }
    }
}
