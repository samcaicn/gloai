package com.yunke.rpa.business.websocket;
final class DYWebsocket$okHttpClient$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.rpa.business.websocket.DYWebsocket$okHttpClient$2 INSTANCE;

    static DYWebsocket$okHttpClient$2()
    {
        com.yunke.rpa.business.websocket.DYWebsocket$okHttpClient$2.INSTANCE = new com.yunke.rpa.business.websocket.DYWebsocket$okHttpClient$2();
        return;
    }

    public DYWebsocket$okHttpClient$2()
    {
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }

    public final okhttp3.OkHttpClient invoke()
    {
        okhttp3.OkHttpClient v3_0 = new okhttp3.OkHttpClient;
        v3_0();
        int v0_1 = java.util.concurrent.TimeUnit.SECONDS;
        return v3_0.x().O(10, v0_1).R(30, v0_1).U(30, v0_1).e(30, v0_1).S(1).c();
    }
}
