package com.yunke.home.ui.interactionbank.detail;
final class ShowInteractionFragment$adapter$2$3 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment this$0;

    public ShowInteractionFragment$adapter$2$3(com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment p1)
    {
        this.this$0 = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((Number) p1).intValue(), ((Number) p2).intValue());
        return kotlin.l.a;
    }

    public final void invoke(int p3, int p4)
    {
        com.yunke.home.model.vo.InteractionVO v0_3 = ((com.yunke.home.model.vo.InteractionVO) com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment.N(this.this$0).getItem(p3));
        if (v0_3 != null) {
            com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment.N(this.this$0).C(p3);
            if (!v0_3.isPlay()) {
                com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment.O(this.this$0).k(v0_3.getAudioInfo().getUrl(), Integer.valueOf(p4));
                return;
            } else {
                com.yunke.home.ui.interactionbank.detail.ShowInteractionFragment.O(this.this$0).m(v0_3.getAudioInfo().getUrl(), p4);
                return;
            }
        } else {
            return;
        }
    }
}
