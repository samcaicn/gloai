package com.yunke.versioncontrol.enterprise;
public class AccountUtil {
    public static final android.net.Uri LOGIN_MODEL = None;
    private static final String TAG = "AccountUtil_mm";

    static AccountUtil()
    {
        com.yunke.versioncontrol.enterprise.AccountUtil.LOGIN_MODEL = android.net.Uri.parse("content://com.yunke.enterprisep.contentprovider/LOGIN_MODEL");
        return;
    }

    public AccountUtil()
    {
        return;
    }

    public static java.util.Map getAccount(android.content.Context p8)
    {
        String v4_2;
        String v8_22;
        String v3_6;
        if (!com.yunke.versioncontrol.utils.PhoneUtil.isPackageInstalled(p8, "com.yunke.czx")) {
            if ((!android.os.Build.MANUFACTURER.equalsIgnoreCase("xiaomi")) || (com.yunke.versioncontrol.utils.PhoneUtil.isRoot())) {
                String v3_0 = com.yunke.versioncontrol.utils.PhoneUtil.getPackageVersionCode(com.yunke.versioncontrol.utils.UIUtils.getContext(), "com.yunke.enterprisep.service");
            } else {
                v3_0 = com.yunke.versioncontrol.utils.PhoneUtil.getPackageVersionCode(com.yunke.versioncontrol.utils.UIUtils.getContext(), "com.yunke.enterprisep.miui");
            }
            String v3_4;
            String v8_20;
            if (v3_0 < 2100) {
                v8_20 = com.yunke.versioncontrol.enterprise.AccountUtil.getAccountAttr(com.yunke.versioncontrol.utils.UIUtils.getContext(), "TOKEN");
                v3_4 = com.yunke.versioncontrol.enterprise.AccountUtil.getAccountAttr(com.yunke.versioncontrol.utils.UIUtils.getContext(), "ID");
                v4_2 = com.yunke.versioncontrol.enterprise.AccountUtil.getAccountAttr(com.yunke.versioncontrol.utils.UIUtils.getContext(), "COMPANY");
            } else {
                v8_20 = com.yunke.versioncontrol.enterprise.AccountUtil.getAccountAttrByQYFW(com.yunke.versioncontrol.utils.UIUtils.getContext(), "token");
                v3_4 = com.yunke.versioncontrol.enterprise.AccountUtil.getAccountAttrByQYFW(com.yunke.versioncontrol.utils.UIUtils.getContext(), "userId");
                v4_2 = com.yunke.versioncontrol.enterprise.AccountUtil.getAccountAttrByQYFW(com.yunke.versioncontrol.utils.UIUtils.getContext(), "userCompanyId");
            }
            v3_6 = v8_20;
            v8_22 = v3_4;
        } else {
            com.elvishew.xlog.XLog$Log.d("AccountUtil_mm", " 学生手机 ");
            v8_22 = 0;
            v3_6 = 0;
            v4_2 = 0;
        }
        String v5_4 = new java.util.HashMap();
        if (!android.text.TextUtils.isEmpty(v8_22)) {
            v5_4.put("userId", v8_22);
        }
        v5_4.put("imei", com.yunke.versioncontrol.utils.PhoneUtil.getIMEI());
        v5_4.put("version", "3.3.6");
        v5_4.put("ykcode", String.valueOf(30306));
        v5_4.put("package", "com.yunke.versioncontrol");
        String v8_3 = android.os.Build.MANUFACTURER.toUpperCase();
        if ((com.yunke.versioncontrol.utils.UIUtils.getContext() != null) && ((com.yunke.versioncontrol.utils.PhoneUtil.isXiaomi()) && (com.yunke.versioncontrol.utils.PhoneUtil.isPkgInstalled(com.yunke.versioncontrol.utils.UIUtils.getContext(), "com.yunke.enterprisep.service")))) {
            v8_3 = "XIAOMIROOT";
        }
        if ((com.yunke.versioncontrol.utils.PhoneUtil.isMeizu()) || (com.yunke.versioncontrol.utils.PhoneUtil.isMoto())) {
            v8_3 = "motorola".toUpperCase();
        }
        if (com.yunke.versioncontrol.utils.PhoneUtil.isPDA()) {
            v8_3 = "PDA".toUpperCase();
        }
        v5_4.put("phonetype", v8_3);
        v5_4.put("User-Agent", "okhttp/5.0.0 VersionControl/3.3.6");
        if (!android.text.TextUtils.isEmpty(v4_2)) {
            v5_4.put("company", v4_2);
        }
        String v8_8 = android.os.Build.PRODUCT;
        if (!android.text.TextUtils.isEmpty(v8_8)) {
            v5_4.put("subPhonetype", v8_8);
        }
        String v8_10 = android.os.Build.DISPLAY;
        if (!android.text.TextUtils.isEmpty(v8_10)) {
            v5_4.put("romVersion", v8_10);
        }
        if (!android.text.TextUtils.isEmpty(v3_6)) {
            v5_4.put("token", v3_6);
        }
        String v8_13 = new StringBuilder();
        v8_13.append(System.currentTimeMillis());
        v8_13.append("");
        v5_4.put("reqtime", v8_13.toString());
        return v5_4;
    }

    public static String getAccountAttr(android.content.Context p6, String p7)
    {
        String v6_2 = 0;
        try {
            int v1_0 = p6.getContentResolver().query(com.yunke.versioncontrol.enterprise.AccountUtil.LOGIN_MODEL, new String[] {"ID", "COMPANY", "TOKEN"}), 0, 0, 0);
        } catch (Throwable v0_1) {
            int v7_1 = 0;
            v0_1.printStackTrace();
            if (v6_2 != null) {
                v6_2.close();
            }
            return v7_1;
        } catch (Throwable v0_4) {
            v1_0 = v6_2;
            v6_2 = v0_4;
            if (v1_0 != 0) {
                v1_0.close();
            }
            throw v6_2;
        }
        if (v1_0 != 0) {
            if (v1_0.moveToNext()) {
                v6_2 = v1_0.getString(v1_0.getColumnIndex(p7));
            }
            v1_0.close();
        }
        if (v1_0 != 0) {
            v1_0.close();
        }
        return v6_2;
    }

    public static String getAccountAttrByQYFW(android.content.Context p3, String p4)
    {
        Exception v3_1 = com.yunke.versioncontrol.utils.UIUtils.getContext().getContentResolver().call(android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider"), "getLoginInfo", 0, 0);
        if (v3_1 != null) {
            try {
                return new org.json.JSONObject(v3_1.getString("loginInfo", "")).optString(p4);
            } catch (Exception v3_5) {
                v3_5.printStackTrace();
            }
        }
        return 0;
    }
}
