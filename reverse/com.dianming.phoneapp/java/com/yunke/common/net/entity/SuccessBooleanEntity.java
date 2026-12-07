package com.yunke.common.net.entity;
public class SuccessBooleanEntity extends com.yunke.entity.YunkeStatusEntity {
    private boolean success;

    public SuccessBooleanEntity()
    {
        return;
    }

    public boolean isSuccess()
    {
        return this.success;
    }

    public void setSuccess(boolean p1)
    {
        this.success = p1;
        return;
    }
}
