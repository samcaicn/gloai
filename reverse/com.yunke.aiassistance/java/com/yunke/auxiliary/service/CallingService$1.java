package com.yunke.auxiliary.service;
 class CallingService$1 extends android.os.CountDownTimer {
    final synthetic com.yunke.auxiliary.service.CallingService this$0;

    CallingService$1(com.yunke.auxiliary.service.CallingService p1, long p2, long p4)
    {
        this.this$0 = p1;
        super(p2, p4);
        return;
    }

    public void onFinish()
    {
        return;
    }

    public void onTick(long p5)
    {
        com.yunke.auxiliary.service.CallingService v5_0 = this.this$0;
        com.yunke.auxiliary.service.CallingService.-$$Nest$fputconnectedTime(v5_0, (com.yunke.auxiliary.service.CallingService.-$$Nest$fgetconnectedTime(v5_0) + 1));
        com.yunke.auxiliary.service.CallingService.-$$Nest$msetConnectTime(this.this$0);
        return;
    }
}
