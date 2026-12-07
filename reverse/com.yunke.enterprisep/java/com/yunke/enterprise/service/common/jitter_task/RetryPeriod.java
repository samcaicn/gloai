package com.yunke.enterprise.service.common.jitter_task;
public class RetryPeriod {
    private static final long MIN_DURATION = 5000;
    public static final com.yunke.enterprise.service.common.jitter_task.RetryPeriod PERIOD_HIGH_FREQUENCY = None;
    public static final com.yunke.enterprise.service.common.jitter_task.RetryPeriod PERIOD_LOW_FREQUENCY = None;
    public static final com.yunke.enterprise.service.common.jitter_task.RetryPeriod PERIOD_MID_FREQUENCY = None;
    private static final String TAG = "RetryDuration";
    private final java.util.List periods;
    private int retryIndex;

    public static RetryPeriod()
    {
        Long v2_2 = new Long[5];
        long v3_3 = java.util.concurrent.TimeUnit.SECONDS;
        v2_2[0] = Long.valueOf(v3_3.toMillis(10));
        v2_2[1] = Long.valueOf(v3_3.toMillis(30));
        long v3_2 = java.util.concurrent.TimeUnit.MINUTES;
        v2_2[2] = Long.valueOf(v3_2.toMillis(1));
        v2_2[3] = Long.valueOf(v3_2.toMillis(3));
        v2_2[4] = Long.valueOf(v3_2.toMillis(5));
        com.yunke.enterprise.service.common.jitter_task.RetryPeriod.PERIOD_HIGH_FREQUENCY = new com.yunke.enterprise.service.common.jitter_task.RetryPeriod(java.util.Arrays.asList(v2_2));
        Long v2_4 = new Long[5];
        v2_4[0] = Long.valueOf(v3_2.toMillis(1));
        v2_4[1] = Long.valueOf(v3_2.toMillis(3));
        v2_4[2] = Long.valueOf(v3_2.toMillis(5));
        v2_4[3] = Long.valueOf(v3_2.toMillis(10));
        v2_4[4] = Long.valueOf(v3_2.toMillis(30));
        com.yunke.enterprise.service.common.jitter_task.RetryPeriod.PERIOD_MID_FREQUENCY = new com.yunke.enterprise.service.common.jitter_task.RetryPeriod(java.util.Arrays.asList(v2_4));
        java.util.List v1_2 = new Long[5];
        v1_2[0] = Long.valueOf(v3_2.toMillis(5));
        v1_2[1] = Long.valueOf(v3_2.toMillis(10));
        v1_2[2] = Long.valueOf(v3_2.toMillis(30));
        Long v2_10 = java.util.concurrent.TimeUnit.HOURS;
        v1_2[3] = Long.valueOf(v2_10.toMillis(1));
        v1_2[4] = Long.valueOf(v2_10.toMillis(2));
        com.yunke.enterprise.service.common.jitter_task.RetryPeriod.PERIOD_LOW_FREQUENCY = new com.yunke.enterprise.service.common.jitter_task.RetryPeriod(java.util.Arrays.asList(v1_2));
        return;
    }

    public RetryPeriod(java.util.List p2)
    {
        this.retryIndex = 0;
        this.periods = p2;
        return;
    }

    public long getDuration()
    {
        long v0_0 = this.periods;
        if ((v0_0 != 0) && (!v0_0.isEmpty())) {
            int v1_1 = this.retryIndex;
            if (this.periods.size() <= v1_1) {
                return Math.max(5000, ((Long) g.A(this.periods, -1)).longValue());
            } else {
                return Math.max(5000, ((Long) this.periods.get(v1_1)).longValue());
            }
        } else {
            return -1;
        }
    }

    public int getRetryIndex()
    {
        return this.retryIndex;
    }

    public void incrementRetryCount()
    {
        this.retryIndex = (this.retryIndex + 1);
        return;
    }

    public void resetRetryCount()
    {
        this.retryIndex = 0;
        return;
    }

    public String toString()
    {
        String v0_2 = new StringBuilder("RetryPeriod{periods=");
        v0_2.append(this.periods);
        v0_2.append(", retryIndex=");
        return androidx.constraintlayout.core.motion.utils.a.o(v0_2, this.retryIndex, 125);
    }
}
