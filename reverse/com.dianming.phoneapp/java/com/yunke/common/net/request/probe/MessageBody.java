package com.yunke.common.net.request.probe;
public class MessageBody implements com.yunke.common.net.request.Body {
    private int pageNum;
    private int pageSize;

    public MessageBody()
    {
        return;
    }

    public com.yunke.common.net.request.probe.MessageBody setPageNum(int p1)
    {
        this.pageNum = p1;
        return this;
    }

    public com.yunke.common.net.request.probe.MessageBody setPageSize(int p1)
    {
        this.pageSize = p1;
        return this;
    }
}
