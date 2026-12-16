package com.tencent.liteav.videoconsumer.consumer;

import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.common.EncodedVideoFrame;
import com.tencent.liteav.videobase.videobase.i;
import com.tencent.liteav.videoconsumer.consumer.j;
import com.tencent.liteav.videoconsumer.decoder.VideoDecodeController;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class aa implements Runnable {
    private final j a;
    private final EncodedVideoFrame b;

    private aa(j jVar, EncodedVideoFrame encodedVideoFrame) {
        this.a = jVar;
        this.b = encodedVideoFrame;
    }

    public static Runnable a(j jVar, EncodedVideoFrame encodedVideoFrame) {
        return new aa(jVar, encodedVideoFrame);
    }

    @Override // java.lang.Runnable
    public final void run() {
        j jVar = this.a;
        EncodedVideoFrame encodedVideoFrame = this.b;
        if (jVar.p == j.a.STOPPED) {
            LiteavLog.i(jVar.a, "appendNALPacket ignored packet. status is  stoped.");
            return;
        }
        if (!jVar.n) {
            jVar.n = true;
            jVar.c.notifyEvent(i.b.EVT_VIDEO_CONSUMER_RECEIVE_FIRST_FRAME, null, new Object[0]);
        }
        jVar.c.updateStatus(com.tencent.liteav.videobase.videobase.j.STATUS_VIDEO_RECEIVED_FRAME, 0);
        jVar.o.a();
        final VideoDecodeController videoDecodeController = jVar.f;
        if (videoDecodeController != null) {
            if (encodedVideoFrame != null) {
                synchronized (videoDecodeController) {
                    videoDecodeController.n.addLast(encodedVideoFrame);
                }
            }
            videoDecodeController.a(new Runnable(videoDecodeController) { // from class: com.tencent.liteav.videoconsumer.decoder.at
                private final VideoDecodeController a;

                {
                    this.a = videoDecodeController;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.h();
                }
            });
        }
    }
}
