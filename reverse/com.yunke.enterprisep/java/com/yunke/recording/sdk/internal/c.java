package com.yunke.recording.sdk.internal;
public final synthetic class c implements java.lang.Runnable {
    public final synthetic int a;
    public final synthetic com.yunke.recording.sdk.internal.RemoteRecorder b;

    public synthetic c(com.yunke.recording.sdk.internal.RemoteRecorder p1, int p2)
    {
        this.a = p2;
        this.b = p1;
        return;
    }

    public final void run()
    {
        com.yunke.recording.sdk.internal.RemoteRecorder v1 = this.b;
        switch (this.a) {
            case 0:
                com.yunke.recording.sdk.internal.RemoteRecorder.a(v1);
                return;
            case 1:
                com.yunke.recording.sdk.internal.RemoteRecorder.k(v1);
                return;
            case 2:
                com.yunke.recording.sdk.internal.RemoteRecorder.d(v1);
                return;
            case 3:
                com.yunke.recording.sdk.internal.RemoteRecorder.e(v1);
                return;
            default:
                com.yunke.recording.sdk.internal.RemoteRecorder.m(v1);
                return;
        }
    }
}
