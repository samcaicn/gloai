package com.yunke.helper.ui.materialHome.aiWork;
public final class AiTiktokGrowUpSettingActivity$initView$4$1 implements com.yunke.helper.dialog.TiktokKjDialog$OnViewClickListener {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity a;

    AiTiktokGrowUpSettingActivity$initView$4$1(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a()
    {
        android.content.Intent v0_1 = new android.content.Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        v0_1.setData(android.net.Uri.fromParts("package", this.a.getPackageName(), 0));
        this.a.startActivity(v0_1);
        return;
    }

    public void onClick()
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingActivity.O(this.a);
        return;
    }
}
