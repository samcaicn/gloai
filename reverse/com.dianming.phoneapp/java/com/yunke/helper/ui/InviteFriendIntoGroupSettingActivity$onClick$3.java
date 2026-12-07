package com.yunke.helper.ui;
public final class InviteFriendIntoGroupSettingActivity$onClick$3 implements com.yunke.helper.ui.SelectAddCountDialog$onSelectBtnClickListener {
    final synthetic com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity a;

    InviteFriendIntoGroupSettingActivity$onClick$3(com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "text");
        String v0_8 = com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.M(this.a);
        String v1_0 = 0;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        v0_8.addStart.setSelected((kotlin.jvm.internal.Intrinsics.areEqual("1", p6) ^ 1));
        String v0_2 = this.a;
        android.widget.TextView v6_1 = Integer.valueOf(p6);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "valueOf(text)");
        com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.S(v0_2, v6_1.intValue());
        android.widget.TextView v6_4 = com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.M(this.a);
        if (v6_4 != null) {
            v1_0 = v6_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        android.widget.TextView v6_5 = v1_0.addStart;
        String v0_10 = String.format("从第%s个微信好友开始添加", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.O(this.a))}), 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "format(format, *args)");
        v6_5.setText(v0_10);
        return;
    }

    public void onSelectCancel()
    {
        String v1_0 = 0;
        if (com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.O(this.a) <= 1) {
            android.widget.TextView v0_1 = com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.M(this.a);
            if (v0_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_1 = 0;
            }
            v0_1.addStart.setSelected(0);
            com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.S(this.a, 1);
            android.widget.TextView v0_6 = com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.M(this.a);
            if (v0_6 != null) {
                v1_0 = v0_6;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1_0.addStart.setText("从第1个微信好友开始邀请");
            return;
        } else {
            android.widget.TextView v0_9 = com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.M(this.a);
            if (v0_9 != null) {
                v1_0 = v0_9;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1_0.addStart.setSelected(1);
            return;
        }
    }
}
