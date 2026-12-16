package com.tencent.liteav.videoproducer.encoder;

import android.media.MediaFormat;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class s implements Runnable {
    private final p a;
    private final MediaFormat b;

    private s(p pVar, MediaFormat mediaFormat) {
        this.a = pVar;
        this.b = mediaFormat;
    }

    public static Runnable a(p pVar, MediaFormat mediaFormat) {
        return new s(pVar, mediaFormat);
    }

    @Override // java.lang.Runnable
    public final void run() {
        p.a(this.a, this.b);
    }
}
