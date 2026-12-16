package com.tencent.liteav.videoproducer.preprocessor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class f implements Runnable {
    private final BeautyProcessor a;
    private final String b;
    private final int c;

    private f(BeautyProcessor beautyProcessor, String str, int i) {
        this.a = beautyProcessor;
        this.b = str;
        this.c = i;
    }

    public static Runnable a(BeautyProcessor beautyProcessor, String str, int i) {
        return new f(beautyProcessor, str, i);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.updateStatsInternal(this.b, this.c);
    }
}
