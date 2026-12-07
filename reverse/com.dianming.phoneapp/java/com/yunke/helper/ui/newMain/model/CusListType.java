package com.yunke.helper.ui.newMain.model;
public final enum class CusListType extends java.lang.Enum {
    public static final enum com.yunke.helper.ui.newMain.model.CusListType e;
    public static final enum com.yunke.helper.ui.newMain.model.CusListType f;
    public static final enum com.yunke.helper.ui.newMain.model.CusListType g;
    public static final enum com.yunke.helper.ui.newMain.model.CusListType h;
    private static final synthetic com.yunke.helper.ui.newMain.model.CusListType[] i;
    private final String a;
    private final boolean b;
    private final boolean c;
    private final String d;

    static CusListType()
    {
        com.yunke.helper.ui.newMain.model.CusListType.e = new com.yunke.helper.ui.newMain.model.CusListType("WAKEUP", 0, "待唤醒客户", 1, 0, 0);
        com.yunke.helper.ui.newMain.model.CusListType.f = new com.yunke.helper.ui.newMain.model.CusListType("REACH_NEW", 1, "待触达新客户", 0, 1, "pendingReach");
        com.yunke.helper.ui.newMain.model.CusListType.g = new com.yunke.helper.ui.newMain.model.CusListType("COMMUNICATE", 2, "客户沟通", 0, 0, "communicated");
        com.yunke.helper.ui.newMain.model.CusListType.h = new com.yunke.helper.ui.newMain.model.CusListType("NEW_FRIEND", 3, "新增好友", 0, 0, "newFriend");
        com.yunke.helper.ui.newMain.model.CusListType.i = com.yunke.helper.ui.newMain.model.CusListType.a();
        return;
    }

    private CusListType(String p1, int p2, String p3, boolean p4, boolean p5, String p6)
    {
        super(p1, p2);
        super.a = p3;
        super.b = p4;
        super.c = p5;
        super.d = p6;
        return;
    }

    private static final synthetic com.yunke.helper.ui.newMain.model.CusListType[] a()
    {
        return new com.yunke.helper.ui.newMain.model.CusListType[] {com.yunke.helper.ui.newMain.model.CusListType.e, com.yunke.helper.ui.newMain.model.CusListType.f, com.yunke.helper.ui.newMain.model.CusListType.g, com.yunke.helper.ui.newMain.model.CusListType.h});
    }

    public static com.yunke.helper.ui.newMain.model.CusListType valueOf(String p1)
    {
        return ((com.yunke.helper.ui.newMain.model.CusListType) Enum.valueOf(com.yunke.helper.ui.newMain.model.CusListType, p1));
    }

    public static com.yunke.helper.ui.newMain.model.CusListType[] values()
    {
        return ((com.yunke.helper.ui.newMain.model.CusListType[]) com.yunke.helper.ui.newMain.model.CusListType.i.clone());
    }

    public final String b()
    {
        return this.d;
    }

    public final boolean c()
    {
        return this.c;
    }

    public final boolean d()
    {
        return this.b;
    }

    public final String e()
    {
        return this.a;
    }
}
