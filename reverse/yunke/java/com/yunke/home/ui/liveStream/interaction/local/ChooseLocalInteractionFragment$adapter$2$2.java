package com.yunke.home.ui.liveStream.interaction.local;
final class ChooseLocalInteractionFragment$adapter$2$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionFragment this$0;

    public ChooseLocalInteractionFragment$adapter$2$2(com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionFragment p1)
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

    public final void invoke(int p3)
    {
        com.yunke.api.live.model.InteractionAction v3_3 = ((com.yunke.home.model.vo.ChooseInteractionVO) com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionFragment.J(this.this$0).getItem(p3));
        if (v3_3 != null) {
            android.content.Context v2_1 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "requireContext(...)");
            com.yunke.home.ui.interactionbank.show.ShowInteractionActivity.Companion.to(v2_1, v3_3.getInteractionAction());
            return;
        } else {
            return;
        }
    }
}
