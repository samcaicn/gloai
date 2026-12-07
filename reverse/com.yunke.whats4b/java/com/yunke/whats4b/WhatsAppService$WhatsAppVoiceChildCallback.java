package com.yunke.whats4b;
 class WhatsAppService$WhatsAppVoiceChildCallback implements android.os.Handler$Callback {
    final synthetic com.yunke.whats4b.WhatsAppService this$0;

    WhatsAppService$WhatsAppVoiceChildCallback(com.yunke.whats4b.WhatsAppService p1)
    {
        this.this$0 = p1;
        return;
    }

    public boolean handleMessage(android.os.Message p2)
    {
        if (p2.what == 1) {
            this.this$0.handleWhatsAppVoiceUpload();
        }
        return 0;
    }
}
