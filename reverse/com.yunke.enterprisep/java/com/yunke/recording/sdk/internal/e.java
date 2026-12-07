package com.yunke.recording.sdk.internal;
public final synthetic class e implements java.lang.Runnable {
    public final synthetic int a;
    public final synthetic Object b;
    public final synthetic String c;

    public synthetic e(int p1, String p2, Object p3)
    {
        this.a = p1;
        this.b = p3;
        this.c = p2;
        return;
    }

    public final void run()
    {
        String v1 = this.c;
        com.yunke.recording.sdk.internal.RemoteRecorder$1 v2_1 = this.b;
        switch (this.a) {
            case 0:
                com.yunke.recording.sdk.internal.RemoteRecorder.l(((com.yunke.recording.sdk.RecordingCallback) v2_1), v1);
                return;
            case 1:
                com.yunke.recording.sdk.internal.RemoteRecorder.g(((com.yunke.recording.sdk.RecordingCallback) v2_1), v1);
                return;
            default:
                com.yunke.recording.sdk.internal.RemoteRecorder$1.a(((com.yunke.recording.sdk.internal.RemoteRecorder$1) v2_1), v1);
                return;
        }
    }
}
