package com.yunke.common.net.request.poster;
public class PosterDetailsBody implements com.yunke.common.net.request.Body {
    private String id;

    public PosterDetailsBody()
    {
        return;
    }

    public com.yunke.common.net.request.poster.PosterDetailsBody setId(String p1)
    {
        this.id = p1;
        return this;
    }
}
