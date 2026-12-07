package com.yunke.helper.entity;
public final class SocketPullEntity {
    public static final int $stable = 8;
    private java.util.List data;
    private String pushType;
    private String taskKey;
    private String taskType;

    static SocketPullEntity()
    {
        return;
    }

    public SocketPullEntity()
    {
        return;
    }

    public final java.util.List getData()
    {
        return this.data;
    }

    public final String getPushType()
    {
        return this.pushType;
    }

    public final String getTaskKey()
    {
        return this.taskKey;
    }

    public final String getTaskType()
    {
        return this.taskType;
    }

    public final void setData(java.util.List p1)
    {
        this.data = p1;
        return;
    }

    public final void setPushType(String p1)
    {
        this.pushType = p1;
        return;
    }

    public final void setTaskKey(String p1)
    {
        this.taskKey = p1;
        return;
    }

    public final void setTaskType(String p1)
    {
        this.taskType = p1;
        return;
    }
}
