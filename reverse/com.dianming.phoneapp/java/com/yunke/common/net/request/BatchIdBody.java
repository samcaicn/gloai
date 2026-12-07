package com.yunke.common.net.request;
public class BatchIdBody implements com.yunke.common.net.request.Body {
    private String batchId;

    public BatchIdBody()
    {
        return;
    }

    public com.yunke.common.net.request.BatchIdBody batchId(String p1)
    {
        this.batchId = p1;
        return this;
    }
}
