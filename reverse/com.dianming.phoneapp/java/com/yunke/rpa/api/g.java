package com.yunke.rpa.api;
public class g extends okhttp3.OkHttpClient {
    private okhttp3.OkHttpClient a;
    private int b;
    private long c;
    private okhttp3.Interceptor d;

    public g()
    {
        this.b = 3;
        this.c = 30000;
        this.d = new com.yunke.rpa.api.f(this);
        this.a = this.h(new okhttp3.OkHttpClient$Builder());
        return;
    }

    public static synthetic okhttp3.Response a(com.yunke.rpa.api.g p6, okhttp3.Interceptor$Chain p7)
    {
        p6.getClass();
        okhttp3.Request v0 = p7.request();
        int v3 = 0;
        try {
            while(true) {
                okhttp3.Response v1 = p7.proceed(v0);
                int v4_1 = v1.isSuccessful();
                v3++;
            }
            throw int v4_0;
        } catch (int v4_0) {
            if (v3 < p6.d()) {
                v4_1 = 0;
            }
        }
        if ((v4_1 == 0) && (v3 < p6.d())) {
        } else {
            return v1;
        }
    }

    public okhttp3.OkHttpClient b()
    {
        return this.a;
    }

    public Iterable c()
    {
        return java.util.Collections.singletonList(this.d);
    }

    public int d()
    {
        return this.b;
    }

    public long e()
    {
        return this.c;
    }

    protected declared_synchronized void f()
    {
        this.a = this.h(this.a.newBuilder());
        return;
    }

    public declared_synchronized void g(okhttp3.OkHttpClient$Builder p1)
    {
        this.a = this.h(p1);
        return;
    }

    protected okhttp3.OkHttpClient h(okhttp3.OkHttpClient$Builder p6)
    {
        java.util.concurrent.TimeUnit v2 = java.util.concurrent.TimeUnit.MILLISECONDS;
        p6.readTimeout(this.e(), v2).writeTimeout(this.e(), v2).connectTimeout(this.e(), v2);
        java.util.Iterator v0_2 = this.c().iterator();
        while (v0_2.hasNext()) {
            p6.addInterceptor(((okhttp3.Interceptor) v0_2.next()));
        }
        return p6.build();
    }

    public void i(int p1)
    {
        this.b = p1;
        return;
    }

    public void j(long p1)
    {
        this.c = p1;
        this.f();
        return;
    }
}
