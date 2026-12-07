package com.yunke.whats4b;
 class UploadService$1 extends java.lang.Thread {
    final synthetic com.yunke.whats4b.UploadService this$0;
    final synthetic String val$action;
    final synthetic android.os.Bundle val$para;

    UploadService$1(com.yunke.whats4b.UploadService p1, String p2, android.os.Bundle p3)
    {
        this.this$0 = p1;
        this.val$action = p2;
        this.val$para = p3;
        return;
    }

    public void run()
    {
        com.yunke.whats4b.upload.UploadManager.getInstance(com.yunke.whats4b.App.c.getApplicationContext(), this.this$0.callerTag).startAction(this.val$action, this.val$para, "Weixin");
        return;
    }
}
