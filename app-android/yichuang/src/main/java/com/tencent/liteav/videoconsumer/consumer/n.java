package com.tencent.liteav.videoconsumer.consumer;

import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videoconsumer.decoder.VideoDecodeController;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class n implements Runnable {
    private final j a;
    private final VideoDecodeController.DecodeStrategy b;

    private n(j jVar, VideoDecodeController.DecodeStrategy decodeStrategy) {
        this.a = jVar;
        this.b = decodeStrategy;
    }

    public static Runnable a(j jVar, VideoDecodeController.DecodeStrategy decodeStrategy) {
        return new n(jVar, decodeStrategy);
    }

    @Override // java.lang.Runnable
    public final void run() {
        j jVar = this.a;
        final VideoDecodeController.DecodeStrategy decodeStrategy = this.b;
        LiteavLog.i(jVar.a, "setDecoderType: ".concat(String.valueOf(decodeStrategy)));
        final VideoDecodeController videoDecodeController = jVar.f;
        if (videoDecodeController != null) {
            videoDecodeController.a(new Runnable(videoDecodeController, decodeStrategy) { // from class: com.tencent.liteav.videoconsumer.decoder.ac
                private final VideoDecodeController a;
                private final VideoDecodeController.DecodeStrategy b;

                {
                    this.a = videoDecodeController;
                    this.b = decodeStrategy;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    VideoDecodeController videoDecodeController2 = this.a;
                    VideoDecodeController.DecodeStrategy decodeStrategy2 = this.b;
                    d dVar = videoDecodeController2.c;
                    if (dVar.g != decodeStrategy2) {
                        dVar.g = decodeStrategy2;
                        dVar.h = null;
                        LiteavLog.i(dVar.a, "set decode strategy to %s", decodeStrategy2);
                    }
                }
            });
        }
    }
}
