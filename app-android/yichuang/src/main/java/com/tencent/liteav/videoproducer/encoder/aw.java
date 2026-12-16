package com.tencent.liteav.videoproducer.encoder;

import com.tencent.liteav.videobase.videobase.i;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class aw implements Runnable {
    private final ai a;
    private final i.a b;

    private aw(ai aiVar, i.a aVar) {
        this.a = aiVar;
        this.b = aVar;
    }

    public static Runnable a(ai aiVar, i.a aVar) {
        return new aw(aiVar, aVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ai.a(this.a, this.b);
    }
}
