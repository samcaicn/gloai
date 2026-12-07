package com.yunke.common.net.entity;
public class AppletCodeInfoEntity implements x2.b {
    private String id;
    private String productIdOrProjectId;
    private String shareUserId;
    private String url;
    private String urlType;

    public AppletCodeInfoEntity()
    {
        return;
    }

    public String getId()
    {
        return this.id;
    }

    public String getProductIdOrProjectId()
    {
        return this.productIdOrProjectId;
    }

    public String getShareUserId()
    {
        return this.shareUserId;
    }

    public String getUrl()
    {
        return this.url;
    }

    public String getUrlType()
    {
        return this.urlType;
    }

    public void setId(String p1)
    {
        this.id = p1;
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

    public void setUrl(String p1)
    {
        this.url = p1;
        return;
    }

    public void setUrlType(String p1)
    {
        this.urlType = p1;
        return;
    }
}
