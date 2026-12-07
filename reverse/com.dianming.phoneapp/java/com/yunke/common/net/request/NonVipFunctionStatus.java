package com.yunke.common.net.request;
public class NonVipFunctionStatus implements com.yunke.common.net.request.Body {
    private String forward;
    private int function;
    private int num;
    private String query;
    private String time;
    private String use;

    public NonVipFunctionStatus()
    {
        return;
    }

    public com.yunke.common.net.request.NonVipFunctionStatus setForward(String p1)
    {
        this.forward = p1;
        return this;
    }

    public com.yunke.common.net.request.NonVipFunctionStatus setFunction(int p1)
    {
        this.function = p1;
        return this;
    }

    public com.yunke.common.net.request.NonVipFunctionStatus setNum(int p1)
    {
        this.num = p1;
        return this;
    }

    public com.yunke.common.net.request.NonVipFunctionStatus setQuery(String p1)
    {
        this.query = p1;
        return this;
    }

    public com.yunke.common.net.request.NonVipFunctionStatus setTime(String p1)
    {
        this.time = p1;
        return this;
    }

    public com.yunke.common.net.request.NonVipFunctionStatus setUse(String p1)
    {
        this.use = p1;
        return this;
    }
}
