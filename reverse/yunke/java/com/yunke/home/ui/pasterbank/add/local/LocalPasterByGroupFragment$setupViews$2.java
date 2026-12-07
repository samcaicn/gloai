package com.yunke.home.ui.pasterbank.add.local;
final class LocalPasterByGroupFragment$setupViews$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.pasterbank.add.local.LocalPasterByGroupFragment this$0;

    public LocalPasterByGroupFragment$setupViews$2(com.yunke.home.ui.pasterbank.add.local.LocalPasterByGroupFragment p1)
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

    public final void invoke(android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "it");
        int v4_2 = com.yunke.home.ui.pasterbank.add.local.LocalPasterByGroupFragment.N(this.this$0);
        if (v4_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLauncher");
            v4_2 = 0;
        }
        android.content.Intent v3_2 = this.this$0.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "requireContext(...)");
        v4_2.launch(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsActivity$Companion.build$default(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsActivity.Companion, v3_2, 0, 2, 0));
        return;
    }
}
