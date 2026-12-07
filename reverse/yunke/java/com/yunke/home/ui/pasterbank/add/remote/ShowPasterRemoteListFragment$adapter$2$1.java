package com.yunke.home.ui.pasterbank.add.remote;
final class ShowPasterRemoteListFragment$adapter$2$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.pasterbank.add.remote.ShowPasterRemoteListFragment this$0;

    public ShowPasterRemoteListFragment$adapter$2$1(com.yunke.home.ui.pasterbank.add.remote.ShowPasterRemoteListFragment p1)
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

    public final void invoke(int p4)
    {
        com.yunke.home.model.response.PasterLibrary v4_2 = ((com.yunke.home.model.response.PasterLibrary) com.yunke.home.ui.pasterbank.add.remote.ShowPasterRemoteListFragment.z(this.this$0).getItem(p4));
        if (v4_2 != null) {
            com.yunke.home.ui.pasterbank.add.remote.ShowPasterRemoteListFragment v0_2 = this.this$0;
            android.content.Intent v1_1 = new android.content.Intent();
            v1_1.setClass(this.this$0.requireContext(), com.yunke.home.ui.pasterbank.add.local.detail.RemotePasterPreviewDetailsActivity);
            v1_1.putExtra("data", v4_2);
            v0_2.startActivity(v1_1);
            return;
        } else {
            return;
        }
    }
}
