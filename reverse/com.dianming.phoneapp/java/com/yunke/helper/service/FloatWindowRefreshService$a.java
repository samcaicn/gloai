package com.yunke.helper.service;
 class FloatWindowRefreshService$a extends java.lang.Thread {
    private boolean a;
    final synthetic com.yunke.helper.service.FloatWindowRefreshService b;

    public FloatWindowRefreshService$a(com.yunke.helper.service.FloatWindowRefreshService p1)
    {
        this.b = p1;
        return;
    }

    static bridge synthetic boolean a(com.yunke.helper.service.FloatWindowRefreshService$a p0)
    {
        return p0.a;
    }

    void b(boolean p4)
    {
        String v1_1 = new StringBuilder();
        v1_1.append("FloatWindowRefreshService setRuning ");
        v1_1.append(p4);
        com.yunke.util.LogUtils.a.c(v1_1.toString());
        this.a = p4;
        return;
    }

    public void run()
    {
        super.run();
        com.yunke.util.LogUtils.a.c("FloatWindowRefreshService run ");
        while (this.a) {
            if (com.yunke.common.net.PrivateDomainAddress.a.b()) {
                com.yunke.helper.service.FloatWindowRefreshService.a(this.b);
            }
            Thread.sleep(1000);
        }
        return;
    }
}
