package com.yunke.helper.ui.followersWork.tiktok;
public final class TiktokFollowerSettingActivity$initView$1 implements com.yunke.helper.ui.followersWork.view.TypeFollowersChooseFromGroupView$OnTaskTypeSelectedListener {
    final synthetic com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity a;

    TiktokFollowerSettingActivity$initView$1(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(int p1, boolean p2)
    {
        androidx.constraintlayout.widget.ConstraintLayout v1_1 = com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity.P(this.a);
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        int v2_1;
        if (p2 == 0) {
            v2_1 = 8;
        } else {
            v2_1 = 0;
        }
        v1_1.clCommentFilterWords.setVisibility(v2_1);
        return;
    }
}
