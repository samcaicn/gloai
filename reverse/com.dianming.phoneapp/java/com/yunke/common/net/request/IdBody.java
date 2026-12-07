package com.yunke.common.net.request;
public class IdBody implements com.yunke.common.net.request.Body {
    private String id;

    public IdBody()
    {
        return;
    }

    public String getId()
    {
        return this.id;
    }

    public com.yunke.common.net.request.IdBody id(String p1)
    {
        this.id = p1;
        return this;
    }
}
