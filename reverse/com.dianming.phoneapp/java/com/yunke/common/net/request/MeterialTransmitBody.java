package com.yunke.common.net.request;
public class MeterialTransmitBody implements com.yunke.common.net.request.Body {
    private Integer id;
    private int spaceType;
    private String transmitContent;

    public MeterialTransmitBody()
    {
        return;
    }

    public Integer getId()
    {
        return this.id;
    }

    public int getSpaceType()
    {
        return this.spaceType;
    }

    public String getTransmitContent()
    {
        return this.transmitContent;
    }

    public com.yunke.common.net.request.MeterialTransmitBody id(Integer p1)
    {
        this.id = p1;
        return this;
    }

    public com.yunke.common.net.request.MeterialTransmitBody spaceType(int p1)
    {
        this.spaceType = p1;
        return this;
    }

    public com.yunke.common.net.request.MeterialTransmitBody transmitContent(String p1)
    {
        this.transmitContent = p1;
        return this;
    }
}
