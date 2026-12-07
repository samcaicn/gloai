package com.yunke.lib_http.http;
public final class ApiPathResponseBody extends okhttp3.ResponseBody {
    private final String apiPath;
    private final okhttp3.ResponseBody delegate;

    public ApiPathResponseBody(okhttp3.ResponseBody p1, String p2)
    {
        p1.getClass();
        p2.getClass();
        this.delegate = p1;
        this.apiPath = p2;
        return;
    }

    public void close()
    {
        this.delegate.close();
        return;
    }

    public long contentLength()
    {
        return this.delegate.contentLength();
    }

    public okhttp3.MediaType contentType()
    {
        return this.delegate.contentType();
    }

    public final String getApiPath()
    {
        return this.apiPath;
    }

    public okio.BufferedSource source()
    {
        return this.delegate.source();
    }
}
