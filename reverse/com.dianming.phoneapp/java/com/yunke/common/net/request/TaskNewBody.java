package com.yunke.common.net.request;
public class TaskNewBody implements com.yunke.common.net.request.Body {
    private Integer completedExpiredStoppedStatus;
    private String createTime;
    private String createTimeEnd;
    private String createTimeStart;
    private String doStatus;
    private String endTime;
    private Integer isPageAble;
    private Integer pageNum;
    private Integer pageSize;
    private Integer queryStatus;
    private String startTime;
    private String taskName;
    private String taskStatus;
    private Integer taskType;
    private String taskTypeQ;
    private java.util.List taskTypes;

    public TaskNewBody()
    {
        return;
    }

    public com.yunke.common.net.request.TaskNewBody createTime(String p1)
    {
        this.createTime = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskNewBody createTimeEnd(String p1)
    {
        this.createTimeEnd = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskNewBody createTimeStart(String p1)
    {
        this.createTimeStart = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskNewBody doStatus(String p1)
    {
        this.doStatus = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskNewBody endTime(String p1)
    {
        this.endTime = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskNewBody isPageAble(Integer p1)
    {
        this.isPageAble = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskNewBody pageNum(Integer p1)
    {
        this.pageNum = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskNewBody pageSize(Integer p1)
    {
        this.pageSize = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskNewBody queryStatus(Integer p1)
    {
        this.queryStatus = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskNewBody queryTaskType(Integer p1)
    {
        this.taskType = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskNewBody setCompletedExpiredStoppedStatus(Integer p1)
    {
        this.completedExpiredStoppedStatus = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskNewBody setTaskType(Integer p1)
    {
        this.taskType = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskNewBody startTime(String p1)
    {
        this.startTime = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskNewBody taskStatus(String p1)
    {
        this.taskStatus = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskNewBody taskTypeQ(String p1)
    {
        this.taskTypeQ = p1;
        return this;
    }

    public com.yunke.common.net.request.TaskNewBody taskTypes(java.util.List p1)
    {
        this.taskTypes = p1;
        return this;
    }
}
