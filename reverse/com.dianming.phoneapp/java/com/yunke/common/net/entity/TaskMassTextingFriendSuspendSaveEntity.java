package com.yunke.common.net.entity;
public class TaskMassTextingFriendSuspendSaveEntity implements x2.b {
    private java.util.List lastFriendMap;
    private String taskId;

    public TaskMassTextingFriendSuspendSaveEntity()
    {
        this.lastFriendMap = new java.util.ArrayList();
        return;
    }

    public java.util.List getLastFriendMap()
    {
        return this.lastFriendMap;
    }

    public String getTaskId()
    {
        return this.taskId;
    }

    public void setLastFriendMap(java.util.List p1)
    {
        this.lastFriendMap = p1;
        return;
    }

    public void setTaskId(String p1)
    {
        this.taskId = p1;
        return;
    }
}
