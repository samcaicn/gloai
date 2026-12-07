package com.yunke.util;
public class CommonTools {
    private static final String TAG = "CommonTools";

    public CommonTools()
    {
        return;
    }

    public static void threadSleep(long p1)
    {
        try {
            Thread.sleep(p1);
        } catch (Exception v1_1) {
            String v2_1 = new StringBuilder("thread sleep caught exception -> ");
            v2_1.append(v1_1.toString());
            android.util.Log.e("CommonTools", v2_1.toString(), v1_1);
        }
        return;
    }

    public static void waitThread(long p4, long p6)
    {
        long v0 = 0;
        while (v0 < p6) {
            com.yunke.util.CommonTools.threadSleep(p4);
            v0++;
        }
        return;
    }
}
