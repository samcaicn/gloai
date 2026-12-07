package com.yunke.helper.ui.function.fragment;
final class FunctionSendFriendCardFragment$labelLeftList$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment a;

    FunctionSendFriendCardFragment$labelLeftList$2(com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment p1)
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
        java.util.List v0_1 = com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment.p(this.a);
        android.widget.TextView v1_0 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        java.util.List v0_6 = v0_1.layoutLabel.clLabelLeft;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "binding.layoutLabel.clLabelLeft");
        android.widget.TextView v3_2 = com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment.p(this.a);
        if (v3_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_2 = 0;
        }
        android.widget.TextView v3_4 = v3_2.layoutLabel.tvLeftTop;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "binding.layoutLabel.tvLeftTop");
        int v4_2 = com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment.p(this.a);
        if (v4_2 != 0) {
            v1_0 = v4_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        android.widget.TextView v1_2 = v1_0.layoutLabel.tvLeftBottom;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "binding.layoutLabel.tvLeftBottom");
        android.view.View[] v2_2 = new android.view.View[3];
        v2_2[0] = v0_6;
        v2_2[1] = v3_4;
        v2_2[2] = v1_2;
        return kotlin.collections.CollectionsKt.listOf(v2_2);
    }
}
