package com.yunke.home.ui.pasterbank.add.remote;
final class RemotePasterByGroupFragment$subscribe$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.pasterbank.add.remote.RemotePasterByGroupFragment this$0;

    public RemotePasterByGroupFragment$subscribe$1(com.yunke.home.ui.pasterbank.add.remote.RemotePasterByGroupFragment p1)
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

    public final void invoke(com.android.lib.base.data.Resource p9)
    {
        if (((p9 instanceof p.a)) && (!((java.util.Collection) ((p.a) p9).c()).isEmpty())) {
            com.yunke.home.ui.pasterbank.add.remote.RemotePasterByGroupFragment v0_1 = this.this$0;
            com.yunke.home.ui.pasterbank.add.remote.RemotePasterByGroupFragment.L(v0_1, (com.yunke.home.ui.pasterbank.add.remote.RemotePasterByGroupFragment.K(v0_1) + 1));
        }
        com.yunke.home.ui.pasterbank.add.remote.RemotePasterByGroupFragment v2 = this.this$0;
        kotlin.jvm.internal.Intrinsics.checkNotNull(p9);
        com.android.lib.base.ui.c.c(v2, p9, new com.yunke.home.ui.pasterbank.add.remote.RemotePasterByGroupFragment$subscribe$1$1(p9), 0, 4, 0);
        return;
    }
}
