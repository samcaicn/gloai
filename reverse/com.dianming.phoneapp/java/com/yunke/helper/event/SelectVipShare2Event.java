package com.yunke.helper.event;
public class SelectVipShare2Event implements s2.a {
    private int TaskId;

    public SelectVipShare2Event(int p1)
    {
        this.TaskId = p1;
        return;
    }

    public int getTaskId()
    {
        return this.TaskId;
    }
}
