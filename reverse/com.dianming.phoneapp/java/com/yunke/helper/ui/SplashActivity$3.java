package com.yunke.helper.ui;
 class SplashActivity$3 extends k2.i {
    final synthetic com.yunke.helper.ui.SplashActivity a;

    SplashActivity$3(com.yunke.helper.ui.SplashActivity p1)
    {
        this.a = p1;
        return;
    }

    public static synthetic void j(com.yunke.helper.ui.SplashActivity$3 p0)
    {
        com.yunke.helper.utils.n.b(p0.a.getApplicationContext());
        return;
    }

    public void h(com.lxj.xpopup.core.BasePopupView p5)
    {
        super.h(p5);
        if (com.yunke.common.utils.b0.b("key_privacy_agreement", 0)) {
            com.umeng.commonsdk.UMConfigure.init(this.a.getApplicationContext(), "5ccfa63f3fc195f120000ceb", "WEI_XIAO_ZHU", 1, "d62bc26d355c72b696c69d9be558cc0b");
            new Thread(new com.yunke.helper.ui.t6(this)).start();
            com.yunke.helper.ui.SplashActivity.R(this.a);
        }
        return;
    }
}
