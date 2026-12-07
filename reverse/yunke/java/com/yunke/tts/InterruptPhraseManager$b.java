package com.yunke.tts;
public abstract synthetic class InterruptPhraseManager$b {
    public static final synthetic int[] a;

    static InterruptPhraseManager$b()
    {
        int[] v0_2 = new int[com.yunke.tts.SuffixType.values().length];
        com.yunke.tts.SuffixType.CUSTOM.ordinal()[int v1_2] = 1;
        try {
            com.yunke.tts.SuffixType.NONE.ordinal()[int v1_0] = 2;
        } catch (NoSuchFieldError) {
        }
        com.yunke.tts.InterruptPhraseManager$b.a = v0_2;
        return;
    }
}
