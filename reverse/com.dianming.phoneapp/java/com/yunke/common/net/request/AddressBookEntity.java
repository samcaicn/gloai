package com.yunke.common.net.request;
public class AddressBookEntity implements x2.b {
    private String createTime;
    private boolean flag;
    private String id;
    private int pageNum;
    private int pageSize;
    private String phone;
    private int start;
    private String updateTime;

    public AddressBookEntity()
    {
        return;
    }

    public String getCreateTime()
    {
        return this.createTime;
    }

    public String getId()
    {
        return this.id;
    }

    public int getPageNum()
    {
        return this.pageNum;
    }

    public int getPageSize()
    {
        return this.pageSize;
    }

    public String getPhone()
    {
        return this.phone;
    }

    public int getStart()
    {
        return this.start;
    }

    public String getUpdateTime()
    {
        return this.updateTime;
    }

    public boolean isFlag()
    {
        return this.flag;
    }

    public void setCreateTime(String p1)
    {
        this.createTime = p1;
        return;
    }

    public void setFlag(boolean p1)
    {
        this.flag = p1;
        return;
    }

    public void setId(String p1)
    {
        this.id = p1;
        return;
    }

    public void setPageNum(int p1)
    {
        this.pageNum = p1;
        return;
    }

    public void setPageSize(int p1)
    {
        this.pageSize = p1;
        return;
    }

    public void setPhone(String p1)
    {
        this.phone = p1;
        return;
    }

    public void setStart(int p1)
    {
        this.start = p1;
        return;
    }

    public void setUpdateTime(String p1)
    {
        this.updateTime = p1;
        return;
    }
}
