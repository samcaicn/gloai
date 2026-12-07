package com.yunke.common.net.request;
public class BatchNonVipFunctionStatusBody implements com.yunke.common.net.request.Body {
    private String forward;
    private java.util.List functions;
    private String query;
    private String time;
    private String use;

    public BatchNonVipFunctionStatusBody()
    {
        return;
    }

    public com.yunke.common.net.request.BatchNonVipFunctionStatusBody setForward(String p1)
    {
        this.forward = p1;
        return this;
    }

    public com.yunke.common.net.request.BatchNonVipFunctionStatusBody setFunction(java.util.List p1)
    {
        this.functions = p1;
        return this;
    }

    public com.yunke.common.net.request.BatchNonVipFunctionStatusBody setQuery(String p1)
    {
        this.query = p1;
        return this;
    }

    public com.yunke.common.net.request.BatchNonVipFunctionStatusBody setTime(String p1)
    {
        this.time = p1;
        return this;
    }

    public com.yunke.common.net.request.BatchNonVipFunctionStatusBody setUse(String p1)
    {
        this.use = p1;
        return this;
    }
}
