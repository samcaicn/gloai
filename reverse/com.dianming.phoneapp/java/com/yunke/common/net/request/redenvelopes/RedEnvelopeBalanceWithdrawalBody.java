package com.yunke.common.net.request.redenvelopes;
public class RedEnvelopeBalanceWithdrawalBody implements com.yunke.common.net.request.Body {
    private long amount;
    private String openId;
    private String source;

    public RedEnvelopeBalanceWithdrawalBody()
    {
        return;
    }

    public long getAmount()
    {
        return this.amount;
    }

    public String getOpenId()
    {
        return this.openId;
    }

    public String getSource()
    {
        return this.source;
    }

    public com.yunke.common.net.request.redenvelopes.RedEnvelopeBalanceWithdrawalBody setAmount(long p1)
    {
        this.amount = p1;
        return this;
    }

    public com.yunke.common.net.request.redenvelopes.RedEnvelopeBalanceWithdrawalBody setOpenId(String p1)
    {
        this.openId = p1;
        return this;
    }

    public com.yunke.common.net.request.redenvelopes.RedEnvelopeBalanceWithdrawalBody setSource(String p1)
    {
        this.source = p1;
        return this;
    }
}
