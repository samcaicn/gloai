package com.yunke.api.live.model;
public final enum class LivePlatform extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.api.live.model.LivePlatform[] $VALUES;
    public static final enum com.yunke.api.live.model.LivePlatform CUSTOM;
    public static final enum com.yunke.api.live.model.LivePlatform DY;
    public static final enum com.yunke.api.live.model.LivePlatform FACEBOOK;
    public static final enum com.yunke.api.live.model.LivePlatform KS;
    public static final enum com.yunke.api.live.model.LivePlatform LAZADA;
    public static final enum com.yunke.api.live.model.LivePlatform MT;
    public static final enum com.yunke.api.live.model.LivePlatform PDD;
    public static final enum com.yunke.api.live.model.LivePlatform SHOPEE;
    public static final enum com.yunke.api.live.model.LivePlatform TB;
    public static final enum com.yunke.api.live.model.LivePlatform TEST;
    public static final enum com.yunke.api.live.model.LivePlatform TIKTOK;
    public static final enum com.yunke.api.live.model.LivePlatform WX_VIDEO;
    public static final enum com.yunke.api.live.model.LivePlatform XHS;
    private final String nameStr;
    private final int value;

    private static final synthetic com.yunke.api.live.model.LivePlatform[] $values()
    {
        com.yunke.api.live.model.LivePlatform v2 = com.yunke.api.live.model.LivePlatform.XHS;
        com.yunke.api.live.model.LivePlatform v4 = com.yunke.api.live.model.LivePlatform.PDD;
        com.yunke.api.live.model.LivePlatform v6 = com.yunke.api.live.model.LivePlatform.MT;
        com.yunke.api.live.model.LivePlatform v8 = com.yunke.api.live.model.LivePlatform.SHOPEE;
        com.yunke.api.live.model.LivePlatform v10 = com.yunke.api.live.model.LivePlatform.FACEBOOK;
        return new com.yunke.api.live.model.LivePlatform[] {com.yunke.api.live.model.LivePlatform.DY, com.yunke.api.live.model.LivePlatform.CUSTOM});
    }

    static LivePlatform()
    {
        com.yunke.api.live.model.LivePlatform.DY = new com.yunke.api.live.model.LivePlatform("DY", 0, 1, "douyin");
        com.yunke.api.live.model.LivePlatform.KS = new com.yunke.api.live.model.LivePlatform("KS", 1, 2, "kuaishou");
        com.yunke.api.live.model.LivePlatform.XHS = new com.yunke.api.live.model.LivePlatform("XHS", 2, 3, "xiaohongshu");
        com.yunke.api.live.model.LivePlatform.WX_VIDEO = new com.yunke.api.live.model.LivePlatform("WX_VIDEO", 3, 4, "wechat");
        com.yunke.api.live.model.LivePlatform.PDD = new com.yunke.api.live.model.LivePlatform("PDD", 4, 5, "pinduoduo");
        com.yunke.api.live.model.LivePlatform.TB = new com.yunke.api.live.model.LivePlatform("TB", 5, 6, "taobao");
        com.yunke.api.live.model.LivePlatform.MT = new com.yunke.api.live.model.LivePlatform("MT", 6, 7, "meituan");
        com.yunke.api.live.model.LivePlatform.TIKTOK = new com.yunke.api.live.model.LivePlatform("TIKTOK", 7, 8, "tiktok");
        com.yunke.api.live.model.LivePlatform.SHOPEE = new com.yunke.api.live.model.LivePlatform("SHOPEE", 8, 9, "shopee");
        com.yunke.api.live.model.LivePlatform.LAZADA = new com.yunke.api.live.model.LivePlatform("LAZADA", 9, 10, "lazada");
        com.yunke.api.live.model.LivePlatform.FACEBOOK = new com.yunke.api.live.model.LivePlatform("FACEBOOK", 10, 11, "facebook");
        com.yunke.api.live.model.LivePlatform.TEST = new com.yunke.api.live.model.LivePlatform("TEST", 11, 100, "test");
        com.yunke.api.live.model.LivePlatform.CUSTOM = new com.yunke.api.live.model.LivePlatform("CUSTOM", 12, 99, "custom");
        kotlin.enums.a v0_26 = com.yunke.api.live.model.LivePlatform.$values();
        com.yunke.api.live.model.LivePlatform.$VALUES = v0_26;
        com.yunke.api.live.model.LivePlatform.$ENTRIES = kotlin.enums.b.a(v0_26);
        return;
    }

    private LivePlatform(String p1, int p2, int p3, String p4)
    {
        super(p1, p2);
        super.value = p3;
        super.nameStr = p4;
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.api.live.model.LivePlatform.$ENTRIES;
    }

    public static com.yunke.api.live.model.LivePlatform valueOf(String p1)
    {
        return ((com.yunke.api.live.model.LivePlatform) Enum.valueOf(com.yunke.api.live.model.LivePlatform, p1));
    }

    public static com.yunke.api.live.model.LivePlatform[] values()
    {
        return ((com.yunke.api.live.model.LivePlatform[]) com.yunke.api.live.model.LivePlatform.$VALUES.clone());
    }

    public final String getNameStr()
    {
        return this.nameStr;
    }

    public final int getValue()
    {
        return this.value;
    }
}
