package com.yunke.common.net.request;
public class ProfileIdBody implements com.yunke.common.net.request.Body {
    private int profileId;

    public ProfileIdBody()
    {
        return;
    }

    public com.yunke.common.net.request.ProfileIdBody profileId(int p1)
    {
        this.profileId = p1;
        return this;
    }
}
