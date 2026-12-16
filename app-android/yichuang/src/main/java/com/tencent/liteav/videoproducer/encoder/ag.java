package com.tencent.liteav.videoproducer.encoder;

import com.tencent.liteav.videoproducer.encoder.bf;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class ag implements Runnable {
    private final x a;
    private final String b;

    private ag(x xVar, String str) {
        this.a = xVar;
        this.b = str;
    }

    public static Runnable a(x xVar, String str) {
        return new ag(xVar, str);
    }

    @Override // java.lang.Runnable
    public final void run() {
        x xVar = this.a;
        String str = this.b;
        bf.a aVar = xVar.e;
        if (aVar != null) {
            aVar.onEncodeError(str);
        }
    }
}
