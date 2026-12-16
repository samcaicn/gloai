package com.tencent.liteav.videoproducer.encoder;

import android.view.Surface;
import com.tencent.liteav.videoproducer.encoder.bf;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class ac implements Runnable {
    private final x a;
    private final bf.a b;
    private final Surface[] c;
    private final VideoEncodeParams d;

    private ac(x xVar, bf.a aVar, Surface[] surfaceArr, VideoEncodeParams videoEncodeParams) {
        this.a = xVar;
        this.b = aVar;
        this.c = surfaceArr;
        this.d = videoEncodeParams;
    }

    public static Runnable a(x xVar, bf.a aVar, Surface[] surfaceArr, VideoEncodeParams videoEncodeParams) {
        return new ac(xVar, aVar, surfaceArr, videoEncodeParams);
    }

    @Override // java.lang.Runnable
    public final void run() {
        x xVar = this.a;
        bf.a aVar = this.b;
        Surface[] surfaceArr = this.c;
        VideoEncodeParams videoEncodeParams = this.d;
        xVar.e = aVar;
        surfaceArr[0] = xVar.a(videoEncodeParams);
    }
}
