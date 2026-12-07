package com.yunke.common.net.entity;
public class ContactResultsEntity implements x2.b {
    private boolean flag;
    private String id;
    private String name;

    public ContactResultsEntity()
    {
        return;
    }

    public String getId()
    {
        return this.id;
    }

    public String getName()
    {
        return this.name;
    }

    public boolean isFlag()
    {
        return this.flag;
    }

    public void setFlag(boolean p1)
    {
        this.flag = p1;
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
}
