package com.yunke.whats4b;
 class UploadLogService$1 extends android.os.Handler {
    final synthetic com.yunke.whats4b.UploadLogService this$0;

    UploadLogService$1(com.yunke.whats4b.UploadLogService p1)
    {
        this.this$0 = p1;
        return;
    }

    public void handleMessage(android.os.Message p2)
    {
        if (p2.what == 1) {
            this.this$0.onDestroy();
        }
        return;
    }
}
