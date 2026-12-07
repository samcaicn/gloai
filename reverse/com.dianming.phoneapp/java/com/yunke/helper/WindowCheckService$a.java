package com.yunke.helper;
 class WindowCheckService$a implements android.os.Handler$Callback {
    final synthetic com.yunke.helper.WindowCheckService a;

    WindowCheckService$a(com.yunke.helper.WindowCheckService p1)
    {
        this.a = p1;
        return;
    }

    public boolean handleMessage(android.os.Message p4)
    {
        if (1 == p4.what) {
            com.yunke.helper.WindowCheckService.c(this.a);
            if (com.yunke.helper.WindowCheckService.a(this.a)) {
                com.yunke.helper.WindowCheckService.b(this.a).removeMessages(1);
                com.yunke.helper.WindowCheckService.b(this.a).sendEmptyMessageDelayed(1, 1000);
            }
        }
        return 0;
    }
}
