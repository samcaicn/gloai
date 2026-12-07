package com.yunke.common.net.request;
public class QueryCompanyNameBody implements com.yunke.common.net.request.Body {
    private String keyword;
    private String security;

    public QueryCompanyNameBody()
    {
        return;
    }

    public String getKeyword()
    {
        return this.keyword;
    }

    public String getSecurity()
    {
        return this.security;
    }

    public com.yunke.common.net.request.QueryCompanyNameBody keyword(String p1)
    {
        this.keyword = p1;
        return this;
    }

    public com.yunke.common.net.request.QueryCompanyNameBody security(String p1)
    {
        this.security = p1;
        return this;
    }

    public void setKeyword(String p1)
    {
        this.keyword = p1;
        return;
    }

    public void setSecurity(String p1)
    {
        this.security = p1;
        return;
    }
}
