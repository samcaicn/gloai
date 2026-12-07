package com.yunke.common.net.request;
public class TaskCloseBody implements com.yunke.common.net.request.Body {
    private String taskType;
    private String taskTypeQ;

    public TaskCloseBody()
    {
        return;
    }

    public com.yunke.common.net.request.TaskCloseBody taskType(String p1)
    {
        this.taskType = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskCloseBody taskTypeQ(String p1)
    {
        this.taskTypeQ = p1;
        return this;
    }
}
