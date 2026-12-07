package com.yunke.helper.script.wechat;
final enum class WechatMassTextingScript$a extends java.lang.Enum {
    public static final enum com.yunke.helper.script.wechat.WechatMassTextingScript$a a;
    public static final enum com.yunke.helper.script.wechat.WechatMassTextingScript$a b;
    public static final enum com.yunke.helper.script.wechat.WechatMassTextingScript$a c;
    private static final synthetic com.yunke.helper.script.wechat.WechatMassTextingScript$a[] d;

    static WechatMassTextingScript$a()
    {
        com.yunke.helper.script.wechat.WechatMassTextingScript$a.a = new com.yunke.helper.script.wechat.WechatMassTextingScript$a("None", 0);
        com.yunke.helper.script.wechat.WechatMassTextingScript$a.b = new com.yunke.helper.script.wechat.WechatMassTextingScript$a("LimitExceeded", 1);
        com.yunke.helper.script.wechat.WechatMassTextingScript$a.c = new com.yunke.helper.script.wechat.WechatMassTextingScript$a("EmptyLabel", 2);
        com.yunke.helper.script.wechat.WechatMassTextingScript$a.d = com.yunke.helper.script.wechat.WechatMassTextingScript$a.a();
        return;
    }

    private WechatMassTextingScript$a(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    private static final synthetic com.yunke.helper.script.wechat.WechatMassTextingScript$a[] a()
    {
        return new com.yunke.helper.script.wechat.WechatMassTextingScript$a[] {com.yunke.helper.script.wechat.WechatMassTextingScript$a.a, com.yunke.helper.script.wechat.WechatMassTextingScript$a.b, com.yunke.helper.script.wechat.WechatMassTextingScript$a.c});
    }

    public static com.yunke.helper.script.wechat.WechatMassTextingScript$a valueOf(String p1)
    {
        return ((com.yunke.helper.script.wechat.WechatMassTextingScript$a) Enum.valueOf(com.yunke.helper.script.wechat.WechatMassTextingScript$a, p1));
    }

    public static com.yunke.helper.script.wechat.WechatMassTextingScript$a[] values()
    {
        return ((com.yunke.helper.script.wechat.WechatMassTextingScript$a[]) com.yunke.helper.script.wechat.WechatMassTextingScript$a.d.clone());
    }
}
