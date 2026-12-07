package com.yunke.helper.script.sendprivatemsg;
final enum class WechatWorkGetSendPrivateMsgSuspend$a extends java.lang.Enum {
    public static final enum com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a e;
    public static final enum com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a f;
    public static final enum com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a g;
    private static final synthetic com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a[] h;
    private final int a;
    private final String b;
    private final String c;
    private final String d;

    static WechatWorkGetSendPrivateMsgSuspend$a()
    {
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a.e = new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a("IMAGE", 0, 1, "图片", "3", "3");
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a.f = new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a("VIDEO", 1, 2, "视频", "43", "43");
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a.g = new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a("FILE", 2, 3, "文件", "49", "49");
        com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a.h = com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a.a();
        return;
    }

    private WechatWorkGetSendPrivateMsgSuspend$a(String p1, int p2, int p3, String p4, String p5, String p6)
    {
        super(p1, p2);
        super.a = p3;
        super.b = p4;
        super.c = p5;
        super.d = p6;
        return;
    }

    private static final synthetic com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a[] a()
    {
        return new com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a[] {com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a.e, com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a.f, com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a.g});
    }

    public static com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a valueOf(String p1)
    {
        return ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a) Enum.valueOf(com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a, p1));
    }

    public static com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a[] values()
    {
        return ((com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a[]) com.yunke.helper.script.sendprivatemsg.WechatWorkGetSendPrivateMsgSuspend$a.h.clone());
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
