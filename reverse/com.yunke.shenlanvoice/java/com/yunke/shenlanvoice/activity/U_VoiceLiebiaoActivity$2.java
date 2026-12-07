package com.yunke.shenlanvoice.activity;
 class U_VoiceLiebiaoActivity$2 extends com.yunke.shenlanvoice.http.RequestListener {
    final synthetic com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity this$0;

    U_VoiceLiebiaoActivity$2(com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity p1)
    {
        this.this$0 = p1;
        return;
    }

    public void onError(String p2)
    {
        com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity.access$400(this.this$0).finishRefresh();
        com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity.access$400(this.this$0).finishLoadMore();
        com.yunke.shenlanvoice.Utils.MSToast.showCenter(p2);
        return;
    }

    public void onSuccess(String p3)
    {
        com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity.access$400(this.this$0).finishRefresh();
        com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity.access$400(this.this$0).finishLoadMore();
        com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity v3_2 = ((com.yunke.shenlanvoice.model.U_VoiceEditVM) com.yunke.shenlanvoice.http.GsonUtils.object(p3, com.yunke.shenlanvoice.model.U_VoiceEditVM));
        if (!v3_2.getCode().equals("10000")) {
            com.yunke.shenlanvoice.Utils.MSToast.showCenter(v3_2.getMessage());
        } else {
            if (v3_2.getData().getPage().isEmpty()) {
                if (com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity.access$700(this.this$0) > 1) {
                    com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity.access$710(this.this$0);
                }
            } else {
                com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity.access$500(this.this$0).addAll(v3_2.getData().getPage());
                com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity.access$600(this.this$0).setDatas(com.yunke.shenlanvoice.activity.U_VoiceLiebiaoActivity.access$500(this.this$0));
            }
        }
        return;
    }
}
