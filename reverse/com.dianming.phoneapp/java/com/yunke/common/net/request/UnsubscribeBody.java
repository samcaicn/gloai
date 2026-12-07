package com.yunke.common.net.request;
public class UnsubscribeBody implements com.yunke.common.net.request.Body {
    private int channel;
    private String name;
    private String outReason;
    private String phone;

    public UnsubscribeBody()
    {
        return;
    }

    public com.yunke.common.net.request.UnsubscribeBody setChannel(int p1)
    {
        this.channel = p1;
        return this;
    }

    public com.yunke.common.net.request.UnsubscribeBody setName(String p1)
    {
        this.name = p1;
        return this;
    }

    public com.yunke.common.net.request.UnsubscribeBody setOutReason(String p1)
    {
        this.outReason = p1;
        return this;
    }

    public com.yunke.common.net.request.UnsubscribeBody setPhone(String p1)
    {
        this.phone = p1;
        return this;
    }
}
