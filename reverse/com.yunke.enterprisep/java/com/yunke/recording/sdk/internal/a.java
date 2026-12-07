package com.yunke.recording.sdk.internal;
public final synthetic class a implements java.lang.Runnable {
    public final synthetic int a;
    public final synthetic com.yunke.recording.sdk.RecordingCallback b;

    public synthetic a(com.yunke.recording.sdk.RecordingCallback p1, int p2)
    {
        this.a = p2;
        this.b = p1;
        return;
    }

    public final void run()
    {
        com.yunke.recording.sdk.RecordingCallback v1 = this.b;
        switch (this.a) {
            case 0:
                com.yunke.recording.sdk.internal.LocalRecorder.e(v1);
                return;
            case 1:
                com.yunke.recording.sdk.internal.LocalRecorder.c(v1);
                return;
            case 2:
                com.yunke.recording.sdk.internal.LocalRecorder.g(v1);
                return;
            default:
                com.yunke.recording.sdk.internal.LocalRecorder.f(v1);
                return;
        }
    }
}
