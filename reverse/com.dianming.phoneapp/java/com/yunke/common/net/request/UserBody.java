package com.yunke.common.net.request;
public class UserBody implements com.yunke.common.net.request.Body {
    private String userId;

    public UserBody()
    {
        return;
    }

    public com.yunke.common.net.request.UserBody userId(String p1)
    {
        this.userId = p1;
        return this;
    }
}
