package com.yunke.common.net.entity;
public class SaveWxzMsgEntity extends com.yunke.entity.YunkeStatusEntity {
    private String data;
    private boolean success;

    public SaveWxzMsgEntity()
    {
        return;
    }

    public String getData()
    {
        return this.data;
    }

    public boolean isSuccess()
    {
        return this.success;
    }

    public void setData(String p1)
    {
        this.data = p1;
        return;
    }

    public void setSuccess(boolean p1)
    {
        this.success = p1;
        return;
    }
}
