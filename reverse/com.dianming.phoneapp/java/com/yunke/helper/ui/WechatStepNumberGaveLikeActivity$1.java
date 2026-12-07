package com.yunke.helper.ui;
 class WechatStepNumberGaveLikeActivity$1 implements com.yunke.helper.ui.SelectAddCountDialog$onSelectBtnClickListener {
    final synthetic com.yunke.helper.ui.WechatStepNumberGaveLikeActivity a;

    WechatStepNumberGaveLikeActivity$1(com.yunke.helper.ui.WechatStepNumberGaveLikeActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        com.yunke.helper.ui.WechatStepNumberGaveLikeActivity.M(this.a).setSelected(1);
        com.yunke.helper.ui.WechatStepNumberGaveLikeActivity.M(this.a).setText(p3);
        return;
    }

    public void onSelectCancel()
    {
        com.yunke.helper.ui.WechatStepNumberGaveLikeActivity.M(this.a).setSelected(0);
        com.yunke.helper.ui.WechatStepNumberGaveLikeActivity.M(this.a).setText("不限制");
        return;
    }
}
