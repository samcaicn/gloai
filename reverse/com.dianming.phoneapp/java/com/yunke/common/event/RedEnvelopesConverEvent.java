package com.yunke.common.event;
public class RedEnvelopesConverEvent implements s2.a {
    private com.yunke.common.net.entity.redenvelopes.RedEnvelopesCoverEntity cover;
    private int type;

    public RedEnvelopesConverEvent()
    {
        return;
    }

    public com.yunke.common.net.entity.redenvelopes.RedEnvelopesCoverEntity getCover()
    {
        return this.cover;
    }

    public int getType()
    {
        return this.type;
    }

    public com.yunke.common.event.RedEnvelopesConverEvent setCover(com.yunke.common.net.entity.redenvelopes.RedEnvelopesCoverEntity p1)
    {
        this.cover = p1;
        return this;
    }

    public com.yunke.common.event.RedEnvelopesConverEvent setType(int p1)
    {
        this.type = p1;
        return this;
    }
}
