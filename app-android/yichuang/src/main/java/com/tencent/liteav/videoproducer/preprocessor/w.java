package com.tencent.liteav.videoproducer.preprocessor;

import com.tencent.liteav.base.util.LiteavLog;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class w implements Runnable {
    private final h a;

    private w(h hVar) {
        this.a = hVar;
    }

    public static Runnable a(h hVar) {
        return new w(hVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.a();
        LiteavLog.i("GPUPreprocessor", "destroy gpu preprocessor");
    }
}
