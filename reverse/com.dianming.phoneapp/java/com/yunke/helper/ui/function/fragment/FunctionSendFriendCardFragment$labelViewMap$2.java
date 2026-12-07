package com.yunke.helper.ui.function.fragment;
final class FunctionSendFriendCardFragment$labelViewMap$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment a;

    FunctionSendFriendCardFragment$labelViewMap$2(com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }

    public final java.util.Map invoke()
    {
        kotlin.Pair v4_3 = com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment.r(this.a);
        kotlin.Pair v5_0 = com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment.p(this.a);
        com.yunke.helper.ui.databinding.FragmentSendFriendCardBinding v6 = 0;
        if (v5_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_0 = 0;
        }
        kotlin.Pair v4_1 = kotlin.TuplesKt.to("left", kotlin.TuplesKt.to(v4_3, v5_0.layoutLabel.ivLabelLeft));
        kotlin.Pair v5_5 = com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment.p(this.a);
        if (v5_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_5 = 0;
        }
        kotlin.Pair v5_7 = v5_5.layoutLabel.clLabelCenter;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_7, "binding.layoutLabel.clLabelCenter");
        androidx.constraintlayout.widget.ConstraintLayout v8_2 = com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment.p(this.a);
        if (v8_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v8_2 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v8_4 = v8_2.layoutLabel.tvCenterTop;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_4, "binding.layoutLabel.tvCenterTop");
        android.widget.TextView v9_2 = com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment.p(this.a);
        if (v9_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v9_2 = 0;
        }
        android.widget.TextView v9_4 = v9_2.layoutLabel.tvCenterBottom;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_4, "binding.layoutLabel.tvCenterBottom");
        android.widget.TextView v10_1 = new android.view.View[3];
        v10_1[0] = v5_7;
        v10_1[1] = v8_4;
        v10_1[2] = v9_4;
        kotlin.Pair v5_8 = kotlin.collections.CollectionsKt.listOf(v10_1);
        androidx.constraintlayout.widget.ConstraintLayout v8_6 = com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment.p(this.a);
        if (v8_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v8_6 = 0;
        }
        kotlin.Pair v5_11 = kotlin.TuplesKt.to("center", kotlin.TuplesKt.to(v5_8, v8_6.layoutLabel.ivLabelCenter));
        androidx.constraintlayout.widget.ConstraintLayout v8_11 = com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment.p(this.a);
        if (v8_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v8_11 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v8_13 = v8_11.layoutLabel.clLabelRight;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_13, "binding.layoutLabel.clLabelRight");
        android.widget.TextView v9_7 = com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment.p(this.a);
        if (v9_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v9_7 = 0;
        }
        android.widget.TextView v9_9 = v9_7.layoutLabel.tvRightTop;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_9, "binding.layoutLabel.tvRightTop");
        android.widget.TextView v10_4 = com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment.p(this.a);
        if (v10_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v10_4 = 0;
        }
        android.widget.TextView v10_6 = v10_4.layoutLabel.tvRightBottom;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_6, "binding.layoutLabel.tvRightBottom");
        android.view.View[] v3_0 = new android.view.View[3];
        v3_0[0] = v8_13;
        v3_0[1] = v9_9;
        v3_0[2] = v10_6;
        java.util.Map v0_1 = kotlin.collections.CollectionsKt.listOf(v3_0);
        String v1_2 = com.yunke.helper.ui.function.fragment.FunctionSendFriendCardFragment.p(this.a);
        if (v1_2 != null) {
            v6 = v1_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        return kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {v4_1, v5_11, kotlin.TuplesKt.to("right", kotlin.TuplesKt.to(v0_1, v6.layoutLabel.ivLabelRight))}));
    }
}
