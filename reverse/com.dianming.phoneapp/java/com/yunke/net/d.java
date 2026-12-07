package com.yunke.net;
public class d {
    private static final com.yunke.net.d e;
    private android.content.Context a;
    private String b;
    private okhttp3.Interceptor c;
    private com.yunke.net.c d;

    static d()
    {
        com.yunke.net.d.e = new com.yunke.net.d();
        return;
    }

    private d()
    {
        return;
    }

    public static com.yunke.net.d b()
    {
        return com.yunke.net.d.e;
    }

    public android.content.Context a()
    {
        java.util.Objects.requireNonNull(this.a);
        return this.a;
    }

    public com.yunke.net.c c()
    {
        return this.d;
    }

    public String d()
    {
        return this.b;
    }

    public okhttp3.Interceptor e()
    {
        return this.c;
    }

    public void f(android.content.Context p1, String p2, okhttp3.Interceptor p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = new com.yunke.common.net.s();
        return;
    }

    public void g(boolean p1)
    {
        com.yunke.util.c.g(p1);
        return;
    }
}
