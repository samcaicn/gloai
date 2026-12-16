package com.tencent.liteav.videoconsumer.consumer;

import android.os.HandlerThread;
import com.tencent.liteav.base.util.CustomHandler;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videoconsumer.decoder.VideoDecodeController;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class v implements Runnable {
    private final j a;

    private v(j jVar) {
        this.a = jVar;
    }

    public static Runnable a(j jVar) {
        return new v(jVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        j jVar = this.a;
        VideoDecodeController videoDecodeController = new VideoDecodeController(jVar.c);
        jVar.f = videoDecodeController;
        videoDecodeController.a(jVar.t);
        jVar.f.a(jVar.u);
        final VideoDecodeController videoDecodeController2 = jVar.f;
        LiteavLog.i(videoDecodeController2.a, "initialize");
        synchronized (videoDecodeController2) {
            if (videoDecodeController2.f != null) {
                LiteavLog.w(videoDecodeController2.a, "video decode controller is initialized");
            } else {
                HandlerThread handlerThread = new HandlerThread("video-decoder-controller");
                handlerThread.start();
                videoDecodeController2.f = new CustomHandler(handlerThread.getLooper());
                videoDecodeController2.a(new Runnable(videoDecodeController2) { // from class: com.tencent.liteav.videoconsumer.decoder.ai
                    private final VideoDecodeController a;

                    {
                        this.a = videoDecodeController2;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.f();
                    }
                });
            }
        }
        if (jVar.d == null) {
            jVar.d = new com.tencent.liteav.videoconsumer.renderer.h(jVar.b.getLooper(), jVar.c);
        }
    }
}
