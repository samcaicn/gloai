package com.yunke.home.ui.pasterbank.add.local;
public final class AddPasterListFragment$b implements com.yunke.home.ui.dialog.DelDialog$a {
    public final synthetic com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment a;
    public final synthetic int b;

    public AddPasterListFragment$b(com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment p1, int p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a()
    {
        int v0_3 = ((com.yunke.home.model.db.table.PasterMaterialEntity) com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment.G(this.a).getItem(this.b));
        if (v0_3 != 0) {
            com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment.K(this.a, this.b, v0_3.getMaterialPasterCount());
        }
        return;
    }
}
