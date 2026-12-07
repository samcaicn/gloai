package com.yunke.enterprise.service.common.jitter_task;
public class RetryPeriod {
    private static final long MIN_DURATION = 5000;
    public static final com.yunke.enterprise.service.common.jitter_task.RetryPeriod PERIOD_HIGH_FREQUENCY = None;
    public static final com.yunke.enterprise.service.common.jitter_task.RetryPeriod PERIOD_LOW_FREQUENCY = None;
    public static final com.yunke.enterprise.service.common.jitter_task.RetryPeriod PERIOD_MID_FREQUENCY = None;
    private static final String TAG = "RetryDuration";
    private final java.util.List periods;
    private int retryIndex;

    static RetryPeriod()
    {
        Long v2_8 = new Long[5];
        v2_8[0] = Long.valueOf(java.util.concurrent.TimeUnit.SECONDS.toMillis(10));
        v2_8[1] = Long.valueOf(java.util.concurrent.TimeUnit.SECONDS.toMillis(30));
        v2_8[2] = Long.valueOf(java.util.concurrent.TimeUnit.MINUTES.toMillis(1));
        v2_8[3] = Long.valueOf(java.util.concurrent.TimeUnit.MINUTES.toMillis(3));
        v2_8[4] = Long.valueOf(java.util.concurrent.TimeUnit.MINUTES.toMillis(5));
        com.yunke.enterprise.service.common.jitter_task.RetryPeriod.PERIOD_HIGH_FREQUENCY = new com.yunke.enterprise.service.common.jitter_task.RetryPeriod(java.util.Arrays.asList(v2_8));
        Long v2_10 = new Long[5];
        v2_10[0] = Long.valueOf(java.util.concurrent.TimeUnit.MINUTES.toMillis(1));
        v2_10[1] = Long.valueOf(java.util.concurrent.TimeUnit.MINUTES.toMillis(3));
        v2_10[2] = Long.valueOf(java.util.concurrent.TimeUnit.MINUTES.toMillis(5));
        v2_10[3] = Long.valueOf(java.util.concurrent.TimeUnit.MINUTES.toMillis(10));
        v2_10[4] = Long.valueOf(java.util.concurrent.TimeUnit.MINUTES.toMillis(30));
        com.yunke.enterprise.service.common.jitter_task.RetryPeriod.PERIOD_MID_FREQUENCY = new com.yunke.enterprise.service.common.jitter_task.RetryPeriod(java.util.Arrays.asList(v2_10));
        java.util.List v1_2 = new Long[5];
        v1_2[0] = Long.valueOf(java.util.concurrent.TimeUnit.MINUTES.toMillis(5));
        v1_2[1] = Long.valueOf(java.util.concurrent.TimeUnit.MINUTES.toMillis(10));
        v1_2[2] = Long.valueOf(java.util.concurrent.TimeUnit.MINUTES.toMillis(30));
        v1_2[3] = Long.valueOf(java.util.concurrent.TimeUnit.HOURS.toMillis(1));
        v1_2[4] = Long.valueOf(java.util.concurrent.TimeUnit.HOURS.toMillis(2));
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
            int v1_2 = this.retryIndex;
            if (this.periods.size() <= v1_2) {
                long v0_1 = this.periods;
                return Math.max(5000, ((Long) v0_1.get((v0_1.size() - 1))).longValue());
            } else {
                return Math.max(5000, ((Long) this.periods.get(v1_2)).longValue());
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
        return new StringBuilder("RetryPeriod{periods=").append(this.periods).append(", retryIndex=").append(this.retryIndex).append(125).toString();
    }
}
