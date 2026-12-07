package com.yunke.whats4b.util;
public class SwitchUtil {
    public static final int OFF = 0;
    public static final int ON = 1;
    private static final android.net.Uri PHONE_MODEL = None;
    private static final String TAG = "SwitchUtil";
    public static final String WAB_SWITCH = "upload_WhatsAppBusiness";
    private static String info;

    static SwitchUtil()
    {
        com.yunke.whats4b.util.SwitchUtil.PHONE_MODEL = android.net.Uri.parse("content://com.yunke.enterprisep.contentprovider/phone/config");
        com.yunke.whats4b.util.SwitchUtil.info = 0;
        return;
    }

    public SwitchUtil()
    {
        return;
    }

    public static boolean enableWAB(android.content.Context p1)
    {
        int v0_1 = 1;
        if (com.yunke.whats4b.util.SwitchUtil.getConfigStringValueInt("upload_WhatsAppBusiness", p1) != 1) {
            v0_1 = 0;
        }
        return v0_1;
    }

    public static String getConfigStringValue(String p3, android.content.Context p4)
    {
        String v4_1 = com.yunke.whats4b.util.SwitchUtil.getPhoneConfigInfo(p4);
        String v1 = 0;
        if (!android.text.TextUtils.isEmpty(v4_1)) {
            try {
                String v0_9 = new org.json.JSONObject(v4_1);
            } catch (String v3_1) {
                com.yunke.util.YunkeLog.e(com.yunke.whats4b.util.SwitchUtil.TAG, new StringBuilder().append("YunkeUtil.getConfigStringValue caught > ").append(v3_1.toString()).toString(), v3_1);
                return v1;
            }
            if (!v0_9.optString("code").equals("10000")) {
                return v1;
            } else {
                String v4_6 = new org.json.JSONObject(v0_9.optString("data"));
                String v0_7 = com.yunke.whats4b.util.SwitchUtil.TAG;
                com.yunke.util.YunkeLog.e(v0_7, v4_6.toString());
                v1 = v4_6.optString(p3);
                com.yunke.util.YunkeLog.v(v0_7, new StringBuilder().append("YunkeUtil.getConfigStringValue: switchName=").append(p3).append(" value=").append(v1).toString());
                return v1;
            }
        } else {
            com.yunke.util.YunkeLog.e(com.yunke.whats4b.util.SwitchUtil.TAG, "YunkeUtil.getConfigStringValue invalid phone config.");
            return 0;
        }
    }

    public static int getConfigStringValueInt(String p4, android.content.Context p5)
    {
        StringBuilder v5_1 = com.yunke.whats4b.util.SwitchUtil.getConfigStringValue(p4, p5);
        if (!android.text.TextUtils.isEmpty(v5_1)) {
            try {
                int v1_1 = Integer.parseInt(v5_1);
            } catch (StringBuilder v5_6) {
                com.yunke.util.YunkeLog.e(com.yunke.whats4b.util.SwitchUtil.TAG, new StringBuilder().append("YunkeUtil.getConfigStringValueInt error: ").append(v5_6.getMessage()).append("  ").append(p4).toString());
            }
            return v1_1;
        } else {
            com.yunke.util.YunkeLog.e(com.yunke.whats4b.util.SwitchUtil.TAG, new StringBuilder().append("YunkeUtil.getConfigStringValueInt invalid phone config.").append(p4).toString());
            return -1;
        }
    }

    public static String getPhoneConfigInfo(android.content.Context p8)
    {
        String v0_0 = com.yunke.whats4b.util.SwitchUtil.info;
        if (v0_0 == null) {
            try {
                android.database.Cursor v7 = p8.getContentResolver().query(com.yunke.whats4b.util.SwitchUtil.PHONE_MODEL, new String[] {"JSON"}), 0, 0, 0);
            } catch (String v8_4) {
                com.yunke.util.YunkeLog.e(com.yunke.whats4b.util.SwitchUtil.TAG, new StringBuilder().append("getPhoneConfigInfo error:").append(v8_4.toString()).toString());
                if (v7 == null) {
                    return com.yunke.whats4b.util.SwitchUtil.info;
                } else {
                    v7.close();
                    return com.yunke.whats4b.util.SwitchUtil.info;
                }
                if (v7 == null) {
                    return com.yunke.whats4b.util.SwitchUtil.info;
                } else {
                }
            } catch (String v8_8) {
                if (v7 != null) {
                    v7.close();
                }
                throw v8_8;
            }
            if ((v7 != null) && (v7.moveToNext())) {
                com.yunke.whats4b.util.SwitchUtil.info = v7.getString(v7.getColumnIndex("JSON"));
            }
        } else {
            return v0_0;
        }
    }
}
