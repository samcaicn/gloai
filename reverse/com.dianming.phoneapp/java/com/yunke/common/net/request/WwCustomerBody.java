package com.yunke.common.net.request;
public class WwCustomerBody implements com.yunke.common.net.request.Body {
    private String friendPhone;

    public WwCustomerBody()
    {
        return;
    }

    public String getFriendPhone()
    {
        return this.friendPhone;
    }

    public com.yunke.common.net.request.WwCustomerBody setFriendPhone(String p1)
    {
        this.friendPhone = p1;
        return this;
    }
}
