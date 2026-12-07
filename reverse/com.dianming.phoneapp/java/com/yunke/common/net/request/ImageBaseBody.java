package com.yunke.common.net.request;
public class ImageBaseBody implements com.yunke.common.net.request.Body {
    private String base64;

    public ImageBaseBody()
    {
        return;
    }

    public com.yunke.common.net.request.ImageBaseBody base64(String p1)
    {
        this.base64 = p1;
        return this;
    }

    public String getBase64()
    {
        return this.base64;
    }
}
