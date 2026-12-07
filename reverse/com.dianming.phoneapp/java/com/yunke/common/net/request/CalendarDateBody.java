package com.yunke.common.net.request;
public class CalendarDateBody implements com.yunke.common.net.request.Body {
    private String endDate;
    private String startDate;

    public CalendarDateBody()
    {
        return;
    }

    public com.yunke.common.net.request.CalendarDateBody endDate(String p1)
    {
        this.endDate = p1;
        return this;
    }

    public com.yunke.common.net.request.CalendarDateBody startDate(String p1)
    {
        this.startDate = p1;
        return this;
    }
}
