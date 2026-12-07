package com.yunke.enterprise.service.common.usage;
public class YkUsageObserver$PackageObserver {
    private boolean mHighPriority;
    private boolean mNextNotify;

    public YkUsageObserver$PackageObserver()
    {
        this.mHighPriority = 0;
        this.mNextNotify = 1;
        return;
    }

    public void boostPriority()
    {
        this.mHighPriority = 1;
        return;
    }

    public boolean isHighPriority()
    {
        return this.mHighPriority;
    }

    public boolean isNextNotify()
    {
        return this.mNextNotify;
    }

    public void onChange(String p1, String p2)
    {
        this.mNextNotify = 0;
        return;
    }

    public void onScreenOffAppIntoBg(String p1)
    {
        return;
    }

    public void setIsNextNotify(boolean p1)
    {
        this.mNextNotify = p1;
        return;
    }
}
