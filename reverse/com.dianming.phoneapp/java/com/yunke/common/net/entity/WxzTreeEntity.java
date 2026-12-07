package com.yunke.common.net.entity;
public class WxzTreeEntity implements x2.b {
    private boolean checked;
    private String headUrl;
    private String id;
    private boolean isDept;
    private String name;
    private String pid;
    private String relatedId;

    public WxzTreeEntity()
    {
        return;
    }

    public String getHeadUrl()
    {
        return this.headUrl;
    }

    public String getId()
    {
        return this.id;
    }

    public String getName()
    {
        return this.name;
    }

    public String getPid()
    {
        return this.pid;
    }

    public String getRelatedId()
    {
        return this.relatedId;
    }

    public boolean isChecked()
    {
        return this.checked;
    }

    public boolean isDept()
    {
        return this.isDept;
    }

    public void setChecked(boolean p1)
    {
        this.checked = p1;
        return;
    }

    public void setDept(boolean p1)
    {
        this.isDept = p1;
        return;
    }

    public void setHeadUrl(String p1)
    {
        this.headUrl = p1;
        return;
    }

    public void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public void setName(String p1)
    {
        this.name = p1;
        return;
    }

    public void setPid(String p1)
    {
        this.pid = p1;
        return;
    }

    public void setRelatedId(String p1)
    {
        this.relatedId = p1;
        return;
    }
}
