package com.yunke.whats4b.util;
public class SharedPreferenceUtil {
    private static final String TAG = "SharedPreferenceUtil";

    public SharedPreferenceUtil()
    {
        return;
    }

    public static void addWxidSP(android.content.Context p5, String p6)
    {
        StringBuilder v2_2 = com.yunke.whats4b.util.SharedPreferenceUtil.getSharedPreferencesString(p5, 0, "WXID", "WXID");
        com.yunke.util.YunkeLog.v("SharedPreferenceUtil", new StringBuilder().append("addWxidSP: wxidSP=").append(v2_2).toString());
        if (!android.text.TextUtils.isEmpty(v2_2)) {
            if (!v2_2.contains(p6)) {
                String v6_2 = new StringBuilder().append(v2_2).append(";").append(p6).toString();
                com.yunke.whats4b.util.SharedPreferenceUtil.saveSharepreferenceString(p5, 0, "WXID", "WXID", v6_2);
                com.yunke.util.YunkeLog.v("SharedPreferenceUtil", new StringBuilder().append("addWxidSP: wxidSPNew=").append(v6_2).toString());
            } else {
                com.yunke.util.YunkeLog.v("SharedPreferenceUtil", "addWxidSP: wxid has existed.");
                return;
            }
        } else {
            com.yunke.whats4b.util.SharedPreferenceUtil.saveSharepreferenceString(p5, 0, "WXID", "WXID", p6);
        }
        return;
    }

    public static boolean getSharedPreferencesBoolean(android.content.Context p0, int p1, String p2, String p3, boolean p4)
    {
        return p0.getSharedPreferences(p2, p1).getBoolean(p3, p4);
    }

    public static long getSharedPreferencesLong(android.content.Context p0, int p1, String p2, String p3, long p4)
    {
        return p0.getSharedPreferences(p2, p1).getLong(p3, p4);
    }

    public static String getSharedPreferencesString(android.content.Context p0, int p1, String p2, String p3)
    {
        return p0.getSharedPreferences(p2, p1).getString(p3, "");
    }

    public static String getSharedPreferencesString(android.content.Context p0, int p1, String p2, String p3, String p4)
    {
        return p0.getSharedPreferences(p2, p1).getString(p3, p4);
    }

    public static String[] getWxidSP(android.content.Context p2)
    {
        String[] v2_1;
        String[] v2_2 = com.yunke.whats4b.util.SharedPreferenceUtil.getSharedPreferencesString(p2, 0, "WXID", "WXID");
        com.yunke.util.YunkeLog.v("SharedPreferenceUtil", new StringBuilder().append("getWxidSP: wxidSP=").append(v2_2).toString());
        if (!android.text.TextUtils.isEmpty(v2_2)) {
            v2_1 = v2_2.split(";");
        } else {
            v2_1 = 0;
        }
        return v2_1;
    }

    public static void saveBucketMap(android.content.Context p6, android.os.Bundle p7, String p8)
    {
        if (p7 != null) {
            android.content.SharedPreferences$Editor v6_2 = p6.getSharedPreferences("sp_oss_bucket_name", 0).edit();
            String v0_10 = p7.getString("weChatFile");
            String v1_1 = p7.getString("weChatVoice");
            String v2_1 = p7.getString("weChatCall");
            String v4 = p7.getString("weChatPic");
            String v3_1 = p7.getString("weChatPic");
            String v7_1 = p7.getString("phoneCall");
            if (!android.text.TextUtils.isEmpty(v0_10)) {
                v6_2.putString("sp_oss_bucket_weChatFile", v0_10);
            }
            if (!android.text.TextUtils.isEmpty(v2_1)) {
                v6_2.putString("sp_oss_bucket_weChatCall", v2_1);
            }
            if (!android.text.TextUtils.isEmpty(v4)) {
                v6_2.putString("sp_oss_bucket_weChatPic", v4);
            }
            if (!android.text.TextUtils.isEmpty(v3_1)) {
                v6_2.putString("sp_oss_bucket_weChatVideo", v4);
            }
            if (!android.text.TextUtils.isEmpty(v7_1)) {
                v6_2.putString("sp_oss_bucket_phoneCall", v7_1);
            }
            if (!android.text.TextUtils.isEmpty(v1_1)) {
                v6_2.putString("sp_oss_bucket_weChatVoice", v1_1);
            }
            if (!android.text.TextUtils.isEmpty(p8)) {
                v6_2.putString("sp_oss_bucket_name_change_time", p8);
            }
            v6_2.commit();
            return;
        } else {
            com.yunke.util.YunkeLog.e("SharedPreferenceUtil", "saveBucketMap: invalid para.");
            return;
        }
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
