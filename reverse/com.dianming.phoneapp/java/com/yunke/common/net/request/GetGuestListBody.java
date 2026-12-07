package com.yunke.common.net.request;
public class GetGuestListBody implements com.yunke.common.net.request.Body {
    private int pageNumber;
    private String userId;

    public GetGuestListBody()
    {
        return;
    }

    public int getPageNumber()
    {
        return this.pageNumber;
    }

    public String getUserId()
    {
        return this.userId;
    }

    public com.yunke.common.net.request.GetGuestListBody setPageNumber()
    {
        this.pageNumber = (this.pageNumber + 1);
        return this;
    }

    public com.yunke.common.net.request.GetGuestListBody setUserId(String p1)
    {
        this.userId = p1;
        return this;
    }
}
