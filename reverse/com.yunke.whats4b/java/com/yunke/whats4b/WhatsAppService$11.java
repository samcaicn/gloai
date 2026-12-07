package com.yunke.whats4b;
 class WhatsAppService$11 implements java.lang.Runnable {
    final synthetic com.yunke.whats4b.WhatsAppService this$0;
    final synthetic java.util.List val$listFriends;

    WhatsAppService$11(com.yunke.whats4b.WhatsAppService p1, java.util.List p2)
    {
        this.this$0 = p1;
        this.val$listFriends = p2;
        return;
    }

    public void run()
    {
        com.yunke.whats4b.WhatsAppService.access$2600(this.this$0).updateWhatsAppHead(this.val$listFriends);
        return;
    }
}
