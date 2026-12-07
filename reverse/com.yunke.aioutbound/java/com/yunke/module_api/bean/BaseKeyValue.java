package com.yunke.module_api.bean;
public class BaseKeyValue {
    private final String key;

    public BaseKeyValue(String p1)
    {
        p1.getClass();
        this.key = p1;
        return;
    }

    public final String getKey()
    {
        return this.key;
    }
}
