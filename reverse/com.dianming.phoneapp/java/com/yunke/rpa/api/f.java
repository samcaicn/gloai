package com.yunke.rpa.api;
public final synthetic class f implements okhttp3.Interceptor {
    public final synthetic com.yunke.rpa.api.g a;

    public synthetic f(com.yunke.rpa.api.g p1)
    {
        this.a = p1;
        return;
    }

    public final okhttp3.Response intercept(okhttp3.Interceptor$Chain p2)
    {
        return com.yunke.rpa.api.g.a(this.a, p2);
    }
}
