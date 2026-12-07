package com.yunke.shenlanvoice.activity;
 class U_VoiceLiebiaoActivity$1 implements com.yunke.shenlanvoice.activity.VoicePlayerListener {
    final synthetic com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity this$0;

    U_VoiceLiebiaoActivity$1(com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity p1)
    {
        this.this$0 = p1;
        return;
    }

    public void didClickLongKehu(com.yunke.shenlanvoice.model.U_VoiceEditVM$DataBean$PageBean p2)
    {
        if (com.yunke.shenlanvoice.http.PhoneUtil.getInstance().live_recording_del()) {
            com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity.access$300(this.this$0, p2);
        }
        return;
    }

    public void didSelectedCount(com.yunke.shenlanvoice.model.U_VoiceEditVM$DataBean$PageBean p1)
    {
        com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity.access$200(this.this$0);
        return;
    }

    public void didSelectedVoiceShowPop(com.yunke.shenlanvoice.model.U_VoiceEditVM$DataBean$PageBean p2)
    {
        com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity.access$100(this.this$0, p2);
        return;
    }

    public void didSlectChaKanXq(com.yunke.shenlanvoice.model.U_VoiceEditVM$DataBean$PageBean p2)
    {
        com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity.access$000(this.this$0, p2);
        return;
    }
}
