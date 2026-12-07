package com.yunke.helper.ui;
 class CollectionMassSendGroupSettingActivity$2 implements com.yunke.view.TitlebarUI$a {
    final synthetic com.yunke.helper.ui.CollectionMassSendGroupSettingActivity a;

    CollectionMassSendGroupSettingActivity$2(com.yunke.helper.ui.CollectionMassSendGroupSettingActivity p1)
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
        com.yunke.helper.ui.web.OperationVideoWebActivity.R(this.a, "发收藏到群组", String.valueOf(63));
        return;
    }
}
