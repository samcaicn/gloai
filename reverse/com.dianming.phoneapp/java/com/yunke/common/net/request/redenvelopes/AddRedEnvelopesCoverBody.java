package com.yunke.common.net.request.redenvelopes;
public class AddRedEnvelopesCoverBody implements com.yunke.common.net.request.Body {
    private int source;
    private int url;

    public AddRedEnvelopesCoverBody()
    {
        this.source = 1;
        return;
    }

    public int getSource()
    {
        return this.source;
    }

    public int getUrl()
    {
        return this.url;
    }

    public com.yunke.common.net.request.redenvelopes.AddRedEnvelopesCoverBody setSource(int p1)
    {
        this.source = p1;
        return this;
    }

    public com.yunke.common.net.request.redenvelopes.AddRedEnvelopesCoverBody setUrl(int p1)
    {
        this.url = p1;
        return this;
    }
}
