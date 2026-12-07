package com.yunke.common.net.request.probe;
public class ReadInfoBody implements com.yunke.common.net.request.Body {
    private String acticleId;
    private int pageNum;
    private int pageSize;

    public ReadInfoBody()
    {
        return;
    }

    public com.yunke.common.net.request.probe.ReadInfoBody setActicleId(String p1)
    {
        this.acticleId = p1;
        return this;
    }

    public com.yunke.common.net.request.probe.ReadInfoBody setPageNum(int p1)
    {
        this.pageNum = p1;
        return this;
    }

    public com.yunke.common.net.request.probe.ReadInfoBody setPageSize(int p1)
    {
        this.pageSize = p1;
        return this;
    }
}
