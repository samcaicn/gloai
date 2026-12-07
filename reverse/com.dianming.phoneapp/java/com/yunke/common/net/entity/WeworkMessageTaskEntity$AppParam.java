package com.yunke.common.net.entity;
public class WeworkMessageTaskEntity$AppParam implements x2.b {
    private String name;
    private String value;

    public WeworkMessageTaskEntity$AppParam()
    {
        return;
    }

    public java.util.List getListValue()
    {
        return ((java.util.List) new com.google.gson.Gson().fromJson(this.value, new com.yunke.common.net.entity.WeworkMessageTaskEntity$AppParam$1(this).getType()));
    }

    public String getName()
    {
        return this.name;
    }

    public String getValue()
    {
        return this.value;
    }

    public void setName(String p1)
    {
        this.name = p1;
        return;
    }
}
