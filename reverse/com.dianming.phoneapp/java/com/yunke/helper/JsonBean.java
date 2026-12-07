package com.yunke.helper;
public class JsonBean implements w.a, x2.b {
    private java.util.List city;
    private String name;

    public JsonBean()
    {
        return;
    }

    public java.util.List getCityList()
    {
        return this.city;
    }

    public String getName()
    {
        return this.name;
    }

    public String getPickerViewText()
    {
        return this.name;
    }

    public void setCityList(java.util.List p1)
    {
        this.city = p1;
        return;
    }

    public void setName(String p1)
    {
        this.name = p1;
        return;
    }
}
