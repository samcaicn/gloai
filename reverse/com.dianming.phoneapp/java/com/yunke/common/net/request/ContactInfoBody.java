package com.yunke.common.net.request;
public class ContactInfoBody implements com.yunke.common.net.request.Body {
    private String customerWechat;
    private String customerWechatNickName;
    private int isDuo;
    private String userWechat;

    public ContactInfoBody()
    {
        return;
    }

    public com.yunke.common.net.request.ContactInfoBody customerWechat(String p1)
    {
        this.customerWechat = p1;
        return this;
    }

    public String getCustomerWechatNickName()
    {
        return this.customerWechatNickName;
    }

    public int getIsDuo()
    {
        return this.isDuo;
    }

    public String getUserWechat()
    {
        return this.userWechat;
    }

    public com.yunke.common.net.request.ContactInfoBody isDuo(int p1)
    {
        this.isDuo = p1;
        return this;
    }

    public com.yunke.common.net.request.ContactInfoBody setCustomerWechatNickName(String p1)
    {
        this.customerWechatNickName = p1;
        return this;
    }

    public com.yunke.common.net.request.ContactInfoBody setUserWechat(String p1)
    {
        this.userWechat = p1;
        return this;
    }
}
