package com.yunke.module_api.bean;
public final class KeyValue extends com.yunke.module_api.bean.BaseKeyValue {
    private final String value;

    public KeyValue(String p1, String p2)
    {
        p1.getClass();
        p2.getClass();
        super(p1);
        super.value = p2;
        return;
    }

    public final String getValue()
    {
        return this.value;
    }
}
