package com.yunke.tts;
public abstract synthetic class PlaybackController$a {
    public static final synthetic int[] a;
    public static final synthetic int[] b;

    static PlaybackController$a()
    {
        int[] v0_5 = new int[com.yunke.tts.TTSConfig$InterruptTransitionMode.values().length];
        com.yunke.tts.TTSConfig$InterruptTransitionMode.NATURAL.ordinal()[int v2_2] = 1;
        try {
            com.yunke.tts.TTSConfig$InterruptTransitionMode.IMMEDIATE.ordinal()[int v3_1] = 2;
        } catch (NoSuchFieldError) {
        }
        com.yunke.tts.PlaybackController$a.a = v0_5;
        int[] v0_3 = new int[com.yunke.tts.InterruptPriority.values().length];
        com.yunke.tts.InterruptPriority.AFTER_SENTENCE.ordinal()[int v3_3] = 1;
        com.yunke.tts.InterruptPriority.AFTER_PARAGRAPH.ordinal()[int v1_1] = 2;
        try {
            com.yunke.tts.InterruptPriority.IMMEDIATE.ordinal()[int v1_3] = 3;
        } catch (NoSuchFieldError) {
        }
        com.yunke.tts.PlaybackController$a.b = v0_3;
        return;
    }
}
