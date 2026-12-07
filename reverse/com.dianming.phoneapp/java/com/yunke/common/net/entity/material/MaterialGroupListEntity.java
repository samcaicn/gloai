package com.yunke.common.net.entity.material;
public class MaterialGroupListEntity implements x2.b {
    private java.util.ArrayList data;
    private int pageCount;
    private int pageIndex;
    private int pageSize;
    private int total;

    public MaterialGroupListEntity()
    {
        return;
    }

    public java.util.ArrayList getDataList()
    {
        return this.data;
    }

    public int getPageCount()
    {
        return this.pageCount;
    }

    public int getPageIndex()
    {
        return this.pageIndex;
    }

    public int getPageSize()
    {
        return this.pageSize;
    }

    public int getTotalt()
    {
        return this.total;
    }
}
