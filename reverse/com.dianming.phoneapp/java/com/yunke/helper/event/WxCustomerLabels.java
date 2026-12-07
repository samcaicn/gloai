package com.yunke.helper.event;
public class WxCustomerLabels {
    private String customerId;
    private java.util.List cutomerTags;

    public WxCustomerLabels()
    {
        return;
    }

    public String getCustomerId()
    {
        return this.customerId;
    }

    public java.util.List getCutomerTags()
    {
        return this.cutomerTags;
    }

    public void setCustomerId(String p1)
    {
        this.customerId = p1;
        return;
    }

    public void setCutomerTags(java.util.List p1)
    {
        this.cutomerTags = p1;
        return;
    }
}
