package com.yunke.repository.db.table;
public final class TaskQueueModel {
    private int id;
    private java.util.List sendPeople;
    private String taskEntity;
    private String taskKey;
    private String taskType;
    private String userId;

    public TaskQueueModel()
    {
        this.userId = "";
        this.taskKey = "";
        this.taskType = "";
        this.taskEntity = "";
        return;
    }

    public final int getId()
    {
        return this.id;
    }

    public final java.util.List getSendPeople()
    {
        return this.sendPeople;
    }

    public final String getTaskEntity()
    {
        return this.taskEntity;
    }

    public final String getTaskKey()
    {
        return this.taskKey;
    }

    public final String getTaskType()
    {
        return this.taskType;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public final void setId(int p1)
    {
        this.id = p1;
        return;
    }

    public final void setSendPeople(java.util.List p1)
    {
        this.sendPeople = p1;
        return;
    }

    public final void setTaskEntity(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.taskEntity = p2;
        return;
    }

    public final void setTaskKey(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.taskKey = p2;
        return;
    }

    public final void setTaskType(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.taskType = p2;
        return;
    }

    public final void setUserId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.userId = p2;
        return;
    }
}
