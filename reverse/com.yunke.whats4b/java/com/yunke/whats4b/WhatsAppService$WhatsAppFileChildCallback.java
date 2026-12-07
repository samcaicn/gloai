package com.yunke.whats4b;
 class WhatsAppService$WhatsAppFileChildCallback implements android.os.Handler$Callback {
    final synthetic com.yunke.whats4b.WhatsAppService this$0;

    WhatsAppService$WhatsAppFileChildCallback(com.yunke.whats4b.WhatsAppService p1)
    {
        this.this$0 = p1;
        return;
    }

    public boolean handleMessage(android.os.Message p3)
    {
        com.yunke.whats4b.WhatsAppService v0_0 = p3.what;
        if (v0_0 == 6) {
            if (p3.obj != null) {
                this.this$0.handleWhatsAppVideoUpload(((com.yunke.whats4b.bean.WhatsAppVideo) p3.obj));
            }
        } else {
            if (v0_0 == 7) {
                if (p3.obj != null) {
                    this.this$0.handleWhatsAppFileUpload(((com.yunke.whats4b.bean.WhatsAppFile) p3.obj));
                }
            } else {
                if (v0_0 == 13) {
                    this.this$0.handleWhatsAppVideoZip();
                } else {
                    if (v0_0 == 14) {
                        this.this$0.handleWhatsAppFileZip();
                    }
                }
            }
        }
        return 0;
    }
}
