package com.yunke.versioncontrol.utils;
public class ConfigHelper {
    public static final String ENABLE_ENTERPRISE_WECHAT_DATA_RETENTION = "ENABLE_ENTERPRISE_WECHAT_DATA_RETENTION";
    private static final String TAG = "ConfigHelper";
    private static final int WEWORK_UPLOAD_ON = 1;

    public ConfigHelper()
    {
        return;
    }

    private static String getConfigStringValue(String p3, android.content.Context p4)
    {
        StringBuilder v0_0 = com.yunke.versioncontrol.utils.GZTHelper.getPhoneConfigInfo(p4);
        if (android.text.TextUtils.isEmpty(v0_0)) {
            v0_0 = com.yunke.versioncontrol.model.EnterpriseHelper.getPhoneConfigInfo(p4);
        }
        if (!android.text.TextUtils.isEmpty(v0_0)) {
            String v4_2 = new org.json.JSONObject(v0_0);
            if (!v4_2.optString("code").equals("10000")) {
                return v4_2.optString(p3);
            } else {
                return new org.json.JSONObject(v4_2.optString("data")).optString(p3);
            }
        } else {
            return 0;
        }
    }

    private static int getConfigStringValueInt(String p2, android.content.Context p3)
    {
        String v2_1 = com.yunke.versioncontrol.utils.ConfigHelper.getConfigStringValue(p2, p3);
        if (!android.text.TextUtils.isEmpty(v2_1)) {
            try {
                return Integer.parseInt(v2_1);
            } catch (String v2_6) {
                StringBuilder v0_1 = new StringBuilder("YunkeUtil.getConfigStringValueInt error: ");
                v0_1.append(v2_6.getMessage());
                com.elvishew.xlog.XLog$Log.e(com.yunke.versioncontrol.utils.ConfigHelper.TAG, v0_1.toString());
            }
        }
        return -1;
    }

    public static com.yunke.versioncontrol.model.EnterpriseLoginInfoMode getLoginInfo(android.content.Context p1)
    {
        com.yunke.versioncontrol.model.EnterpriseLoginInfoMode v0 = com.yunke.versioncontrol.utils.GZTHelper.getLoginInfo(p1);
        if (v0 != null) {
            return v0;
        } else {
            return com.yunke.versioncontrol.model.EnterpriseHelper.getLoginInfo(p1);
        }
    }

    public static boolean weworkUploadSwitch(android.content.Context p1)
    {
        if (com.yunke.versioncontrol.utils.ConfigHelper.getConfigStringValueInt("ENABLE_ENTERPRISE_WECHAT_DATA_RETENTION", p1) != 1) {
            return 0;
        } else {
            return 1;
        }
    }
}
