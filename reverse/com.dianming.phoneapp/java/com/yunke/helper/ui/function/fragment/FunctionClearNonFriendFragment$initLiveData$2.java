package com.yunke.helper.ui.function.fragment;
final class FunctionClearNonFriendFragment$initLiveData$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment a;

    FunctionClearNonFriendFragment$initLiveData$2(com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(String p8)
    {
        com.yunke.helper.ui.function.FunctionUiHelper v1_3 = com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment.q(this.a);
        android.content.Context v2_2 = new StringBuilder();
        v2_2.append("currentTab--");
        v2_2.append(v1_3);
        v2_2.append("---tab---");
        v2_2.append(p8);
        com.yunke.util.LogUtils.a.c(v2_2.toString());
        com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment v0_1 = this.a;
        android.content.Context v2_0 = v0_1.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "requireContext()");
        androidx.constraintlayout.widget.ConstraintLayout v3_2 = com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment.p(this.a);
        if (v3_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_2 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v3_4 = v3_2.clParent;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "binding.clParent");
        String v4_2 = com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment.q(this.a);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p8, "it");
        com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment.t(v0_1, com.yunke.helper.ui.function.FunctionUiHelper.a.x(v2_0, v3_4, v4_2, p8, new com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment$initLiveData$2$1(this.a)));
        return;
    }
}
