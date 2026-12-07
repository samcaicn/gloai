package com.yunke.common.net.request;
public class PhoneRelateWechatBody implements com.yunke.common.net.request.Body {
    private String cellPhoneWxz;
    private String customerWechatAlias;
    private String customerWechatNickname;
    private String wechatAlias;

    public PhoneRelateWechatBody()
    {
        return;
    }

    public com.yunke.common.net.request.PhoneRelateWechatBody cellPhoneWxz(String p1)
    {
        this.cellPhoneWxz = p1;
        return this;
    }

    public com.yunke.common.net.request.PhoneRelateWechatBody customerWechatAlias(String p1)
    {
        this.customerWechatAlias = p1;
        return this;
    }

    public com.yunke.common.net.request.PhoneRelateWechatBody customerWechatNickname(String p1)
    {
        this.customerWechatNickname = p1;
        return this;
    }

    public String getCellPhoneWxz()
    {
        return this.cellPhoneWxz;
    }

    public String getCustomerWechatAlias()
    {
        return this.customerWechatAlias;
    }

    public String getWechatAlias()
    {
        return this.wechatAlias;
    }

    public void setCellPhoneWxz(String p1)
    {
        this.cellPhoneWxz = p1;
        return;
    }

    public void setCustomerWechatAlias(String p1)
    {
        this.customerWechatAlias = p1;
        return;
    }

    public void setWechatAlias(String p1)
    {
        this.wechatAlias = p1;
        return;
    }

    public com.yunke.common.net.request.PhoneRelateWechatBody wechatAlias(String p1)
    {
        this.wechatAlias = p1;
        return this;
    }
}
