package com.tencent.liteav.videoproducer.encoder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class as implements Runnable {
    private final ai a;
    private final String b;

    private as(ai aiVar, String str) {
        this.a = aiVar;
        this.b = str;
    }

    public static Runnable a(ai aiVar, String str) {
        return new as(aiVar, str);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ai.a(this.a, this.b);
    }
}
