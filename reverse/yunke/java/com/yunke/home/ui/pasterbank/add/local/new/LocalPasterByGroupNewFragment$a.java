package com.yunke.home.ui.pasterbank.add.local.new;
public final class LocalPasterByGroupNewFragment$a implements com.yunke.home.ui.dialog.ChangeNameDialog$a {
    public final synthetic com.yunke.home.model.db.table.PasterLayerConfigEntity a;
    public final synthetic com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment b;
    public final synthetic int c;

    public LocalPasterByGroupNewFragment$a(com.yunke.home.model.db.table.PasterLayerConfigEntity p1, com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment p2, int p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "name");
        this.a.setPasterName(p4);
        com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment.M(this.b).notifyItemChanged(this.c);
        com.yunke.home.ui.pasterbank.add.local.new.LocalPasterByGroupNewFragment.P(this.b).j(this.a.getId(), p4);
        return;
    }
}
