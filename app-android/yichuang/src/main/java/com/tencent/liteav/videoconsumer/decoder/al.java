package com.tencent.liteav.videoconsumer.decoder;

import com.tencent.liteav.videoconsumer.decoder.VideoDecodeController;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class al implements Runnable {
    private final VideoDecodeController a;

    private al(VideoDecodeController videoDecodeController) {
        this.a = videoDecodeController;
    }

    public static Runnable a(VideoDecodeController videoDecodeController) {
        return new al(videoDecodeController);
    }

    @Override // java.lang.Runnable
    public final void run() {
        VideoDecodeController.a aVar = this.a.h;
        if (aVar != null) {
            aVar.d();
        }
    }
}
