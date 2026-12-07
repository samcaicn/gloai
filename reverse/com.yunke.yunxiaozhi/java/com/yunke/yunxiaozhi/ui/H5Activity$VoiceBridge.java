package com.yunke.yunxiaozhi.ui;
 class H5Activity$VoiceBridge {
    final synthetic com.yunke.yunxiaozhi.ui.H5Activity this$0;

    private H5Activity$VoiceBridge(com.yunke.yunxiaozhi.ui.H5Activity p1)
    {
        this.this$0 = p1;
        return;
    }

    synthetic H5Activity$VoiceBridge(com.yunke.yunxiaozhi.ui.H5Activity p1, com.yunke.yunxiaozhi.ui.H5Activity$1 p2)
    {
        this(p1);
        return;
    }

    public void cancelListening()
    {
        this.this$0.runOnUiThread(new com.yunke.yunxiaozhi.ui.H5Activity$VoiceBridge$$ExternalSyntheticLambda0(this));
        return;
    }

    synthetic void lambda$cancelListening$2$com-yunke-yunxiaozhi-ui-H5Activity$VoiceBridge()
    {
        com.yunke.yunxiaozhi.common.XzLog.i("H5", "H5 调起原生讯飞语音识别 cancelListening");
        if (com.yunke.yunxiaozhi.ui.H5Activity.access$1100(this.this$0) != null) {
            com.yunke.yunxiaozhi.ui.H5Activity.access$1100(this.this$0).cancel();
        }
        return;
    }

    synthetic void lambda$startListening$0$com-yunke-yunxiaozhi-ui-H5Activity$VoiceBridge()
    {
        if (androidx.core.content.ContextCompat.checkSelfPermission(this.this$0, "android.permission.RECORD_AUDIO") == 0) {
            com.yunke.yunxiaozhi.ui.H5Activity.access$1400(this.this$0);
            com.yunke.yunxiaozhi.common.XzLog.i("H5", "H5 调起原生讯飞语音识别 startListening");
            if (com.yunke.yunxiaozhi.ui.H5Activity.access$1100(this.this$0) != null) {
                com.yunke.yunxiaozhi.ui.H5Activity.access$1100(this.this$0).startListening(new com.yunke.yunxiaozhi.ui.H5Activity$VoiceBridge$1(this));
            }
            return;
        } else {
            com.yunke.yunxiaozhi.common.XzLog.i("H5", "未授予麦克风权限，拒绝识别并引导授权");
            com.yunke.yunxiaozhi.ui.H5Activity.access$1200(this.this$0, "not-allowed");
            com.yunke.yunxiaozhi.ui.H5Activity.access$1300(this.this$0);
            return;
        }
    }

    synthetic void lambda$stopListening$1$com-yunke-yunxiaozhi-ui-H5Activity$VoiceBridge()
    {
        com.yunke.yunxiaozhi.common.XzLog.i("H5", "H5 调起原生讯飞语音识别 stopListening");
        if (com.yunke.yunxiaozhi.ui.H5Activity.access$1100(this.this$0) != null) {
            com.yunke.yunxiaozhi.ui.H5Activity.access$1100(this.this$0).stopListening();
        }
        return;
    }

    public void startListening()
    {
        this.this$0.runOnUiThread(new com.yunke.yunxiaozhi.ui.H5Activity$VoiceBridge$$ExternalSyntheticLambda1(this));
        return;
    }

    public void stopListening()
    {
        this.this$0.runOnUiThread(new com.yunke.yunxiaozhi.ui.H5Activity$VoiceBridge$$ExternalSyntheticLambda2(this));
        return;
    }
}
