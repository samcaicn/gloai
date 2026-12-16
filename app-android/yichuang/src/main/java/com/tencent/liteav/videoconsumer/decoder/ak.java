package com.tencent.liteav.videoconsumer.decoder;

import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videoconsumer.decoder.VideoDecodeController;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class ak implements Runnable {
    private final VideoDecodeController a;

    private ak(VideoDecodeController videoDecodeController) {
        this.a = videoDecodeController;
    }

    public static Runnable a(VideoDecodeController videoDecodeController) {
        return new ak(videoDecodeController);
    }

    @Override // java.lang.Runnable
    public final void run() {
        VideoDecodeController videoDecodeController = this.a;
        LiteavLog.i(videoDecodeController.a, "decoder onAbandonDecodingFramesCompleted");
        videoDecodeController.p.b();
        videoDecodeController.o.set(0);
        VideoDecodeController.a aVar = videoDecodeController.h;
        if (aVar != null) {
            aVar.c();
        }
    }
}
