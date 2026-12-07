package com.yunke.live.business.director.lanso.player.video;
public final class SoftMediaCodecRenderersFactory extends androidx.media3.exoplayer.DefaultRenderersFactory {
    public final j4.p a;
    public final j4.l b;
    public final boolean c;

    public androidx.media3.exoplayer.audio.AudioSink buildAudioSink(android.content.Context p2, boolean p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        androidx.media3.exoplayer.audio.DefaultAudioSink v2_3 = new androidx.media3.exoplayer.audio.DefaultAudioSink$Builder(p2).setEnableFloatOutput(p3).setEnableAudioTrackPlaybackParams(p4).build();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "build(...)");
        return new com.yunke.live.business.director.lanso.player.video.CustomAudioSink(v2_3, this.a, this.b, this.c);
    }

    public void buildVideoRenderers(android.content.Context p10, int p11, androidx.media3.exoplayer.mediacodec.MediaCodecSelector p12, boolean p13, android.os.Handler p14, androidx.media3.exoplayer.video.VideoRendererEventListener p15, long p16, java.util.ArrayList p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "mediaCodecSelector");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "eventHandler");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "eventListener");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "out");
        p18.add(new androidx.media3.exoplayer.video.MediaCodecVideoRenderer(p10, new com.yunke.live.business.director.lanso.player.video.SoftMediaCodecRenderersFactory$buildVideoRenderers$customMediaCodecSelector$1(), p16, p13, p14, p15, 50));
        return;
    }
}
