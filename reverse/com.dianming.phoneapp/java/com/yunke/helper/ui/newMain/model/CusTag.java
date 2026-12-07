package com.yunke.helper.ui.newMain.model;
public final enum class CusTag extends java.lang.Enum {
    public static final enum com.yunke.helper.ui.newMain.model.CusTag b;
    public static final enum com.yunke.helper.ui.newMain.model.CusTag c;
    public static final enum com.yunke.helper.ui.newMain.model.CusTag d;
    private static final synthetic com.yunke.helper.ui.newMain.model.CusTag[] e;
    private final String a;

    static CusTag()
    {
        com.yunke.helper.ui.newMain.model.CusTag.b = new com.yunke.helper.ui.newMain.model.CusTag("HIGH_INTENT", 0, "高意向");
        com.yunke.helper.ui.newMain.model.CusTag.c = new com.yunke.helper.ui.newMain.model.CusTag("OLD_CUSTOMER", 1, "老客户");
        com.yunke.helper.ui.newMain.model.CusTag.d = new com.yunke.helper.ui.newMain.model.CusTag("FRIEND", 2, "好友推荐");
        com.yunke.helper.ui.newMain.model.CusTag.e = com.yunke.helper.ui.newMain.model.CusTag.a();
        return;
    }

    private CusTag(String p1, int p2, String p3)
    {
        super(p1, p2);
        super.a = p3;
        return;
    }

    private static final synthetic com.yunke.helper.ui.newMain.model.CusTag[] a()
    {
        return new com.yunke.helper.ui.newMain.model.CusTag[] {com.yunke.helper.ui.newMain.model.CusTag.b, com.yunke.helper.ui.newMain.model.CusTag.c, com.yunke.helper.ui.newMain.model.CusTag.d});
    }

    public static com.yunke.helper.ui.newMain.model.CusTag valueOf(String p1)
    {
        return ((com.yunke.helper.ui.newMain.model.CusTag) Enum.valueOf(com.yunke.helper.ui.newMain.model.CusTag, p1));
    }

    public static com.yunke.helper.ui.newMain.model.CusTag[] values()
    {
        return ((com.yunke.helper.ui.newMain.model.CusTag[]) com.yunke.helper.ui.newMain.model.CusTag.e.clone());
    }

    public final String b()
    {
        return this.a;
    }
}
