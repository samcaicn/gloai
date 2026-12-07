package com.yunke.home.ui.interactionbank.remote;
final class RemoteInteractionFragment$adapter$2$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment this$0;

    public RemoteInteractionFragment$adapter$2$1(com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment p1)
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

    public final void invoke(int p5)
    {
        com.yunke.api.live.model.InteractionAction v5_2 = ((com.yunke.api.live.model.InteractionAction) com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment.L(this.this$0).getItem(p5));
        if (v5_2 != null) {
            com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment v0_2 = this.this$0;
            android.content.Context v2 = v0_2.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "requireContext(...)");
            android.content.Intent v4_2 = com.yunke.home.ui.interactionbank.remote.RemoteInteractionFragment.M(this.this$0);
            if (v4_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupVO");
                v4_2 = 0;
            }
            v0_2.startActivity(com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionDetailsActivity.Companion.addRemoteInteraction(v2, v4_2, v5_2));
            return;
        } else {
            return;
        }
    }
}
