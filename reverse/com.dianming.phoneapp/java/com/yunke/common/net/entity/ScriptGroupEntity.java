package com.yunke.common.net.entity;
public class ScriptGroupEntity implements x2.b {
    private int id;
    private Boolean isAdd;
    private String name;

    public ScriptGroupEntity()
    {
        return;
    }

    public Boolean getAdd()
    {
        return this.isAdd;
    }

    public int getId()
    {
        return this.id;
    }

    public String getName()
    {
        return this.name;
    }

    public void setAdd(Boolean p1)
    {
        this.isAdd = p1;
        return;
    }

    public void setId(int p1)
    {
        this.id = p1;
        return;
    }

    public void setName(String p1)
    {
        this.name = p1;
        return;
    }
}
