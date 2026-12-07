package com.yunke.lib_call.dialer.assist.asr;
public final class MeteringAsrEngine {
    public final java.util.concurrent.ExecutorService a;
    public final java.util.concurrent.ExecutorService b;
    public final java.util.concurrent.atomic.AtomicBoolean c;
    public final java.util.concurrent.atomic.AtomicBoolean d;
    public volatile okhttp3.OkHttpClient e;
    public volatile okhttp3.WebSocket f;
    public volatile com.yunke.lib_call.dialer.assist.CallAssistSession$initPipeline$1 g;
    public volatile p20 h;
    public byte[] i;
    public int j;

    public MeteringAsrEngine()
    {
        this.a = java.util.concurrent.Executors.newSingleThreadExecutor(new pi(6));
        this.b = java.util.concurrent.Executors.newSingleThreadExecutor(new pi(7));
        this.c = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.d = new java.util.concurrent.atomic.AtomicBoolean(0);
        byte[] v0_7 = new byte[6400];
        this.i = v0_7;
        return;
    }
}
