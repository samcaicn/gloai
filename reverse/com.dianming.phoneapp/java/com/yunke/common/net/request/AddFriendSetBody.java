package com.yunke.common.net.request;
public class AddFriendSetBody implements com.yunke.common.net.request.Body {
    private String content;
    private String id;
    private String type;

    public AddFriendSetBody()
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

    public void setType(String p1)
    {
        this.type = p1;
        return;
    }
}
