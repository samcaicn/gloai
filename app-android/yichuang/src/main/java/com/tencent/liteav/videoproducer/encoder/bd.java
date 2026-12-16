package com.tencent.liteav.videoproducer.encoder;

import com.tencent.liteav.videobase.utils.Rotation;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class bd implements Runnable {
    private final ai a;
    private final Rotation b;

    private bd(ai aiVar, Rotation rotation) {
        this.a = aiVar;
        this.b = rotation;
    }

    public static Runnable a(ai aiVar, Rotation rotation) {
        return new bd(aiVar, rotation);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ai.b(this.a, this.b);
    }
}
