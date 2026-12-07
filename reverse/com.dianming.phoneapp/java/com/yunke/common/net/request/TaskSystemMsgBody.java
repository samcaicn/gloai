package com.yunke.common.net.request;
public class TaskSystemMsgBody implements com.yunke.common.net.request.Body {
    private int pageNum;
    private int pageSize;
    private int type;

    public TaskSystemMsgBody()
    {
        return;
    }

    public com.yunke.common.net.request.TaskSystemMsgBody setPageNum(int p1)
    {
        this.pageNum = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskSystemMsgBody setPageSize(int p1)
    {
        this.pageSize = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskSystemMsgBody setType(int p1)
    {
        this.type = p1;
        return this;
    }
}
