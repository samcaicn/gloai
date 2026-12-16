package com.tencent.liteav.videoproducer.encoder;

import androidx.annotation.NonNull;
import com.tencent.liteav.base.util.s;
import com.tencent.liteav.videobase.videobase.IVideoReporter;
import com.tencent.liteav.videoproducer.producer.VideoProducerDef;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class be implements s.a {
    public final String a;

    @NonNull
    public IVideoReporter b;

    @NonNull
    public Map<Long, Long> c = new HashMap();
    public long d = 0;
    public long e = 0;
    public com.tencent.liteav.base.util.s f;

    public be(@NonNull IVideoReporter iVideoReporter, VideoProducerDef.StreamType streamType) {
        this.b = iVideoReporter;
        this.a = "VECStatistics_" + streamType + "_" + hashCode();
    }

    @Override // com.tencent.liteav.base.util.s.a
    public final void onTimeout() {
        long j = this.e;
        if (j > 0) {
            this.b.updateStatus(com.tencent.liteav.videobase.videobase.j.STATUS_VIDEO_ENCODE_AVERAGE_ENCODE_COST, Long.valueOf(this.d / j));
        }
    }
}
