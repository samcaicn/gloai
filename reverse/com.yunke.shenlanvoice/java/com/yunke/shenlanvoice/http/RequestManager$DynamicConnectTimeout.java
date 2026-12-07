package com.yunke.shenlanvoice.http;
 class RequestManager$DynamicConnectTimeout implements okhttp3.Interceptor {

    private RequestManager$DynamicConnectTimeout()
    {
        return;
    }

    synthetic RequestManager$DynamicConnectTimeout(com.yunke.shenlanvoice.http.RequestManager$1 p1)
    {
        return;
    }

    public okhttp3.Response intercept(okhttp3.Interceptor$Chain p4)
    {
        okhttp3.Request v0 = p4.request();
        v0.url().toString();
        return p4.withConnectTimeout(75000, java.util.concurrent.TimeUnit.MILLISECONDS).withReadTimeout(75000, java.util.concurrent.TimeUnit.MILLISECONDS).withWriteTimeout(75000, java.util.concurrent.TimeUnit.MILLISECONDS).proceed(v0);
    }
}
