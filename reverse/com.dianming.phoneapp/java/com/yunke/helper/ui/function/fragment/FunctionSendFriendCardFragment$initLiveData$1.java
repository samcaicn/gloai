package com.yunke.helper.ui.function.fragment;
final class FunctionSendFriendCardFragment$initLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment a;

    FunctionSendFriendCardFragment$initLiveData$1(com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.model.HomeFunctionItem p12)
    {
        com.yunke.helper.ui.databinding.LayoutFunctionTabBinding v1_4 = com.yunke.util.GsonUtils.a.d(p12);
        com.yunke.helper.ui.function.FunctionUiHelper v2_2 = new StringBuilder();
        v2_2.append("-----homeFunctionItem--");
        v2_2.append(v1_4);
        com.yunke.util.LogUtils.a.c(v2_2.toString());
        android.widget.TextView v0_1 = this.a;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p12, "item");
        com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment.u(v0_1, p12);
        android.widget.TextView v0_3 = com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment.p(this.a);
        com.yunke.helper.ui.databinding.LayoutFunctionTabBinding v1_3 = 0;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        android.widget.TextView v0_5 = v0_3.layoutTab.tvLeft;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "binding.layoutTab.tvLeft");
        android.widget.TextView v4_2 = com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment.p(this.a);
        if (v4_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_2 = 0;
        }
        android.widget.TextView v4_4 = v4_2.layoutTab.tvCenter;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "binding.layoutTab.tvCenter");
        android.widget.TextView v5_2 = com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment.p(this.a);
        if (v5_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_2 = 0;
        }
        android.widget.TextView v5_4 = v5_2.layoutTab.tvRight;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_4, "binding.layoutTab.tvRight");
        androidx.constraintlayout.widget.ConstraintLayout v6_2 = com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment.p(this.a);
        if (v6_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_2 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v6_4 = v6_2.layoutTab.clTab;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_4, "binding.layoutTab.clTab");
        androidx.constraintlayout.widget.ConstraintLayout v7_2 = com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment.p(this.a);
        if (v7_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_2 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v7_4 = v7_2.layoutTab.clCenter;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_4, "binding.layoutTab.clCenter");
        androidx.constraintlayout.widget.ConstraintLayout v8_2 = com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment.p(this.a);
        if (v8_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v8_2 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v8_4 = v8_2.layoutTab.clRight;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_4, "binding.layoutTab.clRight");
        android.widget.TextView v9_2 = com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment.p(this.a);
        if (v9_2 != null) {
            v1_3 = v9_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        com.yunke.helper.ui.function.FunctionUiHelper.a.c(v0_5, v4_4, v5_4, v6_4, v7_4, v8_4, v1_3.layoutTab.tvTabTitle, p12.getTabItem());
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.model.HomeFunctionItem) p1));
        return kotlin.Unit.INSTANCE;
    }
}
