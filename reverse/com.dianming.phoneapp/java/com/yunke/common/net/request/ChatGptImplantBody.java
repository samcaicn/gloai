package com.yunke.common.net.request;
public class ChatGptImplantBody implements com.yunke.common.net.request.Body, java.io.Serializable {
    private String filename;
    private String material;

    public ChatGptImplantBody()
    {
        return;
    }

    public String getFilename()
    {
        return this.filename;
    }

    public String getMaterial()
    {
        return this.material;
    }

    public com.yunke.common.net.request.ChatGptImplantBody setFilename(String p1)
    {
        this.filename = p1;
        return this;
    }

    public com.yunke.common.net.request.ChatGptImplantBody setMaterial(String p1)
    {
        this.material = p1;
        return this;
    }
}
