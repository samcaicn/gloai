package com.tencent.liteav.videoproducer.encoder;

import com.tencent.liteav.videobase.videobase.i;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class u implements Runnable {
    private final p a;
    private final i.a b;

    private u(p pVar, i.a aVar) {
        this.a = pVar;
        this.b = aVar;
    }

    public static Runnable a(p pVar, i.a aVar) {
        return new u(pVar, aVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        p.a(this.a, this.b);
    }
}
