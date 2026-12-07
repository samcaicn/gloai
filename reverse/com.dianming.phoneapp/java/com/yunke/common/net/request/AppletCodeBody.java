package com.yunke.common.net.request;
public class AppletCodeBody implements com.yunke.common.net.request.Body {
    private String envVersion;
    private String page;
    private String productIdOrProjectId;
    private String shareUserId;
    private String urlType;

    public AppletCodeBody()
    {
        return;
    }

    public String getEnvVersion()
    {
        return this.envVersion;
    }

    public String getPage()
    {
        return this.page;
    }

    public String getProductIdOrProjectId()
    {
        return this.productIdOrProjectId;
    }

    public String getShareUserId()
    {
        return this.shareUserId;
    }

    public String getUrlType()
    {
        return this.urlType;
    }

    public void setEnvVersion(String p1)
    {
        this.envVersion = p1;
        return;
    }

    public void setPage(String p1)
    {
        this.page = p1;
        return;
    }

    public void setProductIdOrProjectId(String p1)
    {
        this.productIdOrProjectId = p1;
        return;
    }

    public void setShareUserId(String p1)
    {
        this.shareUserId = p1;
        return;
    }

    public void setUrlType(String p1)
    {
        this.urlType = p1;
        return;
    }
}
