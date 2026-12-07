package com.yunke;
 class ThirdPartyRecordingService$5 implements java.lang.Runnable {
    final synthetic com.yunke.ThirdPartyRecordingService this$0;

    public ThirdPartyRecordingService$5(com.yunke.ThirdPartyRecordingService p1)
    {
        this.this$0 = p1;
        return;
    }

    public void run()
    {
        if (System.currentTimeMillis() < com.yunke.ThirdPartyRecordingService.k(this.this$0)) {
            com.yunke.ThirdPartyRecordingService.i(this.this$0).postDelayed(this, 5000);
        } else {
            com.yunke.ThirdPartyRecordingService.r(this.this$0);
        }
        return;
    }
}
