package com.yunke.home.ui.pasterbank.add.local;
public final class ShowLocalPasterBankFragment$b implements com.yunke.home.ui.dialog.DelDialog$a {
    public final synthetic com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment a;
    public final synthetic int b;

    public ShowLocalPasterBankFragment$b(com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a()
    {
        com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankAdapter v0_9 = ((com.yunke.home.model.db.table.PasterMaterialGroupEntity) com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment.N(this.a).getItem(this.b));
        if (v0_9 != null) {
            com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankAdapter v0_10 = v0_9.getId();
            Object[] v2_0 = com.yunke.home.model.db.MaterialDatabase.Companion;
            String v3_1 = this.a.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
            v2_0.get(v3_1).pasterMaterialGroupDao().deleteGroup(v0_10);
            String v3_5 = this.a.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "requireContext(...)");
            v2_0.get(v3_5).pasterMaterialDao().deleteVoiceByGroupId(v0_10);
            int v1_1 = this.b;
            Object[] v2_4 = new StringBuilder();
            v2_4.append("删除：");
            v2_4.append(v1_1);
            Object[] v2_6 = new Object[0];
            timber.log.Timber.a.a(v2_4.toString(), v2_6);
            if (com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment.N(this.a).f() != 1) {
                com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment.N(this.a).removeAt(this.b);
            } else {
                com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment.N(this.a).clear();
                return;
            }
        }
        return;
    }
}
