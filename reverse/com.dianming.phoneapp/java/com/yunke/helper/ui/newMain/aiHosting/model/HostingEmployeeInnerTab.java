package com.yunke.helper.ui.newMain.aiHosting.model;
public final enum class HostingEmployeeInnerTab extends java.lang.Enum {
    public static final enum com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab c;
    public static final enum com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab d;
    private static final synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab[] e;
    private final String a;
    private final int b;

    static HostingEmployeeInnerTab()
    {
        com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab.c = new com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab("ENTERPRISE", 0, "企业创建", 1);
        com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab.d = new com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab("MINE", 1, "我的创建", 2);
        com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab.e = com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab.a();
        return;
    }

    private HostingEmployeeInnerTab(String p1, int p2, String p3, int p4)
    {
        super(p1, p2);
        super.a = p3;
        super.b = p4;
        return;
    }

    private static final synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab[] a()
    {
        return new com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab[] {com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab.c, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab.d});
    }

    public static com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab valueOf(String p1)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab) Enum.valueOf(com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab, p1));
    }

    public static com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab[] values()
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab[]) com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeInnerTab.e.clone());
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
