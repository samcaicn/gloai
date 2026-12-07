package com.yunke.entity;
public class YunkeVerifySnsEntity implements com.yunke.entity.YunkeEntity {
    private String code;
    private java.util.List data;
    private String message;

    public YunkeVerifySnsEntity()
    {
        return;
    }

    public String getCode()
    {
        return this.code;
    }

    public java.util.List getData()
    {
        return this.data;
    }

    public String getMessage()
    {
        return this.message;
    }

    public void setCode(String p1)
    {
        this.code = p1;
        return;
    }

    public void setData(java.util.List p1)
    {
        this.data = p1;
        return;
    }

    public void setMessage(String p1)
    {
        this.message = p1;
        return;
    }
}
