package com.yunke.common.net.request;
public class WxBackUpFriendBody implements com.yunke.common.net.request.Body {
    private String cellPhoneWxz;
    private String customerWechatAlias;
    private String customerWechatArea;
    private String customerWechatDetail;
    private String customerWechatLabels;
    private String customerWechatNickname;
    private String customerWechatRemark;
    private String wechatAlias;

    public WxBackUpFriendBody()
    {
        return;
    }

    public String getCellPhoneWxz()
    {
        return this.cellPhoneWxz;
    }

    public String getCustomerWechatAlias()
    {
        return this.customerWechatAlias;
    }

    public String getCustomerWechatArea()
    {
        return this.customerWechatArea;
    }

    public String getCustomerWechatDetail()
    {
        return this.customerWechatDetail;
    }

    public String getCustomerWechatLabels()
    {
        return this.customerWechatLabels;
    }

    public String getCustomerWechatNickname()
    {
        return this.customerWechatNickname;
    }

    public String getCustomerWechatRemark()
    {
        return this.customerWechatRemark;
    }

    public String getWechatAlias()
    {
        return this.wechatAlias;
    }

    public com.yunke.common.net.request.WxBackUpFriendBody setCellPhoneWxz(String p1)
    {
        this.cellPhoneWxz = p1;
        return this;
    }

    public com.yunke.common.net.request.WxBackUpFriendBody setCustomerWechatAlias(String p1)
    {
        this.customerWechatAlias = p1;
        return this;
    }

    public com.yunke.common.net.request.WxBackUpFriendBody setCustomerWechatArea(String p1)
    {
        this.customerWechatArea = p1;
        return this;
    }

    public com.yunke.common.net.request.WxBackUpFriendBody setCustomerWechatDetail(String p1)
    {
        this.customerWechatDetail = p1;
        return this;
    }

    public com.yunke.common.net.request.WxBackUpFriendBody setCustomerWechatLabels(String p1)
    {
        this.customerWechatLabels = p1;
        return this;
    }

    public com.yunke.common.net.request.WxBackUpFriendBody setCustomerWechatNickname(String p1)
    {
        this.customerWechatNickname = p1;
        return this;
    }

    public com.yunke.common.net.request.WxBackUpFriendBody setCustomerWechatRemark(String p1)
    {
        this.customerWechatRemark = p1;
        return this;
    }

    public com.yunke.common.net.request.WxBackUpFriendBody setWechatAlias(String p1)
    {
        this.wechatAlias = p1;
        return this;
    }
}
