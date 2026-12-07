package com.yunke.rpa.ai;
public final synthetic class ScreenTextDetectionUtil$WhenMappings {
    public static final synthetic int[] a;

    static ScreenTextDetectionUtil$WhenMappings()
    {
        int[] v0_2 = new int[com.yunke.rpa.ai.TextMatchMode.values().length];
        com.yunke.rpa.ai.TextMatchMode.EQUALS.ordinal()[int v1_8] = 1;
        com.yunke.rpa.ai.TextMatchMode.CONTAINS.ordinal()[int v1_0] = 2;
        com.yunke.rpa.ai.TextMatchMode.STARTS_WITH.ordinal()[int v1_2] = 3;
        com.yunke.rpa.ai.TextMatchMode.ENDS_WITH.ordinal()[int v1_4] = 4;
        try {
            com.yunke.rpa.ai.TextMatchMode.MATCHES.ordinal()[int v1_6] = 5;
        } catch (NoSuchFieldError) {
        }
        com.yunke.rpa.ai.ScreenTextDetectionUtil$WhenMappings.a = v0_2;
        return;
    }
}
