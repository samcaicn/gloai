package com.yunke.common.net.request;
public class GetFriendSetBody implements com.yunke.common.net.request.Body {
    private String selected;
    private String type;

    public GetFriendSetBody()
    {
        return;
    }

    public String getSelected()
    {
        return this.selected;
    }

    public com.yunke.common.net.request.GetFriendSetBody setSelected(String p1)
    {
        this.selected = p1;
        return this;
    }

    public com.yunke.common.net.request.GetFriendSetBody setType(String p1)
    {
        this.type = p1;
        return this;
    }
}
