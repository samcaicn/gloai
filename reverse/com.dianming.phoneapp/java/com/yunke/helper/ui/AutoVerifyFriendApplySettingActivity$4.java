package com.yunke.helper.ui;
 class AutoVerifyFriendApplySettingActivity$4 extends com.yunke.net.a {
    final synthetic android.app.Activity a;
    final synthetic String b;
    final synthetic com.yunke.helper.ui.AutoVerifyFriendApplySettingActivity c;

    AutoVerifyFriendApplySettingActivity$4(com.yunke.helper.ui.AutoVerifyFriendApplySettingActivity p1, android.app.Activity p2, String p3)
    {
        this.c = p1;
        this.a = p2;
        this.b = p3;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p5)
    {
        String v5_4 = ((com.yunke.common.net.entity.StatsInfoEntity) p5.getData());
        if (v5_4 != null) {
            com.yunke.helper.ui.AutoVerifyFriendApplySettingActivity.L(this.c).a(this.a, this.b, String.valueOf(v5_4.getCount()), "累计添加");
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
