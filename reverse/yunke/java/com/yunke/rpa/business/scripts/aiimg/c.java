package com.yunke.rpa.business.scripts.aiimg;
public abstract synthetic class c {
    public static final synthetic int[] a;

    static c()
    {
        int[] v0_2 = new int[com.yunke.rpa.business.scripts.aiimg.TextMatchMode.values().length];
        com.yunke.rpa.business.scripts.aiimg.TextMatchMode.EQUALS.ordinal()[int v1_8] = 1;
        com.yunke.rpa.business.scripts.aiimg.TextMatchMode.CONTAINS.ordinal()[int v1_0] = 2;
        com.yunke.rpa.business.scripts.aiimg.TextMatchMode.STARTS_WITH.ordinal()[int v1_2] = 3;
        com.yunke.rpa.business.scripts.aiimg.TextMatchMode.ENDS_WITH.ordinal()[int v1_4] = 4;
        try {
            com.yunke.rpa.business.scripts.aiimg.TextMatchMode.MATCHES.ordinal()[int v1_6] = 5;
        } catch (NoSuchFieldError) {
        }
        com.yunke.rpa.business.scripts.aiimg.c.a = v0_2;
        return;
    }
}
