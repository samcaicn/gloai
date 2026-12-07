package com.yunke.common.net.entity;
public class SensitiveOperationEntity extends com.yunke.common.net.entity.SocketBaseEntity {
    private com.yunke.common.net.entity.SensitiveSettingModel data;

    public SensitiveOperationEntity()
    {
        return;
    }

    public com.yunke.common.net.entity.SensitiveSettingModel getData()
    {
        return this.data;
    }

    public void setData(com.yunke.common.net.entity.SensitiveSettingModel p1)
    {
        this.data = p1;
        return;
    }
}
