package com.tencent.liteav.videoproducer.encoder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class ap implements Runnable {
    private final ai a;
    private final VideoEncodeParams b;

    private ap(ai aiVar, VideoEncodeParams videoEncodeParams) {
        this.a = aiVar;
        this.b = videoEncodeParams;
    }

    public static Runnable a(ai aiVar, VideoEncodeParams videoEncodeParams) {
        return new ap(aiVar, videoEncodeParams);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ai.a(this.a, this.b);
    }
}
