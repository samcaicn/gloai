package com.yunke.common.net.request;
public class MaterialLabelUpdateBody implements com.yunke.common.net.request.Body {
    private String departments;
    private String id;
    private String name;
    private String source;

    public MaterialLabelUpdateBody()
    {
        return;
    }

    public com.yunke.common.net.request.MaterialLabelUpdateBody departments(String p1)
    {
        this.departments = p1;
        return this;
    }

    public com.yunke.common.net.request.MaterialLabelUpdateBody id(String p1)
    {
        this.id = p1;
        return this;
    }

    public com.yunke.common.net.request.MaterialLabelUpdateBody name(String p1)
    {
        this.name = p1;
        return this;
    }

    public com.yunke.common.net.request.MaterialLabelUpdateBody source(String p1)
    {
        this.source = p1;
        return this;
    }
}
