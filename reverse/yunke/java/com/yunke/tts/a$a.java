package com.yunke.tts;
public abstract synthetic class a$a {
    public static final synthetic int[] a;
    public static final synthetic int[] b;

    static a$a()
    {
        int[] v0_2 = new int[com.yunke.tts.PrefixType.values().length];
        com.yunke.tts.PrefixType.CUSTOM.ordinal()[int v2_1] = 1;
        com.yunke.tts.PrefixType.THANK_USER.ordinal()[int v3_1] = 2;
        com.yunke.tts.PrefixType.ANSWER_QUESTION.ordinal()[int v4_1] = 3;
        com.yunke.tts.PrefixType.WAIT_A_MOMENT.ordinal()[int v5_1] = 4;
        com.yunke.tts.PrefixType.GREETING.ordinal()[int v6_1] = 5;
        com.yunke.tts.PrefixType.RECEIVED.ordinal()[int v7_1] = 6;
        try {
            com.yunke.tts.PrefixType.GOOD_QUESTION.ordinal()[int v8_1] = 7;
        } catch (NoSuchFieldError) {
        }
        com.yunke.tts.a$a.a = v0_2;
        int[] v0_5 = new int[com.yunke.tts.SuffixType.values().length];
        com.yunke.tts.SuffixType.CUSTOM.ordinal()[int v8_3] = 1;
        com.yunke.tts.SuffixType.NONE.ordinal()[int v1_2] = 2;
        com.yunke.tts.SuffixType.CONTINUE_SCRIPT.ordinal()[int v1_4] = 3;
        com.yunke.tts.SuffixType.BACK_TO_TOPIC.ordinal()[int v1_6] = 4;
        com.yunke.tts.SuffixType.NEXT_TOPIC.ordinal()[int v1_8] = 5;
        com.yunke.tts.SuffixType.THANKS.ordinal()[int v1_10] = 6;
        try {
            com.yunke.tts.SuffixType.HOPE_HELPFUL.ordinal()[int v1_12] = 7;
        } catch (NoSuchFieldError) {
        }
        com.yunke.tts.a$a.b = v0_5;
        return;
    }
}
