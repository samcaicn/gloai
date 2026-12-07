package com.yunke.common.event;
public class WithdrawalRefreshEvent implements s2.a {
    private int type;

    public WithdrawalRefreshEvent()
    {
        this.type = 0;
        return;
    }

    public WithdrawalRefreshEvent(int p1)
    {
        this.type = p1;
        return;
    }

    public int getType()
    {
        return this.type;
    }
}
