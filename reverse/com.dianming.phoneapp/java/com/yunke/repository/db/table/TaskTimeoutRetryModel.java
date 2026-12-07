package com.yunke.repository.db.table;
public final class TaskTimeoutRetryModel {
    private Integer id;
    private Integer retryCount;
    private String taskCompleteBodyJson;
    private String taskFriendKey;
    private String taskKey;
    private String taskType;
    private String userId;

    public TaskTimeoutRetryModel()
    {
        this.userId = "";
        this.taskType = "";
        this.taskCompleteBodyJson = "";
        this.retryCount = Integer.valueOf(0);
        this.taskKey = "";
        this.taskFriendKey = "";
        return;
    }

    public final Integer getId()
    {
        return this.id;
    }

    public final Integer getRetryCount()
    {
        return this.retryCount;
    }

    public final String getTaskCompleteBodyJson()
    {
        return this.taskCompleteBodyJson;
    }

    public final String getTaskFriendKey()
    {
        return this.taskFriendKey;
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

    public final void setId(Integer p1)
    {
        this.id = p1;
        return;
    }

    public final void setRetryCount(Integer p1)
    {
        this.retryCount = p1;
        return;
    }

    public final void setTaskCompleteBodyJson(String p1)
    {
        this.taskCompleteBodyJson = p1;
        return;
    }

    public final void setTaskFriendKey(String p1)
    {
        this.taskFriendKey = p1;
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

    public final void setUserId(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.userId = p2;
        return;
    }
}
