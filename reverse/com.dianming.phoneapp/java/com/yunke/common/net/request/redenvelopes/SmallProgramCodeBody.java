package com.yunke.common.net.request.redenvelopes;
public class SmallProgramCodeBody implements com.yunke.common.net.request.Body {
    private String page;
    private String redEnvelopeId;

    public SmallProgramCodeBody()
    {
        return;
    }

    public String getPage()
    {
        return this.page;
    }

    public String getRedEnvelopeId()
    {
        return this.redEnvelopeId;
    }

    public com.yunke.common.net.request.redenvelopes.SmallProgramCodeBody setPage(String p1)
    {
        this.page = p1;
        return this;
    }

    public com.yunke.common.net.request.redenvelopes.SmallProgramCodeBody setRedEnvelopeId(String p1)
    {
        this.redEnvelopeId = p1;
        return this;
    }
}
