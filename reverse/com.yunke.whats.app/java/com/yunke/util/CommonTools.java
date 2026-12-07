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
            com.yunke.util.YunkeLog.e("CommonTools", new StringBuilder().append("thread sleep caught exception -> ").append(v1_1.toString()).toString(), v1_1);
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
