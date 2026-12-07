package com.yunke.common.net.entity.redenvelopes;
public class RedEnvelopeDefalutEntity implements x2.b {
    private com.yunke.common.net.entity.redenvelopes.RedEnvelopesCoverEntity cover;
    private String senderHeadUrl;
    private String senderName;

    public RedEnvelopeDefalutEntity()
    {
        return;
    }

    public com.yunke.common.net.entity.redenvelopes.RedEnvelopesCoverEntity getCover()
    {
        return this.cover;
    }

    public String getSenderHeadUrl()
    {
        return this.senderHeadUrl;
    }

    public String getSenderName()
    {
        return this.senderName;
    }

    public void setCover(com.yunke.common.net.entity.redenvelopes.RedEnvelopesCoverEntity p1)
    {
        this.cover = p1;
        return;
    }

    public void setSenderHeadUrl(String p1)
    {
        this.senderHeadUrl = p1;
        return;
    }

    public void setSenderName(String p1)
    {
        this.senderName = p1;
        return;
    }
}
