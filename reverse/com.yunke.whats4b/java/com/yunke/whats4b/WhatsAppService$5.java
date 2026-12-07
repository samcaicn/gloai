package com.yunke.whats4b;
 class WhatsAppService$5 implements com.leo618.zip.IZipCallback {
    final synthetic com.yunke.whats4b.WhatsAppService this$0;
    final synthetic com.yunke.whats4b.bean.WhatsAppVideo val$video;

    WhatsAppService$5(com.yunke.whats4b.WhatsAppService p1, com.yunke.whats4b.bean.WhatsAppVideo p2)
    {
        this.this$0 = p1;
        this.val$video = p2;
        return;
    }

    public void onFinish(boolean p2)
    {
        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "handleWhatsAppVideoZip zip onFinish");
        android.os.Message v2_2 = new android.os.Message();
        v2_2.what = 6;
        v2_2.obj = this.val$video;
        com.yunke.whats4b.WhatsAppService.access$200(this.this$0).sendMessage(v2_2);
        return;
    }

    public void onProgress(int p3)
    {
        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", new StringBuilder().append("handleWhatsAppVideoZip zip percent ").append(p3).toString());
        return;
    }

    public void onStart()
    {
        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "handleWhatsAppVideoZip zip onStart");
        return;
    }
}
