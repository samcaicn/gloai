package com.yunke.common.net.entity;
public class PushReceiverMsgEntity implements x2.b {
    private com.yunke.common.net.entity.PopMsgEntity custom;

    public PushReceiverMsgEntity()
    {
        return;
    }

    public com.yunke.common.net.entity.PopMsgEntity getCustom()
    {
        return this.custom;
    }

    public void setCustom(com.yunke.common.net.entity.PopMsgEntity p1)
    {
        this.custom = p1;
        return;
    }
}
