package com.yunke.enterprise.service.common.usage;
public class YkUsageObserver$CompObserver {
    private boolean isNextNotify;

    public YkUsageObserver$CompObserver()
    {
        this.isNextNotify = 1;
        return;
    }

    public boolean isNextNotify()
    {
        return this.isNextNotify;
    }

    public void onChange(android.content.ComponentName p1, android.content.ComponentName p2)
    {
        this.isNextNotify = 0;
        return;
    }

    public void setIsNextNotify(boolean p1)
    {
        this.isNextNotify = p1;
        return;
    }
}
