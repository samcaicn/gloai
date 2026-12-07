package com.yunke.helper.ui.newMain.model;
public final enum class HomeSegmentDef extends java.lang.Enum {
    public static final enum com.yunke.helper.ui.newMain.model.HomeSegmentDef c;
    public static final enum com.yunke.helper.ui.newMain.model.HomeSegmentDef d;
    private static final synthetic com.yunke.helper.ui.newMain.model.HomeSegmentDef[] e;
    private final String a;
    private final java.util.List b;

    static HomeSegmentDef()
    {
        com.yunke.helper.ui.newMain.model.HomeSegmentDef.c = new com.yunke.helper.ui.newMain.model.HomeSegmentDef("PENDING", 0, "待处理", kotlin.collections.CollectionsKt.listOf(new String[] {"待完成", "待唤醒", "待触达"})));
        com.yunke.helper.ui.newMain.model.HomeSegmentDef.d = new com.yunke.helper.ui.newMain.model.HomeSegmentDef("RESULT", 1, "今日成果", kotlin.collections.CollectionsKt.listOf(new String[] {"已完成", "客户沟通", "新增好友"})));
        com.yunke.helper.ui.newMain.model.HomeSegmentDef.e = com.yunke.helper.ui.newMain.model.HomeSegmentDef.a();
        return;
    }

    private HomeSegmentDef(String p1, int p2, String p3, java.util.List p4)
    {
        super(p1, p2);
        super.a = p3;
        super.b = p4;
        return;
    }

    private static final synthetic com.yunke.helper.ui.newMain.model.HomeSegmentDef[] a()
    {
        return new com.yunke.helper.ui.newMain.model.HomeSegmentDef[] {com.yunke.helper.ui.newMain.model.HomeSegmentDef.c, com.yunke.helper.ui.newMain.model.HomeSegmentDef.d});
    }

    public static com.yunke.helper.ui.newMain.model.HomeSegmentDef valueOf(String p1)
    {
        return ((com.yunke.helper.ui.newMain.model.HomeSegmentDef) Enum.valueOf(com.yunke.helper.ui.newMain.model.HomeSegmentDef, p1));
    }

    public static com.yunke.helper.ui.newMain.model.HomeSegmentDef[] values()
    {
        return ((com.yunke.helper.ui.newMain.model.HomeSegmentDef[]) com.yunke.helper.ui.newMain.model.HomeSegmentDef.e.clone());
    }

    public final java.util.List b()
    {
        return this.b;
    }

    public final String c()
    {
        return this.a;
    }
}
