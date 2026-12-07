package com.yunke.helper.ui.function.fragment;
public final class FunctionAddFriendsFragment$initData$2 implements com.yunke.view.switchButton.SwitchChangeListener {
    final synthetic com.yunke.helper.ui.function.fragment.FunctionAddFriendsFragment a;

    FunctionAddFriendsFragment$initData$2(com.yunke.helper.ui.function.fragment.FunctionAddFriendsFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(boolean p5, com.yunke.view.switchButton.SwitchButton p6)
    {
        androidx.constraintlayout.widget.ConstraintLayout v6_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "button");
        androidx.constraintlayout.widget.ConstraintLayout v6_9 = com.yunke.helper.ui.function.fragment.FunctionAddFriendsFragment.t(this.a).e(com.yunke.helper.ui.function.fragment.FunctionAddFriendsFragment.s(this.a));
        String v0_1 = 0;
        if (v6_9 == null) {
            v6_1 = 0;
        } else {
            v6_1 = v6_9.getTabText();
        }
        kotlin.jvm.internal.Intrinsics.checkNotNull(v6_1);
        int v3 = 0;
        if (!kotlin.text.StringsKt.contains$default(v6_1, "通讯录", 0, 2, 0)) {
            androidx.constraintlayout.widget.ConstraintLayout v6_5 = com.yunke.helper.ui.function.fragment.FunctionAddFriendsFragment.r(this.a);
            if (v6_5 != null) {
                v0_1 = v6_5;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            if (!p5) {
                v3 = 8;
            }
            v0_1.clRemarkEditSetting.setVisibility(v3);
        }
        return;
    }
}
