package com.yunke.common.net.entity;
public class TaskLog extends com.yunke.entity.YunkeStatusEntity {
    private String data;
    private com.yunke.common.net.entity.TaskLog$TaskMoney data1;

    public TaskLog()
    {
        return;
    }

    public String getData()
    {
        return this.data;
    }

    public com.yunke.common.net.entity.TaskLog$TaskMoney getData1()
    {
        return this.data1;
    }

    public void setData(String p1)
    {
        this.data = p1;
        return;
    }

    public void setData1(com.yunke.common.net.entity.TaskLog$TaskMoney p1)
    {
        this.data1 = p1;
        return;
    }
}
