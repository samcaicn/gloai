package com.yunke.common.net.entity;
public class UpdateCacheEntity implements x2.b {
    private String desc;
    private String url;

    public UpdateCacheEntity()
    {
        return;
    }

    public com.yunke.common.net.entity.UpdateCacheEntity desc(String p1)
    {
        this.desc = p1;
        return this;
    }

    public String getDesc()
    {
        return this.desc;
    }

    public String getUrl()
    {
        return this.url;
    }

    public void setDesc(String p1)
    {
        this.desc = p1;
        return;
    }

    public void setUrl(String p1)
    {
        this.url = p1;
        return;
    }

    public com.yunke.common.net.entity.UpdateCacheEntity url(String p1)
    {
        this.url = p1;
        return this;
    }
}
