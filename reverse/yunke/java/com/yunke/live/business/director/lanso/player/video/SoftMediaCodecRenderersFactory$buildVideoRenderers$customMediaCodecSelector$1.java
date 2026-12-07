package com.yunke.live.business.director.lanso.player.video;
public final class SoftMediaCodecRenderersFactory$buildVideoRenderers$customMediaCodecSelector$1 implements androidx.media3.exoplayer.mediacodec.MediaCodecSelector {

    public SoftMediaCodecRenderersFactory$buildVideoRenderers$customMediaCodecSelector$1()
    {
        return;
    }

    public java.util.List getDecoderInfos(String p1, boolean p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "mimeType");
        java.util.Iterator v0_1 = androidx.media3.exoplayer.mediacodec.MediaCodecUtil.getDecoderInfos(p1, p2, p3);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "getDecoderInfos(...)");
        java.util.ArrayList v1_3 = new java.util.ArrayList();
        java.util.Iterator v0_2 = v0_1.iterator();
        while (v0_2.hasNext()) {
            Object v2_2 = v0_2.next();
            if (!((androidx.media3.exoplayer.mediacodec.MediaCodecInfo) v2_2).hardwareAccelerated) {
                v1_3.add(v2_2);
            }
        }
        return v1_3;
    }
}
