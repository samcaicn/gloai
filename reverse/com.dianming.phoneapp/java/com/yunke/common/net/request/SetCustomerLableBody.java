package com.yunke.common.net.request;
public class SetCustomerLableBody implements com.yunke.common.net.request.Body {
    private int appType;
    private String customerWechatAlias;
    private com.yunke.common.net.request.WwCustomerInfoBody qwInfo;
    private java.util.List tagIds;
    private String wechatAlias;

    public SetCustomerLableBody()
    {
        return;
    }

    public com.yunke.common.net.request.SetCustomerLableBody customerWechatAlias(String p1)
    {
        this.customerWechatAlias = p1;
        return this;
    }

    public int getAppType()
    {
        return this.appType;
    }

    public com.yunke.common.net.request.WwCustomerInfoBody getQwInfo()
    {
        return this.qwInfo;
    }

    public com.yunke.common.net.request.SetCustomerLableBody setAppType(int p1)
    {
        this.appType = p1;
        return this;
    }

    public com.yunke.common.net.request.SetCustomerLableBody setQwInfo(com.yunke.common.net.request.WwCustomerInfoBody p1)
    {
        this.qwInfo = p1;
        return this;
    }

    public com.yunke.common.net.request.SetCustomerLableBody tagIds(java.util.List p1)
    {
        this.tagIds = p1;
        return this;
    }

    public com.yunke.common.net.request.SetCustomerLableBody wechatAlias(String p1)
    {
        this.wechatAlias = p1;
        return this;
    }
}
