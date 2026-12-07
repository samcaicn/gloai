package com.yunke.common.net.entity;
public class WechatUser implements x2.b {
    private String nickName;
    private String wechat;

    public WechatUser()
    {
        return;
    }

    public String getNickName()
    {
        return this.nickName;
    }

    public String getWechat()
    {
        return this.wechat;
    }

    public void setNickName(String p1)
    {
        this.nickName = p1;
        return;
    }

    public void setWechat(String p1)
    {
        this.wechat = p1;
        return;
    }
}
