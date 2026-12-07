package com.yunke.home.ui.interactionbank.add.remote;
final class AddInteractionDetailsFragment$subscribeData$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment this$0;

    public AddInteractionDetailsFragment$subscribeData$3(com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment p1)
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

    public final void invoke(com.android.lib.base.data.Resource p1)
    {
        com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelDialog v0_2 = com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment.J(this.this$0);
        if (v0_2 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(p1);
            v0_2.U(p1);
        }
        return;
    }
}
