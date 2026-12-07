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

    public static String getPhoneConfigInfo(android.content.Context p9)
    {
        String v2 = 0;
        if (p9 != 0) {
            int v3_1 = p9.getContentResolver();
            if (com.yunke.util.YunkeUtilNameConst.PHONE_MODEL != null) {
                try {
                    int v3_0 = v3_1.query(com.yunke.util.YunkeUtilNameConst.PHONE_MODEL, new String[] {"JSON"}), 0, 0, 0);
                } catch (int v9_2) {
                    v3_0 = 0;
                    boolean v4_4 = new StringBuilder("YunkeUtilConst.getPhoneConfigInfo caught > ");
                    v4_4.append(v9_2.toString());
                    com.elvishew.xlog.XLog$Log.e("YunkeUtilConst", v4_4.toString(), v9_2);
                    if (v3_0 == 0) {
                        return v2;
                    } else {
                        v3_0.close();
                        return v2;
                    }
                    if (v3_0 != 0) {
                        v3_0.close();
                    }
                    return 0;
                } catch (int v9_1) {
                    if (v2 != null) {
                        v2.close();
                    }
                    throw v9_1;
                } catch (int v9_1) {
                    v2 = v3_0;
                }
                if (v3_0 != 0) {
                    try {
                        if (v3_0.getCount() != 0) {
                            if (v3_0.moveToNext()) {
                                v2 = v3_0.getString(v3_0.getColumnIndex("JSON"));
                            }
                        } else {
                            if (v3_0 != 0) {
                                v3_0.close();
                            }
                        }
                    } catch (int v9_2) {
                    }
                }
                if (v3_0 == 0) {
                    return v2;
                } else {
                }
            } else {
                return 0;
            }
        } else {
            com.elvishew.xlog.XLog$Log.e("YunkeUtilConst", "YunkeUtilConst.getPhoneConfigInfo invalid context.");
            return 0;
        }
    }
}
