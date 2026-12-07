package com.yunke.recording.sdk.internal;
public final synthetic class f implements java.lang.Runnable {
    public final synthetic com.yunke.recording.sdk.internal.RemoteRecorder a;
    public final synthetic com.yunke.recording.sdk.RecordingCallback b;
    public final synthetic String c;
    public final synthetic long d;
    public final synthetic long e;
    public final synthetic long f;
    public final synthetic int g;
    public final synthetic String h;

    public synthetic f(com.yunke.recording.sdk.internal.RemoteRecorder p1, com.yunke.recording.sdk.RecordingCallback p2, String p3, long p4, long p6, long p8, int p10, String p11)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p6;
        this.f = p8;
        this.g = p10;
        this.h = p11;
        return;
    }

    public final void run()
    {
        com.yunke.recording.sdk.internal.RemoteRecorder.h(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h);
        return;
    }
}
