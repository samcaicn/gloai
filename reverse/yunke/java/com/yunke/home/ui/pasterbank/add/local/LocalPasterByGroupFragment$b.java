package com.yunke.home.ui.pasterbank.add.local;
public final class LocalPasterByGroupFragment$b implements com.yunke.home.ui.dialog.DelDialog$a {
    public final synthetic com.yunke.home.ui.pasterbank.add.local.LocalPasterByGroupFragment a;
    public final synthetic int b;
    public final synthetic com.yunke.home.model.db.table.PasterMaterialEntity c;

    public LocalPasterByGroupFragment$b(com.yunke.home.ui.pasterbank.add.local.LocalPasterByGroupFragment p1, int p2, com.yunke.home.model.db.table.PasterMaterialEntity p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a()
    {
        if (com.yunke.home.ui.pasterbank.add.local.LocalPasterByGroupFragment.M(this.a).getItemCount() != 1) {
            com.yunke.home.ui.pasterbank.add.local.LocalPasterByGroupFragment.M(this.a).removeAt(this.b);
        } else {
            com.yunke.home.ui.pasterbank.add.local.LocalPasterByGroupFragment.M(this.a).clear();
            this.a.q();
        }
        com.yunke.home.ui.pasterbank.add.local.LocalPasterByGroupFragment.O(this.a).d(this.c.getId(), this.c.getFilePath());
        return;
    }
}
