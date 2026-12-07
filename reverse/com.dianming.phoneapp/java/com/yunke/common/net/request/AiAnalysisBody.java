package com.yunke.common.net.request;
public class AiAnalysisBody implements com.yunke.common.net.request.Body {
    private String cusWxId;
    private int pageNum;
    private int pageSize;

    public AiAnalysisBody()
    {
        return;
    }

    public com.yunke.common.net.request.AiAnalysisBody cusWxId(String p1)
    {
        this.cusWxId = p1;
        return this;
    }

    public com.yunke.common.net.request.AiAnalysisBody pageNum(int p1)
    {
        this.pageNum = p1;
        return this;
    }

    public com.yunke.common.net.request.AiAnalysisBody pageSize(int p1)
    {
        this.pageSize = p1;
        return this;
    }
}
