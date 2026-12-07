package com.yunke.home.ui.liveStream.paster.remote;
final class ChoosePasterRemoteFragment$adapter$2$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteFragment this$0;

    public ChoosePasterRemoteFragment$adapter$2$1(com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteFragment p1)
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
        com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteFragment v2_6 = ((com.yunke.home.model.vo.ChoosePasterGroupVO) com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteFragment.M(this.this$0).getItem(p2));
        if (v2_6 != null) {
            v2_6.setChoose((v2_6.isChoose() ^ 1));
            com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteFragment.M(this.this$0).notifyDataSetChanged();
            com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteFragment.N(this.this$0);
            com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteFragment.X(this.this$0);
            com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteFragment.R(this.this$0);
            return;
        } else {
            return;
        }
    }
}
