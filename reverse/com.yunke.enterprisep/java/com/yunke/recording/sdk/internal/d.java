package com.yunke.recording.sdk.internal;
public final synthetic class d implements java.lang.Runnable {
    public final synthetic int a;
    public final synthetic com.yunke.recording.sdk.internal.RemoteRecorder b;
    public final synthetic String c;

    public synthetic d(com.yunke.recording.sdk.internal.RemoteRecorder p1, String p2, int p3)
    {
        this.a = p3;
        this.b = p1;
        this.c = p2;
        return;
    }

    public final void run()
    {
        String v1 = this.c;
        com.yunke.recording.sdk.internal.RemoteRecorder v2 = this.b;
        switch (this.a) {
            case 0:
                com.yunke.recording.sdk.internal.RemoteRecorder.b(v2, v1);
                return;
            case 1:
                com.yunke.recording.sdk.internal.RemoteRecorder.i(v2, v1);
                return;
            default:
                com.yunke.recording.sdk.internal.RemoteRecorder.j(v2, v1);
                return;
        }
    }
}
