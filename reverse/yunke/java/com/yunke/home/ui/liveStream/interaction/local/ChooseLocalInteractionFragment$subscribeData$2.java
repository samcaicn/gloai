package com.yunke.home.ui.liveStream.interaction.local;
final class ChooseLocalInteractionFragment$subscribeData$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionFragment this$0;

    public ChooseLocalInteractionFragment$subscribeData$2(com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Boolean) p1));
        return kotlin.l.a;
    }

    public final void invoke(Boolean p6)
    {
        if (this.this$0.getLifecycle().getCurrentState().isAtLeast(androidx.lifecycle.Lifecycle$State.RESUMED)) {
            com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionFragment v1_0 = this.this$0;
            java.util.Iterator v0_3 = com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionFragment.J(this.this$0).g().iterator();
            while (v0_3.hasNext()) {
                com.yunke.api.live.model.InteractionAction v2_2 = ((com.yunke.home.model.vo.ChooseInteractionVO) v0_3.next());
                boolean v3_1 = v2_2.getInteractionAction().getTextDetails();
                if ((!v3_1) || (v3_1.isEmpty())) {
                    boolean v3_4 = v2_2.getInteractionAction().getVoiceDetails();
                    if ((!v3_4) || (v3_4.isEmpty())) {
                    }
                }
                kotlin.jvm.internal.Intrinsics.checkNotNull(p6);
                v2_2.setChoose(p6.booleanValue());
                com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionFragment.K(v1_0).k(v2_2.getInteractionAction(), p6.booleanValue());
            }
            com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionFragment.K(this.this$0).h();
            com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionFragment.J(this.this$0).notifyDataSetChanged();
            return;
        } else {
            return;
        }
    }
}
