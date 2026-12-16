package com.tencent.liteav.videoproducer.preprocessor;

import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class t implements Runnable {
    private final VideoPreprocessor a;
    private final List b;

    private t(VideoPreprocessor videoPreprocessor, List list) {
        this.a = videoPreprocessor;
        this.b = list;
    }

    public static Runnable a(VideoPreprocessor videoPreprocessor, List list) {
        return new t(videoPreprocessor, list);
    }

    @Override // java.lang.Runnable
    public final void run() {
        VideoPreprocessor.lambda$setWatermarkList$11(this.a, this.b);
    }
}
