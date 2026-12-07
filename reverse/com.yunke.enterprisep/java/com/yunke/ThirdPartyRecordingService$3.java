package com.yunke;
 class ThirdPartyRecordingService$3 implements com.yunke.tingwuasr.sdk.TingwuListener {
    final synthetic com.yunke.ThirdPartyRecordingService this$0;

    public ThirdPartyRecordingService$3(com.yunke.ThirdPartyRecordingService p1)
    {
        this.this$0 = p1;
        return;
    }

    public static synthetic void a(com.yunke.ThirdPartyRecordingService$3 p0, String p1)
    {
        p0.lambda$onComplete$0(p1);
        return;
    }

    private synthetic void lambda$onComplete$0(String p2)
    {
        com.yunke.ThirdPartyRecordingService.h(this.this$0).distributeAsrComplete(p2);
        com.yunke.ThirdPartyRecordingService.n(this.this$0, p2);
        com.yunke.ThirdPartyRecordingService.m(this.this$0);
        return;
    }

    public void onComplete(String p5)
    {
        com.yunke.ThirdPartyRecordingService.l(this.this$0, android.os.SystemClock.elapsedRealtime());
        android.os.Handler v0_4 = new StringBuilder("ASR识别完成, lastStreamTaskId=");
        v0_4.append(p5);
        com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v0_4.toString());
        com.yunke.ThirdPartyRecordingService.i(this.this$0).postDelayed(new com.yunke.e(this, p5, 0), 1000);
        return;
    }

    public void onError(String p4, String p5)
    {
        com.yunke.ThirdPartyRecordingService.l(this.this$0, android.os.SystemClock.elapsedRealtime());
        com.yunke.ThirdPartyRecordingService v0_6 = new StringBuilder("ASR错误: ");
        v0_6.append(p4);
        v0_6.append(" - ");
        v0_6.append(p5);
        com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v0_6.toString());
        com.yunke.ThirdPartyRecordingService.h(this.this$0).distributeErrorData(p4, p5);
        com.yunke.ThirdPartyRecordingService.o(this.this$0, p4, p5);
        return;
    }

    public void onPartialResult(String p3)
    {
        com.yunke.ThirdPartyRecordingService.l(this.this$0, android.os.SystemClock.elapsedRealtime());
        return;
    }

    public void onReady()
    {
        com.yunke.ThirdPartyRecordingService.l(this.this$0, android.os.SystemClock.elapsedRealtime());
        com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", "ASR引擎就绪");
        return;
    }

    public void onResult(com.yunke.tingwuasr.sdk.TranscriptResult p4)
    {
        com.yunke.ThirdPartyRecordingService.l(this.this$0, android.os.SystemClock.elapsedRealtime());
        com.yunke.ThirdPartyRecordingService v0_7 = new StringBuilder("ASR识别结果: ");
        v0_7.append(p4);
        com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v0_7.toString());
        String v4_1 = com.yunke.ThirdPartyRecordingService.s(this.this$0, p4);
        com.google.android.datatransport.runtime.a.u("ASR JSON: ", v4_1, "ThirdPartyRecordingService");
        com.yunke.ThirdPartyRecordingService.h(this.this$0).distributeTextData(v4_1);
        com.yunke.ThirdPartyRecordingService.p(this.this$0, v4_1);
        return;
    }

    public void onSentenceEnd()
    {
        com.yunke.ThirdPartyRecordingService.l(this.this$0, android.os.SystemClock.elapsedRealtime());
        return;
    }

    public void onSentenceStart()
    {
        com.yunke.ThirdPartyRecordingService.l(this.this$0, android.os.SystemClock.elapsedRealtime());
        return;
    }

    public void onTaskStarted(String p4)
    {
        com.yunke.ThirdPartyRecordingService.l(this.this$0, android.os.SystemClock.elapsedRealtime());
        String v0_3 = new StringBuilder("ASR任务已启动, taskId=");
        v0_3.append(p4);
        com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v0_3.toString());
        return;
    }

    public void onVolumeChanged(float p3)
    {
        com.yunke.ThirdPartyRecordingService.l(this.this$0, android.os.SystemClock.elapsedRealtime());
        return;
    }

    public void onWarning(String p4, String p5)
    {
        com.yunke.ThirdPartyRecordingService.l(this.this$0, android.os.SystemClock.elapsedRealtime());
        StringBuilder v0_2 = new StringBuilder("ASR警告: ");
        v0_2.append(p4);
        v0_2.append(" - ");
        v0_2.append(p5);
        com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingService", v0_2.toString());
        return;
    }
}
