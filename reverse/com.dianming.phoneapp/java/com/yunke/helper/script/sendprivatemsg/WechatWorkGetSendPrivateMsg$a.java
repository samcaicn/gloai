package com.yunke.helper.script.sendprivatemsg;
final enum class WechatWorkGetSendPrivateMsg$a extends java.lang.Enum {
    public static final enum com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$a e;
    public static final enum com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$a f;
    public static final enum com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$a g;
    private static final synthetic com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$a[] h;
    private final int a;
    private final String b;
    private final String c;
    private final String d;

    static WechatWorkGetSendPrivateMsg$a()
    {
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$a.e = new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$a("IMAGE", 0, 1, "图片", "3", "3");
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$a.f = new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$a("VIDEO", 1, 2, "视频", "43", "43");
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$a.g = new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$a("FILE", 2, 3, "文件", "49", "49");
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$a.h = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$a.a();
        return;
    }

    private WechatWorkGetSendPrivateMsg$a(String p1, int p2, int p3, String p4, String p5, String p6)
    {
        super(p1, p2);
        super.a = p3;
        super.b = p4;
        super.c = p5;
        super.d = p6;
        return;
    }

    private static final synthetic com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$a[] a()
    {
        return new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$a[] {com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$a.e, com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$a.f, com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$a.g});
    }

    public static com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$a valueOf(String p1)
    {
        return ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$a) Enum.valueOf(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$a, p1));
    }

    public static com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$a[] values()
    {
        return ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$a[]) com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsg$a.h.clone());
    }

    public final int b()
    {
        return this.a;
    }

    public final String c()
    {
        return this.d;
    }

    public final String d()
    {
        return this.b;
    }

    public final String e()
    {
        return this.c;
    }
}
