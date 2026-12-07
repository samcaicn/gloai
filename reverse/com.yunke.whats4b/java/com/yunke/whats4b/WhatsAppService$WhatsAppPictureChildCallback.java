package com.yunke.whats4b;
 class WhatsAppService$WhatsAppPictureChildCallback implements android.os.Handler$Callback {
    final synthetic com.yunke.whats4b.WhatsAppService this$0;

    WhatsAppService$WhatsAppPictureChildCallback(com.yunke.whats4b.WhatsAppService p1)
    {
        this.this$0 = p1;
        return;
    }

    public boolean handleMessage(android.os.Message p3)
    {
        com.yunke.whats4b.WhatsAppService v0_0 = p3.what;
        if (v0_0 == 11) {
            if (p3.obj != null) {
                this.this$0.handleWhatsAppPictureUpload(((com.yunke.whats4b.bean.WhatsAppPicture) p3.obj));
            }
        } else {
            if (v0_0 == 12) {
                this.this$0.handleWhatsAppPictureZip();
            }
        }
        return 0;
    }
}
