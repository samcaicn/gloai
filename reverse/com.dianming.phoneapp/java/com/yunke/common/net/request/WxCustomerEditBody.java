package com.yunke.common.net.request;
public class WxCustomerEditBody implements com.yunke.common.net.request.Body {
    private java.util.List customFieldValues;
    private final String from;
    private java.util.Map info;

    public WxCustomerEditBody()
    {
        this.from = "0";
        return;
    }

    public com.yunke.common.net.request.WxCustomerEditBody customFieldValues(java.util.List p1)
    {
        this.customFieldValues = p1;
        return this;
    }

    public com.yunke.common.net.request.WxCustomerEditBody info(java.util.Map p1)
    {
        this.info = p1;
        return this;
    }
}
