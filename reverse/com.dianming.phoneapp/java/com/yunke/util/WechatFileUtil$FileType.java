package com.yunke.util;
public final enum class WechatFileUtil$FileType extends java.lang.Enum {
    public static final enum com.yunke.util.WechatFileUtil$FileType a;
    public static final enum com.yunke.util.WechatFileUtil$FileType b;
    public static final enum com.yunke.util.WechatFileUtil$FileType c;
    public static final enum com.yunke.util.WechatFileUtil$FileType d;
    private static final synthetic com.yunke.util.WechatFileUtil$FileType[] e;

    static WechatFileUtil$FileType()
    {
        com.yunke.util.WechatFileUtil$FileType.a = new com.yunke.util.WechatFileUtil$FileType("IMAGE", 0);
        com.yunke.util.WechatFileUtil$FileType.b = new com.yunke.util.WechatFileUtil$FileType("VIDEO", 1);
        com.yunke.util.WechatFileUtil$FileType.c = new com.yunke.util.WechatFileUtil$FileType("FILE", 2);
        com.yunke.util.WechatFileUtil$FileType.d = new com.yunke.util.WechatFileUtil$FileType("ALL", 3);
        com.yunke.util.WechatFileUtil$FileType.e = com.yunke.util.WechatFileUtil$FileType.a();
        return;
    }

    private WechatFileUtil$FileType(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    private static final synthetic com.yunke.util.WechatFileUtil$FileType[] a()
    {
        return new com.yunke.util.WechatFileUtil$FileType[] {com.yunke.util.WechatFileUtil$FileType.a, com.yunke.util.WechatFileUtil$FileType.b, com.yunke.util.WechatFileUtil$FileType.c, com.yunke.util.WechatFileUtil$FileType.d});
    }

    public static com.yunke.util.WechatFileUtil$FileType valueOf(String p1)
    {
        return ((com.yunke.util.WechatFileUtil$FileType) Enum.valueOf(com.yunke.util.WechatFileUtil$FileType, p1));
    }

    public static com.yunke.util.WechatFileUtil$FileType[] values()
    {
        return ((com.yunke.util.WechatFileUtil$FileType[]) com.yunke.util.WechatFileUtil$FileType.e.clone());
    }
}
