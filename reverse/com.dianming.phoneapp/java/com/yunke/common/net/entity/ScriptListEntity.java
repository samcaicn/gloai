package com.yunke.common.net.entity;
public class ScriptListEntity implements x2.b {
    private String id;
    private String identifier;
    private String name;
    private int type;
    private String url;
    private int version;

    public ScriptListEntity()
    {
        return;
    }

    public String getId()
    {
        return this.id;
    }

    public String getIdentifier()
    {
        return this.identifier;
    }

    public String getName()
    {
        return this.name;
    }

    public int getType()
    {
        return this.type;
    }

    public String getUrl()
    {
        return this.url;
    }

    public int getVersion()
    {
        return this.version;
    }

    public void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public void setIdentifier(String p1)
    {
        this.identifier = p1;
        return;
    }

    public void setName(String p1)
    {
        this.name = p1;
        return;
    }

    public void setType(int p1)
    {
        this.type = p1;
        return;
    }

    public void setUrl(String p1)
    {
        this.url = p1;
        return;
    }

    public void setVersion(int p1)
    {
        this.version = p1;
        return;
    }
}
