package com.yunke.common.net.request;
public class MyAddressBookListBody implements com.yunke.common.net.request.Body {
    private String isAdd;
    private int pageNum;
    private int pageSize;

    public MyAddressBookListBody()
    {
        return;
    }

    public String getIsAdd()
    {
        return this.isAdd;
    }

    public int getPageNum()
    {
        return this.pageNum;
    }

    public com.yunke.common.net.request.MyAddressBookListBody setIsAdd(String p1)
    {
        this.isAdd = p1;
        return this;
    }

    public com.yunke.common.net.request.MyAddressBookListBody setPageNum(int p1)
    {
        this.pageNum = p1;
        return this;
    }

    public com.yunke.common.net.request.MyAddressBookListBody setPageSize(int p1)
    {
        this.pageSize = p1;
        return this;
    }
}
