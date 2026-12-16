package com.tencent.liteav.videoconsumer.consumer;

import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.common.EncodedVideoFrame;
import com.tencent.liteav.videoconsumer.consumer.j;
import com.tencent.liteav.videoconsumer.decoder.VideoDecodeController;
import com.tencent.liteav.videoconsumer.renderer.VideoRenderInterface;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class x implements Runnable {
    private final j a;
    private final boolean b;

    private x(j jVar, boolean z) {
        this.a = jVar;
        this.b = z;
    }

    public static Runnable a(j jVar, boolean z) {
        return new x(jVar, z);
    }

    @Override // java.lang.Runnable
    public final void run() {
        j jVar = this.a;
        boolean z = this.b;
        LiteavLog.i(jVar.a, "Stop");
        j.a aVar = jVar.p;
        j.a aVar2 = j.a.STOPPED;
        if (aVar != aVar2) {
            jVar.p = aVar2;
            jVar.n = false;
            jVar.o.b();
            jVar.v.getAndSet(0L);
            final VideoDecodeController videoDecodeController = jVar.f;
            if (videoDecodeController != null) {
                videoDecodeController.a(new Runnable(videoDecodeController) { // from class: com.tencent.liteav.videoconsumer.decoder.ab
                    private final VideoDecodeController a;

                    {
                        this.a = videoDecodeController;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoDecodeController videoDecodeController2 = this.a;
                        videoDecodeController2.k = false;
                        videoDecodeController2.h = null;
                        com.tencent.liteav.base.util.s sVar = videoDecodeController2.g;
                        if (sVar != null) {
                            sVar.a();
                            videoDecodeController2.g = null;
                        }
                        videoDecodeController2.d.a();
                        videoDecodeController2.k();
                        synchronized (videoDecodeController2) {
                            for (EncodedVideoFrame encodedVideoFrame : videoDecodeController2.n) {
                                if (encodedVideoFrame != null) {
                                    encodedVideoFrame.release();
                                }
                            }
                            videoDecodeController2.n.clear();
                        }
                    }
                });
            }
            for (VideoRenderInterface videoRenderInterface : jVar.a()) {
                if (videoRenderInterface != null) {
                    videoRenderInterface.stop(z);
                }
            }
            jVar.x.b();
            com.tencent.liteav.videoconsumer.renderer.g gVar = jVar.w;
            gVar.f = false;
            gVar.b.b();
            jVar.u = null;
            jVar.r = 0;
            jVar.s = 0;
        }
    }
}
