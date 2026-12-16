package com.tencent.liteav.videoproducer.encoder;

import com.tencent.liteav.videoproducer.encoder.bf;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class y implements Runnable {
    private final x a;

    private y(x xVar) {
        this.a = xVar;
    }

    public static Runnable a(x xVar) {
        return new y(xVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        bf.a aVar = this.a.e;
        if (aVar != null) {
            aVar.onRequestRestart();
        }
    }
}
