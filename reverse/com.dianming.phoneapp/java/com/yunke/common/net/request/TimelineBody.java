package com.yunke.common.net.request;
public class TimelineBody implements com.yunke.common.net.request.Body {
    private String cusId;

    public TimelineBody()
    {
        return;
    }

    public com.yunke.common.net.request.TimelineBody cusId(String p1)
    {
        this.cusId = p1;
        return this;
    }
}
