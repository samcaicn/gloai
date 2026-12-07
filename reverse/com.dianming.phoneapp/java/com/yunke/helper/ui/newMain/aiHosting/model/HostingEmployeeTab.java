package com.yunke.helper.ui.newMain.aiHosting.model;
public final enum class HostingEmployeeTab extends java.lang.Enum {
    public static final enum com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab c;
    public static final enum com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab d;
    public static final enum com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab e;
    private static final synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab[] f;
    private final String a;
    private final String b;

    static HostingEmployeeTab()
    {
        com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab.c = new com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab("SZYG", 0, "数智员工", "2");
        com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab.d = new com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab("OTHER", 1, "自有员工", "1");
        com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab.e = new com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab("AL", 2, "阿里百炼", "3");
        com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab.f = com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab.a();
        return;
    }

    private HostingEmployeeTab(String p1, int p2, String p3, String p4)
    {
        super(p1, p2);
        super.a = p3;
        super.b = p4;
        return;
    }

    private static final synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab[] a()
    {
        return new com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab[] {com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab.c, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab.d, com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab.e});
    }

    public static com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab valueOf(String p1)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab) Enum.valueOf(com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab, p1));
    }

    public static com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab[] values()
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab[]) com.yunke.helper.ui.newMain.aiHosting.model.HostingEmployeeTab.f.clone());
    }

    public final String b()
    {
        return this.a;
    }

    public final String c()
    {
        return this.b;
    }
}
