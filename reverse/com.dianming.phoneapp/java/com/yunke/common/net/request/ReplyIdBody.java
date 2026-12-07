package com.yunke.common.net.request;
public class ReplyIdBody implements com.yunke.common.net.request.Body {
    private java.util.List msgIds;

    public ReplyIdBody()
    {
        return;
    }

    public java.util.List getMsgIds()
    {
        return this.msgIds;
    }

    public com.yunke.common.net.request.ReplyIdBody msgIds(java.util.List p1)
    {
        this.msgIds = p1;
        return this;
    }
}
