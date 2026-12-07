package com.yunke.home.ui.videobank.add.remote;
final class RemoteVideoByGroupFragment$adapter$2$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.videobank.add.remote.RemoteVideoByGroupFragment this$0;

    public RemoteVideoByGroupFragment$adapter$2$2(com.yunke.home.ui.videobank.add.remote.RemoteVideoByGroupFragment p1)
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
        com.yunke.home.model.vo.ChooseVideoLibraryVO v2_2 = ((com.yunke.home.model.vo.ChooseVideoLibraryVO) com.yunke.home.ui.videobank.add.remote.RemoteVideoByGroupFragment.J(this.this$0).getItem(p2));
        if (v2_2 != null) {
            com.yunke.home.ui.videobank.add.remote.RemoteVideoByGroupFragment.M(this.this$0, v2_2);
            return;
        } else {
            return;
        }
    }
}
