package com.yunke.common.net.request;
public class AddMaterialBody implements com.yunke.common.net.request.Body {
    private String desc;
    private String groupId;
    private String id;
    private java.util.List msgs;
    private String name;
    private int type;

    public AddMaterialBody()
    {
        return;
    }

    public String getDesc()
    {
        return this.desc;
    }

    public String getGroupId()
    {
        return this.groupId;
    }

    public String getId()
    {
        return this.id;
    }

    public java.util.List getMsgs()
    {
        return this.msgs;
    }

    public String getName()
    {
        return this.name;
    }

    public void setDesc(String p1)
    {
        this.desc = p1;
        return;
    }

    public void setGroupId(String p1)
    {
        this.groupId = p1;
        return;
    }

    public void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public void setMsgs(java.util.List p1)
    {
        this.msgs = p1;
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
}
