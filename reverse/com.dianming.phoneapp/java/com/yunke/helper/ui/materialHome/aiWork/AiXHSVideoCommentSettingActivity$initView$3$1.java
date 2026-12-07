package com.yunke.helper.ui.materialHome.aiWork;
public final class AiXHSVideoCommentSettingActivity$initView$3$1 implements com.yunke.helper.dialog.TiktokKjDialog$OnViewClickListener {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AiXHSVideoCommentSettingActivity a;

    AiXHSVideoCommentSettingActivity$initView$3$1(com.yunke.helper.ui.materialHome.aiWork.AiXHSVideoCommentSettingActivity p1)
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
        com.yunke.helper.ui.materialHome.aiWork.AiXHSVideoCommentSettingActivity.a0(this.a);
        return;
    }
}
