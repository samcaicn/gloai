package com.yunke.live.business.director.lanso.player.video;
public final class CustomRenderersFactory extends androidx.media3.exoplayer.DefaultRenderersFactory {
    public final j4.p a;
    public final j4.l b;
    public final j4.p c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final boolean g;
    public int h;
    public com.yunke.live.business.director.lanso.player.video.SpeakerDelayAudioProcessor i;
    public com.yunke.live.business.hook.audio.PcmDelayLine j;

    public CustomRenderersFactory(android.content.Context p2, j4.p p3, j4.l p4, j4.p p5, boolean p6, boolean p7, int p8, boolean p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onConfigCallback");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onFrameOutCallback");
        super(p2);
        super.a = p3;
        super.b = p4;
        super.c = p5;
        super.d = p6;
        super.e = p7;
        super.f = p8;
        super.g = p9;
        super.h = 44100;
        return;
    }

    public synthetic CustomRenderersFactory(android.content.Context p10, j4.p p11, j4.l p12, j4.p p13, boolean p14, boolean p15, int p16, boolean p17, int p18, kotlin.jvm.internal.DefaultConstructorMarker p19)
    {
        if ((p18 & 8) != 0) {
            p13 = 0;
        }
        boolean v5;
        if ((p18 & 16) == 0) {
            v5 = p14;
        } else {
            v5 = 1;
        }
        boolean v6;
        if ((p18 & 32) == 0) {
            v6 = p15;
        } else {
            v6 = 0;
        }
        int v7;
        if ((p18 & 64) == 0) {
            v7 = p16;
        } else {
            v7 = 0;
        }
        android.content.Context v1_2;
        com.yunke.live.business.director.lanso.player.video.CustomRenderersFactory v0_1;
        j4.p v2;
        boolean v8;
        j4.l v3;
        if ((p18 & 128) == 0) {
            v8 = p17;
            v0_1 = this;
            v1_2 = p10;
            v2 = p11;
            v3 = p12;
        } else {
            v8 = 0;
            v0_1 = this;
            v2 = p11;
            v3 = p12;
            v1_2 = p10;
        }
        v0_1(v1_2, v2, v3, p13, v5, v6, v7, v8);
        return;
    }

    public static synthetic java.util.List a(String p0, boolean p1, boolean p2)
    {
        return com.yunke.live.business.director.lanso.player.video.CustomRenderersFactory.g(p0, p1, p2);
    }

    public static final synthetic com.yunke.live.business.hook.audio.PcmDelayLine b(com.yunke.live.business.director.lanso.player.video.CustomRenderersFactory p0)
    {
        return p0.j;
    }

    public static final synthetic j4.p c(com.yunke.live.business.director.lanso.player.video.CustomRenderersFactory p0)
    {
        return p0.a;
    }

    public static final synthetic j4.l d(com.yunke.live.business.director.lanso.player.video.CustomRenderersFactory p0)
    {
        return p0.b;
    }

    public static final synthetic boolean e(com.yunke.live.business.director.lanso.player.video.CustomRenderersFactory p0)
    {
        return p0.d;
    }

    public static final synthetic void f(com.yunke.live.business.director.lanso.player.video.CustomRenderersFactory p0, int p1)
    {
        p0.h = p1;
        return;
    }

    public static final java.util.List g(String p1, boolean p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "mimeType");
        java.util.Iterator v1_1 = androidx.media3.exoplayer.mediacodec.MediaCodecUtil.getDecoderInfos(p1, p2, p3);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getDecoderInfos(...)");
        java.util.ArrayList v2_3 = new java.util.ArrayList();
        java.util.Iterator v1_2 = v1_1.iterator();
        while (v1_2.hasNext()) {
            Object v3_2 = v1_2.next();
            if (!((androidx.media3.exoplayer.mediacodec.MediaCodecInfo) v3_2).hardwareAccelerated) {
                v2_3.add(v3_2);
            }
        }
        return v2_3;
    }

    public androidx.media3.exoplayer.audio.AudioSink buildAudioSink(android.content.Context p2, boolean p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        androidx.media3.exoplayer.audio.DefaultAudioSink$Builder v2_2 = new androidx.media3.exoplayer.audio.DefaultAudioSink$Builder(p2).setEnableFloatOutput(p3).setEnableAudioTrackPlaybackParams(p4);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "setEnableAudioTrackPlaybackParams(...)");
        if (this.d) {
            java.util.ArrayList v3_3 = new java.util.ArrayList();
            if (this.g) {
                androidx.media3.exoplayer.audio.TeeAudioProcessor v4_3 = new com.yunke.live.business.director.lanso.player.video.SpeakerDelayAudioProcessor(this.f);
                v3_3.add(v4_3);
                this.i = v4_3;
                this.j = new com.yunke.live.business.hook.audio.PcmDelayLine(this.f);
            }
            v3_3.add(new androidx.media3.exoplayer.audio.TeeAudioProcessor(new com.yunke.live.business.director.lanso.player.video.CustomRenderersFactory$buildAudioSink$2(this)));
            androidx.media3.common.audio.AudioProcessor[] v1_2 = new androidx.media3.common.audio.AudioProcessor[0];
            v2_2.setAudioProcessors(((androidx.media3.common.audio.AudioProcessor[]) v3_3.toArray(v1_2)));
        }
        return v2_2.build();
    }

    public void buildVideoRenderers(android.content.Context p12, int p13, androidx.media3.exoplayer.mediacodec.MediaCodecSelector p14, boolean p15, android.os.Handler p16, androidx.media3.exoplayer.video.VideoRendererEventListener p17, long p18, java.util.ArrayList p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "mediaCodecSelector");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "eventHandler");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "eventListener");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "out");
        if (!this.e) {
            super.buildVideoRenderers(p12, p13, p14, p15, p16, p17, p18, p20);
            return;
        } else {
            p20.add(new androidx.media3.exoplayer.video.MediaCodecVideoRenderer(p12, new com.yunke.live.business.director.lanso.player.video.a(), p18, p15, p16, p17, 50));
            return;
        }
    }

    public final int h()
    {
        int v0_1 = this.i;
        if (v0_1 == 0) {
            return 0;
        } else {
            return v0_1.e();
        }
    }

    public final void i(int p2)
    {
        com.yunke.live.business.director.lanso.player.video.SpeakerDelayAudioProcessor v0 = this.i;
        if (v0 != null) {
            v0.g(p2);
        }
        com.yunke.live.business.hook.audio.PcmDelayLine v1_1 = this.j;
        if (v1_1 != null) {
            v1_1.setDelayMs(p2);
        }
        return;
    }
}
