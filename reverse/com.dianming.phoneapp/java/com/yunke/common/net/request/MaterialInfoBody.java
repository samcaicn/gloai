package com.yunke.common.net.request;
public class MaterialInfoBody implements com.yunke.common.net.request.Body {
    private int id;

    public MaterialInfoBody()
    {
        return;
    }

    public com.yunke.common.net.request.MaterialInfoBody setId(int p1)
    {
        this.id = p1;
        return this;
    }
}
