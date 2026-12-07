package com.yunke.common.net.request.redenvelopes;
public class RedEnvelopesPayBody implements com.yunke.common.net.request.Body {
    private Integer amount;
    private String coverId;
    private String expandUrl;
    private Integer handlingFee;
    private String openId;
    private Integer payAmount;
    private Integer peopleNum;
    private String remark;
    private String senderHeadUrl;
    private String senderName;
    private Integer source;
    private Integer type;

    public RedEnvelopesPayBody()
    {
        this.source = Integer.valueOf(1);
        return;
    }

    public Integer getAmount()
    {
        return this.amount;
    }

    public String getCoverId()
    {
        return this.coverId;
    }

    public String getExpandUrl()
    {
        return this.expandUrl;
    }

    public Integer getHandlingFee()
    {
        return this.handlingFee;
    }

    public String getOpenId()
    {
        return this.openId;
    }

    public Integer getPayAmount()
    {
        return this.payAmount;
    }

    public Integer getPeopleNum()
    {
        return this.peopleNum;
    }

    public String getRemark()
    {
        return this.remark;
    }

    public String getSenderHeadUrl()
    {
        return this.senderHeadUrl;
    }

    public String getSenderName()
    {
        return this.senderName;
    }

    public Integer getSource()
    {
        return this.source;
    }

    public Integer getType()
    {
        return this.type;
    }

    public com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody setAmount(Integer p1)
    {
        this.amount = p1;
        return this;
    }

    public com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody setCoverId(String p1)
    {
        this.coverId = p1;
        return this;
    }

    public com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody setExpandUrl(String p1)
    {
        this.expandUrl = p1;
        return this;
    }

    public com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody setHandlingFee(Integer p1)
    {
        this.handlingFee = p1;
        return this;
    }

    public com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody setOpenId(String p1)
    {
        this.openId = p1;
        return this;
    }

    public com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody setPayAmount(Integer p1)
    {
        this.payAmount = p1;
        return this;
    }

    public com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody setPeopleNum(Integer p1)
    {
        this.peopleNum = p1;
        return this;
    }

    public com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody setRemark(String p1)
    {
        this.remark = p1;
        return this;
    }

    public com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody setSenderHeadUrl(String p1)
    {
        this.senderHeadUrl = p1;
        return this;
    }

    public com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody setSenderName(String p1)
    {
        this.senderName = p1;
        return this;
    }

    public com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody setSource(Integer p1)
    {
        this.source = p1;
        return this;
    }

    public com.yunke.common.net.request.redenvelopes.RedEnvelopesPayBody setType(Integer p1)
    {
        this.type = p1;
        return this;
    }
}
