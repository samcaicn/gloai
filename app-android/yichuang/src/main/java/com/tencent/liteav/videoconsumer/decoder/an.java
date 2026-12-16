package com.tencent.liteav.videoconsumer.decoder;

import com.tencent.liteav.base.util.LiteavLog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class an implements Runnable {
    private final VideoDecodeController a;
    private final boolean b;

    private an(VideoDecodeController videoDecodeController, boolean z) {
        this.a = videoDecodeController;
        this.b = z;
    }

    public static Runnable a(VideoDecodeController videoDecodeController, boolean z) {
        return new an(videoDecodeController, z);
    }

    @Override // java.lang.Runnable
    public final void run() {
        VideoDecodeController videoDecodeController = this.a;
        boolean z = this.b;
        d dVar = videoDecodeController.c;
        dVar.v = z;
        LiteavLog.i(dVar.a, "setUsingLowLatencyDecoder:" + dVar.v);
    }
}
