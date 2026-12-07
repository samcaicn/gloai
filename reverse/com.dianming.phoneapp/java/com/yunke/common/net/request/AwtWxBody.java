package com.yunke.common.net.request;
public class AwtWxBody implements com.yunke.common.net.request.Body {
    private String alias;
    private String cellPhone;
    private String matchCustomerPhone;
    private String statusFlag;
    private String type;
    private String userAlias;

    public AwtWxBody()
    {
        return;
    }

    public com.yunke.common.net.request.AwtWxBody alias(String p1)
    {
        this.alias = p1;
        return this;
    }

    public com.yunke.common.net.request.AwtWxBody matchCustomerPhone(String p1)
    {
        this.matchCustomerPhone = p1;
        return this;
    }

    public com.yunke.common.net.request.AwtWxBody userAlias(String p1)
    {
        this.userAlias = p1;
        return this;
    }
}
