package com.yunke.lib_common.util;
final class LogUtil$ThrottleState {
    private long lastLogAtMs;
    private int suppressed;

    public LogUtil$ThrottleState()
    {
        return;
    }

    public final long getLastLogAtMs()
    {
        return this.lastLogAtMs;
    }

    public final int getSuppressed()
    {
        return this.suppressed;
    }

    public final void setLastLogAtMs(long p1)
    {
        this.lastLogAtMs = p1;
        return;
    }

    public final void setSuppressed(int p1)
    {
        this.suppressed = p1;
        return;
    }
}
