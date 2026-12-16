package com.tencent.liteav.b;

import com.tencent.liteav.videoconsumer.renderer.VideoRenderListener;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class b implements Runnable {
    private final a a;
    private final VideoRenderListener b;

    private b(a aVar, VideoRenderListener videoRenderListener) {
        this.a = aVar;
        this.b = videoRenderListener;
    }

    public static Runnable a(a aVar, VideoRenderListener videoRenderListener) {
        return new b(aVar, videoRenderListener);
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.a(this.a, this.b);
    }
}
