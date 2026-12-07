package com.yunke.yunxiaozhi.ui;
 class H5Activity$VoiceBridge$1 implements com.yunke.yunxiaozhi.speech.XzVoiceRecognizer$Callback {
    final synthetic com.yunke.yunxiaozhi.ui.H5Activity$VoiceBridge this$1;

    H5Activity$VoiceBridge$1(com.yunke.yunxiaozhi.ui.H5Activity$VoiceBridge p1)
    {
        this.this$1 = p1;
        return;
    }

    synthetic void lambda$onEnd$2$com-yunke-yunxiaozhi-ui-H5Activity$VoiceBridge$1()
    {
        com.yunke.yunxiaozhi.ui.H5Activity.access$1500(this.this$1.this$0);
        return;
    }

    synthetic void lambda$onError$1$com-yunke-yunxiaozhi-ui-H5Activity$VoiceBridge$1(String p2)
    {
        com.yunke.yunxiaozhi.ui.H5Activity.access$1200(this.this$1.this$0, p2);
        return;
    }

    synthetic void lambda$onResult$0$com-yunke-yunxiaozhi-ui-H5Activity$VoiceBridge$1(String p2, boolean p3)
    {
        com.yunke.yunxiaozhi.ui.H5Activity.access$1600(this.this$1.this$0, p2, p3);
        return;
    }

    public void onEnd()
    {
        this.this$1.this$0.runOnUiThread(new com.yunke.yunxiaozhi.ui.H5Activity$VoiceBridge$1$$ExternalSyntheticLambda2(this));
        return;
    }

    public void onError(String p2, String p3)
    {
        this.this$1.this$0.runOnUiThread(new com.yunke.yunxiaozhi.ui.H5Activity$VoiceBridge$1$$ExternalSyntheticLambda1(this, p3));
        return;
    }

    public void onResult(String p3, boolean p4)
    {
        this.this$1.this$0.runOnUiThread(new com.yunke.yunxiaozhi.ui.H5Activity$VoiceBridge$1$$ExternalSyntheticLambda0(this, p3, p4));
        return;
    }
}
