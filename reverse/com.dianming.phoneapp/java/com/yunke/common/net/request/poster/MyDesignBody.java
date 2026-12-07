package com.yunke.common.net.request.poster;
public final class MyDesignBody implements com.yunke.common.net.request.Body {
    private String groupId;
    private String name;
    private String pageNum;
    private String pageSize;

    public MyDesignBody()
    {
        return;
    }

    public final String getGroupId()
    {
        return this.groupId;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getPageNum()
    {
        return this.pageNum;
    }

    public final String getPageSize()
    {
        return this.pageSize;
    }

    public final com.yunke.common.net.request.poster.MyDesignBody groupId(String p1)
    {
        this.groupId = p1;
        return this;
    }

    public final com.yunke.common.net.request.poster.MyDesignBody name(String p1)
    {
        this.name = p1;
        return this;
    }

    public final com.yunke.common.net.request.poster.MyDesignBody pageNum(String p1)
    {
        this.pageNum = p1;
        return this;
    }

    public final com.yunke.common.net.request.poster.MyDesignBody pageSize(String p1)
    {
        this.pageSize = p1;
        return this;
    }

    public final void setGroupId(String p1)
    {
        this.groupId = p1;
        return;
    }

    public final void setName(String p1)
    {
        this.name = p1;
        return;
    }

    public final void setPageNum(String p1)
    {
        this.pageNum = p1;
        return;
    }

    public final void setPageSize(String p1)
    {
        this.pageSize = p1;
        return;
    }
}
