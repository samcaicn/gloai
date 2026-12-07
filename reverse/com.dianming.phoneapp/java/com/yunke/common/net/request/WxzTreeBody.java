package com.yunke.common.net.request;
public class WxzTreeBody implements com.yunke.common.net.request.Body {
    private String id;
    private String keyword;
    private boolean onlyUseAuth;
    private java.util.List productIds;
    private boolean showUser;

    public WxzTreeBody()
    {
        return;
    }

    public String getId()
    {
        return this.id;
    }

    public String getKeyword()
    {
        return this.keyword;
    }

    public java.util.List getProductIds()
    {
        return this.productIds;
    }

    public com.yunke.common.net.request.WxzTreeBody id(String p1)
    {
        this.id = p1;
        return this;
    }

    public boolean isOnlyUseAuth()
    {
        return this.onlyUseAuth;
    }

    public boolean isShowUser()
    {
        return this.showUser;
    }

    public com.yunke.common.net.request.WxzTreeBody keyword(String p1)
    {
        this.keyword = p1;
        return this;
    }

    public com.yunke.common.net.request.WxzTreeBody onlyUseAuth(boolean p1)
    {
        this.onlyUseAuth = p1;
        return this;
    }

    public com.yunke.common.net.request.WxzTreeBody productIds(java.util.List p1)
    {
        this.productIds = p1;
        return this;
    }

    public com.yunke.common.net.request.WxzTreeBody showUser(boolean p1)
    {
        this.showUser = p1;
        return this;
    }
}
