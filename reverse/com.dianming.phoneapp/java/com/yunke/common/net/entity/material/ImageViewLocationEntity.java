package com.yunke.common.net.entity.material;
public class ImageViewLocationEntity implements x2.b {
    private int height;
    private String url;
    private int width;
    private int x;
    private int y;

    public ImageViewLocationEntity()
    {
        return;
    }

    public int getHeight()
    {
        return this.height;
    }

    public String getUrl()
    {
        return this.url;
    }

    public int getWidth()
    {
        return this.width;
    }

    public int getX()
    {
        return this.x;
    }

    public int getY()
    {
        return this.y;
    }

    public com.yunke.common.net.entity.material.ImageViewLocationEntity height(int p1)
    {
        this.height = p1;
        return this;
    }

    public void setHeight(int p1)
    {
        this.height = p1;
        return;
    }

    public void setUrl(String p1)
    {
        this.url = p1;
        return;
    }

    public void setWidth(int p1)
    {
        this.width = p1;
        return;
    }

    public void setX(int p1)
    {
        this.x = p1;
        return;
    }

    public void setY(int p1)
    {
        this.y = p1;
        return;
    }

    public com.yunke.common.net.entity.material.ImageViewLocationEntity url(String p1)
    {
        this.url = p1;
        return this;
    }

    public com.yunke.common.net.entity.material.ImageViewLocationEntity width(int p1)
    {
        this.width = p1;
        return this;
    }

    public com.yunke.common.net.entity.material.ImageViewLocationEntity x(int p1)
    {
        this.x = p1;
        return this;
    }

    public com.yunke.common.net.entity.material.ImageViewLocationEntity y(int p1)
    {
        this.y = p1;
        return this;
    }
}
