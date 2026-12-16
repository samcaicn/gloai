package com.tencent.liteav.videoconsumer.consumer;

import android.os.Looper;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.s;
import com.tencent.liteav.videoconsumer.consumer.j;
import com.tencent.liteav.videoconsumer.decoder.VideoDecodeController;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class w implements Runnable {
    private final j a;

    private w(j jVar) {
        this.a = jVar;
    }

    public static Runnable a(j jVar) {
        return new w(jVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        j jVar = this.a;
        LiteavLog.i(jVar.a, "Start");
        if (jVar.p != j.a.STOPPED) {
            LiteavLog.w(jVar.a, "video consumer is started.");
            return;
        }
        jVar.a(jVar.d);
        com.tencent.liteav.videoconsumer.renderer.g gVar = jVar.w;
        gVar.f = false;
        gVar.a();
        final VideoDecodeController videoDecodeController = jVar.f;
        if (videoDecodeController != null) {
            final VideoDecodeController.a aVar = jVar.z;
            videoDecodeController.a(new Runnable(videoDecodeController, aVar) { // from class: com.tencent.liteav.videoconsumer.decoder.ar
                private final VideoDecodeController a;
                private final VideoDecodeController.a b;

                {
                    this.a = videoDecodeController;
                    this.b = aVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    final VideoDecodeController videoDecodeController2 = this.a;
                    VideoDecodeController.a aVar2 = this.b;
                    if (videoDecodeController2.k) {
                        return;
                    }
                    videoDecodeController2.k = true;
                    videoDecodeController2.h = aVar2;
                    videoDecodeController2.o.set(0);
                    videoDecodeController2.c.b();
                    videoDecodeController2.d.a();
                    if (videoDecodeController2.g == null) {
                        videoDecodeController2.g = new com.tencent.liteav.base.util.s(Looper.myLooper(), new s.a(videoDecodeController2) { // from class: com.tencent.liteav.videoconsumer.decoder.as
                            private final VideoDecodeController a;

                            {
                                this.a = videoDecodeController2;
                            }

                            @Override // com.tencent.liteav.base.util.s.a
                            public final void onTimeout() {
                                aw awVar;
                                VideoDecodeController videoDecodeController3 = this.a;
                                if (videoDecodeController3.i() > 0) {
                                    videoDecodeController3.h();
                                } else {
                                    if (!videoDecodeController3.e || videoDecodeController3.o.get() <= 0 || (awVar = videoDecodeController3.l) == null) {
                                        return;
                                    }
                                    awVar.decode(null);
                                }
                            }
                        });
                    }
                    videoDecodeController2.g.a(0, 15);
                }
            });
        }
        jVar.m.a();
        jVar.p = jVar.q ? j.a.PAUSED : j.a.STARTED;
    }
}
