package com.yunke.helper.ui;
public final enum class UiTestActivity$ClickStrategy extends java.lang.Enum {
    public static final enum com.yunke.helper.ui.UiTestActivity$ClickStrategy b;
    public static final enum com.yunke.helper.ui.UiTestActivity$ClickStrategy c;
    public static final enum com.yunke.helper.ui.UiTestActivity$ClickStrategy d;
    public static final enum com.yunke.helper.ui.UiTestActivity$ClickStrategy e;
    public static final enum com.yunke.helper.ui.UiTestActivity$ClickStrategy f;
    public static final enum com.yunke.helper.ui.UiTestActivity$ClickStrategy g;
    private static final synthetic com.yunke.helper.ui.UiTestActivity$ClickStrategy[] h;
    private final String a;

    static UiTestActivity$ClickStrategy()
    {
        com.yunke.helper.ui.UiTestActivity$ClickStrategy.b = new com.yunke.helper.ui.UiTestActivity$ClickStrategy("CENTER", 0, "中心点");
        com.yunke.helper.ui.UiTestActivity$ClickStrategy.c = new com.yunke.helper.ui.UiTestActivity$ClickStrategy("TOP_LEFT", 1, "左上角");
        com.yunke.helper.ui.UiTestActivity$ClickStrategy.d = new com.yunke.helper.ui.UiTestActivity$ClickStrategy("BOTTOM_RIGHT", 2, "右下角");
        com.yunke.helper.ui.UiTestActivity$ClickStrategy.e = new com.yunke.helper.ui.UiTestActivity$ClickStrategy("TOP_CENTER", 3, "上边中心");
        com.yunke.helper.ui.UiTestActivity$ClickStrategy.f = new com.yunke.helper.ui.UiTestActivity$ClickStrategy("BOTTOM_CENTER", 4, "下边中心");
        com.yunke.helper.ui.UiTestActivity$ClickStrategy.g = new com.yunke.helper.ui.UiTestActivity$ClickStrategy("TOP_THIRD", 5, "上三分之一");
        com.yunke.helper.ui.UiTestActivity$ClickStrategy.h = com.yunke.helper.ui.UiTestActivity$ClickStrategy.a();
        return;
    }

    private UiTestActivity$ClickStrategy(String p1, int p2, String p3)
    {
        super(p1, p2);
        super.a = p3;
        return;
    }

    private static final synthetic com.yunke.helper.ui.UiTestActivity$ClickStrategy[] a()
    {
        com.yunke.helper.ui.UiTestActivity$ClickStrategy v2 = com.yunke.helper.ui.UiTestActivity$ClickStrategy.d;
        com.yunke.helper.ui.UiTestActivity$ClickStrategy v4 = com.yunke.helper.ui.UiTestActivity$ClickStrategy.f;
        return new com.yunke.helper.ui.UiTestActivity$ClickStrategy[] {com.yunke.helper.ui.UiTestActivity$ClickStrategy.b, com.yunke.helper.ui.UiTestActivity$ClickStrategy.g});
    }

    public static com.yunke.helper.ui.UiTestActivity$ClickStrategy valueOf(String p1)
    {
        return ((com.yunke.helper.ui.UiTestActivity$ClickStrategy) Enum.valueOf(com.yunke.helper.ui.UiTestActivity$ClickStrategy, p1));
    }

    public static com.yunke.helper.ui.UiTestActivity$ClickStrategy[] values()
    {
        return ((com.yunke.helper.ui.UiTestActivity$ClickStrategy[]) com.yunke.helper.ui.UiTestActivity$ClickStrategy.h.clone());
    }

    public final String b()
    {
        return this.a;
    }
}
