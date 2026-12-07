package com.yunke.whats4b;
 class WhatsAppService$ChildCallback implements android.os.Handler$Callback {
    final synthetic com.yunke.whats4b.WhatsAppService this$0;

    WhatsAppService$ChildCallback(com.yunke.whats4b.WhatsAppService p1)
    {
        this.this$0 = p1;
        return;
    }

    public boolean handleMessage(android.os.Message p3)
    {
        com.yunke.whats4b.WhatsAppService v0_0 = p3.what;
        if (v0_0 == 2) {
            com.yunke.whats4b.WhatsAppService.access$400(this.this$0, ((Boolean) p3.obj).booleanValue());
        } else {
            if (v0_0 == 3) {
                this.this$0.handleAnalyzeWhatsAppMessage();
            } else {
                if (v0_0 == 4) {
                    com.yunke.whats4b.WhatsAppService.access$300(this.this$0);
                } else {
                    switch (v0_0) {
                        case 8:
                            com.yunke.whats4b.WhatsAppService.access$500(this.this$0);
                            break;
                        case 9:
                            com.yunke.whats4b.WhatsAppService.access$600(this.this$0);
                            break;
                        case 10:
                            com.yunke.whats4b.WhatsAppService.access$700(this.this$0);
                            break;
                        default:
                    }
                }
            }
        }
        return 0;
    }
}
