package com.yunke.helper.enums;
public final enum class HomeIntelligentAssistantFunctionType extends java.lang.Enum {
    public static final enum com.yunke.helper.enums.HomeIntelligentAssistantFunctionType c;
    public static final enum com.yunke.helper.enums.HomeIntelligentAssistantFunctionType d;
    public static final enum com.yunke.helper.enums.HomeIntelligentAssistantFunctionType e;
    public static final enum com.yunke.helper.enums.HomeIntelligentAssistantFunctionType f;
    public static final enum com.yunke.helper.enums.HomeIntelligentAssistantFunctionType g;
    public static final enum com.yunke.helper.enums.HomeIntelligentAssistantFunctionType h;
    public static final enum com.yunke.helper.enums.HomeIntelligentAssistantFunctionType i;
    public static final enum com.yunke.helper.enums.HomeIntelligentAssistantFunctionType j;
    public static final enum com.yunke.helper.enums.HomeIntelligentAssistantFunctionType k;
    public static final enum com.yunke.helper.enums.HomeIntelligentAssistantFunctionType l;
    public static final enum com.yunke.helper.enums.HomeIntelligentAssistantFunctionType m;
    private static final synthetic com.yunke.helper.enums.HomeIntelligentAssistantFunctionType[] n;
    private final String a;
    private final int b;

    static HomeIntelligentAssistantFunctionType()
    {
        com.yunke.helper.enums.HomeIntelligentAssistantFunctionType.c = new com.yunke.helper.enums.HomeIntelligentAssistantFunctionType("SMART_REPLY", 0, "智能回复", 2131232257);
        com.yunke.helper.enums.HomeIntelligentAssistantFunctionType.d = new com.yunke.helper.enums.HomeIntelligentAssistantFunctionType("SOCIAL_INTERACTION", 1, "朋友圈互动", 2131232258);
        com.yunke.helper.enums.HomeIntelligentAssistantFunctionType.e = new com.yunke.helper.enums.HomeIntelligentAssistantFunctionType("PORTRAIT_ANALYSIS", 2, "画像分析", 2131232252);
        com.yunke.helper.enums.HomeIntelligentAssistantFunctionType.f = new com.yunke.helper.enums.HomeIntelligentAssistantFunctionType("AUTO_GREETING", 3, "自动打招呼", 2131232241);
        com.yunke.helper.enums.HomeIntelligentAssistantFunctionType.g = new com.yunke.helper.enums.HomeIntelligentAssistantFunctionType("WECHAT_GROWTH", 4, "微信成长", 2131232263);
        com.yunke.helper.enums.HomeIntelligentAssistantFunctionType.h = new com.yunke.helper.enums.HomeIntelligentAssistantFunctionType("RED_BOOK_GROWTH", 5, "小红书成长", 2131232254);
        com.yunke.helper.enums.HomeIntelligentAssistantFunctionType.i = new com.yunke.helper.enums.HomeIntelligentAssistantFunctionType("DY_GROWTH", 6, "抖音成长", 2131232245);
        com.yunke.helper.enums.HomeIntelligentAssistantFunctionType.j = new com.yunke.helper.enums.HomeIntelligentAssistantFunctionType("DY_FOLLOW", 7, "AI账号运营", 2131232244);
        com.yunke.helper.enums.HomeIntelligentAssistantFunctionType.k = new com.yunke.helper.enums.HomeIntelligentAssistantFunctionType("WX_VIDEO_COMMENT", 8, "视频号互动", 2131232560);
        com.yunke.helper.enums.HomeIntelligentAssistantFunctionType.l = new com.yunke.helper.enums.HomeIntelligentAssistantFunctionType("TIKTOK_VIDEO_COMMENT", 9, "抖音评论互动", 2131232516);
        com.yunke.helper.enums.HomeIntelligentAssistantFunctionType.m = new com.yunke.helper.enums.HomeIntelligentAssistantFunctionType("XHS_VIDEO_COMMENT", 10, "小红书评论互动", 2131232597);
        com.yunke.helper.enums.HomeIntelligentAssistantFunctionType.n = com.yunke.helper.enums.HomeIntelligentAssistantFunctionType.a();
        return;
    }

    private HomeIntelligentAssistantFunctionType(String p1, int p2, String p3, int p4)
    {
        super(p1, p2);
        super.a = p3;
        super.b = p4;
        return;
    }

    private static final synthetic com.yunke.helper.enums.HomeIntelligentAssistantFunctionType[] a()
    {
        com.yunke.helper.enums.HomeIntelligentAssistantFunctionType v2 = com.yunke.helper.enums.HomeIntelligentAssistantFunctionType.e;
        com.yunke.helper.enums.HomeIntelligentAssistantFunctionType v4 = com.yunke.helper.enums.HomeIntelligentAssistantFunctionType.g;
        com.yunke.helper.enums.HomeIntelligentAssistantFunctionType v6 = com.yunke.helper.enums.HomeIntelligentAssistantFunctionType.i;
        com.yunke.helper.enums.HomeIntelligentAssistantFunctionType v8 = com.yunke.helper.enums.HomeIntelligentAssistantFunctionType.k;
        return new com.yunke.helper.enums.HomeIntelligentAssistantFunctionType[] {com.yunke.helper.enums.HomeIntelligentAssistantFunctionType.c, com.yunke.helper.enums.HomeIntelligentAssistantFunctionType.m});
    }

    public static com.yunke.helper.enums.HomeIntelligentAssistantFunctionType valueOf(String p1)
    {
        return ((com.yunke.helper.enums.HomeIntelligentAssistantFunctionType) Enum.valueOf(com.yunke.helper.enums.HomeIntelligentAssistantFunctionType, p1));
    }

    public static com.yunke.helper.enums.HomeIntelligentAssistantFunctionType[] values()
    {
        return ((com.yunke.helper.enums.HomeIntelligentAssistantFunctionType[]) com.yunke.helper.enums.HomeIntelligentAssistantFunctionType.n.clone());
    }

    public final String b()
    {
        return this.a;
    }

    public final int c()
    {
        return this.b;
    }
}
