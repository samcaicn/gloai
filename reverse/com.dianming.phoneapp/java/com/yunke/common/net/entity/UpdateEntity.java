package com.yunke.common.net.entity;
public class UpdateEntity implements x2.b {
    private String desc;
    private Integer force;
    private String platform;
    private String title;
    private Integer update;
    private boolean updateLater;
    private String url;
    private String version;
    private int versionCode;

    public UpdateEntity()
    {
        return;
    }

    public String getDesc()
    {
        return this.desc;
    }

    public Integer getForce()
    {
        return this.force;
    }

    public String getPlatform()
    {
        return this.platform;
    }

    public String getTitle()
    {
        return this.title;
    }

    public Integer getUpdate()
    {
        return this.update;
    }

    public String getUrl()
    {
        return this.url;
    }

    public String getVersion()
    {
        return this.version;
    }

    public int getVersionCode()
    {
        return this.versionCode;
    }

    public boolean isUpdateLater()
    {
        return this.updateLater;
    }

    public void setDesc(String p1)
    {
        this.desc = p1;
        return;
    }

    public void setForce(Integer p1)
    {
        this.force = p1;
        return;
    }

    public void setPlatform(String p1)
    {
        this.platform = p1;
        return;
    }

    public void setTitle(String p1)
    {
        this.title = p1;
        return;
    }

    public void setUpdate(Integer p1)
    {
        this.update = p1;
        return;
    }

    public void setUpdateLater(boolean p1)
    {
        this.updateLater = p1;
        return;
    }

    public void setUrl(String p1)
    {
        this.url = p1;
        return;
    }

    public void setVersion(String p1)
    {
        this.version = p1;
        return;
    }

    public void setVersionCode(int p1)
    {
        this.versionCode = p1;
        return;
    }
}
