package com.yunke.common.net.request;
public class RequestLastestTaskBody implements com.yunke.common.net.request.Body {
    private String taskTypeQ;

    public RequestLastestTaskBody()
    {
        return;
    }

    public com.yunke.common.net.request.RequestLastestTaskBody taskTypeQ(String p1)
    {
        this.taskTypeQ = p1;
        return this;
    }
}
