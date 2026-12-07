package com.yunke.helper.ui.followersWork.tiktok;
public final class TiktokFollowerSettingActivity$bindListener$1$1 implements com.yunke.helper.dialog.TiktokKjDialog$OnViewClickListener {
    final synthetic com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity a;

    TiktokFollowerSettingActivity$bindListener$1$1(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity p1)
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
        com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity.M(this.a);
        return;
    }
}
