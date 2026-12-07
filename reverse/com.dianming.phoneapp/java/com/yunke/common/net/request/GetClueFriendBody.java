package com.yunke.common.net.request;
public class GetClueFriendBody implements com.yunke.common.net.request.Body, java.io.Serializable {
    private String attribute;
    private String city;
    private int pageNum;
    private int pageSize;
    private String product;
    private String province;

    public GetClueFriendBody()
    {
        this.pageSize = 200;
        return;
    }

    public com.yunke.common.net.request.GetClueFriendBody attribute(String p1)
    {
        this.attribute = p1;
        return this;
    }

    public com.yunke.common.net.request.GetClueFriendBody city(String p1)
    {
        this.city = p1;
        return this;
    }

    public String getAttribute()
    {
        return this.attribute;
    }

    public String getCity()
    {
        return this.city;
    }

    public int getPageNum()
    {
        return this.pageNum;
    }

    public int getPageSize()
    {
        return this.pageSize;
    }

    public String getProduct()
    {
        return this.product;
    }

    public String getProvince()
    {
        return this.province;
    }

    public com.yunke.common.net.request.GetClueFriendBody pageNum(int p1)
    {
        this.pageNum = p1;
        return this;
    }

    public com.yunke.common.net.request.GetClueFriendBody pageSize(int p1)
    {
        this.pageSize = p1;
        return this;
    }

    public com.yunke.common.net.request.GetClueFriendBody product(String p1)
    {
        this.product = p1;
        return this;
    }

    public com.yunke.common.net.request.GetClueFriendBody province(String p1)
    {
        this.province = p1;
        return this;
    }

    public void setAttribute(String p1)
    {
        this.attribute = p1;
        return;
    }

    public void setCity(String p1)
    {
        this.city = p1;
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

    public void setProduct(String p1)
    {
        this.product = p1;
        return;
    }

    public void setProvince(String p1)
    {
        this.province = p1;
        return;
    }
}
