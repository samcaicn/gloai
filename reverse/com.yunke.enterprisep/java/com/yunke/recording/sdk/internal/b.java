package com.yunke.recording.sdk.internal;
public final synthetic class b implements java.lang.reflect.InvocationHandler {
    public final synthetic com.yunke.recording.sdk.internal.LocalRecorder a;
    public final synthetic com.yunke.recording.sdk.RecordingCallback b;

    public synthetic b(com.yunke.recording.sdk.internal.LocalRecorder p1, com.yunke.recording.sdk.RecordingCallback p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final Object invoke(Object p3, reflect.Method p4, Object[] p5)
    {
        return com.yunke.recording.sdk.internal.LocalRecorder.d(this.a, this.b, p3, p4, p5);
    }
}
