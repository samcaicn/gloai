package com.yunke.helper.entity;
public class TaskMultiEntity implements x2.b {
    private com.yunke.common.net.entity.TaskEntity taskEntity;
    private int type;

    public TaskMultiEntity()
    {
        this.type = 0;
        return;
    }

    public TaskMultiEntity(int p1, com.yunke.common.net.entity.TaskEntity p2)
    {
        this.type = p1;
        this.taskEntity = p2;
        return;
    }

    public com.yunke.common.net.entity.TaskEntity getTaskEntity()
    {
        return this.taskEntity;
    }

    public int getType()
    {
        return this.type;
    }

    public void setTaskEntity(com.yunke.common.net.entity.TaskEntity p1)
    {
        this.taskEntity = p1;
        return;
    }

    public void setType(int p1)
    {
        this.type = p1;
        return;
    }
}
