package com.yunke.common.net.request;
public class WeworkMessageTaskBody implements com.yunke.common.net.request.Body {
    private String taskId;
    private String taskResult;
    private String taskStatus;

    public WeworkMessageTaskBody()
    {
        return;
    }

    public String getTaskId()
    {
        return this.taskId;
    }

    public String getTaskResult()
    {
        return this.taskResult;
    }

    public String getTaskStatus()
    {
        return this.taskStatus;
    }

    public com.yunke.common.net.request.WeworkMessageTaskBody taskId(String p1)
    {
        this.taskId = p1;
        return this;
    }

    public com.yunke.common.net.request.WeworkMessageTaskBody taskResult(String p1)
    {
        this.taskResult = p1;
        return this;
    }

    public com.yunke.common.net.request.WeworkMessageTaskBody taskStatus(String p1)
    {
        this.taskStatus = p1;
        return this;
    }
}
