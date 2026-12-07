package com.yunke.whats4b.util;
public class SnsUtil {
    private static final String TAG = "SnsUtil";
    static com.yunke.whats4b.util.SnsUtil snsUtil;

    public SnsUtil()
    {
        return;
    }

    public static com.yunke.whats4b.util.SnsUtil getManager()
    {
        if (com.yunke.whats4b.util.SnsUtil.snsUtil == null) {
            com.yunke.whats4b.util.SnsUtil.snsUtil = new com.yunke.whats4b.util.SnsUtil();
        }
        return com.yunke.whats4b.util.SnsUtil.snsUtil;
    }
}
