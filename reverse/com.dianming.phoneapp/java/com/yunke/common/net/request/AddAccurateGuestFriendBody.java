package com.yunke.common.net.request;
public class AddAccurateGuestFriendBody implements com.yunke.common.net.request.Body {
    private java.util.List list;
    private String userId;

    public AddAccurateGuestFriendBody()
    {
        return;
    }

    public java.util.List getList()
    {
        return this.list;
    }

    public String getUserId()
    {
        return this.userId;
    }

    public com.yunke.common.net.request.AddAccurateGuestFriendBody setList(java.util.List p1)
    {
        this.list = p1;
        return this;
    }

    public com.yunke.common.net.request.AddAccurateGuestFriendBody setUserId(String p1)
    {
        this.userId = p1;
        return this;
    }
}
