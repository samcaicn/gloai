package com.yunke.whats4b;
 class WhatsAppService$8 implements com.leo618.zip.IZipCallback {
    final synthetic com.yunke.whats4b.WhatsAppService this$0;

    WhatsAppService$8(com.yunke.whats4b.WhatsAppService p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onFinish(boolean p2)
    {
        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "handleUploadWhatsAppHeadZip zip onFinish");
        com.yunke.whats4b.WhatsAppService.access$800(this.this$0).sendEmptyMessage(10);
        return;
    }

    public void onProgress(int p3)
    {
        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", new StringBuilder().append("handleUploadWhatsAppHeadZip zip percent ").append(p3).toString());
        return;
    }

    public void onStart()
    {
        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "handleUploadWhatsAppHeadZip zip onStart");
        return;
    }
}
