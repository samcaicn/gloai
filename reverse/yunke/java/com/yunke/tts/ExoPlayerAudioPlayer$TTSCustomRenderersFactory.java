package com.yunke.tts;
public final class ExoPlayerAudioPlayer$TTSCustomRenderersFactory extends androidx.media3.exoplayer.DefaultRenderersFactory {
    public final com.yunke.tts.ITTSAudioPlayer$a a;

    public ExoPlayerAudioPlayer$TTSCustomRenderersFactory(android.content.Context p2, com.yunke.tts.ITTSAudioPlayer$a p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "observer");
        super(p2);
        super.a = p3;
        return;
    }

    public static final synthetic com.yunke.tts.ITTSAudioPlayer$a a(com.yunke.tts.ExoPlayerAudioPlayer$TTSCustomRenderersFactory p0)
    {
        return p0.a;
    }

    public androidx.media3.exoplayer.audio.AudioSink buildAudioSink(android.content.Context p2, boolean p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        androidx.media3.exoplayer.audio.DefaultAudioSink v1_4 = new androidx.media3.exoplayer.audio.DefaultAudioSink$Builder(p2).setEnableFloatOutput(p3).setEnableAudioTrackPlaybackParams(p4).setAudioProcessors(((androidx.media3.common.audio.AudioProcessor[]) new androidx.media3.exoplayer.audio.TeeAudioProcessor[] {new androidx.media3.exoplayer.audio.TeeAudioProcessor(new com.yunke.tts.ExoPlayerAudioPlayer$TTSCustomRenderersFactory$buildAudioSink$1(this))}))).build();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "build(...)");
        return v1_4;
    }
}
