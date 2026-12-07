package com.yunke.tts;
public final class TTSAudioPlayerFactory {
    public static final com.yunke.tts.TTSAudioPlayerFactory a;

    static TTSAudioPlayerFactory()
    {
        com.yunke.tts.TTSAudioPlayerFactory.a = new com.yunke.tts.TTSAudioPlayerFactory();
        return;
    }

    private TTSAudioPlayerFactory()
    {
        return;
    }

    public final kotlin.Pair a(android.content.Context p8, String p9, String p10, int p11, int p12, com.yunke.tts.ITTSAudioPlayer$a p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "scriptFormat");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "interruptFormat");
        return new kotlin.Pair(this.c(p8, p9, p11, p12, p13), this.c(p8, p10, p11, p12, p13));
    }

    public final com.yunke.tts.ITTSAudioPlayer b(android.content.Context p1, com.yunke.tts.TTSAudioPlayerFactory$PlayerType p2, int p3, int p4, com.yunke.tts.ITTSAudioPlayer$a p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "preferredType");
        kotlin.NoWhenBranchMatchedException v0_6 = com.yunke.tts.TTSAudioPlayerFactory$a.a[p2.ordinal()];
        if (v0_6 == 1) {
            kotlin.NoWhenBranchMatchedException v0_1 = new com.yunke.tts.TTSAudioPlayer;
            v0_1(p3, p4, p5);
            return v0_1;
        } else {
            if (v0_6 != 2) {
                kotlin.NoWhenBranchMatchedException v0_2 = new kotlin.NoWhenBranchMatchedException;
                v0_2();
                throw v0_2;
            } else {
                kotlin.NoWhenBranchMatchedException v0_3 = new com.yunke.tts.ExoPlayerAudioPlayer;
                v0_3(p1, p5);
                return v0_3;
            }
        }
    }

    public final com.yunke.tts.ITTSAudioPlayer c(android.content.Context p7, String p8, int p9, int p10, com.yunke.tts.ITTSAudioPlayer$a p11)
    {
        com.yunke.tts.TTSAudioPlayerFactory$PlayerType v8_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "format");
        com.yunke.tts.TTSAudioPlayerFactory$PlayerType v8_3 = p8.toLowerCase(java.util.Locale.ROOT);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_3, "toLowerCase(...)");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v8_3, "pcm")) {
            v8_2 = com.yunke.tts.TTSAudioPlayerFactory$PlayerType.EXO_PLAYER;
        } else {
            v8_2 = com.yunke.tts.TTSAudioPlayerFactory$PlayerType.AUDIO_TRACK;
        }
        return this.b(p7, v8_2, p9, p10, p11);
    }
}
