package com.yunke.common.net.request;
public class JiKeInfoBody implements com.yunke.common.net.request.Body {
    private String customerId;
    private String followAdminId;

    public JiKeInfoBody()
    {
        return;
    }

    public String getCustomerId()
    {
        return this.customerId;
    }

    public String getFollowAdminId()
    {
        return this.followAdminId;
    }

    public com.yunke.common.net.request.JiKeInfoBody setCustomerId(String p1)
    {
        this.customerId = p1;
        return this;
    }

    public com.yunke.common.net.request.JiKeInfoBody setFollowAdminId(String p1)
    {
        this.followAdminId = p1;
        return this;
    }
}
