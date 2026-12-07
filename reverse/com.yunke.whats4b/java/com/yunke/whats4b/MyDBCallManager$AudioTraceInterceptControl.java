package com.yunke.whats4b;
public interface MyDBCallManager$AudioTraceInterceptControl {

    public abstract long getCurrentKey();

    public abstract int getRunningStatus();

    public abstract void interceptRelease();

    public abstract void interceptStart(long p0);

    public abstract void interceptStop(long p0);
}
