package com.yunke.common.net.request;
public class MaterialGroupIdBody implements com.yunke.common.net.request.Body {
    private String id;
    private String name;

    public MaterialGroupIdBody()
    {
        return;
    }

    public String getId()
    {
        return this.id;
    }

    public String getName()
    {
        return this.name;
    }

    public com.yunke.common.net.request.MaterialGroupIdBody setId(String p1)
    {
        this.id = p1;
        return this;
    }

    public com.yunke.common.net.request.MaterialGroupIdBody setName(String p1)
    {
        this.name = p1;
        return this;
    }
}
