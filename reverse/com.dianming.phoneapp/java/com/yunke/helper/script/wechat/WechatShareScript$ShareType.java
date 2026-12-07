package com.yunke.helper.script.wechat;
public final enum class WechatShareScript$ShareType extends java.lang.Enum {
    public static final enum com.yunke.helper.script.wechat.WechatShareScript$ShareType b;
    public static final enum com.yunke.helper.script.wechat.WechatShareScript$ShareType c;
    public static final enum com.yunke.helper.script.wechat.WechatShareScript$ShareType d;
    public static final enum com.yunke.helper.script.wechat.WechatShareScript$ShareType e;
    public static final enum com.yunke.helper.script.wechat.WechatShareScript$ShareType f;
    private static final synthetic com.yunke.helper.script.wechat.WechatShareScript$ShareType[] g;
    private final String a;

    static WechatShareScript$ShareType()
    {
        com.yunke.helper.script.wechat.WechatShareScript$ShareType.b = new com.yunke.helper.script.wechat.WechatShareScript$ShareType("TEXT", 0, "text/plain");
        com.yunke.helper.script.wechat.WechatShareScript$ShareType.c = new com.yunke.helper.script.wechat.WechatShareScript$ShareType("IMAGE", 1, "image/*");
        com.yunke.helper.script.wechat.WechatShareScript$ShareType.d = new com.yunke.helper.script.wechat.WechatShareScript$ShareType("AUDIO", 2, "audio/*");
        com.yunke.helper.script.wechat.WechatShareScript$ShareType.e = new com.yunke.helper.script.wechat.WechatShareScript$ShareType("VIDEO", 3, "video/*");
        com.yunke.helper.script.wechat.WechatShareScript$ShareType.f = new com.yunke.helper.script.wechat.WechatShareScript$ShareType("FILE", 4, "*/*");
        com.yunke.helper.script.wechat.WechatShareScript$ShareType.g = com.yunke.helper.script.wechat.WechatShareScript$ShareType.a();
        return;
    }

    private WechatShareScript$ShareType(String p1, int p2, String p3)
    {
        super(p1, p2);
        super.a = p3;
        return;
    }

    private static final synthetic com.yunke.helper.script.wechat.WechatShareScript$ShareType[] a()
    {
        return new com.yunke.helper.script.wechat.WechatShareScript$ShareType[] {com.yunke.helper.script.wechat.WechatShareScript$ShareType.b, com.yunke.helper.script.wechat.WechatShareScript$ShareType.c, com.yunke.helper.script.wechat.WechatShareScript$ShareType.d, com.yunke.helper.script.wechat.WechatShareScript$ShareType.e, com.yunke.helper.script.wechat.WechatShareScript$ShareType.f});
    }

    public static com.yunke.helper.script.wechat.WechatShareScript$ShareType valueOf(String p1)
    {
        return ((com.yunke.helper.script.wechat.WechatShareScript$ShareType) Enum.valueOf(com.yunke.helper.script.wechat.WechatShareScript$ShareType, p1));
    }

    public static com.yunke.helper.script.wechat.WechatShareScript$ShareType[] values()
    {
        return ((com.yunke.helper.script.wechat.WechatShareScript$ShareType[]) com.yunke.helper.script.wechat.WechatShareScript$ShareType.g.clone());
    }

    public final String b()
    {
        return this.a;
    }
}
