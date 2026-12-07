package com.yunke.shenlanvoice.weight;
 class PublicPopup$1 extends android.os.CountDownTimer {
    final synthetic com.yunke.shenlanvoice.weight.PublicPopup this$0;

    PublicPopup$1(com.yunke.shenlanvoice.weight.PublicPopup p1, long p2, long p4)
    {
        this.this$0 = p1;
        super(p2, p4);
        return;
    }

    public void onFinish()
    {
        this.this$0.dismiss();
        return;
    }

    public void onTick(long p4)
    {
        com.yunke.shenlanvoice.weight.PublicPopup.access$100(this.this$0).mTvContent.setText(android.text.Html.fromHtml(new StringBuilder().append(com.yunke.shenlanvoice.weight.PublicPopup.access$000(this.this$0)).append("<font color=\'blue\'>(").append((p4 / 1000)).append("s)</font>").toString()));
        return;
    }
}
