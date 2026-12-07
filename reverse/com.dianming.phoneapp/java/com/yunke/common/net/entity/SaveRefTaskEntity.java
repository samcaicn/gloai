package com.yunke.common.net.entity;
public class SaveRefTaskEntity extends com.yunke.entity.YunkeStatusEntity {
    private java.util.List data;
    private boolean success;

    public SaveRefTaskEntity()
    {
        return;
    }

    public java.util.List getData()
    {
        return this.data;
    }

    public boolean isSuccess()
    {
        return this.success;
    }

    public void setData(java.util.List p1)
    {
        this.data = p1;
        return;
    }

    public void setSuccess(boolean p1)
    {
        this.success = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("SaveRefTaskEntity{success=");
        v0_1.append(this.success);
        v0_1.append(125);
        return v0_1.toString();
    }
}
