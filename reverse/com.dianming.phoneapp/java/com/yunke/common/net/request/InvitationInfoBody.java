package com.yunke.common.net.request;
public class InvitationInfoBody implements com.yunke.common.net.request.Body {
    private boolean open;
    private int pageNum;
    private int pageSize;

    public InvitationInfoBody()
    {
        return;
    }

    public com.yunke.common.net.request.InvitationInfoBody open(boolean p1)
    {
        this.open = p1;
        return this;
    }

    public com.yunke.common.net.request.InvitationInfoBody pageNum(int p1)
    {
        this.pageNum = p1;
        return this;
    }

    public com.yunke.common.net.request.InvitationInfoBody pageSize(int p1)
    {
        this.pageSize = p1;
        return this;
    }
}
