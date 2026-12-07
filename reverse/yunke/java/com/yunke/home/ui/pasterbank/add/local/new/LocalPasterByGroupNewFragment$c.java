package com.yunke.home.ui.pasterbank.add.local.new;
public final class LocalPasterByGroupNewFragment$c implements com.yunke.home.ui.dialog.DelDialog$a {
    public final synthetic com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment a;
    public final synthetic int b;
    public final synthetic com.yunke.home.model.db.table.PasterLayerConfigEntity c;

    public LocalPasterByGroupNewFragment$c(com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment p1, int p2, com.yunke.home.model.db.table.PasterLayerConfigEntity p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a()
    {
        if (com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment.M(this.a).getItemCount() != 1) {
            com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment.M(this.a).removeAt(this.b);
        } else {
            com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment.M(this.a).clear();
            this.a.q();
        }
        com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment.P(this.a).d(this.c.getId(), this.c.getConfigJson());
        return;
    }
}
