package com.tencent.liteav.videoconsumer.decoder;

import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.videobase.i;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class ah implements Runnable {
    private final VideoDecodeController a;

    private ah(VideoDecodeController videoDecodeController) {
        this.a = videoDecodeController;
    }

    public static Runnable a(VideoDecodeController videoDecodeController) {
        return new ah(videoDecodeController);
    }

    @Override // java.lang.Runnable
    public final void run() {
        VideoDecodeController videoDecodeController = this.a;
        LiteavLog.i(videoDecodeController.a, "on decode failed, type: %s", videoDecodeController.j());
        videoDecodeController.c.r = true;
        au auVar = videoDecodeController.d;
        auVar.j++;
        auVar.b();
        videoDecodeController.b.notifyWarning(i.c.WARNING_VIDEO_DECODE_ABNORMAL, "decode error try restart", new Object[0]);
    }
}
