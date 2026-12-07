package com.yunke.common.net.entity;
public class UploadProbeEntity implements x2.b {
    private String name;
    private String originName;
    private String url;

    public UploadProbeEntity()
    {
        return;
    }

    public String getName()
    {
        return this.name;
    }

    public String getOriginName()
    {
        return this.originName;
    }

    public String getUrl()
    {
        return this.url;
    }

    public void setName(String p1)
    {
        this.name = p1;
        return;
    }

    public void setOriginName(String p1)
    {
        this.originName = p1;
        return;
    }

    public void setUrl(String p1)
    {
        this.url = p1;
        return;
    }
}
