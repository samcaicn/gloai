package com.yunke.helper.ui.newMain.aiHosting.model;
public final enum class HostingIdleDuration extends java.lang.Enum {
    public static final com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration$Companion c;
    public static final enum com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration d;
    public static final enum com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration e;
    public static final enum com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration f;
    public static final enum com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration g;
    private static final synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration[] h;
    private final int a;
    private final String b;

    static HostingIdleDuration()
    {
        com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration.d = new com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration("FIVE", 0, 5, "5分钟");
        com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration.e = new com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration("TEN", 1, 10, "10分钟");
        com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration.f = new com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration("FIFTEEN", 2, 15, "15分钟");
        com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration.g = new com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration("THIRTY", 3, 30, "30分钟");
        com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration.h = com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration.a();
        com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration.c = new com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration$Companion(0);
        return;
    }

    private HostingIdleDuration(String p1, int p2, int p3, String p4)
    {
        super(p1, p2);
        super.a = p3;
        super.b = p4;
        return;
    }

    private static final synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration[] a()
    {
        return new com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration[] {com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration.d, com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration.e, com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration.f, com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration.g});
    }

    public static com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration valueOf(String p1)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration) Enum.valueOf(com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration, p1));
    }

    public static com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration[] values()
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration[]) com.yunke.helper.ui.newMain.aiHosting.model.HostingIdleDuration.h.clone());
    }

    public final String b()
    {
        return this.b;
    }

    public final int c()
    {
        return this.a;
    }
}
