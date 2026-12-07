package com.yunke.common.net.request;
public class TaskKeyBody implements com.yunke.common.net.request.Body {
    private String taskKey;

    public TaskKeyBody()
    {
        return;
    }

    public com.yunke.common.net.request.TaskKeyBody taskKey(String p1)
    {
        this.taskKey = p1;
        return this;
    }
}
