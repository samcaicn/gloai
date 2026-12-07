package com.yunke.common.net.request;
public class TypeBody implements com.yunke.common.net.request.Body {
    private String type;

    public TypeBody()
    {
        return;
    }

    public com.yunke.common.net.request.TypeBody setType(int p1)
    {
        this.type = String.valueOf(p1);
        return this;
    }
}
