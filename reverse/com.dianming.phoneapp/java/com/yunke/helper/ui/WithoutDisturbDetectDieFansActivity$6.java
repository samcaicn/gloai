package com.yunke.helper.ui;
 class WithoutDisturbDetectDieFansActivity$6 implements com.yunke.helper.ui.SelectAddCountDialog$onSelectBtnClickListener {
    final synthetic com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity a;

    WithoutDisturbDetectDieFansActivity$6(com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity.V(this.a, Integer.valueOf(p3).intValue());
        com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity.P(this.a).setText(String.format("从第%s个微信好友开始检测", new Object[] {Integer.valueOf(com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity.M(this.a))})));
        return;
    }

    public void onSelectCancel()
    {
        com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity.V(this.a, 1);
        com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity.P(this.a).setText(String.format("从第%s个微信好友开始检测", new Object[] {Integer.valueOf(com.yunke.helper.ui.WithoutDisturbDetectDieFansActivity.M(this.a))})));
        return;
    }
}
