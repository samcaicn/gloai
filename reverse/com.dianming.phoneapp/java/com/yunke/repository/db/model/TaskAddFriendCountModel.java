package com.yunke.repository.db.model;
public final class TaskAddFriendCountModel {
    private int pushCount;
    private int taskCount;

    public TaskAddFriendCountModel()
    {
        return;
    }

    public final int getNoPushCount()
    {
        return (this.taskCount - this.pushCount);
    }

    public final int getPushCount()
    {
        return this.pushCount;
    }

    public final int getTaskCount()
    {
        return this.taskCount;
    }

    public final void setPushCount(int p1)
    {
        this.pushCount = p1;
        return;
    }

    public final void setTaskCount(int p1)
    {
        this.taskCount = p1;
        return;
    }
}
