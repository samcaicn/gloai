package com.tencent.liteav.videoconsumer.consumer;

import com.tencent.liteav.videoconsumer.decoder.VideoDecodeController;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class s implements Runnable {
    private final j a;
    private final Object b;

    private s(j jVar, Object obj) {
        this.a = jVar;
        this.b = obj;
    }

    public static Runnable a(j jVar, Object obj) {
        return new s(jVar, obj);
    }

    @Override // java.lang.Runnable
    public final void run() {
        j jVar = this.a;
        Object obj = this.b;
        jVar.u = obj;
        VideoDecodeController videoDecodeController = jVar.f;
        if (videoDecodeController != null) {
            videoDecodeController.a(obj);
        }
    }
}
