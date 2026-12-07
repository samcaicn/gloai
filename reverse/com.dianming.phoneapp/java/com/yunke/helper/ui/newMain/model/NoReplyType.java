package com.yunke.helper.ui.newMain.model;
public final enum class NoReplyType extends java.lang.Enum {
    public static final enum com.yunke.helper.ui.newMain.model.NoReplyType c;
    public static final enum com.yunke.helper.ui.newMain.model.NoReplyType d;
    public static final enum com.yunke.helper.ui.newMain.model.NoReplyType e;
    private static final synthetic com.yunke.helper.ui.newMain.model.NoReplyType[] f;
    private final int a;
    private final String b;

    static NoReplyType()
    {
        com.yunke.helper.ui.newMain.model.NoReplyType.c = new com.yunke.helper.ui.newMain.model.NoReplyType("TODAY", 0, 1, "今日未回复");
        com.yunke.helper.ui.newMain.model.NoReplyType.d = new com.yunke.helper.ui.newMain.model.NoReplyType("ONE_DAY", 1, 2, "1天未回复");
        com.yunke.helper.ui.newMain.model.NoReplyType.e = new com.yunke.helper.ui.newMain.model.NoReplyType("ONE_WEEK", 2, 3, "1周未回复");
        com.yunke.helper.ui.newMain.model.NoReplyType.f = com.yunke.helper.ui.newMain.model.NoReplyType.a();
        return;
    }

    private NoReplyType(String p1, int p2, int p3, String p4)
    {
        super(p1, p2);
        super.a = p3;
        super.b = p4;
        return;
    }

    private static final synthetic com.yunke.helper.ui.newMain.model.NoReplyType[] a()
    {
        return new com.yunke.helper.ui.newMain.model.NoReplyType[] {com.yunke.helper.ui.newMain.model.NoReplyType.c, com.yunke.helper.ui.newMain.model.NoReplyType.d, com.yunke.helper.ui.newMain.model.NoReplyType.e});
    }

    public static com.yunke.helper.ui.newMain.model.NoReplyType valueOf(String p1)
    {
        return ((com.yunke.helper.ui.newMain.model.NoReplyType) Enum.valueOf(com.yunke.helper.ui.newMain.model.NoReplyType, p1));
    }

    public static com.yunke.helper.ui.newMain.model.NoReplyType[] values()
    {
        return ((com.yunke.helper.ui.newMain.model.NoReplyType[]) com.yunke.helper.ui.newMain.model.NoReplyType.f.clone());
    }

    public final int b()
    {
        return this.a;
    }

    public final String c()
    {
        return this.b;
    }
}
