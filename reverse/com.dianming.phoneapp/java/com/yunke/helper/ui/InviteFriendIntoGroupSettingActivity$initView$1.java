package com.yunke.helper.ui;
public final class InviteFriendIntoGroupSettingActivity$initView$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity a;

    InviteFriendIntoGroupSettingActivity$initView$1(com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.common.net.entity.DataStringEntity p3)
    {
        com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity v0 = this.a;
        kotlin.jvm.internal.Intrinsics.checkNotNull(p3);
        int v3_2 = Integer.valueOf(p3.getData());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "valueOf(body!!.data)");
        com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.T(v0, v3_2.intValue());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.common.net.entity.DataStringEntity) p1));
        return;
    }
}
