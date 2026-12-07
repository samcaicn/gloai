package com.yunke.common.net.request;
public class PushConfigBody implements com.yunke.common.net.request.Body {
    private Integer browse;
    private Integer taskExpire;
    private Integer taskNew;
    private Integer taskReward;

    public PushConfigBody()
    {
        return;
    }

    public com.yunke.common.net.request.PushConfigBody setBrowse(Integer p1)
    {
        this.browse = p1;
        return this;
    }

    public com.yunke.common.net.request.PushConfigBody setTaskExpire(Integer p1)
    {
        this.taskExpire = p1;
        return this;
    }

    public com.yunke.common.net.request.PushConfigBody setTaskNew(Integer p1)
    {
        this.taskNew = p1;
        return this;
    }

    public com.yunke.common.net.request.PushConfigBody setTaskReward(Integer p1)
    {
        this.taskReward = p1;
        return this;
    }
}
