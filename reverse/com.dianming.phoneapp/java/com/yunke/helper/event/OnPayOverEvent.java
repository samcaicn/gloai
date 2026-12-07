package com.yunke.helper.event;
public class OnPayOverEvent implements s2.a {
    private boolean isSuccess;

    public OnPayOverEvent()
    {
        return;
    }

    public com.yunke.helper.event.OnPayOverEvent isSuccess(boolean p1)
    {
        this.isSuccess = p1;
        return this;
    }

    public boolean isSuccess()
    {
        return this.isSuccess;
    }
}
