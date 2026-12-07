package com.yunke.lib_http.http;
public final class TimeoutInterceptor implements okhttp3.Interceptor {

    public TimeoutInterceptor()
    {
        return;
    }

    public okhttp3.Response intercept(okhttp3.Interceptor$Chain p4)
    {
        p4.getClass();
        okhttp3.Response v3_3 = p4.request();
        Integer v1_1 = v3_3.header("YK-Timeout");
        if ((v1_1 != null) && (v1_1.length() != 0)) {
            Integer v1_0 = kotlin.text.StringsKt.toIntOrNull(v1_1);
            okhttp3.Response v3_2 = v3_3.newBuilder().removeHeader("YK-Timeout").build();
            if ((v1_0 != null) && (v1_0.intValue() > 0)) {
                java.util.concurrent.TimeUnit v2_0 = java.util.concurrent.TimeUnit.SECONDS;
                return p4.withConnectTimeout(v1_0.intValue(), v2_0).withReadTimeout(v1_0.intValue(), v2_0).withWriteTimeout(v1_0.intValue(), v2_0).proceed(v3_2);
            } else {
                return p4.proceed(v3_2);
            }
        } else {
            return p4.proceed(v3_3);
        }
    }
}
