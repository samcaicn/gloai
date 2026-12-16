package com.tencent.liteav.videoproducer.encoder;

import com.tencent.liteav.videobase.common.EncodedVideoFrame;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class t implements Runnable {
    private final p a;
    private final EncodedVideoFrame b;
    private final boolean c;

    private t(p pVar, EncodedVideoFrame encodedVideoFrame, boolean z) {
        this.a = pVar;
        this.b = encodedVideoFrame;
        this.c = z;
    }

    public static Runnable a(p pVar, EncodedVideoFrame encodedVideoFrame, boolean z) {
        return new t(pVar, encodedVideoFrame, z);
    }

    @Override // java.lang.Runnable
    public final void run() {
        p.a(this.a, this.b, this.c);
    }
}
