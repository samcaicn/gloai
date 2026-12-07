package com.yunke.home.ui.pasterbank.add.local;
final class LocalPasterByGroupFragment$adapter$2$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.pasterbank.add.local.LocalPasterByGroupFragment this$0;

    public LocalPasterByGroupFragment$adapter$2$1(com.yunke.home.ui.pasterbank.add.local.LocalPasterByGroupFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Number) p1).intValue());
        return kotlin.l.a;
    }

    public final void invoke(int p4)
    {
        com.yunke.home.model.db.table.PasterMaterialEntity v0_3 = ((com.yunke.home.model.db.table.PasterMaterialEntity) com.yunke.home.ui.pasterbank.add.local.LocalPasterByGroupFragment.M(this.this$0).getItem(p4));
        if (v0_3 != null) {
            v0_3.setChangeId(p4);
            int v4_1 = com.yunke.home.ui.pasterbank.add.local.LocalPasterByGroupFragment.N(this.this$0);
            if (v4_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLauncher");
                v4_1 = 0;
            }
            android.content.Intent v3_2 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "requireContext(...)");
            v4_1.launch(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterPreviewDetailsActivity.Companion.build(v3_2, v0_3));
            return;
        } else {
            return;
        }
    }
}
