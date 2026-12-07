package com.yunke.home.ui.pasterbank.add.local.new;
final class LocalPasterByGroupNewFragment$adapter$2$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment this$0;

    public LocalPasterByGroupNewFragment$adapter$2$1(com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment p1)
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

    public final void invoke(int p9)
    {
        com.yunke.home.model.db.table.PasterLayerConfigEntity v2_1 = ((com.yunke.home.model.db.table.PasterLayerConfigEntity) com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment.M(this.this$0).getItem(p9));
        if (v2_1 != null) {
            android.content.Context v1_0;
            int v9_1 = com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment.O(this.this$0);
            if (v9_1 != 0) {
                v1_0 = 0;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLauncher");
                v9_1 = 0;
                v1_0 = 0;
            }
            long v3_1 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
            android.content.Intent v8_2 = com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment.N(this.this$0);
            if (v8_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupId");
                v8_2 = v1_0;
            }
            v9_1.launch(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsActivity$Companion.buildForEdit$default(com.yunke.home.ui.pasterbank.add.local.detail.AddPasterDetailsActivity.Companion, v3_1, v2_1, Long.parseLong(v8_2), 0, 8, 0));
            return;
        } else {
            return;
        }
    }
}
