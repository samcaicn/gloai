package com.yunke.common.net.entity;
public class TaskSystemMsgEntity implements x2.b {
    private String content;
    private Long createTime;
    private String id;
    private int isRead;
    private int subtype;
    private String taskKey;
    private String taskType;
    private String title;
    private int type;

    public TaskSystemMsgEntity()
    {
        return;
    }

    public String getContent()
    {
        return this.content;
    }

    public Long getCreateTime()
    {
        return this.createTime;
    }

    public String getId()
    {
        return this.id;
    }

    public int getIsRead()
    {
        return this.isRead;
    }

    public int getSubtype()
    {
        return this.subtype;
    }

    public String getTaskKey()
    {
        return this.taskKey;
    }

    public String getTaskType()
    {
        return this.taskType;
    }

    public String getTitle()
    {
        return this.title;
    }

    public int getType()
    {
        return this.type;
    }

    public void setContent(String p1)
    {
        this.content = p1;
        return;
    }

    public void setCreateTime(Long p1)
    {
        this.createTime = p1;
        return;
    }

    public void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public void setIsRead(int p1)
    {
        this.isRead = p1;
        return;
    }

    public void setSubtype(int p1)
    {
        this.subtype = p1;
        return;
    }

    public void setTaskKey(String p1)
    {
        this.taskKey = p1;
        return;
    }

    public void setTaskType(String p1)
    {
        this.taskType = p1;
        return;
    }

    public void setTitle(String p1)
    {
        this.title = p1;
        return;
    }

    public void setType(int p1)
    {
        this.type = p1;
        return;
    }
}
