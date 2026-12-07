package com.yunke.common.net.request.poster;
public class PosterUpdateNameBody implements com.yunke.common.net.request.Body {
    private String id;
    private String name;

    public PosterUpdateNameBody()
    {
        return;
    }

    public com.yunke.common.net.request.poster.PosterUpdateNameBody setId(String p1)
    {
        this.id = p1;
        return this;
    }

    public com.yunke.common.net.request.poster.PosterUpdateNameBody setName(String p1)
    {
        this.name = p1;
        return this;
    }
}
