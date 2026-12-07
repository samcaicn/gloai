package com.yunke.common.net.request;
public class DeletePhoneBody implements com.yunke.common.net.request.Body {
    private java.util.List ids;

    public DeletePhoneBody()
    {
        return;
    }

    public java.util.List getIds()
    {
        return this.ids;
    }

    public com.yunke.common.net.request.DeletePhoneBody setIds(java.util.List p1)
    {
        this.ids = p1;
        return this;
    }
}
