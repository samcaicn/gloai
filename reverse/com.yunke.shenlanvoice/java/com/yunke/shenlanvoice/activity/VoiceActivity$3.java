package com.yunke.shenlanvoice.activity;
 class VoiceActivity$3 implements com.yunke.shenlanvoice.Utils.RecordUtils$RecordDataCallback {
    final synthetic com.yunke.shenlanvoice.activity.VoiceActivity this$0;

    VoiceActivity$3(com.yunke.shenlanvoice.activity.VoiceActivity p1)
    {
        this.this$0 = p1;
        return;
    }

    public synthetic void lambda$onWaveDataUpdate$0$VoiceActivity$3(byte[] p2)
    {
        if ((com.yunke.shenlanvoice.activity.VoiceActivity.access$400(this.this$0).getWidth() > 0) && (com.yunke.shenlanvoice.activity.VoiceActivity.access$400(this.this$0).getHeight() > 0)) {
            com.yunke.shenlanvoice.activity.VoiceActivity.access$400(this.this$0).setWaveData(p2);
        }
        return;
    }

    public void onTimeUpdate(String p2)
    {
        if (com.yunke.shenlanvoice.activity.VoiceActivity.access$300(this.this$0) != null) {
            com.yunke.shenlanvoice.activity.VoiceActivity.access$300(this.this$0).setText(p2);
        }
        return;
    }

    public void onWaveDataUpdate(byte[] p3)
    {
        if ((com.yunke.shenlanvoice.activity.VoiceActivity.access$400(this.this$0) != null) && ((p3 != null) && (p3.length > 0))) {
            if ((com.yunke.shenlanvoice.activity.VoiceActivity.access$400(this.this$0).getWidth() != 0) && (com.yunke.shenlanvoice.activity.VoiceActivity.access$400(this.this$0).getHeight() != 0)) {
                com.yunke.shenlanvoice.activity.VoiceActivity.access$400(this.this$0).setWaveData(p3);
            } else {
                com.yunke.shenlanvoice.activity.VoiceActivity.access$400(this.this$0).post(new com.yunke.shenlanvoice.activity.VoiceActivity$3$$ExternalSyntheticLambda0(this, p3));
            }
        }
        return;
    }
}
