package com.yunke.common.net.request;
public class StatusTypeBody implements com.yunke.common.net.request.Body {
    private String date;
    private java.util.List types;

    public StatusTypeBody()
    {
        return;
    }

    public String getDate()
    {
        return this.date;
    }

    public java.util.List getTypes()
    {
        return this.types;
    }

    public void setDate(String p1)
    {
        this.date = p1;
        return;
    }

    public void setTypes(java.util.List p1)
    {
        this.types = p1;
        return;
    }
}
