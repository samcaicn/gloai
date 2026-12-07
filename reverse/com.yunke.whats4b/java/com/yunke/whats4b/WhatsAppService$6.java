package com.yunke.whats4b;
 class WhatsAppService$6 implements com.leo618.zip.IZipCallback {
    final synthetic com.yunke.whats4b.WhatsAppService this$0;
    final synthetic com.yunke.whats4b.bean.WhatsAppFile val$file;

    WhatsAppService$6(com.yunke.whats4b.WhatsAppService p1, com.yunke.whats4b.bean.WhatsAppFile p2)
    {
        this.this$0 = p1;
        this.val$file = p2;
        return;
    }

    public void onFinish(boolean p2)
    {
        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "handleWhatsAppFileZip zip onFinish");
        android.os.Message v2_2 = new android.os.Message();
        v2_2.what = 7;
        v2_2.obj = this.val$file;
        com.yunke.whats4b.WhatsAppService.access$200(this.this$0).sendMessage(v2_2);
        return;
    }

    public void onProgress(int p3)
    {
        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", new StringBuilder().append("handleWhatsAppFileZip zip percent ").append(p3).toString());
        return;
    }

    public void onStart()
    {
        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "handleWhatsAppFileZip zip onStart");
        return;
    }
}
