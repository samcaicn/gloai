package com.yunke.common.net.request;
public class UpdateAutoReplyStatusBody implements com.yunke.common.net.request.Body {
    private String id;
    private boolean isUseDefault;
    private int status;

    public UpdateAutoReplyStatusBody()
    {
        return;
    }

    public com.yunke.common.net.request.UpdateAutoReplyStatusBody setId(String p1)
    {
        this.id = p1;
        return this;
    }

    public com.yunke.common.net.request.UpdateAutoReplyStatusBody setStatus(int p1)
    {
        this.status = p1;
        return this;
    }

    public com.yunke.common.net.request.UpdateAutoReplyStatusBody setUseDefault(boolean p1)
    {
        this.isUseDefault = p1;
        return this;
    }
}
