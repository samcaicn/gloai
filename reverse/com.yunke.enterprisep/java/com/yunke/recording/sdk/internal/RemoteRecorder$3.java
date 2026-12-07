package com.yunke.recording.sdk.internal;
 class RemoteRecorder$3 extends android.database.ContentObserver {
    final synthetic com.yunke.recording.sdk.internal.RemoteRecorder this$0;

    public RemoteRecorder$3(com.yunke.recording.sdk.internal.RemoteRecorder p1, android.os.Handler p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void onChange(boolean p2, android.net.Uri p3)
    {
        com.yunke.recording.sdk.internal.RemoteRecorder v2_1 = new StringBuilder("uri=");
        v2_1.append(p3);
        com.yunke.recording.sdk.internal.RecordingFileLogger.info("onChange", "事件ContentObserver触发", v2_1.toString());
        com.yunke.recording.sdk.internal.RemoteRecorder.t(this.this$0);
        return;
    }
}
