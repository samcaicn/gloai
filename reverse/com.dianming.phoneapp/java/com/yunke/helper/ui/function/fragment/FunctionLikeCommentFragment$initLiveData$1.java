package com.yunke.helper.ui.function.fragment;
final class FunctionLikeCommentFragment$initLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.function.fragment.FunctionLikeCommentFragment a;

    FunctionLikeCommentFragment$initLiveData$1(com.yunke.helper.ui.function.fragment.FunctionLikeCommentFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.model.HomeFunctionItem p10)
    {
        android.widget.TextView v1_3 = com.yunke.helper.ui.function.fragment.FunctionLikeCommentFragment.p(this.a).layoutTab.tvLeft;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "binding.layoutTab.tvLeft");
        android.widget.TextView v2_2 = com.yunke.helper.ui.function.fragment.FunctionLikeCommentFragment.p(this.a).layoutTab.tvCenter;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "binding.layoutTab.tvCenter");
        android.widget.TextView v3_4 = com.yunke.helper.ui.function.fragment.FunctionLikeCommentFragment.p(this.a).layoutTab.tvRight;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "binding.layoutTab.tvRight");
        androidx.constraintlayout.widget.ConstraintLayout v4_4 = com.yunke.helper.ui.function.fragment.FunctionLikeCommentFragment.p(this.a).layoutTab.clTab;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "binding.layoutTab.clTab");
        androidx.constraintlayout.widget.ConstraintLayout v5_4 = com.yunke.helper.ui.function.fragment.FunctionLikeCommentFragment.p(this.a).layoutTab.clCenter;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_4, "binding.layoutTab.clCenter");
        androidx.constraintlayout.widget.ConstraintLayout v6_4 = com.yunke.helper.ui.function.fragment.FunctionLikeCommentFragment.p(this.a).layoutTab.clRight;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_4, "binding.layoutTab.clRight");
        com.yunke.helper.ui.function.FunctionUiHelper.a.c(v1_3, v2_2, v3_4, v4_4, v5_4, v6_4, com.yunke.helper.ui.function.fragment.FunctionLikeCommentFragment.p(this.a).layoutTab.tvTabTitle, p10.getTabItem());
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.model.HomeFunctionItem) p1));
        return kotlin.Unit.INSTANCE;
    }
}
