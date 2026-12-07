package com.yunke.helper.ui.function.fragment;
final class FunctionClearNonFriendFragment$tabUIItems$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment a;

    FunctionClearNonFriendFragment$tabUIItems$2(com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment p1)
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
        com.yunke.repository.model.TabUIItem v1_3 = com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment.p(this.a);
        android.widget.ImageView v2_0 = 0;
        if (v1_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_3 = 0;
        }
        com.yunke.repository.model.TabUIItem v1_1 = v1_3.layoutTab.tvLeft;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "binding.layoutTab.tvLeft");
        com.yunke.repository.model.TabUIItem v4_2 = com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment.p(this.a);
        if (v4_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_2 = 0;
        }
        com.yunke.repository.model.TabUIItem v4_4 = v4_2.layoutTab.ivLeft;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "binding.layoutTab.ivLeft");
        java.util.List v0_1 = new com.yunke.repository.model.TabUIItem(v1_1, v4_4, "left");
        com.yunke.repository.model.TabUIItem v4_6 = com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment.p(this.a);
        if (v4_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_6 = 0;
        }
        com.yunke.repository.model.TabUIItem v4_8 = v4_6.layoutTab.tvCenter;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_8, "binding.layoutTab.tvCenter");
        android.widget.TextView v5_4 = com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment.p(this.a);
        if (v5_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_4 = 0;
        }
        android.widget.TextView v5_6 = v5_4.layoutTab.ivCenter;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_6, "binding.layoutTab.ivCenter");
        com.yunke.repository.model.TabUIItem v1_4 = new com.yunke.repository.model.TabUIItem(v4_8, v5_6, "center");
        android.widget.TextView v5_8 = com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment.p(this.a);
        if (v5_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_8 = 0;
        }
        android.widget.TextView v5_10 = v5_8.layoutTab.tvRight;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_10, "binding.layoutTab.tvRight");
        com.yunke.helper.ui.databinding.FragmentClearNonFriendBinding v6_4 = com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment.p(this.a);
        if (v6_4 != null) {
            v2_0 = v6_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        android.widget.ImageView v2_2 = v2_0.layoutTab.ivRight;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "binding.layoutTab.ivRight");
        return kotlin.collections.CollectionsKt.listOf(new com.yunke.repository.model.TabUIItem[] {v0_1, v1_4, new com.yunke.repository.model.TabUIItem(v5_10, v2_2, "right")}));
    }
}
