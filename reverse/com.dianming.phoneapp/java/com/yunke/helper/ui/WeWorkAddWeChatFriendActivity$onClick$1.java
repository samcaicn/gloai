package com.yunke.helper.ui;
public final class WeWorkAddWeChatFriendActivity$onClick$1 implements com.yunke.helper.ui.SelectAddCountDialog$onSelectBtnClickListener {
    final synthetic com.yunke.helper.ui.WeWorkAddWeChatFriendActivity a;

    WeWorkAddWeChatFriendActivity$onClick$1(com.yunke.helper.ui.WeWorkAddWeChatFriendActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "text");
        int v0_4 = com.yunke.helper.ui.WeWorkAddWeChatFriendActivity.K(this.a);
        com.yunke.helper.ui.databinding.ActivityWeworkAddWechatFriendBinding v1 = 0;
        if (v0_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.llAddTime.setText(p4);
        android.widget.TextView v4_2 = com.yunke.helper.ui.WeWorkAddWeChatFriendActivity.K(this.a);
        if (v4_2 != null) {
            v1 = v4_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.llAddTime.setSelected(1);
        return;
    }

    public void onSelectCancel()
    {
        android.widget.TextView v0_4 = com.yunke.helper.ui.WeWorkAddWeChatFriendActivity.K(this.a);
        int v1_0 = 0;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.llAddTime.setText("无");
        android.widget.TextView v0_2 = com.yunke.helper.ui.WeWorkAddWeChatFriendActivity.K(this.a);
        if (v0_2 != null) {
            v1_0 = v0_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.llAddTime.setSelected(0);
        return;
    }
}
