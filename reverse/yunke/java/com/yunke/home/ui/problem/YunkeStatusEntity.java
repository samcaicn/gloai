package com.yunke.home.ui.problem;
public class YunkeStatusEntity implements java.io.Serializable {
    private String code;
    private String message;
    private String msg;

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

    public String getMsg()
    {
        return this.msg;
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

    public void setMsg(String p1)
    {
        this.msg = p1;
        return;
    }
}
