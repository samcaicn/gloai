package com.yunke.helper.ui.followersWork.tiktok;
public final class TiktokFollowerSettingActivity$initDialog$1 implements com.yunke.helper.ui.tiktok.TiktokChooseLabelDialogFragment$OnClickListener {
    final synthetic com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity a;

    TiktokFollowerSettingActivity$initDialog$1(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity.Q(this.a).clear();
        if (!p2.isEmpty()) {
            com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity.Q(this.a).addAll(p2);
            com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity.O(this.a);
            return;
        } else {
            com.yunke.helper.ui.followersWork.tiktok.TiktokFollowerSettingActivity.O(this.a);
            return;
        }
    }
}
