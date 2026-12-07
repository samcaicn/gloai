package com.yunke.util;
public class YunkeSwitch {
    private static final String DOMAIN_URL_ENABLE = "DOMAIN_URL_ENABLE";
    public static boolean DOMAIN_URL_ENABLED = True;
    public static final boolean ENABLE_AMR_GZIP_LOG = False;
    public static final boolean ENABLE_COMPRESS_SLEEP = False;
    public static final boolean ENABLE_DYNAMIC_CONFIG_YUNKE_LOG_PATH = False;
    public static final boolean ENABLE_GZIP_LOG = True;
    public static final boolean ENABLE_MYDBCALL_UPLOAD = True;
    public static final boolean ENABLE_RECORD_END_SLEEP = False;
    public static final boolean ENABLE_YUNKE_LOG_LOG = True;
    public static final boolean IS_USE_RESTRICTION_CHECK_GPS_OPEN = True;
    public static final boolean LOCATION_ENABLE_ANDROID = True;
    public static final boolean LOCATION_ENABLE_BAIDU = True;
    public static final boolean LOCATION_SET_GPS_BY_USER = True;
    public static final boolean LOCATION_SET_WIFI_BY_USER = True;
    public static final boolean MYDBCALL_RECORD_USE_FILE_LOCK = False;
    public static final String MYDB_CALL_RECORD_DEFAUT_FORMAT_TYPE = "myd_call_record_format_type_pcm";
    public static final String MYDB_CALL_UPLOAD_USE_OSS_UPLOAD_ENGINE = "MYDB_CALL_UPLOAD_USE_OSS";
    public static final String MYDB_FILE_UPLOAD_USE_OSS_UPLOAD_ENGINE = "MYDB_FILE_UPLOAD_USE_OSS";
    public static final int MYDB_NOT_USE_OSS = 0;
    public static final String MYDB_PICTURE_UPLOAD_USE_OSS_UPLOAD_ENGINE = "MYDB_PICTURE_UPLOAD_USE_OSS";
    public static final int MYDB_USE_OSS = 1;
    public static final int MYDB_USE_OSS_DEF = 0;
    public static final String MYDB_VIDEO_UPLOAD_USE_OSS_UPLOAD_ENGINE = "MYDB_VIDEO_UPLOAD_USE_OSS";
    public static final boolean NOON_NIGHT_MODE_ENABLED = False;
    public static final int OSS_RESUME_UPLOAD_STYPE = 1;
    public static final int OSS_RESUME_UPLOAD_STYPE_NATIVE_STORE_BREAK_POINT = 2;
    public static final int OSS_RESUME_UPLOAD_STYPE_SERVER_STORE_BREAK_POINT = 1;
    public static final String OSS_UPLOAD_CALL_BACK_YUNKE_TYPE = "OSS_UPLOAD_CALL_BACK_YUNKE_TYPE";
    public static final String OSS_UPLOAD_CALL_BACK_YUNKE_TYPE_DEFAULT = "2";
    public static final String OSS_UPLOAD_CALL_BACK_YUNKE_TYPE_OSS = "1";
    public static final String OSS_UPLOAD_CALL_BACK_YUNKE_TYPE_YUNKE = "2";
    public static final boolean OSS_UPLOAD_USE_SYNC = True;
    public static final boolean PCM_2_MP3_DURING_RECORDING = False;
    private static final android.net.Uri PHONE_MODEL = None;
    public static final boolean RECORD_INTERCEPTION_DEBUG_ENABLED = True;
    public static final boolean REMOVE_INTERMEDIA_RECORD_FILES = True;
    public static final boolean SKIP_BACKUP_ENABLED = False;
    private static final String TAG = "YunkeSwitch";
    public static final boolean UMENG_LOG_ENABLED = True;
    public static final boolean UNIFORM_COORDINATE_TO_BAIDU = True;
    public static final boolean UPLOAD_HISTORY_WECHAT = False;
    public static final boolean UPLOAD_LOG_ENABLED = True;
    public static final boolean USE_BAIDU_API_CHANGE_COORDINATE = False;
    public static final boolean USE_FORCE_OPEN_DURING_LOCATION = False;
    public static final boolean USE_MYDBCALL_COMPRESS_ENGINE = True;

    static YunkeSwitch()
    {
        com.yunke.util.YunkeSwitch.PHONE_MODEL = android.net.Uri.parse("content://com.yunke.enterprisep.contentprovider/phone/config");
        return;
    }

    public YunkeSwitch()
    {
        return;
    }

    public static String getConfigStringValue(String p3, android.content.Context p4, String p5)
    {
        Exception v4_1 = com.yunke.util.YunkeSwitch.getPhoneConfigInfo(p4);
        if (!android.text.TextUtils.isEmpty(v4_1)) {
            try {
                String v0_5 = new org.json.JSONObject(v4_1);
            } catch (Exception v4_6) {
                com.yunke.util.YunkeLog.e("YunkeSwitch", new StringBuilder().append("YunkeSwitch.getConfigStringValue caught > ").append(v4_6.toString()).toString(), v4_6);
                return p5;
            }
            if (!v0_5.optString("code").equals("10000")) {
                return p5;
            } else {
                String v3_1 = new org.json.JSONObject(v0_5.optString("data")).optString(p3);
                try {
                    if (!android.text.TextUtils.isEmpty(v3_1)) {
                        p5 = v3_1;
                        return p5;
                    } else {
                        return p5;
                    }
                } catch (Exception v4_6) {
                    p5 = v3_1;
                }
            }
        } else {
            com.yunke.util.YunkeLog.e("YunkeSwitch", "YunkeSwitch.getConfigStringValue invalid phone config.");
            return "";
        }
    }

    public static boolean getDomainUrlEnabled(android.content.Context p2)
    {
        return android.text.TextUtils.isEmpty(com.yunke.util.YunkeSwitch.getConfigStringValue("SERVER_URL_CONFIG", p2, ""));
    }

    private static String getPhoneConfigInfo(android.content.Context p7)
    {
        int v0_0 = p7.getContentResolver();
        String v6 = 0;
        if (com.yunke.util.YunkeUtilNameConst.PHONE_MODEL != null) {
            try {
                int v0_1 = v0_0.query(com.yunke.util.YunkeUtilNameConst.PHONE_MODEL, new String[] {"JSON"}), 0, 0, 0);
            } catch (int v7_2) {
                v0_1 = 0;
                com.yunke.util.YunkeLog.e("YunkeSwitch", new StringBuilder().append("YunkeSwitch.getPhoneConfigInfo caught > ").append(v7_2.toString()).toString(), v7_2);
                if (v0_1 == 0) {
                    return v6;
                } else {
                    v0_1.close();
                    return v6;
                }
                if (v0_1 != 0) {
                    v0_1.close();
                }
                return 0;
            } catch (int v7_1) {
                if (v6 != null) {
                    v6.close();
                }
                throw v7_1;
            } catch (int v7_1) {
                v6 = v0_1;
            }
            if (v0_1 != 0) {
                try {
                    if (v0_1.getCount() != 0) {
                        if (v0_1.moveToNext()) {
                            v6 = v0_1.getString(v0_1.getColumnIndex("JSON"));
                        }
                    } else {
                        if (v0_1 != 0) {
                            v0_1.close();
                        }
                    }
                } catch (int v7_2) {
                }
            }
            if (v0_1 == 0) {
                return v6;
            } else {
            }
        } else {
            return 0;
        }
    }

    public static String getSwitchStringValue(String p8, android.content.Context p9)
    {
        String v0 = "";
        try {
            String v2_1 = p9.getContentResolver();
            String[] v4 = new String[1];
            v4[0] = p8;
            android.database.Cursor v1 = v2_1.query(com.yunke.util.YunkeUtilNameConst.PHONE_MODEL, v4, 0, 0, 0);
        } catch (String v8_1) {
            com.yunke.util.YunkeLog.e("YunkeSwitch", "YunkeSwitch.getSwitchStringValue caught > ", v8_1);
            if (v1 == null) {
                return v0;
            } else {
                v1.close();
                return v0;
            }
        } catch (String v8_2) {
            if (v1 != null) {
                v1.close();
            }
            throw v8_2;
        }
        if ((v1 != null) && (v1.moveToNext())) {
            v0 = v1.getString(v1.getColumnIndex(p8));
        }
        if (v1 == null) {
            return v0;
        } else {
        }
    }
}
