package com.yunke.helper.ui.newMain.aiHosting.model;
public final enum class HostingLogKind extends java.lang.Enum {
    public static final enum com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind a;
    public static final enum com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind b;
    public static final enum com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind c;
    public static final enum com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind d;
    public static final enum com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind e;
    public static final enum com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind f;
    public static final enum com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind g;
    public static final enum com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind h;
    public static final enum com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind i;
    public static final enum com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind j;
    public static final enum com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind k;
    private static final synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind[] l;

    static HostingLogKind()
    {
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.a = new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind("CONTENT_PUBLISH", 0);
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.b = new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind("MESSAGE_REPLY", 1);
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.c = new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind("IMAGE_ANALYSIS", 2);
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.d = new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind("MOMENT", 3);
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.e = new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind("AUTO_GREETING", 4);
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.f = new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind("WECHAT_GROWTH", 5);
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.g = new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind("VIDEO_COMMENT", 6);
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.h = new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind("EXTENSION_GUEST", 7);
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.i = new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind("CUSTOMER_WAKEUP", 8);
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.j = new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind("SOCIAL_MEDIA", 9);
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.k = new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind("UNKNOWN", 10);
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.l = com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.a();
        return;
    }

    private HostingLogKind(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    private static final synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind[] a()
    {
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind v2 = com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.c;
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind v4 = com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.e;
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind v6 = com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.g;
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind v8 = com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.i;
        return new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind[] {com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.a, com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.k});
    }

    public static com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind valueOf(String p1)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind) Enum.valueOf(com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind, p1));
    }

    public static com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind[] values()
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind[]) com.yunke.helper.ui.newMain.aiHosting.model.HostingLogKind.l.clone());
    }
}
