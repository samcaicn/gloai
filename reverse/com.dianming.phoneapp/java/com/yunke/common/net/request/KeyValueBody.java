package com.yunke.common.net.request;
public class KeyValueBody implements com.yunke.common.net.request.Body {
    private String key;
    private String value;

    public KeyValueBody()
    {
        return;
    }

    public com.yunke.common.net.request.KeyValueBody setKey(String p1)
    {
        this.key = p1;
        return this;
    }

    public com.yunke.common.net.request.KeyValueBody setValue(String p1)
    {
        this.value = p1;
        return this;
    }
}
