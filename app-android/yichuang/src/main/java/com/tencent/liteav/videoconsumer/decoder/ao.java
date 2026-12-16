package com.tencent.liteav.videoconsumer.decoder;

import com.tencent.liteav.base.util.CommonUtil;
import com.tencent.liteav.base.util.LiteavLog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class ao implements Runnable {
    private final VideoDecodeController a;
    private final Object b;

    private ao(VideoDecodeController videoDecodeController, Object obj) {
        this.a = videoDecodeController;
        this.b = obj;
    }

    public static Runnable a(VideoDecodeController videoDecodeController, Object obj) {
        return new ao(videoDecodeController, obj);
    }

    @Override // java.lang.Runnable
    public final void run() {
        VideoDecodeController videoDecodeController = this.a;
        Object obj = this.b;
        if (CommonUtil.equals(videoDecodeController.i, obj)) {
            return;
        }
        LiteavLog.i(videoDecodeController.a, "setSharedEGLContext(object:" + obj + ", mEGLCore: " + videoDecodeController.j + ")");
        videoDecodeController.i = obj;
        if (videoDecodeController.j != null) {
            videoDecodeController.g();
            videoDecodeController.f();
            videoDecodeController.c.u = true;
        }
    }
}
