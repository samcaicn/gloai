package com.yunke.helper.event;
public class RecoverTitleTextEvent implements s2.a {
    private boolean count;

    public RecoverTitleTextEvent(boolean p1)
    {
        this.count = p1;
        return;
    }

    public boolean isCount()
    {
        return this.count;
    }

    public void setCount(boolean p1)
    {
        this.count = p1;
        return;
    }
}
