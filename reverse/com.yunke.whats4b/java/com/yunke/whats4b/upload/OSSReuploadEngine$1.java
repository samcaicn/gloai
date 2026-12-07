package com.yunke.whats4b.upload;
 class OSSReuploadEngine$1 extends java.util.TimerTask {
    final synthetic com.yunke.whats4b.upload.OSSReuploadEngine this$0;
    final synthetic String val$callerLogTag;

    OSSReuploadEngine$1(com.yunke.whats4b.upload.OSSReuploadEngine p1, String p2)
    {
        this.this$0 = p1;
        this.val$callerLogTag = p2;
        return;
    }

    public void run()
    {
        com.yunke.util.YunkeLog.e(this.val$callerLogTag, "sip call intercept OSSReuploadEngine.startReuploadThread: the timer is up. ");
        com.yunke.whats4b.upload.OSSReuploadEngine.access$000(this.this$0);
        com.yunke.whats4b.upload.OSSReuploadEngine.access$100(this.this$0, this.val$callerLogTag);
        return;
    }
}
