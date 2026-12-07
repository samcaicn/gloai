package com.yunke.common.net.request;
public class TaskBatchNewsBody implements com.yunke.common.net.request.Body {
    private String id;
    private String status;

    public TaskBatchNewsBody()
    {
        return;
    }

    public com.yunke.common.net.request.TaskBatchNewsBody setId(String p1)
    {
        this.id = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskBatchNewsBody setStatus(String p1)
    {
        this.status = p1;
        return this;
    }
}
