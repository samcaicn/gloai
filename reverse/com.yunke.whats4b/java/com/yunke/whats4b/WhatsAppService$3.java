package com.yunke.whats4b;
 class WhatsAppService$3 extends com.geek.thread.task.GeekRunnable {
    final synthetic com.yunke.whats4b.WhatsAppService this$0;

    WhatsAppService$3(com.yunke.whats4b.WhatsAppService p1, com.geek.thread.ThreadPriority p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void run()
    {
        com.yunke.whats4b.NetRequest.getNetRequest().checkProductStatus(com.yunke.whats4b.App.c, com.yunke.whats4b.WhatsAppService.access$000(this.this$0));
        return;
    }
}
