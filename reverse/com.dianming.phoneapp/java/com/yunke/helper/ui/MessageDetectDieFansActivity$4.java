package com.yunke.helper.ui;
 class MessageDetectDieFansActivity$4 implements com.yunke.view.TitlebarUI$a {
    final synthetic com.yunke.helper.ui.MessageDetectDieFansActivity a;

    MessageDetectDieFansActivity$4(com.yunke.helper.ui.MessageDetectDieFansActivity p1)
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
        com.yunke.helper.ui.web.OperationVideoWebActivity.R(this.a, "消息检测死粉", String.valueOf(11));
        return;
    }
}
