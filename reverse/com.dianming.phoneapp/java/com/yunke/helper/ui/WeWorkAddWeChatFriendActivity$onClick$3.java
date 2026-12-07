package com.yunke.helper.ui;
final class WeWorkAddWeChatFriendActivity$onClick$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.ui.WeWorkAddWeChatFriendActivity a;

    WeWorkAddWeChatFriendActivity$onClick$3(com.yunke.helper.ui.WeWorkAddWeChatFriendActivity p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public final Boolean invoke()
    {
        String v1_3 = com.yunke.helper.ui.WeWorkAddWeChatFriendActivity.K(this.a);
        Integer v2_0 = 0;
        if (v1_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_3 = 0;
        }
        String v1_2 = v1_3.etVerify.getText().toString();
        com.yunke.helper.ui.databinding.ActivityWeworkAddWechatFriendBinding v4_1 = com.yunke.helper.ui.WeWorkAddWeChatFriendActivity.K(this.a);
        if (v4_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_1 = 0;
        }
        Integer v2_4;
        int v5_1 = 0;
        if (!kotlin.jvm.internal.Intrinsics.areEqual("无", v4_1.llAddTime.getText().toString())) {
            com.yunke.helper.ui.databinding.ActivityWeworkAddWechatFriendBinding v4_7 = com.yunke.helper.ui.WeWorkAddWeChatFriendActivity.K(this.a);
            if (v4_7 != null) {
                v2_0 = v4_7;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v2_4 = Integer.valueOf(v2_0.llAddTime.getText().toString());
        } else {
            v2_4 = Integer.valueOf(0);
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "if (\"无\" == binding.llAdd…                        )");
        Integer v2_5 = v2_4.intValue();
        if (com.yunke.helper.ui.WeWorkAddWeChatFriendActivity.L(this.a) > 0) {
            v5_1 = (com.yunke.helper.ui.WeWorkAddWeChatFriendActivity.L(this.a) - 1);
        }
        return Boolean.valueOf(com.yunke.helper.script.wework.WeworkAddWechatFriend.a.h(v1_2, v2_5, v5_1));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
