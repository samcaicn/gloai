package com.yunke.tts;
public final class ExoPlayerAudioPlayer$TTSCustomRenderersFactory$buildAudioSink$1 implements androidx.media3.exoplayer.audio.TeeAudioProcessor$AudioBufferSink {
    public final synthetic com.yunke.tts.ExoPlayerAudioPlayer$TTSCustomRenderersFactory a;

    public ExoPlayerAudioPlayer$TTSCustomRenderersFactory$buildAudioSink$1(com.yunke.tts.ExoPlayerAudioPlayer$TTSCustomRenderersFactory p1)
    {
        this.a = p1;
        return;
    }

    public void flush(int p1, int p2, int p3)
    {
        com.yunke.tts.ExoPlayerAudioPlayer$TTSCustomRenderersFactory.a(this.a).b(p1, p2);
        return;
    }

    public void handleBuffer(java.nio.ByteBuffer p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "buffer");
        if (p2.hasRemaining()) {
            byte[] v0_3 = new byte[p2.remaining()];
            p2.get(v0_3);
            com.yunke.tts.ExoPlayerAudioPlayer$TTSCustomRenderersFactory.a(this.a).a(v0_3);
            return;
        } else {
            return;
        }
    }
}
