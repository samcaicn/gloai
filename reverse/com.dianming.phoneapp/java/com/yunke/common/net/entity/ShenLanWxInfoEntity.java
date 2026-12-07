package com.yunke.common.net.entity;
public class ShenLanWxInfoEntity implements x2.b {
    private String code;
    private com.yunke.common.net.entity.ShenLanWechatInfo wechat;

    public ShenLanWxInfoEntity()
    {
        return;
    }

    public String getCode()
    {
        return this.code;
    }

    public com.yunke.common.net.entity.ShenLanWechatInfo getWechat()
    {
        return this.wechat;
    }

    public void setCode(String p1)
    {
        this.code = p1;
        return;
    }

    public void setWechat(com.yunke.common.net.entity.ShenLanWechatInfo p1)
    {
        this.wechat = p1;
        return;
    }
}
