package com.tencent.liteav.videoproducer.encoder;

import com.tencent.liteav.videobase.common.EncodedVideoFrame;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class av implements Runnable {
    private final ai a;
    private final boolean b;
    private final EncodedVideoFrame c;

    private av(ai aiVar, boolean z, EncodedVideoFrame encodedVideoFrame) {
        this.a = aiVar;
        this.b = z;
        this.c = encodedVideoFrame;
    }

    public static Runnable a(ai aiVar, boolean z, EncodedVideoFrame encodedVideoFrame) {
        return new av(aiVar, z, encodedVideoFrame);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ai.a(this.a, this.b, this.c);
    }
}
