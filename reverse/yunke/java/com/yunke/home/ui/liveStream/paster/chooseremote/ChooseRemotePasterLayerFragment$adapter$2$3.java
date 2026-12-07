package com.yunke.home.ui.liveStream.paster.chooseremote;
final class ChooseRemotePasterLayerFragment$adapter$2$3 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment this$0;

    public ChooseRemotePasterLayerFragment$adapter$2$3(com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment p1)
    {
        this.this$0 = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((Number) p1).intValue(), ((Boolean) p2).booleanValue());
        return kotlin.l.a;
    }

    public final void invoke(int p2, boolean p3)
    {
        int v0_1;
        com.yunke.home.model.vo.ChoosePasterLibraryVO v2_7 = ((com.yunke.home.model.vo.TreeGroupVO) com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment.O(this.this$0).getItem(p2));
        if (v2_7 == null) {
            v0_1 = 0;
        } else {
            v0_1 = ((com.yunke.home.model.vo.ChoosePasterLibraryVO) v2_7.getPayload());
        }
        if (v0_1 != 0) {
            if (p3 == null) {
                com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment.P(this.this$0).g(((com.yunke.home.model.vo.ChoosePasterLibraryVO) v2_7.getPayload()));
            } else {
                com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment.P(this.this$0).a(((com.yunke.home.model.vo.ChoosePasterLibraryVO) v2_7.getPayload()));
            }
        }
        com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment.X(this.this$0);
        com.yunke.home.ui.liveStream.paster.chooseremote.ChooseRemotePasterLayerFragment.W(this.this$0);
        return;
    }
}
