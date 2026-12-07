package com.yunke.helper.ui.function.fragment;
final class FunctionLikeCommentFragment$tabUIItems$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.ui.function.fragment.FunctionLikeCommentFragment a;

    FunctionLikeCommentFragment$tabUIItems$2(com.yunke.helper.ui.function.fragment.FunctionLikeCommentFragment p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }

    public final java.util.List invoke()
    {
        com.yunke.repository.model.TabUIItem v1_5 = com.yunke.helper.ui.function.fragment.FunctionLikeCommentFragment.p(this.a).layoutTab.tvLeft;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "binding.layoutTab.tvLeft");
        com.yunke.repository.model.TabUIItem v2_2 = com.yunke.helper.ui.function.fragment.FunctionLikeCommentFragment.p(this.a).layoutTab.ivLeft;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "binding.layoutTab.ivLeft");
        java.util.List v0_1 = new com.yunke.repository.model.TabUIItem(v1_5, v2_2, "left");
        com.yunke.repository.model.TabUIItem v2_6 = com.yunke.helper.ui.function.fragment.FunctionLikeCommentFragment.p(this.a).layoutTab.tvCenter;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "binding.layoutTab.tvCenter");
        android.widget.TextView v3_6 = com.yunke.helper.ui.function.fragment.FunctionLikeCommentFragment.p(this.a).layoutTab.ivCenter;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_6, "binding.layoutTab.ivCenter");
        com.yunke.repository.model.TabUIItem v1_3 = new com.yunke.repository.model.TabUIItem(v2_6, v3_6, "center");
        android.widget.TextView v3_10 = com.yunke.helper.ui.function.fragment.FunctionLikeCommentFragment.p(this.a).layoutTab.tvRight;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_10, "binding.layoutTab.tvRight");
        android.widget.ImageView v4_6 = com.yunke.helper.ui.function.fragment.FunctionLikeCommentFragment.p(this.a).layoutTab.ivRight;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_6, "binding.layoutTab.ivRight");
        return kotlin.collections.CollectionsKt.listOf(new com.yunke.repository.model.TabUIItem[] {v0_1, v1_3, new com.yunke.repository.model.TabUIItem(v3_10, v4_6, "right")}));
    }
}
