package com.yunke.home.ui.pasterbank.add.local;
final class ShowLocalPasterBankFragment$adapter$2$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment this$0;

    public ShowLocalPasterBankFragment$adapter$2$2(com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment p1)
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

    public final void invoke(int p11)
    {
        com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment$Companion v0_3 = this.this$0.requireActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "requireActivity(...)");
        com.yunke.home.model.db.table.PasterMaterialGroupEntity v10_4 = this.this$0;
        androidx.fragment.app.FragmentTransaction v1_2 = v0_3.getSupportFragmentManager().beginTransaction();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "beginTransaction(...)");
        com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment$Companion v0_1 = v0_3.getSupportFragmentManager();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "getSupportFragmentManager(...)");
        com.android.lib.base.fragment.tools.EnhanceFragmentTransaction v3_1 = new com.android.lib.base.fragment.tools.EnhanceFragmentTransaction(v0_1, v1_2);
        com.yunke.home.model.db.table.PasterMaterialGroupEntity v10_3 = ((com.yunke.home.model.db.table.PasterMaterialGroupEntity) com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment.N(v10_4).getItem(p11));
        if (v10_3 != null) {
            com.android.lib.base.fragment.tools.EnhanceFragmentTransaction.b(v3_1, 0, com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment.Companion.editFragment(v10_3), 0, 0, 13, 0);
            v1_2.commit();
            return;
        } else {
            return;
        }
    }
}
