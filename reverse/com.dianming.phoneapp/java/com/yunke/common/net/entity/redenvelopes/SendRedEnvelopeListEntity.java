package com.yunke.common.net.entity.redenvelopes;
public class SendRedEnvelopeListEntity implements x2.b {
    private long allAmount;
    private int pages;
    private java.util.List result;
    private int total;

    public SendRedEnvelopeListEntity()
    {
        return;
    }

    public long getAllAmount()
    {
        return this.allAmount;
    }

    public int getPages()
    {
        return this.pages;
    }

    public java.util.List getResult()
    {
        return this.result;
    }

    public int getTotal()
    {
        return this.total;
    }

    public void setAllAmount(long p1)
    {
        this.allAmount = p1;
        return;
    }

    public void setPages(int p1)
    {
        this.pages = p1;
        return;
    }

    public void setResult(java.util.List p1)
    {
        this.result = p1;
        return;
    }

    public void setTotal(int p1)
    {
        this.total = p1;
        return;
    }
}
