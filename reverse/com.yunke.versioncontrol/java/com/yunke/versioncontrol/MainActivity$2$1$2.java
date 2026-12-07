package com.yunke.versioncontrol;
 class MainActivity$2$1$2 implements android.view.View$OnClickListener {
    final synthetic com.yunke.versioncontrol.MainActivity$2$1 this$2;

    public MainActivity$2$1$2(com.yunke.versioncontrol.MainActivity$2$1 p1)
    {
        this.this$2 = p1;
        return;
    }

    public void onClick(android.view.View p3)
    {
        android.content.Intent v3_1 = new android.content.Intent(com.yunke.versioncontrol.utils.UIUtils.getContext(), com.yunke.versioncontrol.activity.AutoUpdateActivity);
        v3_1.setFlags(268435456);
        com.yunke.versioncontrol.utils.UIUtils.getContext().startActivity(v3_1);
        return;
    }
}
