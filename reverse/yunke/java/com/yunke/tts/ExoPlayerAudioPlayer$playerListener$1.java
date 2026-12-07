package com.yunke.tts;
public final class ExoPlayerAudioPlayer$playerListener$1 implements androidx.media3.common.Player$Listener {
    public final synthetic com.yunke.tts.ExoPlayerAudioPlayer a;

    public ExoPlayerAudioPlayer$playerListener$1(com.yunke.tts.ExoPlayerAudioPlayer p1)
    {
        this.a = p1;
        return;
    }

    public void onPlaybackStateChanged(int p3)
    {
        if (p3 == 3) {
            com.yunke.tts.ITTSAudioPlayer$PlayerState v0_7;
            com.yunke.tts.ExoPlayerAudioPlayer v3_4 = this.a;
            com.yunke.tts.ITTSAudioPlayer$PlayerState v0_6 = com.yunke.tts.ExoPlayerAudioPlayer.h(v3_4);
            if (v0_6 == null) {
                v0_7 = 0;
            } else {
                v0_7 = v0_6.getDuration();
            }
            com.yunke.tts.ExoPlayerAudioPlayer.m(v3_4, v0_7);
            if (com.yunke.tts.ExoPlayerAudioPlayer.g(this.a) == com.yunke.tts.ITTSAudioPlayer$PlayerState.PREPARING) {
                com.yunke.tts.ExoPlayerAudioPlayer.n(this.a, com.yunke.tts.ITTSAudioPlayer$PlayerState.PLAYING);
                com.yunke.tts.ExoPlayerAudioPlayer.f(this.a);
            }
        } else {
            if (p3 == 4) {
                com.yunke.tts.ExoPlayerAudioPlayer.n(this.a, com.yunke.tts.ITTSAudioPlayer$PlayerState.STOPPED);
                com.yunke.tts.ExoPlayerAudioPlayer.f(this.a);
                com.yunke.tts.ExoPlayerAudioPlayer v3_8 = com.yunke.tts.ExoPlayerAudioPlayer.i(this.a);
                if (v3_8 != null) {
                    v3_8.invoke(Boolean.TRUE);
                }
                com.yunke.tts.ExoPlayerAudioPlayer.o(this.a, 0);
                return;
            }
        }
        return;
    }

    public void onPlayerError(androidx.media3.common.PlaybackException p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "error");
        com.yunke.tts.ExoPlayerAudioPlayer.n(this.a, com.yunke.tts.ITTSAudioPlayer$PlayerState.ERROR);
        com.yunke.tts.ExoPlayerAudioPlayer.f(this.a);
        int v2_5 = com.yunke.tts.ExoPlayerAudioPlayer.i(this.a);
        if (v2_5 != 0) {
            v2_5.invoke(Boolean.FALSE);
        }
        com.yunke.tts.ExoPlayerAudioPlayer.o(this.a, 0);
        return;
    }
}
