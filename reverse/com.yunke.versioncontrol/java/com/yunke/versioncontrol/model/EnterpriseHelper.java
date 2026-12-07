package com.yunke.versioncontrol.model;
public class EnterpriseHelper {
    private static final String TAG = "EnterpriseHelper";
    private static final android.net.Uri uri;

    static EnterpriseHelper()
    {
        com.yunke.versioncontrol.model.EnterpriseHelper.uri = android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider/");
        return;
    }

    public EnterpriseHelper()
    {
        return;
    }

    public static com.yunke.versioncontrol.model.EnterpriseLoginInfoMode getLoginInfo(android.content.Context p4)
    {
        Exception v4_10 = p4.getContentResolver().call(com.yunke.versioncontrol.model.EnterpriseHelper.uri, "getLoginInfo", 0, 0);
        if (v4_10 != null) {
            Exception v4_2 = v4_10.getString("loginInfo", "");
            if (!android.text.TextUtils.isEmpty(v4_2)) {
                String v0_2 = new com.yunke.versioncontrol.model.EnterpriseLoginInfoMode();
                try {
                    StringBuilder v1_1 = new org.json.JSONObject(v4_2);
                    v0_2.userId = v1_1.optString("userId");
                    v0_2.token = v1_1.optString("token");
                    v0_2.company = v1_1.optString("company");
                    return v0_2;
                } catch (Exception v4_9) {
                    B2.a.v(v4_9, new StringBuilder("YunkeUtil.getConfigStringValue caught > "), com.yunke.versioncontrol.model.EnterpriseHelper.TAG, v4_9);
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public static String getPhoneConfigInfo(android.content.Context p3)
    {
        String v3_3 = p3.getContentResolver().call(com.yunke.versioncontrol.model.EnterpriseHelper.uri, "getPhoneConfig", 0, 0);
        if (v3_3 != null) {
            return v3_3.getString("config", "");
        } else {
            return 0;
        }
    }

    public static boolean noNeedToLogin(android.content.Context p3)
    {
        boolean v3_3 = p3.getContentResolver().call(com.yunke.versioncontrol.model.EnterpriseHelper.uri, "noNeedToLogin", 0, 0);
        if (v3_3) {
            return v3_3.getBoolean("noNeedToLogin", 0);
        } else {
            return 0;
        }
    }
}
