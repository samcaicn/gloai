package com.yunke.util;
public class YunkeUtilConst {
    public static final String AES_CBC_SRC_TEXT_ENCODE = "UTF8";
    public static final String STRING_ENCODE_GB2312 = "gb2312";
    public static final String STRING_ENCODE_UTF8 = "UTF8";
    public static final String STRING_SLASH = "/";
    private static final String TAG = "YunkeUtilConst";
    public static final String YUNKE_LOG_ENCRYPT_TOKEN = "\r\n";

    public YunkeUtilConst()
    {
        return;
    }

    public static String getConfigStringValue(String p0, android.content.Context p1, String p2)
    {
        return p2;
    }

    public static String getPhoneConfigInfo(android.content.Context p8)
    {
        String v1 = 0;
        if (p8 != 0) {
            int v2_1 = p8.getContentResolver();
            if (com.yunke.util.YunkeUtilNameConst.PHONE_MODEL != null) {
                try {
                    int v2_0 = v2_1.query(com.yunke.util.YunkeUtilNameConst.PHONE_MODEL, new String[] {"JSON"}), 0, 0, 0);
                } catch (int v8_2) {
                    v2_0 = 0;
                    com.yunke.util.YunkeLog.e("YunkeUtilConst", new StringBuilder().append("YunkeUtilConst.getPhoneConfigInfo caught > ").append(v8_2.toString()).toString(), v8_2);
                    if (v2_0 == 0) {
                        return v1;
                    } else {
                        v2_0.close();
                        return v1;
                    }
                    if (v2_0 != 0) {
                        v2_0.close();
                    }
                    return 0;
                } catch (int v8_1) {
                    if (v1 != null) {
                        v1.close();
                    }
                    throw v8_1;
                } catch (int v8_1) {
                    v1 = v2_0;
                }
                if (v2_0 != 0) {
                    try {
                        if (v2_0.getCount() != 0) {
                            if (v2_0.moveToNext()) {
                                v1 = v2_0.getString(v2_0.getColumnIndex("JSON"));
                            }
                        } else {
                            if (v2_0 != 0) {
                                v2_0.close();
                            }
                        }
                    } catch (int v8_2) {
                    }
                }
                if (v2_0 == 0) {
                    return v1;
                } else {
                }
            } else {
                return 0;
            }
        } else {
            com.yunke.util.YunkeLog.e("YunkeUtilConst", "YunkeUtilConst.getPhoneConfigInfo invalid context.");
            return 0;
        }
    }
}
