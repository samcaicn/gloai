package com.yunke.common.net.request;
public class MaterialListBody implements com.yunke.common.net.request.Body {
    private String groupId;
    private String name;
    private int pageNum;
    private int pageSize;
    private Integer type;

    public MaterialListBody()
    {
        return;
    }

    public String getGroupId()
    {
        return this.groupId;
    }

    public String getName()
    {
        return this.name;
    }

    public int getPageNum()
    {
        return this.pageNum;
    }

    public int getPageSize()
    {
        return this.pageSize;
    }

    public Integer getType()
    {
        return this.type;
    }

    public com.yunke.common.net.request.MaterialListBody setGroupId(String p1)
    {
        this.groupId = p1;
        return this;
    }

    public com.yunke.common.net.request.MaterialListBody setName(String p1)
    {
        this.name = p1;
        return this;
    }

    public com.yunke.common.net.request.MaterialListBody setPageNum(int p1)
    {
        this.pageNum = p1;
        return this;
    }

    public com.yunke.common.net.request.MaterialListBody setPageSize(int p1)
    {
        this.pageSize = p1;
        return this;
    }

    public void setType(Integer p1)
    {
        this.type = p1;
        return;
    }
}
