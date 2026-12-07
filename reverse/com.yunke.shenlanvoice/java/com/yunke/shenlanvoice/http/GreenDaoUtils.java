package com.yunke.shenlanvoice.http;
public class GreenDaoUtils {
    private static final String DOMAINURL = "content://com.yunke.enterprisep.contentprovider/HTTPDOMIAN";
    public static final int ENABLE_VERSION_CONTROL_UI_DISABLED = 1;
    private static final String ENTERPRISEPROVIDER_URI = "content://com.yunke.enterprisep.service.provider.EnterpriseProvider";
    private static final String LOGIN_MODEL = "content://com.yunke.enterprisep.contentprovider/LOGIN_MODEL";
    private static final String TAG = "GreenDaoUtils";
    private static final String YUNKECONFIG = "content://com.yunke.enterprisep.contentprovider/phone/config";

    public GreenDaoUtils()
    {
        return;
    }

    public static String getHttpCode()
    {
        return com.yunke.shenlanvoice.http.GreenDaoUtils.queryStringFromCursor("content://com.yunke.enterprisep.contentprovider/HTTPDOMIAN", 0, "CODE");
    }

    public static String getHttpUrl()
    {
        return com.yunke.shenlanvoice.http.GreenDaoUtils.queryStringFromCursor("content://com.yunke.enterprisep.contentprovider/HTTPDOMIAN", 0, "HTTP_URL");
    }

    public static String getLoginCompany()
    {
        return com.yunke.shenlanvoice.http.GreenDaoUtils.getLoginInfoField("company", "COMPANY");
    }

    private static String getLoginInfoField(String p5, String p6)
    {
        try {
            String v1_1 = com.yunke.shenlanvoice.VoiceApp.mContext.getContentResolver().call(android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider"), "getLoginInfo", 0, 0);
        } catch (String v5_1) {
            android.util.Log.e("GreenDaoUtils", new StringBuilder().append("getLoginInfoField from Provider error: ").append(v5_1.getMessage()).toString());
            String v5_6 = new String[1];
            v5_6[0] = p6;
            return com.yunke.shenlanvoice.http.GreenDaoUtils.queryStringFromCursor("content://com.yunke.enterprisep.contentprovider/LOGIN_MODEL", v5_6, p6);
        }
        if (v1_1 == null) {
            v5_6 = new String[1];
            v5_6[0] = p6;
            return com.yunke.shenlanvoice.http.GreenDaoUtils.queryStringFromCursor("content://com.yunke.enterprisep.contentprovider/LOGIN_MODEL", v5_6, p6);
        } else {
            String v1_2 = v1_1.getString("loginInfo");
            if (android.text.TextUtils.isEmpty(v1_2)) {
                v5_6 = new String[1];
                v5_6[0] = p6;
                return com.yunke.shenlanvoice.http.GreenDaoUtils.queryStringFromCursor("content://com.yunke.enterprisep.contentprovider/LOGIN_MODEL", v5_6, p6);
            } else {
                String v1_3 = new org.json.JSONObject(v1_2).optString(p5, 0);
                if (android.text.TextUtils.isEmpty(v1_3)) {
                    v5_6 = new String[1];
                    v5_6[0] = p6;
                    return com.yunke.shenlanvoice.http.GreenDaoUtils.queryStringFromCursor("content://com.yunke.enterprisep.contentprovider/LOGIN_MODEL", v5_6, p6);
                } else {
                    android.util.Log.d("GreenDaoUtils", new StringBuilder().append("getLoginInfoField from Provider: ").append(p5).append(" = ").append(v1_3).toString());
                    return v1_3;
                }
            }
        }
    }

    public static String getLoginToken()
    {
        return com.yunke.shenlanvoice.http.GreenDaoUtils.getLoginInfoField("token", "TOKEN");
    }

    public static String getLoginUserId()
    {
        return com.yunke.shenlanvoice.http.GreenDaoUtils.getLoginInfoField("userId", "ID");
    }

    public static void hideAppIconUI(String p6, int p7)
    {
        android.content.ComponentName v0_1 = new android.content.ComponentName(com.yunke.shenlanvoice.VoiceApp.mContext, p6);
        android.content.pm.PackageManager v6_2 = com.yunke.shenlanvoice.VoiceApp.mContext.getPackageManager();
        int v1_1 = v6_2.getComponentEnabledSetting(v0_1);
        String v3_5 = new String[1];
        v3_5[0] = new StringBuilder().append("hideAppUI: enable ui=").append(p7).append(" res=").append(v1_1).toString();
        com.yunke.shenlanvoice.http.YunKeLog.e(v3_5);
        if (p7 != 1) {
            if ((v1_1 != 0) && (v1_1 != 1)) {
                v6_2.setComponentEnabledSetting(v0_1, 0, 1);
            }
        } else {
            int v7_1 = new String[1];
            v7_1[0] = new StringBuilder().append(" hideAppUI: enable setting res=").append(v1_1).toString();
            com.yunke.shenlanvoice.http.YunKeLog.e(v7_1);
            if ((v1_1 == 0) || (v1_1 == 1)) {
                v6_2.setComponentEnabledSetting(v0_1, 2, 1);
            }
        }
        return;
    }

    public static boolean isZhijiqiche()
    {
        int v0_1;
        int v0_0 = com.yunke.shenlanvoice.http.GreenDaoUtils.getLoginCompany();
        if ((!android.text.TextUtils.equals("hqy0y9", v0_0)) && (!android.text.TextUtils.equals("4a7mpc", v0_0))) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        return v0_1;
    }

    public static String queryJsonFromUri()
    {
        return com.yunke.shenlanvoice.http.GreenDaoUtils.queryStringFromCursor("content://com.yunke.enterprisep.contentprovider/phone/config", new String[] {"JSON"}), "JSON");
    }

    private static String queryStringFromCursor(String p7, String[] p8, String p9)
    {
        int v0_1 = 0;
        try {
            int v8_1 = com.yunke.shenlanvoice.VoiceApp.mContext.getContentResolver().query(android.net.Uri.parse(p7), p8, 0, 0, 0);
            try {
                StringBuilder v1_1 = new String[2];
                v1_1[0] = "queryStringFromCursor";
                v1_1[1] = new StringBuilder().append("uriString=").append(p7).append(", cursor=").append(v8_1).toString();
                com.yunke.shenlanvoice.http.YunKeLog.e(v1_1);
            } catch (String v7_2) {
                android.util.Log.e("GreenDaoUtils", new StringBuilder().append("queryStringFromCursor error: ").append(v7_2.getMessage()).toString());
                if (v8_1 == 0) {
                    return 0;
                } else {
                    v8_1.close();
                    return 0;
                }
            }
            if ((v8_1 == 0) || (!v8_1.moveToFirst())) {
                if (v8_1 == 0) {
                    return 0;
                } else {
                }
            } else {
                String v7_12 = v8_1.getString(v8_1.getColumnIndex(p9));
                if (v8_1 != 0) {
                    v8_1.close();
                }
                return v7_12;
            }
        } catch (String v7_2) {
            v8_1 = 0;
        } catch (String v7_1) {
            if (v0_1 != 0) {
                v0_1.close();
            }
            throw v7_1;
        } catch (String v7_1) {
            v0_1 = v8_1;
        }
    }

    public static void sendWidget()
    {
        android.content.Intent v0_1 = new android.content.Intent("com.yunke.widgets.ACTION_REGISTER_RECEPTION");
        v0_1.setPackage("com.android.widgets");
        com.yunke.shenlanvoice.VoiceApp.mContext.sendBroadcast(v0_1);
        return;
    }

    public static void setApplicationDisabledInLauncherOrRecentTask(String p9, boolean p10)
    {
        int v2 = 1;
        try {
            android.os.Bundle v3_4 = new String[1];
            v3_4[0] = new StringBuilder().append("隐藏桌面图标 setApplicationDisabledInLauncherOrRecentTask ").append(p9).append("-").append(p10).toString();
            com.yunke.shenlanvoice.http.YunKeLog.e(v3_4);
            com.yunke.shenlanvoice.http.YunKeLog.e(new String[] {"只有工作手机使用这个方法"}));
            android.os.Bundle v3_3 = android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider");
            String[] v4_5 = new android.os.Bundle();
            v4_5.putString("packageName", p9);
            v4_5.putBoolean("hide", p10);
            android.os.Bundle v3_5 = com.yunke.shenlanvoice.VoiceApp.mContext.getContentResolver().call(v3_3, "hideOrShowApp", 0, v4_5);
        } catch (Exception) {
            com.yunke.shenlanvoice.http.GreenDaoUtils.hideAppIconUI("com.yunke.shenlanvoice.activity.WelcomActivity", p10);
            return;
        }
        if (v3_5 != null) {
            String[] v4_7 = new String[1];
            v4_7[0] = new StringBuilder().append("<UNK> setApplicationDisabledInLauncherOrRecentTask ").append(p9).append("-").append(v3_5).toString();
            com.yunke.shenlanvoice.http.YunKeLog.e(v4_7);
        }
        if (!p10) {
            v2 = 0;
        } else {
        }
        com.yunke.shenlanvoice.http.GreenDaoUtils.hideAppIconUI("com.yunke.shenlanvoice.activity.WelcomActivity", v2);
        return;
    }

    public static void setNotificationFilterPackageNameAndClassName(String p3, String p4)
    {
        try {
            String v0_2 = android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider");
            android.os.Bundle v1_1 = new android.os.Bundle();
            v1_1.putString("packageName", p3);
            v1_1.putString("channelId", p4);
            com.yunke.shenlanvoice.VoiceApp.mContext.getContentResolver().call(v0_2, "setNotificaitonFilter", 0, v1_1);
        } catch (String v3_2) {
            android.util.Log.e("GreenDaoUtils", new StringBuilder().append("setNotificationFilter error: ").append(v3_2.getMessage()).toString());
        }
        return;
    }
}
