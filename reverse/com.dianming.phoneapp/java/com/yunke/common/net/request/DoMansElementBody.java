package com.yunke.common.net.request;
public class DoMansElementBody implements com.yunke.common.net.request.Body {
    private String id;
    private boolean isDept;
    private String name;
    private String pid;

    public DoMansElementBody()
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

    public String getPid()
    {
        return this.pid;
    }

    public boolean isDept()
    {
        return this.isDept;
    }

    public void setDept(boolean p1)
    {
        this.isDept = p1;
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
}
