package com.yunke.shenlanvoice.activity;
 class VoiceActivity$4 extends com.yunke.shenlanvoice.weight.PublicPopup$DialogClickListner {
    final synthetic com.yunke.shenlanvoice.activity.VoiceActivity this$0;
    final synthetic int val$index;

    VoiceActivity$4(com.yunke.shenlanvoice.activity.VoiceActivity p1, int p2)
    {
        this.this$0 = p1;
        this.val$index = p2;
        return;
    }

    static synthetic void lambda$dialogItemSuccessClick$0()
    {
        com.yunke.shenlanvoice.Utils.RecordUtils.setIsShowActivity(0);
        return;
    }

    public void dialogItemCancleClick()
    {
        super.dialogItemCancleClick();
        com.yunke.shenlanvoice.Utils.RecordUtils.setIsShowActivity(0);
        return;
    }

    public void dialogItemSuccessClick()
    {
        try {
            com.yunke.shenlanvoice.activity.VoiceActivity v2_0 = this.val$index;
        } catch (com.yunke.shenlanvoice.activity.VoiceActivity v2_7) {
            com.yunke.shenlanvoice.activity.VoiceActivity.access$700(this.this$0).postDelayed(com.yunke.shenlanvoice.activity.VoiceActivity$4$$ExternalSyntheticLambda0.INSTANCE, 1000);
            throw v2_7;
        }
        if (v2_0 != 10) {
            if (v2_0 != 20) {
                if (v2_0 != 30) {
                    com.yunke.shenlanvoice.activity.VoiceActivity.access$600(this.this$0);
                } else {
                    com.yunke.shenlanvoice.activity.VoiceActivity v2_2 = new android.content.Intent();
                    v2_2.setComponent(new android.content.ComponentName("com.yunke.enterprisep", "com.yunkelib.newitem.yingyong.salesvoice.activity.U_VoiceLiebiaoActivity"));
                    this.this$0.startActivityForResult(v2_2, 0);
                    com.yunke.shenlanvoice.activity.VoiceActivity.access$600(this.this$0);
                }
            } else {
                this.this$0.finish();
                com.yunke.shenlanvoice.activity.VoiceActivity.access$600(this.this$0);
            }
        } else {
            com.yunke.shenlanvoice.activity.VoiceActivity.access$500(this.this$0);
        }
        com.yunke.shenlanvoice.activity.VoiceActivity.access$700(this.this$0).postDelayed(com.yunke.shenlanvoice.activity.VoiceActivity$4$$ExternalSyntheticLambda0.INSTANCE, 1000);
        return;
    }
}
