package com.yunke.common.net.request.material;
public class NameBody implements com.yunke.common.net.request.Body {
    private String name;

    public NameBody()
    {
        return;
    }

    public com.yunke.common.net.request.material.NameBody setName(String p1)
    {
        this.name = p1;
        return this;
    }
}
