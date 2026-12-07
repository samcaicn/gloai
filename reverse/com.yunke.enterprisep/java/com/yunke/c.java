package com.yunke;
public final synthetic class c implements com.yunkelib.third.recorderlib.segment.SegmentRecorder$OnSegmentCompleteListener, com.yunkelib.third.recorderlib.segment.SegmentRecorder$OnRecorderErrorListener, com.yunkelib.third.recorderlib.segment.AudioStreamManager$PcmCallback {
    public final synthetic com.yunke.ThirdPartyRecordingService a;

    public synthetic c(com.yunke.ThirdPartyRecordingService p1)
    {
        this.a = p1;
        return;
    }

    public final void onError(int p2, String p3)
    {
        com.yunke.ThirdPartyRecordingService.f(this.a, p2, p3);
        return;
    }

    public final void onPcmData(byte[] p2, int p3, long p4)
    {
        com.yunke.ThirdPartyRecordingService.c(this.a, p2, p3, p4);
        return;
    }

    public final void onSegmentComplete(java.io.File p7, long p8, long p10)
    {
        com.yunke.ThirdPartyRecordingService.a(this.a, p7, p8, p10);
        return;
    }
}
