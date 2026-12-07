package com.yunke.helper;
public final synthetic class z0 implements java.lang.Runnable {
    public final synthetic com.yunke.helper.WxIdConfigService a;
    public final synthetic com.yunke.common.net.entity.UpdateAppEntity b;
    public final synthetic java.io.File c;
    public final synthetic String d;

    public synthetic z0(com.yunke.helper.WxIdConfigService p1, com.yunke.common.net.entity.UpdateAppEntity p2, java.io.File p3, String p4)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public final void run()
    {
        com.yunke.helper.WxIdConfigService.b(this.a, this.b, this.c, this.d);
        return;
    }
}
