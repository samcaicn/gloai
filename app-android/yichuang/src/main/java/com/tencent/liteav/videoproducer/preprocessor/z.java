package com.tencent.liteav.videoproducer.preprocessor;

import com.tencent.liteav.videoproducer.capture.CaptureSourceInterface;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class z implements Runnable {
    private final VideoPreprocessor a;
    private final CaptureSourceInterface.SourceType b;

    private z(VideoPreprocessor videoPreprocessor, CaptureSourceInterface.SourceType sourceType) {
        this.a = videoPreprocessor;
        this.b = sourceType;
    }

    public static Runnable a(VideoPreprocessor videoPreprocessor, CaptureSourceInterface.SourceType sourceType) {
        return new z(videoPreprocessor, sourceType);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.mSourceType = this.b;
    }
}
