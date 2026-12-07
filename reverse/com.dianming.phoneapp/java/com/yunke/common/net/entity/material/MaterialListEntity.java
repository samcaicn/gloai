package com.yunke.common.net.entity.material;
public class MaterialListEntity implements x2.b {
    private java.util.ArrayList list;
    private int pageCount;
    private int pageIndex;
    private int pageSize;
    private int totalCount;

    public MaterialListEntity()
    {
        return;
    }

    public java.util.ArrayList getDataDataList()
    {
        return this.list;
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

    public int getTotalCount()
    {
        return this.totalCount;
    }
}
