package com.yunke.home.ui.liveStream.interaction.local;
final class ChooseLocalInteractionFragment$adapter$2$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionFragment this$0;

    public ChooseLocalInteractionFragment$adapter$2$1(com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionFragment p1)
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

    public final void invoke(int p2)
    {
        boolean v2_3 = ((com.yunke.home.model.vo.ChooseInteractionVO) com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionFragment.J(this.this$0).getItem(p2));
        if (v2_3) {
            com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionFragment.K(this.this$0).j(v2_3.getInteractionAction(), v2_3.isChoose());
            return;
        } else {
            return;
        }
    }
}
