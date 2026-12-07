package com.yunke.earphonehub;
public final class AudioFormat {
    public static final com.yunke.earphonehub.AudioFormat INSTANCE = None;
    public static final int PCM16 = 1;

    static AudioFormat()
    {
        com.yunke.earphonehub.AudioFormat.INSTANCE = new com.yunke.earphonehub.AudioFormat();
        return;
    }

    private AudioFormat()
    {
        return;
    }
}
