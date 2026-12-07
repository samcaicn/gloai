package com.yunke.whats4b.net.request;
public class SimpleCustomerInfoBody implements com.yunke.whats4b.net.request.Body {
    String cellPhone;
    String companyCode;

    public SimpleCustomerInfoBody()
    {
        return;
    }

    public com.yunke.whats4b.net.request.SimpleCustomerInfoBody cellPhone(String p1)
    {
        this.cellPhone = p1;
        return this;
    }

    public com.yunke.whats4b.net.request.SimpleCustomerInfoBody companyCode(String p1)
    {
        this.companyCode = p1;
        return this;
    }
}
