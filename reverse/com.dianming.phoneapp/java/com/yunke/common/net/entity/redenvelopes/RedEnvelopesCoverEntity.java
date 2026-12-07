package com.yunke.common.net.entity.redenvelopes;
public class RedEnvelopesCoverEntity implements x2.b {
    private String id;
    private String smallUrl;
    private int source;
    private String thumbnailUrl;
    private String url;

    public RedEnvelopesCoverEntity()
    {
        return;
    }

    public String getId()
    {
        return this.id;
    }

    public String getSmallUrl()
    {
        return this.smallUrl;
    }

    public int getSource()
    {
        return this.source;
    }

    public String getThumbnailUrl()
    {
        return this.thumbnailUrl;
    }

    public String getUrl()
    {
        return this.url;
    }

    public com.yunke.common.net.entity.redenvelopes.RedEnvelopesCoverEntity setId(String p1)
    {
        this.id = p1;
        return this;
    }

    public com.yunke.common.net.entity.redenvelopes.RedEnvelopesCoverEntity setSmallUrl(String p1)
    {
        this.smallUrl = p1;
        return this;
    }

    public com.yunke.common.net.entity.redenvelopes.RedEnvelopesCoverEntity setSource(int p1)
    {
        this.source = p1;
        return this;
    }

    public com.yunke.common.net.entity.redenvelopes.RedEnvelopesCoverEntity setThumbnailUrl(String p1)
    {
        this.thumbnailUrl = p1;
        return this;
    }

    public com.yunke.common.net.entity.redenvelopes.RedEnvelopesCoverEntity setUrl(String p1)
    {
        this.url = p1;
        return this;
    }
}
