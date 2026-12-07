package com.yunke.home.ui.liveStream.paster.chooseremote;
final class ChooseRemotePasterLayerFragment$adapter$2$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment this$0;

    public ChooseRemotePasterLayerFragment$adapter$2$2(com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment p1)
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
        if (com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment.R(this.this$0)) {
            com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment.Q(this.this$0).clear();
            com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment.S(this.this$0, 0);
        }
        com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment v3_2 = ((com.yunke.home.model.vo.TreeGroupVO) com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment.O(this.this$0).getItem(p3));
        if (v3_2 != null) {
            com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment.Q(this.this$0).add(v3_2);
            com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment.T(this.this$0, v3_2.getId());
            com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment.V(this.this$0);
            this.this$0.C();
            return;
        } else {
            return;
        }
    }
}
