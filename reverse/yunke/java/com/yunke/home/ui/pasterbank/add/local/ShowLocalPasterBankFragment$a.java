package com.yunke.home.ui.pasterbank.add.local;
public final class ShowLocalPasterBankFragment$a implements com.yunke.home.ui.dialog.ChangeNameDialog$a {
    public final synthetic com.yunke.home.model.db.table.PasterMaterialGroupEntity a;
    public final synthetic com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment b;
    public final synthetic int c;

    public ShowLocalPasterBankFragment$a(com.yunke.home.model.db.table.PasterMaterialGroupEntity p1, com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "name");
        this.a.setGroupName(p4);
        com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment.Q(this.b).o(this.a.getId(), p4);
        com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankFragment.N(this.b).notifyItemChanged(this.c);
        return;
    }
}
