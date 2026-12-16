package com.tencent.liteav.videoproducer.encoder;

import com.tencent.liteav.videoproducer.producer.VideoProducerDef;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class w {
    public final String a;
    public a h;
    public double b = 0.0d;
    public long c = 0;
    public long d = 0;
    public long e = 0;
    public long f = 0;
    public long g = 0;
    public int i = Math.max(1000, 1000);
    public int j = Math.max(1000, 1000);

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public interface a {
        void a(double d);

        void a(long j);
    }

    public w(a aVar, VideoProducerDef.StreamType streamType) {
        this.h = aVar;
        this.a = "RealFpsAndBitrateCaculate_" + streamType + "_" + hashCode();
    }
}
