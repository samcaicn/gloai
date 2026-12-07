package com.yunke.tts;
public abstract synthetic class PlaybackController$requestInterrupt$1$a {
    public static final synthetic int[] a;

    static PlaybackController$requestInterrupt$1$a()
    {
        int[] v0_2 = new int[com.yunke.tts.InterruptPriority.values().length];
        try {
            com.yunke.tts.InterruptPriority.IMMEDIATE.ordinal()[int v1_1] = 1;
        } catch (NoSuchFieldError) {
        }
        com.yunke.tts.PlaybackController$requestInterrupt$1$a.a = v0_2;
        return;
    }
}
