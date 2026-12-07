package com.yunke.helper.accessibility.chatdetect;
public final enum class ViewportMode extends java.lang.Enum {
    public static final enum com.yunke.helper.accessibility.chatdetect.ViewportMode a;
    public static final enum com.yunke.helper.accessibility.chatdetect.ViewportMode b;
    public static final enum com.yunke.helper.accessibility.chatdetect.ViewportMode c;
    private static final synthetic com.yunke.helper.accessibility.chatdetect.ViewportMode[] d;

    static ViewportMode()
    {
        com.yunke.helper.accessibility.chatdetect.ViewportMode.a = new com.yunke.helper.accessibility.chatdetect.ViewportMode("FOLLOWING_LATEST", 0);
        com.yunke.helper.accessibility.chatdetect.ViewportMode.b = new com.yunke.helper.accessibility.chatdetect.ViewportMode("READING_HISTORY", 1);
        com.yunke.helper.accessibility.chatdetect.ViewportMode.c = new com.yunke.helper.accessibility.chatdetect.ViewportMode("UNKNOWN", 2);
        com.yunke.helper.accessibility.chatdetect.ViewportMode.d = com.yunke.helper.accessibility.chatdetect.ViewportMode.a();
        return;
    }

    private ViewportMode(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    private static final synthetic com.yunke.helper.accessibility.chatdetect.ViewportMode[] a()
    {
        return new com.yunke.helper.accessibility.chatdetect.ViewportMode[] {com.yunke.helper.accessibility.chatdetect.ViewportMode.a, com.yunke.helper.accessibility.chatdetect.ViewportMode.b, com.yunke.helper.accessibility.chatdetect.ViewportMode.c});
    }

    public static com.yunke.helper.accessibility.chatdetect.ViewportMode valueOf(String p1)
    {
        return ((com.yunke.helper.accessibility.chatdetect.ViewportMode) Enum.valueOf(com.yunke.helper.accessibility.chatdetect.ViewportMode, p1));
    }

    public static com.yunke.helper.accessibility.chatdetect.ViewportMode[] values()
    {
        return ((com.yunke.helper.accessibility.chatdetect.ViewportMode[]) com.yunke.helper.accessibility.chatdetect.ViewportMode.d.clone());
    }
}
