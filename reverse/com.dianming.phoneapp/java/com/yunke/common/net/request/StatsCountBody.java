package com.yunke.common.net.request;
public class StatsCountBody implements com.yunke.common.net.request.Body {
    private int count;
    private String type;

    public StatsCountBody()
    {
        return;
    }

    public com.yunke.common.net.request.StatsCountBody setCount(int p1)
    {
        this.count = p1;
        return this;
    }

    public com.yunke.common.net.request.StatsCountBody setType(int p1)
    {
        this.type = String.valueOf(p1);
        return this;
    }
}
