package com.yunke.common.net.request;
public class UserIdBody implements com.yunke.common.net.request.Body {
    private String userId;

    public UserIdBody()
    {
        return;
    }

    public com.yunke.common.net.request.UserIdBody userId(String p1)
    {
        this.userId = p1;
        return this;
    }
}
