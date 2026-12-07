package com.yunke.whats4b.net;
public class BaseInterceptor implements okhttp3.Interceptor {
    private static final String TAG = "BaseInterceptor";

    public BaseInterceptor()
    {
        return;
    }

    private String notNull(String p1)
    {
        if (p1 == null) {
            p1 = "";
        }
        return p1;
    }

    public okhttp3.Response intercept(okhttp3.Interceptor$Chain p4)
    {
        okhttp3.Request v0_1 = p4.request().newBuilder();
        v0_1.addHeader("Accept", "application/json");
        v0_1.addHeader("Content-Type", "application/json");
        com.yunke.util.YunkeLog.v("BaseInterceptor", new StringBuilder().append("BaseInterceptor token:").append(this.notNull(com.yunke.whats4b.App.gettoken())).append(",userId:").append(this.notNull(com.yunke.whats4b.App.getidno())).toString());
        v0_1.addHeader("token", this.notNull(com.yunke.whats4b.App.gettoken()));
        v0_1.addHeader("userId", this.notNull(com.yunke.whats4b.App.getidno()));
        return p4.proceed(v0_1.build());
    }
}
