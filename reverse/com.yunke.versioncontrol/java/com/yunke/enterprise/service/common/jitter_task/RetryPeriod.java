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
        java.util.List v1_0 = java.util.concurrent.TimeUnit.SECONDS;
        java.util.concurrent.TimeUnit v7_0 = java.util.concurrent.TimeUnit.MINUTES;
        com.yunke.enterprise.service.common.jitter_task.RetryPeriod.PERIOD_HIGH_FREQUENCY = new com.yunke.enterprise.service.common.jitter_task.RetryPeriod(java.util.Arrays.asList(new Long[] {Long.valueOf(v1_0.toMillis(10)), Long.valueOf(v1_0.toMillis(30)), Long.valueOf(v7_0.toMillis(1)), Long.valueOf(v7_0.toMillis(3)), Long.valueOf(v7_0.toMillis(5))})));
        com.yunke.enterprise.service.common.jitter_task.RetryPeriod.PERIOD_MID_FREQUENCY = new com.yunke.enterprise.service.common.jitter_task.RetryPeriod(java.util.Arrays.asList(new Long[] {Long.valueOf(v7_0.toMillis(1)), Long.valueOf(v7_0.toMillis(3)), Long.valueOf(v7_0.toMillis(5)), Long.valueOf(v7_0.toMillis(10)), Long.valueOf(v7_0.toMillis(30))})));
        Long v4_6 = java.util.concurrent.TimeUnit.HOURS;
        com.yunke.enterprise.service.common.jitter_task.RetryPeriod.PERIOD_LOW_FREQUENCY = new com.yunke.enterprise.service.common.jitter_task.RetryPeriod(java.util.Arrays.asList(new Long[] {Long.valueOf(v7_0.toMillis(5)), Long.valueOf(v7_0.toMillis(10)), Long.valueOf(v7_0.toMillis(30)), Long.valueOf(v4_6.toMillis(1)), Long.valueOf(v4_6.toMillis(2))})));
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
        String v0_2 = new StringBuilder("RetryPeriod{periods=");
        v0_2.append(this.periods);
        v0_2.append(", retryIndex=");
        v0_2.append(this.retryIndex);
        v0_2.append(125);
        return v0_2.toString();
    }
}
