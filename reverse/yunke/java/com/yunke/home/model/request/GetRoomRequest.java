package com.yunke.home.model.request;
public final class GetRoomRequest {
    private final boolean isPage;
    private final int pageNum;
    private final int pageSize;

    public GetRoomRequest(int p1, int p2, boolean p3)
    {
        this.pageNum = p1;
        this.pageSize = p2;
        this.isPage = p3;
        return;
    }

    public final int getPageNum()
    {
        return this.pageNum;
    }

    public final int getPageSize()
    {
        return this.pageSize;
    }

    public final boolean isPage()
    {
        return this.isPage;
    }
}
