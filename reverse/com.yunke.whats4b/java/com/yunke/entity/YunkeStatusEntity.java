package com.yunke.entity;
public class YunkeStatusEntity implements com.yunke.entity.YunkeEntity {
    private String code;
    private String message;

    public YunkeStatusEntity()
    {
        return;
    }

    public String getCode()
    {
        return this.code;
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

    public void setMessage(String p1)
    {
        this.message = p1;
        return;
    }
}
