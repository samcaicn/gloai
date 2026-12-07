package com.yunke.common.net.request;
public class ContactLabelBody implements com.yunke.common.net.request.Body {
    private java.util.List customerLabels;
    private String id;
    private String source;

    public ContactLabelBody()
    {
        return;
    }

    public com.yunke.common.net.request.ContactLabelBody setCustomerLabels(java.util.List p1)
    {
        this.customerLabels = p1;
        return this;
    }

    public com.yunke.common.net.request.ContactLabelBody setId(String p1)
    {
        this.id = p1;
        return this;
    }

    public com.yunke.common.net.request.ContactLabelBody setSource(String p1)
    {
        this.source = p1;
        return this;
    }
}
