package com.yunke.home.ui.interactionbank.detail;
final class ShowInteractionFragment$adapter$2$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment this$0;

    public ShowInteractionFragment$adapter$2$2(com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment p1)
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
        int v0_4 = ((com.yunke.home.model.vo.InteractionVO) com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment.N(this.this$0).getItem(p3));
        if (v0_4 != 0) {
            com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment.N(this.this$0).C(p3);
            if (!v0_4.isPlay()) {
                com.yunke.home.ui.voicebank.player.SimpleAudioPlayer.l(com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment.O(this.this$0), v0_4.getAudioInfo().getUrl(), 0, 2, 0);
                return;
            } else {
                com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment.O(this.this$0).n();
                return;
            }
        } else {
            return;
        }
    }
}
