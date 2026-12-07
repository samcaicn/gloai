package com.yunke.helper.ui.newMain.material.model;
public final enum class MaterialMsgType extends java.lang.Enum {
    public static final enum com.yunke.helper.ui.newMain.material.model.MaterialMsgType c;
    public static final enum com.yunke.helper.ui.newMain.material.model.MaterialMsgType d;
    public static final enum com.yunke.helper.ui.newMain.material.model.MaterialMsgType e;
    public static final enum com.yunke.helper.ui.newMain.material.model.MaterialMsgType f;
    public static final enum com.yunke.helper.ui.newMain.material.model.MaterialMsgType g;
    private static final synthetic com.yunke.helper.ui.newMain.material.model.MaterialMsgType[] h;
    private final String a;
    private final int b;

    static MaterialMsgType()
    {
        com.yunke.helper.ui.newMain.material.model.MaterialMsgType.c = new com.yunke.helper.ui.newMain.material.model.MaterialMsgType("TEXT", 0, "文本", 1);
        com.yunke.helper.ui.newMain.material.model.MaterialMsgType.d = new com.yunke.helper.ui.newMain.material.model.MaterialMsgType("IMAGE", 1, "图片", 2);
        com.yunke.helper.ui.newMain.material.model.MaterialMsgType.e = new com.yunke.helper.ui.newMain.material.model.MaterialMsgType("VIDEO", 2, "视频", 3);
        com.yunke.helper.ui.newMain.material.model.MaterialMsgType.f = new com.yunke.helper.ui.newMain.material.model.MaterialMsgType("FILE", 3, "文件", 5);
        com.yunke.helper.ui.newMain.material.model.MaterialMsgType.g = new com.yunke.helper.ui.newMain.material.model.MaterialMsgType("VOICE", 4, "语音", 6);
        com.yunke.helper.ui.newMain.material.model.MaterialMsgType.h = com.yunke.helper.ui.newMain.material.model.MaterialMsgType.a();
        return;
    }

    private MaterialMsgType(String p1, int p2, String p3, int p4)
    {
        super(p1, p2);
        super.a = p3;
        super.b = p4;
        return;
    }

    private static final synthetic com.yunke.helper.ui.newMain.material.model.MaterialMsgType[] a()
    {
        return new com.yunke.helper.ui.newMain.material.model.MaterialMsgType[] {com.yunke.helper.ui.newMain.material.model.MaterialMsgType.c, com.yunke.helper.ui.newMain.material.model.MaterialMsgType.d, com.yunke.helper.ui.newMain.material.model.MaterialMsgType.e, com.yunke.helper.ui.newMain.material.model.MaterialMsgType.f, com.yunke.helper.ui.newMain.material.model.MaterialMsgType.g});
    }

    public static com.yunke.helper.ui.newMain.material.model.MaterialMsgType valueOf(String p1)
    {
        return ((com.yunke.helper.ui.newMain.material.model.MaterialMsgType) Enum.valueOf(com.yunke.helper.ui.newMain.material.model.MaterialMsgType, p1));
    }

    public static com.yunke.helper.ui.newMain.material.model.MaterialMsgType[] values()
    {
        return ((com.yunke.helper.ui.newMain.material.model.MaterialMsgType[]) com.yunke.helper.ui.newMain.material.model.MaterialMsgType.h.clone());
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
