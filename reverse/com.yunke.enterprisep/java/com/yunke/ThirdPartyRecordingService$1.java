package com.yunke;
 class ThirdPartyRecordingService$1 implements java.lang.Runnable {
    final synthetic com.yunke.ThirdPartyRecordingService this$0;

    public ThirdPartyRecordingService$1(com.yunke.ThirdPartyRecordingService p1)
    {
        this.this$0 = p1;
        return;
    }

    public void run()
    {
        android.os.Handler v0_2 = com.yunke.RecordingSessionStore.get(this.this$0);
        if ((v0_2.getState() == 1) && ((com.yunke.ThirdPartyRecordingService.j(this.this$0) != null) && (com.yunke.ThirdPartyRecordingService.j(this.this$0).isRecording()))) {
            v0_2.updateHeartbeat();
            com.yunke.ThirdPartyRecordingService.i(this.this$0).postDelayed(this, 30000);
        }
        return;
    }
}
