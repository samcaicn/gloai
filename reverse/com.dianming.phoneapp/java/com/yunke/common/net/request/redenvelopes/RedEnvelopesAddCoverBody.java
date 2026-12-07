package com.yunke.common.net.request.redenvelopes;
public class RedEnvelopesAddCoverBody implements com.yunke.common.net.request.Body {
    private int source;
    private String url;

    public RedEnvelopesAddCoverBody()
    {
        this.source = 1;
        return;
    }

    public com.yunke.common.net.request.redenvelopes.RedEnvelopesAddCoverBody setUrl(String p1)
    {
        this.url = p1;
        return this;
    }
}
