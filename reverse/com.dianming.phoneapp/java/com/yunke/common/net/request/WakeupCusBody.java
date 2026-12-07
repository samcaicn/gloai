package com.yunke.common.net.request;
public class WakeupCusBody implements com.yunke.common.net.request.Body {
    private int pageNum;
    private int pageSize;
    private int status;
    private String taskKey;
    private String userWxId;

    public WakeupCusBody()
    {
        return;
    }

    public com.yunke.common.net.request.WakeupCusBody pageNum(int p1)
    {
        this.pageNum = p1;
        return this;
    }

    public com.yunke.common.net.request.WakeupCusBody pageSize(int p1)
    {
        this.pageSize = p1;
        return this;
    }

    public com.yunke.common.net.request.WakeupCusBody status(int p1)
    {
        this.status = p1;
        return this;
    }

    public com.yunke.common.net.request.WakeupCusBody taskKey(String p1)
    {
        this.taskKey = p1;
        return this;
    }

    public com.yunke.common.net.request.WakeupCusBody userWxId(String p1)
    {
        this.userWxId = p1;
        return this;
    }
}
