package com.yunke.helper.ui.aitalk.repository;
public final enum class AITalkRepository$MockMode extends java.lang.Enum {
    public static final enum com.yunke.helper.ui.aitalk.repository.AITalkRepository$MockMode a;
    public static final enum com.yunke.helper.ui.aitalk.repository.AITalkRepository$MockMode b;
    public static final enum com.yunke.helper.ui.aitalk.repository.AITalkRepository$MockMode c;
    private static final synthetic com.yunke.helper.ui.aitalk.repository.AITalkRepository$MockMode[] d;

    static AITalkRepository$MockMode()
    {
        com.yunke.helper.ui.aitalk.repository.AITalkRepository$MockMode.a = new com.yunke.helper.ui.aitalk.repository.AITalkRepository$MockMode("NORMAL", 0);
        com.yunke.helper.ui.aitalk.repository.AITalkRepository$MockMode.b = new com.yunke.helper.ui.aitalk.repository.AITalkRepository$MockMode("EMPTY", 1);
        com.yunke.helper.ui.aitalk.repository.AITalkRepository$MockMode.c = new com.yunke.helper.ui.aitalk.repository.AITalkRepository$MockMode("ERROR", 2);
        com.yunke.helper.ui.aitalk.repository.AITalkRepository$MockMode.d = com.yunke.helper.ui.aitalk.repository.AITalkRepository$MockMode.a();
        return;
    }

    private AITalkRepository$MockMode(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    private static final synthetic com.yunke.helper.ui.aitalk.repository.AITalkRepository$MockMode[] a()
    {
        return new com.yunke.helper.ui.aitalk.repository.AITalkRepository$MockMode[] {com.yunke.helper.ui.aitalk.repository.AITalkRepository$MockMode.a, com.yunke.helper.ui.aitalk.repository.AITalkRepository$MockMode.b, com.yunke.helper.ui.aitalk.repository.AITalkRepository$MockMode.c});
    }

    public static com.yunke.helper.ui.aitalk.repository.AITalkRepository$MockMode valueOf(String p1)
    {
        return ((com.yunke.helper.ui.aitalk.repository.AITalkRepository$MockMode) Enum.valueOf(com.yunke.helper.ui.aitalk.repository.AITalkRepository$MockMode, p1));
    }

    public static com.yunke.helper.ui.aitalk.repository.AITalkRepository$MockMode[] values()
    {
        return ((com.yunke.helper.ui.aitalk.repository.AITalkRepository$MockMode[]) com.yunke.helper.ui.aitalk.repository.AITalkRepository$MockMode.d.clone());
    }
}
