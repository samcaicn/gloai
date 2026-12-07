package com.yunke.common.net.request.poster;
public class PosterUpdateCardBody implements com.yunke.common.net.request.Body {
    private String id;
    private int isShowCard;

    public PosterUpdateCardBody()
    {
        return;
    }

    public com.yunke.common.net.request.poster.PosterUpdateCardBody setId(String p1)
    {
        this.id = p1;
        return this;
    }

    public com.yunke.common.net.request.poster.PosterUpdateCardBody setShowCard(int p1)
    {
        this.isShowCard = p1;
        return this;
    }
}
