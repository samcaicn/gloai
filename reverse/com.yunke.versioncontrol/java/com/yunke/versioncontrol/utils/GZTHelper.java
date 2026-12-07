package com.yunke.versioncontrol.utils;
public class GZTHelper {
    public static final String ENABLE_CHATROOM_DOWNLOAD_AUTO = "ENABLE_EWECHAT_GROUP_AUTO_DOWNLOAD";
    public static final String ENABLE_ENTERPRISE_WECHAT_DATA_RETENTION = "ENABLE_ENTERPRISE_WECHAT_DATA_RETENTION";
    public static final String ENABLE_RETRACT_MESSAGE = "ENABLE_RETRACT_MESSAGE";
    public static final String ENABLE_SINGLE_DOWNLOAD_AUTO = "ENABLE_EWECHAT_SINGLE_AUTO_DOWNLOAD";
    public static final android.net.Uri LOGIN_MODEL = None;
    private static final android.net.Uri PHONE_MODEL = None;
    private static final String TAG = "VersionWework";
    public static final String WECHAT_SETTING = "wechat_setting";
    public static final String WEWORK_HISTORY_UPLOAD_CONFIG_INFO = "com.yunke.wechat.wework_re_upload";
    private static final int WEWORK_UPLOAD_OFF = 0;
    private static final int WEWORK_UPLOAD_ON = 1;

    static GZTHelper()
    {
        com.yunke.versioncontrol.utils.GZTHelper.PHONE_MODEL = android.net.Uri.parse("content://com.yunke.enterprisep.contentprovider/phone/config");
        com.yunke.versioncontrol.utils.GZTHelper.LOGIN_MODEL = android.net.Uri.parse("content://com.yunke.enterprisep.contentprovider/LOGIN_MODEL");
        return;
    }

    public GZTHelper()
    {
        return;
    }

    public static boolean enableChatroomDownloadAuto(android.content.Context p1)
    {
        if (com.yunke.versioncontrol.utils.GZTHelper.getConfigStringValueInt("ENABLE_EWECHAT_GROUP_AUTO_DOWNLOAD", p1) != 1) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean enableRetractMessage(android.content.Context p1)
    {
        if (com.yunke.versioncontrol.utils.GZTHelper.getConfigStringValueInt("ENABLE_RETRACT_MESSAGE", p1) != 1) {
            return 0;
        } else {
            return 1;
        }
    }

    public static boolean enableSingleDownloadAuto(android.content.Context p1)
    {
        if (com.yunke.versioncontrol.utils.GZTHelper.getConfigStringValueInt("ENABLE_EWECHAT_SINGLE_AUTO_DOWNLOAD", p1) != 1) {
            return 0;
        } else {
            return 1;
        }
    }

    private static String getConfigStringValue(String p5, android.content.Context p6)
    {
        StringBuilder v6_8 = com.yunke.versioncontrol.utils.GZTHelper.getPhoneConfigInfo(p6);
        if (!android.text.TextUtils.isEmpty(v6_8)) {
            try {
                String v2_3 = new org.json.JSONObject(v6_8);
            } catch (String v5_1) {
                B2.a.v(v5_1, new StringBuilder("YunkeUtil.getConfigStringValue caught > "), "VersionWework", v5_1);
                return 0;
            }
            if (v2_3.optString("code").equals("10000")) {
                String v3_0 = new org.json.JSONObject(v2_3.optString("data")).optString(p5);
                StringBuilder v6_10 = new StringBuilder("YunkeUtil.getConfigStringValue: switchName=");
                v6_10.append(p5);
                v6_10.append(" value=");
                v6_10.append(v3_0);
                com.elvishew.xlog.XLog$Log.v("VersionWework", v6_10.toString());
                return v3_0;
            }
        }
        return 0;
    }

    private static int getConfigStringValueInt(String p1, android.content.Context p2)
    {
        String v1_1 = com.yunke.versioncontrol.utils.GZTHelper.getConfigStringValue(p1, p2);
        if (!android.text.TextUtils.isEmpty(v1_1)) {
            try {
                return Integer.parseInt(v1_1);
            } catch (String v1_6) {
                String v2_1 = new StringBuilder("YunkeUtil.getConfigStringValueInt error: ");
                v2_1.append(v1_6.getMessage());
                com.elvishew.xlog.XLog$Log.e("VersionWework", v2_1.toString());
            }
        }
        return -1;
    }

    public static com.yunke.versioncontrol.model.EnterpriseLoginInfoMode getLoginInfo(android.content.Context p9)
    {
        com.yunke.versioncontrol.model.EnterpriseLoginInfoMode v8 = 0;
        try {
            android.database.Cursor v1_0 = p9.getContentResolver().query(com.yunke.versioncontrol.utils.GZTHelper.LOGIN_MODEL, new String[] {"ID", "COMPANY", "TOKEN"}), 0, 0, 0);
        } catch (Exception v0_1) {
            Exception v9_1 = v0_1;
            com.yunke.versioncontrol.model.EnterpriseLoginInfoMode v2_0 = 0;
            v9_1.printStackTrace();
            if (v8 != null) {
                v8.close();
            }
            return v2_0;
        } catch (Exception v0_6) {
            Exception v9_9 = v0_6;
            if (v8 != null) {
                v8.close();
            }
            throw v9_9;
        }
        if (v1_0 != null) {
            try {
                if (!v1_0.moveToNext()) {
                    v1_0.close();
                    if (v1_0 != null) {
                        v1_0.close();
                    }
                    return v8;
                } else {
                    v2_0 = new com.yunke.versioncontrol.model.EnterpriseLoginInfoMode();
                    try {
                        v2_0.userId = v1_0.getString(v1_0.getColumnIndex("ID"));
                        v2_0.token = v1_0.getString(v1_0.getColumnIndex("TOKEN"));
                        v2_0.company = v1_0.getString(v1_0.getColumnIndex("COMPANY"));
                        v8 = v2_0;
                    } catch (Exception v0_3) {
                        v9_1 = v0_3;
                    }
                }
            } catch (Exception v0_5) {
                v9_1 = v0_5;
                v2_0 = v8;
            } catch (Exception v0_4) {
                v9_9 = v0_4;
                v8 = v1_0;
            }
            v8 = v1_0;
        }
    }

    public static String getPhoneConfigInfo(android.content.Context p9)
    {
        String v8 = 0;
        try {
            int v9_1 = p9.getContentResolver().query(com.yunke.versioncontrol.utils.GZTHelper.PHONE_MODEL, new String[] {"JSON"}), 0, 0, 0);
            try {
                if ((v9_1 != 0) && (v9_1.moveToNext())) {
                    v8 = v9_1.getString(v9_1.getColumnIndex("JSON"));
                }
            } catch (int v0_2) {
                StringBuilder v3_1 = new StringBuilder("getPhoneConfigInfo error:");
                v3_1.append(v0_2.toString());
                com.elvishew.xlog.XLog$Log.e("VersionWework", v3_1.toString());
                if (v9_1 != 0) {
                    v9_1.close();
                }
                return 0;
            }
            if (v9_1 != 0) {
                v9_1.close();
            }
            return v8;
        } catch (int v0_2) {
            v9_1 = 0;
        } catch (int v0_1) {
            if (v8 != null) {
                v8.close();
            }
            throw v0_1;
        } catch (int v0_1) {
            v8 = v9_1;
        }
    }

    public static int getUploadInterval(android.content.Context p3)
    {
        int v3_1 = com.yunke.versioncontrol.utils.GZTHelper.getPhoneConfigInfo(p3);
        if (!android.text.TextUtils.isEmpty(v3_1)) {
            try {
                org.json.JSONObject v0_10 = new org.json.JSONObject(v3_1);
            } catch (int v3_9) {
                org.json.JSONObject v0_7 = new StringBuilder("upload interval error:");
                v0_7.append(v3_9.toString());
                com.elvishew.xlog.XLog$Log.e("VersionWework", v0_7.toString());
                return 0;
            }
            if (!v0_10.optString("code").equals("10000")) {
                return 0;
            } else {
                int v3_6 = new org.json.JSONObject(v0_10.optString("data")).optString("wechat_setting");
                if (!android.text.TextUtils.isEmpty(v3_6)) {
                    return new org.json.JSONObject(v3_6).optInt("interval");
                } else {
                    return 0;
                }
            }
        } else {
            return 0;
        }
    }

    public static boolean weworkUploadSwitch(android.content.Context p1)
    {
        if (com.yunke.versioncontrol.utils.GZTHelper.getConfigStringValueInt("ENABLE_ENTERPRISE_WECHAT_DATA_RETENTION", p1) != 1) {
            return 0;
        } else {
            return 1;
        }
    }
}
