package com.yunke.shenlanvoice.activity;
 class U_VoiceLiebiaoActivity$4 extends com.yunke.shenlanvoice.http.RequestListener {
    final synthetic com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity this$0;

    U_VoiceLiebiaoActivity$4(com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onError(String p1)
    {
        com.yunke.shenlanvoice.Utils.MSToast.showCenter(p1);
        return;
    }

    public void onSuccess(String p3)
    {
        String v3_9 = ((com.yunke.shenlanvoice.model.BaseResponse) com.yunke.shenlanvoice.http.GsonUtils.object(p3, com.yunke.shenlanvoice.model.BaseResponse));
        if (!android.text.TextUtils.equals(v3_9.getCode(), "10000")) {
            com.yunke.shenlanvoice.Utils.MSToast.showCenter(v3_9.getMessage());
        } else {
            com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity.access$600(this.this$0).setSelected(0);
            com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity.access$900(this.this$0).setVisibility(8);
            com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity.access$400(this.this$0).autoRefresh();
        }
        return;
    }
}
