package com.tencent.liteav.videoproducer.encoder;

import java.util.concurrent.Callable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class aq implements Callable {
    private final ai a;

    private aq(ai aiVar) {
        this.a = aiVar;
    }

    public static Callable a(ai aiVar) {
        return new aq(aiVar);
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return ai.b(this.a);
    }
}
