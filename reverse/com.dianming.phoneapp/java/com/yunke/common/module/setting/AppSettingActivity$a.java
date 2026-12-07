package com.yunke.common.module.setting;
 class AppSettingActivity$a implements android.view.View$OnClickListener {
    final synthetic androidx.appcompat.app.AlertDialog a;
    final synthetic com.yunke.common.module.setting.AppSettingActivity b;

    AppSettingActivity$a(com.yunke.common.module.setting.AppSettingActivity p1, androidx.appcompat.app.AlertDialog p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void onClick(android.view.View p2)
    {
        com.yunke.common.i.c().t(this.b);
        this.a.dismiss();
        return;
    }
}
