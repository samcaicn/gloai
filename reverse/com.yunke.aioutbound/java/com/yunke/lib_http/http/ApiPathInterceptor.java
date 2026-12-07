package com.yunke.lib_http.http;
public final class ApiPathInterceptor implements okhttp3.Interceptor {

    public ApiPathInterceptor()
    {
        return;
    }

    public okhttp3.Response intercept(okhttp3.Interceptor$Chain p4)
    {
        p4.getClass();
        okhttp3.Response v3_3 = p4.request();
        okhttp3.Response$Builder v4_2 = p4.proceed(v3_3);
        okhttp3.ResponseBody v0 = v4_2.body();
        if (v0 != null) {
            return v4_2.newBuilder().body(new com.yunke.lib_http.http.ApiPathResponseBody(v0, ec4.c(v3_3.method(), " ", v3_3.url().encodedPath()))).build();
        } else {
            return v4_2;
        }
    }
}
