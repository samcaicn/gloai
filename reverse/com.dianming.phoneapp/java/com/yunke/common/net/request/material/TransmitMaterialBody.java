package com.yunke.common.net.request.material;
public class TransmitMaterialBody implements com.yunke.common.net.request.Body {
    private String id;
    private int spaceType;
    private String transmitContent;
    private String transmitWxId;

    public TransmitMaterialBody()
    {
        return;
    }

    public String getId()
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

    public String getTransmitWxId()
    {
        return this.transmitWxId;
    }

    public com.yunke.common.net.request.material.TransmitMaterialBody id(String p1)
    {
        this.id = p1;
        return this;
    }

    public void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public void setSpaceType(int p1)
    {
        this.spaceType = p1;
        return;
    }

    public void setTransmitContent(String p1)
    {
        this.transmitContent = p1;
        return;
    }

    public void setTransmitWxId(String p1)
    {
        this.transmitWxId = p1;
        return;
    }

    public com.yunke.common.net.request.material.TransmitMaterialBody spaceType(int p1)
    {
        this.spaceType = p1;
        return this;
    }

    public com.yunke.common.net.request.material.TransmitMaterialBody transmitContent(String p1)
    {
        this.transmitContent = p1;
        return this;
    }

    public com.yunke.common.net.request.material.TransmitMaterialBody transmitWxId(String p1)
    {
        this.transmitWxId = p1;
        return this;
    }
}
