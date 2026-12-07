package com.yunke.whats4b;
 class WhatsAppService$4 implements com.leo618.zip.IZipCallback {
    final synthetic com.yunke.whats4b.WhatsAppService this$0;
    final synthetic com.yunke.whats4b.bean.WhatsAppPicture val$pic;

    WhatsAppService$4(com.yunke.whats4b.WhatsAppService p1, com.yunke.whats4b.bean.WhatsAppPicture p2)
    {
        this.this$0 = p1;
        this.val$pic = p2;
        return;
    }

    public void onFinish(boolean p2)
    {
        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "handleWhatsAppPictureZip zip onFinish");
        android.os.Message v2_2 = new android.os.Message();
        v2_2.what = 11;
        v2_2.obj = this.val$pic;
        com.yunke.whats4b.WhatsAppService.access$100(this.this$0).sendMessage(v2_2);
        return;
    }

    public void onProgress(int p3)
    {
        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", new StringBuilder().append("handleWhatsAppPictureZip zip percent ").append(p3).toString());
        return;
    }

    public void onStart()
    {
        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "handleWhatsAppPictureZip zip onStart");
        return;
    }
}
