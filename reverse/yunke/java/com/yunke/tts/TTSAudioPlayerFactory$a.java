package com.yunke.tts;
public abstract synthetic class TTSAudioPlayerFactory$a {
    public static final synthetic int[] a;

    static TTSAudioPlayerFactory$a()
    {
        int[] v0_2 = new int[com.yunke.tts.TTSAudioPlayerFactory$PlayerType.values().length];
        com.yunke.tts.TTSAudioPlayerFactory$PlayerType.AUDIO_TRACK.ordinal()[int v1_2] = 1;
        try {
            com.yunke.tts.TTSAudioPlayerFactory$PlayerType.EXO_PLAYER.ordinal()[int v1_0] = 2;
        } catch (NoSuchFieldError) {
        }
        com.yunke.tts.TTSAudioPlayerFactory$a.a = v0_2;
        return;
    }
}
