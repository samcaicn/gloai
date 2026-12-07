package com.yunke.common.net.request;
public class EditSaleProgressBody implements com.yunke.common.net.request.Body {
    private String customerId;
    private String progresses;

    public EditSaleProgressBody()
    {
        return;
    }

    public com.yunke.common.net.request.EditSaleProgressBody customerId(String p1)
    {
        this.customerId = p1;
        return this;
    }

    public com.yunke.common.net.request.EditSaleProgressBody progresses(String p1)
    {
        this.progresses = p1;
        return this;
    }
}
