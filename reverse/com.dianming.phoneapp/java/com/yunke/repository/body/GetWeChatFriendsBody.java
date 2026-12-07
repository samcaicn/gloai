package com.yunke.repository.body;
public final class GetWeChatFriendsBody {
    private Integer pageNum;
    private Integer pageSize;
    private Long startTime;

    public GetWeChatFriendsBody()
    {
        return;
    }

    public final Integer getPageNum()
    {
        return this.pageNum;
    }

    public final Integer getPageSize()
    {
        return this.pageSize;
    }

    public final Long getStartTime()
    {
        return this.startTime;
    }

    public final void setPageNum(Integer p1)
    {
        this.pageNum = p1;
        return;
    }

    public final void setPageSize(Integer p1)
    {
        this.pageSize = p1;
        return;
    }

    public final void setStartTime(Long p1)
    {
        this.startTime = p1;
        return;
    }
}
