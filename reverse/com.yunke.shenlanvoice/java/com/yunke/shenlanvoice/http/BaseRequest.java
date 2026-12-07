package com.yunke.shenlanvoice.http;
public abstract class BaseRequest {
    protected boolean addHeader;
    protected android.content.Context context;
    protected String fileName;
    protected java.util.Map fileParams;
    protected boolean isDeleteOld;
    protected boolean isLoading;
    protected boolean isRange;
    protected String loadingTitle;
    protected String params;
    protected java.util.Map params1;
    protected int retry;
    protected int timeOut;
    protected String url;
    protected int what;

    public BaseRequest()
    {
        this.addHeader = 1;
        this.isLoading = 0;
        this.timeOut = 30000;
        this.retry = 0;
        this.what = 0;
        this.fileName = String.valueOf(System.currentTimeMillis());
        this.isRange = 1;
        this.isDeleteOld = 0;
        return;
    }

    public com.yunke.shenlanvoice.http.BaseRequest fileName(String p1)
    {
        this.fileName = p1;
        return this;
    }

    public com.yunke.shenlanvoice.http.BaseRequest isDeleteOld(boolean p1)
    {
        this.isDeleteOld = this.isRange;
        return this;
    }

    public com.yunke.shenlanvoice.http.BaseRequest isRange(boolean p1)
    {
        this.isRange = p1;
        return this;
    }

    public com.yunke.shenlanvoice.http.BaseRequest loading(boolean p1)
    {
        this.isLoading = p1;
        return this;
    }

    public com.yunke.shenlanvoice.http.BaseRequest loadingTitle(String p1)
    {
        this.loadingTitle = p1;
        return this;
    }

    public com.yunke.shenlanvoice.http.BaseRequest retry(int p1)
    {
        this.retry = p1;
        return this;
    }

    public com.yunke.shenlanvoice.http.BaseRequest timeOut(int p1)
    {
        this.timeOut = p1;
        return this;
    }

    public com.yunke.shenlanvoice.http.BaseRequest what(int p1)
    {
        this.what = p1;
        return this;
    }
}
