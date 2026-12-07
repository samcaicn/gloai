package com.yunke.helper.ui;
public final class GroupAddFriendSettingActivity$initView$5$1 implements com.yunke.helper.ui.SelectAddCountDialog$onSelectBtnClickListener {
    final synthetic int a;
    final synthetic com.yunke.helper.ui.GroupAddFriendSettingActivity b;

    GroupAddFriendSettingActivity$initView$5$1(int p1, com.yunke.helper.ui.GroupAddFriendSettingActivity p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "text");
        try {
            int v5_2 = Math.min(Integer.parseInt(p5), this.a);
            com.yunke.helper.ui.GroupAddFriendSettingActivity v0_1 = this.b.findViewById(2131365225);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_1, "null cannot be cast to non-null type android.widget.TextView");
            com.yunke.helper.ui.GroupAddFriendSettingActivity v0_2 = ((android.widget.TextView) v0_1);
            String v1_2 = String.format("%s个", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(v5_2)}), 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "format(format, *args)");
            v0_2.setText(v1_2);
            com.yunke.helper.ui.GroupAddFriendSettingActivity.T(this.b, v5_2);
        } catch (Exception) {
        }
        return;
    }

    public void onSelectCancel()
    {
        return;
    }
}
