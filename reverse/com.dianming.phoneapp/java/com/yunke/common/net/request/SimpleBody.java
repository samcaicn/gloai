package com.yunke.common.net.request;
public class SimpleBody implements com.yunke.common.net.request.Body {
    private String id;

    public SimpleBody()
    {
        return;
    }

    public com.yunke.common.net.request.SimpleBody id(String p1)
    {
        this.id = p1;
        return this;
    }
}
