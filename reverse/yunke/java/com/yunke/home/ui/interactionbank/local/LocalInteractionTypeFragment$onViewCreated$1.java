package com.yunke.home.ui.interactionbank.local;
final class LocalInteractionTypeFragment$onViewCreated$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.interactionbank.local.LocalInteractionTypeFragment this$0;

    public LocalInteractionTypeFragment$onViewCreated$1(com.yunke.home.ui.interactionbank.local.LocalInteractionTypeFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((android.view.View) p1));
        return kotlin.l.a;
    }

    public final void invoke(android.view.View p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "it");
        String v9_6 = this.this$0.getParentFragment();
        if ((!(v9_6 instanceof com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment)) || (((com.yunke.home.ui.interactionbank.local.LocalInteractionTabFragment) v9_6).L() != 0)) {
            String v9_3 = com.yunke.home.ui.interactionbank.local.LocalInteractionTypeFragment.C(this.this$0);
            if (v9_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLauncher");
                v9_3 = 0;
            }
            String v5;
            android.content.Context v3_1 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
            android.content.Intent v8_2 = com.yunke.home.ui.interactionbank.local.LocalInteractionTypeFragment.B(this.this$0);
            if (v8_2 != null) {
                v5 = v8_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupVO");
                v5 = 0;
            }
            v9_3.launch(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsActivity$Companion.build$default(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsActivity.Companion, v3_1, 0, v5, 2, 0));
            return;
        } else {
            android.content.Intent v8_6 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_6, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v8_6, "请先添加分组");
            return;
        }
    }
}
