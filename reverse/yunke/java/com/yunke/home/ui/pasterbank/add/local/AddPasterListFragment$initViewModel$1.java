package com.yunke.home.ui.pasterbank.add.local;
final class AddPasterListFragment$initViewModel$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment this$0;

    public AddPasterListFragment$initViewModel$1(com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.android.lib.base.data.Resource) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.android.lib.base.data.Resource p2)
    {
        if (!(p2 instanceof p.b)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p2, com.android.lib.base.data.a.a)) {
                if (!(p2 instanceof p.a)) {
                    if ((p2 instanceof p.c)) {
                        this.this$0.dismissLoadingDialog();
                    }
                    return;
                } else {
                    this.this$0.dismissLoadingDialog();
                    com.yunke.home.ui.pasterbank.add.local.AddPasterListFragment.G(this.this$0).submitList(((java.util.List) ((p.a) p2).c()));
                    return;
                }
            } else {
                this.this$0.showLoadingDialog();
                return;
            }
        } else {
            this.this$0.dismissLoadingDialog();
            return;
        }
    }
}
