package com.yunke.helper.assistreply.session;
public final enum class ScreenType extends java.lang.Enum {
    public static final enum com.yunke.helper.assistreply.session.ScreenType a;
    public static final enum com.yunke.helper.assistreply.session.ScreenType b;
    public static final enum com.yunke.helper.assistreply.session.ScreenType c;
    public static final enum com.yunke.helper.assistreply.session.ScreenType d;
    private static final synthetic com.yunke.helper.assistreply.session.ScreenType[] e;

    static ScreenType()
    {
        com.yunke.helper.assistreply.session.ScreenType.a = new com.yunke.helper.assistreply.session.ScreenType("WECHAT_CHAT", 0);
        com.yunke.helper.assistreply.session.ScreenType.b = new com.yunke.helper.assistreply.session.ScreenType("WECHAT_OTHER", 1);
        com.yunke.helper.assistreply.session.ScreenType.c = new com.yunke.helper.assistreply.session.ScreenType("OTHER", 2);
        com.yunke.helper.assistreply.session.ScreenType.d = new com.yunke.helper.assistreply.session.ScreenType("UNKNOWN", 3);
        com.yunke.helper.assistreply.session.ScreenType.e = com.yunke.helper.assistreply.session.ScreenType.a();
        return;
    }

    private ScreenType(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    private static final synthetic com.yunke.helper.assistreply.session.ScreenType[] a()
    {
        return new com.yunke.helper.assistreply.session.ScreenType[] {com.yunke.helper.assistreply.session.ScreenType.a, com.yunke.helper.assistreply.session.ScreenType.b, com.yunke.helper.assistreply.session.ScreenType.c, com.yunke.helper.assistreply.session.ScreenType.d});
    }

    public static com.yunke.helper.assistreply.session.ScreenType valueOf(String p1)
    {
        return ((com.yunke.helper.assistreply.session.ScreenType) Enum.valueOf(com.yunke.helper.assistreply.session.ScreenType, p1));
    }

    public static com.yunke.helper.assistreply.session.ScreenType[] values()
    {
        return ((com.yunke.helper.assistreply.session.ScreenType[]) com.yunke.helper.assistreply.session.ScreenType.e.clone());
    }
}
