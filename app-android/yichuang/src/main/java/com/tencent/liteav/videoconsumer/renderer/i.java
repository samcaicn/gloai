package com.tencent.liteav.videoconsumer.renderer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class i implements Runnable {
    private final h a;
    private final VideoRenderListener b;

    private i(h hVar, VideoRenderListener videoRenderListener) {
        this.a = hVar;
        this.b = videoRenderListener;
    }

    public static Runnable a(h hVar, VideoRenderListener videoRenderListener) {
        return new i(hVar, videoRenderListener);
    }

    @Override // java.lang.Runnable
    public final void run() {
        h.a(this.a, this.b);
    }
}
