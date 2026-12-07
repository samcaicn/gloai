package com.yunke.helper.ui.newMain.aiHosting.model;
public final enum class HostingVipGate extends java.lang.Enum {
    public static final enum com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate a;
    public static final enum com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate b;
    public static final enum com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate c;
    private static final synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate[] d;

    static HostingVipGate()
    {
        com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate.a = new com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate("UNKNOWN", 0);
        com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate.b = new com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate("OK", 1);
        com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate.c = new com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate("NOT_VIP", 2);
        com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate.d = com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate.a();
        return;
    }

    private HostingVipGate(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    private static final synthetic com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate[] a()
    {
        return new com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate[] {com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate.a, com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate.b, com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate.c});
    }

    public static com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate valueOf(String p1)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate) Enum.valueOf(com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate, p1));
    }

    public static com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate[] values()
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate[]) com.yunke.helper.ui.newMain.aiHosting.model.HostingVipGate.d.clone());
    }
}
