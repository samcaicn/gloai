package com.yunke.home.ui.liveStream.paster.choose;
final class ChooseLocalPasterLayerFragment$adapter$2$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterLayerFragment this$0;

    public ChooseLocalPasterLayerFragment$adapter$2$2(com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterLayerFragment p1)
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
        Long v1_1 = 0;
        if (com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterLayerFragment.R(this.this$0)) {
            com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterLayerFragment.Q(this.this$0).clear();
            com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterLayerFragment.S(this.this$0, 0);
        }
        com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterLayerFragment v4_2 = ((com.yunke.home.model.vo.TreeGroupVO) com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterLayerFragment.O(this.this$0).getItem(p4));
        if (v4_2 != null) {
            com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterLayerFragment.Q(this.this$0).add(v4_2);
            com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterLayerFragment v0_6 = this.this$0;
            com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterLayerFragment v4_3 = v4_2.getId();
            if (v4_3 != null) {
                v1_1 = Long.valueOf(Long.parseLong(v4_3));
            }
            com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterLayerFragment.T(v0_6, v1_1);
            com.yunke.home.ui.liveStream.paster.choose.ChooseLocalPasterLayerFragment.V(this.this$0);
            this.this$0.C();
            return;
        } else {
            return;
        }
    }
}
