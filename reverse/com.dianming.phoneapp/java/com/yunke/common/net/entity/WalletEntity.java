package com.yunke.common.net.entity;
public class WalletEntity implements x2.b {
    private long balance;
    private long cumulative;
    private long withdrawal;

    public WalletEntity()
    {
        return;
    }

    public long getBalance()
    {
        return this.balance;
    }

    public long getCumulative()
    {
        return this.cumulative;
    }

    public long getWithdrawal()
    {
        return this.withdrawal;
    }

    public void setBalance(long p1)
    {
        this.balance = p1;
        return;
    }

    public void setCumulative(long p1)
    {
        this.cumulative = p1;
        return;
    }

    public void setWithdrawal(long p1)
    {
        this.withdrawal = p1;
        return;
    }
}
