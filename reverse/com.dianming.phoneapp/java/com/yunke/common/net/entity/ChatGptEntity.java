package com.yunke.common.net.entity;
public class ChatGptEntity implements x2.b {
    private int code;
    private String data;
    private String msg;

    public ChatGptEntity()
    {
        return;
    }

    public int getCode()
    {
        return this.code;
    }

    public String getData()
    {
        return this.data;
    }

    public String getMsg()
    {
        return this.msg;
    }

    public void setCode(int p1)
    {
        this.code = p1;
        return;
    }

    public void setData(String p1)
    {
        this.data = p1;
        return;
    }

    public void setMsg(String p1)
    {
        this.msg = p1;
        return;
    }
}
