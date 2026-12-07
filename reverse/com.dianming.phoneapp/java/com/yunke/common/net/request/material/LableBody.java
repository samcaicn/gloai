package com.yunke.common.net.request.material;
public class LableBody implements com.yunke.common.net.request.Body {
    private String content;
    private int type;

    public LableBody()
    {
        return;
    }

    public com.yunke.common.net.request.material.LableBody content(String p1)
    {
        this.content = p1;
        return this;
    }

    public com.yunke.common.net.request.material.LableBody type(int p1)
    {
        this.type = p1;
        return this;
    }
}
