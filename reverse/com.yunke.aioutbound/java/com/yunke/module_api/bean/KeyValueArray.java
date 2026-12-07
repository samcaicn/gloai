package com.yunke.module_api.bean;
public final class KeyValueArray extends com.yunke.module_api.bean.BaseKeyValue {
    private final java.util.List value;

    public KeyValueArray(String p1, java.util.List p2)
    {
        p1.getClass();
        p2.getClass();
        super(p1);
        super.value = p2;
        return;
    }

    public final java.util.List getValue()
    {
        return this.value;
    }
}
