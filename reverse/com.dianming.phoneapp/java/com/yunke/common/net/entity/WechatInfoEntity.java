package com.yunke.common.net.entity;
public class WechatInfoEntity implements x2.b {
    private String headImg;
    private String openId;

    public WechatInfoEntity()
    {
        return;
    }

    public String getHeadImg()
    {
        return this.headImg;
    }

    public String getOpenId()
    {
        return this.openId;
    }

    public void setHeadImg(String p1)
    {
        this.headImg = p1;
        return;
    }

    public void setOpenId(String p1)
    {
        this.openId = p1;
        return;
    }
}
