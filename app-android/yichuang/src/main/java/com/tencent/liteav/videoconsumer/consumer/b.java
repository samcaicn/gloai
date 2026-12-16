package com.tencent.liteav.videoconsumer.consumer;

import com.tencent.liteav.videobase.base.GLConstants;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class b implements Runnable {
    private final a a;
    private final GLConstants.PixelFormatType b;
    private final GLConstants.PixelBufferType c;

    private b(a aVar, GLConstants.PixelFormatType pixelFormatType, GLConstants.PixelBufferType pixelBufferType) {
        this.a = aVar;
        this.b = pixelFormatType;
        this.c = pixelBufferType;
    }

    public static Runnable a(a aVar, GLConstants.PixelFormatType pixelFormatType, GLConstants.PixelBufferType pixelBufferType) {
        return new b(aVar, pixelFormatType, pixelBufferType);
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.a(this.a, this.b, this.c);
    }
}
