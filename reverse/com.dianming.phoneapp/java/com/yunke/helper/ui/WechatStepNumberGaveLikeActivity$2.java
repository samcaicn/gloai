package com.yunke.helper.ui;
 class WechatStepNumberGaveLikeActivity$2 implements com.yunke.view.TitlebarUI$a {
    final synthetic com.yunke.helper.ui.WechatStepNumberGaveLikeActivity a;

    WechatStepNumberGaveLikeActivity$2(com.yunke.helper.ui.WechatStepNumberGaveLikeActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onTitleLeftClick(android.view.View p1)
    {
        this.a.finish();
        return;
    }

    public void onTitleRightClick(android.view.View p3)
    {
        com.yunke.helper.ui.web.OperationVideoWebActivity.R(this.a, "微信运动点赞", String.valueOf(52));
        return;
    }
}
