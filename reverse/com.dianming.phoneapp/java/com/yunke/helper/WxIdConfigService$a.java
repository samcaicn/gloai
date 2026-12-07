package com.yunke.helper;
 class WxIdConfigService$a extends android.os.Handler {
    final synthetic com.yunke.helper.WxIdConfigService a;

    WxIdConfigService$a(com.yunke.helper.WxIdConfigService p1, android.os.Looper p2)
    {
        this.a = p1;
        super(p2);
        return;
    }

    public void handleMessage(android.os.Message p4)
    {
        if (com.yunke.net.d.b().e() != null) {
            com.yunke.helper.WxIdConfigService.d(this.a);
        }
        com.yunke.helper.WxIdConfigService.c(this.a).removeCallbacksAndMessages(0);
        com.yunke.helper.WxIdConfigService.c(this.a).sendEmptyMessageDelayed(0, com.yunke.helper.WxIdConfigService.f());
        return;
    }
}
