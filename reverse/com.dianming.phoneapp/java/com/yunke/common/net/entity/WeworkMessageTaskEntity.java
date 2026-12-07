package com.yunke.common.net.entity;
public class WeworkMessageTaskEntity implements x2.b {
    private java.util.List appParams;
    private int dataType;
    private String taskId;
    private String wechatMobile;
    private String wechatName;
    private int wechatType;

    public WeworkMessageTaskEntity()
    {
        return;
    }

    public java.util.List getAppParams()
    {
        return this.appParams;
    }

    public int getDataType()
    {
        return this.dataType;
    }

    public String getTaskId()
    {
        return this.taskId;
    }

    public String getWechatMobile()
    {
        return this.wechatMobile;
    }

    public String getWechatName()
    {
        return this.wechatName;
    }

    public int getWechatType()
    {
        return this.wechatType;
    }

    public void setTaskId(String p1)
    {
        this.taskId = p1;
        return;
    }

    public void setWechatMobile(String p1)
    {
        this.wechatMobile = p1;
        return;
    }

    public void setWechatName(String p1)
    {
        this.wechatName = p1;
        return;
    }

    public void setWechatType(int p1)
    {
        this.wechatType = p1;
        return;
    }
}
