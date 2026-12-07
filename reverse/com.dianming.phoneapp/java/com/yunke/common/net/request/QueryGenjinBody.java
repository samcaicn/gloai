package com.yunke.common.net.request;
public class QueryGenjinBody implements com.yunke.common.net.request.Body {
    private String customerAlie;
    private String customerId;
    private String saleAlie;

    public QueryGenjinBody()
    {
        return;
    }

    public com.yunke.common.net.request.QueryGenjinBody customerAlie(String p1)
    {
        this.customerAlie = p1;
        return this;
    }

    public com.yunke.common.net.request.QueryGenjinBody customerId(String p1)
    {
        this.customerId = p1;
        return this;
    }

    public String getCustomerAlie()
    {
        return this.customerAlie;
    }

    public String getCustomerId()
    {
        return this.customerId;
    }

    public String getSaleAlie()
    {
        return this.saleAlie;
    }

    public com.yunke.common.net.request.QueryGenjinBody saleAlie(String p1)
    {
        this.saleAlie = p1;
        return this;
    }

    public void setCustomerAlie(String p1)
    {
        this.customerAlie = p1;
        return;
    }

    public void setCustomerId(String p1)
    {
        this.customerId = p1;
        return;
    }

    public void setSaleAlie(String p1)
    {
        this.saleAlie = p1;
        return;
    }
}
