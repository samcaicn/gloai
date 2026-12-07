package com.yunke.common.net.entity;
public class FriendSetMessageEntity implements x2.b {
    private String content;
    private String id;
    private String selected;
    private String type;

    public FriendSetMessageEntity()
    {
        return;
    }

    public String getContent()
    {
        return this.content;
    }

    public String getId()
    {
        return this.id;
    }

    public String getSelected()
    {
        return this.selected;
    }

    public String getType()
    {
        return this.type;
    }

    public void setContent(String p1)
    {
        this.content = p1;
        return;
    }

    public void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public void setSelected(String p1)
    {
        this.selected = p1;
        return;
    }

    public void setType(String p1)
    {
        this.type = p1;
        return;
    }
}
