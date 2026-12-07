package com.yunke.entity;
public class YunkeQxxPageListEntity implements x2.b {
    private java.util.ArrayList pageList;
    private int pages;
    private int total;
    private com.yunke.common.net.entity.TeamUserInfoCount userInfoCount;

    public YunkeQxxPageListEntity()
    {
        return;
    }

    public java.util.ArrayList getPageList()
    {
        return this.pageList;
    }

    public int getPages()
    {
        return this.pages;
    }

    public int getTotal()
    {
        return this.total;
    }

    public com.yunke.common.net.entity.TeamUserInfoCount getUserInfoCount()
    {
        return this.userInfoCount;
    }

    public void setPageList(java.util.ArrayList p1)
    {
        this.pageList = p1;
        return;
    }

    public void setPages(int p1)
    {
        this.pages = p1;
        return;
    }

    public void setTotal(int p1)
    {
        this.total = p1;
        return;
    }

    public void setUserInfoCount(com.yunke.common.net.entity.TeamUserInfoCount p1)
    {
        this.userInfoCount = p1;
        return;
    }
}
