package com.yunke.common.net.request.redenvelopes;
public class RedEnvelopesPayInfoBody implements com.yunke.common.net.request.Body {
    private String id;

    public RedEnvelopesPayInfoBody()
    {
        return;
    }

    public String getId()
    {
        return this.id;
    }

    public com.yunke.common.net.request.redenvelopes.RedEnvelopesPayInfoBody setId(String p1)
    {
        this.id = p1;
        return this;
    }
}
