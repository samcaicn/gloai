package com.yunke.whats4b.util;
public class TimeIntervalUtil {
    private static final com.yunke.whats4b.util.TimeIntervalUtil ourInstance;
    private java.util.HashMap mTimeCache;

    static TimeIntervalUtil()
    {
        com.yunke.whats4b.util.TimeIntervalUtil.ourInstance = new com.yunke.whats4b.util.TimeIntervalUtil();
        return;
    }

    private TimeIntervalUtil()
    {
        this.mTimeCache = new java.util.HashMap();
        return;
    }

    public static com.yunke.whats4b.util.TimeIntervalUtil get()
    {
        return com.yunke.whats4b.util.TimeIntervalUtil.ourInstance;
    }

    boolean avalible(com.yunke.whats4b.bean.TimePointEnum p8)
    {
        long v5_0;
        Long v0_0 = System.currentTimeMillis();
        java.util.HashMap v2_4 = ((Long) this.mTimeCache.get(p8));
        long v3 = p8.getInterval();
        if (v2_4 != null) {
            v5_0 = v2_4.longValue();
        } else {
            v5_0 = 0;
        }
        if ((v0_0 - v5_0) <= v3) {
            return 0;
        } else {
            this.mTimeCache.put(p8, Long.valueOf(v0_0));
            return 1;
        }
    }

    long getWaitingTimeSecond(com.yunke.whats4b.bean.TimePointEnum p8)
    {
        long v5_0;
        Long v2_2 = ((Long) this.mTimeCache.get(p8));
        long v3_3 = (p8.getInterval() - System.currentTimeMillis());
        long v0_1 = 0;
        if (v2_2 != null) {
            v5_0 = v2_2.longValue();
        } else {
            v5_0 = 0;
        }
        long v3_1 = ((v3_3 + v5_0) / 1000);
        if (v3_1 >= 0) {
            v0_1 = v3_1;
        }
        return v0_1;
    }
}
