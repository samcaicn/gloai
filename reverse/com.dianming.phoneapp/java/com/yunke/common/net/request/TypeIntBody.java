package com.yunke.common.net.request;
public class TypeIntBody implements com.yunke.common.net.request.Body {
    private int type;

    public TypeIntBody()
    {
        return;
    }

    public com.yunke.common.net.request.TypeIntBody setType(int p1)
    {
        this.type = p1;
        return this;
    }
}
