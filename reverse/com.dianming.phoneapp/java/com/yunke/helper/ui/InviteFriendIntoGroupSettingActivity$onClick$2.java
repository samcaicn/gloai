package com.yunke.helper.ui;
public final class InviteFriendIntoGroupSettingActivity$onClick$2 implements com.yunke.helper.ui.SelectAddCountDialog$onSelectBtnClickListener {
    final synthetic com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity a;

    InviteFriendIntoGroupSettingActivity$onClick$2(com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "text");
        com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.Q(this.a, p4);
        android.widget.TextView v4_1 = com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.M(this.a);
        String v0_1 = 0;
        if (v4_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_1 = 0;
        }
        v4_1.editText.setSelected(1);
        android.widget.TextView v4_4 = com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.M(this.a);
        if (v4_4 != null) {
            v0_1 = v4_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v0_1.editText.setText(com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.N(this.a));
        return;
    }

    public void onSelectCancel()
    {
        android.widget.TextView v0_4 = com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.M(this.a);
        String v1_0 = 0;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.editText.setSelected(0);
        android.widget.TextView v0_2 = com.yunke.helper.ui.InviteFriendIntoGroupSettingActivity.M(this.a);
        if (v0_2 != null) {
            v1_0 = v0_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.editText.setText("所有好友");
        return;
    }
}
