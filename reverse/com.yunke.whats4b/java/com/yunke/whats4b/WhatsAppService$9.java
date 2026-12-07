package com.yunke.whats4b;
 class WhatsAppService$9 extends com.geek.thread.task.GeekRunnable {
    final synthetic com.yunke.whats4b.WhatsAppService this$0;
    final synthetic java.util.List val$listvoice;

    WhatsAppService$9(com.yunke.whats4b.WhatsAppService p1, com.geek.thread.ThreadPriority p2, java.util.List p3)
    {
        this.this$0 = p1;
        this.val$listvoice = p3;
        super(p2);
        return;
    }

    public void run()
    {
        com.yunke.whats4b.NetRequest.getNetRequest(com.yunke.whats4b.WhatsAppService.access$000(this.this$0)).uploadVoice(com.yunke.whats4b.App.c, this.val$listvoice, com.yunke.whats4b.WhatsAppService.access$1100(this.this$0));
        return;
    }
}
