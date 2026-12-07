package com.yunke.common.net.request.contacts;
public class GetContactsBody implements com.yunke.common.net.request.Body {
    private String pageIndex;
    private String pageSize;

    public GetContactsBody()
    {
        return;
    }

    public com.yunke.common.net.request.contacts.GetContactsBody pageIndex(String p1)
    {
        this.pageIndex = p1;
        return this;
    }

    public com.yunke.common.net.request.contacts.GetContactsBody pageSize(String p1)
    {
        this.pageSize = p1;
        return this;
    }
}
