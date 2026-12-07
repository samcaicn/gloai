package com.yunke.common.net.request;
public class AwtSaveInfoBody implements com.yunke.common.net.request.Body {
    private String alias;
    private java.util.List bindPhones;
    private String userAlias;

    public AwtSaveInfoBody()
    {
        return;
    }

    public String getAlias()
    {
        return this.alias;
    }

    public java.util.List getBindPhones()
    {
        return this.bindPhones;
    }

    public String getUserAlias()
    {
        return this.userAlias;
    }

    public void setAlias(String p1)
    {
        this.alias = p1;
        return;
    }

    public void setBindPhones(java.util.List p1)
    {
        this.bindPhones = p1;
        return;
    }

    public void setUserAlias(String p1)
    {
        this.userAlias = p1;
        return;
    }
}
